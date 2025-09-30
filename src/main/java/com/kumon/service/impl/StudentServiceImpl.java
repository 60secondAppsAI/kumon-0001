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
import com.kumon.dao.StudentDAO;
import com.kumon.domain.Student;
import com.kumon.dto.StudentDTO;
import com.kumon.dto.StudentSearchDTO;
import com.kumon.dto.StudentPageDTO;
import com.kumon.dto.StudentConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.StudentService;
import com.kumon.util.ControllerUtils;





@Service
public class StudentServiceImpl extends GenericServiceImpl<Student, Integer> implements StudentService {

    private final static Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);

	@Autowired
	StudentDAO studentDao;

	


	@Override
	public GenericDAO<Student, Integer> getDAO() {
		return (GenericDAO<Student, Integer>) studentDao;
	}
	
	public List<Student> findAll () {
		List<Student> students = studentDao.findAll();
		
		return students;	
		
	}

	public ResultDTO addStudent(StudentDTO studentDTO, RequestDTO requestDTO) {

		Student student = new Student();

		student.setStudentId(studentDTO.getStudentId());


		student.setName(studentDTO.getName());


		student.setAge(studentDTO.getAge());


		student.setContactNumber(studentDTO.getContactNumber());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		student = studentDao.save(student);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Student> getAllStudents(Pageable pageable) {
		return studentDao.findAll(pageable);
	}

	public Page<Student> getAllStudents(Specification<Student> spec, Pageable pageable) {
		return studentDao.findAll(spec, pageable);
	}

	public ResponseEntity<StudentPageDTO> getStudents(StudentSearchDTO studentSearchDTO) {
	
			Integer studentId = studentSearchDTO.getStudentId(); 
 			String name = studentSearchDTO.getName(); 
  			String contactNumber = studentSearchDTO.getContactNumber(); 
 			String sortBy = studentSearchDTO.getSortBy();
			String sortOrder = studentSearchDTO.getSortOrder();
			String searchQuery = studentSearchDTO.getSearchQuery();
			Integer page = studentSearchDTO.getPage();
			Integer size = studentSearchDTO.getSize();

	        Specification<Student> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, studentId, "studentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, contactNumber, "contactNumber"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("contactNumber")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Student> students = this.getAllStudents(spec, pageable);
		
		//System.out.println(String.valueOf(students.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(students.getTotalPages()));
		
		List<Student> studentsList = students.getContent();
		
		StudentConvertCriteriaDTO convertCriteria = new StudentConvertCriteriaDTO();
		List<StudentDTO> studentDTOs = this.convertStudentsToStudentDTOs(studentsList,convertCriteria);
		
		StudentPageDTO studentPageDTO = new StudentPageDTO();
		studentPageDTO.setStudents(studentDTOs);
		studentPageDTO.setTotalElements(students.getTotalElements());
		return ResponseEntity.ok(studentPageDTO);
	}

	public List<StudentDTO> convertStudentsToStudentDTOs(List<Student> students, StudentConvertCriteriaDTO convertCriteria) {
		
		List<StudentDTO> studentDTOs = new ArrayList<StudentDTO>();
		
		for (Student student : students) {
			studentDTOs.add(convertStudentToStudentDTO(student,convertCriteria));
		}
		
		return studentDTOs;

	}
	
	public StudentDTO convertStudentToStudentDTO(Student student, StudentConvertCriteriaDTO convertCriteria) {
		
		StudentDTO studentDTO = new StudentDTO();
		
		studentDTO.setStudentId(student.getStudentId());

	
		studentDTO.setName(student.getName());

	
		studentDTO.setAge(student.getAge());

	
		studentDTO.setContactNumber(student.getContactNumber());

	

		
		return studentDTO;
	}

	public ResultDTO updateStudent(StudentDTO studentDTO, RequestDTO requestDTO) {
		
		Student student = studentDao.getById(studentDTO.getStudentId());

		student.setStudentId(ControllerUtils.setValue(student.getStudentId(), studentDTO.getStudentId()));

		student.setName(ControllerUtils.setValue(student.getName(), studentDTO.getName()));

		student.setAge(ControllerUtils.setValue(student.getAge(), studentDTO.getAge()));

		student.setContactNumber(ControllerUtils.setValue(student.getContactNumber(), studentDTO.getContactNumber()));



        student = studentDao.save(student);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public StudentDTO getStudentDTOById(Integer studentId) {
	
		Student student = studentDao.getById(studentId);
			
		
		StudentConvertCriteriaDTO convertCriteria = new StudentConvertCriteriaDTO();
		return(this.convertStudentToStudentDTO(student,convertCriteria));
	}







}
