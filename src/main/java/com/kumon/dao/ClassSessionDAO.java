package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.ClassSession;





public interface ClassSessionDAO extends GenericDAO<ClassSession, Integer> {
  
	List<ClassSession> findAll();
	






}


