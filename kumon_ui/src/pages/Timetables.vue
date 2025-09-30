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
            <timetable-table
            v-if="timetables && timetables.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:timetables="timetables"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-timetables="getAllTimetables"
             >

            </timetable-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import TimetableTable from "@/components/TimetableTable";
import TimetableService from "../services/TimetableService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    TimetableTable,
  },
  data() {
    return {
      timetables: [],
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
    async getAllTimetables(sortBy='timetableId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await TimetableService.getAllTimetables(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.timetables.length) {
					this.timetables = response.data.timetables;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching timetables:", error);
        }
        
      } catch (error) {
        console.error("Error fetching timetable details:", error);
      }
    },
  },
  mounted() {
    this.getAllTimetables();
  },
  created() {
    this.$root.$on('searchQueryForTimetablesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllTimetables();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllTimetables('timetableId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
