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
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonBackReference;



@Entity
@Table(name = "inspection_rpt")
public class Inspection_Report {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "inspection_rpt_id", columnDefinition = "serial")
	private Long inspection_Rpt_Id;

	/*
	 * @Column(name="let_out_id") private Long letout_Id;
	 */

	@Column(name = "inspection_date")
	private Date inspection_Date;

	@Column(name = "person_at_site")
	private String person_At_Site;

	@Column(name = "tenant_name")
	private String tenantName;

	@Column(name = "tenancy_type")
	private String tenancyType;

	


	@Column(name = "is_fresh_survey")
	private Boolean freshSurvey;
	




	public Boolean getFreshSurvey() {
		return freshSurvey;
	}

	public void setFreshSurvey(Boolean freshSurvey) {
		this.freshSurvey = freshSurvey;
	}

	@Column(name = "is_any_tab_saved")
	private Boolean isAnyTabSaved;
	


	public Boolean getIsAnyTabSaved() {
		return isAnyTabSaved;
	}

	public void setIsAnyTabSaved(Boolean isAnyTabSaved) {
		this.isAnyTabSaved = isAnyTabSaved;
	}

	public Boolean getVacantPlot() {
		return VacantPlot;
	}

	public void setVacantPlot(Boolean vacantPlot) {
		VacantPlot = vacantPlot;
	}

	@Column(name = "is_vacant_plot")
	private Boolean VacantPlot;
	


	/*
	 * public boolean isVacantPlot() { return isVacantPlot; }
	 * 
	 * public void setVacantPlot(boolean isVacantPlot) { this.isVacantPlot =
	 * isVacantPlot; }
	 */

	

	@Column(name = "customer_code")
	private String customerCode;

	@Column(name = "person_desg_lgl_status")
	private String person_Desg_Lgl_Status;

	@Column(name = "person_contact_no")
	private String person_Contact_No;

	@Column(name = "occupied_since")
	private String occupied_Since;

	@Column(name = "observation_date ")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private java.util.Date observation_Date;
	
	
	
	
	
	

	/*
	 * @Column(name="sublet_type_id") private String sublet_Type_Id;
	 * 
	 * @Column(name="unauth_constr_type_id") private String unauth_Constr_Type_Id;
	 */

	@Column(name = "status")
	private String status;

	@Column(name = "is_form_submitted")
	private Boolean isFormSubmitted;

	@Column(name = "is_tab1_submitted")
	private Boolean isTab1Submitted;

	@Column(name = "is_tab2_submitted")
	private Boolean isTab2Submitted;
	
	@Column(name = "is_tab3_submitted")
	private Boolean isTab3Submitted;
	


	@Column(name = "is_tab4_submitted")
	private Boolean isTab4Submitted;
	
	@Column(name = "is_tab5_submitted")
	private Boolean isTab5Submitted;
	
	@Column(name = "is_tab6_submitted")
	private Boolean isTab6Submitted;
	
	@Column(name = "is_tab7_submitted")
	private Boolean isTab7Submitted;
	
	@Column(name = "is_tab8_submitted")
	private Boolean isTab8Submitted;
	
	@Column(name = "is_tab9_submitted")
	private Boolean isTab9Submitted;
	
	@Column(name = "is_tab10_submitted")
	private Boolean isTab10Submitted;
	
	@Column(name = "is_tab11_submitted")
	private Boolean isTab11Submitted;
	
	@Column(name = "is_tab12_submitted")
	private Boolean isTab12Submitted;
	

	

	public Boolean getIsTab3Submitted() {
		return isTab3Submitted;
	}

	public void setIsTab3Submitted(Boolean isTab3Submitted) {
		this.isTab3Submitted = isTab3Submitted;
	}
	
	public Boolean getIsTab4Submitted() {
		return isTab4Submitted;
	}

	public void setIsTab4Submitted(Boolean isTab4Submitted) {
		this.isTab4Submitted = isTab4Submitted;
	}

	public Boolean getIsTab5Submitted() {
		return isTab5Submitted;
	}

	public void setIsTab5Submitted(Boolean isTab5Submitted) {
		this.isTab5Submitted = isTab5Submitted;
	}

	public Boolean getIsTab6Submitted() {
		return isTab6Submitted;
	}

	public void setIsTab6Submitted(Boolean isTab6Submitted) {
		this.isTab6Submitted = isTab6Submitted;
	}

	public Boolean getIsTab7Submitted() {
		return isTab7Submitted;
	}

	public void setIsTab7Submitted(Boolean isTab7Submitted) {
		this.isTab7Submitted = isTab7Submitted;
	}

	public Boolean getIsTab8Submitted() {
		return isTab8Submitted;
	}

	public void setIsTab8Submitted(Boolean isTab8Submitted) {
		this.isTab8Submitted = isTab8Submitted;
	}

	public Boolean getIsTab9Submitted() {
		return isTab9Submitted;
	}

	public void setIsTab9Submitted(Boolean isTab9Submitted) {
		this.isTab9Submitted = isTab9Submitted;
	}

	public Boolean getIsTab10Submitted() {
		return isTab10Submitted;
	}

	public void setIsTab10Submitted(Boolean isTab10Submitted) {
		this.isTab10Submitted = isTab10Submitted;
	}

	public Boolean getIsTab11Submitted() {
		return isTab11Submitted;
	}

	public void setIsTab11Submitted(Boolean isTab11Submitted) {
		this.isTab11Submitted = isTab11Submitted;
	}

	public Boolean getIsTab12Submitted() {
		return isTab12Submitted;
	}

	public void setIsTab12Submitted(Boolean isTab12Submitted) {
		this.isTab12Submitted = isTab12Submitted;
	}

	public Boolean getIsFormSubmitted() {
		return isFormSubmitted;
	}

	public void setIsFormSubmitted(Boolean isFormSubmitted) {
		this.isFormSubmitted = isFormSubmitted;
	}

	public Boolean getIsTab1Submitted() {
		return isTab1Submitted;
	}

	public void setIsTab1Submitted(Boolean isTab1Submitted) {
		this.isTab1Submitted = isTab1Submitted;
	}

	public Boolean getIsTab2Submitted() {
		return isTab2Submitted;
	}

	public void setIsTab2Submitted(Boolean isTab2Submitted) {
		this.isTab2Submitted = isTab2Submitted;
	}




	@Column(name = "is_occupant_available")
	private Boolean occupantAvailable;
	/*
	 * @Column(name="remarks") private String remarks;
	 */

	public Boolean getOccupantAvailable() {
		return occupantAvailable;
	}

	public void setOccupantAvailable(Boolean occupantAvailable) {
		this.occupantAvailable = occupantAvailable;
	}

	@OneToOne(fetch = FetchType.EAGER, optional = true)
	@NotFound(action = NotFoundAction.IGNORE)
	@JoinColumn(name = "let_out_id")
	private Letout letout;

	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "insp_type_id")
	private InspectionRptType inspRptType;

	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "admin_id")
	private AdminUser adminUser;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionReport_docs> inspreportDocs;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionRptPersonAtSite> inspPersonAtSite;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionRptSublet> inspreportSublet;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionRptAssignment> inspreportAssignment;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionRptChangeOfUse> inspreportCOU;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionRptMobileTower> inspreportMobTower;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionRptACUnits> inspreportACUnit;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")

	private Set<InspectionRptEncroachment> inspreportEncr;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionRptMortagePermission> inspreportMortageMgmt;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionRptConstruction> inspreportConstr;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionRptNonSubmission> inspreportNonSubmission;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspectionRptRemarks> inspreportRemarks;

	@Column(name = "created_by_survey")
	private boolean createdBySurvey;

	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "survey_observation_id")
	private SurveyRptObservation surveyRptObservation;

	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "inspection_rpt_id")
	private Set<InspRepairs> insprepair;

	

	public Set<InspectionRptPersonAtSite> getInspPersonAtSite() {
		return inspPersonAtSite;
	}

	public void setInspPersonAtSite(Set<InspectionRptPersonAtSite> inspPersonAtSite) {
		this.inspPersonAtSite = inspPersonAtSite;
	}

	public java.util.Date getObservation_Date() {
		return observation_Date;
	}

	public void setObservation_Date(java.util.Date observation_Date) {
		this.observation_Date = observation_Date;
	}

	public SurveyRptObservation getSurveyRptObservation() {
		return surveyRptObservation;
	}

	public void setSurveyRptObservation(SurveyRptObservation surveyRptObservation) {
		this.surveyRptObservation = surveyRptObservation;
	}

	public boolean isCreatedBySurvey() {
		return createdBySurvey;
	}

	public void setCreatedBySurvey(boolean createdBySurvey) {
		this.createdBySurvey = createdBySurvey;
	}

	public AdminUser getAdminUser() {
		return adminUser;
	}

	public void setAdminUser(AdminUser adminUser) {
		this.adminUser = adminUser;
	}

	@Column(name = "is_verified")
	private boolean is_verified;

	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	@Column(name = "approve_reject_by")
	private String approveRejectBy;

	@Column(name = "approve_reject_on")
	private Timestamp approveRejectTimestamp;

	@Column(name = "verified_return_by")
	private String verifiedReturnBy;

	@Column(name = "verified_return_on")
	private Timestamp verifiedReturnTimestamp;

	@Column(name = "row_update_by")
	private String rowUpdateBy;
	
	public Integer getUnitId() {
		return unitId;
	}

	public void setUnitId(Integer unitId) {
		this.unitId = unitId;
	}

	public Integer getEstateId() {
		return estateId;
	}

	public void setEstateId(Integer estateId) {
		this.estateId = estateId;
	}

	public Integer getPlotId() {
		return plotId;
	}

	public void setPlotId(Integer plotId) {
		this.plotId = plotId;
	}

	public Integer getDivisionId() {
		return divisionId;
	}

	public void setDivisionId(Integer divisionId) {
		this.divisionId = divisionId;
	}

	@Column(name = "unit_id")
	private Integer unitId;
	

	@Column(name = "estate_id")
	private Integer estateId;
	
	@Column(name = "plot_id")
	private Integer plotId;
	
	@Column(name = "division_id")
	private Integer divisionId;
	
	@Transient
	private Integer unitIdTemp;
	

	public Integer getUnitIdTemp() {
		return unitIdTemp;
	}

	public void setUnitIdTemp(Integer unitIdTemp) {
		this.unitIdTemp = unitIdTemp;
	}

	public Integer getEstateIdTemp() {
		return estateIdTemp;
	}

	public void setEstateIdTemp(Integer estateIdTemp) {
		this.estateIdTemp = estateIdTemp;
	}

	public Integer getPlotIdTemp() {
		return plotIdTemp;
	}

	public void setPlotIdTemp(Integer plotIdTemp) {
		this.plotIdTemp = plotIdTemp;
	}

	public Integer getDivisionIdTemp() {
		return divisionIdTemp;
	}

	public void setDivisionIdTemp(Integer divisionIdTemp) {
		this.divisionIdTemp = divisionIdTemp;
	}

	public Long getLetOutIdTemp() {
		return letOutIdTemp;
	}

	public void setLetOutIdTemp(Long letOutIdTemp) {
		this.letOutIdTemp = letOutIdTemp;
	}

	@Transient
	private Integer estateIdTemp;
	
	@Transient
	private Integer plotIdTemp;
	
	@Transient
	private Integer divisionIdTemp;
	
	@Transient
	private Long letOutIdTemp;

	public Set<InspectionRptNonSubmission> getInspreportNonSubmission() {
		return inspreportNonSubmission;
	}

	public void setInspreportNonSubmission(Set<InspectionRptNonSubmission> inspreportNonSubmission) {
		this.inspreportNonSubmission = inspreportNonSubmission;
	}

	public Set<InspectionRptMortagePermission> getInspreportMortageMgmt() {
		return inspreportMortageMgmt;
	}

	public void setInspreportMortageMgmt(Set<InspectionRptMortagePermission> inspreportMortageMgmt) {
		this.inspreportMortageMgmt = inspreportMortageMgmt;
	}

	public Set<InspectionRptConstruction> getInspreportConstr() {
		return inspreportConstr;
	}

	public void setInspreportConstr(Set<InspectionRptConstruction> inspreportConstr) {
		this.inspreportConstr = inspreportConstr;
	}

	public Long getInspection_Rpt_Id() {
		return inspection_Rpt_Id;
	}

	public void setInspection_Rpt_Id(Long inspection_Rpt_Id) {
		this.inspection_Rpt_Id = inspection_Rpt_Id;
	}

	/*
	 * public Long getLetout_Id() { return letout_Id; }
	 * 
	 * public void setLetout_Id(Long letout_Id) { this.letout_Id = letout_Id; }
	 */

	public Set<InspectionRptAssignment> getInspreportAssignment() {
		return inspreportAssignment;
	}

	public void setInspreportAssignment(Set<InspectionRptAssignment> inspreportAssignment) {
		this.inspreportAssignment = inspreportAssignment;
	}

	public Set<InspectionRptChangeOfUse> getInspreportCOU() {
		return inspreportCOU;
	}

	public void setInspreportCOU(Set<InspectionRptChangeOfUse> inspreportCOU) {
		this.inspreportCOU = inspreportCOU;
	}

	public Set<InspectionRptMobileTower> getInspreportMobTower() {
		return inspreportMobTower;
	}

	public void setInspreportMobTower(Set<InspectionRptMobileTower> inspreportMobTower) {
		this.inspreportMobTower = inspreportMobTower;
	}

	public Set<InspectionRptACUnits> getInspreportACUnit() {
		return inspreportACUnit;
	}

	public void setInspreportACUnit(Set<InspectionRptACUnits> inspreportACUnit) {
		this.inspreportACUnit = inspreportACUnit;
	}

	public Set<InspectionRptEncroachment> getInspreportEncr() {
		return inspreportEncr;
	}

	public void setInspreportEncr(Set<InspectionRptEncroachment> inspreportEncr) {
		this.inspreportEncr = inspreportEncr;
	}

	public Date getInspection_Date() {
		return inspection_Date;
	}

	public InspectionRptType getInspRptType() {
		return inspRptType;
	}

	public void setInspRptType(InspectionRptType inspRptType) {
		this.inspRptType = inspRptType;
	}

	public Letout getLetout() {
		return letout;
	}

	public void setLetout(Letout letout) {
		this.letout = letout;
	}

	public Set<InspectionReport_docs> getInspreportDocs() {
		return inspreportDocs;
	}

	public void setInspreportDocs(Set<InspectionReport_docs> inspreportDocs) {
		this.inspreportDocs = inspreportDocs;
	}

	public Set<InspectionRptSublet> getInspreportSublet() {
		return inspreportSublet;
	}

	public void setInspreportSublet(Set<InspectionRptSublet> inspreportSublet) {
		this.inspreportSublet = inspreportSublet;
	}

	public Set<InspectionRptRemarks> getInspreportRemarks() {
		return inspreportRemarks;
	}

	public void setInspreportRemarks(Set<InspectionRptRemarks> inspreportRemarks) {
		this.inspreportRemarks = inspreportRemarks;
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

	/*
	 * public String getSublet_Type_Id() { return sublet_Type_Id; }
	 * 
	 * public void setSublet_Type_Id(String sublet_Type_Id) { this.sublet_Type_Id =
	 * sublet_Type_Id; }
	 * 
	 * public String getUnauth_Constr_Type_Id() { return unauth_Constr_Type_Id; }
	 * 
	 * public void setUnauth_Constr_Type_Id(String unauth_Constr_Type_Id) {
	 * this.unauth_Constr_Type_Id = unauth_Constr_Type_Id; }
	 */

	public String getOccupied_Since() {
		return occupied_Since;
	}

	public void setOccupied_Since(String occupied_Since) {
		this.occupied_Since = occupied_Since;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	/*
	 * public String getRemarks() { return remarks; }
	 * 
	 * public void setRemarks(String remarks) { this.remarks = remarks; }
	 */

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

	public Set<InspRepairs> getInsprepair() {
		return insprepair;
	}

	public void setInsprepair(Set<InspRepairs> insprepair) {
		this.insprepair = insprepair;
	}

	public String getTenantName() {
		return tenantName;
	}

	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getTenancyType() {
		return tenancyType;
	}

	public void setTenancyType(String tenancyType) {
		this.tenancyType = tenancyType;
	}

	/*
	 * @Override public String toString() { return
	 * "Inspection_Report [inspection_Rpt_Id=" + inspection_Rpt_Id +
	 * ", inspection_Date=" + inspection_Date + ", person_At_Site=" + person_At_Site
	 * + ", tenantName=" + tenantName + ", tenancyType=" + tenancyType +
	 * ", freshSurvey=" + freshSurvey + ", isAnyTabSaved=" + isAnyTabSaved +
	 * ", VacantPlot=" + VacantPlot + ", customerCode=" + customerCode +
	 * ", person_Desg_Lgl_Status=" + person_Desg_Lgl_Status + ", person_Contact_No="
	 * + person_Contact_No + ", occupied_Since=" + occupied_Since +
	 * ", observation_Date=" + observation_Date + ", status=" + status +
	 * ", isFormSubmitted=" + isFormSubmitted + ", isTab1Submitted=" +
	 * isTab1Submitted + ", isTab2Submitted=" + isTab2Submitted +
	 * ", isTab3Submitted=" + isTab3Submitted + ", isTab4Submitted=" +
	 * isTab4Submitted + ", isTab5Submitted=" + isTab5Submitted +
	 * ", isTab6Submitted=" + isTab6Submitted + ", isTab7Submitted=" +
	 * isTab7Submitted + ", isTab8Submitted=" + isTab8Submitted +
	 * ", isTab9Submitted=" + isTab9Submitted + ", isTab10Submitted=" +
	 * isTab10Submitted + ", isTab11Submitted=" + isTab11Submitted +
	 * ", isTab12Submitted=" + isTab12Submitted + ", occupantAvailable=" +
	 * occupantAvailable + ", letout=" + letout + ", inspRptType=" + inspRptType +
	 * ", adminUser=" + adminUser + ", inspreportDocs=" + inspreportDocs +
	 * ", inspPersonAtSite=" + inspPersonAtSite + ", inspreportSublet=" +
	 * inspreportSublet + ", inspreportAssignment=" + inspreportAssignment +
	 * ", inspreportCOU=" + inspreportCOU + ", inspreportMobTower=" +
	 * inspreportMobTower + ", inspreportACUnit=" + inspreportACUnit +
	 * ", inspreportEncr=" + inspreportEncr + ", inspreportMortageMgmt=" +
	 * inspreportMortageMgmt + ", inspreportConstr=" + inspreportConstr +
	 * ", inspreportNonSubmission=" + inspreportNonSubmission +
	 * ", inspreportRemarks=" + inspreportRemarks + ", createdBySurvey=" +
	 * createdBySurvey + ", surveyRptObservation=" + surveyRptObservation +
	 * ", insprepair=" + insprepair + ", is_verified=" + is_verified + ", updateBy="
	 * + updateBy + ", updateTimestamp=" + updateTimestamp + ", approveRejectBy=" +
	 * approveRejectBy + ", approveRejectTimestamp=" + approveRejectTimestamp +
	 * ", verifiedReturnBy=" + verifiedReturnBy + ", verifiedReturnTimestamp=" +
	 * verifiedReturnTimestamp + ", rowUpdateBy=" + rowUpdateBy + ", unitId=" +
	 * unitId + ", estateId=" + estateId + ", plotId=" + plotId + ", divisionId=" +
	 * divisionId + "]"; }
	 */





}
