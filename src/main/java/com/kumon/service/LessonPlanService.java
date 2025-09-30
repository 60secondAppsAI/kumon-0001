package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.LessonPlan;
import com.kumon.dto.LessonPlanDTO;
import com.kumon.dto.LessonPlanSearchDTO;
import com.kumon.dto.LessonPlanPageDTO;
import com.kumon.dto.LessonPlanConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface LessonPlanService extends GenericService<LessonPlan, Integer> {

	List<LessonPlan> findAll();

	ResultDTO addLessonPlan(LessonPlanDTO lessonPlanDTO, RequestDTO requestDTO);

	ResultDTO updateLessonPlan(LessonPlanDTO lessonPlanDTO, RequestDTO requestDTO);

    Page<LessonPlan> getAllLessonPlans(Pageable pageable);

    Page<LessonPlan> getAllLessonPlans(Specification<LessonPlan> spec, Pageable pageable);

	ResponseEntity<LessonPlanPageDTO> getLessonPlans(LessonPlanSearchDTO lessonPlanSearchDTO);
	
	List<LessonPlanDTO> convertLessonPlansToLessonPlanDTOs(List<LessonPlan> lessonPlans, LessonPlanConvertCriteriaDTO convertCriteria);

	LessonPlanDTO getLessonPlanDTOById(Integer lessonPlanId);







}





