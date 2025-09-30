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
import com.kumon.dao.GradeDAO;
import com.kumon.domain.Grade;
import com.kumon.dto.GradeDTO;
import com.kumon.dto.GradeSearchDTO;
import com.kumon.dto.GradePageDTO;
import com.kumon.dto.GradeConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.GradeService;
import com.kumon.util.ControllerUtils;





@Service
public class GradeServiceImpl extends GenericServiceImpl<Grade, Integer> implements GradeService {

    private final static Logger logger = LoggerFactory.getLogger(GradeServiceImpl.class);

	@Autowired
	GradeDAO gradeDao;

	


	@Override
	public GenericDAO<Grade, Integer> getDAO() {
		return (GenericDAO<Grade, Integer>) gradeDao;
	}
	
	public List<Grade> findAll () {
		List<Grade> grades = gradeDao.findAll();
		
		return grades;	
		
	}

	public ResultDTO addGrade(GradeDTO gradeDTO, RequestDTO requestDTO) {

		Grade grade = new Grade();

		grade.setGradeId(gradeDTO.getGradeId());


		grade.setScore(gradeDTO.getScore());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		grade = gradeDao.save(grade);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Grade> getAllGrades(Pageable pageable) {
		return gradeDao.findAll(pageable);
	}

	public Page<Grade> getAllGrades(Specification<Grade> spec, Pageable pageable) {
		return gradeDao.findAll(spec, pageable);
	}

	public ResponseEntity<GradePageDTO> getGrades(GradeSearchDTO gradeSearchDTO) {
	
			Integer gradeId = gradeSearchDTO.getGradeId(); 
  			String sortBy = gradeSearchDTO.getSortBy();
			String sortOrder = gradeSearchDTO.getSortOrder();
			String searchQuery = gradeSearchDTO.getSearchQuery();
			Integer page = gradeSearchDTO.getPage();
			Integer size = gradeSearchDTO.getSize();

	        Specification<Grade> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, gradeId, "gradeId"); 
			
			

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

		Page<Grade> grades = this.getAllGrades(spec, pageable);
		
		//System.out.println(String.valueOf(grades.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(grades.getTotalPages()));
		
		List<Grade> gradesList = grades.getContent();
		
		GradeConvertCriteriaDTO convertCriteria = new GradeConvertCriteriaDTO();
		List<GradeDTO> gradeDTOs = this.convertGradesToGradeDTOs(gradesList,convertCriteria);
		
		GradePageDTO gradePageDTO = new GradePageDTO();
		gradePageDTO.setGrades(gradeDTOs);
		gradePageDTO.setTotalElements(grades.getTotalElements());
		return ResponseEntity.ok(gradePageDTO);
	}

	public List<GradeDTO> convertGradesToGradeDTOs(List<Grade> grades, GradeConvertCriteriaDTO convertCriteria) {
		
		List<GradeDTO> gradeDTOs = new ArrayList<GradeDTO>();
		
		for (Grade grade : grades) {
			gradeDTOs.add(convertGradeToGradeDTO(grade,convertCriteria));
		}
		
		return gradeDTOs;

	}
	
	public GradeDTO convertGradeToGradeDTO(Grade grade, GradeConvertCriteriaDTO convertCriteria) {
		
		GradeDTO gradeDTO = new GradeDTO();
		
		gradeDTO.setGradeId(grade.getGradeId());

	
		gradeDTO.setScore(grade.getScore());

	

		
		return gradeDTO;
	}

	public ResultDTO updateGrade(GradeDTO gradeDTO, RequestDTO requestDTO) {
		
		Grade grade = gradeDao.getById(gradeDTO.getGradeId());

		grade.setGradeId(ControllerUtils.setValue(grade.getGradeId(), gradeDTO.getGradeId()));

		grade.setScore(ControllerUtils.setValue(grade.getScore(), gradeDTO.getScore()));



        grade = gradeDao.save(grade);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public GradeDTO getGradeDTOById(Integer gradeId) {
	
		Grade grade = gradeDao.getById(gradeId);
			
		
		GradeConvertCriteriaDTO convertCriteria = new GradeConvertCriteriaDTO();
		return(this.convertGradeToGradeDTO(grade,convertCriteria));
	}







}
