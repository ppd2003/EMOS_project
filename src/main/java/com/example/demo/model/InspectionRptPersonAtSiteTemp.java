package com.example.demo.model;

import java.math.BigDecimal;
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

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "inspection_person_found_at_site_temp")
public class InspectionRptPersonAtSiteTemp {
	  
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="person_at_site_id", columnDefinition = "serial")
	private Long personAtSiteId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JsonIgnore
	@JoinColumn(name = "inspection_rpt_id")
	private Inspection_ReportTemp inspectionReport;
	
	@Column(name="person_at_site")
	private String personAtSite;
	
	@Column(name="person_desg_lgl_status")
	private String personDesg;
	
	@Column(name="person_contact_no")
	private String personContactNo;
	
	@Column(name="occupied_since")
	private BigDecimal occupiedSince;
	
	@Column(name="person_id_card")
	private String personIdCard;
	
	@Column(name = "is_active")
	private boolean isActive;
	
	@Column(name="remark")
	private String remarks;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	@Column(name = "row_update_by")
	private String rowUpdateBy;
	
	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public Long getPersonAtSiteId() {
		return personAtSiteId;
	}

	public void setPersonAtSiteId(Long personAtSiteId) {
		this.personAtSiteId = personAtSiteId;
	}

	public Inspection_ReportTemp getInspectionReport() {
		return inspectionReport;
	}

	public void setInspectionReport(Inspection_ReportTemp inspectionReport) {
		this.inspectionReport = inspectionReport;
	}

	public String getPersonAtSite() {
		return personAtSite;
	}

	public void setPersonAtSite(String personAtSite) {
		this.personAtSite = personAtSite;
	}

	public String getPersonDesg() {
		return personDesg;
	}

	public void setPersonDesg(String personDesg) {
		this.personDesg = personDesg;
	}

	public String getPersonContactNo() {
		return personContactNo;
	}

	public void setPersonContactNo(String personContactNo) {
		this.personContactNo = personContactNo;
	}

	public BigDecimal getOccupiedSince() {
		return occupiedSince;
	}

	public void setOccupiedSince(BigDecimal occupiedSince) {
		this.occupiedSince = occupiedSince;
	}

	public String getPersonIdCard() {
		return personIdCard;
	}

	public void setPersonIdCard(String personIdCard) {
		this.personIdCard = personIdCard;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
