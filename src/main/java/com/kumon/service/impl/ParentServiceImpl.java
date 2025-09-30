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
import com.kumon.dao.ParentDAO;
import com.kumon.domain.Parent;
import com.kumon.dto.ParentDTO;
import com.kumon.dto.ParentSearchDTO;
import com.kumon.dto.ParentPageDTO;
import com.kumon.dto.ParentConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.ParentService;
import com.kumon.util.ControllerUtils;





@Service
public class ParentServiceImpl extends GenericServiceImpl<Parent, Integer> implements ParentService {

    private final static Logger logger = LoggerFactory.getLogger(ParentServiceImpl.class);

	@Autowired
	ParentDAO parentDao;

	


	@Override
	public GenericDAO<Parent, Integer> getDAO() {
		return (GenericDAO<Parent, Integer>) parentDao;
	}
	
	public List<Parent> findAll () {
		List<Parent> parents = parentDao.findAll();
		
		return parents;	
		
	}

	public ResultDTO addParent(ParentDTO parentDTO, RequestDTO requestDTO) {

		Parent parent = new Parent();

		parent.setParentId(parentDTO.getParentId());


		parent.setName(parentDTO.getName());


		parent.setContactNumber(parentDTO.getContactNumber());


		parent.setEmail(parentDTO.getEmail());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		parent = parentDao.save(parent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Parent> getAllParents(Pageable pageable) {
		return parentDao.findAll(pageable);
	}

	public Page<Parent> getAllParents(Specification<Parent> spec, Pageable pageable) {
		return parentDao.findAll(spec, pageable);
	}

	public ResponseEntity<ParentPageDTO> getParents(ParentSearchDTO parentSearchDTO) {
	
			Integer parentId = parentSearchDTO.getParentId(); 
 			String name = parentSearchDTO.getName(); 
 			String contactNumber = parentSearchDTO.getContactNumber(); 
 			String email = parentSearchDTO.getEmail(); 
 			String sortBy = parentSearchDTO.getSortBy();
			String sortOrder = parentSearchDTO.getSortOrder();
			String searchQuery = parentSearchDTO.getSearchQuery();
			Integer page = parentSearchDTO.getPage();
			Integer size = parentSearchDTO.getSize();

	        Specification<Parent> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, parentId, "parentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, contactNumber, "contactNumber"); 
			
			spec = ControllerUtils.andIfNecessary(spec, email, "email"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("contactNumber")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Parent> parents = this.getAllParents(spec, pageable);
		
		//System.out.println(String.valueOf(parents.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(parents.getTotalPages()));
		
		List<Parent> parentsList = parents.getContent();
		
		ParentConvertCriteriaDTO convertCriteria = new ParentConvertCriteriaDTO();
		List<ParentDTO> parentDTOs = this.convertParentsToParentDTOs(parentsList,convertCriteria);
		
		ParentPageDTO parentPageDTO = new ParentPageDTO();
		parentPageDTO.setParents(parentDTOs);
		parentPageDTO.setTotalElements(parents.getTotalElements());
		return ResponseEntity.ok(parentPageDTO);
	}

	public List<ParentDTO> convertParentsToParentDTOs(List<Parent> parents, ParentConvertCriteriaDTO convertCriteria) {
		
		List<ParentDTO> parentDTOs = new ArrayList<ParentDTO>();
		
		for (Parent parent : parents) {
			parentDTOs.add(convertParentToParentDTO(parent,convertCriteria));
		}
		
		return parentDTOs;

	}
	
	public ParentDTO convertParentToParentDTO(Parent parent, ParentConvertCriteriaDTO convertCriteria) {
		
		ParentDTO parentDTO = new ParentDTO();
		
		parentDTO.setParentId(parent.getParentId());

	
		parentDTO.setName(parent.getName());

	
		parentDTO.setContactNumber(parent.getContactNumber());

	
		parentDTO.setEmail(parent.getEmail());

	

		
		return parentDTO;
	}

	public ResultDTO updateParent(ParentDTO parentDTO, RequestDTO requestDTO) {
		
		Parent parent = parentDao.getById(parentDTO.getParentId());

		parent.setParentId(ControllerUtils.setValue(parent.getParentId(), parentDTO.getParentId()));

		parent.setName(ControllerUtils.setValue(parent.getName(), parentDTO.getName()));

		parent.setContactNumber(ControllerUtils.setValue(parent.getContactNumber(), parentDTO.getContactNumber()));

		parent.setEmail(ControllerUtils.setValue(parent.getEmail(), parentDTO.getEmail()));



        parent = parentDao.save(parent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ParentDTO getParentDTOById(Integer parentId) {
	
		Parent parent = parentDao.getById(parentId);
			
		
		ParentConvertCriteriaDTO convertCriteria = new ParentConvertCriteriaDTO();
		return(this.convertParentToParentDTO(parent,convertCriteria));
	}







}
