package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Classroom;





public interface ClassroomDAO extends GenericDAO<Classroom, Integer> {
  
	List<Classroom> findAll();
	






}


