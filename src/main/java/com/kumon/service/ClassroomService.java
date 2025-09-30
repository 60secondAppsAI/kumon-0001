package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Classroom;
import com.kumon.dto.ClassroomDTO;
import com.kumon.dto.ClassroomSearchDTO;
import com.kumon.dto.ClassroomPageDTO;
import com.kumon.dto.ClassroomConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ClassroomService extends GenericService<Classroom, Integer> {

	List<Classroom> findAll();

	ResultDTO addClassroom(ClassroomDTO classroomDTO, RequestDTO requestDTO);

	ResultDTO updateClassroom(ClassroomDTO classroomDTO, RequestDTO requestDTO);

    Page<Classroom> getAllClassrooms(Pageable pageable);

    Page<Classroom> getAllClassrooms(Specification<Classroom> spec, Pageable pageable);

	ResponseEntity<ClassroomPageDTO> getClassrooms(ClassroomSearchDTO classroomSearchDTO);
	
	List<ClassroomDTO> convertClassroomsToClassroomDTOs(List<Classroom> classrooms, ClassroomConvertCriteriaDTO convertCriteria);

	ClassroomDTO getClassroomDTOById(Integer classroomId);







}





