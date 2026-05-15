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

@Entity
@Table(name = "inspection_construction_temp")
public class InspectionRptConstructionTemp {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="inspection_constr_id", columnDefinition = "serial")
	private Long inspRptConstrId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "inspection_rpt_id")
	private Inspection_Report inspectionReport;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "constr_type_id")
	private InspectionRptConstrType inspCnstrType;
	
	/*@Column(name="constr_type_id") 
	private int constructionTypeId;*/

	@Column(name="area")
	private BigDecimal area;
	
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

	public Long getInspRptConstrId() {
		return inspRptConstrId;
	}

	public void setInspRptConstrId(Long inspRptConstrId) {
		this.inspRptConstrId = inspRptConstrId;
	}

	public Inspection_Report getInspectionReport() {
		return inspectionReport;
	}

	public void setInspectionReport(Inspection_Report inspectionReport) {
		this.inspectionReport = inspectionReport;
	}

	public InspectionRptConstrType getInspCnstrType() {
		return inspCnstrType;
	}

	public void setInspCnstrType(InspectionRptConstrType inspCnstrType) {
		this.inspCnstrType = inspCnstrType;
	}

	public BigDecimal getArea() {
		return area;
	}

	public void setArea(BigDecimal area) {
		this.area = area;
	}

	public java.util.Date getDetectionDate() {
		return detectionDate;
	}

	public void setDetectionDate(java.util.Date detectionDate) {
		this.detectionDate = detectionDate;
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
		return "InspectionRptConstruction [inspRptConstrId=" + inspRptConstrId + ", inspectionReport="
				+ inspectionReport + ", inspCnstrType=" + inspCnstrType + ", area=" + area + ", detectionDate="
				+ detectionDate + ", remarks=" + remarks + ", updateBy=" + updateBy + ", updateTimestamp=" + updateTimestamp + "]";
	}
	
	
}
