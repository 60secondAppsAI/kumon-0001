import http from "../http-common"; 

class ClassroomService {
  getAllClassrooms(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/classroom/classrooms`, searchDTO);
  }
 

  get(classroomId) {
    return this.getRequest(`/classroom/${classroomId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/classroom?field=${matchData}`, null);
  }

  addClassroom(data) {
    return http.post("/classroom/addClassroom", data);
  }

  update(data) {
  	return http.post("/classroom/updateClassroom", data);
  }
  
  uploadImage(data,classroomId) {
  	return http.postForm("/classroom/uploadImage/"+classroomId, data);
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

export default new ClassroomService();
