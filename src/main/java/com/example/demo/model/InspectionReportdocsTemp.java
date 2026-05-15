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
@Table(name="inspection_docs_temp")
public class InspectionReportdocsTemp {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="inspection_doc_id", columnDefinition = "serial")
	private Long inspRptDocId;
	
	/*@Column(name="inspection_rpt_id")
	private Long inspRptId;*/
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "inspection_rpt_id")
	private InspectionReportTempDataEntry inspReport;
	
	@Column(name = "doc_type_id")
	private int inspDocTypeId;
	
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

	

	public InspectionReportTempDataEntry getInspReport() {
		return inspReport;
	}

	public void setInspReport(InspectionReportTempDataEntry inspReport) {
		this.inspReport = inspReport;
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

	@Override
	public String toString() {
		return "InspectionReport_docs [inspRptDocId=" + inspRptDocId + ", inspRptDocName=" + inspRptDocName
				+ ", docLink=" + docLink + ", updateBy=" + updateBy + ", updateTimestamp="
				+ updateTimestamp + ", rowUpdateBy=" + rowUpdateBy + "]";
	}


	
	
	
	
	
	
}
