package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Timetable;
import com.kumon.dto.TimetableDTO;
import com.kumon.dto.TimetableSearchDTO;
import com.kumon.dto.TimetablePageDTO;
import com.kumon.dto.TimetableConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TimetableService extends GenericService<Timetable, Integer> {

	List<Timetable> findAll();

	ResultDTO addTimetable(TimetableDTO timetableDTO, RequestDTO requestDTO);

	ResultDTO updateTimetable(TimetableDTO timetableDTO, RequestDTO requestDTO);

    Page<Timetable> getAllTimetables(Pageable pageable);

    Page<Timetable> getAllTimetables(Specification<Timetable> spec, Pageable pageable);

	ResponseEntity<TimetablePageDTO> getTimetables(TimetableSearchDTO timetableSearchDTO);
	
	List<TimetableDTO> convertTimetablesToTimetableDTOs(List<Timetable> timetables, TimetableConvertCriteriaDTO convertCriteria);

	TimetableDTO getTimetableDTOById(Integer timetableId);







}





