package com.example.demo.model;

import java.math.BigDecimal;
import java.util.Date;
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

@Entity
@Table(name = "inspection_mortage_permission")
public class InspectionRptMortagePermission {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="insp_mrtg_perm_id", columnDefinition = "serial")
	private Long inspRptMtrgPermissionId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "inspection_rpt_id")
	private Inspection_Report inspectionReport;
	
	@Column(name="person_name")
	private String personName;

	@Column(name="area")
	private BigDecimal area;
	
	@Column(name="amount")
	private BigDecimal amount;
	
	@Column(name="from_date")
	private Date fromDate;
	
	@Column(name="to_date")
	private Date toDate;
	
	@Column(name="detection_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private java.util.Date detectionDate;
	
	@Column(name="mortgagor")
	private String mortgagor;
	
	@Column(name="tenure")
	private String tenure;
	
	@Column(name="mortgagee")
	private String mortgagee;
	

	@Column(name="doc_link")
	private String docLink;

	@Column(name="location_mort")
	private String locationMort;
	
	@Column(name="remarkmort")
	private String remarkMort;
	
	public String getRemarkMort() {
		return remarkMort;
	}

	public void setRemarkMort(String remarkMort) {
		this.remarkMort = remarkMort;
	}

	public String getLocationMort() {
		return locationMort;
	}

	public void setLocationMort(String locationMort) {
		this.locationMort = locationMort;
	}

	public String getDocLink() {
		return docLink;
	}

	public void setDocLink(String docLink) {
		this.docLink = docLink;
	}

	
	 
	/*@Column(name="remarks")
	private String remarks;*/
	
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
	private boolean breachauthounautho;
	
	@Column(name="is_deleted")
	private boolean isDeleted;
	
	
	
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

	public String getMortgagor() {
		return mortgagor;
	}

	public void setMortgagor(String mortgagor) {
		this.mortgagor = mortgagor;
	}

	public String getTenure() {
		return tenure;
	}

	public void setTenure(String tenure) {
		this.tenure = tenure;
	}

	public String getMortgagee() {
		return mortgagee;
	}

	public void setMortgagee(String mortgagee) {
		this.mortgagee = mortgagee;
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

	public Long getInspRptMtrgPermissionId() {
		return inspRptMtrgPermissionId;
	}

	public void setInspRptMtrgPermissionId(Long inspRptMtrgPermissionId) {
		this.inspRptMtrgPermissionId = inspRptMtrgPermissionId;
	}

	public Inspection_Report getInspectionReport() {
		return inspectionReport;
	}

	public void setInspectionReport(Inspection_Report inspectionReport) {
		this.inspectionReport = inspectionReport;
	}

	public String getPersonName() {
		return personName;
	}

	public void setPersonName(String personName) {
		this.personName = personName;
	}

	public BigDecimal getArea() {
		return area;
	}

	public void setArea(BigDecimal area) {
		this.area = area;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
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
		return "InspectionRptMortagePermission [inspRptMtrgPermissionId=" + inspRptMtrgPermissionId
				+ ", inspectionReport=" + inspectionReport + ", personName=" + personName + ", area=" + area
				+ ", amount=" + amount + ", fromDate=" + fromDate + ", toDate=" + toDate + ", detectionDate="
				+ detectionDate + ", mortgagor=" + mortgagor + ", tenure=" + tenure + ", mortgagee=" + mortgagee
				+ ", docLink=" + docLink + ", locationMort=" + locationMort + ", remarkMort=" + remarkMort
				+ ", updateBy=" + updateBy + ", updateTimestamp=" + updateTimestamp + ", breachsubtypeId="
				+ breachsubtypeId + ", rowUpdateBy=" + rowUpdateBy + ", surveyarea=" + surveyarea + ", surveyremarks="
				+ surveyremarks + ", breachauthounautho=" + breachauthounautho + ", isDeleted=" + isDeleted + "]";
	}

	

	/*
	 * @Override public String toString() { return
	 * "InspectionRptMortagePermission [inspRptMtrgPermissionId=" +
	 * inspRptMtrgPermissionId + ", inspectionReport=" + inspectionReport +
	 * ", personName=" + personName + ", area=" + area + ", amount=" + amount +
	 * ", fromDate=" + fromDate + ", toDate=" + toDate + ", updateBy=" + updateBy +
	 * ", updateTimestamp=" + updateTimestamp + "]"; }
	 */
	
	
	
	
}
