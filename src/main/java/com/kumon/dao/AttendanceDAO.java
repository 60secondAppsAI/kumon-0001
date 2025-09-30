package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Attendance;





public interface AttendanceDAO extends GenericDAO<Attendance, Integer> {
  
	List<Attendance> findAll();
	






}


