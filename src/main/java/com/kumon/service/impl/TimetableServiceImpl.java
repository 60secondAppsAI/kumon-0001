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
import com.kumon.dao.TimetableDAO;
import com.kumon.domain.Timetable;
import com.kumon.dto.TimetableDTO;
import com.kumon.dto.TimetableSearchDTO;
import com.kumon.dto.TimetablePageDTO;
import com.kumon.dto.TimetableConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.TimetableService;
import com.kumon.util.ControllerUtils;





@Service
public class TimetableServiceImpl extends GenericServiceImpl<Timetable, Integer> implements TimetableService {

    private final static Logger logger = LoggerFactory.getLogger(TimetableServiceImpl.class);

	@Autowired
	TimetableDAO timetableDao;

	


	@Override
	public GenericDAO<Timetable, Integer> getDAO() {
		return (GenericDAO<Timetable, Integer>) timetableDao;
	}
	
	public List<Timetable> findAll () {
		List<Timetable> timetables = timetableDao.findAll();
		
		return timetables;	
		
	}

	public ResultDTO addTimetable(TimetableDTO timetableDTO, RequestDTO requestDTO) {

		Timetable timetable = new Timetable();

		timetable.setTimetableId(timetableDTO.getTimetableId());


		timetable.setDay(timetableDTO.getDay());


		timetable.setTime(timetableDTO.getTime());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		timetable = timetableDao.save(timetable);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Timetable> getAllTimetables(Pageable pageable) {
		return timetableDao.findAll(pageable);
	}

	public Page<Timetable> getAllTimetables(Specification<Timetable> spec, Pageable pageable) {
		return timetableDao.findAll(spec, pageable);
	}

	public ResponseEntity<TimetablePageDTO> getTimetables(TimetableSearchDTO timetableSearchDTO) {
	
			Integer timetableId = timetableSearchDTO.getTimetableId(); 
 			String day = timetableSearchDTO.getDay(); 
 			String time = timetableSearchDTO.getTime(); 
 			String sortBy = timetableSearchDTO.getSortBy();
			String sortOrder = timetableSearchDTO.getSortOrder();
			String searchQuery = timetableSearchDTO.getSearchQuery();
			Integer page = timetableSearchDTO.getPage();
			Integer size = timetableSearchDTO.getSize();

	        Specification<Timetable> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, timetableId, "timetableId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, day, "day"); 
			
			spec = ControllerUtils.andIfNecessary(spec, time, "time"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("day")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("time")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Timetable> timetables = this.getAllTimetables(spec, pageable);
		
		//System.out.println(String.valueOf(timetables.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(timetables.getTotalPages()));
		
		List<Timetable> timetablesList = timetables.getContent();
		
		TimetableConvertCriteriaDTO convertCriteria = new TimetableConvertCriteriaDTO();
		List<TimetableDTO> timetableDTOs = this.convertTimetablesToTimetableDTOs(timetablesList,convertCriteria);
		
		TimetablePageDTO timetablePageDTO = new TimetablePageDTO();
		timetablePageDTO.setTimetables(timetableDTOs);
		timetablePageDTO.setTotalElements(timetables.getTotalElements());
		return ResponseEntity.ok(timetablePageDTO);
	}

	public List<TimetableDTO> convertTimetablesToTimetableDTOs(List<Timetable> timetables, TimetableConvertCriteriaDTO convertCriteria) {
		
		List<TimetableDTO> timetableDTOs = new ArrayList<TimetableDTO>();
		
		for (Timetable timetable : timetables) {
			timetableDTOs.add(convertTimetableToTimetableDTO(timetable,convertCriteria));
		}
		
		return timetableDTOs;

	}
	
	public TimetableDTO convertTimetableToTimetableDTO(Timetable timetable, TimetableConvertCriteriaDTO convertCriteria) {
		
		TimetableDTO timetableDTO = new TimetableDTO();
		
		timetableDTO.setTimetableId(timetable.getTimetableId());

	
		timetableDTO.setDay(timetable.getDay());

	
		timetableDTO.setTime(timetable.getTime());

	

		
		return timetableDTO;
	}

	public ResultDTO updateTimetable(TimetableDTO timetableDTO, RequestDTO requestDTO) {
		
		Timetable timetable = timetableDao.getById(timetableDTO.getTimetableId());

		timetable.setTimetableId(ControllerUtils.setValue(timetable.getTimetableId(), timetableDTO.getTimetableId()));

		timetable.setDay(ControllerUtils.setValue(timetable.getDay(), timetableDTO.getDay()));

		timetable.setTime(ControllerUtils.setValue(timetable.getTime(), timetableDTO.getTime()));



        timetable = timetableDao.save(timetable);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public TimetableDTO getTimetableDTOById(Integer timetableId) {
	
		Timetable timetable = timetableDao.getById(timetableId);
			
		
		TimetableConvertCriteriaDTO convertCriteria = new TimetableConvertCriteriaDTO();
		return(this.convertTimetableToTimetableDTO(timetable,convertCriteria));
	}







}
