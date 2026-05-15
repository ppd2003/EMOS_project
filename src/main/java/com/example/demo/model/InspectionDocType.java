package com.example.demo.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="m_inspection_doc_type")
public class InspectionDocType {
	@Id
	@Column(name = "doc_type_id")
	private int inspDocTypeId;
	
	@Column(name = "doc_type")
	private String inspDocType;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	public int getInspDocTypeId() {
		return inspDocTypeId;
	}

	public void setInspDocTypeId(int inspDocTypeId) {
		this.inspDocTypeId = inspDocTypeId;
	}

	public String getInspDocType() {
		return inspDocType;
	}

	public void setInspDocType(String inspDocType) {
		this.inspDocType = inspDocType;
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
