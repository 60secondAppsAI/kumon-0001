
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Students</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalStudents = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalStudents">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Student</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="StudentId" type="text" placeholder="Enter StudentId" v-model="studentToAdd.studentId"></base-input>
  <base-input label="Name" type="text" placeholder="Enter Name" v-model="studentToAdd.name"></base-input>
  <base-input label="Age" type="text" placeholder="Enter Age" v-model="studentToAdd.age"></base-input>
  <base-input label="ContactNumber" type="text" placeholder="Enter ContactNumber" v-model="studentToAdd.contactNumber"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Students</span>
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
            <a-table :columns="columnsBound" :data-source="students" :row-key="record => record.StudentId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="studentId" slot-scope="dataIndex">
	              	<router-link  :to="`/student/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <StudentPictureView :students="students" />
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
import StudentService from "../services/StudentService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import StudentPictureView from './StudentPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const studentsColumns = [
  "studentId",
  "studentId"
]

export default {
  props: {
    students: {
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
    StudentPictureView
  },

  data() {
    return {
      modalStudents: false,
        isTableView: false,

      columns: [
        {
          title: 'Student Id',
		dataIndex: 'studentId',
          visible: true,
          scopedSlots: { customRender: 'studentId' },
          sorter: true
          //sorter: (a, b) => a.studentId - b.studentId,
          //sorter: (a, b) => a.studentId.localeCompare(b.studentId),
        },
        {
          title: 'Name',
		dataIndex: 'name',
          visible: true,
          scopedSlots: { customRender: 'name' },
          sorter: true
          //sorter: (a, b) => a.name - b.name,
          //sorter: (a, b) => a.name.localeCompare(b.name),
        },
        {
          title: 'Age',
		dataIndex: 'age',
          visible: true,
          scopedSlots: { customRender: 'age' },
          sorter: true
          //sorter: (a, b) => a.age - b.age,
          //sorter: (a, b) => a.age.localeCompare(b.age),
        },
        {
          title: 'Contact Number',
		dataIndex: 'contactNumber',
          visible: true,
          scopedSlots: { customRender: 'contactNumber' },
          sorter: true
          //sorter: (a, b) => a.contactNumber - b.contactNumber,
          //sorter: (a, b) => a.contactNumber.localeCompare(b.contactNumber),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} students`,
			},

			students: [],
			studentToAdd: {},

			studentsTable: {
				columns: [...studentsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'studentId',           // Column to sort by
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
			this.$root.$emit('searchQueryForStudentsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderStudentsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let studentsTableData = [];
			for (let i = 0; i < this.students.length; i++) {
				studentsTableData.push({
					id: i,
					studentId: this.students[i].studentId,
					studentId: this.students[i].studentId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-students', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalStudents = false;
	
	      const currentDate = new Date().getTime();
	      this.studentToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.studentToAdd);
	      console.log(jsonData);
	      
	      const res = await StudentService.addStudent(jsonData);
	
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
	    this.renderStudentsTable();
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

.student-link {
	color: #11ba81;
}

</style>
