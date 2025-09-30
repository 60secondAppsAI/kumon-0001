package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Enrollment;
import com.kumon.dto.EnrollmentDTO;
import com.kumon.dto.EnrollmentSearchDTO;
import com.kumon.dto.EnrollmentPageDTO;
import com.kumon.dto.EnrollmentConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface EnrollmentService extends GenericService<Enrollment, Integer> {

	List<Enrollment> findAll();

	ResultDTO addEnrollment(EnrollmentDTO enrollmentDTO, RequestDTO requestDTO);

	ResultDTO updateEnrollment(EnrollmentDTO enrollmentDTO, RequestDTO requestDTO);

    Page<Enrollment> getAllEnrollments(Pageable pageable);

    Page<Enrollment> getAllEnrollments(Specification<Enrollment> spec, Pageable pageable);

	ResponseEntity<EnrollmentPageDTO> getEnrollments(EnrollmentSearchDTO enrollmentSearchDTO);
	
	List<EnrollmentDTO> convertEnrollmentsToEnrollmentDTOs(List<Enrollment> enrollments, EnrollmentConvertCriteriaDTO convertCriteria);

	EnrollmentDTO getEnrollmentDTOById(Integer enrollmentId);







}





