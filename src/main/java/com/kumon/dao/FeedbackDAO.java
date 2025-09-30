package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Feedback;





public interface FeedbackDAO extends GenericDAO<Feedback, Integer> {
  
	List<Feedback> findAll();
	






}


