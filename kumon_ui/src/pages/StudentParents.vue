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
            <studentParent-table
            v-if="studentParents && studentParents.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:studentParents="studentParents"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-student-parents="getAllStudentParents"
             >

            </studentParent-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import StudentParentTable from "@/components/StudentParentTable";
import StudentParentService from "../services/StudentParentService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    StudentParentTable,
  },
  data() {
    return {
      studentParents: [],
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
    async getAllStudentParents(sortBy='studentParentId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await StudentParentService.getAllStudentParents(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.studentParents.length) {
					this.studentParents = response.data.studentParents;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching studentParents:", error);
        }
        
      } catch (error) {
        console.error("Error fetching studentParent details:", error);
      }
    },
  },
  mounted() {
    this.getAllStudentParents();
  },
  created() {
    this.$root.$on('searchQueryForStudentParentsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllStudentParents();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllStudentParents('studentParentId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
