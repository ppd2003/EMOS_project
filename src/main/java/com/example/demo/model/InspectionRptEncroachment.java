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

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "inspection_encroachment")
public class InspectionRptEncroachment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="insp_encroachment_id", columnDefinition = "serial")
	
	private Long inspRptEncroachmentId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JsonIgnore
	@JoinColumn(name = "inspection_rpt_id")
	private Inspection_Report inspectionReport;
	
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "en_type_id")
	/*@JsonManagedReference*/
    private InspectionRptEncroachmentType inspEncroachmentType;
	
	/*@Column(name="enchroachment_type_id") 
	private int encroachmentTypeId;*/

	@Column(name="area")
	private BigDecimal area;
	
	@Column(name="enchroachment_date")
	@DateTimeFormat(pattern = "dd-MM-yyyy")
	private java.util.Date encroachmentDate;
	
	@Column(name="removal_date")
	@DateTimeFormat(pattern = "dd-MM-yyyy")
	private java.util.Date removalDate;
	
	@Column(name="remarks")
	private String remarks;
	
	@Column(name="detection_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private java.util.Date detectionDate;
	
	/*@Column(name = "location_identification_no")
	private String locationIdentificationNo;*/
	
	@Column(name = "doc_link_encr")
	private String docLinkEncr;
	
	@Column(name="location_ench")
	private String locationEnch;
	
	public String getLocationEnch() {
		return locationEnch;
	}

	public void setLocationEnch(String locationEnch) {
		this.locationEnch = locationEnch;
	}

	public String getDocLinkEncr() {
		return docLinkEncr;
	}

	public void setDocLinkEncr(String docLinkEncr) {
		this.docLinkEncr = docLinkEncr;
	}

	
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
	private boolean breachauthounautho;
	
	@Column(name="encroachment_details")
	private String encroachmentdetails;
	
	@Column(name="is_deleted")
	private boolean isDeleted;
	
	
	
	
	public boolean isDeleted() {
		return isDeleted;
	}

	public void setDeleted(boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getEncroachmentdetails() {
		return encroachmentdetails;
	}

	public void setEncroachmentdetails(String encroachmentdetails) {
		this.encroachmentdetails = encroachmentdetails;
	}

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

	public Long getInspRptEncroachmentId() {
		return inspRptEncroachmentId;
	}

	public void setInspRptEncroachmentId(Long inspRptEncroachmentId) {
		this.inspRptEncroachmentId = inspRptEncroachmentId;
	}

	public Inspection_Report getInspectionReport() {
		return inspectionReport;
	}

	public void setInspectionReport(Inspection_Report inspectionReport) {
		this.inspectionReport = inspectionReport;
	}

	public InspectionRptEncroachmentType getInspEncroachmentType() {
		return inspEncroachmentType;
	}

	public void setInspEncroachmentType(InspectionRptEncroachmentType inspEncroachmentType) {
		this.inspEncroachmentType = inspEncroachmentType;
	}

	public BigDecimal getArea() {
		return area;
	}

	public void setArea(BigDecimal area) {
		this.area = area;
	}

	public java.util.Date getEncroachmentDate() {
		return encroachmentDate;
	}

	public void setEncroachmentDate(java.util.Date encroachmentDate) {
		this.encroachmentDate = encroachmentDate;
	}

	public java.util.Date getRemovalDate() {
		return removalDate;
	}

	public void setRemovalDate(java.util.Date removalDate) {
		this.removalDate = removalDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/*public String getLocationIdentificationNo() {
		return locationIdentificationNo;
	}

	public void setLocationIdentificationNo(String locationIdentificationNo) {
		this.locationIdentificationNo = locationIdentificationNo;
	}*/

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

	@Override
	public String toString() {
		return "InspectionRptEncroachment [inspRptEncroachmentId=" + inspRptEncroachmentId + ", inspectionReport="
				+ inspectionReport + ", inspEncroachmentType=" + inspEncroachmentType + ", area=" + area
				+ ", encroachmentDate=" + encroachmentDate + ", removalDate=" + removalDate + ", remarks=" + remarks
				+ ", detectionDate=" + detectionDate + ", updateBy=" + updateBy + ", updateTimestamp=" + updateTimestamp
				+ ", breachsubtypeId=" + breachsubtypeId + ", rowUpdateBy=" + rowUpdateBy + ", surveyarea=" + surveyarea
				+ ", surveyremarks=" + surveyremarks + ", breachauthounautho=" + breachauthounautho + "]";
	}
	
	
	
	
}
