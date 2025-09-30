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
import com.kumon.dao.SubjectDAO;
import com.kumon.domain.Subject;
import com.kumon.dto.SubjectDTO;
import com.kumon.dto.SubjectSearchDTO;
import com.kumon.dto.SubjectPageDTO;
import com.kumon.dto.SubjectConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.SubjectService;
import com.kumon.util.ControllerUtils;





@Service
public class SubjectServiceImpl extends GenericServiceImpl<Subject, Integer> implements SubjectService {

    private final static Logger logger = LoggerFactory.getLogger(SubjectServiceImpl.class);

	@Autowired
	SubjectDAO subjectDao;

	


	@Override
	public GenericDAO<Subject, Integer> getDAO() {
		return (GenericDAO<Subject, Integer>) subjectDao;
	}
	
	public List<Subject> findAll () {
		List<Subject> subjects = subjectDao.findAll();
		
		return subjects;	
		
	}

	public ResultDTO addSubject(SubjectDTO subjectDTO, RequestDTO requestDTO) {

		Subject subject = new Subject();

		subject.setSubjectId(subjectDTO.getSubjectId());


		subject.setName(subjectDTO.getName());


		subject.setDescription(subjectDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		subject = subjectDao.save(subject);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Subject> getAllSubjects(Pageable pageable) {
		return subjectDao.findAll(pageable);
	}

	public Page<Subject> getAllSubjects(Specification<Subject> spec, Pageable pageable) {
		return subjectDao.findAll(spec, pageable);
	}

	public ResponseEntity<SubjectPageDTO> getSubjects(SubjectSearchDTO subjectSearchDTO) {
	
			Integer subjectId = subjectSearchDTO.getSubjectId(); 
 			String name = subjectSearchDTO.getName(); 
 			String description = subjectSearchDTO.getDescription(); 
 			String sortBy = subjectSearchDTO.getSortBy();
			String sortOrder = subjectSearchDTO.getSortOrder();
			String searchQuery = subjectSearchDTO.getSearchQuery();
			Integer page = subjectSearchDTO.getPage();
			Integer size = subjectSearchDTO.getSize();

	        Specification<Subject> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, subjectId, "subjectId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Subject> subjects = this.getAllSubjects(spec, pageable);
		
		//System.out.println(String.valueOf(subjects.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(subjects.getTotalPages()));
		
		List<Subject> subjectsList = subjects.getContent();
		
		SubjectConvertCriteriaDTO convertCriteria = new SubjectConvertCriteriaDTO();
		List<SubjectDTO> subjectDTOs = this.convertSubjectsToSubjectDTOs(subjectsList,convertCriteria);
		
		SubjectPageDTO subjectPageDTO = new SubjectPageDTO();
		subjectPageDTO.setSubjects(subjectDTOs);
		subjectPageDTO.setTotalElements(subjects.getTotalElements());
		return ResponseEntity.ok(subjectPageDTO);
	}

	public List<SubjectDTO> convertSubjectsToSubjectDTOs(List<Subject> subjects, SubjectConvertCriteriaDTO convertCriteria) {
		
		List<SubjectDTO> subjectDTOs = new ArrayList<SubjectDTO>();
		
		for (Subject subject : subjects) {
			subjectDTOs.add(convertSubjectToSubjectDTO(subject,convertCriteria));
		}
		
		return subjectDTOs;

	}
	
	public SubjectDTO convertSubjectToSubjectDTO(Subject subject, SubjectConvertCriteriaDTO convertCriteria) {
		
		SubjectDTO subjectDTO = new SubjectDTO();
		
		subjectDTO.setSubjectId(subject.getSubjectId());

	
		subjectDTO.setName(subject.getName());

	
		subjectDTO.setDescription(subject.getDescription());

	

		
		return subjectDTO;
	}

	public ResultDTO updateSubject(SubjectDTO subjectDTO, RequestDTO requestDTO) {
		
		Subject subject = subjectDao.getById(subjectDTO.getSubjectId());

		subject.setSubjectId(ControllerUtils.setValue(subject.getSubjectId(), subjectDTO.getSubjectId()));

		subject.setName(ControllerUtils.setValue(subject.getName(), subjectDTO.getName()));

		subject.setDescription(ControllerUtils.setValue(subject.getDescription(), subjectDTO.getDescription()));



        subject = subjectDao.save(subject);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public SubjectDTO getSubjectDTOById(Integer subjectId) {
	
		Subject subject = subjectDao.getById(subjectId);
			
		
		SubjectConvertCriteriaDTO convertCriteria = new SubjectConvertCriteriaDTO();
		return(this.convertSubjectToSubjectDTO(subject,convertCriteria));
	}







}
