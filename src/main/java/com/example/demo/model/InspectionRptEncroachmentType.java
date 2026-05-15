package com.example.demo.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "m_encroachment_type")
public class InspectionRptEncroachmentType {

	@Id
	@Column(name = "en_type_id")
	/*@JsonBackReference*/

	private int encroachmentTypeId;
	
	@Column(name = "enchroachment_type")
	private String encroachmentType;
	

	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	public int getEncroachmentTypeId() {
		return encroachmentTypeId;
	}

	public void setEncroachmentTypeId(int encroachmentTypeId) {
		this.encroachmentTypeId = encroachmentTypeId;
	}

	public String getEncroachmentType() {
		return encroachmentType;
	}

	public void setEncroachmentType(String encroachmentType) {
		this.encroachmentType = encroachmentType;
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
