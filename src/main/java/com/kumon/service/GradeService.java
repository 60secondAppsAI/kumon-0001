package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Grade;
import com.kumon.dto.GradeDTO;
import com.kumon.dto.GradeSearchDTO;
import com.kumon.dto.GradePageDTO;
import com.kumon.dto.GradeConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface GradeService extends GenericService<Grade, Integer> {

	List<Grade> findAll();

	ResultDTO addGrade(GradeDTO gradeDTO, RequestDTO requestDTO);

	ResultDTO updateGrade(GradeDTO gradeDTO, RequestDTO requestDTO);

    Page<Grade> getAllGrades(Pageable pageable);

    Page<Grade> getAllGrades(Specification<Grade> spec, Pageable pageable);

	ResponseEntity<GradePageDTO> getGrades(GradeSearchDTO gradeSearchDTO);
	
	List<GradeDTO> convertGradesToGradeDTOs(List<Grade> grades, GradeConvertCriteriaDTO convertCriteria);

	GradeDTO getGradeDTOById(Integer gradeId);







}





