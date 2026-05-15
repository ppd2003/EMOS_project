package com.example.demo.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="m_sublet_type")
public class InspectionRptSubletType {

	@Id
	@Column(name = "sublet_type_id")
	private String subletTypeId;
	
	@Column(name = "sublet_type")
	private String subletType;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	public String getSubletTypeId() {
		return subletTypeId;
	}

	public void setSubletTypeId(String subletTypeId) {
		this.subletTypeId = subletTypeId;
	}

	public String getSubletType() {
		return subletType;
	}

	public void setSubletType(String subletType) {
		this.subletType = subletType;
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
		return "InspectionRptSubletType [subletTypeId=" + subletTypeId + ", subletType=" + subletType + ", updateBy="
				+ updateBy + ", updateTimestamp=" + updateTimestamp + "]";
	}
	
	
}
