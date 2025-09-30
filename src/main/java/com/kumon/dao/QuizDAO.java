package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Quiz;





public interface QuizDAO extends GenericDAO<Quiz, Integer> {
  
	List<Quiz> findAll();
	






}


