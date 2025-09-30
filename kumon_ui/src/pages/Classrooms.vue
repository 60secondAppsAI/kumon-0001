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
            <classroom-table
            v-if="classrooms && classrooms.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:classrooms="classrooms"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-classrooms="getAllClassrooms"
             >

            </classroom-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ClassroomTable from "@/components/ClassroomTable";
import ClassroomService from "../services/ClassroomService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ClassroomTable,
  },
  data() {
    return {
      classrooms: [],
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
    async getAllClassrooms(sortBy='classroomId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ClassroomService.getAllClassrooms(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.classrooms.length) {
					this.classrooms = response.data.classrooms;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching classrooms:", error);
        }
        
      } catch (error) {
        console.error("Error fetching classroom details:", error);
      }
    },
  },
  mounted() {
    this.getAllClassrooms();
  },
  created() {
    this.$root.$on('searchQueryForClassroomsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllClassrooms();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllClassrooms('classroomId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
