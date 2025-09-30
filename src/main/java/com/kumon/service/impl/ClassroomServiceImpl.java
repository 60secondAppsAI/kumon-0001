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
import com.kumon.dao.ClassroomDAO;
import com.kumon.domain.Classroom;
import com.kumon.dto.ClassroomDTO;
import com.kumon.dto.ClassroomSearchDTO;
import com.kumon.dto.ClassroomPageDTO;
import com.kumon.dto.ClassroomConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.ClassroomService;
import com.kumon.util.ControllerUtils;





@Service
public class ClassroomServiceImpl extends GenericServiceImpl<Classroom, Integer> implements ClassroomService {

    private final static Logger logger = LoggerFactory.getLogger(ClassroomServiceImpl.class);

	@Autowired
	ClassroomDAO classroomDao;

	


	@Override
	public GenericDAO<Classroom, Integer> getDAO() {
		return (GenericDAO<Classroom, Integer>) classroomDao;
	}
	
	public List<Classroom> findAll () {
		List<Classroom> classrooms = classroomDao.findAll();
		
		return classrooms;	
		
	}

	public ResultDTO addClassroom(ClassroomDTO classroomDTO, RequestDTO requestDTO) {

		Classroom classroom = new Classroom();

		classroom.setClassroomId(classroomDTO.getClassroomId());


		classroom.setLocation(classroomDTO.getLocation());


		classroom.setCapacity(classroomDTO.getCapacity());


		classroom.setResources(classroomDTO.getResources());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		classroom = classroomDao.save(classroom);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Classroom> getAllClassrooms(Pageable pageable) {
		return classroomDao.findAll(pageable);
	}

	public Page<Classroom> getAllClassrooms(Specification<Classroom> spec, Pageable pageable) {
		return classroomDao.findAll(spec, pageable);
	}

	public ResponseEntity<ClassroomPageDTO> getClassrooms(ClassroomSearchDTO classroomSearchDTO) {
	
			Integer classroomId = classroomSearchDTO.getClassroomId(); 
 			String location = classroomSearchDTO.getLocation(); 
  			String resources = classroomSearchDTO.getResources(); 
 			String sortBy = classroomSearchDTO.getSortBy();
			String sortOrder = classroomSearchDTO.getSortOrder();
			String searchQuery = classroomSearchDTO.getSearchQuery();
			Integer page = classroomSearchDTO.getPage();
			Integer size = classroomSearchDTO.getSize();

	        Specification<Classroom> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, classroomId, "classroomId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, location, "location"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, resources, "resources"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("location")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("resources")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Classroom> classrooms = this.getAllClassrooms(spec, pageable);
		
		//System.out.println(String.valueOf(classrooms.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(classrooms.getTotalPages()));
		
		List<Classroom> classroomsList = classrooms.getContent();
		
		ClassroomConvertCriteriaDTO convertCriteria = new ClassroomConvertCriteriaDTO();
		List<ClassroomDTO> classroomDTOs = this.convertClassroomsToClassroomDTOs(classroomsList,convertCriteria);
		
		ClassroomPageDTO classroomPageDTO = new ClassroomPageDTO();
		classroomPageDTO.setClassrooms(classroomDTOs);
		classroomPageDTO.setTotalElements(classrooms.getTotalElements());
		return ResponseEntity.ok(classroomPageDTO);
	}

	public List<ClassroomDTO> convertClassroomsToClassroomDTOs(List<Classroom> classrooms, ClassroomConvertCriteriaDTO convertCriteria) {
		
		List<ClassroomDTO> classroomDTOs = new ArrayList<ClassroomDTO>();
		
		for (Classroom classroom : classrooms) {
			classroomDTOs.add(convertClassroomToClassroomDTO(classroom,convertCriteria));
		}
		
		return classroomDTOs;

	}
	
	public ClassroomDTO convertClassroomToClassroomDTO(Classroom classroom, ClassroomConvertCriteriaDTO convertCriteria) {
		
		ClassroomDTO classroomDTO = new ClassroomDTO();
		
		classroomDTO.setClassroomId(classroom.getClassroomId());

	
		classroomDTO.setLocation(classroom.getLocation());

	
		classroomDTO.setCapacity(classroom.getCapacity());

	
		classroomDTO.setResources(classroom.getResources());

	

		
		return classroomDTO;
	}

	public ResultDTO updateClassroom(ClassroomDTO classroomDTO, RequestDTO requestDTO) {
		
		Classroom classroom = classroomDao.getById(classroomDTO.getClassroomId());

		classroom.setClassroomId(ControllerUtils.setValue(classroom.getClassroomId(), classroomDTO.getClassroomId()));

		classroom.setLocation(ControllerUtils.setValue(classroom.getLocation(), classroomDTO.getLocation()));

		classroom.setCapacity(ControllerUtils.setValue(classroom.getCapacity(), classroomDTO.getCapacity()));

		classroom.setResources(ControllerUtils.setValue(classroom.getResources(), classroomDTO.getResources()));



        classroom = classroomDao.save(classroom);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ClassroomDTO getClassroomDTOById(Integer classroomId) {
	
		Classroom classroom = classroomDao.getById(classroomId);
			
		
		ClassroomConvertCriteriaDTO convertCriteria = new ClassroomConvertCriteriaDTO();
		return(this.convertClassroomToClassroomDTO(classroom,convertCriteria));
	}







}
