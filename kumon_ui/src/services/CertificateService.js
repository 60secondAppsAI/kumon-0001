import http from "../http-common"; 

class CertificateService {
  getAllCertificates(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/certificate/certificates`, searchDTO);
  }
 

  get(certificateId) {
    return this.getRequest(`/certificate/${certificateId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/certificate?field=${matchData}`, null);
  }

  addCertificate(data) {
    return http.post("/certificate/addCertificate", data);
  }

  update(data) {
  	return http.post("/certificate/updateCertificate", data);
  }
  
  uploadImage(data,certificateId) {
  	return http.postForm("/certificate/uploadImage/"+certificateId, data);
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

export default new CertificateService();
