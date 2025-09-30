import http from "../http-common"; 

class InstructorService {
  getAllInstructors(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/instructor/instructors`, searchDTO);
  }
 

  get(instructorId) {
    return this.getRequest(`/instructor/${instructorId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/instructor?field=${matchData}`, null);
  }

  addInstructor(data) {
    return http.post("/instructor/addInstructor", data);
  }

  update(data) {
  	return http.post("/instructor/updateInstructor", data);
  }
  
  uploadImage(data,instructorId) {
  	return http.postForm("/instructor/uploadImage/"+instructorId, data);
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

export default new InstructorService();
