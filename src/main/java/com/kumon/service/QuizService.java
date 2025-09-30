package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Quiz;
import com.kumon.dto.QuizDTO;
import com.kumon.dto.QuizSearchDTO;
import com.kumon.dto.QuizPageDTO;
import com.kumon.dto.QuizConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface QuizService extends GenericService<Quiz, Integer> {

	List<Quiz> findAll();

	ResultDTO addQuiz(QuizDTO quizDTO, RequestDTO requestDTO);

	ResultDTO updateQuiz(QuizDTO quizDTO, RequestDTO requestDTO);

    Page<Quiz> getAllQuizs(Pageable pageable);

    Page<Quiz> getAllQuizs(Specification<Quiz> spec, Pageable pageable);

	ResponseEntity<QuizPageDTO> getQuizs(QuizSearchDTO quizSearchDTO);
	
	List<QuizDTO> convertQuizsToQuizDTOs(List<Quiz> quizs, QuizConvertCriteriaDTO convertCriteria);

	QuizDTO getQuizDTOById(Integer quizId);







}





