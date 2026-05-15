package com.example.demo.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "m_constr_type")
public class InspectionRptConstrType {

	@Id
	@Column(name = "constr_type_id")
	private int constrTypeId;
	
	@Column(name = "constr_type")
	private String constrType;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	public int getConstrTypeId() {
		return constrTypeId;
	}

	public void setConstrTypeId(int constrTypeId) {
		this.constrTypeId = constrTypeId;
	}

	public String getConstrType() {
		return constrType;
	}

	public void setConstrType(String constrType) {
		this.constrType = constrType;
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
