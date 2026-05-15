package com.example.demo.model;

import java.math.BigDecimal;
import java.sql.Date;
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
@Entity
@Table(name="inspection_construction_docs")
public class InspectionRptConstructionDocs {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="insp_constr_doc_id", columnDefinition = "serial")
	private Long inspConstructionDocId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "inspection_constr_id")
	private InspectionRptConstruction inspectionRptConstruction;
	
	@Column(name="doc_name")
	private String inspRptDocName;
	
	@Column(name="doc_link")
	private String docLink;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;
	
	@Column(name = "row_update_by")
	private String rowUpdateBy;

	public Long getInspConstructionDocId() {
		return inspConstructionDocId;
	}

	public void setInspConstructionDocId(Long inspConstructionDocId) {
		this.inspConstructionDocId = inspConstructionDocId;
	}

	public InspectionRptConstruction getInspectionRptConstruction() {
		return inspectionRptConstruction;
	}

	public void setInspectionRptConstruction(InspectionRptConstruction inspectionRptConstruction) {
		this.inspectionRptConstruction = inspectionRptConstruction;
	}

	public String getInspRptDocName() {
		return inspRptDocName;
	}

	public void setInspRptDocName(String inspRptDocName) {
		this.inspRptDocName = inspRptDocName;
	}

	public String getDocLink() {
		return docLink;
	}

	public void setDocLink(String docLink) {
		this.docLink = docLink;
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

	public String getRowUpdateBy() {
		return rowUpdateBy;
	}

	public void setRowUpdateBy(String rowUpdateBy) {
		this.rowUpdateBy = rowUpdateBy;
	}
	
	
}
