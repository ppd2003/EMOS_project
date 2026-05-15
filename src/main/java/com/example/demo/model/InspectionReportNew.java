
package com.example.demo.model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonBackReference;



@Entity
@Table(name="other_inspection_rpt")
public class InspectionReportNew {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="other_inspection_rpt_id", columnDefinition = "serial")
	private int otherInspectionRptId;
	
	@Column(name="plot_location")
	private String plotLocation;	
	
	@Column(name="custodian_dept")
	private String custodianDept;
		
	@Column(name="landmark")
	private String landmark;
	
	@Column(name="inspection_date")
	private Date inspection_Date;
	
	@OneToMany(fetch = FetchType.EAGER)
	@JoinColumn(name = "other_inspection_rpt_id")
	private Set<OtherInspectionReportDocs> inspreportDocs;
	
	@Column(name="person_at_site")
	private String person_At_Site;
	
	@Column(name="person_desg_lgl_status")
	private String person_Desg_Lgl_Status;
	
	@Column(name="person_contact_no")
	private String person_Contact_No;
	
	@Column(name="occupied_since")
	private String occupied_Since;
	
	@Column(name="observation_date ")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private java.util.Date observation_Date;
	
	@Column(name="status")
	private String status;
	
	@Column(name="is_occupant_available")
	private boolean occupantAvailable;
	
	
	@Column(name="is_verified")
	private boolean is_verified;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;
	
	@Column(name = "approve_reject_by")
	private String approveRejectBy;

	@Column(name = "approve_reject_on")
	private Timestamp approveRejectTimestamp;
	
	@Column(name="verified_return_by")
	private String verifiedReturnBy;
	
	@Column(name = "verified_return_on")
	private Timestamp verifiedReturnTimestamp;
	
	@Column(name = "row_update_by")
	private String rowUpdateBy;

	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "admin_id")
	private AdminUser adminUser;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "estate_id")
	private Estate estate;
	
	public Estate getEstate() {
		return estate;
	}

	public void setEstate(Estate estate) {
		this.estate = estate;
	}

	public int getOtherInspectionRptId() {
		return otherInspectionRptId;
	}

	public void setOtherInspectionRptId(int otherInspectionRptId) {
		this.otherInspectionRptId = otherInspectionRptId;
	}

	public String getPlotLocation() {
		return plotLocation;
	}

	public void setPlotLocation(String plotLocation) {
		this.plotLocation = plotLocation;
	}

	public String getCustodianDept() {
		return custodianDept;
	}

	public void setCustodianDept(String custodianDept) {
		this.custodianDept = custodianDept;
	}

	public String getLandmark() {
		return landmark;
	}

	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}

	public Date getInspection_Date() {
		return inspection_Date;
	}

	public void setInspection_Date(Date inspection_Date) {
		this.inspection_Date = inspection_Date;
	}

	public String getPerson_At_Site() {
		return person_At_Site;
	}

	public void setPerson_At_Site(String person_At_Site) {
		this.person_At_Site = person_At_Site;
	}

	public String getPerson_Desg_Lgl_Status() {
		return person_Desg_Lgl_Status;
	}

	public void setPerson_Desg_Lgl_Status(String person_Desg_Lgl_Status) {
		this.person_Desg_Lgl_Status = person_Desg_Lgl_Status;
	}

	public String getPerson_Contact_No() {
		return person_Contact_No;
	}

	public void setPerson_Contact_No(String person_Contact_No) {
		this.person_Contact_No = person_Contact_No;
	}

	public String getOccupied_Since() {
		return occupied_Since;
	}

	public void setOccupied_Since(String occupied_Since) {
		this.occupied_Since = occupied_Since;
	}

	public java.util.Date getObservation_Date() {
		return observation_Date;
	}

	public void setObservation_Date(java.util.Date observation_Date) {
		this.observation_Date = observation_Date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean isOccupantAvailable() {
		return occupantAvailable;
	}

	public void setOccupantAvailable(boolean occupantAvailable) {
		this.occupantAvailable = occupantAvailable;
	}

	public boolean isIs_verified() {
		return is_verified;
	}

	public void setIs_verified(boolean is_verified) {
		this.is_verified = is_verified;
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

	public String getApproveRejectBy() {
		return approveRejectBy;
	}

	public void setApproveRejectBy(String approveRejectBy) {
		this.approveRejectBy = approveRejectBy;
	}

	public Timestamp getApproveRejectTimestamp() {
		return approveRejectTimestamp;
	}

	public void setApproveRejectTimestamp(Timestamp approveRejectTimestamp) {
		this.approveRejectTimestamp = approveRejectTimestamp;
	}

	public String getVerifiedReturnBy() {
		return verifiedReturnBy;
	}

	public void setVerifiedReturnBy(String verifiedReturnBy) {
		this.verifiedReturnBy = verifiedReturnBy;
	}

	public Timestamp getVerifiedReturnTimestamp() {
		return verifiedReturnTimestamp;
	}

	public void setVerifiedReturnTimestamp(Timestamp verifiedReturnTimestamp) {
		this.verifiedReturnTimestamp = verifiedReturnTimestamp;
	}

	public String getRowUpdateBy() {
		return rowUpdateBy;
	}

	public void setRowUpdateBy(String rowUpdateBy) {
		this.rowUpdateBy = rowUpdateBy;
	}

	public AdminUser getAdminUser() {
		return adminUser;
	}

	public void setAdminUser(AdminUser adminUser) {
		this.adminUser = adminUser;
	}
	
	

	public Set<OtherInspectionReportDocs> getInspreportDocs() {
		return inspreportDocs;
	}

	public void setInspreportDocs(Set<OtherInspectionReportDocs> inspreportDocs) {
		this.inspreportDocs = inspreportDocs;
	}

	@Override
	public String toString() {
		return "InspectionReportNew [otherInspectionRptId=" + otherInspectionRptId + ", plotLocation=" + plotLocation
				+ ", custodianDept=" + custodianDept + ", landmark=" + landmark + ", inspection_Date=" + inspection_Date
				+ ", person_At_Site=" + person_At_Site + ", person_Desg_Lgl_Status=" + person_Desg_Lgl_Status
				+ ", person_Contact_No=" + person_Contact_No + ", occupied_Since=" + occupied_Since
				+ ", observation_Date=" + observation_Date + ", status=" + status + ", occupantAvailable="
				+ occupantAvailable + ", is_verified=" + is_verified + ", updateBy=" + updateBy + ", updateTimestamp="
				+ updateTimestamp + ", approveRejectBy=" + approveRejectBy + ", approveRejectTimestamp="
				+ approveRejectTimestamp + ", verifiedReturnBy=" + verifiedReturnBy + ", verifiedReturnTimestamp="
				+ verifiedReturnTimestamp + ", rowUpdateBy=" + rowUpdateBy + ", adminUser=" + adminUser + ", estate="
				+ estate + "]";
	}

	
	
}
