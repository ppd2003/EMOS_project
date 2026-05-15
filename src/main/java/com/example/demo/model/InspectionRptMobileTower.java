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
@Table(name = "inspection_mobile_tower")
public class InspectionRptMobileTower {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="inspection_mobile_tower_id", columnDefinition = "serial")
	private Long inspRptMobTowerId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JsonIgnore
	@JoinColumn(name = "inspection_rpt_id")
	private Inspection_Report inspectionReport;
	
	@Column(name="installation_name")
	private String installationName;

	@Column(name="rate")
	private BigDecimal rate;
	
	@Column(name="from_date")
	private Date fromDate;
	
	@Column(name="to_date")
	private Date toDate;
	
	@Column(name="remarks")
	private String remarks;
	
	@Column(name="detection_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private java.util.Date detectionDate;
	
	@Column(name="occupant_name")
	private String occupantName;
	
	@Column(name="agreement_date")
	@DateTimeFormat(pattern = "dd-MM-yyyy")
	private java.util.Date agreementDate;
	
	@Column(name="agreement_amount")
	private BigDecimal agreementAmount;
	
	
	@Column(name="refund_nonrefund")
	private String refund_nonrefund;
	
	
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
	
	@Column(name="location_mobt")
	private String locationMobT;
	
	public String getLocationMobT() {
		return locationMobT;
	}

	public void setLocationMobT(String locationMobT) {
		this.locationMobT = locationMobT;
	}

	public String getDocLink() {
		return docLink;
	}

	public void setDocLink(String docLink) {
		this.docLink = docLink;
	}
	
	
	/*@Column(name = "location_identification_no")
	private String locationIdentificationNo;*/
	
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

	public String getRefund_nonrefund() {
		return refund_nonrefund;
	}

	public void setRefund_nonrefund(String refund_nonrefund) {
		this.refund_nonrefund = refund_nonrefund;
	}

	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	@Transient
	private String breachsubtypeId;
	
	@Column(name = "row_update_by")
	private String rowUpdateBy;
	
	
	
	public java.util.Date getDetectionDate() {
		return detectionDate;
	}

	public void setDetectionDate(java.util.Date detectionDate) {
		this.detectionDate = detectionDate;
	}

	public String getOccupantName() {
		return occupantName;
	}

	public void setOccupantName(String occupantName) {
		this.occupantName = occupantName;
	}

	public java.util.Date getAgreementDate() {
		return agreementDate;
	}

	public void setAgreementDate(java.util.Date agreementDate) {
		this.agreementDate = agreementDate;
	}

	

	public BigDecimal getAgreementAmount() {
		return agreementAmount;
	}

	public void setAgreementAmount(BigDecimal agreementAmount) {
		this.agreementAmount = agreementAmount;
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

	public Long getInspRptMobTowerId() {
		return inspRptMobTowerId;
	}

	public void setInspRptMobTowerId(Long inspRptMobTowerId) {
		this.inspRptMobTowerId = inspRptMobTowerId;
	}

	public Inspection_Report getInspectionReport() {
		return inspectionReport;
	}

	public void setInspectionReport(Inspection_Report inspectionReport) {
		this.inspectionReport = inspectionReport;
	}

	public String getInstallationName() {
		return installationName;
	}

	public void setInstallationName(String installationName) {
		this.installationName = installationName;
	}

	public BigDecimal getRate() {
		return rate;
	}

	public void setRate(BigDecimal rate) {
		this.rate = rate;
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
		return "InspectionRptMobileTower [inspRptMobTowerId=" + inspRptMobTowerId + ", inspectionReport="
				+ inspectionReport + ", installationName=" + installationName + ", rate=" + rate + ", fromDate="
				+ fromDate + ", toDate=" + toDate + ", remarks=" + remarks + ", detectionDate=" + detectionDate
				+ ", occupantName=" + occupantName + ", agreementDate=" + agreementDate + ", agreementAmount="
				+ agreementAmount + ", refund_nonrefund=" + refund_nonrefund + ", surveyarea=" + surveyarea
				+ ", surveyremarks=" + surveyremarks + ", breachauthounautho=" + breachauthounautho + ", updateBy="
				+ updateBy + ", updateTimestamp=" + updateTimestamp + ", breachsubtypeId=" + breachsubtypeId
				+ ", rowUpdateBy=" + rowUpdateBy + "]";
	}

	
	
}
