import http from "../http-common"; 

class ClassSessionService {
  getAllClassSessions(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/classSession/classSessions`, searchDTO);
  }
 

  get(classSessionId) {
    return this.getRequest(`/classSession/${classSessionId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/classSession?field=${matchData}`, null);
  }

  addClassSession(data) {
    return http.post("/classSession/addClassSession", data);
  }

  update(data) {
  	return http.post("/classSession/updateClassSession", data);
  }
  
  uploadImage(data,classSessionId) {
  	return http.postForm("/classSession/uploadImage/"+classSessionId, data);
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

export default new ClassSessionService();
