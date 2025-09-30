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
            <subject-table
            v-if="subjects && subjects.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:subjects="subjects"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-subjects="getAllSubjects"
             >

            </subject-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import SubjectTable from "@/components/SubjectTable";
import SubjectService from "../services/SubjectService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    SubjectTable,
  },
  data() {
    return {
      subjects: [],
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
    async getAllSubjects(sortBy='subjectId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await SubjectService.getAllSubjects(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.subjects.length) {
					this.subjects = response.data.subjects;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching subjects:", error);
        }
        
      } catch (error) {
        console.error("Error fetching subject details:", error);
      }
    },
  },
  mounted() {
    this.getAllSubjects();
  },
  created() {
    this.$root.$on('searchQueryForSubjectsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllSubjects();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllSubjects('subjectId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
