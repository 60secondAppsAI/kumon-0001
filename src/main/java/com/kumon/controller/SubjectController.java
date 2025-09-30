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

import com.kumon.domain.Subject;
import com.kumon.dto.SubjectDTO;
import com.kumon.dto.SubjectSearchDTO;
import com.kumon.dto.SubjectPageDTO;
import com.kumon.service.SubjectService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/subject")
@RestController
public class SubjectController {

	private final static Logger logger = LoggerFactory.getLogger(SubjectController.class);

	@Autowired
	SubjectService subjectService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Subject> getAll() {

		List<Subject> subjects = subjectService.findAll();
		
		return subjects;	
	}

	@GetMapping(value = "/{subjectId}")
	@ResponseBody
	public SubjectDTO getSubject(@PathVariable Integer subjectId) {
		
		return (subjectService.getSubjectDTOById(subjectId));
	}

 	@RequestMapping(value = "/addSubject", method = RequestMethod.POST)
	public ResponseEntity<?> addSubject(@RequestBody SubjectDTO subjectDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = subjectService.addSubject(subjectDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/subjects")
	public ResponseEntity<SubjectPageDTO> getSubjects(SubjectSearchDTO subjectSearchDTO) {
 
		return subjectService.getSubjects(subjectSearchDTO);
	}	

	@RequestMapping(value = "/updateSubject", method = RequestMethod.POST)
	public ResponseEntity<?> updateSubject(@RequestBody SubjectDTO subjectDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = subjectService.updateSubject(subjectDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
