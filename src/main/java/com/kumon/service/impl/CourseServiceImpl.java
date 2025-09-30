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
import com.kumon.dao.CourseDAO;
import com.kumon.domain.Course;
import com.kumon.dto.CourseDTO;
import com.kumon.dto.CourseSearchDTO;
import com.kumon.dto.CoursePageDTO;
import com.kumon.dto.CourseConvertCriteriaDTO;
import com.kumon.dto.common.RequestDTO;
import com.kumon.dto.common.ResultDTO;
import com.kumon.service.CourseService;
import com.kumon.util.ControllerUtils;





@Service
public class CourseServiceImpl extends GenericServiceImpl<Course, Integer> implements CourseService {

    private final static Logger logger = LoggerFactory.getLogger(CourseServiceImpl.class);

	@Autowired
	CourseDAO courseDao;

	


	@Override
	public GenericDAO<Course, Integer> getDAO() {
		return (GenericDAO<Course, Integer>) courseDao;
	}
	
	public List<Course> findAll () {
		List<Course> courses = courseDao.findAll();
		
		return courses;	
		
	}

	public ResultDTO addCourse(CourseDTO courseDTO, RequestDTO requestDTO) {

		Course course = new Course();

		course.setCourseId(courseDTO.getCourseId());


		course.setTitle(courseDTO.getTitle());


		course.setDescription(courseDTO.getDescription());


		course.setDuration(courseDTO.getDuration());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		course = courseDao.save(course);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Course> getAllCourses(Pageable pageable) {
		return courseDao.findAll(pageable);
	}

	public Page<Course> getAllCourses(Specification<Course> spec, Pageable pageable) {
		return courseDao.findAll(spec, pageable);
	}

	public ResponseEntity<CoursePageDTO> getCourses(CourseSearchDTO courseSearchDTO) {
	
			Integer courseId = courseSearchDTO.getCourseId(); 
 			String title = courseSearchDTO.getTitle(); 
 			String description = courseSearchDTO.getDescription(); 
  			String sortBy = courseSearchDTO.getSortBy();
			String sortOrder = courseSearchDTO.getSortOrder();
			String searchQuery = courseSearchDTO.getSearchQuery();
			Integer page = courseSearchDTO.getPage();
			Integer size = courseSearchDTO.getSize();

	        Specification<Course> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, courseId, "courseId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, title, "title"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("title")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Course> courses = this.getAllCourses(spec, pageable);
		
		//System.out.println(String.valueOf(courses.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(courses.getTotalPages()));
		
		List<Course> coursesList = courses.getContent();
		
		CourseConvertCriteriaDTO convertCriteria = new CourseConvertCriteriaDTO();
		List<CourseDTO> courseDTOs = this.convertCoursesToCourseDTOs(coursesList,convertCriteria);
		
		CoursePageDTO coursePageDTO = new CoursePageDTO();
		coursePageDTO.setCourses(courseDTOs);
		coursePageDTO.setTotalElements(courses.getTotalElements());
		return ResponseEntity.ok(coursePageDTO);
	}

	public List<CourseDTO> convertCoursesToCourseDTOs(List<Course> courses, CourseConvertCriteriaDTO convertCriteria) {
		
		List<CourseDTO> courseDTOs = new ArrayList<CourseDTO>();
		
		for (Course course : courses) {
			courseDTOs.add(convertCourseToCourseDTO(course,convertCriteria));
		}
		
		return courseDTOs;

	}
	
	public CourseDTO convertCourseToCourseDTO(Course course, CourseConvertCriteriaDTO convertCriteria) {
		
		CourseDTO courseDTO = new CourseDTO();
		
		courseDTO.setCourseId(course.getCourseId());

	
		courseDTO.setTitle(course.getTitle());

	
		courseDTO.setDescription(course.getDescription());

	
		courseDTO.setDuration(course.getDuration());

	

		
		return courseDTO;
	}

	public ResultDTO updateCourse(CourseDTO courseDTO, RequestDTO requestDTO) {
		
		Course course = courseDao.getById(courseDTO.getCourseId());

		course.setCourseId(ControllerUtils.setValue(course.getCourseId(), courseDTO.getCourseId()));

		course.setTitle(ControllerUtils.setValue(course.getTitle(), courseDTO.getTitle()));

		course.setDescription(ControllerUtils.setValue(course.getDescription(), courseDTO.getDescription()));

		course.setDuration(ControllerUtils.setValue(course.getDuration(), courseDTO.getDuration()));



        course = courseDao.save(course);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CourseDTO getCourseDTOById(Integer courseId) {
	
		Course course = courseDao.getById(courseId);
			
		
		CourseConvertCriteriaDTO convertCriteria = new CourseConvertCriteriaDTO();
		return(this.convertCourseToCourseDTO(course,convertCriteria));
	}







}
