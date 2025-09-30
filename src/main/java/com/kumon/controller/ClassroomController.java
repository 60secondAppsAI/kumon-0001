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

import com.kumon.domain.Classroom;
import com.kumon.dto.ClassroomDTO;
import com.kumon.dto.ClassroomSearchDTO;
import com.kumon.dto.ClassroomPageDTO;
import com.kumon.service.ClassroomService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/classroom")
@RestController
public class ClassroomController {

	private final static Logger logger = LoggerFactory.getLogger(ClassroomController.class);

	@Autowired
	ClassroomService classroomService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Classroom> getAll() {

		List<Classroom> classrooms = classroomService.findAll();
		
		return classrooms;	
	}

	@GetMapping(value = "/{classroomId}")
	@ResponseBody
	public ClassroomDTO getClassroom(@PathVariable Integer classroomId) {
		
		return (classroomService.getClassroomDTOById(classroomId));
	}

 	@RequestMapping(value = "/addClassroom", method = RequestMethod.POST)
	public ResponseEntity<?> addClassroom(@RequestBody ClassroomDTO classroomDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = classroomService.addClassroom(classroomDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/classrooms")
	public ResponseEntity<ClassroomPageDTO> getClassrooms(ClassroomSearchDTO classroomSearchDTO) {
 
		return classroomService.getClassrooms(classroomSearchDTO);
	}	

	@RequestMapping(value = "/updateClassroom", method = RequestMethod.POST)
	public ResponseEntity<?> updateClassroom(@RequestBody ClassroomDTO classroomDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = classroomService.updateClassroom(classroomDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
