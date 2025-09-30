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
            <attendance-table
            v-if="attendances && attendances.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:attendances="attendances"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-attendances="getAllAttendances"
             >

            </attendance-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import AttendanceTable from "@/components/AttendanceTable";
import AttendanceService from "../services/AttendanceService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    AttendanceTable,
  },
  data() {
    return {
      attendances: [],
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
    async getAllAttendances(sortBy='attendanceId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await AttendanceService.getAllAttendances(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.attendances.length) {
					this.attendances = response.data.attendances;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching attendances:", error);
        }
        
      } catch (error) {
        console.error("Error fetching attendance details:", error);
      }
    },
  },
  mounted() {
    this.getAllAttendances();
  },
  created() {
    this.$root.$on('searchQueryForAttendancesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllAttendances();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllAttendances('attendanceId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
