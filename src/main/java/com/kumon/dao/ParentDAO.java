package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Parent;





public interface ParentDAO extends GenericDAO<Parent, Integer> {
  
	List<Parent> findAll();
	






}


