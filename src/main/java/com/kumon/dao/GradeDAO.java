package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Grade;





public interface GradeDAO extends GenericDAO<Grade, Integer> {
  
	List<Grade> findAll();
	






}


