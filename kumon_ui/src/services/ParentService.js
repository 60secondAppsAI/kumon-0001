import http from "../http-common"; 

class ParentService {
  getAllParents(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/parent/parents`, searchDTO);
  }
 

  get(parentId) {
    return this.getRequest(`/parent/${parentId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/parent?field=${matchData}`, null);
  }

  addParent(data) {
    return http.post("/parent/addParent", data);
  }

  update(data) {
  	return http.post("/parent/updateParent", data);
  }
  
  uploadImage(data,parentId) {
  	return http.postForm("/parent/uploadImage/"+parentId, data);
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

export default new ParentService();
