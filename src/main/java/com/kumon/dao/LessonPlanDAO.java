package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.LessonPlan;





public interface LessonPlanDAO extends GenericDAO<LessonPlan, Integer> {
  
	List<LessonPlan> findAll();
	






}


