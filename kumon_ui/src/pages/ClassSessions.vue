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
            <classSession-table
            v-if="classSessions && classSessions.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:classSessions="classSessions"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-class-sessions="getAllClassSessions"
             >

            </classSession-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ClassSessionTable from "@/components/ClassSessionTable";
import ClassSessionService from "../services/ClassSessionService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ClassSessionTable,
  },
  data() {
    return {
      classSessions: [],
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
    async getAllClassSessions(sortBy='classSessionId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ClassSessionService.getAllClassSessions(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.classSessions.length) {
					this.classSessions = response.data.classSessions;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching classSessions:", error);
        }
        
      } catch (error) {
        console.error("Error fetching classSession details:", error);
      }
    },
  },
  mounted() {
    this.getAllClassSessions();
  },
  created() {
    this.$root.$on('searchQueryForClassSessionsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllClassSessions();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllClassSessions('classSessionId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
