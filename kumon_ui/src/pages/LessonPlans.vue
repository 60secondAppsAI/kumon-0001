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
            <lessonPlan-table
            v-if="lessonPlans && lessonPlans.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:lessonPlans="lessonPlans"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-lesson-plans="getAllLessonPlans"
             >

            </lessonPlan-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import LessonPlanTable from "@/components/LessonPlanTable";
import LessonPlanService from "../services/LessonPlanService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    LessonPlanTable,
  },
  data() {
    return {
      lessonPlans: [],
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
    async getAllLessonPlans(sortBy='lessonPlanId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await LessonPlanService.getAllLessonPlans(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.lessonPlans.length) {
					this.lessonPlans = response.data.lessonPlans;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching lessonPlans:", error);
        }
        
      } catch (error) {
        console.error("Error fetching lessonPlan details:", error);
      }
    },
  },
  mounted() {
    this.getAllLessonPlans();
  },
  created() {
    this.$root.$on('searchQueryForLessonPlansChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllLessonPlans();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllLessonPlans('lessonPlanId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
