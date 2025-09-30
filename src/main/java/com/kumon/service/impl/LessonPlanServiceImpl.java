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
import com.kumon.dao.LessonPlanDAO;
import com.kumon.domain.LessonPlan;
import com.kumon.dto.LessonPlanDTO;
import com.kumon.dto.LessonPlanSearchDTO;
import com.kumon.dto.LessonPlanPageDTO;
import com.kumon.dto.LessonPlanConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.LessonPlanService;
import com.kumon.util.ControllerUtils;





@Service
public class LessonPlanServiceImpl extends GenericServiceImpl<LessonPlan, Integer> implements LessonPlanService {

    private final static Logger logger = LoggerFactory.getLogger(LessonPlanServiceImpl.class);

	@Autowired
	LessonPlanDAO lessonPlanDao;

	


	@Override
	public GenericDAO<LessonPlan, Integer> getDAO() {
		return (GenericDAO<LessonPlan, Integer>) lessonPlanDao;
	}
	
	public List<LessonPlan> findAll () {
		List<LessonPlan> lessonPlans = lessonPlanDao.findAll();
		
		return lessonPlans;	
		
	}

	public ResultDTO addLessonPlan(LessonPlanDTO lessonPlanDTO, RequestDTO requestDTO) {

		LessonPlan lessonPlan = new LessonPlan();

		lessonPlan.setLessonPlanId(lessonPlanDTO.getLessonPlanId());


		lessonPlan.setDetails(lessonPlanDTO.getDetails());


		lessonPlan.setResources(lessonPlanDTO.getResources());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		lessonPlan = lessonPlanDao.save(lessonPlan);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<LessonPlan> getAllLessonPlans(Pageable pageable) {
		return lessonPlanDao.findAll(pageable);
	}

	public Page<LessonPlan> getAllLessonPlans(Specification<LessonPlan> spec, Pageable pageable) {
		return lessonPlanDao.findAll(spec, pageable);
	}

	public ResponseEntity<LessonPlanPageDTO> getLessonPlans(LessonPlanSearchDTO lessonPlanSearchDTO) {
	
			Integer lessonPlanId = lessonPlanSearchDTO.getLessonPlanId(); 
 			String details = lessonPlanSearchDTO.getDetails(); 
 			String resources = lessonPlanSearchDTO.getResources(); 
 			String sortBy = lessonPlanSearchDTO.getSortBy();
			String sortOrder = lessonPlanSearchDTO.getSortOrder();
			String searchQuery = lessonPlanSearchDTO.getSearchQuery();
			Integer page = lessonPlanSearchDTO.getPage();
			Integer size = lessonPlanSearchDTO.getSize();

	        Specification<LessonPlan> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, lessonPlanId, "lessonPlanId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, details, "details"); 
			
			spec = ControllerUtils.andIfNecessary(spec, resources, "resources"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("details")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<LessonPlan> lessonPlans = this.getAllLessonPlans(spec, pageable);
		
		//System.out.println(String.valueOf(lessonPlans.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(lessonPlans.getTotalPages()));
		
		List<LessonPlan> lessonPlansList = lessonPlans.getContent();
		
		LessonPlanConvertCriteriaDTO convertCriteria = new LessonPlanConvertCriteriaDTO();
		List<LessonPlanDTO> lessonPlanDTOs = this.convertLessonPlansToLessonPlanDTOs(lessonPlansList,convertCriteria);
		
		LessonPlanPageDTO lessonPlanPageDTO = new LessonPlanPageDTO();
		lessonPlanPageDTO.setLessonPlans(lessonPlanDTOs);
		lessonPlanPageDTO.setTotalElements(lessonPlans.getTotalElements());
		return ResponseEntity.ok(lessonPlanPageDTO);
	}

	public List<LessonPlanDTO> convertLessonPlansToLessonPlanDTOs(List<LessonPlan> lessonPlans, LessonPlanConvertCriteriaDTO convertCriteria) {
		
		List<LessonPlanDTO> lessonPlanDTOs = new ArrayList<LessonPlanDTO>();
		
		for (LessonPlan lessonPlan : lessonPlans) {
			lessonPlanDTOs.add(convertLessonPlanToLessonPlanDTO(lessonPlan,convertCriteria));
		}
		
		return lessonPlanDTOs;

	}
	
	public LessonPlanDTO convertLessonPlanToLessonPlanDTO(LessonPlan lessonPlan, LessonPlanConvertCriteriaDTO convertCriteria) {
		
		LessonPlanDTO lessonPlanDTO = new LessonPlanDTO();
		
		lessonPlanDTO.setLessonPlanId(lessonPlan.getLessonPlanId());

	
		lessonPlanDTO.setDetails(lessonPlan.getDetails());

	
		lessonPlanDTO.setResources(lessonPlan.getResources());

	

		
		return lessonPlanDTO;
	}

	public ResultDTO updateLessonPlan(LessonPlanDTO lessonPlanDTO, RequestDTO requestDTO) {
		
		LessonPlan lessonPlan = lessonPlanDao.getById(lessonPlanDTO.getLessonPlanId());

		lessonPlan.setLessonPlanId(ControllerUtils.setValue(lessonPlan.getLessonPlanId(), lessonPlanDTO.getLessonPlanId()));

		lessonPlan.setDetails(ControllerUtils.setValue(lessonPlan.getDetails(), lessonPlanDTO.getDetails()));

		lessonPlan.setResources(ControllerUtils.setValue(lessonPlan.getResources(), lessonPlanDTO.getResources()));



        lessonPlan = lessonPlanDao.save(lessonPlan);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public LessonPlanDTO getLessonPlanDTOById(Integer lessonPlanId) {
	
		LessonPlan lessonPlan = lessonPlanDao.getById(lessonPlanId);
			
		
		LessonPlanConvertCriteriaDTO convertCriteria = new LessonPlanConvertCriteriaDTO();
		return(this.convertLessonPlanToLessonPlanDTO(lessonPlan,convertCriteria));
	}







}
