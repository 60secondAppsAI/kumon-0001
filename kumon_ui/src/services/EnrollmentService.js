import http from "../http-common"; 

class EnrollmentService {
  getAllEnrollments(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/enrollment/enrollments`, searchDTO);
  }
 

  get(enrollmentId) {
    return this.getRequest(`/enrollment/${enrollmentId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/enrollment?field=${matchData}`, null);
  }

  addEnrollment(data) {
    return http.post("/enrollment/addEnrollment", data);
  }

  update(data) {
  	return http.post("/enrollment/updateEnrollment", data);
  }
  
  uploadImage(data,enrollmentId) {
  	return http.postForm("/enrollment/uploadImage/"+enrollmentId, data);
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

export default new EnrollmentService();
