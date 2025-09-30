package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.StudentParent;





public interface StudentParentDAO extends GenericDAO<StudentParent, Integer> {
  
	List<StudentParent> findAll();
	






}


