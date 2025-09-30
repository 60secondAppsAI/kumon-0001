import http from "../http-common"; 

class SubjectService {
  getAllSubjects(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/subject/subjects`, searchDTO);
  }
 

  get(subjectId) {
    return this.getRequest(`/subject/${subjectId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/subject?field=${matchData}`, null);
  }

  addSubject(data) {
    return http.post("/subject/addSubject", data);
  }

  update(data) {
  	return http.post("/subject/updateSubject", data);
  }
  
  uploadImage(data,subjectId) {
  	return http.postForm("/subject/uploadImage/"+subjectId, data);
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

export default new SubjectService();
