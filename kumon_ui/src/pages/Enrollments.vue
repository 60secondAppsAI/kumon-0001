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
            <enrollment-table
            v-if="enrollments && enrollments.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:enrollments="enrollments"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-enrollments="getAllEnrollments"
             >

            </enrollment-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import EnrollmentTable from "@/components/EnrollmentTable";
import EnrollmentService from "../services/EnrollmentService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    EnrollmentTable,
  },
  data() {
    return {
      enrollments: [],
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
    async getAllEnrollments(sortBy='enrollmentId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await EnrollmentService.getAllEnrollments(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.enrollments.length) {
					this.enrollments = response.data.enrollments;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching enrollments:", error);
        }
        
      } catch (error) {
        console.error("Error fetching enrollment details:", error);
      }
    },
  },
  mounted() {
    this.getAllEnrollments();
  },
  created() {
    this.$root.$on('searchQueryForEnrollmentsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllEnrollments();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllEnrollments('enrollmentId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
