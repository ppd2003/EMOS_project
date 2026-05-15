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
@Table(name = "inspection_change_of_use") 
public class InspectionRptChangeOfUse {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="inspection_change_id", columnDefinition = "serial")
	private Long inspRptChangeOfUseId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JsonIgnore
	@JoinColumn(name = "inspection_rpt_id")
	private Inspection_Report inspectionReport;
	
	@Column(name="extent")
	private char extent;
	
	@Column(name="present_use")
	private String presentUse;
	
	@Column(name="existing_use_area")
	private BigDecimal area;
	
	@Column(name="sanctioned_use")
	private String sanctionedUse;
	
	@Column(name="user_name")
	private String userName;
	
	@Column(name="from_date")
	private Date fromDate;
	
	@Column(name="to_date")
	private Date toDate;
	
	@Column(name="remarks")
	private String remarks;
	
	@Column(name="detection_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private java.util.Date detectionDate;
	
	@Transient
	private String breachsubtypeId;
	
	/*@Column(name = "location_identification_no")
	private String locationIdentificationNo;*/
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	/*public String getLocationIdentificationNo() {
		return locationIdentificationNo;
	}

	public void setLocationIdentificationNo(String locationIdentificationNo) {
		this.locationIdentificationNo = locationIdentificationNo;
	}*/
	@Column(name = "row_update_by")
	private String rowUpdateBy;
	
	
	@Column(name="survey_area")
	private BigDecimal surveyarea;
	
	@Column(name="survey_remark")
	private String surveyremarks;
	
	@Column(name="breach_autho_unautho")
	private boolean breachauthounautho;
	
	@Column(name="is_deleted")
	private boolean isDeleted;
	
	@Column(name="doc_link")
	private String docLink;
	
	@Column(name="location_cou")
	private String locationCou;
	
	public String getLocationCou() {
		return locationCou;
	}

	public void setLocationCou(String locationCou) {
		this.locationCou = locationCou;
	}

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
	public Long getInspRptChangeOfUseId() {
		return inspRptChangeOfUseId;
	}

	public String getBreachsubtypeId() {
		return breachsubtypeId;
	}

	public void setBreachsubtypeId(String breachsubtypeId) {
		this.breachsubtypeId = breachsubtypeId;
	}

	public void setInspRptChangeOfUseId(Long inspRptChangeOfUseId) {
		this.inspRptChangeOfUseId = inspRptChangeOfUseId;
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

	public String getPresentUse() {
		return presentUse;
	}

	public void setPresentUse(String presentUse) {
		this.presentUse = presentUse;
	}

	public BigDecimal getArea() {
		return area;
	}

	public void setArea(BigDecimal area) {
		this.area = area;
	}

	public String getSanctionedUse() {
		return sanctionedUse;
	}

	public void setSanctionedUse(String sanctionedUse) {
		this.sanctionedUse = sanctionedUse;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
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

	@Override
	public String toString() {
		return "InspectionRptChangeOfUse [inspRptChangeOfUseId=" + inspRptChangeOfUseId + ", inspectionReport="
				+ inspectionReport + ", extent=" + extent + ", presentUse=" + presentUse + ", area=" + area
				+ ", sanctionedUse=" + sanctionedUse + ", userName=" + userName + ", fromDate=" + fromDate + ", toDate="
				+ toDate + ", remarks=" + remarks + ", detectionDate=" + detectionDate + ", breachsubtypeId="
				+ breachsubtypeId + ", updateBy=" + updateBy + ", updateTimestamp=" + updateTimestamp + ", rowUpdateBy="
				+ rowUpdateBy + ", surveyarea=" + surveyarea + ", surveyremarks=" + surveyremarks
				+ ", breachauthounautho=" + breachauthounautho + "]";
	}

	/*
	 * @Override public String toString() { return
	 * "InspectionRptChangeOfUse [inspRptChangeOfUseId=" + inspRptChangeOfUseId +
	 * ", inspectionReport=" + inspectionReport + ", extent=" + extent +
	 * ", presentUse=" + presentUse + ", area=" + area + ", sanctionedUse=" +
	 * sanctionedUse + ", userName=" + userName + ", fromDate=" + fromDate +
	 * ", toDate=" + toDate + ", remarks=" + remarks + ", updateBy=" + updateBy +
	 * ", updateTimestamp=" + updateTimestamp + "]"; }
	 */
	
	
	
	
}
