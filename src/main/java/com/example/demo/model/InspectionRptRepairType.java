package com.example.demo.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "m_repair_type")
public class InspectionRptRepairType {
	
	@Id
	@Column(name = "repair_type_id")
	private int repairTypeId;
	
	@Column(name = "repair_type")
	private String repairType;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;
	

	public int getRepairTypeId() {
		return repairTypeId;
	}

	public void setRepairTypeId(int repairTypeId) {
		this.repairTypeId = repairTypeId;
	}

	public String getRepairType() {
		return repairType;
	}

	public void setRepairType(String repairType) {
		this.repairType = repairType;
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

	
}
