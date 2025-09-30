import http from "../http-common"; 

class StudentService {
  getAllStudents(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/student/students`, searchDTO);
  }
 

  get(studentId) {
    return this.getRequest(`/student/${studentId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/student?field=${matchData}`, null);
  }

  addStudent(data) {
    return http.post("/student/addStudent", data);
  }

  update(data) {
  	return http.post("/student/updateStudent", data);
  }
  
  uploadImage(data,studentId) {
  	return http.postForm("/student/uploadImage/"+studentId, data);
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

export default new StudentService();
