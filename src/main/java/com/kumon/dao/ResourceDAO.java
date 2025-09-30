package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Resource;





public interface ResourceDAO extends GenericDAO<Resource, Integer> {
  
	List<Resource> findAll();
	






}


