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

import com.kumon.domain.Attendance;
import com.kumon.dto.AttendanceDTO;
import com.kumon.dto.AttendanceSearchDTO;
import com.kumon.dto.AttendancePageDTO;
import com.kumon.service.AttendanceService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/attendance")
@RestController
public class AttendanceController {

	private final static Logger logger = LoggerFactory.getLogger(AttendanceController.class);

	@Autowired
	AttendanceService attendanceService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Attendance> getAll() {

		List<Attendance> attendances = attendanceService.findAll();
		
		return attendances;	
	}

	@GetMapping(value = "/{attendanceId}")
	@ResponseBody
	public AttendanceDTO getAttendance(@PathVariable Integer attendanceId) {
		
		return (attendanceService.getAttendanceDTOById(attendanceId));
	}

 	@RequestMapping(value = "/addAttendance", method = RequestMethod.POST)
	public ResponseEntity<?> addAttendance(@RequestBody AttendanceDTO attendanceDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = attendanceService.addAttendance(attendanceDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/attendances")
	public ResponseEntity<AttendancePageDTO> getAttendances(AttendanceSearchDTO attendanceSearchDTO) {
 
		return attendanceService.getAttendances(attendanceSearchDTO);
	}	

	@RequestMapping(value = "/updateAttendance", method = RequestMethod.POST)
	public ResponseEntity<?> updateAttendance(@RequestBody AttendanceDTO attendanceDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = attendanceService.updateAttendance(attendanceDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
