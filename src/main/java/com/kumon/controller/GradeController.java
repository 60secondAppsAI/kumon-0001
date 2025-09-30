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

import com.kumon.domain.Grade;
import com.kumon.dto.GradeDTO;
import com.kumon.dto.GradeSearchDTO;
import com.kumon.dto.GradePageDTO;
import com.kumon.service.GradeService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/grade")
@RestController
public class GradeController {

	private final static Logger logger = LoggerFactory.getLogger(GradeController.class);

	@Autowired
	GradeService gradeService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Grade> getAll() {

		List<Grade> grades = gradeService.findAll();
		
		return grades;	
	}

	@GetMapping(value = "/{gradeId}")
	@ResponseBody
	public GradeDTO getGrade(@PathVariable Integer gradeId) {
		
		return (gradeService.getGradeDTOById(gradeId));
	}

 	@RequestMapping(value = "/addGrade", method = RequestMethod.POST)
	public ResponseEntity<?> addGrade(@RequestBody GradeDTO gradeDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = gradeService.addGrade(gradeDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/grades")
	public ResponseEntity<GradePageDTO> getGrades(GradeSearchDTO gradeSearchDTO) {
 
		return gradeService.getGrades(gradeSearchDTO);
	}	

	@RequestMapping(value = "/updateGrade", method = RequestMethod.POST)
	public ResponseEntity<?> updateGrade(@RequestBody GradeDTO gradeDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = gradeService.updateGrade(gradeDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
