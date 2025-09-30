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

import com.kumon.domain.StudentParent;
import com.kumon.dto.StudentParentDTO;
import com.kumon.dto.StudentParentSearchDTO;
import com.kumon.dto.StudentParentPageDTO;
import com.kumon.service.StudentParentService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/studentParent")
@RestController
public class StudentParentController {

	private final static Logger logger = LoggerFactory.getLogger(StudentParentController.class);

	@Autowired
	StudentParentService studentParentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<StudentParent> getAll() {

		List<StudentParent> studentParents = studentParentService.findAll();
		
		return studentParents;	
	}

	@GetMapping(value = "/{studentParentId}")
	@ResponseBody
	public StudentParentDTO getStudentParent(@PathVariable Integer studentParentId) {
		
		return (studentParentService.getStudentParentDTOById(studentParentId));
	}

 	@RequestMapping(value = "/addStudentParent", method = RequestMethod.POST)
	public ResponseEntity<?> addStudentParent(@RequestBody StudentParentDTO studentParentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = studentParentService.addStudentParent(studentParentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/studentParents")
	public ResponseEntity<StudentParentPageDTO> getStudentParents(StudentParentSearchDTO studentParentSearchDTO) {
 
		return studentParentService.getStudentParents(studentParentSearchDTO);
	}	

	@RequestMapping(value = "/updateStudentParent", method = RequestMethod.POST)
	public ResponseEntity<?> updateStudentParent(@RequestBody StudentParentDTO studentParentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = studentParentService.updateStudentParent(studentParentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
