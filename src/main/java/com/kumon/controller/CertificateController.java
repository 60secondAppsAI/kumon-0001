package com.kumon.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kumon.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kumon.domain.Certificate;
import com.kumon.dto.CertificateDTO;
import com.kumon.dto.CertificateSearchDTO;
import com.kumon.dto.CertificatePageDTO;
import com.kumon.service.CertificateService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/certificate")
@RestController
public class CertificateController {

	private final static Logger logger = LoggerFactory.getLogger(CertificateController.class);

	@Autowired
	CertificateService certificateService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Certificate> getAll() {

		List<Certificate> certificates = certificateService.findAll();
		
		return certificates;	
	}

	@GetMapping(value = "/{certificateId}")
	@ResponseBody
	public CertificateDTO getCertificate(@PathVariable Integer certificateId) {
		
		return (certificateService.getCertificateDTOById(certificateId));
	}

 	@RequestMapping(value = "/addCertificate", method = RequestMethod.POST)
	public ResponseEntity<?> addCertificate(@RequestBody CertificateDTO certificateDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = certificateService.addCertificate(certificateDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/certificates")
	public ResponseEntity<CertificatePageDTO> getCertificates(CertificateSearchDTO certificateSearchDTO) {
 
		return certificateService.getCertificates(certificateSearchDTO);
	}	

	@RequestMapping(value = "/updateCertificate", method = RequestMethod.POST)
	public ResponseEntity<?> updateCertificate(@RequestBody CertificateDTO certificateDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = certificateService.updateCertificate(certificateDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
