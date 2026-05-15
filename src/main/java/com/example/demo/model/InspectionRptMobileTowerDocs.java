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

@Entity
@Table(name = "inspection_mobile_tower_docs")
public class InspectionRptMobileTowerDocs {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="insp_mobile_tower_doc_id", columnDefinition = "serial")
	private Long inspRptMobTowerDocId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "inspection_mobile_tower_id")
	private InspectionRptMobileTower inspectionRptMobileTower;
	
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

	public Long getInspRptMobTowerDocId() {
		return inspRptMobTowerDocId;
	}

	public void setInspRptMobTowerDocId(Long inspRptMobTowerDocId) {
		this.inspRptMobTowerDocId = inspRptMobTowerDocId;
	}

	public InspectionRptMobileTower getInspectionRptMobileTower() {
		return inspectionRptMobileTower;
	}

	public void setInspectionRptMobileTower(InspectionRptMobileTower inspectionRptMobileTower) {
		this.inspectionRptMobileTower = inspectionRptMobileTower;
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
