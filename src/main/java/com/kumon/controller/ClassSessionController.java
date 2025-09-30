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

import com.kumon.domain.ClassSession;
import com.kumon.dto.ClassSessionDTO;
import com.kumon.dto.ClassSessionSearchDTO;
import com.kumon.dto.ClassSessionPageDTO;
import com.kumon.service.ClassSessionService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/classSession")
@RestController
public class ClassSessionController {

	private final static Logger logger = LoggerFactory.getLogger(ClassSessionController.class);

	@Autowired
	ClassSessionService classSessionService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ClassSession> getAll() {

		List<ClassSession> classSessions = classSessionService.findAll();
		
		return classSessions;	
	}

	@GetMapping(value = "/{classSessionId}")
	@ResponseBody
	public ClassSessionDTO getClassSession(@PathVariable Integer classSessionId) {
		
		return (classSessionService.getClassSessionDTOById(classSessionId));
	}

 	@RequestMapping(value = "/addClassSession", method = RequestMethod.POST)
	public ResponseEntity<?> addClassSession(@RequestBody ClassSessionDTO classSessionDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = classSessionService.addClassSession(classSessionDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/classSessions")
	public ResponseEntity<ClassSessionPageDTO> getClassSessions(ClassSessionSearchDTO classSessionSearchDTO) {
 
		return classSessionService.getClassSessions(classSessionSearchDTO);
	}	

	@RequestMapping(value = "/updateClassSession", method = RequestMethod.POST)
	public ResponseEntity<?> updateClassSession(@RequestBody ClassSessionDTO classSessionDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = classSessionService.updateClassSession(classSessionDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
