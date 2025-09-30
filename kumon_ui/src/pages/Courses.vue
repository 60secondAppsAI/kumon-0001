<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <course-table
            v-if="courses && courses.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:courses="courses"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-courses="getAllCourses"
             >

            </course-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import CourseTable from "@/components/CourseTable";
import CourseService from "../services/CourseService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    CourseTable,
  },
  data() {
    return {
      courses: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllCourses(sortBy='courseId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await CourseService.getAllCourses(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.courses.length) {
					this.courses = response.data.courses;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching courses:", error);
        }
        
      } catch (error) {
        console.error("Error fetching course details:", error);
      }
    },
  },
  mounted() {
    this.getAllCourses();
  },
  created() {
    this.$root.$on('searchQueryForCoursesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllCourses();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllCourses('courseId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
