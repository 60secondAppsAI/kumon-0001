package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.ClassSession;
import com.kumon.dto.ClassSessionDTO;
import com.kumon.dto.ClassSessionSearchDTO;
import com.kumon.dto.ClassSessionPageDTO;
import com.kumon.dto.ClassSessionConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ClassSessionService extends GenericService<ClassSession, Integer> {

	List<ClassSession> findAll();

	ResultDTO addClassSession(ClassSessionDTO classSessionDTO, RequestDTO requestDTO);

	ResultDTO updateClassSession(ClassSessionDTO classSessionDTO, RequestDTO requestDTO);

    Page<ClassSession> getAllClassSessions(Pageable pageable);

    Page<ClassSession> getAllClassSessions(Specification<ClassSession> spec, Pageable pageable);

	ResponseEntity<ClassSessionPageDTO> getClassSessions(ClassSessionSearchDTO classSessionSearchDTO);
	
	List<ClassSessionDTO> convertClassSessionsToClassSessionDTOs(List<ClassSession> classSessions, ClassSessionConvertCriteriaDTO convertCriteria);

	ClassSessionDTO getClassSessionDTOById(Integer classSessionId);







}





