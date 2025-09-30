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
import com.kumon.dao.StudentParentDAO;
import com.kumon.domain.StudentParent;
import com.kumon.dto.StudentParentDTO;
import com.kumon.dto.StudentParentSearchDTO;
import com.kumon.dto.StudentParentPageDTO;
import com.kumon.dto.StudentParentConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.StudentParentService;
import com.kumon.util.ControllerUtils;





@Service
public class StudentParentServiceImpl extends GenericServiceImpl<StudentParent, Integer> implements StudentParentService {

    private final static Logger logger = LoggerFactory.getLogger(StudentParentServiceImpl.class);

	@Autowired
	StudentParentDAO studentParentDao;

	


	@Override
	public GenericDAO<StudentParent, Integer> getDAO() {
		return (GenericDAO<StudentParent, Integer>) studentParentDao;
	}
	
	public List<StudentParent> findAll () {
		List<StudentParent> studentParents = studentParentDao.findAll();
		
		return studentParents;	
		
	}

	public ResultDTO addStudentParent(StudentParentDTO studentParentDTO, RequestDTO requestDTO) {

		StudentParent studentParent = new StudentParent();

		studentParent.setStudentParentId(studentParentDTO.getStudentParentId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		studentParent = studentParentDao.save(studentParent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<StudentParent> getAllStudentParents(Pageable pageable) {
		return studentParentDao.findAll(pageable);
	}

	public Page<StudentParent> getAllStudentParents(Specification<StudentParent> spec, Pageable pageable) {
		return studentParentDao.findAll(spec, pageable);
	}

	public ResponseEntity<StudentParentPageDTO> getStudentParents(StudentParentSearchDTO studentParentSearchDTO) {
	
			Integer studentParentId = studentParentSearchDTO.getStudentParentId(); 
 			String sortBy = studentParentSearchDTO.getSortBy();
			String sortOrder = studentParentSearchDTO.getSortOrder();
			String searchQuery = studentParentSearchDTO.getSearchQuery();
			Integer page = studentParentSearchDTO.getPage();
			Integer size = studentParentSearchDTO.getSize();

	        Specification<StudentParent> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, studentParentId, "studentParentId"); 
			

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

		Page<StudentParent> studentParents = this.getAllStudentParents(spec, pageable);
		
		//System.out.println(String.valueOf(studentParents.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(studentParents.getTotalPages()));
		
		List<StudentParent> studentParentsList = studentParents.getContent();
		
		StudentParentConvertCriteriaDTO convertCriteria = new StudentParentConvertCriteriaDTO();
		List<StudentParentDTO> studentParentDTOs = this.convertStudentParentsToStudentParentDTOs(studentParentsList,convertCriteria);
		
		StudentParentPageDTO studentParentPageDTO = new StudentParentPageDTO();
		studentParentPageDTO.setStudentParents(studentParentDTOs);
		studentParentPageDTO.setTotalElements(studentParents.getTotalElements());
		return ResponseEntity.ok(studentParentPageDTO);
	}

	public List<StudentParentDTO> convertStudentParentsToStudentParentDTOs(List<StudentParent> studentParents, StudentParentConvertCriteriaDTO convertCriteria) {
		
		List<StudentParentDTO> studentParentDTOs = new ArrayList<StudentParentDTO>();
		
		for (StudentParent studentParent : studentParents) {
			studentParentDTOs.add(convertStudentParentToStudentParentDTO(studentParent,convertCriteria));
		}
		
		return studentParentDTOs;

	}
	
	public StudentParentDTO convertStudentParentToStudentParentDTO(StudentParent studentParent, StudentParentConvertCriteriaDTO convertCriteria) {
		
		StudentParentDTO studentParentDTO = new StudentParentDTO();
		
		studentParentDTO.setStudentParentId(studentParent.getStudentParentId());

	

		
		return studentParentDTO;
	}

	public ResultDTO updateStudentParent(StudentParentDTO studentParentDTO, RequestDTO requestDTO) {
		
		StudentParent studentParent = studentParentDao.getById(studentParentDTO.getStudentParentId());

		studentParent.setStudentParentId(ControllerUtils.setValue(studentParent.getStudentParentId(), studentParentDTO.getStudentParentId()));



        studentParent = studentParentDao.save(studentParent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public StudentParentDTO getStudentParentDTOById(Integer studentParentId) {
	
		StudentParent studentParent = studentParentDao.getById(studentParentId);
			
		
		StudentParentConvertCriteriaDTO convertCriteria = new StudentParentConvertCriteriaDTO();
		return(this.convertStudentParentToStudentParentDTO(studentParent,convertCriteria));
	}







}
