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
@Table(name="inspection_docs")
public class InspectionReport_docs {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="inspection_doc_id", columnDefinition = "serial")
	private Long inspRptDocId;
	
	/*@Column(name="inspection_rpt_id")
	private Long inspRptId;*/
	
	
	  @OneToOne(fetch = FetchType.EAGER)
	  
	  @JoinColumn(name = "inspection_rpt_id") 
	  private Inspection_Report inspReport;
	 
	public Inspection_Report getInspReport() {
		return inspReport;
	}

	public void setInspReport(Inspection_Report inspReport) {
		this.inspReport = inspReport;
	}

	@Column(name = "doc_type_id")
	private int inspDocTypeId;
	
	@Column(name="doc_name")
	private String inspRptDocName;
	
	@Column(name="doc_link")
	private String docLink;
	
	@Column(name = "update_by")
	private String updateBy;
	
	@Column(name = "doc_type")
	private String docType;
	
	@Column(name="is_deleted")
	private boolean isDeleted;

	public boolean isDeleted() {
		return isDeleted;
	}

	public void setDeleted(boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getDocType() {
		return docType;
	}

	public void setDocType(String docType) {
		this.docType = docType;
	}

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;
	
	@Column(name = "row_update_by")
	private String rowUpdateBy;
	
	@Column(name = "remarkd")
	private String remarksd;

	public String getRemarksd() {
		return remarksd;
	}

	public void setRemarksd(String remarksd) {
		this.remarksd = remarksd;
	}

	public Long getInspRptDocId() {
		return inspRptDocId;
	}

	public void setInspRptDocId(Long inspRptDocId) {
		this.inspRptDocId = inspRptDocId;
	}

	
	
	/*public Long getInspRptId() {
		return inspRptId;
	}

	public void setInspRptId(Long inspRptId) {
		this.inspRptId = inspRptId;
	}*/

	public int getInspDocTypeId() {
		return inspDocTypeId;
	}

	public void setInspDocTypeId(int inspDocTypeId) {
		this.inspDocTypeId = inspDocTypeId;
	}

	public String getInspRptDocName() {
		return inspRptDocName;
	}

	/*
	 * public Inspection_Report getInspReport() { return inspReport; }
	 */

	/*
	 * public void setInspReport(Inspection_Report inspReport) { this.inspReport =
	 * inspReport; }
	 */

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

	@Override
	public String toString() {
		return "InspectionReport_docs [inspRptDocId=" + inspRptDocId + ", inspReport=" + inspReport + ", inspDocTypeId="
				+ inspDocTypeId + ", inspRptDocName=" + inspRptDocName + ", docLink=" + docLink + ", updateBy="
				+ updateBy + ", docType=" + docType + ", isDeleted=" + isDeleted + ", updateTimestamp="
				+ updateTimestamp + ", rowUpdateBy=" + rowUpdateBy + ", remarksd=" + remarksd + "]";
	}
	
	
}
