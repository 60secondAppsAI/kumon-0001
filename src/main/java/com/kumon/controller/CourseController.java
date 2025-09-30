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

import com.kumon.domain.Course;
import com.kumon.dto.CourseDTO;
import com.kumon.dto.CourseSearchDTO;
import com.kumon.dto.CoursePageDTO;
import com.kumon.service.CourseService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/course")
@RestController
public class CourseController {

	private final static Logger logger = LoggerFactory.getLogger(CourseController.class);

	@Autowired
	CourseService courseService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Course> getAll() {

		List<Course> courses = courseService.findAll();
		
		return courses;	
	}

	@GetMapping(value = "/{courseId}")
	@ResponseBody
	public CourseDTO getCourse(@PathVariable Integer courseId) {
		
		return (courseService.getCourseDTOById(courseId));
	}

 	@RequestMapping(value = "/addCourse", method = RequestMethod.POST)
	public ResponseEntity<?> addCourse(@RequestBody CourseDTO courseDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = courseService.addCourse(courseDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/courses")
	public ResponseEntity<CoursePageDTO> getCourses(CourseSearchDTO courseSearchDTO) {
 
		return courseService.getCourses(courseSearchDTO);
	}	

	@RequestMapping(value = "/updateCourse", method = RequestMethod.POST)
	public ResponseEntity<?> updateCourse(@RequestBody CourseDTO courseDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = courseService.updateCourse(courseDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
