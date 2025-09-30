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
            <grade-table
            v-if="grades && grades.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:grades="grades"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-grades="getAllGrades"
             >

            </grade-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import GradeTable from "@/components/GradeTable";
import GradeService from "../services/GradeService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    GradeTable,
  },
  data() {
    return {
      grades: [],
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
    async getAllGrades(sortBy='gradeId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await GradeService.getAllGrades(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.grades.length) {
					this.grades = response.data.grades;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching grades:", error);
        }
        
      } catch (error) {
        console.error("Error fetching grade details:", error);
      }
    },
  },
  mounted() {
    this.getAllGrades();
  },
  created() {
    this.$root.$on('searchQueryForGradesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllGrades();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllGrades('gradeId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
