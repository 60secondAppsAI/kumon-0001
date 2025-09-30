import http from "../http-common"; 

class LessonPlanService {
  getAllLessonPlans(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/lessonPlan/lessonPlans`, searchDTO);
  }
 

  get(lessonPlanId) {
    return this.getRequest(`/lessonPlan/${lessonPlanId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/lessonPlan?field=${matchData}`, null);
  }

  addLessonPlan(data) {
    return http.post("/lessonPlan/addLessonPlan", data);
  }

  update(data) {
  	return http.post("/lessonPlan/updateLessonPlan", data);
  }
  
  uploadImage(data,lessonPlanId) {
  	return http.postForm("/lessonPlan/uploadImage/"+lessonPlanId, data);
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

export default new LessonPlanService();
