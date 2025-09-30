package com.kumon.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kumon.dao.GenericDAO;
import com.kumon.service.GenericService;
import com.kumon.service.impl.GenericServiceImpl;
import com.kumon.dao.QuizDAO;
import com.kumon.domain.Quiz;
import com.kumon.dto.QuizDTO;
import com.kumon.dto.QuizSearchDTO;
import com.kumon.dto.QuizPageDTO;
import com.kumon.dto.QuizConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.QuizService;
import com.kumon.util.ControllerUtils;





@Service
public class QuizServiceImpl extends GenericServiceImpl<Quiz, Integer> implements QuizService {

    private final static Logger logger = LoggerFactory.getLogger(QuizServiceImpl.class);

	@Autowired
	QuizDAO quizDao;

	


	@Override
	public GenericDAO<Quiz, Integer> getDAO() {
		return (GenericDAO<Quiz, Integer>) quizDao;
	}
	
	public List<Quiz> findAll () {
		List<Quiz> quizs = quizDao.findAll();
		
		return quizs;	
		
	}

	public ResultDTO addQuiz(QuizDTO quizDTO, RequestDTO requestDTO) {

		Quiz quiz = new Quiz();

		quiz.setQuizId(quizDTO.getQuizId());


		quiz.setTitle(quizDTO.getTitle());


		quiz.setDate(quizDTO.getDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		quiz = quizDao.save(quiz);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Quiz> getAllQuizs(Pageable pageable) {
		return quizDao.findAll(pageable);
	}

	public Page<Quiz> getAllQuizs(Specification<Quiz> spec, Pageable pageable) {
		return quizDao.findAll(spec, pageable);
	}

	public ResponseEntity<QuizPageDTO> getQuizs(QuizSearchDTO quizSearchDTO) {
	
			Integer quizId = quizSearchDTO.getQuizId(); 
 			String title = quizSearchDTO.getTitle(); 
   			String sortBy = quizSearchDTO.getSortBy();
			String sortOrder = quizSearchDTO.getSortOrder();
			String searchQuery = quizSearchDTO.getSearchQuery();
			Integer page = quizSearchDTO.getPage();
			Integer size = quizSearchDTO.getSize();

	        Specification<Quiz> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, quizId, "quizId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, title, "title"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("title")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Quiz> quizs = this.getAllQuizs(spec, pageable);
		
		//System.out.println(String.valueOf(quizs.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(quizs.getTotalPages()));
		
		List<Quiz> quizsList = quizs.getContent();
		
		QuizConvertCriteriaDTO convertCriteria = new QuizConvertCriteriaDTO();
		List<QuizDTO> quizDTOs = this.convertQuizsToQuizDTOs(quizsList,convertCriteria);
		
		QuizPageDTO quizPageDTO = new QuizPageDTO();
		quizPageDTO.setQuizs(quizDTOs);
		quizPageDTO.setTotalElements(quizs.getTotalElements());
		return ResponseEntity.ok(quizPageDTO);
	}

	public List<QuizDTO> convertQuizsToQuizDTOs(List<Quiz> quizs, QuizConvertCriteriaDTO convertCriteria) {
		
		List<QuizDTO> quizDTOs = new ArrayList<QuizDTO>();
		
		for (Quiz quiz : quizs) {
			quizDTOs.add(convertQuizToQuizDTO(quiz,convertCriteria));
		}
		
		return quizDTOs;

	}
	
	public QuizDTO convertQuizToQuizDTO(Quiz quiz, QuizConvertCriteriaDTO convertCriteria) {
		
		QuizDTO quizDTO = new QuizDTO();
		
		quizDTO.setQuizId(quiz.getQuizId());

	
		quizDTO.setTitle(quiz.getTitle());

	
		quizDTO.setDate(quiz.getDate());

	

		
		return quizDTO;
	}

	public ResultDTO updateQuiz(QuizDTO quizDTO, RequestDTO requestDTO) {
		
		Quiz quiz = quizDao.getById(quizDTO.getQuizId());

		quiz.setQuizId(ControllerUtils.setValue(quiz.getQuizId(), quizDTO.getQuizId()));

		quiz.setTitle(ControllerUtils.setValue(quiz.getTitle(), quizDTO.getTitle()));

		quiz.setDate(ControllerUtils.setValue(quiz.getDate(), quizDTO.getDate()));



        quiz = quizDao.save(quiz);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public QuizDTO getQuizDTOById(Integer quizId) {
	
		Quiz quiz = quizDao.getById(quizId);
			
		
		QuizConvertCriteriaDTO convertCriteria = new QuizConvertCriteriaDTO();
		return(this.convertQuizToQuizDTO(quiz,convertCriteria));
	}







}
