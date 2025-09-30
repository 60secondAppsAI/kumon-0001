import http from "../http-common"; 

class AttendanceService {
  getAllAttendances(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/attendance/attendances`, searchDTO);
  }
 

  get(attendanceId) {
    return this.getRequest(`/attendance/${attendanceId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/attendance?field=${matchData}`, null);
  }

  addAttendance(data) {
    return http.post("/attendance/addAttendance", data);
  }

  update(data) {
  	return http.post("/attendance/updateAttendance", data);
  }
  
  uploadImage(data,attendanceId) {
  	return http.postForm("/attendance/uploadImage/"+attendanceId, data);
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

export default new AttendanceService();
