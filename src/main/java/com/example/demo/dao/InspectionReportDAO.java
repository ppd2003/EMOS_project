package com.example.demo.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import com.example.demo.model.InpsectionUnlawfulSubletting;
import com.example.demo.model.InspRepairs;
import com.example.demo.model.InspectionDocType;
import com.example.demo.model.InspectionReportNew;
import com.example.demo.model.InspectionReportTempDataEntry;
import com.example.demo.model.InspectionReport_docs;
import com.example.demo.model.InspectionReportdocsTemp;
import com.example.demo.model.InspectionRptACUnits;
import com.example.demo.model.InspectionRptAssignment;
import com.example.demo.model.InspectionRptChangeOfUse;
import com.example.demo.model.InspectionRptConstrType;
import com.example.demo.model.InspectionRptConstruction;
import com.example.demo.model.InspectionRptEncroachment;
import com.example.demo.model.InspectionRptMobileTower;
import com.example.demo.model.InspectionRptMortagePermission;
import com.example.demo.model.InspectionRptNonSubmission;
import com.example.demo.model.InspectionRptPersonAtSite;
import com.example.demo.model.InspectionRptPersonAtSiteTemp;
import com.example.demo.model.InspectionRptRemarks;
import com.example.demo.model.InspectionRptRemarksTemp;
import com.example.demo.model.InspectionRptRepairType;
import com.example.demo.model.InspectionRptSublet;
import com.example.demo.model.InspectionRptSubletType;
import com.example.demo.model.InspectionRptType;
import com.example.demo.model.InspectionRptUnauthConstrType;
import com.example.demo.model.Inspection_Report;
import com.example.demo.model.Inspection_ReportTemp;
import com.example.demo.model.InspectionptObservationTemp;




public interface InspectionReportDAO {

	List<InspectionRptSubletType> getSubletTypeList();

	List<InspectionRptUnauthConstrType> getUnauthConstrType();

	Long createInspectionReport(Inspection_Report inspectionReport);

	Response createInspectionRemark(InspectionRptRemarks inspectionRptRemarks);

	Response createInspRptDocs(List<InspectionReport_docs> inspReportDocList);

	Response createInspOtherRptDocs(List<OtherInspectionReportDocs> inspReportDocList);

	Inspection_Report getInspectionReport(Long inspRpt_Id);

	Response updateInspectionReport(Inspection_Report inspectionReport);

	List<Inspection_Report> getInspRptList();

	Inspection_Report getInspectionReportSubTable(Long inspRpt_Id);

	List<InspectionRptPersonAtSite> getPersonAtSite(Long inspRpt_Id);

	List<InspectionRptPersonAtSite> getPersonAtSiteForView(Long inspRpt_Id);

	List<Object[]> getInspListBasedOnFilter(int unit_id, int estate_id, int plot_id, int letout_id,
			Date expectedReportDate);

	List<InspectionRptType> getInspRptType();

	Long insertInspSublet(InspectionRptSublet inspsubletObj);

	List<InspectionRptSublet> getSubletList(Long inspRpt_Id);

	Long insertInspAssignment(InspectionRptAssignment inspassgnObj);

	List<InspectionRptAssignment> getAssignmentList(Long inspId);

	Long insertInspChangeOfUse(InspectionRptChangeOfUse inspsubtableObj);

	List<InspectionRptChangeOfUse> getChangeOfUseList(Long inspId);

	Long insertInspACUnits(InspectionRptACUnits inspRptACUnits);

	List<InspectionRptACUnits> getACUnitList(Long inspection_Rpt_Id);

	Long insertInspMobTower(InspectionRptMobileTower inspRptMobileTowerData);

	List<InspectionRptMobileTower> getMobTowerList(Long inspection_Rpt_Id);

	List<InspectionRptEncroachment> getEncroachmentList(Long inspection_Rpt_Id);

	Long insertInspEncroachment(InspectionRptEncroachment inspRptEncrment);

	List<InspectionRptConstrType> getConstrType();

	Long insertInspConstruction(InspectionRptConstruction inspRptConstr);

	List<InspectionRptConstruction> getConstructionList(Long inspection_Rpt_Id);

	Long insertInspMortage(InspectionRptMortagePermission inspRptMortage);

	List<InspectionRptMortagePermission> getMortageList(Long inspection_Rpt_Id);

	Response createInspRptSubtableDocs(List<Object> docList);

	InspectionRptSublet getSubletObjectById(Long valueId);

	InspectionRptAssignment getAssignmentObjectById(Long valueId);

	InspectionRptChangeOfUse getCOUObjectById(Long valueId);

	InspectionRptACUnits getACUObjectById(Long valueId);

	InspectionRptMobileTower getMobileTowerObjectById(Long valueId);

	InspectionRptEncroachment getEncroachmentObjectById(Long valueId);

