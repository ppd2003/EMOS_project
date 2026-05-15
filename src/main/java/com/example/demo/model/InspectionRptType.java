package com.example.demo.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="m_inspection_type")
public class InspectionRptType {

	@Id
	@Column(name = "insp_type_id")
	private int inspTypeId;
	
	@Column(name = "insp_type")
	private String inspType;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	public int getInspTypeId() {
		return inspTypeId;
	}

	public void setInspTypeId(int inspTypeId) {
		this.inspTypeId = inspTypeId;
	}

	public String getInspType() {
		return inspType;
	}

	public void setInspType(String inspType) {
		this.inspType = inspType;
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
		return "InspectionRptType [inspTypeId=" + inspTypeId + ", inspType=" + inspType + ", updateBy=" + updateBy
				+ ", updateTimestamp=" + updateTimestamp + "]";
	}
	
	
	
}
