package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Subject;
import com.kumon.dto.SubjectDTO;
import com.kumon.dto.SubjectSearchDTO;
import com.kumon.dto.SubjectPageDTO;
import com.kumon.dto.SubjectConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SubjectService extends GenericService<Subject, Integer> {

	List<Subject> findAll();

	ResultDTO addSubject(SubjectDTO subjectDTO, RequestDTO requestDTO);

	ResultDTO updateSubject(SubjectDTO subjectDTO, RequestDTO requestDTO);

    Page<Subject> getAllSubjects(Pageable pageable);

    Page<Subject> getAllSubjects(Specification<Subject> spec, Pageable pageable);

	ResponseEntity<SubjectPageDTO> getSubjects(SubjectSearchDTO subjectSearchDTO);
	
	List<SubjectDTO> convertSubjectsToSubjectDTOs(List<Subject> subjects, SubjectConvertCriteriaDTO convertCriteria);

	SubjectDTO getSubjectDTOById(Integer subjectId);







}





