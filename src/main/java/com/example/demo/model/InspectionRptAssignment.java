package com.example.demo.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name = "inspection_assignment")
public class InspectionRptAssignment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="inspection_assignment_id", columnDefinition = "serial")
	private Long inspRptAssignmentId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JsonIgnore
	@JoinColumn(name = "inspection_rpt_id")
	private Inspection_Report inspectionReport;
	
	@Column(name="extent")
	private char extent;
	
	@Column(name="assignee_name")
	private String assigneeName;
	
	@Column(name="area")
	private BigDecimal area;
	
	@Column(name="location")
	private String location;
	
	@Column(name="actual_user")
	private String actualUser;
	
	@Column(name="assignment_date")
	@DateTimeFormat(pattern = "dd-MM-yyyy")
	private java.util.Date assignmentDate;
	
	@Column(name="detection_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private java.util.Date detectionDate;
	
	@Column(name="remarks")
	private String remarks;
	
	/*@Column(name = "location_identification_no")
	private String locationIdentificationNo;*/
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	@Transient
	private String breachsubtypeId;
	@Column(name = "row_update_by")
	private String rowUpdateBy;
	
	
	@Column(name="survey_area")
	private BigDecimal surveyarea;
	
	@Column(name="survey_remark")
	private String surveyremarks;
	
	@Column(name="breach_autho_unautho")
	private Boolean breachauthounautho;
	
	@Column(name="is_deleted")
	private boolean isDeleted;
	
	@Column(name="doc_link")
	private String docLink;
	
	public String getDocLink() {
		return docLink;
	}

	public void setDocLink(String docLink) {
		this.docLink = docLink;
	}
	
	
	public boolean isDeleted() {
		return isDeleted;
	}

	public void setDeleted(boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public java.util.Date getDetectionDate() {
		return detectionDate;
	}

	public void setDetectionDate(java.util.Date detectionDate) {
		this.detectionDate = detectionDate;
	}

	public String getRowUpdateBy() {
		return rowUpdateBy;
	}

	public void setRowUpdateBy(String rowUpdateBy) {
		this.rowUpdateBy = rowUpdateBy;
	}
	public String getBreachsubtypeId() {
		return breachsubtypeId;
	}

	public void setBreachsubtypeId(String breachsubtypeId) {
		this.breachsubtypeId = breachsubtypeId;
	}

	public Long getInspRptAssignmentId() {
		return inspRptAssignmentId;
	}

	public void setInspRptAssignmentId(Long inspRptAssignmentId) {
		this.inspRptAssignmentId = inspRptAssignmentId;
	}

	public Inspection_Report getInspectionReport() {
		return inspectionReport;
	}

	public void setInspectionReport(Inspection_Report inspectionReport) {
		this.inspectionReport = inspectionReport;
	}

	public char getExtent() {
		return extent;
	}

	public void setExtent(char extent) {
		this.extent = extent;
	}

	public String getAssigneeName() {
		return assigneeName;
	}

	public void setAssigneeName(String assigneeName) {
		this.assigneeName = assigneeName;
	}

	public BigDecimal getArea() {
		return area;
	}

	public void setArea(BigDecimal area) {
		this.area = area;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getActualUser() {
		return actualUser;
	}

	public void setActualUser(String actualUser) {
		this.actualUser = actualUser;
	}

	public java.util.Date getAssignmentDate() {
		return assignmentDate;
	}

	public void setAssignmentDate(java.util.Date assignmentDate) {
		this.assignmentDate = assignmentDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}

	public Timestamp getUpdateTimestamp() {
		return updateTimestamp;
	}

	public void setUpdateTimestamp(Timestamp updateTimestamp) {
		this.updateTimestamp = updateTimestamp;
	}
	
	

	/*public String getLocationIdentificationNo() {
		return locationIdentificationNo;
	}

	public void setLocationIdentificationNo(String locationIdentificationNo) {
		this.locationIdentificationNo = locationIdentificationNo;
	}*/
	
	

	public BigDecimal getSurveyarea() {
		return surveyarea;
	}

	public void setSurveyarea(BigDecimal surveyarea) {
		this.surveyarea = surveyarea;
	}

	public String getSurveyremarks() {
		return surveyremarks;
	}

	public void setSurveyremarks(String surveyremarks) {
		this.surveyremarks = surveyremarks;
	}

	public boolean isBreachauthounautho() {
		return breachauthounautho;
	}

	public void setBreachauthounautho(boolean breachauthounautho) {
		this.breachauthounautho = breachauthounautho;
	}

	@Override
	public String toString() {
		return "InspectionRptAssignment [inspRptAssignmentId=" + inspRptAssignmentId + ", inspectionReport="
				+ inspectionReport + ", extent=" + extent + ", assigneeName=" + assigneeName + ", area=" + area
				+ ", location=" + location + ", actualUser=" + actualUser + ", assignmentDate=" + assignmentDate
				+ ", detectionDate=" + detectionDate + ", remarks=" + remarks + ", updateBy=" + updateBy
				+ ", updateTimestamp=" + updateTimestamp + ", breachsubtypeId=" + breachsubtypeId + ", rowUpdateBy="
				+ rowUpdateBy + ", surveyarea=" + surveyarea + ", surveyremarks=" + surveyremarks
				+ ", breachauthounautho=" + breachauthounautho + "]";
	}

	/*
	 * @Override public String toString() { return
	 * "InspectionRptAssignment [inspRptAssignmentId=" + inspRptAssignmentId +
	 * ", inspectionReport=" + inspectionReport + ", extent=" + extent +
	 * ", assigneeName=" + assigneeName + ", area=" + area + ", location=" +
	 * location + ", actualUser=" + actualUser + ", assignmentDate=" +
	 * assignmentDate + ", remarks=" + remarks + ", updateBy=" + updateBy +
	 * ", updateTimestamp=" + updateTimestamp + "]"; }
	 */
	
	
	
	
}
