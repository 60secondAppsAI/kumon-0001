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

import com.kumon.domain.Instructor;
import com.kumon.dto.InstructorDTO;
import com.kumon.dto.InstructorSearchDTO;
import com.kumon.dto.InstructorPageDTO;
import com.kumon.service.InstructorService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/instructor")
@RestController
public class InstructorController {

	private final static Logger logger = LoggerFactory.getLogger(InstructorController.class);

	@Autowired
	InstructorService instructorService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Instructor> getAll() {

		List<Instructor> instructors = instructorService.findAll();
		
		return instructors;	
	}

	@GetMapping(value = "/{instructorId}")
	@ResponseBody
	public InstructorDTO getInstructor(@PathVariable Integer instructorId) {
		
		return (instructorService.getInstructorDTOById(instructorId));
	}

 	@RequestMapping(value = "/addInstructor", method = RequestMethod.POST)
	public ResponseEntity<?> addInstructor(@RequestBody InstructorDTO instructorDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = instructorService.addInstructor(instructorDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/instructors")
	public ResponseEntity<InstructorPageDTO> getInstructors(InstructorSearchDTO instructorSearchDTO) {
 
		return instructorService.getInstructors(instructorSearchDTO);
	}	

	@RequestMapping(value = "/updateInstructor", method = RequestMethod.POST)
	public ResponseEntity<?> updateInstructor(@RequestBody InstructorDTO instructorDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = instructorService.updateInstructor(instructorDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
