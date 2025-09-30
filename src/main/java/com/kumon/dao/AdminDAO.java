package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Admin;





public interface AdminDAO extends GenericDAO<Admin, Integer> {
  
	List<Admin> findAll();
	






}


