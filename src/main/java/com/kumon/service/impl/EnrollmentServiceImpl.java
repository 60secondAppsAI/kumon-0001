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
import com.kumon.dao.EnrollmentDAO;
import com.kumon.domain.Enrollment;
import com.kumon.dto.EnrollmentDTO;
import com.kumon.dto.EnrollmentSearchDTO;
import com.kumon.dto.EnrollmentPageDTO;
import com.kumon.dto.EnrollmentConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.EnrollmentService;
import com.kumon.util.ControllerUtils;





@Service
public class EnrollmentServiceImpl extends GenericServiceImpl<Enrollment, Integer> implements EnrollmentService {

    private final static Logger logger = LoggerFactory.getLogger(EnrollmentServiceImpl.class);

	@Autowired
	EnrollmentDAO enrollmentDao;

	


	@Override
	public GenericDAO<Enrollment, Integer> getDAO() {
		return (GenericDAO<Enrollment, Integer>) enrollmentDao;
	}
	
	public List<Enrollment> findAll () {
		List<Enrollment> enrollments = enrollmentDao.findAll();
		
		return enrollments;	
		
	}

	public ResultDTO addEnrollment(EnrollmentDTO enrollmentDTO, RequestDTO requestDTO) {

		Enrollment enrollment = new Enrollment();

		enrollment.setEnrollmentId(enrollmentDTO.getEnrollmentId());


		enrollment.setEnrollmentDate(enrollmentDTO.getEnrollmentDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		enrollment = enrollmentDao.save(enrollment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Enrollment> getAllEnrollments(Pageable pageable) {
		return enrollmentDao.findAll(pageable);
	}

	public Page<Enrollment> getAllEnrollments(Specification<Enrollment> spec, Pageable pageable) {
		return enrollmentDao.findAll(spec, pageable);
	}

	public ResponseEntity<EnrollmentPageDTO> getEnrollments(EnrollmentSearchDTO enrollmentSearchDTO) {
	
			Integer enrollmentId = enrollmentSearchDTO.getEnrollmentId(); 
   			String sortBy = enrollmentSearchDTO.getSortBy();
			String sortOrder = enrollmentSearchDTO.getSortOrder();
			String searchQuery = enrollmentSearchDTO.getSearchQuery();
			Integer page = enrollmentSearchDTO.getPage();
			Integer size = enrollmentSearchDTO.getSize();

	        Specification<Enrollment> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, enrollmentId, "enrollmentId"); 
			
 			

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

		Page<Enrollment> enrollments = this.getAllEnrollments(spec, pageable);
		
		//System.out.println(String.valueOf(enrollments.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(enrollments.getTotalPages()));
		
		List<Enrollment> enrollmentsList = enrollments.getContent();
		
		EnrollmentConvertCriteriaDTO convertCriteria = new EnrollmentConvertCriteriaDTO();
		List<EnrollmentDTO> enrollmentDTOs = this.convertEnrollmentsToEnrollmentDTOs(enrollmentsList,convertCriteria);
		
		EnrollmentPageDTO enrollmentPageDTO = new EnrollmentPageDTO();
		enrollmentPageDTO.setEnrollments(enrollmentDTOs);
		enrollmentPageDTO.setTotalElements(enrollments.getTotalElements());
		return ResponseEntity.ok(enrollmentPageDTO);
	}

	public List<EnrollmentDTO> convertEnrollmentsToEnrollmentDTOs(List<Enrollment> enrollments, EnrollmentConvertCriteriaDTO convertCriteria) {
		
		List<EnrollmentDTO> enrollmentDTOs = new ArrayList<EnrollmentDTO>();
		
		for (Enrollment enrollment : enrollments) {
			enrollmentDTOs.add(convertEnrollmentToEnrollmentDTO(enrollment,convertCriteria));
		}
		
		return enrollmentDTOs;

	}
	
	public EnrollmentDTO convertEnrollmentToEnrollmentDTO(Enrollment enrollment, EnrollmentConvertCriteriaDTO convertCriteria) {
		
		EnrollmentDTO enrollmentDTO = new EnrollmentDTO();
		
		enrollmentDTO.setEnrollmentId(enrollment.getEnrollmentId());

	
		enrollmentDTO.setEnrollmentDate(enrollment.getEnrollmentDate());

	

		
		return enrollmentDTO;
	}

	public ResultDTO updateEnrollment(EnrollmentDTO enrollmentDTO, RequestDTO requestDTO) {
		
		Enrollment enrollment = enrollmentDao.getById(enrollmentDTO.getEnrollmentId());

		enrollment.setEnrollmentId(ControllerUtils.setValue(enrollment.getEnrollmentId(), enrollmentDTO.getEnrollmentId()));

		enrollment.setEnrollmentDate(ControllerUtils.setValue(enrollment.getEnrollmentDate(), enrollmentDTO.getEnrollmentDate()));



        enrollment = enrollmentDao.save(enrollment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public EnrollmentDTO getEnrollmentDTOById(Integer enrollmentId) {
	
		Enrollment enrollment = enrollmentDao.getById(enrollmentId);
			
		
		EnrollmentConvertCriteriaDTO convertCriteria = new EnrollmentConvertCriteriaDTO();
		return(this.convertEnrollmentToEnrollmentDTO(enrollment,convertCriteria));
	}







}
