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

import com.kumon.domain.Enrollment;
import com.kumon.dto.EnrollmentDTO;
import com.kumon.dto.EnrollmentSearchDTO;
import com.kumon.dto.EnrollmentPageDTO;
import com.kumon.service.EnrollmentService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/enrollment")
@RestController
public class EnrollmentController {

	private final static Logger logger = LoggerFactory.getLogger(EnrollmentController.class);

	@Autowired
	EnrollmentService enrollmentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Enrollment> getAll() {

		List<Enrollment> enrollments = enrollmentService.findAll();
		
		return enrollments;	
	}

	@GetMapping(value = "/{enrollmentId}")
	@ResponseBody
	public EnrollmentDTO getEnrollment(@PathVariable Integer enrollmentId) {
		
		return (enrollmentService.getEnrollmentDTOById(enrollmentId));
	}

 	@RequestMapping(value = "/addEnrollment", method = RequestMethod.POST)
	public ResponseEntity<?> addEnrollment(@RequestBody EnrollmentDTO enrollmentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = enrollmentService.addEnrollment(enrollmentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/enrollments")
	public ResponseEntity<EnrollmentPageDTO> getEnrollments(EnrollmentSearchDTO enrollmentSearchDTO) {
 
		return enrollmentService.getEnrollments(enrollmentSearchDTO);
	}	

	@RequestMapping(value = "/updateEnrollment", method = RequestMethod.POST)
	public ResponseEntity<?> updateEnrollment(@RequestBody EnrollmentDTO enrollmentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = enrollmentService.updateEnrollment(enrollmentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
