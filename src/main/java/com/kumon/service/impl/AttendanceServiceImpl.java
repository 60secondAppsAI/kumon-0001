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
import com.kumon.dao.AttendanceDAO;
import com.kumon.domain.Attendance;
import com.kumon.dto.AttendanceDTO;
import com.kumon.dto.AttendanceSearchDTO;
import com.kumon.dto.AttendancePageDTO;
import com.kumon.dto.AttendanceConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.AttendanceService;
import com.kumon.util.ControllerUtils;





@Service
public class AttendanceServiceImpl extends GenericServiceImpl<Attendance, Integer> implements AttendanceService {

    private final static Logger logger = LoggerFactory.getLogger(AttendanceServiceImpl.class);

	@Autowired
	AttendanceDAO attendanceDao;

	


	@Override
	public GenericDAO<Attendance, Integer> getDAO() {
		return (GenericDAO<Attendance, Integer>) attendanceDao;
	}
	
	public List<Attendance> findAll () {
		List<Attendance> attendances = attendanceDao.findAll();
		
		return attendances;	
		
	}

	public ResultDTO addAttendance(AttendanceDTO attendanceDTO, RequestDTO requestDTO) {

		Attendance attendance = new Attendance();

		attendance.setAttendanceId(attendanceDTO.getAttendanceId());


		attendance.setIsPresent(attendanceDTO.getIsPresent());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		attendance = attendanceDao.save(attendance);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Attendance> getAllAttendances(Pageable pageable) {
		return attendanceDao.findAll(pageable);
	}

	public Page<Attendance> getAllAttendances(Specification<Attendance> spec, Pageable pageable) {
		return attendanceDao.findAll(spec, pageable);
	}

	public ResponseEntity<AttendancePageDTO> getAttendances(AttendanceSearchDTO attendanceSearchDTO) {
	
			Integer attendanceId = attendanceSearchDTO.getAttendanceId(); 
 			String isPresent = attendanceSearchDTO.getIsPresent(); 
 			String sortBy = attendanceSearchDTO.getSortBy();
			String sortOrder = attendanceSearchDTO.getSortOrder();
			String searchQuery = attendanceSearchDTO.getSearchQuery();
			Integer page = attendanceSearchDTO.getPage();
			Integer size = attendanceSearchDTO.getSize();

	        Specification<Attendance> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, attendanceId, "attendanceId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, isPresent, "isPresent"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("isPresent")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Attendance> attendances = this.getAllAttendances(spec, pageable);
		
		//System.out.println(String.valueOf(attendances.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(attendances.getTotalPages()));
		
		List<Attendance> attendancesList = attendances.getContent();
		
		AttendanceConvertCriteriaDTO convertCriteria = new AttendanceConvertCriteriaDTO();
		List<AttendanceDTO> attendanceDTOs = this.convertAttendancesToAttendanceDTOs(attendancesList,convertCriteria);
		
		AttendancePageDTO attendancePageDTO = new AttendancePageDTO();
		attendancePageDTO.setAttendances(attendanceDTOs);
		attendancePageDTO.setTotalElements(attendances.getTotalElements());
		return ResponseEntity.ok(attendancePageDTO);
	}

	public List<AttendanceDTO> convertAttendancesToAttendanceDTOs(List<Attendance> attendances, AttendanceConvertCriteriaDTO convertCriteria) {
		
		List<AttendanceDTO> attendanceDTOs = new ArrayList<AttendanceDTO>();
		
		for (Attendance attendance : attendances) {
			attendanceDTOs.add(convertAttendanceToAttendanceDTO(attendance,convertCriteria));
		}
		
		return attendanceDTOs;

	}
	
	public AttendanceDTO convertAttendanceToAttendanceDTO(Attendance attendance, AttendanceConvertCriteriaDTO convertCriteria) {
		
		AttendanceDTO attendanceDTO = new AttendanceDTO();
		
		attendanceDTO.setAttendanceId(attendance.getAttendanceId());

	
		attendanceDTO.setIsPresent(attendance.getIsPresent());

	

		
		return attendanceDTO;
	}

	public ResultDTO updateAttendance(AttendanceDTO attendanceDTO, RequestDTO requestDTO) {
		
		Attendance attendance = attendanceDao.getById(attendanceDTO.getAttendanceId());

		attendance.setAttendanceId(ControllerUtils.setValue(attendance.getAttendanceId(), attendanceDTO.getAttendanceId()));

		attendance.setIsPresent(ControllerUtils.setValue(attendance.getIsPresent(), attendanceDTO.getIsPresent()));



        attendance = attendanceDao.save(attendance);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AttendanceDTO getAttendanceDTOById(Integer attendanceId) {
	
		Attendance attendance = attendanceDao.getById(attendanceId);
			
		
		AttendanceConvertCriteriaDTO convertCriteria = new AttendanceConvertCriteriaDTO();
		return(this.convertAttendanceToAttendanceDTO(attendance,convertCriteria));
	}







}
