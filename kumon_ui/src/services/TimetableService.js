import http from "../http-common"; 

class TimetableService {
  getAllTimetables(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/timetable/timetables`, searchDTO);
  }
 

  get(timetableId) {
    return this.getRequest(`/timetable/${timetableId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/timetable?field=${matchData}`, null);
  }

  addTimetable(data) {
    return http.post("/timetable/addTimetable", data);
  }

  update(data) {
  	return http.post("/timetable/updateTimetable", data);
  }
  
  uploadImage(data,timetableId) {
  	return http.postForm("/timetable/uploadImage/"+timetableId, data);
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

export default new TimetableService();
