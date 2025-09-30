import http from "../http-common"; 

class StudentParentService {
  getAllStudentParents(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/studentParent/studentParents`, searchDTO);
  }
 

  get(studentParentId) {
    return this.getRequest(`/studentParent/${studentParentId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/studentParent?field=${matchData}`, null);
  }

  addStudentParent(data) {
    return http.post("/studentParent/addStudentParent", data);
  }

  update(data) {
  	return http.post("/studentParent/updateStudentParent", data);
  }
  
  uploadImage(data,studentParentId) {
  	return http.postForm("/studentParent/uploadImage/"+studentParentId, data);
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

export default new StudentParentService();
