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

import com.kumon.domain.Quiz;
import com.kumon.dto.QuizDTO;
import com.kumon.dto.QuizSearchDTO;
import com.kumon.dto.QuizPageDTO;
import com.kumon.service.QuizService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/quiz")
@RestController
public class QuizController {

	private final static Logger logger = LoggerFactory.getLogger(QuizController.class);

	@Autowired
	QuizService quizService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Quiz> getAll() {

		List<Quiz> quizs = quizService.findAll();
		
		return quizs;	
	}

	@GetMapping(value = "/{quizId}")
	@ResponseBody
	public QuizDTO getQuiz(@PathVariable Integer quizId) {
		
		return (quizService.getQuizDTOById(quizId));
	}

 	@RequestMapping(value = "/addQuiz", method = RequestMethod.POST)
	public ResponseEntity<?> addQuiz(@RequestBody QuizDTO quizDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = quizService.addQuiz(quizDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/quizs")
	public ResponseEntity<QuizPageDTO> getQuizs(QuizSearchDTO quizSearchDTO) {
 
		return quizService.getQuizs(quizSearchDTO);
	}	

	@RequestMapping(value = "/updateQuiz", method = RequestMethod.POST)
	public ResponseEntity<?> updateQuiz(@RequestBody QuizDTO quizDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = quizService.updateQuiz(quizDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
