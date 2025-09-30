package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Assignment;





public interface AssignmentDAO extends GenericDAO<Assignment, Integer> {
  
	List<Assignment> findAll();
	






}


