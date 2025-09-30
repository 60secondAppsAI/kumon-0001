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

import com.kumon.domain.LessonPlan;
import com.kumon.dto.LessonPlanDTO;
import com.kumon.dto.LessonPlanSearchDTO;
import com.kumon.dto.LessonPlanPageDTO;
import com.kumon.service.LessonPlanService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/lessonPlan")
@RestController
public class LessonPlanController {

	private final static Logger logger = LoggerFactory.getLogger(LessonPlanController.class);

	@Autowired
	LessonPlanService lessonPlanService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<LessonPlan> getAll() {

		List<LessonPlan> lessonPlans = lessonPlanService.findAll();
		
		return lessonPlans;	
	}

	@GetMapping(value = "/{lessonPlanId}")
	@ResponseBody
	public LessonPlanDTO getLessonPlan(@PathVariable Integer lessonPlanId) {
		
		return (lessonPlanService.getLessonPlanDTOById(lessonPlanId));
	}

 	@RequestMapping(value = "/addLessonPlan", method = RequestMethod.POST)
	public ResponseEntity<?> addLessonPlan(@RequestBody LessonPlanDTO lessonPlanDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = lessonPlanService.addLessonPlan(lessonPlanDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/lessonPlans")
	public ResponseEntity<LessonPlanPageDTO> getLessonPlans(LessonPlanSearchDTO lessonPlanSearchDTO) {
 
		return lessonPlanService.getLessonPlans(lessonPlanSearchDTO);
	}	

	@RequestMapping(value = "/updateLessonPlan", method = RequestMethod.POST)
	public ResponseEntity<?> updateLessonPlan(@RequestBody LessonPlanDTO lessonPlanDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = lessonPlanService.updateLessonPlan(lessonPlanDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
