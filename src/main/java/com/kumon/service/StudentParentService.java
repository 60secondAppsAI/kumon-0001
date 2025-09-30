package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.StudentParent;
import com.kumon.dto.StudentParentDTO;
import com.kumon.dto.StudentParentSearchDTO;
import com.kumon.dto.StudentParentPageDTO;
import com.kumon.dto.StudentParentConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface StudentParentService extends GenericService<StudentParent, Integer> {

	List<StudentParent> findAll();

	ResultDTO addStudentParent(StudentParentDTO studentParentDTO, RequestDTO requestDTO);

	ResultDTO updateStudentParent(StudentParentDTO studentParentDTO, RequestDTO requestDTO);

    Page<StudentParent> getAllStudentParents(Pageable pageable);

    Page<StudentParent> getAllStudentParents(Specification<StudentParent> spec, Pageable pageable);

	ResponseEntity<StudentParentPageDTO> getStudentParents(StudentParentSearchDTO studentParentSearchDTO);
	
	List<StudentParentDTO> convertStudentParentsToStudentParentDTOs(List<StudentParent> studentParents, StudentParentConvertCriteriaDTO convertCriteria);

	StudentParentDTO getStudentParentDTOById(Integer studentParentId);







}





