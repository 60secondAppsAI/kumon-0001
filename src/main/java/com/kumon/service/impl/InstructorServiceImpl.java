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
import com.kumon.dao.InstructorDAO;
import com.kumon.domain.Instructor;
import com.kumon.dto.InstructorDTO;
import com.kumon.dto.InstructorSearchDTO;
import com.kumon.dto.InstructorPageDTO;
import com.kumon.dto.InstructorConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.InstructorService;
import com.kumon.util.ControllerUtils;





@Service
public class InstructorServiceImpl extends GenericServiceImpl<Instructor, Integer> implements InstructorService {

    private final static Logger logger = LoggerFactory.getLogger(InstructorServiceImpl.class);

	@Autowired
	InstructorDAO instructorDao;

	


	@Override
	public GenericDAO<Instructor, Integer> getDAO() {
		return (GenericDAO<Instructor, Integer>) instructorDao;
	}
	
	public List<Instructor> findAll () {
		List<Instructor> instructors = instructorDao.findAll();
		
		return instructors;	
		
	}

	public ResultDTO addInstructor(InstructorDTO instructorDTO, RequestDTO requestDTO) {

		Instructor instructor = new Instructor();

		instructor.setInstructorId(instructorDTO.getInstructorId());


		instructor.setName(instructorDTO.getName());


		instructor.setExpertise(instructorDTO.getExpertise());


		instructor.setEmail(instructorDTO.getEmail());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		instructor = instructorDao.save(instructor);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Instructor> getAllInstructors(Pageable pageable) {
		return instructorDao.findAll(pageable);
	}

	public Page<Instructor> getAllInstructors(Specification<Instructor> spec, Pageable pageable) {
		return instructorDao.findAll(spec, pageable);
	}

	public ResponseEntity<InstructorPageDTO> getInstructors(InstructorSearchDTO instructorSearchDTO) {
	
			Integer instructorId = instructorSearchDTO.getInstructorId(); 
 			String name = instructorSearchDTO.getName(); 
 			String expertise = instructorSearchDTO.getExpertise(); 
 			String email = instructorSearchDTO.getEmail(); 
 			String sortBy = instructorSearchDTO.getSortBy();
			String sortOrder = instructorSearchDTO.getSortOrder();
			String searchQuery = instructorSearchDTO.getSearchQuery();
			Integer page = instructorSearchDTO.getPage();
			Integer size = instructorSearchDTO.getSize();

	        Specification<Instructor> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, instructorId, "instructorId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, expertise, "expertise"); 
			
			spec = ControllerUtils.andIfNecessary(spec, email, "email"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("expertise")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("email")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Instructor> instructors = this.getAllInstructors(spec, pageable);
		
		//System.out.println(String.valueOf(instructors.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(instructors.getTotalPages()));
		
		List<Instructor> instructorsList = instructors.getContent();
		
		InstructorConvertCriteriaDTO convertCriteria = new InstructorConvertCriteriaDTO();
		List<InstructorDTO> instructorDTOs = this.convertInstructorsToInstructorDTOs(instructorsList,convertCriteria);
		
		InstructorPageDTO instructorPageDTO = new InstructorPageDTO();
		instructorPageDTO.setInstructors(instructorDTOs);
		instructorPageDTO.setTotalElements(instructors.getTotalElements());
		return ResponseEntity.ok(instructorPageDTO);
	}

	public List<InstructorDTO> convertInstructorsToInstructorDTOs(List<Instructor> instructors, InstructorConvertCriteriaDTO convertCriteria) {
		
		List<InstructorDTO> instructorDTOs = new ArrayList<InstructorDTO>();
		
		for (Instructor instructor : instructors) {
			instructorDTOs.add(convertInstructorToInstructorDTO(instructor,convertCriteria));
		}
		
		return instructorDTOs;

	}
	
	public InstructorDTO convertInstructorToInstructorDTO(Instructor instructor, InstructorConvertCriteriaDTO convertCriteria) {
		
		InstructorDTO instructorDTO = new InstructorDTO();
		
		instructorDTO.setInstructorId(instructor.getInstructorId());

	
		instructorDTO.setName(instructor.getName());

	
		instructorDTO.setExpertise(instructor.getExpertise());

	
		instructorDTO.setEmail(instructor.getEmail());

	

		
		return instructorDTO;
	}

	public ResultDTO updateInstructor(InstructorDTO instructorDTO, RequestDTO requestDTO) {
		
		Instructor instructor = instructorDao.getById(instructorDTO.getInstructorId());

		instructor.setInstructorId(ControllerUtils.setValue(instructor.getInstructorId(), instructorDTO.getInstructorId()));

		instructor.setName(ControllerUtils.setValue(instructor.getName(), instructorDTO.getName()));

		instructor.setExpertise(ControllerUtils.setValue(instructor.getExpertise(), instructorDTO.getExpertise()));

		instructor.setEmail(ControllerUtils.setValue(instructor.getEmail(), instructorDTO.getEmail()));



        instructor = instructorDao.save(instructor);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public InstructorDTO getInstructorDTOById(Integer instructorId) {
	
		Instructor instructor = instructorDao.getById(instructorId);
			
		
		InstructorConvertCriteriaDTO convertCriteria = new InstructorConvertCriteriaDTO();
		return(this.convertInstructorToInstructorDTO(instructor,convertCriteria));
	}







}
