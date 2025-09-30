package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Student;





public interface StudentDAO extends GenericDAO<Student, Integer> {
  
	List<Student> findAll();
	






}


