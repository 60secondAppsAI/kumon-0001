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

import com.kumon.domain.Student;
import com.kumon.dto.StudentDTO;
import com.kumon.dto.StudentSearchDTO;
import com.kumon.dto.StudentPageDTO;
import com.kumon.service.StudentService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/student")
@RestController
public class StudentController {

	private final static Logger logger = LoggerFactory.getLogger(StudentController.class);

	@Autowired
	StudentService studentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Student> getAll() {

		List<Student> students = studentService.findAll();
		
		return students;	
	}

	@GetMapping(value = "/{studentId}")
	@ResponseBody
	public StudentDTO getStudent(@PathVariable Integer studentId) {
		
		return (studentService.getStudentDTOById(studentId));
	}

 	@RequestMapping(value = "/addStudent", method = RequestMethod.POST)
	public ResponseEntity<?> addStudent(@RequestBody StudentDTO studentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = studentService.addStudent(studentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/students")
	public ResponseEntity<StudentPageDTO> getStudents(StudentSearchDTO studentSearchDTO) {
 
		return studentService.getStudents(studentSearchDTO);
	}	

	@RequestMapping(value = "/updateStudent", method = RequestMethod.POST)
	public ResponseEntity<?> updateStudent(@RequestBody StudentDTO studentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = studentService.updateStudent(studentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
