package com.example.demo.model;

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

import org.springframework.stereotype.Component;

@Entity
@Component
@Table(name="inspection_rmk_temp")
public class InspectionRptRemarksTemp {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="inspection_rmk_id", columnDefinition = "serial")
	private Long inspectionRemarkId;
	
	/*@Column(name="inspection_rpt_id")
	private Long inspectionRptId;*/
	
	@Column(name="remark")
	private String remark;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "inspection_rpt_id")
	private Inspection_ReportTemp inspReport;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;
	
	@Column(name = "row_update_by")
	private String rowUpdateBy;

	public Long getInspectionRemarkId() {
		return inspectionRemarkId;
	}

	public void setInspectionRemarkId(Long inspectionRemarkId) {
		this.inspectionRemarkId = inspectionRemarkId;
	}

	/*public Long getInspectionRptId() {
		return inspectionRptId;
	}

	public void setInspectionRptId(Long inspectionRptId) {
		this.inspectionRptId = inspectionRptId;
	}*/

	public String getRemark() {
		return remark;
	}

	public Inspection_ReportTemp getInspReport() {
		return inspReport;
	}

	public void setInspReport(Inspection_ReportTemp inspReport) {
		this.inspReport = inspReport;
	}

	public void setRemark(String remark) {
		this.remark = remark;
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

	public String getRowUpdateBy() {
		return rowUpdateBy;
	}

	public void setRowUpdateBy(String rowUpdateBy) {
		this.rowUpdateBy = rowUpdateBy;
	}

	public void setUpdateTimestamp(Timestamp updateTimestamp) {
		this.updateTimestamp = updateTimestamp;
	}

	@Override
	public String toString() {
		return "InspectionRptRemarks [inspectionRemarkId=" + inspectionRemarkId + ", remark=" + remark + ", inspReport="
				+ inspReport + ", updateBy=" + updateBy + ", updateTimestamp=" + updateTimestamp + ", rowUpdateBy="
				+ rowUpdateBy + "]";
	}

	

	
	
}
