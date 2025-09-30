import http from "../http-common"; 

class QuizService {
  getAllQuizs(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/quiz/quizs`, searchDTO);
  }
 

  get(quizId) {
    return this.getRequest(`/quiz/${quizId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/quiz?field=${matchData}`, null);
  }

  addQuiz(data) {
    return http.post("/quiz/addQuiz", data);
  }

  update(data) {
  	return http.post("/quiz/updateQuiz", data);
  }
  
  uploadImage(data,quizId) {
  	return http.postForm("/quiz/uploadImage/"+quizId, data);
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

export default new QuizService();
