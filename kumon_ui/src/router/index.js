import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Students from  '@/pages/Students.vue';
import StudentDetail from  '@/pages/StudentDetail.vue';
import Enrollments from  '@/pages/Enrollments.vue';
import EnrollmentDetail from  '@/pages/EnrollmentDetail.vue';
import Courses from  '@/pages/Courses.vue';
import CourseDetail from  '@/pages/CourseDetail.vue';
import Instructors from  '@/pages/Instructors.vue';
import InstructorDetail from  '@/pages/InstructorDetail.vue';
import Assignments from  '@/pages/Assignments.vue';
import AssignmentDetail from  '@/pages/AssignmentDetail.vue';
import Grades from  '@/pages/Grades.vue';
import GradeDetail from  '@/pages/GradeDetail.vue';
import ClassSessions from  '@/pages/ClassSessions.vue';
import ClassSessionDetail from  '@/pages/ClassSessionDetail.vue';
import Feedbacks from  '@/pages/Feedbacks.vue';
import FeedbackDetail from  '@/pages/FeedbackDetail.vue';
import LessonPlans from  '@/pages/LessonPlans.vue';
import LessonPlanDetail from  '@/pages/LessonPlanDetail.vue';
import Schedules from  '@/pages/Schedules.vue';
import ScheduleDetail from  '@/pages/ScheduleDetail.vue';
import Attendances from  '@/pages/Attendances.vue';
import AttendanceDetail from  '@/pages/AttendanceDetail.vue';
import Certificates from  '@/pages/Certificates.vue';
import CertificateDetail from  '@/pages/CertificateDetail.vue';
import Admins from  '@/pages/Admins.vue';
import AdminDetail from  '@/pages/AdminDetail.vue';
import Classrooms from  '@/pages/Classrooms.vue';
import ClassroomDetail from  '@/pages/ClassroomDetail.vue';
import Subjects from  '@/pages/Subjects.vue';
import SubjectDetail from  '@/pages/SubjectDetail.vue';
import Quizs from  '@/pages/Quizs.vue';
import QuizDetail from  '@/pages/QuizDetail.vue';
import Resources from  '@/pages/Resources.vue';
import ResourceDetail from  '@/pages/ResourceDetail.vue';
import Parents from  '@/pages/Parents.vue';
import ParentDetail from  '@/pages/ParentDetail.vue';
import StudentParents from  '@/pages/StudentParents.vue';
import StudentParentDetail from  '@/pages/StudentParentDetail.vue';
import Timetables from  '@/pages/Timetables.vue';
import TimetableDetail from  '@/pages/TimetableDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/students',
																				  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/students',
		name: 'Students',
		layout: DefaultLayout,
		component: Students,
	},
	{
	    path: '/student/:studentId', 
	    name: 'StudentDetail',
		layout: DefaultLayout,
	    component: StudentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/enrollments',
		name: 'Enrollments',
		layout: DefaultLayout,
		component: Enrollments,
	},
	{
	    path: '/enrollment/:enrollmentId', 
	    name: 'EnrollmentDetail',
		layout: DefaultLayout,
	    component: EnrollmentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/courses',
		name: 'Courses',
		layout: DefaultLayout,
		component: Courses,
	},
	{
	    path: '/course/:courseId', 
	    name: 'CourseDetail',
		layout: DefaultLayout,
	    component: CourseDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/instructors',
		name: 'Instructors',
		layout: DefaultLayout,
		component: Instructors,
	},
	{
	    path: '/instructor/:instructorId', 
	    name: 'InstructorDetail',
		layout: DefaultLayout,
	    component: InstructorDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/assignments',
		name: 'Assignments',
		layout: DefaultLayout,
		component: Assignments,
	},
	{
	    path: '/assignment/:assignmentId', 
	    name: 'AssignmentDetail',
		layout: DefaultLayout,
	    component: AssignmentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/grades',
		name: 'Grades',
		layout: DefaultLayout,
		component: Grades,
	},
	{
	    path: '/grade/:gradeId', 
	    name: 'GradeDetail',
		layout: DefaultLayout,
	    component: GradeDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/classSessions',
		name: 'ClassSessions',
		layout: DefaultLayout,
		component: ClassSessions,
	},
	{
	    path: '/classSession/:classSessionId', 
	    name: 'ClassSessionDetail',
		layout: DefaultLayout,
	    component: ClassSessionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/feedbacks',
		name: 'Feedbacks',
		layout: DefaultLayout,
		component: Feedbacks,
	},
	{
	    path: '/feedback/:feedbackId', 
	    name: 'FeedbackDetail',
		layout: DefaultLayout,
	    component: FeedbackDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/lessonPlans',
		name: 'LessonPlans',
		layout: DefaultLayout,
		component: LessonPlans,
	},
	{
	    path: '/lessonPlan/:lessonPlanId', 
	    name: 'LessonPlanDetail',
		layout: DefaultLayout,
	    component: LessonPlanDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/schedules',
		name: 'Schedules',
		layout: DefaultLayout,
		component: Schedules,
	},
	{
	    path: '/schedule/:scheduleId', 
	    name: 'ScheduleDetail',
		layout: DefaultLayout,
	    component: ScheduleDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/attendances',
		name: 'Attendances',
		layout: DefaultLayout,
		component: Attendances,
	},
	{
	    path: '/attendance/:attendanceId', 
	    name: 'AttendanceDetail',
		layout: DefaultLayout,
	    component: AttendanceDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/certificates',
		name: 'Certificates',
		layout: DefaultLayout,
		component: Certificates,
	},
	{
	    path: '/certificate/:certificateId', 
	    name: 'CertificateDetail',
		layout: DefaultLayout,
	    component: CertificateDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/admins',
		name: 'Admins',
		layout: DefaultLayout,
		component: Admins,
	},
	{
	    path: '/admin/:adminId', 
	    name: 'AdminDetail',
		layout: DefaultLayout,
	    component: AdminDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/classrooms',
		name: 'Classrooms',
		layout: DefaultLayout,
		component: Classrooms,
	},
	{
	    path: '/classroom/:classroomId', 
	    name: 'ClassroomDetail',
		layout: DefaultLayout,
	    component: ClassroomDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/subjects',
		name: 'Subjects',
		layout: DefaultLayout,
		component: Subjects,
	},
	{
	    path: '/subject/:subjectId', 
	    name: 'SubjectDetail',
		layout: DefaultLayout,
	    component: SubjectDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/quizs',
		name: 'Quizs',
		layout: DefaultLayout,
		component: Quizs,
	},
	{
	    path: '/quiz/:quizId', 
	    name: 'QuizDetail',
		layout: DefaultLayout,
	    component: QuizDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/resources',
		name: 'Resources',
		layout: DefaultLayout,
		component: Resources,
	},
	{
	    path: '/resource/:resourceId', 
	    name: 'ResourceDetail',
		layout: DefaultLayout,
	    component: ResourceDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/parents',
		name: 'Parents',
		layout: DefaultLayout,
		component: Parents,
	},
	{
	    path: '/parent/:parentId', 
	    name: 'ParentDetail',
		layout: DefaultLayout,
	    component: ParentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/studentParents',
		name: 'StudentParents',
		layout: DefaultLayout,
		component: StudentParents,
	},
	{
	    path: '/studentParent/:studentParentId', 
	    name: 'StudentParentDetail',
		layout: DefaultLayout,
	    component: StudentParentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/timetables',
		name: 'Timetables',
		layout: DefaultLayout,
		component: Timetables,
	},
	{
	    path: '/timetable/:timetableId', 
	    name: 'TimetableDetail',
		layout: DefaultLayout,
	    component: TimetableDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
