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
import com.kumon.dao.CertificateDAO;
import com.kumon.domain.Certificate;
import com.kumon.dto.CertificateDTO;
import com.kumon.dto.CertificateSearchDTO;
import com.kumon.dto.CertificatePageDTO;
import com.kumon.dto.CertificateConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.CertificateService;
import com.kumon.util.ControllerUtils;





@Service
public class CertificateServiceImpl extends GenericServiceImpl<Certificate, Integer> implements CertificateService {

    private final static Logger logger = LoggerFactory.getLogger(CertificateServiceImpl.class);

	@Autowired
	CertificateDAO certificateDao;

	


	@Override
	public GenericDAO<Certificate, Integer> getDAO() {
		return (GenericDAO<Certificate, Integer>) certificateDao;
	}
	
	public List<Certificate> findAll () {
		List<Certificate> certificates = certificateDao.findAll();
		
		return certificates;	
		
	}

	public ResultDTO addCertificate(CertificateDTO certificateDTO, RequestDTO requestDTO) {

		Certificate certificate = new Certificate();

		certificate.setCertificateId(certificateDTO.getCertificateId());


		certificate.setIssuanceDate(certificateDTO.getIssuanceDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		certificate = certificateDao.save(certificate);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Certificate> getAllCertificates(Pageable pageable) {
		return certificateDao.findAll(pageable);
	}

	public Page<Certificate> getAllCertificates(Specification<Certificate> spec, Pageable pageable) {
		return certificateDao.findAll(spec, pageable);
	}

	public ResponseEntity<CertificatePageDTO> getCertificates(CertificateSearchDTO certificateSearchDTO) {
	
			Integer certificateId = certificateSearchDTO.getCertificateId(); 
   			String sortBy = certificateSearchDTO.getSortBy();
			String sortOrder = certificateSearchDTO.getSortOrder();
			String searchQuery = certificateSearchDTO.getSearchQuery();
			Integer page = certificateSearchDTO.getPage();
			Integer size = certificateSearchDTO.getSize();

	        Specification<Certificate> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, certificateId, "certificateId"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<Certificate> certificates = this.getAllCertificates(spec, pageable);
		
		//System.out.println(String.valueOf(certificates.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(certificates.getTotalPages()));
		
		List<Certificate> certificatesList = certificates.getContent();
		
		CertificateConvertCriteriaDTO convertCriteria = new CertificateConvertCriteriaDTO();
		List<CertificateDTO> certificateDTOs = this.convertCertificatesToCertificateDTOs(certificatesList,convertCriteria);
		
		CertificatePageDTO certificatePageDTO = new CertificatePageDTO();
		certificatePageDTO.setCertificates(certificateDTOs);
		certificatePageDTO.setTotalElements(certificates.getTotalElements());
		return ResponseEntity.ok(certificatePageDTO);
	}

	public List<CertificateDTO> convertCertificatesToCertificateDTOs(List<Certificate> certificates, CertificateConvertCriteriaDTO convertCriteria) {
		
		List<CertificateDTO> certificateDTOs = new ArrayList<CertificateDTO>();
		
		for (Certificate certificate : certificates) {
			certificateDTOs.add(convertCertificateToCertificateDTO(certificate,convertCriteria));
		}
		
		return certificateDTOs;

	}
	
	public CertificateDTO convertCertificateToCertificateDTO(Certificate certificate, CertificateConvertCriteriaDTO convertCriteria) {
		
		CertificateDTO certificateDTO = new CertificateDTO();
		
		certificateDTO.setCertificateId(certificate.getCertificateId());

	
		certificateDTO.setIssuanceDate(certificate.getIssuanceDate());

	

		
		return certificateDTO;
	}

	public ResultDTO updateCertificate(CertificateDTO certificateDTO, RequestDTO requestDTO) {
		
		Certificate certificate = certificateDao.getById(certificateDTO.getCertificateId());

		certificate.setCertificateId(ControllerUtils.setValue(certificate.getCertificateId(), certificateDTO.getCertificateId()));

		certificate.setIssuanceDate(ControllerUtils.setValue(certificate.getIssuanceDate(), certificateDTO.getIssuanceDate()));



        certificate = certificateDao.save(certificate);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CertificateDTO getCertificateDTOById(Integer certificateId) {
	
		Certificate certificate = certificateDao.getById(certificateId);
			
		
		CertificateConvertCriteriaDTO convertCriteria = new CertificateConvertCriteriaDTO();
		return(this.convertCertificateToCertificateDTO(certificate,convertCriteria));
	}







}
