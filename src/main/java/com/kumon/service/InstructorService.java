package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Instructor;
import com.kumon.dto.InstructorDTO;
import com.kumon.dto.InstructorSearchDTO;
import com.kumon.dto.InstructorPageDTO;
import com.kumon.dto.InstructorConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface InstructorService extends GenericService<Instructor, Integer> {

	List<Instructor> findAll();

	ResultDTO addInstructor(InstructorDTO instructorDTO, RequestDTO requestDTO);

	ResultDTO updateInstructor(InstructorDTO instructorDTO, RequestDTO requestDTO);

    Page<Instructor> getAllInstructors(Pageable pageable);

    Page<Instructor> getAllInstructors(Specification<Instructor> spec, Pageable pageable);

	ResponseEntity<InstructorPageDTO> getInstructors(InstructorSearchDTO instructorSearchDTO);
	
	List<InstructorDTO> convertInstructorsToInstructorDTOs(List<Instructor> instructors, InstructorConvertCriteriaDTO convertCriteria);

	InstructorDTO getInstructorDTOById(Integer instructorId);







}





