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
            <instructor-table
            v-if="instructors && instructors.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:instructors="instructors"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-instructors="getAllInstructors"
             >

            </instructor-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import InstructorTable from "@/components/InstructorTable";
import InstructorService from "../services/InstructorService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    InstructorTable,
  },
  data() {
    return {
      instructors: [],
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
    async getAllInstructors(sortBy='instructorId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await InstructorService.getAllInstructors(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.instructors.length) {
					this.instructors = response.data.instructors;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching instructors:", error);
        }
        
      } catch (error) {
        console.error("Error fetching instructor details:", error);
      }
    },
  },
  mounted() {
    this.getAllInstructors();
  },
  created() {
    this.$root.$on('searchQueryForInstructorsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllInstructors();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllInstructors('instructorId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
