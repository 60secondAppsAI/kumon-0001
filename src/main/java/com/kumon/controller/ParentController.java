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

import com.kumon.domain.Parent;
import com.kumon.dto.ParentDTO;
import com.kumon.dto.ParentSearchDTO;
import com.kumon.dto.ParentPageDTO;
import com.kumon.service.ParentService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/parent")
@RestController
public class ParentController {

	private final static Logger logger = LoggerFactory.getLogger(ParentController.class);

	@Autowired
	ParentService parentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Parent> getAll() {

		List<Parent> parents = parentService.findAll();
		
		return parents;	
	}

	@GetMapping(value = "/{parentId}")
	@ResponseBody
	public ParentDTO getParent(@PathVariable Integer parentId) {
		
		return (parentService.getParentDTOById(parentId));
	}

 	@RequestMapping(value = "/addParent", method = RequestMethod.POST)
	public ResponseEntity<?> addParent(@RequestBody ParentDTO parentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = parentService.addParent(parentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/parents")
	public ResponseEntity<ParentPageDTO> getParents(ParentSearchDTO parentSearchDTO) {
 
		return parentService.getParents(parentSearchDTO);
	}	

	@RequestMapping(value = "/updateParent", method = RequestMethod.POST)
	public ResponseEntity<?> updateParent(@RequestBody ParentDTO parentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = parentService.updateParent(parentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
