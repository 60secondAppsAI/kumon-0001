package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Instructor;





public interface InstructorDAO extends GenericDAO<Instructor, Integer> {
  
	List<Instructor> findAll();
	






}


