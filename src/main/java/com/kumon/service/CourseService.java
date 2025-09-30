package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Course;
import com.kumon.dto.CourseDTO;
import com.kumon.dto.CourseSearchDTO;
import com.kumon.dto.CoursePageDTO;
import com.kumon.dto.CourseConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CourseService extends GenericService<Course, Integer> {

	List<Course> findAll();

	ResultDTO addCourse(CourseDTO courseDTO, RequestDTO requestDTO);

	ResultDTO updateCourse(CourseDTO courseDTO, RequestDTO requestDTO);

    Page<Course> getAllCourses(Pageable pageable);

    Page<Course> getAllCourses(Specification<Course> spec, Pageable pageable);

	ResponseEntity<CoursePageDTO> getCourses(CourseSearchDTO courseSearchDTO);
	
	List<CourseDTO> convertCoursesToCourseDTOs(List<Course> courses, CourseConvertCriteriaDTO convertCriteria);

	CourseDTO getCourseDTOById(Integer courseId);







}





