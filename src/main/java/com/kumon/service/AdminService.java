package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Admin;
import com.kumon.dto.AdminDTO;
import com.kumon.dto.AdminSearchDTO;
import com.kumon.dto.AdminPageDTO;
import com.kumon.dto.AdminConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AdminService extends GenericService<Admin, Integer> {

	List<Admin> findAll();

	ResultDTO addAdmin(AdminDTO adminDTO, RequestDTO requestDTO);

	ResultDTO updateAdmin(AdminDTO adminDTO, RequestDTO requestDTO);

    Page<Admin> getAllAdmins(Pageable pageable);

    Page<Admin> getAllAdmins(Specification<Admin> spec, Pageable pageable);

	ResponseEntity<AdminPageDTO> getAdmins(AdminSearchDTO adminSearchDTO);
	
	List<AdminDTO> convertAdminsToAdminDTOs(List<Admin> admins, AdminConvertCriteriaDTO convertCriteria);

	AdminDTO getAdminDTOById(Integer adminId);







}





