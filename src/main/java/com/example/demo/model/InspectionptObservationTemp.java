package com.example.demo.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "inspection_rpt_observation_temp")
public class InspectionptObservationTemp {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "inspection_obs_id", columnDefinition = "serial")
	private int inspectionObsId;

	@Column(name = "inspection_rpt_id")
	private int inspectionRptId;

	@Column(name = "date_of_major_breach_1")
	private String dateOfMajorBreach1;

	@Column(name = "area_affected_major_1 ")
	private String majorArea1;

	@Column(name = "rmk_major_1")
	private String rmkMajor1;

	@Column(name = "major_minor_breach")
	private String majorMinorBreach;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "created_timestamp")
	private Timestamp createdTimestamp;

	@Column(name = "is_delete")
	private boolean isDelete;

	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	@Column(name = "breach_sub_type")
	private String breachSubType;

	public int getInspectionObsId() {
		return inspectionObsId;
	}

	public void setInspectionObsId(int inspectionObsId) {
		this.inspectionObsId = inspectionObsId;
	}

	public int getInspectionRptId() {
		return inspectionRptId;
	}

	public void setInspectionRptId(int inspectionRptId) {
		this.inspectionRptId = inspectionRptId;
	}

	public String getDateOfMajorBreach1() {
		return dateOfMajorBreach1;
	}

	public void setDateOfMajorBreach1(String dateOfMajorBreach1) {
		this.dateOfMajorBreach1 = dateOfMajorBreach1;
	}

	public String getMajorArea1() {
		return majorArea1;
	}

	public void setMajorArea1(String majorArea1) {
		this.majorArea1 = majorArea1;
	}

	public String getRmkMajor1() {
		return rmkMajor1;
	}

	public void setRmkMajor1(String rmkMajor1) {
		this.rmkMajor1 = rmkMajor1;
	}

	public String getMajorMinorBreach() {
		return majorMinorBreach;
	}

	public void setMajorMinorBreach(String majorMinorBreach) {
		this.majorMinorBreach = majorMinorBreach;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Timestamp getCreatedTimestamp() {
		return createdTimestamp;
	}

	public void setCreatedTimestamp(Timestamp createdTimestamp) {
		this.createdTimestamp = createdTimestamp;
	}

	public boolean isDelete() {
		return isDelete;
	}

	public void setDelete(boolean isDelete) {
		this.isDelete = isDelete;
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

	public String getBreachSubType() {
		return breachSubType;
	}

	public void setBreachSubType(String breachSubType) {
		this.breachSubType = breachSubType;
	}

	@Override
	public String toString() {
		return "InspectionptObservationTemp [inspectionObsId=" + inspectionObsId + ", inspectionRptId="
				+ inspectionRptId + ", dateOfMajorBreach1=" + dateOfMajorBreach1 + ", majorArea1=" + majorArea1
				+ ", rmkMajor1=" + rmkMajor1 + ", majorMinorBreach=" + majorMinorBreach + ", createdBy=" + createdBy
				+ ", createdTimestamp=" + createdTimestamp + ", isDelete=" + isDelete + ", updateBy=" + updateBy
				+ ", updateTimestamp=" + updateTimestamp + ", breachSubType=" + breachSubType + "]";
	}
	
	
}
