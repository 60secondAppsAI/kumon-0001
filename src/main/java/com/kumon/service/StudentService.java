package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Student;
import com.kumon.dto.StudentDTO;
import com.kumon.dto.StudentSearchDTO;
import com.kumon.dto.StudentPageDTO;
import com.kumon.dto.StudentConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface StudentService extends GenericService<Student, Integer> {

	List<Student> findAll();

	ResultDTO addStudent(StudentDTO studentDTO, RequestDTO requestDTO);

	ResultDTO updateStudent(StudentDTO studentDTO, RequestDTO requestDTO);

    Page<Student> getAllStudents(Pageable pageable);

    Page<Student> getAllStudents(Specification<Student> spec, Pageable pageable);

	ResponseEntity<StudentPageDTO> getStudents(StudentSearchDTO studentSearchDTO);
	
	List<StudentDTO> convertStudentsToStudentDTOs(List<Student> students, StudentConvertCriteriaDTO convertCriteria);

	StudentDTO getStudentDTOById(Integer studentId);







}





