
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Enrollments</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalEnrollments = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalEnrollments">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Enrollment</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="EnrollmentId" type="text" placeholder="Enter EnrollmentId" v-model="enrollmentToAdd.enrollmentId"></base-input>
  <base-input label="EnrollmentDate" type="text" placeholder="Enter EnrollmentDate" v-model="enrollmentToAdd.enrollmentDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Enrollments</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="enrollments" :row-key="record => record.EnrollmentId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="enrollmentId" slot-scope="dataIndex">
	              	<router-link  :to="`/enrollment/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <EnrollmentPictureView :enrollments="enrollments" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import EnrollmentService from "../services/EnrollmentService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import EnrollmentPictureView from './EnrollmentPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const enrollmentsColumns = [
  "enrollmentId",
  "enrollmentId"
]

export default {
  props: {
    enrollments: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    EnrollmentPictureView
  },

  data() {
    return {
      modalEnrollments: false,
        isTableView: false,

      columns: [
        {
          title: 'Enrollment Id',
		dataIndex: 'enrollmentId',
          visible: true,
          scopedSlots: { customRender: 'enrollmentId' },
          sorter: true
          //sorter: (a, b) => a.enrollmentId - b.enrollmentId,
          //sorter: (a, b) => a.enrollmentId.localeCompare(b.enrollmentId),
        },
        {
          title: 'Enrollment Date',
		dataIndex: 'enrollmentDate',
          visible: true,
          scopedSlots: { customRender: 'enrollmentDate' },
          sorter: true
          //sorter: (a, b) => a.enrollmentDate - b.enrollmentDate,
          //sorter: (a, b) => a.enrollmentDate.localeCompare(b.enrollmentDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} enrollments`,
			},

			enrollments: [],
			enrollmentToAdd: {},

			enrollmentsTable: {
				columns: [...enrollmentsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'enrollmentId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForEnrollmentsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderEnrollmentsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let enrollmentsTableData = [];
			for (let i = 0; i < this.enrollments.length; i++) {
				enrollmentsTableData.push({
					id: i,
					enrollmentId: this.enrollments[i].enrollmentId,
					enrollmentId: this.enrollments[i].enrollmentId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-enrollments', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToStudentDetail(id) {
	      this.$router.push({ name: 'StudentDetail', params: { studentId: id.toString() }})
	    },
	    routingToEnrollmentDetail(id) {
	      this.$router.push({ name: 'EnrollmentDetail', params: { enrollmentId: id.toString() }})
	    },
	    routingToCourseDetail(id) {
	      this.$router.push({ name: 'CourseDetail', params: { courseId: id.toString() }})
	    },
	    routingToInstructorDetail(id) {
	      this.$router.push({ name: 'InstructorDetail', params: { instructorId: id.toString() }})
	    },
	    routingToAssignmentDetail(id) {
	      this.$router.push({ name: 'AssignmentDetail', params: { assignmentId: id.toString() }})
	    },
	    routingToGradeDetail(id) {
	      this.$router.push({ name: 'GradeDetail', params: { gradeId: id.toString() }})
	    },
	    routingToClassSessionDetail(id) {
	      this.$router.push({ name: 'ClassSessionDetail', params: { classSessionId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToLessonPlanDetail(id) {
	      this.$router.push({ name: 'LessonPlanDetail', params: { lessonPlanId: id.toString() }})
	    },
	    routingToScheduleDetail(id) {
	      this.$router.push({ name: 'ScheduleDetail', params: { scheduleId: id.toString() }})
	    },
	    routingToAttendanceDetail(id) {
	      this.$router.push({ name: 'AttendanceDetail', params: { attendanceId: id.toString() }})
	    },
	    routingToCertificateDetail(id) {
	      this.$router.push({ name: 'CertificateDetail', params: { certificateId: id.toString() }})
	    },
	    routingToAdminDetail(id) {
	      this.$router.push({ name: 'AdminDetail', params: { adminId: id.toString() }})
	    },
	    routingToClassroomDetail(id) {
	      this.$router.push({ name: 'ClassroomDetail', params: { classroomId: id.toString() }})
	    },
	    routingToSubjectDetail(id) {
	      this.$router.push({ name: 'SubjectDetail', params: { subjectId: id.toString() }})
	    },
	    routingToQuizDetail(id) {
	      this.$router.push({ name: 'QuizDetail', params: { quizId: id.toString() }})
	    },
	    routingToResourceDetail(id) {
	      this.$router.push({ name: 'ResourceDetail', params: { resourceId: id.toString() }})
	    },
	    routingToParentDetail(id) {
	      this.$router.push({ name: 'ParentDetail', params: { parentId: id.toString() }})
	    },
	    routingToStudentParentDetail(id) {
	      this.$router.push({ name: 'StudentParentDetail', params: { studentParentId: id.toString() }})
	    },
	    routingToTimetableDetail(id) {
	      this.$router.push({ name: 'TimetableDetail', params: { timetableId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalEnrollments = false;
	
	      const currentDate = new Date().getTime();
	      this.enrollmentToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.enrollmentToAdd);
	      console.log(jsonData);
	      
	      const res = await EnrollmentService.addEnrollment(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderEnrollmentsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.enrollment-link {
	color: #11ba81;
}

</style>
