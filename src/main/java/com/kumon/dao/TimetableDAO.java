package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Timetable;





public interface TimetableDAO extends GenericDAO<Timetable, Integer> {
  
	List<Timetable> findAll();
	






}


