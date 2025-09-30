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
            <parent-table
            v-if="parents && parents.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:parents="parents"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-parents="getAllParents"
             >

            </parent-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ParentTable from "@/components/ParentTable";
import ParentService from "../services/ParentService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ParentTable,
  },
  data() {
    return {
      parents: [],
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
    async getAllParents(sortBy='parentId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ParentService.getAllParents(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.parents.length) {
					this.parents = response.data.parents;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching parents:", error);
        }
        
      } catch (error) {
        console.error("Error fetching parent details:", error);
      }
    },
  },
  mounted() {
    this.getAllParents();
  },
  created() {
    this.$root.$on('searchQueryForParentsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllParents();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllParents('parentId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
