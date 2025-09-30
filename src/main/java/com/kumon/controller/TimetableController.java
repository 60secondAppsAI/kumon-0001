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

import com.kumon.domain.Timetable;
import com.kumon.dto.TimetableDTO;
import com.kumon.dto.TimetableSearchDTO;
import com.kumon.dto.TimetablePageDTO;
import com.kumon.service.TimetableService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/timetable")
@RestController
public class TimetableController {

	private final static Logger logger = LoggerFactory.getLogger(TimetableController.class);

	@Autowired
	TimetableService timetableService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Timetable> getAll() {

		List<Timetable> timetables = timetableService.findAll();
		
		return timetables;	
	}

	@GetMapping(value = "/{timetableId}")
	@ResponseBody
	public TimetableDTO getTimetable(@PathVariable Integer timetableId) {
		
		return (timetableService.getTimetableDTOById(timetableId));
	}

 	@RequestMapping(value = "/addTimetable", method = RequestMethod.POST)
	public ResponseEntity<?> addTimetable(@RequestBody TimetableDTO timetableDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = timetableService.addTimetable(timetableDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/timetables")
	public ResponseEntity<TimetablePageDTO> getTimetables(TimetableSearchDTO timetableSearchDTO) {
 
		return timetableService.getTimetables(timetableSearchDTO);
	}	

	@RequestMapping(value = "/updateTimetable", method = RequestMethod.POST)
	public ResponseEntity<?> updateTimetable(@RequestBody TimetableDTO timetableDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = timetableService.updateTimetable(timetableDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