	InspectionRptConstruction getConstructionObjectById(Long valueId);

	InspectionRptMortagePermission getMortageObjectById(Long valueId);

	List<InspectionDocType> getDocTypeList();

	InspectionRptPersonAtSite getPersonInfo(Long personId);

	Response updatePersonInfo(InspectionRptPersonAtSite object);

	Response createInspPersonInfo(InspectionRptPersonAtSite inspObject);

	Long createInspectionReportTemp(Inspection_ReportTemp inspectionReport);

	Response createInspectionRemarkTemp(InspectionRptRemarksTemp inspectionRptRemarks);

	Response createInspPersonInfo(InspectionRptPersonAtSiteTemp inspObject);

	Response createInspPersonInfoTemp(InspectionRptPersonAtSiteTemp inspObject);

	// Response createInspRptDocsTemp(List<InspectionReport_docsTemp>
	// inspReportDocList);

	Inspection_ReportTemp getInspectionReportSubTableTemp(Long inspRpt_Id);

	List<InspectionReportTempDataEntry> getBreachReportAsPerMbPTFormatTempList();

	int createInspectionReportDataEntry(InspectionReportTempDataEntry inspectionReportTempDataEntry);

	InspectionReportTempDataEntry getMbPTInspectionReportObj(int inspectionRptId);

	int deleteInspectionReportList(int inspectionRptId);

	Response updateInspectionReport(InspectionReportTempDataEntry inspectionReportTempDataEntry);

	Response createInspectionDocs(List<InspectionReportdocsTemp> inspectionDocList);

	List<InspectionReportdocsTemp> getinspectionReportDocsComTempObjList(int inspectionRptId);

	void updateStatusInspectionReport(int inspectionRptId, String status);

	List<VerificationByDataEntryTemp> getinspectionreportVerifyListTempObjList(int inspectionRptId);

	void updateApprovalInspectionPart(String currentUsername, Timestamp updateTimestamp, int inspectionRptId);

	void deleteUploadedDoc(long inspRptDocId);

	int createInspectionObservationDataEntry(InspectionptObservationTemp inspectionObservationsAsPerMbPTFormatTemp);

	InspectionReportTempDataEntry getInspectionReportDataEntryObs(int inspectionRptId);

	List<InspectionptObservationTemp> getInspectionObsList(int inspectionRptId);

	int deleteInspObservationTemp(int inspectionObsId);

	Response updateInspReportForMbPTFormatTemp(InspectionReportTempDataEntry inspectionReportTempDataEntry);

	List<InspectionptObservationTemp> getInspectionObsListMajor(int inspectionRptId);

	List<InspectionptObservationTemp> getInspectionObsListMinor(int inspectionRptId);

	Response updateInspectionDocs(List<InspectionReportdocsTemp> inspectionDocList);

	Response createInspectionUnlawfulList(InpsectionUnlawfulSubletting observationObject);

	void deleteUnlawfulInspection(int inspRptUnlawfulId);

	List<InpsectionUnlawfulSubletting> getMbPTInspectionUnlawfulObj(int inspectionRptId);

	void deleteObservation(Long delete_Obs_id, String observationType, String inspectionObservationTypeID);

	List<InspectionReportTempDataEntry> getInspectionReportTempList();

	int createOtherInspectionReport(InspectionReportNew otherinspectionreport);

	Response createOtherInspectionReportDoc(List<OtherInspectionReportDocs> otherInspectionReportDocsList);

	Response createInspPersonInfoOther(OtherInspectionRptPersonFoundAtSite inspObject);

	InspectionReportNew getOtherInspectionReportObj(int otherInspectionRptId);

	List<OtherInspectionRptPersonFoundAtSite> getPersonInfoOtherList(int otherInspectionRptId);

	List<OtherInspectionReportDocs> getOtherInspRptDocs(int otherInspectionRptId);

	AdminUser getAdminById(int adminId);

	List<Object[]> getInspectionListForPDF();

	List<Object[]> getInspectionListBasedOnFilterPDF(String unit_id, String estate_id, String plot_id, String letoutId,
			Date expectedReportsqlDate);

	List<InspectionReportNew> getOtherThanInspRptList();

	InspectionReportNew getInspectionReportOtherSubTable(int inspRpt_Id);

	InspectionReportNew getOtherInspectionReport(int inspRpt_Id);

	Response updateOtherInspectionReport(InspectionReportNew inspectionReport);

	Object getInspPersonAtSiteForInspection(Long inspRpt_Id);

	List<String> getCommencementDate(String letout_Id);

	Long insertUnRepairs(InspRepairs inspRptUnRepair);

	List<InspRepairs> getInsprepair(Long inspection_Rpt_Id);

	Long insertNonSubmission(InspectionRptNonSubmission inspRptnonsubmission);

