package com.example.demo.model;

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
import javax.persistence.Table;

@Entity
@Table(name = "inspection_rpt_dentry_1")
public class InspectionReportTempDataEntry {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "inspection_rpt_id", columnDefinition = "serial")
	private int inspectionRptId;
	

	@Column(name = "billing_code")
	private String billingCode;

	@Column(name = "date_of_inspection")
	private String dateOfInspection;

	@Column(name = "unit_code")
	private String unitCode;

	@Column(name = "tenure")
	private String tenure;

	@Column(name = "plot_no")
	private String plotNo;

	@Column(name = "name_of_lessees_tenants")
	private String nameTenants;

	@Column(name = "billing_area")
	private String billingArea;

	@Column(name = "date_of_commencement")
	private String dateOfCommencement;

	@Column(name = "date_of_expiry")
	private String dateOfExpiry;

	@Column(name = "renewal_clause")
	private String renewalClause;
	
	@Column(name = "renewal_clause1")
	private String renewalClause1;
	
	@Column(name = "type_of_lease")
	private String typeLease;

	@Column(name = "sanction_user")
	private String sanctionUser;

	@Column(name = "type_of_struct")
	private String typeStruct;

	@Column(name = "desc_of_struct")
	private String descStruct;

	@Column(name = "bltup_area")
	private String bltupArea;

	@Column(name = "fsi_used_in_record")
	private String fsiRecord;

	@Column(name = "whether_in_area")
	private String wArea;
	
	@Column(name = "whether_in_area1")
	private String wArea1;

	@Column(name = "suit_status_no")
	private String ssNo;
	
	@Column(name = "status")
	private String status;

	
	@Column(name = "reservation")
	private String reservation;

	@Column(name = "zone_perm_fsi")
	private String zonepermFsi;

	@Column(name = "job_assigned_by_officer")
	private String jobbyOfficer;

	@Column(name = "date_of_major_breach_1")
	private String dateOfMajorBreach1;

	@Column(name = "date_of_major_breach_2")
	private String dateOfMajorBreach2;

	@Column(name = "date_of_major_breach_3")
	private String dateOfMajorBreach3;

	@Column(name = "date_of_major_breach_4")
	private String dateOfMajorBreach4;

	@Column(name = "date_of_major_breach_5")
	private String dateOfMajorBreach5;

	@Column(name = "date_of_major_breach_6")
	private String dateOfMajorBreach6;

	@Column(name = "date_of_major_breach_7")
	private String dateOfMajorBreach7;

	@Column(name = "date_of_major_breach_8")
	private String dateOfMajorBreach8;

	@Column(name = "date_of_major_breach_9")
	private String dateOfMajorBreach9;

	@Column(name = "date_of_major_breach_10")
	private String dateOfMajorBreach10;

	@Column(name = "area_affected_major_1 ")
	private String majorArea1;

	@Column(name = "area_affected_major_2 ")
	private String majorArea2;

	@Column(name = "area_affected_major_3 ")
	private String majorArea3;

	@Column(name = "area_affected_major_4 ")
	private String majorArea4;

	@Column(name = "area_affected_major_5 ")
	private String majorArea5;

	@Column(name = "area_affected_major_6 ")
	private String majorArea6;

	@Column(name = "area_affected_major_7 ")
	private String majorArea7;

	@Column(name = "area_affected_major_8 ")
	private String majorArea8;

	@Column(name = "area_affected_major_9")
	private String majorArea9;

	@Column(name = "area_affected_major_10")
	private String majorArea10;

	@Column(name = "rmk_major_1")
	private String rmkMajor1;

	@Column(name = "rmk_major_2 ")
	private String rmkMajor2;

	@Column(name = "rmk_major_3")
	private String rmkMajor3;

	@Column(name = "rmk_major_4")
	private String rmkMajor4;

	@Column(name = "rmk_major_5")
	private String rmkMajor5;

	@Column(name = "rmk_major_6")
	private String rmkMajor6;

	@Column(name = "rmk_major_7")
	private String rmkMajor7;

	@Column(name = "rmk_major_8")
	private String rmkMajor8;

	@Column(name = "rmk_major_9")
	private String rmkMajor9;

	@Column(name = "rmk_major_10")
	private String rmkMajor10;

	@Column(name = "date_of_minor_breach_1")
	private String dateOfMinorBreach1;

	@Column(name = "date_of_minor_breach_2")
	private String dateOfMinorBreach2;

	@Column(name = "date_of_minor_breach_3")
	private String dateOfMinorBreach3;

	@Column(name = "rmk_minor_1 ")
	private String rmkMinor1;

	@Column(name = "rmk_minor_2 ")
	private String rmkMinor2;

	@Column(name = "rmk_minor_3")
	private String rmkMinor3;

	@Column(name = "area_affected_minor_1  ")
	private String minorArea1;

	@Column(name = "area_affected_minor_2 ")
	private String minorArea2;

	@Column(name = "area_affected_minor_3  ")
	private String minorArea3;

	@Column(name = "name_of_actual_tenant_1 ")
	private String actualTenant1;

	@Column(name = "name_of_actual_tenant_2 ")
	private String actualTenant2;

	@Column(name = "name_of_actual_tenant_3 ")
	private String actualTenant3;

	@Column(name = "name_of_actual_tenant_4 ")
	private String actualTenant4;

	@Column(name = "name_of_actual_tenant_5 ")
	private String actualTenant5;

	@Column(name = "name_of_actual_tenant_6 ")
	private String actualTenant6;

	@Column(name = "name_of_actual_tenant_7 ")
	private String actualTenant7;

	@Column(name = "name_of_actual_tenant_8 ")
	private String actualTenant8;

	@Column(name = "name_of_actual_tenant_9 ")
	private String actualTenant9;

	@Column(name = "name_of_actual_tenant_10")
	private String actualTenant10;

	@Column(name = "area_assigned_1 ")
	private String assignArea1;

	@Column(name = "area_assigned_2 ")
	private String assignArea2;

	@Column(name = "area_assigned_3 ")
	private String assignArea3;

	@Column(name = "area_assigned_4")
	private String assignArea4;

	@Column(name = "area_assigned_5")
	private String assignArea5;

	@Column(name = "area_assigned_6")
	private String assignArea6;

	@Column(name = "area_assigned_7")
	private String assignArea7;

	@Column(name = "area_assigned_8")
	private String assignArea8;

	@Column(name = "area_assigned_9 ")
	private String assignArea9;

	@Column(name = "area_assigned_10")
	private String assignArea10;

	@Column(name = "loc_floor_room_shop_1 ")
	private String floorRoom1;

	@Column(name = "loc_floor_room_shop_2")
	private String floorRoom2;

	@Column(name = "loc_floor_room_shop_3")
	private String floorRoom3;

	@Column(name = "loc_floor_room_shop_4")
	private String floorRoom4;

	@Column(name = "loc_floor_room_shop_5")
	private String floorRoom5;

	@Column(name = "loc_floor_room_shop_6")
	private String floorRoom6;

	@Column(name = "loc_floor_room_shop_7")
	private String floorRoom7;

	@Column(name = "loc_floor_room_shop_8")
	private String floorRoom8;

	@Column(name = "loc_floor_room_shop_9 ")
	private String floorRoom9;

	@Column(name = "loc_floor_room_shop_10")
	private String floorRoom10;

	@Column(name = "actual_use_1 ")
	private String actualUse1;

	@Column(name = "actual_use_2")
	private String actualUse2;

	@Column(name = "actual_use_3")
	private String actualUse3;

	@Column(name = "actual_use_4")
	private String actualUse4;

	@Column(name = "actual_use_5")
	private String actualUse5;

	@Column(name = "actual_use_6")
	private String actualUse6;

	@Column(name = "actual_use_7")
	private String actualUse7;

	@Column(name = "actual_use_8")
	private String actualUse8;

	@Column(name = "actual_use_9")
	private String actualUse9;

	@Column(name = "actual_use_10")
	private String actualUse10;

	@Column(name = "rmk_inspector_1")
	private String inspectorRmk1;

	@Column(name = "rmk_inspector_2")
	private String inspectorRmk2;

	@Column(name = "rmk_inspector_3")
	private String inspectorRmk3;

	@Column(name = "rmk_inspector_4")
	private String inspectorRmk4;

	@Column(name = "rmk_inspector_5")
	private String inspectorRmk5;

	@Column(name = "rmk_inspector_6")
	private String inspectorRmk6;

	@Column(name = "rmk_inspector_7")
	private String inspectorRmk7;

	@Column(name = "rmk_inspector_8")
	private String inspectorRmk8;

	@Column(name = "rmk_inspector_9")
	private String inspectorRmk9;

	@Column(name = "rmk_inspector_10")
	private String inspectorRmk10;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "created_timestamp")
	private Timestamp createdTimestamp;

	@Column(name = "is_delete")
	private boolean isDelete;

	@Column(name = "form_status")
	private String formStatus;

	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	@Column(name = "row_update_by")
	private String rowUpdateBy;
	
	
	@Column(name = "forwarded_to")
	private String forwardedTo;

	@Column(name = "approved_by")
	private String approvedBy;

	@Column(name = "approved_by_timestamp")
	private Timestamp approvedByTimestamp;

	
	public String getRenewalClause1() {
		return renewalClause1;
	}

	public void setRenewalClause1(String renewalClause1) {
		this.renewalClause1 = renewalClause1;
	}

	public String getForwardedTo() {
		return forwardedTo;
	}

	public void setForwardedTo(String forwardedTo) {
		this.forwardedTo = forwardedTo;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public Timestamp getApprovedByTimestamp() {
		return approvedByTimestamp;
	}

	public void setApprovedByTimestamp(Timestamp approvedByTimestamp) {
		this.approvedByTimestamp = approvedByTimestamp;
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

	public String getwArea1() {
		return wArea1;
	}

	public void setwArea1(String wArea1) {
		this.wArea1 = wArea1;
	}

	public void setRowUpdateBy(String rowUpdateBy) {
		this.rowUpdateBy = rowUpdateBy;
	}

	public void setDelete(boolean isDelete) {
		this.isDelete = isDelete;
	}

	public boolean getIsDelete() {
		return isDelete;
	}

	public void setIsDelete(boolean isDelete) {
		this.isDelete = isDelete;
	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public int getInspectionRptId() {
		return inspectionRptId;
	}

	public void setInspectionRptId(int inspectionRptId) {
		this.inspectionRptId = inspectionRptId;
	}

	public String getBillingCode() {
		return billingCode;
	}

	public void setBillingCode(String billingCode) {
		this.billingCode = billingCode;
	}

	public String getDateOfInspection() {
		return dateOfInspection;
	}

	public void setDateOfInspection(String dateOfInspection) {
		this.dateOfInspection = dateOfInspection;
	}

	public String getUnitCode() {
		return unitCode;
	}

	public void setUnitCode(String unitCode) {
		this.unitCode = unitCode;
	}

	public String getTenure() {
		return tenure;
	}

	public void setTenure(String tenure) {
		this.tenure = tenure;
	}

	public String getPlotNo() {
		return plotNo;
	}

	public void setPlotNo(String plotNo) {
		this.plotNo = plotNo;
	}

	public String getNameTenants() {
		return nameTenants;
	}

	public void setNameTenants(String nameTenants) {
		this.nameTenants = nameTenants;
	}

	public String getBillingArea() {
		return billingArea;
	}

	public void setBillingArea(String billingArea) {
		this.billingArea = billingArea;
	}

	public String getDateOfCommencement() {
		return dateOfCommencement;
	}

	public void setDateOfCommencement(String dateOfCommencement) {
		this.dateOfCommencement = dateOfCommencement;
	}

	public String getDateOfExpiry() {
		return dateOfExpiry;
	}

	public void setDateOfExpiry(String dateOfExpiry) {
		this.dateOfExpiry = dateOfExpiry;
	}

	public String getRenewalClause() {
		return renewalClause;
	}

	public void setRenewalClause(String renewalClause) {
		this.renewalClause = renewalClause;
	}

	public String getTypeLease() {
		return typeLease;
	}

	public void setTypeLease(String typeLease) {
		this.typeLease = typeLease;
	}

	public String getSanctionUser() {
		return sanctionUser;
	}

	public void setSanctionUser(String sanctionUser) {
		this.sanctionUser = sanctionUser;
	}

	public String getTypeStruct() {
		return typeStruct;
	}

	public void setTypeStruct(String typeStruct) {
		this.typeStruct = typeStruct;
	}

	public String getDescStruct() {
		return descStruct;
	}

	public void setDescStruct(String descStruct) {
		this.descStruct = descStruct;
	}

	public String getBltupArea() {
		return bltupArea;
	}

	public void setBltupArea(String bltupArea) {
		this.bltupArea = bltupArea;
	}

	public String getFsiRecord() {
		return fsiRecord;
	}

	public void setFsiRecord(String fsiRecord) {
		this.fsiRecord = fsiRecord;
	}

	public String getwArea() {
		return wArea;
	}

	public void setwArea(String wArea) {
		this.wArea = wArea;
	}

	public String getSsNo() {
		return ssNo;
	}

	public void setSsNo(String ssNo) {
		this.ssNo = ssNo;
	}
	
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getReservation() {
		return reservation;
	}

	public void setReservation(String reservation) {
		this.reservation = reservation;
	}

	public String getZonepermFsi() {
		return zonepermFsi;
	}

	public void setZonepermFsi(String zonepermFsi) {
		this.zonepermFsi = zonepermFsi;
	}

	public String getJobbyOfficer() {
		return jobbyOfficer;
	}

	public void setJobbyOfficer(String jobbyOfficer) {
		this.jobbyOfficer = jobbyOfficer;
	}

	public String getDateOfMajorBreach1() {
		return dateOfMajorBreach1;
	}

	public void setDateOfMajorBreach1(String dateOfMajorBreach1) {
		this.dateOfMajorBreach1 = dateOfMajorBreach1;
	}

	public String getDateOfMajorBreach2() {
		return dateOfMajorBreach2;
	}

	public void setDateOfMajorBreach2(String dateOfMajorBreach2) {
		this.dateOfMajorBreach2 = dateOfMajorBreach2;
	}

	public String getDateOfMajorBreach3() {
		return dateOfMajorBreach3;
	}

	public void setDateOfMajorBreach3(String dateOfMajorBreach3) {
		this.dateOfMajorBreach3 = dateOfMajorBreach3;
	}

	public String getDateOfMajorBreach4() {
		return dateOfMajorBreach4;
	}

	public void setDateOfMajorBreach4(String dateOfMajorBreach4) {
		this.dateOfMajorBreach4 = dateOfMajorBreach4;
	}

	public String getDateOfMajorBreach5() {
		return dateOfMajorBreach5;
	}

	public void setDateOfMajorBreach5(String dateOfMajorBreach5) {
		this.dateOfMajorBreach5 = dateOfMajorBreach5;
	}

	public String getDateOfMajorBreach6() {
		return dateOfMajorBreach6;
	}

	public void setDateOfMajorBreach6(String dateOfMajorBreach6) {
		this.dateOfMajorBreach6 = dateOfMajorBreach6;
	}

	public String getDateOfMajorBreach7() {
		return dateOfMajorBreach7;
	}

	public void setDateOfMajorBreach7(String dateOfMajorBreach7) {
		this.dateOfMajorBreach7 = dateOfMajorBreach7;
	}

	public String getDateOfMajorBreach8() {
		return dateOfMajorBreach8;
	}

	public void setDateOfMajorBreach8(String dateOfMajorBreach8) {
		this.dateOfMajorBreach8 = dateOfMajorBreach8;
	}

	public String getDateOfMajorBreach9() {
		return dateOfMajorBreach9;
	}

	public void setDateOfMajorBreach9(String dateOfMajorBreach9) {
		this.dateOfMajorBreach9 = dateOfMajorBreach9;
	}

	public String getDateOfMajorBreach10() {
		return dateOfMajorBreach10;
	}

	public void setDateOfMajorBreach10(String dateOfMajorBreach10) {
		this.dateOfMajorBreach10 = dateOfMajorBreach10;
	}

	public String getMajorArea1() {
		return majorArea1;
	}

	public void setMajorArea1(String majorArea1) {
		this.majorArea1 = majorArea1;
	}

	public String getMajorArea2() {
		return majorArea2;
	}

	public void setMajorArea2(String majorArea2) {
		this.majorArea2 = majorArea2;
	}

	public String getMajorArea3() {
		return majorArea3;
	}

	public void setMajorArea3(String majorArea3) {
		this.majorArea3 = majorArea3;
	}

	public String getMajorArea4() {
		return majorArea4;
	}

	public void setMajorArea4(String majorArea4) {
		this.majorArea4 = majorArea4;
	}

	public String getMajorArea5() {
		return majorArea5;
	}

	public void setMajorArea5(String majorArea5) {
		this.majorArea5 = majorArea5;
	}

	public String getMajorArea6() {
		return majorArea6;
	}

	public void setMajorArea6(String majorArea6) {
		this.majorArea6 = majorArea6;
	}

	public String getMajorArea7() {
		return majorArea7;
	}

	public void setMajorArea7(String majorArea7) {
		this.majorArea7 = majorArea7;
	}

	public String getMajorArea8() {
		return majorArea8;
	}

	public void setMajorArea8(String majorArea8) {
		this.majorArea8 = majorArea8;
	}

	public String getMajorArea9() {
		return majorArea9;
	}

	public void setMajorArea9(String majorArea9) {
		this.majorArea9 = majorArea9;
	}

	public String getMajorArea10() {
		return majorArea10;
	}

	public void setMajorArea10(String majorArea10) {
		this.majorArea10 = majorArea10;
	}

	public String getRmkMajor1() {
		return rmkMajor1;
	}

	public void setRmkMajor1(String rmkMajor1) {
		this.rmkMajor1 = rmkMajor1;
	}

	public String getRmkMajor2() {
		return rmkMajor2;
	}

	public void setRmkMajor2(String rmkMajor2) {
		this.rmkMajor2 = rmkMajor2;
	}

	public String getRmkMajor3() {
		return rmkMajor3;
	}

	public void setRmkMajor3(String rmkMajor3) {
		this.rmkMajor3 = rmkMajor3;
	}

	public String getRmkMajor4() {
		return rmkMajor4;
	}

	public void setRmkMajor4(String rmkMajor4) {
		this.rmkMajor4 = rmkMajor4;
	}

	public String getRmkMajor5() {
		return rmkMajor5;
	}

	public void setRmkMajor5(String rmkMajor5) {
		this.rmkMajor5 = rmkMajor5;
	}

	public String getRmkMajor6() {
		return rmkMajor6;
	}

	public void setRmkMajor6(String rmkMajor6) {
		this.rmkMajor6 = rmkMajor6;
	}

	public String getRmkMajor7() {
		return rmkMajor7;
	}

	public void setRmkMajor7(String rmkMajor7) {
		this.rmkMajor7 = rmkMajor7;
	}

	public String getRmkMajor8() {
		return rmkMajor8;
	}

	public void setRmkMajor8(String rmkMajor8) {
		this.rmkMajor8 = rmkMajor8;
	}

	public String getRmkMajor9() {
		return rmkMajor9;
	}

	public void setRmkMajor9(String rmkMajor9) {
		this.rmkMajor9 = rmkMajor9;
	}

	public String getRmkMajor10() {
		return rmkMajor10;
	}

	public void setRmkMajor10(String rmkMajor10) {
		this.rmkMajor10 = rmkMajor10;
	}

	public String getDateOfMinorBreach1() {
		return dateOfMinorBreach1;
	}

	public void setDateOfMinorBreach1(String dateOfMinorBreach1) {
		this.dateOfMinorBreach1 = dateOfMinorBreach1;
	}

	public String getDateOfMinorBreach2() {
		return dateOfMinorBreach2;
	}

	public void setDateOfMinorBreach2(String dateOfMinorBreach2) {
		this.dateOfMinorBreach2 = dateOfMinorBreach2;
	}

	public String getDateOfMinorBreach3() {
		return dateOfMinorBreach3;
	}

	public void setDateOfMinorBreach3(String dateOfMinorBreach3) {
		this.dateOfMinorBreach3 = dateOfMinorBreach3;
	}

	public String getRmkMinor1() {
		return rmkMinor1;
	}

	public void setRmkMinor1(String rmkMinor1) {
		this.rmkMinor1 = rmkMinor1;
	}

	public String getRmkMinor2() {
		return rmkMinor2;
	}

	public void setRmkMinor2(String rmkMinor2) {
		this.rmkMinor2 = rmkMinor2;
	}

	public String getRmkMinor3() {
		return rmkMinor3;
	}

	public void setRmkMinor3(String rmkMinor3) {
		this.rmkMinor3 = rmkMinor3;
	}

	public String getMinorArea1() {
		return minorArea1;
	}

	public void setMinorArea1(String minorArea1) {
		this.minorArea1 = minorArea1;
	}

	public String getMinorArea2() {
		return minorArea2;
	}

	public void setMinorArea2(String minorArea2) {
		this.minorArea2 = minorArea2;
	}

	public String getMinorArea3() {
		return minorArea3;
	}

	public void setMinorArea3(String minorArea3) {
		this.minorArea3 = minorArea3;
	}

	public String getActualTenant1() {
		return actualTenant1;
	}

	public void setActualTenant1(String actualTenant1) {
		this.actualTenant1 = actualTenant1;
	}

	public String getActualTenant2() {
		return actualTenant2;
	}

	public void setActualTenant2(String actualTenant2) {
		this.actualTenant2 = actualTenant2;
	}

	public String getActualTenant3() {
		return actualTenant3;
	}

	public void setActualTenant3(String actualTenant3) {
		this.actualTenant3 = actualTenant3;
	}

	public String getActualTenant4() {
		return actualTenant4;
	}

	public void setActualTenant4(String actualTenant4) {
		this.actualTenant4 = actualTenant4;
	}

	public String getActualTenant5() {
		return actualTenant5;
	}

	public void setActualTenant5(String actualTenant5) {
		this.actualTenant5 = actualTenant5;
	}

	public String getActualTenant6() {
		return actualTenant6;
	}

	public void setActualTenant6(String actualTenant6) {
		this.actualTenant6 = actualTenant6;
	}

	public String getActualTenant7() {
		return actualTenant7;
	}

	public void setActualTenant7(String actualTenant7) {
		this.actualTenant7 = actualTenant7;
	}

	public String getActualTenant8() {
		return actualTenant8;
	}

	public void setActualTenant8(String actualTenant8) {
		this.actualTenant8 = actualTenant8;
	}

	public String getActualTenant9() {
		return actualTenant9;
	}

	public void setActualTenant9(String actualTenant9) {
		this.actualTenant9 = actualTenant9;
	}

	public String getActualTenant10() {
		return actualTenant10;
	}

	public void setActualTenant10(String actualTenant10) {
		this.actualTenant10 = actualTenant10;
	}

	public String getAssignArea1() {
		return assignArea1;
	}

	public void setAssignArea1(String assignArea1) {
		this.assignArea1 = assignArea1;
	}

	public String getAssignArea2() {
		return assignArea2;
	}

	public void setAssignArea2(String assignArea2) {
		this.assignArea2 = assignArea2;
	}

	public String getAssignArea3() {
		return assignArea3;
	}

	public void setAssignArea3(String assignArea3) {
		this.assignArea3 = assignArea3;
	}

	public String getAssignArea4() {
		return assignArea4;
	}

	public void setAssignArea4(String assignArea4) {
		this.assignArea4 = assignArea4;
	}

	public String getAssignArea5() {
		return assignArea5;
	}

	public void setAssignArea5(String assignArea5) {
		this.assignArea5 = assignArea5;
	}

	public String getAssignArea6() {
		return assignArea6;
	}

	public void setAssignArea6(String assignArea6) {
		this.assignArea6 = assignArea6;
	}

	public String getAssignArea7() {
		return assignArea7;
	}

	public void setAssignArea7(String assignArea7) {
		this.assignArea7 = assignArea7;
	}

	public String getAssignArea8() {
		return assignArea8;
	}

	public void setAssignArea8(String assignArea8) {
		this.assignArea8 = assignArea8;
	}

	public String getAssignArea9() {
		return assignArea9;
	}

	public void setAssignArea9(String assignArea9) {
		this.assignArea9 = assignArea9;
	}

	public String getAssignArea10() {
		return assignArea10;
	}

	public void setAssignArea10(String assignArea10) {
		this.assignArea10 = assignArea10;
	}

	public String getFloorRoom1() {
		return floorRoom1;
	}

	public void setFloorRoom1(String floorRoom1) {
		this.floorRoom1 = floorRoom1;
	}

	public String getFloorRoom2() {
		return floorRoom2;
	}

	public void setFloorRoom2(String floorRoom2) {
		this.floorRoom2 = floorRoom2;
	}

	public String getFloorRoom3() {
		return floorRoom3;
	}

	public void setFloorRoom3(String floorRoom3) {
		this.floorRoom3 = floorRoom3;
	}

	public String getFloorRoom4() {
		return floorRoom4;
	}

	public void setFloorRoom4(String floorRoom4) {
		this.floorRoom4 = floorRoom4;
	}

	public String getFloorRoom5() {
		return floorRoom5;
	}

	public void setFloorRoom5(String floorRoom5) {
		this.floorRoom5 = floorRoom5;
	}

	public String getFloorRoom6() {
		return floorRoom6;
	}

	public void setFloorRoom6(String floorRoom6) {
		this.floorRoom6 = floorRoom6;
	}

	public String getFloorRoom7() {
		return floorRoom7;
	}

	public void setFloorRoom7(String floorRoom7) {
		this.floorRoom7 = floorRoom7;
	}

	public String getFloorRoom8() {
		return floorRoom8;
	}

	public void setFloorRoom8(String floorRoom8) {
		this.floorRoom8 = floorRoom8;
	}

	public String getFloorRoom9() {
		return floorRoom9;
	}

	public void setFloorRoom9(String floorRoom9) {
		this.floorRoom9 = floorRoom9;
	}

	public String getFloorRoom10() {
		return floorRoom10;
	}

	public void setFloorRoom10(String floorRoom10) {
		this.floorRoom10 = floorRoom10;
	}

	public String getActualUse1() {
		return actualUse1;
	}

	public void setActualUse1(String actualUse1) {
		this.actualUse1 = actualUse1;
	}

	public String getActualUse2() {
		return actualUse2;
	}

	public void setActualUse2(String actualUse2) {
		this.actualUse2 = actualUse2;
	}

	public String getActualUse3() {
		return actualUse3;
	}

	public void setActualUse3(String actualUse3) {
		this.actualUse3 = actualUse3;
	}

	public String getActualUse4() {
		return actualUse4;
	}

	public void setActualUse4(String actualUse4) {
		this.actualUse4 = actualUse4;
	}

	public String getActualUse5() {
		return actualUse5;
	}

	public void setActualUse5(String actualUse5) {
		this.actualUse5 = actualUse5;
	}

	public String getActualUse6() {
		return actualUse6;
	}

	public void setActualUse6(String actualUse6) {
		this.actualUse6 = actualUse6;
	}

	public String getActualUse7() {
		return actualUse7;
	}

	public void setActualUse7(String actualUse7) {
		this.actualUse7 = actualUse7;
	}

	public String getActualUse8() {
		return actualUse8;
	}

	public void setActualUse8(String actualUse8) {
		this.actualUse8 = actualUse8;
	}

	public String getActualUse9() {
		return actualUse9;
	}

	public void setActualUse9(String actualUse9) {
		this.actualUse9 = actualUse9;
	}

	public String getActualUse10() {
		return actualUse10;
	}

	public void setActualUse10(String actualUse10) {
		this.actualUse10 = actualUse10;
	}

	public String getInspectorRmk1() {
		return inspectorRmk1;
	}

	public void setInspectorRmk1(String inspectorRmk1) {
		this.inspectorRmk1 = inspectorRmk1;
	}

	public String getInspectorRmk2() {
		return inspectorRmk2;
	}

	public void setInspectorRmk2(String inspectorRmk2) {
		this.inspectorRmk2 = inspectorRmk2;
	}

	public String getInspectorRmk3() {
		return inspectorRmk3;
	}

	public void setInspectorRmk3(String inspectorRmk3) {
		this.inspectorRmk3 = inspectorRmk3;
	}

	public String getInspectorRmk4() {
		return inspectorRmk4;
	}

	public void setInspectorRmk4(String inspectorRmk4) {
		this.inspectorRmk4 = inspectorRmk4;
	}

	public String getInspectorRmk5() {
		return inspectorRmk5;
	}

	public void setInspectorRmk5(String inspectorRmk5) {
		this.inspectorRmk5 = inspectorRmk5;
	}

	public String getInspectorRmk6() {
		return inspectorRmk6;
	}

	public void setInspectorRmk6(String inspectorRmk6) {
		this.inspectorRmk6 = inspectorRmk6;
	}

	public String getInspectorRmk7() {
		return inspectorRmk7;
	}

	public void setInspectorRmk7(String inspectorRmk7) {
		this.inspectorRmk7 = inspectorRmk7;
	}

	public String getInspectorRmk8() {
		return inspectorRmk8;
	}

	public void setInspectorRmk8(String inspectorRmk8) {
		this.inspectorRmk8 = inspectorRmk8;
	}

	public String getInspectorRmk9() {
		return inspectorRmk9;
	}

	public void setInspectorRmk9(String inspectorRmk9) {
		this.inspectorRmk9 = inspectorRmk9;
	}

	public String getInspectorRmk10() {
		return inspectorRmk10;
	}

	public void setInspectorRmk10(String inspectorRmk10) {
		this.inspectorRmk10 = inspectorRmk10;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Timestamp getCreatedTimestamp() {
		return createdTimestamp;
	}

	public void setCreatedTimestamp(Timestamp createdTimestamp) {
		this.createdTimestamp = createdTimestamp;
	}

	@Override
	public String toString() {
		return "InspectionReportTempDataEntry [inspectionRptId=" + inspectionRptId + ", billingCode=" + billingCode
				+ ", dateOfInspection=" + dateOfInspection + ", unitCode=" + unitCode + ", tenure=" + tenure
				+ ", plotNo=" + plotNo + ", nameTenants=" + nameTenants + ", billingArea=" + billingArea
				+ ", dateOfCommencement=" + dateOfCommencement + ", dateOfExpiry=" + dateOfExpiry + ", renewalClause="
				+ renewalClause + ", renewalClause1=" + renewalClause1 + ", typeLease=" + typeLease + ", sanctionUser="
				+ sanctionUser + ", typeStruct=" + typeStruct + ", descStruct=" + descStruct + ", bltupArea="
				+ bltupArea + ", fsiRecord=" + fsiRecord + ", wArea=" + wArea + ", wArea1=" + wArea1 + ", ssNo=" + ssNo
				+ ", status=" + status + ", reservation=" + reservation + ", zonepermFsi=" + zonepermFsi
				+ ", jobbyOfficer=" + jobbyOfficer + ", dateOfMajorBreach1=" + dateOfMajorBreach1
				+ ", dateOfMajorBreach2=" + dateOfMajorBreach2 + ", dateOfMajorBreach3=" + dateOfMajorBreach3
				+ ", dateOfMajorBreach4=" + dateOfMajorBreach4 + ", dateOfMajorBreach5=" + dateOfMajorBreach5
				+ ", dateOfMajorBreach6=" + dateOfMajorBreach6 + ", dateOfMajorBreach7=" + dateOfMajorBreach7
				+ ", dateOfMajorBreach8=" + dateOfMajorBreach8 + ", dateOfMajorBreach9=" + dateOfMajorBreach9
				+ ", dateOfMajorBreach10=" + dateOfMajorBreach10 + ", majorArea1=" + majorArea1 + ", majorArea2="
				+ majorArea2 + ", majorArea3=" + majorArea3 + ", majorArea4=" + majorArea4 + ", majorArea5="
				+ majorArea5 + ", majorArea6=" + majorArea6 + ", majorArea7=" + majorArea7 + ", majorArea8="
				+ majorArea8 + ", majorArea9=" + majorArea9 + ", majorArea10=" + majorArea10 + ", rmkMajor1="
				+ rmkMajor1 + ", rmkMajor2=" + rmkMajor2 + ", rmkMajor3=" + rmkMajor3 + ", rmkMajor4=" + rmkMajor4
				+ ", rmkMajor5=" + rmkMajor5 + ", rmkMajor6=" + rmkMajor6 + ", rmkMajor7=" + rmkMajor7 + ", rmkMajor8="
				+ rmkMajor8 + ", rmkMajor9=" + rmkMajor9 + ", rmkMajor10=" + rmkMajor10 + ", dateOfMinorBreach1="
				+ dateOfMinorBreach1 + ", dateOfMinorBreach2=" + dateOfMinorBreach2 + ", dateOfMinorBreach3="
				+ dateOfMinorBreach3 + ", rmkMinor1=" + rmkMinor1 + ", rmkMinor2=" + rmkMinor2 + ", rmkMinor3="
				+ rmkMinor3 + ", minorArea1=" + minorArea1 + ", minorArea2=" + minorArea2 + ", minorArea3=" + minorArea3
				+ ", actualTenant1=" + actualTenant1 + ", actualTenant2=" + actualTenant2 + ", actualTenant3="
				+ actualTenant3 + ", actualTenant4=" + actualTenant4 + ", actualTenant5=" + actualTenant5
				+ ", actualTenant6=" + actualTenant6 + ", actualTenant7=" + actualTenant7 + ", actualTenant8="
				+ actualTenant8 + ", actualTenant9=" + actualTenant9 + ", actualTenant10=" + actualTenant10
				+ ", assignArea1=" + assignArea1 + ", assignArea2=" + assignArea2 + ", assignArea3=" + assignArea3
				+ ", assignArea4=" + assignArea4 + ", assignArea5=" + assignArea5 + ", assignArea6=" + assignArea6
				+ ", assignArea7=" + assignArea7 + ", assignArea8=" + assignArea8 + ", assignArea9=" + assignArea9
				+ ", assignArea10=" + assignArea10 + ", floorRoom1=" + floorRoom1 + ", floorRoom2=" + floorRoom2
				+ ", floorRoom3=" + floorRoom3 + ", floorRoom4=" + floorRoom4 + ", floorRoom5=" + floorRoom5
				+ ", floorRoom6=" + floorRoom6 + ", floorRoom7=" + floorRoom7 + ", floorRoom8=" + floorRoom8
				+ ", floorRoom9=" + floorRoom9 + ", floorRoom10=" + floorRoom10 + ", actualUse1=" + actualUse1
				+ ", actualUse2=" + actualUse2 + ", actualUse3=" + actualUse3 + ", actualUse4=" + actualUse4
				+ ", actualUse5=" + actualUse5 + ", actualUse6=" + actualUse6 + ", actualUse7=" + actualUse7
				+ ", actualUse8=" + actualUse8 + ", actualUse9=" + actualUse9 + ", actualUse10=" + actualUse10
				+ ", inspectorRmk1=" + inspectorRmk1 + ", inspectorRmk2=" + inspectorRmk2 + ", inspectorRmk3="
				+ inspectorRmk3 + ", inspectorRmk4=" + inspectorRmk4 + ", inspectorRmk5=" + inspectorRmk5
				+ ", inspectorRmk6=" + inspectorRmk6 + ", inspectorRmk7=" + inspectorRmk7 + ", inspectorRmk8="
				+ inspectorRmk8 + ", inspectorRmk9=" + inspectorRmk9 + ", inspectorRmk10=" + inspectorRmk10
				+ ", createdBy=" + createdBy + ", createdTimestamp=" + createdTimestamp + ", isDelete=" + isDelete
				+ ", formStatus=" + formStatus + ", updateBy=" + updateBy + ", updateTimestamp=" + updateTimestamp
				+ ", rowUpdateBy=" + rowUpdateBy + ", forwardedTo=" + forwardedTo + ", approvedBy=" + approvedBy
				+ ", approvedByTimestamp=" + approvedByTimestamp + "]";
	}

	


}
