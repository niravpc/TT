package com.grownited.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // create table
@Table(name="projects") // this will assign table name =>projects
public class ProjectEntity {

	@Id // primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment
	private Integer projectId;

	@Column(nullable = false)
	private String title;
	
	private String description;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Status status; // lead, notStarted, hold, inProgress, completed
	
	private String docURL;
	
	@Column(precision = 10, scale = 2)
	private BigDecimal estimatedHours; // Double => stores no.s in binary format, which causes precision errors
	
	@Column(precision = 10, scale = 2)
	private BigDecimal totalUtilizedHours;
	
	private LocalDate projectStartDate;		
	private LocalDate projectCompletionDate;
	
	
	
	
	public Integer getProjectId() {
		return projectId;
	}
	public void setProjectId(Integer projectId) {
		this.projectId = projectId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public String getDocURL() {
		return docURL;
	}
	public void setDocURL(String docURL) {
		this.docURL = docURL;
	}
	public BigDecimal getEstimatedHours() {
		return estimatedHours;
	}
	public void setEstimatedHours(BigDecimal estimatedHours) {
		this.estimatedHours = estimatedHours;
	}
	public BigDecimal getTotalUtilizedHours() {
		return totalUtilizedHours;
	}
	public void setTotalUtilizedHours(BigDecimal totalUtilizedHours) {
		this.totalUtilizedHours = totalUtilizedHours;
	}
	public LocalDate getProjectStartDate() {
		return projectStartDate;
	}
	public void setProjectStartDate(LocalDate projectStartDate) {
		this.projectStartDate = projectStartDate;
	}
	public LocalDate getProjectCompletionDate() {
		return projectCompletionDate;
	}
	public void setProjectCompletionDate(LocalDate projectCompletionDate) {
		this.projectCompletionDate = projectCompletionDate;
	}
	
	
	// -------------------
    // Nested Public Enums
    // -------------------
	
	public enum Status {
	    LEAD,
	    NOT_STARTED,
	    HOLD,
	    IN_PROGRESS,
	    COMPLETED
	}
	
}
