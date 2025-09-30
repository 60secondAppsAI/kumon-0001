package com.kumon.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kumon.dao.GenericDAO;
import com.kumon.service.GenericService;
import com.kumon.service.impl.GenericServiceImpl;
import com.kumon.dao.ClassSessionDAO;
import com.kumon.domain.ClassSession;
import com.kumon.dto.ClassSessionDTO;
import com.kumon.dto.ClassSessionSearchDTO;
import com.kumon.dto.ClassSessionPageDTO;
import com.kumon.dto.ClassSessionConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.ClassSessionService;
import com.kumon.util.ControllerUtils;





@Service
public class ClassSessionServiceImpl extends GenericServiceImpl<ClassSession, Integer> implements ClassSessionService {

    private final static Logger logger = LoggerFactory.getLogger(ClassSessionServiceImpl.class);

	@Autowired
	ClassSessionDAO classSessionDao;

	


	@Override
	public GenericDAO<ClassSession, Integer> getDAO() {
		return (GenericDAO<ClassSession, Integer>) classSessionDao;
	}
	
	public List<ClassSession> findAll () {
		List<ClassSession> classSessions = classSessionDao.findAll();
		
		return classSessions;	
		
	}

	public ResultDTO addClassSession(ClassSessionDTO classSessionDTO, RequestDTO requestDTO) {

		ClassSession classSession = new ClassSession();

		classSession.setClassSessionId(classSessionDTO.getClassSessionId());


		classSession.setSessionDate(classSessionDTO.getSessionDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		classSession = classSessionDao.save(classSession);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ClassSession> getAllClassSessions(Pageable pageable) {
		return classSessionDao.findAll(pageable);
	}

	public Page<ClassSession> getAllClassSessions(Specification<ClassSession> spec, Pageable pageable) {
		return classSessionDao.findAll(spec, pageable);
	}

	public ResponseEntity<ClassSessionPageDTO> getClassSessions(ClassSessionSearchDTO classSessionSearchDTO) {
	
			Integer classSessionId = classSessionSearchDTO.getClassSessionId(); 
   			String sortBy = classSessionSearchDTO.getSortBy();
			String sortOrder = classSessionSearchDTO.getSortOrder();
			String searchQuery = classSessionSearchDTO.getSearchQuery();
			Integer page = classSessionSearchDTO.getPage();
			Integer size = classSessionSearchDTO.getSize();

	        Specification<ClassSession> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, classSessionId, "classSessionId"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<ClassSession> classSessions = this.getAllClassSessions(spec, pageable);
		
		//System.out.println(String.valueOf(classSessions.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(classSessions.getTotalPages()));
		
		List<ClassSession> classSessionsList = classSessions.getContent();
		
		ClassSessionConvertCriteriaDTO convertCriteria = new ClassSessionConvertCriteriaDTO();
		List<ClassSessionDTO> classSessionDTOs = this.convertClassSessionsToClassSessionDTOs(classSessionsList,convertCriteria);
		
		ClassSessionPageDTO classSessionPageDTO = new ClassSessionPageDTO();
		classSessionPageDTO.setClassSessions(classSessionDTOs);
		classSessionPageDTO.setTotalElements(classSessions.getTotalElements());
		return ResponseEntity.ok(classSessionPageDTO);
	}

	public List<ClassSessionDTO> convertClassSessionsToClassSessionDTOs(List<ClassSession> classSessions, ClassSessionConvertCriteriaDTO convertCriteria) {
		
		List<ClassSessionDTO> classSessionDTOs = new ArrayList<ClassSessionDTO>();
		
		for (ClassSession classSession : classSessions) {
			classSessionDTOs.add(convertClassSessionToClassSessionDTO(classSession,convertCriteria));
		}
		
		return classSessionDTOs;

	}
	
	public ClassSessionDTO convertClassSessionToClassSessionDTO(ClassSession classSession, ClassSessionConvertCriteriaDTO convertCriteria) {
		
		ClassSessionDTO classSessionDTO = new ClassSessionDTO();
		
		classSessionDTO.setClassSessionId(classSession.getClassSessionId());

	
		classSessionDTO.setSessionDate(classSession.getSessionDate());

	

		
		return classSessionDTO;
	}

	public ResultDTO updateClassSession(ClassSessionDTO classSessionDTO, RequestDTO requestDTO) {
		
		ClassSession classSession = classSessionDao.getById(classSessionDTO.getClassSessionId());

		classSession.setClassSessionId(ControllerUtils.setValue(classSession.getClassSessionId(), classSessionDTO.getClassSessionId()));

		classSession.setSessionDate(ControllerUtils.setValue(classSession.getSessionDate(), classSessionDTO.getSessionDate()));



        classSession = classSessionDao.save(classSession);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ClassSessionDTO getClassSessionDTOById(Integer classSessionId) {
	
		ClassSession classSession = classSessionDao.getById(classSessionId);
			
		
		ClassSessionConvertCriteriaDTO convertCriteria = new ClassSessionConvertCriteriaDTO();
		return(this.convertClassSessionToClassSessionDTO(classSession,convertCriteria));
	}







}
