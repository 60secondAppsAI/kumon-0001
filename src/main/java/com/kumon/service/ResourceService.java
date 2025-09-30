package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Resource;
import com.kumon.dto.ResourceDTO;
import com.kumon.dto.ResourceSearchDTO;
import com.kumon.dto.ResourcePageDTO;
import com.kumon.dto.ResourceConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ResourceService extends GenericService<Resource, Integer> {

	List<Resource> findAll();

	ResultDTO addResource(ResourceDTO resourceDTO, RequestDTO requestDTO);

	ResultDTO updateResource(ResourceDTO resourceDTO, RequestDTO requestDTO);

    Page<Resource> getAllResources(Pageable pageable);

    Page<Resource> getAllResources(Specification<Resource> spec, Pageable pageable);

	ResponseEntity<ResourcePageDTO> getResources(ResourceSearchDTO resourceSearchDTO);
	
	List<ResourceDTO> convertResourcesToResourceDTOs(List<Resource> resources, ResourceConvertCriteriaDTO convertCriteria);

	ResourceDTO getResourceDTOById(Integer resourceId);







}





