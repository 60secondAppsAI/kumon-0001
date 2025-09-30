package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Subject;





public interface SubjectDAO extends GenericDAO<Subject, Integer> {
  
	List<Subject> findAll();
	






}


