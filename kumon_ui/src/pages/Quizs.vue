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
            <quiz-table
            v-if="quizs && quizs.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:quizs="quizs"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-quizs="getAllQuizs"
             >

            </quiz-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import QuizTable from "@/components/QuizTable";
import QuizService from "../services/QuizService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    QuizTable,
  },
  data() {
    return {
      quizs: [],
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
    async getAllQuizs(sortBy='quizId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await QuizService.getAllQuizs(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.quizs.length) {
					this.quizs = response.data.quizs;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching quizs:", error);
        }
        
      } catch (error) {
        console.error("Error fetching quiz details:", error);
      }
    },
  },
  mounted() {
    this.getAllQuizs();
  },
  created() {
    this.$root.$on('searchQueryForQuizsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllQuizs();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllQuizs('quizId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
