package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Certificate;
import com.kumon.dto.CertificateDTO;
import com.kumon.dto.CertificateSearchDTO;
import com.kumon.dto.CertificatePageDTO;
import com.kumon.dto.CertificateConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CertificateService extends GenericService<Certificate, Integer> {

	List<Certificate> findAll();

	ResultDTO addCertificate(CertificateDTO certificateDTO, RequestDTO requestDTO);

	ResultDTO updateCertificate(CertificateDTO certificateDTO, RequestDTO requestDTO);

    Page<Certificate> getAllCertificates(Pageable pageable);

    Page<Certificate> getAllCertificates(Specification<Certificate> spec, Pageable pageable);

	ResponseEntity<CertificatePageDTO> getCertificates(CertificateSearchDTO certificateSearchDTO);
	
	List<CertificateDTO> convertCertificatesToCertificateDTOs(List<Certificate> certificates, CertificateConvertCriteriaDTO convertCriteria);

	CertificateDTO getCertificateDTOById(Integer certificateId);







}





