package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Parent;
import com.kumon.dto.ParentDTO;
import com.kumon.dto.ParentSearchDTO;
import com.kumon.dto.ParentPageDTO;
import com.kumon.dto.ParentConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ParentService extends GenericService<Parent, Integer> {

	List<Parent> findAll();

	ResultDTO addParent(ParentDTO parentDTO, RequestDTO requestDTO);

	ResultDTO updateParent(ParentDTO parentDTO, RequestDTO requestDTO);

    Page<Parent> getAllParents(Pageable pageable);

    Page<Parent> getAllParents(Specification<Parent> spec, Pageable pageable);

	ResponseEntity<ParentPageDTO> getParents(ParentSearchDTO parentSearchDTO);
	
	List<ParentDTO> convertParentsToParentDTOs(List<Parent> parents, ParentConvertCriteriaDTO convertCriteria);

	ParentDTO getParentDTOById(Integer parentId);







}





