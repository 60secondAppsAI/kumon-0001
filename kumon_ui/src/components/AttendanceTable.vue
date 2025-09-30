
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Attendances</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalAttendances = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalAttendances">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Attendance</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="AttendanceId" type="text" placeholder="Enter AttendanceId" v-model="attendanceToAdd.attendanceId"></base-input>
  <base-input label="IsPresent" type="text" placeholder="Enter IsPresent" v-model="attendanceToAdd.isPresent"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Attendances</span>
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
            <a-table :columns="columnsBound" :data-source="attendances" :row-key="record => record.AttendanceId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="attendanceId" slot-scope="dataIndex">
	              	<router-link  :to="`/attendance/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <AttendancePictureView :attendances="attendances" />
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
import AttendanceService from "../services/AttendanceService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import AttendancePictureView from './AttendancePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const attendancesColumns = [
  "attendanceId",
  "attendanceId"
]

export default {
  props: {
    attendances: {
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
    AttendancePictureView
  },

  data() {
    return {
      modalAttendances: false,
        isTableView: false,

      columns: [
        {
          title: 'Attendance Id',
		dataIndex: 'attendanceId',
          visible: true,
          scopedSlots: { customRender: 'attendanceId' },
          sorter: true
          //sorter: (a, b) => a.attendanceId - b.attendanceId,
          //sorter: (a, b) => a.attendanceId.localeCompare(b.attendanceId),
        },
        {
          title: 'Is Present',
		dataIndex: 'isPresent',
          visible: true,
          scopedSlots: { customRender: 'isPresent' },
          sorter: true
          //sorter: (a, b) => a.isPresent - b.isPresent,
          //sorter: (a, b) => a.isPresent.localeCompare(b.isPresent),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} attendances`,
			},

			attendances: [],
			attendanceToAdd: {},

			attendancesTable: {
				columns: [...attendancesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'attendanceId',           // Column to sort by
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
			this.$root.$emit('searchQueryForAttendancesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderAttendancesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let attendancesTableData = [];
			for (let i = 0; i < this.attendances.length; i++) {
				attendancesTableData.push({
					id: i,
					attendanceId: this.attendances[i].attendanceId,
					attendanceId: this.attendances[i].attendanceId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-attendances', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalAttendances = false;
	
	      const currentDate = new Date().getTime();
	      this.attendanceToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.attendanceToAdd);
	      console.log(jsonData);
	      
	      const res = await AttendanceService.addAttendance(jsonData);
	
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
	    this.renderAttendancesTable();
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

.attendance-link {
	color: #11ba81;
}

</style>
