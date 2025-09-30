package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Enrollment;





public interface EnrollmentDAO extends GenericDAO<Enrollment, Integer> {
  
	List<Enrollment> findAll();
	






}