	List<InspectionRptNonSubmission> getInsnonsubmission(Long inspection_Rpt_Id);

	List<String> getPreviousObservation(String letout_Id);

	InspectionRptNonSubmission getNonSubmissionObjectById(Long valueOf);

	InspRepairs getUnRepairObjectById(Long valueOf);

	List<InspectionRptRepairType> getRepairType();

	List<String> getBillableAs(String letout_Id);

	List<String> getPreviousObservationByInspId(String Insprptid);

	List<LetoutTenancyUnitMapping> getLetoutListByLetOutId(Long letoutId);

	List<AdminUser> getAdminList();

	List<String> getPreviousBreachesInInspection(String letout_Id);

	int getCountOfRegistered();

	int getCountOfApproved();

	int getCountOfReturned();

	int getCountOfVerified();

	int getCountOfRejected();

	List<Object[]> getInspListForDashboardInsp();

	List<Object[]> getListUsingLetout(String letoutId);

	List<LetoutTenancyUnitMapping> getlstLetoutTenancyUnitMappingPertenancyId(String tenancyId);

	int updateIsTab2Submitted(Long inspId);

	Inspection_Report getInspLoadData(String adminId);

	int updateIsTab1Submitted(Long inspRprId);

	Inspection_Report getInspectionReportDet(Long inspRpt_Id);

	Letout getListUsingLetoutId(String letoutId);

	List<Inspection_Report> getInspLoadListData(String currentUsername);

	Long savePersonDet(InspectionRptPersonAtSite personDet);

	List<Object[]> getListOfPersons(int personIdNo);

	Long saveEncrDet(InspectionRptEncroachment encrObj);

	List<Object[]> getListOfEncroachment(int i);

	List<Object[]> getListOfMortages(int i);

	List<Object[]> getListOfAssgn(int i);

	List<Object[]> getListOfCOU(int i);

	List<Object[]> getListOfAcUnit(int i);

	List<Object[]> getListOfmobileTower(int i);

	List<Object[]> getListOfunauthConstr(int i);

	List<Object[]> getListOfunauthRep(int i);

	List<Object[]> getListOfSubletInsp(int i);

	Long insertInspDocument(InspectionReport_docs docs1);

	List<Object[]> getListOfdocsList(int i);

	List<Object[]> getListOfrmk(int i);

	int updateIsTab3Submitted(Long inspId);

	int updateIsTab4Submitted(Long inspId);

	int updateIsTab5Submitted(Long inspId);

	int updateIsTab6Submitted(Long inspId);

	int updateIsTab7Submitted(Long inspId);

	int updateIsTab8Submitted(Long inspId);

	int updateIsTab9Submitted(Long inspId);

	int updateIsTab10Submitted(Long inspId);

	int updateIsTab11Submitted(Long inspId);

	int updateIsTab12Submitted(Long inspId);

	boolean deletePersonDoc(Long perId);

	boolean deleteEncroachmentDet(Long encroachId);

	boolean deleteMortagesDet(Long mortagesId);

	boolean deleteUnauthDet(Long unAuthorisedId);

	boolean deleteCouDet(Long couId);

	boolean deleteAcUnitDet(Long acUnitId);

	boolean deleteMobTowerDet(Long mobTowerId);

	boolean deleteUnauthConstrDet(Long unconstrId);

	boolean deleteUnauthRepDet(Long unRepId);

	boolean deleteSubletDet(Long subletId);

	boolean deleteDocumentDet(Long documentId);

	int updateIsFinalTabSubmitted(Long inspRpt_Id);

	List<String> getListOfremark(int i);

	int updateAdminIdInspectionReport(Integer forwardId,Long inspRpt_Id);

	List<InspectionReport_docs> getInspDocList(Long inspRpt_Id);

	List<InspectionRptPersonAtSite> getInspPersonList(Long inspRpt_Id);

	List<InspectionRptSublet> getInspSubletList(Long inspRpt_Id);

	List<InspectionRptAssignment> getInspAssgnList(Long inspRpt_Id);

	List<InspectionRptChangeOfUse> getInspCOUList(Long inspRpt_Id);

	List<InspectionRptMobileTower> getInspMobTowerList(Long inspRpt_Id);

	List<InspectionRptACUnits> getInspAcUnitList(Long inspRpt_Id);

	List<InspectionRptEncroachment> getInspEncrList(Long inspRpt_Id);

	List<InspectionRptMortagePermission> getInspMortList(Long inspRpt_Id);

	List<InspectionRptConstruction> getInspConstrList(Long inspRpt_Id);

	List<InspRepairs> getInspRepList(Long inspRpt_Id);

	Object[] getInspectionReportDetails(Long inspRpt_Id);
	
	public int getPlotIdLatestInspec(Long inspIdNew );

	public Long getLatestInspectionIDOnPlot(int plotIdLatestInspec);
}
