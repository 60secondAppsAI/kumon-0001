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
            <student-table
            v-if="students && students.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:students="students"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-students="getAllStudents"
             >

            </student-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import StudentTable from "@/components/StudentTable";
import StudentService from "../services/StudentService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    StudentTable,
  },
  data() {
    return {
      students: [],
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
    async getAllStudents(sortBy='studentId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await StudentService.getAllStudents(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.students.length) {
					this.students = response.data.students;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching students:", error);
        }
        
      } catch (error) {
        console.error("Error fetching student details:", error);
      }
    },
  },
  mounted() {
    this.getAllStudents();
  },
  created() {
    this.$root.$on('searchQueryForStudentsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllStudents();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllStudents('studentId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
