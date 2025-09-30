package com.kumon.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kumon.domain.Attendance;
import com.kumon.dto.AttendanceDTO;
import com.kumon.dto.AttendanceSearchDTO;
import com.kumon.dto.AttendancePageDTO;
import com.kumon.dto.AttendanceConvertCriteriaDTO;
import com.kumon.service.GenericService;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AttendanceService extends GenericService<Attendance, Integer> {

	List<Attendance> findAll();

	ResultDTO addAttendance(AttendanceDTO attendanceDTO, RequestDTO requestDTO);

	ResultDTO updateAttendance(AttendanceDTO attendanceDTO, RequestDTO requestDTO);

    Page<Attendance> getAllAttendances(Pageable pageable);

    Page<Attendance> getAllAttendances(Specification<Attendance> spec, Pageable pageable);

	ResponseEntity<AttendancePageDTO> getAttendances(AttendanceSearchDTO attendanceSearchDTO);
	
	List<AttendanceDTO> convertAttendancesToAttendanceDTOs(List<Attendance> attendances, AttendanceConvertCriteriaDTO convertCriteria);

	AttendanceDTO getAttendanceDTOById(Integer attendanceId);







}





