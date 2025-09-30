import http from "../http-common"; 

class CourseService {
  getAllCourses(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/course/courses`, searchDTO);
  }
 

  get(courseId) {
    return this.getRequest(`/course/${courseId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/course?field=${matchData}`, null);
  }

  addCourse(data) {
    return http.post("/course/addCourse", data);
  }

  update(data) {
  	return http.post("/course/updateCourse", data);
  }
  
  uploadImage(data,courseId) {
  	return http.postForm("/course/uploadImage/"+courseId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new CourseService();
