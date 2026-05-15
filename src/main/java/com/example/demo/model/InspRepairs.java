package com.example.demo.model;

import java.math.BigDecimal;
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
@Table(name = "inspection_unauthorized_repairs")
public class InspRepairs {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="inspection_repairs_id", columnDefinition = "serial")
	private Long insprepairsid;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JsonIgnore
	@JoinColumn(name = "inspection_rpt_id")
	private Inspection_Report inspectionReport;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "repair_type_id")
	private InspectionRptRepairType inspRepairType;
	
	@Column(name="area")
	private BigDecimal area;
	
	@Column(name="remarks")
	private String remarks;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;
	
	@Column(name="detection_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private java.util.Date detectionDate;
	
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
	
	@Column(name="doc_link")
	private String docLink;
	
	@Column(name="location_repair")
	private String locationRepair;
	
	public String getLocationRepair() {
		return locationRepair;
	}

	public void setLocationRepair(String locationRepair) {
		this.locationRepair = locationRepair;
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
		public InspectionRptRepairType getInspRepairType() {
		return inspRepairType;
	}
	public void setInspRepairType(InspectionRptRepairType inspRepairType) {
		this.inspRepairType = inspRepairType;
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
	public Long getInsprepairsid() {
		return insprepairsid;
	}
	public void setInsprepairsid(Long insprepairsid) {
		this.insprepairsid = insprepairsid;
	}
	public Inspection_Report getInspectionReport() {
		return inspectionReport;
	}
	public void setInspectionReport(Inspection_Report inspectionReport) {
		this.inspectionReport = inspectionReport;
	}
	public BigDecimal getArea() {
		return area;
	}
	public void setArea(BigDecimal area) {
		this.area = area;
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
	public java.util.Date getDetectionDate() {
		return detectionDate;
	}
	public void setDetectionDate(java.util.Date detectionDate) {
		this.detectionDate = detectionDate;
	}
	public String getBreachsubtypeId() {
		return breachsubtypeId;
	}
	public void setBreachsubtypeId(String breachsubtypeId) {
		this.breachsubtypeId = breachsubtypeId;
	}
	public String getRowUpdateBy() {
		return rowUpdateBy;
	}
	public void setRowUpdateBy(String rowUpdateBy) {
		this.rowUpdateBy = rowUpdateBy;
	}
	/*
	 * @Override public String toString() { return "InspRepairs [insprepairsid=" +
	 * insprepairsid + ", inspectionReport=" + inspectionReport + ", area=" + area +
	 * ", remarks=" + remarks + ", updateBy=" + updateBy + ", updateTimestamp=" +
	 * updateTimestamp + ", detectionDate=" + detectionDate + ", breachsubtypeId=" +
	 * breachsubtypeId + ", rowUpdateBy=" + rowUpdateBy + "]"; }
	 */
	@Override
	public String toString() {
		return "InspRepairs [insprepairsid=" + insprepairsid + ", inspectionReport=" + inspectionReport + ", area="
				+ area + ", remarks=" + remarks + ", updateBy=" + updateBy + ", updateTimestamp=" + updateTimestamp
				+ ", detectionDate=" + detectionDate + ", breachsubtypeId=" + breachsubtypeId + ", rowUpdateBy="
				+ rowUpdateBy + ", surveyarea=" + surveyarea + ", surveyremarks=" + surveyremarks
				+ ", breachauthounautho=" + breachauthounautho + "]";
	}
	
	
	
}
