package com.kumon.dao;

import java.util.List;

import com.kumon.dao.GenericDAO;
import com.kumon.domain.Certificate;





public interface CertificateDAO extends GenericDAO<Certificate, Integer> {
  
	List<Certificate> findAll();
	






}


