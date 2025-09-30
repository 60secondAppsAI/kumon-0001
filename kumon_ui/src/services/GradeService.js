import http from "../http-common"; 

class GradeService {
  getAllGrades(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/grade/grades`, searchDTO);
  }
 

  get(gradeId) {
    return this.getRequest(`/grade/${gradeId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/grade?field=${matchData}`, null);
  }

  addGrade(data) {
    return http.post("/grade/addGrade", data);
  }

  update(data) {
  	return http.post("/grade/updateGrade", data);
  }
  
  uploadImage(data,gradeId) {
  	return http.postForm("/grade/uploadImage/"+gradeId, data);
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

export default new GradeService();
