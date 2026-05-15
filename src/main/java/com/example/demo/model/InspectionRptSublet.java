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
@Table(name = "inspection_sublet")
public class InspectionRptSublet {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="inspection_sublet_id", columnDefinition = "serial")
	private Long inspRptSubletId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JsonIgnore
	@JoinColumn(name = "inspection_rpt_id")
	private Inspection_Report inspectionReport;
	
	@Column(name="extent")
	private char extent;
	
	@Column(name="actual_occupant")
	private String acualOccupant;
	
	@Column(name="area")
	private BigDecimal area;
	
	@Column(name="location")
	private String location;
	
	@Column(name="actual_user")
	private String actualUser;
	
	@Column(name="contact_no")
	private String contactNo;
	
	@Column(name="email")
	private String email;
	
	@Column(name="from_date")
	private Date fromDate;
	
	@Column(name="to_date")
	private Date toDate;
	
	@Column(name="detection_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private java.util.Date detectionDate;
	
	@Column(name="remarks")
	private String remarks;
	
	@Transient
	private String breachsubtypeId;
	/*@Column(name = "location_identification_no")
	private String locationIdentificationNo;*/
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;
	
	@Column(name = "row_update_by")
	private String rowUpdateBy;
	
	@Column(name="survey_area")
	private BigDecimal surveyarea;
	
	@Column(name="survey_remark")
	private String surveyremarks;
	
	@Column(name="breach_autho_unautho")
	private boolean breachauthounautho;
	
	@Column(name="extension_number")
	private String extensionNumber;
	
	@Column(name = "landline_number")
	private String landlineNumber;
	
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

	public String getExtensionNumber() {
		return extensionNumber;
	}

	public void setExtensionNumber(String extensionNumber) {
		this.extensionNumber = extensionNumber;
	}

	public String getLandlineNumber() {
		return landlineNumber;
	}

	public void setLandlineNumber(String landlineNumber) {
		this.landlineNumber = landlineNumber;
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
	/*public String getLocationIdentificationNo() {
		return locationIdentificationNo;
	}

	public void setLocationIdentificationNo(String locationIdentificationNo) {
		this.locationIdentificationNo = locationIdentificationNo;
	}*/

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getBreachsubtypeId() {
		return breachsubtypeId;
	}

	public void setBreachsubtypeId(String breachsubtypeId) {
		this.breachsubtypeId = breachsubtypeId;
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

	public Long getInspRptSubletId() {
		return inspRptSubletId;
	}

	public void setInspRptSubletId(Long inspRptSubletId) {
		this.inspRptSubletId = inspRptSubletId;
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

	public String getAcualOccupant() {
		return acualOccupant;
	}

	public void setAcualOccupant(String acualOccupant) {
		this.acualOccupant = acualOccupant;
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

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Override
	public String toString() {
		return "InspectionRptSublet [inspRptSubletId=" + inspRptSubletId + ", inspectionReport=" + inspectionReport
				+ ", extent=" + extent + ", acualOccupant=" + acualOccupant + ", area=" + area + ", location="
				+ location + ", actualUser=" + actualUser + ", contactNo=" + contactNo + ", email=" + email
				+ ", fromDate=" + fromDate + ", toDate=" + toDate + ", detectionDate=" + detectionDate + ", remarks="
				+ remarks + ", breachsubtypeId=" + breachsubtypeId + ", updateBy=" + updateBy + ", updateTimestamp="
				+ updateTimestamp + ", rowUpdateBy=" + rowUpdateBy + ", surveyarea=" + surveyarea + ", surveyremarks="
				+ surveyremarks + ", breachauthounautho=" + breachauthounautho + "]";
	}

	/*
	 * @Override public String toString() { return
	 * "InspectionRptSublet [inspRptSubletId=" + inspRptSubletId +
	 * ", inspectionReport=" + inspectionReport + ", extent=" + extent +
	 * ", acualOccupant=" + acualOccupant + ", area=" + area + ", location=" +
	 * location + ", actualUser=" + actualUser + ", fromDate=" + fromDate +
	 * ", toDate=" + toDate + ", remarks=" + remarks + ", updateBy=" + updateBy +
	 * ", updateTimestamp=" + updateTimestamp + "]"; }
	 */
	
	

	
	
	
}
