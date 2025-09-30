package com.kumon.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="lesson_plans")
@Getter @Setter @NoArgsConstructor
public class LessonPlan {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="lesson_plan_id")
	private Integer lessonPlanId;
    
  	@Column(name="details")
	private String details;
    
  	@Column(name="resources")
	private String resources;
    
	




}
