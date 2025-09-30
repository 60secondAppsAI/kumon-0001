package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Course;





public interface CourseDAO extends GenericDAO<Course, Integer> {
  
	List<Course> findAll();
	






}


