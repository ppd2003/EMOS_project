package com.example.demo.controller;

import java.io.IOException;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.security.Principal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;



@Controller
public class InspectionReportController {

	@Autowired
	private ServiceInspectionReport serviceInspectionReport;

	@Autowired
	private ServiceLetout serviceLetout;

	@Autowired
	private ServiceDivision serviceDivision;

	@Autowired
	private ServicePlot servicePlot;

	@Autowired
	private ServiceUnit serviceUnit;

	@Autowired
	private ServiceBreach serviceBreach;

	@Autowired
	FileUploadDownload fileUploadDownload;

	@Autowired
	AdminUserBD adminUserBD;

	@Autowired
	private ServiceSurveyReport serviceSurveyReport;

	@Autowired
	Mailer mailer;

	@Autowired
	private ServiceEstate ServiceEstate;

	@Autowired
	ServiceTenant serviceTenant;

	@Autowired
	ServiceWayLeave serviceWayLeave;
	
	@Autowired
	ServiceEstate serviceEstate;
	
	@Autowired
	CashUserService cashuserService ;
	
	@Autowired
    private NotificationService notiService;

	private static final Logger logger = LoggerFactory.getLogger(InspectionReportController.class);

	public static String currentUserName(Principal principal) {
		return principal.getName();
	}

	@Secured(Permissions.ROLE_LIST_INSP_RPT)
	@RequestMapping(value = { UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_REPORT_LIST_TEMP }, method = {
			RequestMethod.GET, RequestMethod.POST })
	public String loadListOfInspectionTemp(HttpServletRequest request, Model model) {
		logger.info("Loading List Of Inspection Report Form ");
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);

		return EomsUITiles.LISTOFINSPECTIONREPORTTEMP.getTile();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_OBSERVATION_TEMP, method = {
			RequestMethod.POST, RequestMethod.GET })
	public String getSurveyInspectionObservationTemp(HttpServletRequest request, Model model) {
		logger.debug("In getSurveyInspectionObservation ");
		List<SurveyRptObservation> listInspObervation = serviceSurveyReport.getInspectionObervations();
		model.addAttribute("listInspObervation", listInspObervation);

		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);

		return EomsUITiles.LISTOFINSPECTIONOBSERVATIONTEMP.getTile();

	}

	@Secured(Permissions.ROLE_ADD_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.CREATE_INSPECTION_REPORT_TEMP, method = RequestMethod.POST)
	public String createInspectionReportTemp(@ModelAttribute("inspectionreport") Inspection_ReportTemp inspectionReport,
			@RequestParam("listofDocName") String listofDocName,
			@RequestParam("listofInspRptPersonAtSite") String listofPersonInfo,
			@RequestParam("file") MultipartFile[] files, @RequestParam(value = "Remarks") String remarks,
			HttpServletRequest request, Model model) {

		if (inspectionReport.isCreatedBySurvey()) {
		}
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		inspectionReport.setUpdateBy(currentUsername);
		inspectionReport.setUpdateTimestamp(updateTimestamp);
		inspectionReport.setRowUpdateBy(currentUsername);
		inspectionReport.setStatus("RG");
		inspectionReport.setObservation_Date(inspectionReport.getObservation_Date());
		Long inspRprId = serviceInspectionReport.createInspectionReportTemp(inspectionReport);

		inspectionReport.setInspection_Rpt_Id(inspRprId);
		String prepareRemark = null;
		if (inspRprId != null) {
			if (!remarks.isEmpty()) {
				InspectionRptRemarksTemp inspectionRptRemarks = new InspectionRptRemarksTemp();
				prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: " + remarks
						+ "<br>";
				inspectionRptRemarks.setInspReport(inspectionReport);
				inspectionRptRemarks.setRemark(prepareRemark);
				inspectionRptRemarks.setUpdateBy(currentUsername);
				inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
				inspectionRptRemarks.setRowUpdateBy(currentUsername);

				Response response = serviceInspectionReport.createInspectionRemarkTemp(inspectionRptRemarks);
			}

			if (!listofPersonInfo.equals("null")) {
				TypeReference<Collection<InspectionRptPersonAtSiteTemp>> mapType = new TypeReference<Collection<InspectionRptPersonAtSiteTemp>>() {				};
				try {
					Collection<InspectionRptPersonAtSiteTemp> readValues1 = new ObjectMapper().readValue(listofPersonInfo, mapType);
					for (InspectionRptPersonAtSiteTemp inspObject : readValues1) {
						inspObject.setInspectionReport(inspectionReport);
						inspObject.setUpdateBy(currentUsername);
						inspObject.setUpdateTimestamp(updateTimestamp);
						inspObject.setRowUpdateBy(currentUsername);
						inspObject.setActive(true);
						Response response = serviceInspectionReport.createInspPersonInfoTemp(inspObject);
					}
				} catch (JsonParseException e) {
					logger.debug("Exception readvalue 1 " + e.getMessage());
					e.printStackTrace();
				} catch (JsonMappingException e) {
					logger.debug("Exception readvalue 2 " + e.getMessage());
					e.printStackTrace();
				} catch (IOException e) {
					logger.debug("Exception readvalue 3 " + e.getMessage());
					e.printStackTrace();
				}
			} // if checking null

			TypeReference<Collection<InspectionReport_docs>> mapType = new TypeReference<Collection<InspectionReport_docs>>() {			};
			if (!files.equals(null) && !listofDocName.equals("null")) {
				List<InspectionReport_docs> inspReportDocList = new ArrayList<InspectionReport_docs>();
				MultipartFile file;
				try {
					Collection<InspectionReport_docs> readValues = new ObjectMapper().readValue(listofDocName, mapType);
					int i = 0;
					for (InspectionReport_docs inspDocObject : readValues) {
						for (; i < files.length;) {
							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer("Inspection Report",
										Math.toIntExact(inspRprId), Integer.toString(inspDocObject.getInspDocTypeId()),
										file);
								if (response.isStatus()) {
									InspectionReport_docs inspRptDocs = new InspectionReport_docs();
									inspRptDocs.setInspRptDocName(inspDocObject.getInspRptDocName());
									inspRptDocs.setInspDocTypeId(inspDocObject.getInspDocTypeId());
									inspRptDocs.setRowUpdateBy(currentUsername);
									inspRptDocs.setUpdateBy(currentUsername);
									inspRptDocs.setDocLink(response.getError());
									inspRptDocs.setUpdateTimestamp(updateTimestamp);
									inspReportDocList.add(inspRptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop InspDoc obj ends
				} // try
				catch (JsonParseException e) {
					logger.debug("Exception readvalue 1 " + e.getMessage());
					e.printStackTrace();
				} catch (JsonMappingException e) {
					logger.debug("Exception readvalue 2 " + e.getMessage());
					e.printStackTrace();
				} catch (IOException e) {
					logger.debug("Exception readvalue 3 " + e.getMessage());
					e.printStackTrace();
				}
				Response responseInspRptDocs = serviceInspectionReport.createInspRptDocs(inspReportDocList);
			}

			if (inspectionReport.isCreatedBySurvey()) {
				int result = serviceBreach.updateSurveyObservation(
						inspectionReport.getSurveyRptObservation().getSurveyRptObservationId(), 2);
			}
			Inspection_Report inspObject = serviceInspectionReport.getInspectionReport(inspRprId);
			if (inspObject != null) {
				Response emailresponse = mailer.notifyAuthorisedPerson(inspObject.getAdminUser().getEmail(),
						inspObject.getAdminUser().getName(), "Inspection Report",
						inspObject.getInspection_Date().toString(), inspObject.getStatus(),null);
			}
		} // if insp
		else {
		}
		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspectionReport.getInspection_Rpt_Id();
	}

	@Secured(Permissions.ROLE_EDIT_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.MODIFY_INSPECTION_REPORT_TEMP, method = RequestMethod.POST)
	public String modifyInspectionReportTemp(@RequestParam("inspection_Rpt_Id") Long inspRpt_Id,
			HttpServletRequest request, Model model) {
		logger.debug("In modify inspection report " + inspRpt_Id);

		Inspection_ReportTemp inspectionRptObject = serviceInspectionReport.getInspectionReportSubTableTemp(inspRpt_Id);

		if (inspectionRptObject.isCreatedBySurvey() == true) {
			model.addAttribute("markedbysurvey", true);
		} else if (inspectionRptObject.isCreatedBySurvey() == false) {
			model.addAttribute("markedbysurvey", false);
		}

		model.addAttribute("update", true);
		Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AdminUser adminUser = (AdminUser) auth;
		model.addAttribute("loggedInUserId", adminUser.getId());
		Letout letout = serviceLetout.getLetout(inspectionRptObject.getLetout().getLetout_id());
		model.addAttribute("letoutObject", letout);

		List<BreachSubType> breachSubTypeListObj = serviceBreach.getBreachSubTypeList();
		model.addAttribute("breachSubTypeListObj", breachSubTypeListObj);

		List<Division> divisionListObj = serviceDivision.getDivisionList();
		model.addAttribute("divisionListObj", divisionListObj);

		int unitId = inspectionRptObject.getLetout().getPlot().getEstate().getUnit().getUnit_id();
		int divId = inspectionRptObject.getLetout().getPlot().getEstate().getUnit().getDivision().getDivision_id();
		List<AdminUser> adminUserHONOList = adminUserBD.getNOHODUsersByMapping(unitId, divId);
		model.addAttribute("adminUsersListHONO", adminUserHONOList);

		List<AdminUser> adminUserListNO = adminUserBD.getNOUsersByMapping(unitId);
		model.addAttribute("adminUsersList", adminUserListNO);

		// get insp rpt type list
		List<InspectionRptType> inspRptTypeList = serviceInspectionReport.getInspRptType();
		model.addAttribute("inspTypeListObj", inspRptTypeList);

		List<InspectionRptConstrType> inspConstrType = serviceInspectionReport.getConstrType();
		model.addAttribute("constrType", inspConstrType);

		model.addAttribute("inspectionRptObject", inspectionRptObject);
		model.addAttribute("inspRptDocs", inspectionRptObject.getInspreportDocs());
		model.addAttribute("inspRptRemark", inspectionRptObject.getInspreportRemarks());
		model.addAttribute("listOfPersonInformation", inspectionRptObject.getInspPersonAtSite());

		InspectionRptSubletTemp inspSublet = new InspectionRptSubletTemp();
		InspectionRptAssignmentTemp inspAssignment = new InspectionRptAssignmentTemp();
		InspectionRptChangeOfUseTemp inspChangeOfUse = new InspectionRptChangeOfUseTemp();
		InspectionRptACUnitsTemp inspACUnits = new InspectionRptACUnitsTemp();
		InspectionRptMobileTowerTemp inspMobileTower = new InspectionRptMobileTowerTemp();
		InspectionRptEncroachmentTemp inspEncroachment = new InspectionRptEncroachmentTemp();
		InspectionRptConstructionTemp inspConstruction = new InspectionRptConstructionTemp();
		InspectionRptMortagePermissionTemp inspMortagePermission = new InspectionRptMortagePermissionTemp();

		model.addAttribute("inspectionreportsublet", inspSublet);
		model.addAttribute("inspectionreportassignment", inspAssignment);
		model.addAttribute("inspectionreportchangeofuse", inspChangeOfUse);
		model.addAttribute("inspectionreportacunit", inspACUnits);
		model.addAttribute("inspectionreportmobtower", inspMobileTower);
		model.addAttribute("inspectionreportencroachment", inspEncroachment);
		model.addAttribute("inspectionreportconstruction", inspConstruction);
		model.addAttribute("inspectionreportmortage", inspMortagePermission);
		model.addAttribute("inspSubletList", inspectionRptObject.getInspreportSublet());
		model.addAttribute("inspRptAssign", inspectionRptObject.getInspreportAssignment());
		model.addAttribute("inspRptCOU", inspectionRptObject.getInspreportCOU());
		model.addAttribute("inspRptACUnits", inspectionRptObject.getInspreportACUnit());
		model.addAttribute("inspRptMobTower", inspectionRptObject.getInspreportMobTower());
		model.addAttribute("inspRptEncrment", inspectionRptObject.getInspreportEncr());
		model.addAttribute("inspRptConstr", inspectionRptObject.getInspreportConstr());
		model.addAttribute("inspRptMortage", inspectionRptObject.getInspreportMortageMgmt());
		List<InspectionRptEncroachmentType> encTypeList = serviceBreach.getEncTypeList();
		model.addAttribute("encTypeList", encTypeList);
		// for encroachment
		List<InspectionRptConstrType> constrTypeList = serviceInspectionReport.getConstrType();
		model.addAttribute("constrTypeList", constrTypeList);

		List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
		model.addAttribute("docTypeList", docTypeList);

		return EomsUITiles.INSPECTION_REPORT_TEMP.getTile();

	}

	@Secured(Permissions.ROLE_ADD_INSP_RPT)
	@RequestMapping(value = { UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_REPORT }, method = RequestMethod.GET)
	public String loadInspectionForm(HttpServletRequest request, Model model,
			@ModelAttribute PropertyDataCombined propInspDet) {
		logger.info("Loading Inspection Form ");


		String currentUsername = currentUserName(request.getUserPrincipal());

		List<Division> divisionListObj = serviceDivision.getDivisionList();
		model.addAttribute("divisionListObj", divisionListObj);
		//logger.info("divisionListObj :" + divisionListObj.toString());

		List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
		model.addAttribute("docTypeList", docTypeList);

		List<InspectionRptType> inspRptTypeList = serviceInspectionReport.getInspRptType();
		model.addAttribute("inspTypeListObj", inspRptTypeList);
	
			System.out.println("Inside Inspection Obj Null");
			model.addAttribute("propInspDet", propInspDet);
			InspectionRptPersonAtSite personObject = new InspectionRptPersonAtSite();
			model.addAttribute("personObject", personObject);
			model.addAttribute("update", false);
			 model.addAttribute("isAnyTabSaved", false);
			 model.addAttribute("beforeSave", true);
		
		List<InspectionRptEncroachmentType> encTypeList = serviceBreach.getEncTypeList();
		model.addAttribute("encTypeList", encTypeList);

		List<InspectionRptConstrType> constrTypeList = serviceInspectionReport.getConstrType();
		model.addAttribute("constrTypeList", constrTypeList);

		List<InspectionRptRepairType> repairTypeList = serviceInspectionReport.getRepairType();
		model.addAttribute("repairTypeList", repairTypeList);
		
		List<InspectionRptPersonAtSite> pfasList = serviceTenant.getPFASList();
		model.addAttribute("pfasList", pfasList);
		System.out.println("pfasList list is : "+pfasList.size()+" "+pfasList.toString());
		
		model.addAttribute("isTab1InspSubmitted",false);
		
		List<String> tenancyList = cashuserService.getAllTenancyID();
		model.addAttribute("tenancyList", tenancyList);
		logger.info("in LOAD_INSPECTION_REPORT");

		return EomsUITiles.INSPECTION_REPORT.getTile();
	}

	@Secured(Permissions.ROLE_LIST_INSP_RPT)
	@RequestMapping(value = { UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_REPORT_LIST }, method = {
			RequestMethod.GET, RequestMethod.POST })
	public String loadListOfInspection(HttpServletRequest request, Model model) {
		logger.info("Loading List Of Inspection Report Form ");
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GET_INSPECTION_LIST, method = RequestMethod.GET)
	public String getInspectionList(@RequestParam(value = "unitId") int unit_id,
			@RequestParam(value = "estateId") int estate_id, @RequestParam(value = "plotId") int plot_id,
			@RequestParam(value = "reportDate") @DateTimeFormat(iso = ISO.DATE) java.util.Date expectedReportDate,
			@RequestParam(value = "letoutId") int letoutId, @RequestParam(value = "isAll") boolean isAll, Model model,
			HttpServletRequest request, HttpServletResponse response, RedirectAttributes redirectAttributes,
			HttpSession session) throws Exception {
		logger.debug("Inside Main controller");
		System.out.println("Inside Main controller");
		java.sql.Date expectedReportsqlDate;
		if (expectedReportDate != null) {
			expectedReportsqlDate = new java.sql.Date(expectedReportDate.getTime());
		} else {
			expectedReportsqlDate = null;
		}
		logger.debug("getInspectionList Filter Id " + unit_id + " " + estate_id + " " + plot_id + " " + isAll + " "
				+ letoutId + " " + expectedReportsqlDate);

		List<Inspection_Report> inspRptListObj = new ArrayList<Inspection_Report>();
		if (isAll) {
			List<Inspection_Report> allInspRptListObj = serviceInspectionReport.getInspRptList();
			model.addAttribute("inspRptListObj", allInspRptListObj);
		} else {
			List<Object[]> inspListObject = serviceInspectionReport.getInspListBasedOnFilter(unit_id, estate_id,
					plot_id, letoutId, expectedReportsqlDate);
			if (inspListObject.size() != 0) {
				for (Object[] inspObj : inspListObject) {
					BigInteger res1 = (BigInteger) inspObj[0];//rpt_id
					Date res2 = (Date) inspObj[3];//date
					String updateBy = (String) inspObj[4];//update by
					String res3 = (String) inspObj[5];//status
					Boolean res4 = (boolean) inspObj[6];//verified by
					String letoutName = (String) inspObj[2];//letoutname
					String customerCode = (String) inspObj[1];//
					int adminId = 0;
					try {
						adminId = (int) inspObj[7];//
						logger.debug("admin ID" + adminId);
					} catch (Exception e) {
					}
					Letout letout = new Letout();
					letout.setLetout_name(letoutName);
					AdminUser admin = new AdminUser();
					admin.setId(adminId);

					AdminUser InspectionAdminUser = serviceInspectionReport.getAdminById(adminId);
					Inspection_Report inspRpt = new Inspection_Report();
					inspRpt.setInspection_Rpt_Id(res1.longValue());
					inspRpt.setInspection_Date(res2);
					inspRpt.setStatus(res3);
					inspRpt.setIs_verified(res4);
					inspRpt.setLetout(letout);
					inspRpt.setAdminUser(InspectionAdminUser);
					inspRpt.setUpdateBy(updateBy);
					inspRpt.setCustomerCode(customerCode);
					inspRptListObj.add(inspRpt);

				} // for loop
				String uname = "";
				String ename = "";
				String pname = "";
				String lname = "";
				for (Inspection_Report inspRpt : inspRptListObj) {
					lname = inspRpt.getLetout().getLetout_name();
					break;
				}
				String finalLabel = "List of inspection report for ";
				if (letoutId != 0) {
					logger.info("LetoutId Present");
					finalLabel = finalLabel + "Letout " + lname + " ";
				}
				if (expectedReportsqlDate != null) {
					finalLabel = finalLabel + " on date " + expectedReportsqlDate;
					logger.info("Final Label with date = " + finalLabel);
				}
				logger.info("Final label = " + finalLabel);
				model.addAttribute("finalLabel", finalLabel);
			} // if
				// redirectAttributes.addFlashAttribute("inspRptListObj",inspRptListObj.toString());
			logger.info("Getting inspection list object size " + inspRptListObj.size());
			model.addAttribute("inspRptListObj", inspRptListObj);

		}
		model.addAttribute("nolist", true);
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AdminUser adminUser = (AdminUser) auth;
		logger.info("Get logged in user Id  " + adminUser.getId());
		model.addAttribute("loggedInUserId", adminUser.getId());
		return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();

	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.CREATE_INSP_RPT_SUBLET, method = RequestMethod.POST)
	public String createSublet(@ModelAttribute("inspectionreportsublet") InspectionRptSublet inspRptSublet,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			@RequestParam("unit_id") String unit_id, HttpServletRequest request, Model model) {
		logger.debug("In create sublet with object " + inspRptSublet.toString());
		System.out.println("In create sublet with object " + inspRptSublet.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
				+ inspRptSublet.getRemarks() + "<br>";
		inspRptSublet.setRemarks(prepareRemark);
		inspRptSublet.setUpdateBy(currentUsername);
		inspRptSublet.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertInspSublet(inspRptSublet);
		logger.debug("After InspectionRptSublet object insert " + id);
		inspRptSublet.setInspRptSubletId(id);
		if (id != null) {

			System.out.println("currentUsername" + currentUsername);
			System.out.println("In create sublet with object " + inspRptSublet.toString());
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);
			model.addAttribute("unit_id", unit_id);
			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);

			if (!files.equals(null)) {
				List<Object> docList = new ArrayList<Object>();
				MultipartFile file;
				int i = 0;
				if (listofDocName.size() != 0) {

					for (String docName : listofDocName) {
						logger.debug(i + " Doc Name " + docName);
						// save the documents in database
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer("Inspection Report Sublet",
										Math.toIntExact(id), "1", file);
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionRptSubletDocs rptDocs = new InspectionRptSubletDocs();
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									rptDocs.setInspReportSublet(inspRptSublet);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									docList.add(rptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop docName ends
				} // if list not null check
				Response responseInspRptDocs = serviceInspectionReport.createInspRptSubtableDocs(docList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
			}

		}

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptSublet.getInspectionReport().getInspection_Rpt_Id();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.CREATE_INSP_BREACH_REPORT, method = RequestMethod.POST)
	public String createBreachReportByInspection(@RequestParam("valueId") Long valueId,
			@RequestParam("inspectionId") Long inspId, @RequestParam("subtableName") String subtableName,
			HttpServletRequest request, Model model) {
		logger.debug("In create breach report from insp " + valueId + "  " + inspId + "  " + subtableName);
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		Inspection_Report inspRpt = serviceInspectionReport.getInspectionReport(inspId);
		Letout letout = new Letout();
		letout.setLetout_id(inspRpt.getLetout().getLetout_id());
		List<BreachType> breachTypeListObj = serviceBreach.getBreachTypeList();
		// create breach report according to subtables
		int breachRptId = 0;
		if (subtableName.equals("sublet")) {
			logger.debug("In sublet subtable ");
			InspectionRptSublet sublet = serviceInspectionReport.getSubletObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(sublet.getFromDate());
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("7");
			breach.setBreachSubType(breachSubType);
			breach.setBreachStatusId("1");
			breach.setSubtableName("sublet");
			breach.setSubtableId(sublet.getInspRptSubletId());
			BigDecimal affectedArea = sublet.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);
			breach.setRowUpdateBy(currentUsername);
			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("assignment")) {
			InspectionRptAssignment assignment = serviceInspectionReport.getAssignmentObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(inspRpt.getInspection_Date());// assignment from date is not there So put insp
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("9");
			breach.setBreachSubType(breachSubType);
			breach.setBreachStatusId("1");
			breach.setSubtableName("assignment");
			breach.setSubtableId(assignment.getInspRptAssignmentId());
			BigDecimal affectedArea = assignment.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);
			breach.setRowUpdateBy(currentUsername);
			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("changeuser")) {
			InspectionRptChangeOfUse cou = serviceInspectionReport.getCOUObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(inspRpt.getInspection_Date());
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("6");
			breach.setBreachSubType(breachSubType);
			breach.setBreachStatusId("1");
			breach.setSubtableName("changeuser");
			breach.setSubtableId(cou.getInspRptChangeOfUseId());

			BigDecimal affectedArea = cou.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);
			breach.setRowUpdateBy(currentUsername);
			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("acunits")) {
			InspectionRptACUnits acu = serviceInspectionReport.getACUObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(inspRpt.getInspection_Date());
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("13");
			breach.setBreachSubType(breachSubType);
			breach.setBreachStatusId("1");
			breach.setSubtableName("acunits");
			breach.setSubtableId(acu.getInspRptACUnitId());
			BigDecimal affectedArea = acu.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);
			breach.setRowUpdateBy(currentUsername);
			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("mobiletower")) {
			InspectionRptMobileTower mobileTower = serviceInspectionReport.getMobileTowerObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(inspRpt.getInspection_Date());
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("12");
			breach.setBreachSubType(breachSubType);
			breach.setBreachStatusId("1");
			breach.setSubtableName("mobiletower");
			breach.setSubtableId(mobileTower.getInspRptMobTowerId());
			breach.setRowUpdateBy(currentUsername);
			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("encrment")) {
			InspectionRptEncroachment encroachment = serviceInspectionReport.getEncroachmentObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(inspRpt.getInspection_Date());
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("11");
			breach.setBreachSubType(breachSubType);
			breach.setBreachStatusId("1");
			breach.setSubtableName("encrment");
			breach.setSubtableId(encroachment.getInspRptEncroachmentId());
			BigDecimal affectedArea = encroachment.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);
			breach.setRowUpdateBy(currentUsername);
			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("constr")) {
			InspectionRptConstruction construction = serviceInspectionReport.getConstructionObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			// breach.setInspRptId(construction.getInspectionReport().getInspection_Rpt_Id());
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(inspRpt.getInspection_Date());
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("4");
			breach.setBreachSubType(breachSubType);
			/* breach.setBreachSubtypeId("4"); */
			breach.setBreachStatusId("1");

			breach.setSubtableName("constr");
			breach.setSubtableId(construction.getInspRptConstrId());

			// area and major/minor i.e. type of breach
			BigDecimal affectedArea = construction.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);

			// breach.setBreachTypeId("1"); // major/minor
			breach.setRowUpdateBy(currentUsername);
			// logger.debug("breach before submit " + breach.toString());

			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("mortage")) {
			InspectionRptMortagePermission mortage = serviceInspectionReport.getMortageObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			// breach.setInspRptId(mortage.getInspectionReport().getInspection_Rpt_Id());
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(inspRpt.getInspection_Date());
			/* breach.setBreachSubtypeId("15"); */
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("15");
			breach.setBreachSubType(breachSubType);
			breach.setBreachStatusId("1");

			breach.setSubtableName("mortage");
			breach.setSubtableId(mortage.getInspRptMtrgPermissionId());

			// area and major/minor i.e. type of breach
			BigDecimal affectedArea = mortage.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);
			breach.setBreachArea(totalarea);
			// breach.setBreachTypeId("1"); // major/minor
			breach.setRowUpdateBy(currentUsername);
			// logger.debug("breach before submit " + breach.toString());

			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else {
			logger.debug("Invalid mapping name for inspection subtable.");
		}

		logger.debug("subtable breach is created. Forward to go_to_breach_report.");

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.GO_TO_BREACH_REPORT + "?valueId=" + breachRptId;
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GO_TO_BREACH_REPORT, method = RequestMethod.POST)
	public String goToBreachReport(@RequestParam("valueId") int breachId, HttpServletRequest request, Model model) {
		logger.info("In go to breach rpt breach Id GO_TO_BREACH_REPORT: " + breachId);
		if (breachId != 0) {
			// get breach object based on id and table name
			logger.info("In go to breach report " + breachId);
			BreachReport breachObject = serviceBreach.getSubtableObject(breachId);
			model.addAttribute("breachRptObject", breachObject);
			logger.info("get insp obj " + breachObject.getInspectionReport());
			List<Plot> plotListObj = servicePlot.getPlotList();
			model.addAttribute("plotListObj", plotListObj);

			// get letout list
			List<Letout> letoutListObj = serviceLetout.getLetoutList();
			model.addAttribute("letoutListObj", letoutListObj);

			List<BreachStatus> breachStatusListObj = serviceBreach.getBreachStatusList();
			model.addAttribute("breachStatusListObj", breachStatusListObj);

			List<BreachSubType> breachSubTypeListObj = serviceBreach.getBreachSubTypeList();
			model.addAttribute("breachSubTypeListObj", breachSubTypeListObj);

			List<Plot_status> plotstatusListObj = servicePlot.getPlotStatusList();
			model.addAttribute("statusListObj", plotstatusListObj);

			int unitId = breachObject.getLetout().getPlot().getEstate().getUnit().getUnit_id();
			int divId = breachObject.getLetout().getPlot().getEstate().getUnit().getDivision().getDivision_id();
			List<AdminUser> adminUserHONOList = adminUserBD.getNOHODUsersByMapping(unitId, divId);
			model.addAttribute("adminUsersListHONO", adminUserHONOList);

			List<AdminUser> adminUserListNO = adminUserBD.getNOUsersByMapping(unitId);
			model.addAttribute("adminUsersList", adminUserListNO);
			model.addAttribute("loadBreachObject", true);
		}
		return EomsUITiles.BREACHFORINSPECTION.getTile();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.UPDATE_INSP_BREACH_REPORT, method = RequestMethod.POST)
	public String updateBreachReport(@ModelAttribute("breachReport") BreachReport breachReport, HttpSession session,
			HttpServletRequest request, Model model) {
		logger.debug("In update breach report with object " + breachReport.toString());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String currentUsername = currentUserName(request.getUserPrincipal());

		BreachReport breachObject = serviceBreach.getBreachReport(breachReport.getBreachRptId());
		breachObject.setBreachEndStatus(breachReport.isBreachEndStatus());
		// breachObject.setBreachEndDate(breachReport.getBreachEndDate());
		breachObject.setBreachStatusId(breachReport.getBreachStatusId());
		breachObject.setBreachDesc(breachReport.getBreachDesc());
		breachObject.setBreachReportDate(breachReport.getBreachReportDate());

		AdminUser adminUser = new AdminUser();
		adminUser.setId(breachReport.getAdminUser().getId());
		breachObject.setAdminUser(adminUser);

		breachObject.setUpdateBy(currentUsername);
		breachObject.setUpdateTimestamp(updateTimestamp);
		breachObject.setRowUpdateBy(currentUsername);
		logger.debug("Brch end date validation " + breachReport.getBreachEndDate());

		if (breachReport.getBreachEndDate() != null) {
			logger.debug("Breach end date not equal to null");
			breachObject.setBreachEndDate(breachReport.getBreachEndDate());
		}

		String prepareRemark;
		if (breachObject.getBreachDesc() == null) {
			prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
					+ breachReport.getBreachDesc() + "<br>";
		} else {
			prepareRemark = breachObject.getBreachDesc() + " <br> Date: " + updateTimestamp + " User: "
					+ currentUsername + " <br>Remark: " + breachReport.getBreachDesc() + "<br>";
		}

		breachObject.setBreachDesc(prepareRemark);

		Response updatebreachresponse = serviceBreach.updateBreachReport(breachObject);
		logger.debug("In updateBreachReport modify record  " + updatebreachresponse.isStatus());

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.VIEW_BREACH_REPORT + "?breachRptId="
				+ breachObject.getBreachRptId();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.CREATE_INSP_RPT_ASSIGNMENT, method = RequestMethod.POST)
	public String createAssignment(
			@ModelAttribute("inspectionreportassignment") InspectionRptAssignment inspRptAssignment,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			@RequestParam("unit_id") String unit_id, HttpServletRequest request, Model model) {
		logger.debug("In create assignment with object " + inspRptAssignment.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
				+ inspRptAssignment.getRemarks() + "<br>";
		inspRptAssignment.setRemarks(prepareRemark);
		inspRptAssignment.setUpdateBy(currentUsername);
		inspRptAssignment.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertInspAssignment(inspRptAssignment);
		logger.debug("After InspectionRptAssignment object insert " + id);
		inspRptAssignment.setInspRptAssignmentId(id);
		if (id != null) {

			System.out.println("currentUsername" + currentUsername);
			System.out.println("In create inspRptAssignment with object " + inspRptAssignment.toString());
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);
			model.addAttribute("unit_id", unit_id);

			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
			logger.debug("file length " + files.length);
			if (!files.equals(null)) {
				List<Object> docList = new ArrayList<Object>();
				MultipartFile file;
				int i = 0;
				if (listofDocName.size() != 0) {

					for (String docName : listofDocName) {
						logger.debug(i + " Doc Name " + docName);
						// save the documents in database
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer(
										"Inspection Report Assignment", Math.toIntExact(id), "1", file);

								if (response.isStatus()) {
									InspectionRptAssignmentDocs rptDocs = new InspectionRptAssignmentDocs();
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									rptDocs.setInspReportAssignment(inspRptAssignment);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									docList.add(rptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop docName ends
				} // if list not null check
				Response responseInspRptDocs = serviceInspectionReport.createInspRptSubtableDocs(docList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
			}
		}

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptAssignment.getInspectionReport().getInspection_Rpt_Id();
	}

	private BigDecimal calculateAreaPercentage(BigDecimal affectedArea, BigDecimal plotArea) {
		logger.debug("affectedArea " + affectedArea + " plotArea " + plotArea);
		if (affectedArea == null) {
			affectedArea = BigDecimal.ZERO;
		}
		logger.debug("affected area 2 " + affectedArea);
		BigDecimal multiplier = new BigDecimal("100");
		logger.debug("multiplier values " + multiplier);
		BigDecimal muliplierans = affectedArea.multiply(multiplier);// (affectedArea/plotArea)*100;

		logger.debug("total area  values " + muliplierans);
		BigDecimal totalarea = muliplierans.divide(plotArea, 2, RoundingMode.HALF_UP);
		logger.debug("area major minor  = " + totalarea);
		return totalarea;
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.CREATE_INSP_RPT_CHANGE_OF_USE, method = RequestMethod.POST)
	public String createChangeOfUse(@ModelAttribute("inspectionreportchangeofuse") InspectionRptChangeOfUse inspRptCOU,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			@RequestParam("unit_id") String unit_id, HttpServletRequest request, Model model) {
		logger.debug("In create change of use with object " + inspRptCOU.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		System.out.println(unit_id);
		String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
				+ inspRptCOU.getRemarks() + "<br>";
		inspRptCOU.setRemarks(prepareRemark);
		inspRptCOU.setUpdateBy(currentUsername);
		inspRptCOU.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertInspChangeOfUse(inspRptCOU);
		logger.debug("After InspectionRptChangeOfUse object insert " + id);
		inspRptCOU.setInspRptChangeOfUseId(id);
		if (id != null) {

			System.out.println("currentUsername" + currentUsername);
			System.out.println("In create inspRptCOU with object " + inspRptCOU.toString());
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);
			model.addAttribute("unit_id", unit_id);

			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
			logger.debug("file length " + files.length);
			if (!files.equals(null)) {
				List<Object> docList = new ArrayList<Object>();
				MultipartFile file;
				int i = 0;
				if (listofDocName.size() != 0) {

					for (String docName : listofDocName) {
						logger.debug(i + " Doc Name " + docName);
						// save the documents in database
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer("Inspection Report COU",
										Math.toIntExact(id), "1", file);
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionRptChangeOfUseDocs rptDocs = new InspectionRptChangeOfUseDocs();
									// file = files[i];
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									rptDocs.setInspReportChangeOfUse(inspRptCOU);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									docList.add(rptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop docName ends
				} // if list not null check
				Response responseInspRptDocs = serviceInspectionReport.createInspRptSubtableDocs(docList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
			}

		}

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptCOU.getInspectionReport().getInspection_Rpt_Id();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.CREATE_INSP_RPT_AC_UNIT, method = RequestMethod.POST)
	public String createAcUnits(@ModelAttribute("inspectionreportacunit") InspectionRptACUnits inspRptACUnits,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			@RequestParam("unit_id") String unit_id, HttpServletRequest request, Model model) {
		logger.debug("In create ac units with object " + inspRptACUnits.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
				+ inspRptACUnits.getRemarks() + "<br>";
		inspRptACUnits.setRemarks(prepareRemark);
		inspRptACUnits.setUpdateBy(currentUsername);
		inspRptACUnits.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertInspACUnits(inspRptACUnits);
		logger.debug("After InspectionRptACUnits object insert " + id);
		inspRptACUnits.setInspRptACUnitId(id);
		if (id != null) {

			System.out.println("currentUsername" + currentUsername);
			System.out.println("In create inspRptACUnits with object " + inspRptACUnits.toString());
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);
			model.addAttribute("unit_id", unit_id);

			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
//				System.out.println(adminUserForHO.toString()+" this is adminUserForHO");
//				System.out.println("This is adminUserForHo object --->"+adminUserForHO);

			logger.debug("file length " + files.length);
			if (!files.equals(null)) {
				List<Object> docList = new ArrayList<Object>();
				MultipartFile file;
				int i = 0;
				if (listofDocName.size() != 0) {

					for (String docName : listofDocName) {
						logger.debug(i + " Doc Name " + docName);
						// save the documents in database
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer("Inspection Report AC Unit",
										Math.toIntExact(id), "1", file);
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionRptACUnitsDocs rptDocs = new InspectionRptACUnitsDocs();
									// file = files[i];
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									// System.out.println("File submitted "+i+" "+file.getName()+"
									// "+file.getOriginalFilename());
									rptDocs.setInspectionRptACUnits(inspRptACUnits);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									docList.add(rptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop docName ends
				} // if list not null check
				Response responseInspRptDocs = serviceInspectionReport.createInspRptSubtableDocs(docList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
			}

		}

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptACUnits.getInspectionReport().getInspection_Rpt_Id();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.CREATE_INSP_RPT_UN_REPAIR, method = RequestMethod.POST)
	public String createUnRepair(@ModelAttribute("inspectionreportunrepair") InspRepairs inspRptUnRepair,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			@RequestParam("unit_id") String unit_id, HttpServletRequest request, Model model) {

		logger.debug("In create unauthorized repair with object " + inspRptUnRepair.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
				+ inspRptUnRepair.getRemarks() + "<br>";
		inspRptUnRepair.setRemarks(prepareRemark);
		inspRptUnRepair.setUpdateBy(currentUsername);
		inspRptUnRepair.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertUnRepairs(inspRptUnRepair);

		logger.debug("After unauthorizedrepair insert " + id);
		inspRptUnRepair.setInsprepairsid(id);
		if (id != null) {

			System.out.println("currentUsername" + currentUsername);
			System.out.println("In create inspRptACUnits with object " + inspRptUnRepair.toString());
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);
			model.addAttribute("unit_id", unit_id);

			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);

			logger.debug("file length " + files.length);
			if (!files.equals(null)) {
				List<Object> docList = new ArrayList<Object>();
				MultipartFile file;
				int i = 0;
				if (listofDocName.size() != 0) {

					for (String docName : listofDocName) {
						logger.debug(i + " Doc Name " + docName);
						// save the documents in database
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer(
										"Inspection Report Unauthorized Repair", Math.toIntExact(id), "1", file);
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionRptRepairsDocs rptDocs = new InspectionRptRepairsDocs();
									// file = files[i];
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									rptDocs.setInsprepairs(inspRptUnRepair);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									docList.add(rptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop docName ends
				} // if list not null check
				Response responseInspRptDocs = serviceInspectionReport.createInspRptSubtableDocs(docList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
			}

		}

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptUnRepair.getInspectionReport().getInspection_Rpt_Id();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.CREATE_INSP_RPT_NON_SUBMISSION, method = RequestMethod.POST)
	public String createUnRepair(
			@ModelAttribute("inspectionreportnonsubmission") InspectionRptNonSubmission inspRptnonsubmission,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			@RequestParam("unit_id") String unit_id, HttpServletRequest request, Model model) {

		logger.debug("In create non submission with object " + inspRptnonsubmission.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
				+ inspRptnonsubmission.getRemarks() + "<br>";
		inspRptnonsubmission.setRemarks(prepareRemark);
		inspRptnonsubmission.setUpdateBy(currentUsername);
		inspRptnonsubmission.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertNonSubmission(inspRptnonsubmission);

		logger.debug("After non submission insert " + id);
		inspRptnonsubmission.setInspsubmissionid(id);
		if (id != null) {

			System.out.println("currentUsername" + currentUsername);
			System.out.println("In create inspRptACUnits with object " + inspRptnonsubmission.toString());
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);
			model.addAttribute("unit_id", unit_id);

			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);

			logger.debug("file length " + files.length);
			if (!files.equals(null)) {
				List<Object> docList = new ArrayList<Object>();
				MultipartFile file;
				int i = 0;
				if (listofDocName.size() != 0) {

					for (String docName : listofDocName) {
						logger.debug(i + " Doc Name " + docName);
						// save the documents in database
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer(
										"Inspection Report non submission", Math.toIntExact(id), "1", file);
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionRptNonSubmissionDocs rptDocs = new InspectionRptNonSubmissionDocs();
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									rptDocs.setInspectionrptnonsubmission(inspRptnonsubmission);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									docList.add(rptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop docName ends
				} // if list not null check
				Response responseInspRptDocs = serviceInspectionReport.createInspRptSubtableDocs(docList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
			}
		}
		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptnonsubmission.getInspectionReport().getInspection_Rpt_Id();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.CREATE_INSP_RPT_MOBILE_TOWER, method = RequestMethod.POST)
	public String createMobileTower(
			@ModelAttribute("inspectionreportmobtower") InspectionRptMobileTower inspRptMobileTowerData,
			@RequestParam("file") MultipartFile[] files, @RequestParam("unit_id") String unit_id,
			@RequestParam("listofDocName") List<String> listofDocName, HttpServletRequest request, Model model) {
		logger.debug("In create mob tower data with object " + inspRptMobileTowerData.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
				+ inspRptMobileTowerData.getRemarks() + "<br>";
		inspRptMobileTowerData.setRemarks(prepareRemark);
		inspRptMobileTowerData.setUpdateBy(currentUsername);
		inspRptMobileTowerData.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertInspMobTower(inspRptMobileTowerData);
		logger.debug("After InspectionRptMobileTower object insert " + id);
		inspRptMobileTowerData.setInspRptMobTowerId(id);
		if (id != null) {

			System.out.println("currentUsername" + currentUsername);
			System.out.println("In create inspRptMobileTowerData with object " + inspRptMobileTowerData.toString());
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);
			model.addAttribute("unit_id", unit_id);

			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);

			logger.debug("file length " + files.length);
			if (!files.equals(null)) {
				List<Object> docList = new ArrayList<Object>();
				MultipartFile file;
				int i = 0;
				if (listofDocName.size() != 0) {

					for (String docName : listofDocName) {
						logger.debug(i + " Doc Name " + docName);
						// save the documents in database
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer(
										"Inspection Report Mobile Tower", Math.toIntExact(id), "1", file);
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionRptMobileTowerDocs rptDocs = new InspectionRptMobileTowerDocs();
									// file = files[i];
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									rptDocs.setInspectionRptMobileTower(inspRptMobileTowerData);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									docList.add(rptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop docName ends
				} // if list not null check
				Response responseInspRptDocs = serviceInspectionReport.createInspRptSubtableDocs(docList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
			}

		}

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptMobileTowerData.getInspectionReport().getInspection_Rpt_Id();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.CREATE_INSP_RPT_ENCROACHMENT, method = RequestMethod.POST)
	public String createEncroachment(
			@ModelAttribute("inspectionreportencroachment") InspectionRptEncroachment inspRptEncrment,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			@RequestParam("unit_id") String unit_id, HttpServletRequest request, Model model) {
		logger.debug("In create encrment data with object " + inspRptEncrment.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
				+ inspRptEncrment.getRemarks() + "<br>";
		inspRptEncrment.setRemarks(prepareRemark);
		inspRptEncrment.setUpdateBy(currentUsername);
		inspRptEncrment.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertInspEncroachment(inspRptEncrment);
		logger.debug("After InspectionRptEncroachment object insert " + id);
		inspRptEncrment.setInspRptEncroachmentId(id);
		if (id != null) {

			System.out.println("currentUsername" + currentUsername);
			System.out.println("In create inspRptEncrment with object " + inspRptEncrment.toString());
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);
			model.addAttribute("unit_id", unit_id);

			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);

			logger.debug("file length " + files.length);
			if (!files.equals(null)) {
				List<Object> docList = new ArrayList<Object>();
				MultipartFile file;
				int i = 0;
				if (listofDocName.size() != 0) {

					for (String docName : listofDocName) {
						logger.debug(i + " Doc Name " + docName);
						// save the documents in database
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer(
										"Inspection Report Encroachment", Math.toIntExact(id), "1", file);
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionRptEncroachmentDocs rptDocs = new InspectionRptEncroachmentDocs();
									// file = files[i];
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									rptDocs.setInspectionRptEncroachment(inspRptEncrment);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									docList.add(rptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop docName ends
				} // if list not null check
				Response responseInspRptDocs = serviceInspectionReport.createInspRptSubtableDocs(docList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
			}
		}

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptEncrment.getInspectionReport().getInspection_Rpt_Id();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.CREATE_INSP_RPT_CONSTRUCTION, method = RequestMethod.POST)
	public String createUnauthConstruction(
			@ModelAttribute("inspectionreportconstruction") InspectionRptConstruction inspRptConstr,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			@RequestParam("unit_id") String unit_id, HttpServletRequest request, Model model) {
		logger.debug("In create constr data with object " + inspRptConstr.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
				+ inspRptConstr.getRemarks() + "<br>";
		inspRptConstr.setRemarks(prepareRemark);
		inspRptConstr.setUpdateBy(currentUsername);
		inspRptConstr.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertInspConstruction(inspRptConstr);
		logger.debug("After InspectionRptConstruction object insert " + id);

		inspRptConstr.setInspRptConstrId(id);
		if (id != null) {

			System.out.println("currentUsername" + currentUsername);
			System.out.println("In create inspRptConstr with object " + inspRptConstr.toString());
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			model.addAttribute("unit_id", unit_id);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);

			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);

			logger.debug("file length " + files.length);
			if (!files.equals(null)) {
				List<Object> docList = new ArrayList<Object>();
				MultipartFile file;
				int i = 0;
				if (listofDocName.size() != 0) {

					for (String docName : listofDocName) {
						logger.debug(i + " Doc Name " + docName);
						// save the documents in database
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer(
										"Inspection Report Construction", Math.toIntExact(id), "1", file);
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionRptConstructionDocs rptDocs = new InspectionRptConstructionDocs();
									// file = files[i];
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									rptDocs.setInspectionRptConstruction(inspRptConstr);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									docList.add(rptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop docName ends
				} // if list not null check
				Response responseInspRptDocs = serviceInspectionReport.createInspRptSubtableDocs(docList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
			}
		}

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptConstr.getInspectionReport().getInspection_Rpt_Id();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.CREATE_INSP_RPT_MORTAGE, method = RequestMethod.POST)
	public String createMortageWithoutPermission(
			@ModelAttribute("inspectionreportmortage") InspectionRptMortagePermission inspRptMortage,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			@RequestParam("unit_id") String unit_id, HttpServletRequest request, Model model) {
		logger.debug("In create mortage data with object " + inspRptMortage.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		inspRptMortage.setUpdateBy(currentUsername);
		inspRptMortage.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertInspMortage(inspRptMortage);
		logger.debug("After InspectionRptMortagePermission object insert " + id);

		inspRptMortage.setInspRptMtrgPermissionId(id);
		if (id != null) {

			System.out.println("currentUsername" + currentUsername);
			System.out.println("In create inspRptMortage with object " + inspRptMortage.toString());
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);
			model.addAttribute("unit_id", unit_id);

			model.addAttribute("unit_id", unit_id);
			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);

			logger.debug("file length " + files.length);
			if (!files.equals(null)) {
				List<Object> docList = new ArrayList<Object>();
				MultipartFile file;
				int i = 0;
				if (listofDocName.size() != 0) {

					for (String docName : listofDocName) {
						logger.debug(i + " Doc Name " + docName);
						// save the documents in database
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer("Inspection Report Mortage",
										Math.toIntExact(id), "1", file);
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionRptMortagePermissionDocs rptDocs = new InspectionRptMortagePermissionDocs();
									// file = files[i];
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									rptDocs.setInspMortagePermission(inspRptMortage);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									docList.add(rptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop docName ends
				} // if list not null check
				Response responseInspRptDocs = serviceInspectionReport.createInspRptSubtableDocs(docList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
			}
		}

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptMortage.getInspectionReport().getInspection_Rpt_Id();
	}

	@Secured(Permissions.ROLE_ADD_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.CREATE_INSPECTION_REPORT, method = RequestMethod.POST)
	public String createInspectionReport(@ModelAttribute("propInspDet") PropertyDataCombined propInspDet,
			@RequestParam("division_ide") String division_id,
			@RequestParam("plotIdMrtp") String plotIdMrtp,
			
			@RequestParam(value = "Remarks", required = false) String remarks, @RequestParam("tabNames") String tabName,
			
			HttpServletRequest request, Model model) throws Exception {

		Long inspRprId = (long) 0;
		System.out.println("in inspection controller"+propInspDet.getInspectionReport().getDivisionId());
		logger.info("in inspection controller"+propInspDet.getInspectionReport().getDivisionId());
		System.out.println("tab name  " + tabName);
		String currentUsername = currentUserName(request.getUserPrincipal());
		System.out.println("In create inspectionReport with object " + propInspDet.toString());
		String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
		String prepareRemark = null;
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

	
		if (!propInspDet.getInspectionReport().getIsAnyTabSaved()) {
			if (tabName.equals("tab1")) {
					model.addAttribute("markedBySurvey", propInspDet.getInspectionReport().isCreatedBySurvey());
					String userList = "";
					if (roleOfUser.equals("DO")) {
						userList = "\'NO\'";
					} else if (roleOfUser.equals("NO")) {
						userList = "\'HO\',\'DO\'";
					} else if (roleOfUser.equals("HO")) {
						userList = "\'NO\'";
					}
					System.out.println("userList" + userList);
					Boolean freshSurvey = Boolean.valueOf(propInspDet.getInspectionReport().getFreshSurvey());
					Letout letout = new Letout();
					Inspection_Report inspRptObj = new Inspection_Report();
					inspRptObj.setCustomerCode(propInspDet.getInspectionReport().getCustomerCode());
					inspRptObj.setInspection_Date(propInspDet.getInspectionReport().getInspection_Date());
					inspRptObj.setFreshSurvey(freshSurvey);
					inspRptObj.setObservation_Date(propInspDet.getInspectionReport().getObservation_Date());
					inspRptObj.setOccupantAvailable(propInspDet.getInspectionReport().getOccupantAvailable());
					inspRptObj.setTenantName(propInspDet.getInspectionReport().getTenantName());
					inspRptObj.setTenancyType(propInspDet.getInspectionReport().getTenancyType());
					inspRptObj.setVacantPlot(propInspDet.getInspectionReport().getVacantPlot());
					inspRptObj.setIsFormSubmitted(false);
					inspRptObj.setInspRptType(propInspDet.getInspectionReport().getInspRptType());
					System.out.println("insp rpt id type" + propInspDet.getInspectionReport().getInspRptType().getInspTypeId());
					
					if(propInspDet.getInspectionReport().getVacantPlot())
					{
						inspRptObj.setDivisionId(propInspDet.getInspectionReport().getDivisionId());
						inspRptObj.setUnitId(propInspDet.getInspectionReport().getUnitId());
						inspRptObj.setEstateId(propInspDet.getInspectionReport().getEstateId());
						inspRptObj.setPlotId(propInspDet.getInspectionReport().getPlotId());
						inspRptObj.setLetout(propInspDet.getInspectionReport().getLetout());
					}
					else {
						 Letout letoutDataNew=new Letout();
						 letoutDataNew.setLetout_id(propInspDet.getInspectionReport().getLetOutIdTemp());
						 
					inspRptObj.setDivisionId(propInspDet.getInspectionReport().getDivisionIdTemp());
					inspRptObj.setUnitId(propInspDet.getInspectionReport().getUnitIdTemp());
					inspRptObj.setEstateId(propInspDet.getInspectionReport().getEstateIdTemp());
					inspRptObj.setPlotId(propInspDet.getInspectionReport().getPlotIdTemp());
					inspRptObj.setLetout(letoutDataNew);
					
					}
					inspRptObj.setUpdateBy(currentUsername);
					inspRptObj.setUpdateTimestamp(updateTimestamp);
					inspRptObj.setRowUpdateBy(currentUsername);
					inspRptObj.setStatus("RG");
					inspRptObj.setIsTab1Submitted(true);
					inspRptObj.setIsTab2Submitted(false);
					inspRptObj.setIsTab3Submitted(false);
					inspRptObj.setIsTab4Submitted(false);
					inspRptObj.setIsTab5Submitted(false);
					inspRptObj.setIsTab6Submitted(false);
					inspRptObj.setIsTab7Submitted(false);
					inspRptObj.setIsTab8Submitted(false);
					inspRptObj.setIsTab9Submitted(false);
					inspRptObj.setIsTab10Submitted(false);
					inspRptObj.setIsTab11Submitted(false);
					inspRptObj.setIsTab12Submitted(false);
					inspRptObj.setIsAnyTabSaved(true);
					inspRptObj.setObservation_Date(propInspDet.getInspectionReport().getObservation_Date());
					inspRprId = serviceInspectionReport.createInspectionReport(inspRptObj);
					model.addAttribute("isAnyTabSaved", true);
					logger.debug("Response createInspectionReport " + inspRprId);
					propInspDet.getInspectionReport().setInspection_Rpt_Id(inspRprId);
					model.addAttribute("division_id", division_id);
			}
		} 
		else {
			if (tabName.equals("tab1")) {

				if (propInspDet.getInspectionReport().getIsAnyTabSaved() == false) {
					model.addAttribute("markedBySurvey", propInspDet.getInspectionReport().isCreatedBySurvey());
					String userList = "";
					if (roleOfUser.equals("DO")) {
						userList = "\'NO\'";
					} else if (roleOfUser.equals("NO")) {
						userList = "\'HO\',\'DO\'";
					} else if (roleOfUser.equals("HO")) {
						userList = "\'NO\'";
					}
					System.out.println("userList" + userList);

					Boolean freshSurvey = Boolean.valueOf(propInspDet.getInspectionReport().getFreshSurvey());

					propInspDet.getInspectionReport().setUpdateBy(currentUsername);
					propInspDet.getInspectionReport().setUpdateTimestamp(updateTimestamp);
					propInspDet.getInspectionReport().setRowUpdateBy(currentUsername);
					propInspDet.getInspectionReport().setStatus("RG");
					propInspDet.getInspectionReport().setFreshSurvey(freshSurvey);
					propInspDet.getInspectionReport().setIsTab1Submitted(true);
					propInspDet.getInspectionReport()
							.setObservation_Date(propInspDet.getInspectionReport().getObservation_Date());
					propInspDet.getInspectionReport().getInspRptType();
					logger.debug("Response createInspectionReport " + inspRprId);
					propInspDet.getInspectionReport().setInspection_Rpt_Id(inspRprId);
					model.addAttribute("division_id", division_id);
				}
			}
		}
		System.err.println("end of create insp"+inspRprId);
		logger.info("end of create insp"+inspRprId);
		 AdminUser currentUser = adminUserBD.getUserByUserName(currentUsername);
		  	Response emailresponse = mailer.notifyAuthorisedPerson(currentUser.getEmail(),
						currentUsername, "Inspection_Rpt",String.valueOf(inspRprId), "Create",null);
				logger.debug("email sendig after registration " + emailresponse);
		
		return "forward:" + UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_REPORT_MODIFY + "?inspection_Rpt_Id="
		+ inspRprId;
	}

	@Secured(Permissions.ROLE_VIEW_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.VIEW_INSPECTION_REPORT, method = RequestMethod.POST)
	public String viewInspectionReport(@RequestParam("inspIdd") Long inspRpt_Id,
			@RequestParam("forward_ide") String forward_id,
			HttpServletRequest request,
			Model model) {
		logger.debug("In view inspection report  " + inspRpt_Id);
		System.out.println("In view inspection report  " + inspRpt_Id);
		System.out.println("In forward id   " + forward_id);
		
		AdminUser adminuserData= adminUserBD.getAllData1(Integer.valueOf(forward_id))	;
		model.addAttribute("adminuserData", adminuserData);
				
		int updatedAdminId= serviceInspectionReport.updateAdminIdInspectionReport(Integer.valueOf(forward_id),inspRpt_Id);
	
		List<InspectionReport_docs> inspDocs=serviceInspectionReport.getInspDocList(inspRpt_Id);
		List<InspectionRptPersonAtSite> inspPerson=serviceInspectionReport.getInspPersonList(inspRpt_Id);
		List<InspectionRptSublet> inspSublet=serviceInspectionReport.getInspSubletList(inspRpt_Id);
		List<InspectionRptAssignment> inspAssgn=serviceInspectionReport.getInspAssgnList(inspRpt_Id);
		List<InspectionRptChangeOfUse> inspCou=serviceInspectionReport.getInspCOUList(inspRpt_Id);
		List<InspectionRptMobileTower> inspMobTower=serviceInspectionReport.getInspMobTowerList(inspRpt_Id);
		List<InspectionRptACUnits> inspAcUnit=serviceInspectionReport.getInspAcUnitList(inspRpt_Id);
		List<InspectionRptEncroachment> inspEncr=serviceInspectionReport.getInspEncrList(inspRpt_Id);
		List<InspectionRptMortagePermission> inspMort=serviceInspectionReport.getInspMortList(inspRpt_Id);
		List<InspectionRptConstruction> inspConstr=serviceInspectionReport.getInspConstrList(inspRpt_Id);
		List<InspRepairs> inspRep=serviceInspectionReport.getInspRepList(inspRpt_Id);
		
			model.addAttribute("inspRptDocs", inspDocs);
			model.addAttribute("sizeOfPersonInfo",
					serviceInspectionReport.getInspPersonAtSiteForInspection(inspRpt_Id));
			try {
			List<InspectionRptPersonAtSite> listOfPersonInformation = serviceInspectionReport
					.getPersonAtSiteForView(inspRpt_Id);
			model.addAttribute("listOfPersonInformation", inspPerson);
			if(listOfPersonInformation.size()>0)
			{
				System.err.println("list of person info  " + listOfPersonInformation.get(0).getPersonAtSite());
			}
			
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			model.addAttribute("inspRptSublet", inspSublet);
			model.addAttribute("inspRptAssign", inspAssgn);
			model.addAttribute("inspRptCOU", inspCou);
			model.addAttribute("inspRptACUnits", inspAcUnit);
			model.addAttribute("inspRptEncrment", inspEncr);
			model.addAttribute("inspRptMobTower", inspMobTower);
			model.addAttribute("inspRptConstr", inspConstr);
			model.addAttribute("inspRptMortage", inspMort);
			model.addAttribute("inspRptUnRepair",inspRep);
			Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			AdminUser adminUser = (AdminUser) auth;
			model.addAttribute("loggedInUserId", adminUser.getId());
		
		// get status details from master table
		List<Plot_status> plotstatusListObj = servicePlot.getPlotStatusList();
		model.addAttribute("statusListObj", plotstatusListObj);

		
		logger.debug("Get logged in user Id  " + adminUser.getId());
		model.addAttribute("loggedInUserId", adminUser.getId());

		
		try {
		
			Inspection_Report inspide= serviceInspectionReport.getInspectionReportDet(Long.valueOf(inspRpt_Id));
			  model.addAttribute("inspectiondate1", inspide.getInspection_Date());
			  model.addAttribute("getsurvey", inspide.getFreshSurvey());
			  model.addAttribute("isPersonAvailable", inspide.getOccupantAvailable());
			  
			  if(inspide.getStatus().equals("RG") ) {
				 String InspectStatus = "Registered";
				 model.addAttribute("InspectStatus",InspectStatus);
			  }else if (inspide.getStatus().equals("A")) {
				  String InspectStatus = "Approved";
				  model.addAttribute("InspectStatus",InspectStatus);
			  }else if(inspide.getStatus().equals("V")) {
				  String InspectStatus = "Verified";
				  model.addAttribute("InspectStatus",InspectStatus);
			  }
			  
			Unit unitdata=serviceUnit.getUnit(inspide.getUnitId());
	 		  model.addAttribute("unitdata", unitdata);
	 		

			  Plot plotdata= servicePlot.getPlot(inspide.getPlotId());
			  model.addAttribute("plotdata", plotdata);
			  
			   Estate estateData=serviceEstate.getEstate(inspide.getEstateId());
			   model.addAttribute("estateData", estateData);
			  
			  Letout letoutData= serviceLetout.getLetout(inspide.getLetout().getLetout_id());
			  model.addAttribute("letoutData", letoutData);
			  
			  Division divData=serviceDivision.getDivision(inspide.getDivisionId());
			  model.addAttribute("divData", divData);
			
		String unit_id = String.valueOf(inspide.getUnitId());
		String currentUsername = currentUserName(request.getUserPrincipal());

		String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
		//System.out.println("roleOfUser" + roleOfUser);
		String userList = "";
		if (roleOfUser.equals("DO")) {
			userList = "\'NO\'";
		} else if (roleOfUser.equals("NO")) {
			userList = "\'HO\',\'DO\'";
		} else if (roleOfUser.equals("HO")) {
			userList = "\'NO\'";
		}
		//System.out.println("userList" + userList);
		logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
		List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);

		logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
		model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		

		String resultMsg = (String) request.getAttribute("resultMsg");
		logger.debug("resultMsg " + resultMsg);
		model.addAttribute("resultMsg", resultMsg);

		List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
		model.addAttribute("docTypeList", docTypeList);
		
		int inspectionReportobj = serviceInspectionReport.updateIsTab4Submitted(inspRpt_Id);
		int inspRptobj = serviceInspectionReport.updateIsFinalTabSubmitted(inspRpt_Id);
		
		List<String> previousObservations = serviceSurveyReport.getPreviousObservationByInspId(String.valueOf(inspRpt_Id));
		model.addAttribute("PreviousObservations", previousObservations);
		
		model.addAttribute("inspRpt_Id", inspRpt_Id);
		return EomsUITiles.INSPECTIONREPORTVIEW.getTile();
	}

	@Secured(Permissions.ROLE_DISBL_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_INSPECTION_REPORT, method = RequestMethod.POST)
	public String deleteInspectionReport(@RequestParam("inspection_Rpt_Id") Long inspRpt_Id, HttpServletRequest request,
			Model model) {
		logger.debug("In delete inspRpt " + inspRpt_Id);

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.VIEW_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRpt_Id;// return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();

	}

	@Secured(Permissions.ROLE_DISBL_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.CONFIRM_DELETE_INSPECTION_REPORT, method = RequestMethod.POST)
	public String confirmDeleteInspectionReport(@RequestParam("inspection_Rpt_Id") Long inspRpt_Id,
			@RequestParam("remark") String remark, HttpServletRequest request, Model model) {
		logger.debug("In confirm delete inspection report " + inspRpt_Id);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String formatteddate = CurrentDateFormat.getCurrentDate();
		logger.debug("today's formatted date " + formatteddate);
		String currentUsername = currentUserName(request.getUserPrincipal());
		Inspection_Report inspectionReport = serviceInspectionReport.getInspectionReport(inspRpt_Id);
		inspectionReport.setRowUpdateBy(currentUsername);
		inspectionReport.setStatus("RM");

		Response deleteinspresponse = serviceInspectionReport.updateInspectionReport(inspectionReport);
		logger.debug("Inspection_Report delete record / modify status as deactive " + deleteinspresponse.isStatus());

		if (!remark.isEmpty()) {
			String prepareRemark = " Date: " + formatteddate + " User: " + currentUsername + " <br>Remark: " + remark
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			inspectionRptRemarks.setInspReport(inspectionReport);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);

			logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.VIEW_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRpt_Id;
	}

	@RequestMapping(value = { UIActions.FORWARD_SLASH + UIActions.INSP_RPT_DOWNLOAD_FILE }, method = RequestMethod.POST)
	public String callDownloadFile(@RequestParam("docLink") String docLink, @RequestParam("filename") String filename,
			Model model, HttpServletRequest request, HttpServletResponse response,
			RedirectAttributes redirectAttributes, HttpSession session) {
		logger.debug("In method callDownloadFile insp  " + docLink + " " + filename);
		fileUploadDownload.downloadFileFromServerInspRpt(docLink, filename, response);
		return null;
	}

	@Secured(Permissions.ROLE_VERIFY_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.VERIFY_INSPECTION_REPORT, method = RequestMethod.POST)
	public String verifyInspectionReport(@RequestParam("inspection_Rpt_Id") Long inspRpt_Id,
			@RequestParam("remark") String remark, @RequestParam("hodId") Integer hodId, HttpServletRequest request,
			Model model, HttpSession session) {
		logger.debug("In verify inspection report " + inspRpt_Id);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String formatteddate = CurrentDateFormat.getCurrentDate();
		logger.debug("today's formatted date " + formatteddate);
		String currentUsername = currentUserName(request.getUserPrincipal());
		logger.debug("verified by " + currentUsername);
		Inspection_Report inspectionReport = serviceInspectionReport.getInspectionReport(inspRpt_Id);
		inspectionReport.setVerifiedReturnTimestamp(updateTimestamp);
		inspectionReport.setIs_verified(true);
		inspectionReport.setStatus("V");
		inspectionReport.setVerifiedReturnBy(currentUsername);
		inspectionReport.setRowUpdateBy(currentUsername);
		AdminUser adminUser = new AdminUser();
		adminUser.setId(hodId);
		inspectionReport.setAdminUser(adminUser);
		Response verifyResponse = serviceInspectionReport.updateInspectionReport(inspectionReport);
		logger.debug("Insp Rpt modify is_verified as true " + verifyResponse.isStatus());

		if (!remark.isEmpty()) {
			String prepareRemark = " Date: " + formatteddate + " User: " + currentUsername + " <br>Remark: " + remark
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			inspectionRptRemarks.setInspReport(inspectionReport);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);

			// logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		if (verifyResponse.isStatus()) {
			// get Inspection_Report object;
			Inspection_Report inspObject = serviceInspectionReport.getInspectionReport(inspRpt_Id);
			Response emailresponse = mailer.notifyAuthorisedPerson(inspObject.getAdminUser().getEmail(),
					inspObject.getAdminUser().getName(), "Inspection Report",
					inspObject.getInspection_Date().toString(), inspObject.getStatus(),null);
			// logger.debug("email sendig after verify " + emailresponse);
		}

		// get insp rpt list
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);

		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		request.setAttribute("resultMsg", "inspection_verified_successfully");

		
		 AdminUser currentUser = adminUserBD.getUserByUserName(currentUsername);
		  	Response emailresponse = mailer.notifyAuthorisedPerson(currentUser.getEmail(),
						currentUsername, "Inspection_Rpt",String.valueOf(inspRpt_Id), "Verify",null);
				logger.debug("email sendig after registration " + emailresponse);
		
		
		
		return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();

	}

	@Secured(Permissions.ROLE_EDIT_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT, method = RequestMethod.POST)
	public String modifyInspectionReport(@RequestParam("inspection_Rpt_Id") Long inspRpt_Id, HttpServletRequest request,
			Model model) {
		logger.debug("In modify inspection report " + inspRpt_Id);
		System.err.println("inside modify  " + inspRpt_Id);
		//Inspection_Report inspectionRptObject = serviceInspectionReport.getInspectionReportSubTable(inspRpt_Id);

		// For single table result
		Inspection_Report inspectionRptObj = serviceInspectionReport.getInspectionReportDet(inspRpt_Id);
		//System.err.println("to string in modify  " + inspectionRptObj);
//		List<InspectionRptPersonAtSite> personObject = serviceInspectionReport.getPersonAtSite(inspRpt_Id);
		model.addAttribute("inspectionRptObject", inspectionRptObj);
		model.addAttribute("isAnyTabSaved", inspectionRptObj.getIsAnyTabSaved());
		model.addAttribute("inspRpt_Id_Update", inspRpt_Id);
		
		model.addAttribute("beforeSave", false);

		/*
		 * if (inspectionRptObject.isCreatedBySurvey() == true) {
		 * model.addAttribute("markedbysurvey", true); } else if
		 * (inspectionRptObject.isCreatedBySurvey() == false) {
		 * model.addAttribute("markedbysurvey", false); }
		 */

		//model.addAttribute("direct", direct);
		// get logged in user id
		Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AdminUser adminUser = (AdminUser) auth;
		model.addAttribute("loggedInUserId", adminUser.getId());
		// model.addAttribute("inspRptReLoad", true);
		// get letout object

		if (inspectionRptObj != null) {
			Letout letout = serviceLetout.getLetout(inspectionRptObj.getLetout().getLetout_id());
			model.addAttribute("letoutObject", letout);
		}

		List<BreachSubType> breachSubTypeListObj = serviceBreach.getBreachSubTypeList();
		model.addAttribute("breachSubTypeListObj", breachSubTypeListObj);

		// get plot list
		/*
		 * List<Plot> plotListObj = servicePlot.getPlotList();
		 * model.addAttribute("plotListObj",plotListObj);
		 * 
		 * // get letout list List<Letout> letoutListObj =
		 * serviceLetout.getLetoutList();
		 * model.addAttribute("letoutListObj",letoutListObj);
		 */
		// get division list
		List<Division> divisionListObj = serviceDivision.getDivisionList();
		model.addAttribute("divisionListObj", divisionListObj);

		/*
		 * List<AdminUser> adminUserList = adminUserBD.getNOUsers();
		 * model.addAttribute("adminUsersList", adminUserList);
		 * 
		 * List<AdminUser> adminUserHONOList = adminUserBD.getHODNOUsers();
		 * model.addAttribute("adminUsersListHONO", adminUserHONOList);
		 * 
		 * 
		 */

		// int unitId =
		// inspectionRptObject.getLetout().getPlot().getEstate().getUnit().getUnit_id();
		// String unit_id = String.valueOf(unitId);
		String currentUsername = currentUserName(request.getUserPrincipal());
		System.out.println("currentUsername" + currentUsername);
		List<InspectionRptPersonAtSite> personObject = serviceInspectionReport.getPersonAtSite(inspRpt_Id);
		System.out.println("person list" + personObject.toString());
		System.out.println("personObject.toString==" + personObject.toString());
		String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
		System.out.println("roleOfUser" + roleOfUser);
		String userList = "";
		if (roleOfUser.equals("DO")) {
			userList = "\'NO\'";
		} else if (roleOfUser.equals("NO")) {
			userList = "\'HO\',\'NO\'";
		} else if (roleOfUser.equals("HO")) {
			userList = "\'HO\'";
		}
		System.out.println("userList" + userList);
		logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
		
	
		/*
		 * List<Object[]> adminUserForHO =
		 * adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);
		 * model.addAttribute("unit_id", unit_id);
		 */
		// System.err.println("list of ho " + adminUserForHO.toString());

		// logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
		// model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
//			System.out.println(adminUserForHO.toString()+" this is adminUserForHO");
//			System.out.println("This is adminUserForHo object --->"+adminUserForHO);

		// get sublet type list
		/*
		 * List<InspectionRptSubletType> inspRptSubletTypeList =
		 * serviceInspectionReport.getSubletTypeList();
		 * model.addAttribute("inspRptSubletTypeList",inspRptSubletTypeList);
		 */

		// get unauth construct type list
		/*
		 * List<InspectionRptUnauthConstrType> inspRptUnauthConstrType =
		 * serviceInspectionReport.getUnauthConstrType();
		 * model.addAttribute("inspRptUnauthConstrType",inspRptUnauthConstrType);
		 */

		// get insp rpt type list
		List<InspectionRptType> inspRptTypeList = serviceInspectionReport.getInspRptType();
		model.addAttribute("inspTypeListObj", inspRptTypeList);

		List<InspectionRptConstrType> inspConstrType = serviceInspectionReport.getConstrType();
		model.addAttribute("constrType", inspConstrType);
		Inspection_Report inspectionRptperson = new Inspection_Report();
		if (inspectionRptObj != null) {
			inspectionRptperson.setOccupied_Since(inspectionRptObj.getOccupied_Since());
			inspectionRptperson.setPerson_At_Site(inspectionRptObj.getPerson_At_Site());
			inspectionRptperson.setPerson_Contact_No(inspectionRptObj.getPerson_Contact_No());
			inspectionRptperson.setPerson_Desg_Lgl_Status(inspectionRptObj.getPerson_Desg_Lgl_Status());

			//model.addAttribute("inspectionRptObject", inspectionRptObject.getInspection_Rpt_Id());
			model.addAttribute("inspectionRptObject", inspectionRptObj);
			model.addAttribute("inspectionRptperson", personObject);
			System.out.println("information" + personObject.toString());
			
			List<InspectionReport_docs> inspDocs=serviceInspectionReport.getInspDocList(inspRpt_Id);
			List<InspectionRptPersonAtSite> inspPerson=serviceInspectionReport.getInspPersonList(inspRpt_Id);
			List<InspectionRptSublet> inspSublet=serviceInspectionReport.getInspSubletList(inspRpt_Id);
			List<InspectionRptAssignment> inspAssgn=serviceInspectionReport.getInspAssgnList(inspRpt_Id);
			List<InspectionRptChangeOfUse> inspCou=serviceInspectionReport.getInspCOUList(inspRpt_Id);
			List<InspectionRptMobileTower> inspMobTower=serviceInspectionReport.getInspMobTowerList(inspRpt_Id);
			List<InspectionRptACUnits> inspAcUnit=serviceInspectionReport.getInspAcUnitList(inspRpt_Id);
			List<InspectionRptEncroachment> inspEncr=serviceInspectionReport.getInspEncrList(inspRpt_Id);
			List<InspectionRptMortagePermission> inspMort=serviceInspectionReport.getInspMortList(inspRpt_Id);
			List<InspectionRptConstruction> inspConstr=serviceInspectionReport.getInspConstrList(inspRpt_Id);
			List<InspRepairs> inspRep=serviceInspectionReport.getInspRepList(inspRpt_Id);
			
			
			model.addAttribute("inspRptDocs",inspDocs);
		//	model.addAttribute("inspRptRemark", inspectionRptObject.getInspreportRemarks());
			model.addAttribute("listOfPersonInformation", inspPerson);
			model.addAttribute("inspSubletList", inspSublet);

			// logger.debug("assignment list " +
			// inspectionRptObject.getInspreportAssignment());
			model.addAttribute("inspRptAssign",inspAssgn);

			// logger.debug("cou list " + inspectionRptObject.getInspreportCOU());
			model.addAttribute("inspRptCOU", inspCou);

			// logger.debug("cac unit list " + inspectionRptObject.getInspreportACUnit());
			model.addAttribute("inspRptACUnits",inspAcUnit);

			// logger.debug("mobile tower list " +
			// inspectionRptObject.getInspreportMobTower());
			model.addAttribute("inspRptMobTower",inspMobTower);

			// logger.debug("encroachment list " + inspectionRptObject.getInspreportEncr());
			model.addAttribute("inspRptEncrment", inspEncr);

			// logger.debug("constr list " + inspectionRptObject.getInspreportConstr());
			model.addAttribute("inspRptConstr", inspConstr);

			// logger.debug("mortage list " +
			// inspectionRptObject.getInspreportMortageMgmt());
			model.addAttribute("inspRptMortage", inspMort);
			model.addAttribute("inspRptUnRepair",inspRep);
			//model.addAttribute("inspectionreportnonsubm",
			//		serviceInspectionReport.getInsnonsubmission(inspectionRptObject.getInspection_Rpt_Id()));

		}
		
		
		
		
		

		model.addAttribute("update", true);
		
		 String stringValue = Long.toString(inspRpt_Id);
		 int i=Integer.valueOf(stringValue);
		
		PropertyDataCombined propInspDet=new PropertyDataCombined();
		model.addAttribute("propInspDet", propInspDet);
		
		List<InspectionRptEncroachmentType> encTypeList = serviceBreach.getEncTypeList();
		model.addAttribute("encTypeList", encTypeList);

		List<InspectionRptConstrType> constrTypeList = serviceInspectionReport.getConstrType();
		model.addAttribute("constrTypeList", constrTypeList);

		List<InspectionRptRepairType> repairTypeList = serviceInspectionReport.getRepairType();
		model.addAttribute("repairTypeList", repairTypeList);


		List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
		model.addAttribute("docTypeList", docTypeList);

		
		model.addAttribute("isTab1InspSubmitted",true);
		
		Inspection_Report inspide= serviceInspectionReport.getInspectionReportDet(inspRpt_Id);
try {
		 Unit unitdata=serviceUnit.getUnit(inspide.getUnitId());
	 		 model.addAttribute("unitdata", unitdata);

			  Plot plotdata= servicePlot.getPlot(inspide.getPlotId());
			  model.addAttribute("plotdata", plotdata);
			  
			   Estate estateData=serviceEstate.getEstate(inspide.getEstateId());
			   model.addAttribute("estateData", estateData);
			  
			  Letout letoutData= serviceLetout.getLetout(inspide.getLetout().getLetout_id());
			  model.addAttribute("letoutData", letoutData);
			  
			  Division divData=serviceDivision.getDivision(inspide.getDivisionId());
			  model.addAttribute("divData", divData);
			  
			  
			  List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, String.valueOf(inspide.getUnitId()));
				
				model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
				
				model.addAttribute("forwardDet", false);
}
catch(Exception e)
{
	e.printStackTrace();
}

		return EomsUITiles.INSPECTION_REPORT.getTile();

	}

	@Secured(Permissions.ROLE_EDIT_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.UPDATE_INSPECTION_REPORT, method = RequestMethod.POST)
	public String updateInspectionReport(@ModelAttribute("inspectionreport") Inspection_Report inspectionReport,
			HttpSession session, HttpServletRequest request, Model model, @RequestParam("file") MultipartFile[] files,
			@RequestParam("listofDocName") String listofDocName,
			@RequestParam("listofInspRptPersonAtSite") String listofPersonInfo,
			@RequestParam(value = "Remarks") String remarks) {
		System.out.println("UPDATE METHOD CALLED");
		logger.debug("In update insp Report " + inspectionReport.getInspection_Rpt_Id());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String currentUsername = currentUserName(request.getUserPrincipal());
		logger.debug("update by " + currentUsername);
		AdminUser admin = adminUserBD.getUserByUserName(currentUsername);
		int loggedInAdminId = admin.getId();
		AdminRole loggedInAdminRole = adminUserBD.getAdminRoleByAdminId(loggedInAdminId);
		logger.debug(" loggedInAdminId " + loggedInAdminRole.getRoleId());

		Inspection_Report inspectionRptDB = serviceInspectionReport
				.getInspectionReport(inspectionReport.getInspection_Rpt_Id());
		System.out.println("Inspection Report in DB: " + inspectionRptDB);

		InspectionRptType inspRptType = new InspectionRptType();
		inspRptType.setInspTypeId(inspectionReport.getInspRptType().getInspTypeId());

		inspectionRptDB.setInspection_Date(inspectionReport.getInspection_Date());
		inspectionRptDB.setInspRptType(inspRptType);
		inspectionRptDB.setOccupantAvailable(inspectionReport.getOccupantAvailable());
		inspectionRptDB.setUpdateBy(currentUsername);
		inspectionRptDB.setUpdateTimestamp(updateTimestamp);
		inspectionRptDB.setRowUpdateBy(currentUsername);

		if (loggedInAdminRole.getRoleId().equals("NO")) {
			inspectionRptDB.setStatus("RG");
			inspectionRptDB.setIs_verified(false);
			System.out.println("in if to set status RG by NO");
			AdminUser adminUser = new AdminUser();
			adminUser.setId(inspectionReport.getAdminUser().getId());
			logger.debug("admin id " + inspectionReport.getAdminUser().getId());
			inspectionRptDB.setAdminUser(adminUser);
			logger.debug("update by adminId " + adminUser.getId());
		} else if (loggedInAdminRole.getRoleId().equals("HO")) {
			inspectionReport.setStatus("V");
			System.out.println("in if to set status V by HO");
			inspectionReport.setIs_verified(true);
			AdminUser adminUser = new AdminUser();
			adminUser.setId(inspectionReport.getAdminUser().getId());
			logger.debug("admin id " + inspectionReport.getAdminUser().getId());
			inspectionRptDB.setAdminUser(adminUser);
			logger.debug("update by adminId " + adminUser.getId());

		} else if (loggedInAdminRole.getRoleId().equals("DO")) {
			inspectionReport.setStatus("RG");
			System.out.println("in if to set status RG by DO");
			inspectionReport.setIs_verified(false);
			AdminUser adminUser = new AdminUser();
			adminUser.setId(inspectionReport.getAdminUser().getId());
			logger.debug("admin id " + inspectionReport.getAdminUser().getId());
			inspectionRptDB.setAdminUser(adminUser);
			logger.debug("update by adminId " + adminUser.getId());
		}

		Response updateinsprptresponse = serviceInspectionReport.updateInspectionReport(inspectionRptDB);
		System.out.println("In updateInspectionReport modify record  " + updateinsprptresponse.isStatus());
		if (updateinsprptresponse.isStatus()) {
			request.setAttribute("resultMsg", "UPDATE_SUCCESS");

			if (!remarks.isEmpty()) {
				String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
						+ remarks + "<br>";
				InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
				inspectionRptRemarks.setInspReport(inspectionRptDB);
				inspectionRptRemarks.setRemark(prepareRemark);
				inspectionRptRemarks.setUpdateBy(currentUsername);
				inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
				inspectionRptRemarks.setRowUpdateBy(currentUsername);

				Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
				System.out.println("Insp Remark create response " + response.isStatus());
			}

			if (!listofPersonInfo.equals("null") || (!(listofPersonInfo == ""))) {
				if (Objects.nonNull(listofPersonInfo)) {
					TypeReference<Collection<InspectionRptPersonAtSite>> mapType = new TypeReference<Collection<InspectionRptPersonAtSite>>() {
					};

					try {
						Collection<InspectionRptPersonAtSite> readValues1 = new ObjectMapper()
								.readValue(listofPersonInfo, mapType);
						logger.debug("InspectionRptPersonAtSite readValues :" + readValues1.toString() + " Size "
								+ readValues1.size());

						for (InspectionRptPersonAtSite inspObject : readValues1) {
							inspObject.setInspectionReport(inspectionReport);
							inspObject.setUpdateBy(currentUsername);
							inspObject.setUpdateTimestamp(updateTimestamp);
							inspObject.setRowUpdateBy(currentUsername);
							inspObject.setActive(true);
							Response response = serviceInspectionReport.createInspPersonInfo(inspObject);
							logger.debug("After InspectionRptPersonAtSite object insert " + response.isStatus());

						}

					} catch (JsonParseException e) {
						logger.debug("Exception readvalue 1 " + e.getMessage());
						e.printStackTrace();
					} catch (JsonMappingException e) {
						logger.debug("Exception readvalue 2 " + e.getMessage());
						e.printStackTrace();
					} catch (IOException e) {
						logger.debug("Exception readvalue 3 " + e.getMessage());
						e.printStackTrace();
					}
				}
			} // if checking null

			TypeReference<Collection<InspectionReport_docs>> mapType = new TypeReference<Collection<InspectionReport_docs>>() {			};
			logger.debug("File size and doclist length " + !listofDocName.equals("null") + "    " + files.length);

			if (!files.equals(null) && !listofDocName.equals("null")) {
				List<InspectionReport_docs> inspReportDocList = new ArrayList<InspectionReport_docs>();
				MultipartFile file;
				try {
					Collection<InspectionReport_docs> readValues = new ObjectMapper().readValue(listofDocName, mapType);
					int i = 0;
					for (InspectionReport_docs inspDocObject : readValues) {
						logger.debug(i + " InspDoc object " + inspDocObject);
						for (; i < files.length;) {

							file = files[i];
							if (!file.isEmpty()) {

								Response response = fileUploadDownload.uploadFileOnServer("Inspection Report",
										Math.toIntExact(inspectionRptDB.getInspection_Rpt_Id()),
										Integer.toString(inspDocObject.getInspDocTypeId()), file);
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionReport_docs inspRptDocs = new InspectionReport_docs();
									logger.debug("  File Checking inspRptDocs " + file.getOriginalFilename());
									inspRptDocs.setInspRptDocName(inspDocObject.getInspRptDocName());
									inspRptDocs.setInspDocTypeId(inspDocObject.getInspDocTypeId());
									inspRptDocs.setRowUpdateBy(currentUsername);
									inspRptDocs.setUpdateBy(currentUsername);
									inspRptDocs.setDocLink(response.getError());
									inspRptDocs.setUpdateTimestamp(updateTimestamp);
									inspReportDocList.add(inspRptDocs);
								} // if response ends
							} // if file empty ends
							i++;
							break;
						} // for loop file ends
					} // for loop InspDoc obj ends
				} // try
				catch (JsonParseException e) {
					logger.debug("Exception readvalue 1 " + e.getMessage());
					e.printStackTrace();
				} catch (JsonMappingException e) {
					logger.debug("Exception readvalue 2 " + e.getMessage());
					e.printStackTrace();
				} catch (IOException e) {
					logger.debug("Exception readvalue 3 " + e.getMessage());
					e.printStackTrace();
				}
				Response responseInspRptDocs = serviceInspectionReport.createInspRptDocs(inspReportDocList);
				logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());

			}
		}
		Long inspRptId = inspectionReport.getInspection_Rpt_Id();
		return "forward:" + UIActions.FORWARD_SLASH + UIActions.VIEW_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptId;// return EomsUITiles.INSPECTION_REPORT.getTile();

	}

	@Secured(Permissions.ROLE_APPRV_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.APPROVE_INSPECTION_REPORT, method = RequestMethod.POST)
	public String approveInspectionReport(@RequestParam("inspection_Rpt_Id") Long inspRpt_Id,
			@RequestParam("remark") String remark, HttpServletRequest request, Model model) {
		logger.debug("In approve insp rept " + inspRpt_Id);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String formatteddate = CurrentDateFormat.getCurrentDate();
		logger.debug("today's formatted date " + formatteddate);
		String currentUsername = currentUserName(request.getUserPrincipal());
		logger.debug("update by " + currentUsername);

		Inspection_Report inspectionRpt = serviceInspectionReport.getInspectionReport(inspRpt_Id);
		inspectionRpt.setApproveRejectTimestamp(updateTimestamp);
		inspectionRpt.setApproveRejectBy(currentUsername);
		inspectionRpt.setStatus("A");
		inspectionRpt.setRowUpdateBy(currentUsername);

		Response approveinsprptresponse = serviceInspectionReport.updateInspectionReport(inspectionRpt);
		logger.debug("Inspection Rpt  modify status as Approved " + approveinsprptresponse.isStatus());

		if (!remark.isEmpty()) {
			String prepareRemark = " Date: " + formatteddate + " User: " + currentUsername + " <br>Remark: " + remark
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			inspectionRptRemarks.setInspReport(inspectionRpt);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);

			// logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		// get insp rpt list
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);
		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		request.setAttribute("resultMsg", "inspection_approved_successfully");
		
		AdminUser currentUser = adminUserBD.getUserByUserName(currentUsername);
		
		Response emailresponse = mailer.notifyAuthorisedPerson(currentUser.getEmail(),
				currentUsername, "Inspection_Rpt",String.valueOf(inspRpt_Id), "Approve",null);
		logger.debug("email sendig after registration " + emailresponse);
		
		
		return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();

	}

	@Secured(Permissions.ROLE_REJCT_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.REJECT_INSPECTION_REPORT, method = RequestMethod.POST)
	public String rejectInspectionReport(@RequestParam("inspection_Rpt_Id") Long inspRpt_Id,
			@RequestParam("remark") String remark, @RequestParam("noId") Integer noId, HttpServletRequest request,
			Model model) {
		logger.debug("In reject insp rept " + inspRpt_Id);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String formatteddate = CurrentDateFormat.getCurrentDate();
		logger.debug("today's formatted date " + formatteddate);
		String currentUsername = currentUserName(request.getUserPrincipal());
		logger.debug("update by " + currentUsername);

		Inspection_Report inspectionRpt = serviceInspectionReport.getInspectionReport(inspRpt_Id);
		inspectionRpt.setApproveRejectTimestamp(updateTimestamp);
		inspectionRpt.setApproveRejectBy(currentUsername);
		inspectionRpt.setStatus("RJ");
		inspectionRpt.setRowUpdateBy(currentUsername);

		AdminUser adminUser = new AdminUser();
		adminUser.setId(noId);
		inspectionRpt.setAdminUser(adminUser);

		Response rejectinsprptresponse = serviceInspectionReport.updateInspectionReport(inspectionRpt);
		logger.debug("Inspection Rpt  modify status as Rejected " + rejectinsprptresponse.isStatus());

		if (!remark.isEmpty()) {
			String prepareRemark = " Date: " + formatteddate + " User: " + currentUsername + " <br>Remark: " + remark
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			inspectionRptRemarks.setInspReport(inspectionRpt);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);

			// logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		if (rejectinsprptresponse.isStatus()) {
			// get Inspection_Report object;
			Inspection_Report inspObject = serviceInspectionReport.getInspectionReport(inspRpt_Id);
			Response emailresponse = mailer.notifyAuthorisedPerson(inspObject.getAdminUser().getEmail(),
					inspObject.getAdminUser().getName(), "Inspection Report",
					inspObject.getInspection_Date().toString(), inspObject.getStatus(),null);
			// logger.debug("email sendig after reject " + emailresponse);
		}
		// get insp rpt list
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);
		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();

	}

	@Secured(Permissions.ROLE_RETRN_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.RETURN_INSPECTION_REPORT, method = RequestMethod.POST)
	public String returnInspectionReport(@RequestParam("inspection_Rpt_Id") Long inspRpt_Id,
			@RequestParam("remark") String remark, HttpServletRequest request, Model model) {
		logger.debug("In return insp rept " + inspRpt_Id);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String formatteddate = CurrentDateFormat.getCurrentDate();
		logger.debug("today's formatted date " + formatteddate);
		String currentUsername = currentUserName(request.getUserPrincipal());
		logger.debug("update by " + currentUsername);

		Inspection_Report inspectionRpt = serviceInspectionReport.getInspectionReport(inspRpt_Id);
		inspectionRpt.setVerifiedReturnTimestamp(updateTimestamp);
		inspectionRpt.setVerifiedReturnBy(currentUsername);
		inspectionRpt.setStatus("RT");
		inspectionRpt.setRowUpdateBy(currentUsername);

		Response returninsprptresponse = serviceInspectionReport.updateInspectionReport(inspectionRpt);
		logger.debug("Inspection Rpt  modify status as Returned " + returninsprptresponse.isStatus());

		if (!remark.isEmpty()) {
			String prepareRemark = " Date: " + formatteddate + " User: " + currentUsername + " <br>Remark: " + remark
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			inspectionRptRemarks.setInspReport(inspectionRpt);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();
	}

//	@Secured(Permissions.ROLE_RETRN_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_OBSERVATION, method = {
			RequestMethod.POST, RequestMethod.GET })
	public String getSurveyInspectionObservation(HttpServletRequest request, Model model) {
		logger.debug("In getSurveyInspectionObservation ");
		List<SurveyRptObservation> listInspObervation = serviceSurveyReport.getInspectionObervations();
		logger.debug("Inspection Observation list from Survey Observation " + listInspObervation.size());
		model.addAttribute("listInspObervation", listInspObervation);
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);

		return EomsUITiles.LISTOFINSPECTIONOBSERVATION.getTile();
	}


	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.CREATE_INSPECTION_FROM_SURVEY_OBSERVATION, method = {
			RequestMethod.POST, RequestMethod.GET })
	public String createInspectionFromSurveyObservation(HttpServletRequest request, Model model,
			@RequestParam("inspRpt_id_srv_obs") Long srvObsId, @RequestParam("letout_id_srv_obs") Long letoutId,
			@RequestParam("breach_subtype_id") String breachSubtypeId,
			@ModelAttribute Inspection_Report inspectionRptObject) {
		logger.debug("In createInspectionFromSurveyObservation srvObsId " + srvObsId + " letout id " + letoutId);

		// get division list
		List<Division> divisionListObj = serviceDivision.getDivisionList();
		model.addAttribute("divisionListObj", divisionListObj);


		List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
		model.addAttribute("docTypeList", docTypeList);
		List<InspectionRptType> inspRptTypeList = serviceInspectionReport.getInspRptType();
		model.addAttribute("inspTypeListObj", inspRptTypeList);

		Letout letout = serviceLetout.getLetout(letoutId);
		inspectionRptObject.setLetout(letout);

		SurveyRptObservation srvObs = new SurveyRptObservation();
		srvObs.setSurveyRptObservationId(srvObsId);
		BreachSubType breachSubType = new BreachSubType();
		breachSubType.setBreachSubTypeId(breachSubtypeId);
		srvObs.setBreachSubType(breachSubType);
		inspectionRptObject.setSurveyRptObservation(srvObs);
		logger.debug("survey observation " + inspectionRptObject.getSurveyRptObservation().getSurveyRptObservationId());
		logger.debug("survey observation brch type "
				+ inspectionRptObject.getSurveyRptObservation().getBreachSubType().getBreachSubTypeId());
		model.addAttribute("markedbysurvey", true);
		model.addAttribute("letoutObject", letout);
		model.addAttribute("inspectionRptObject", inspectionRptObject);

		int unitId = letout.getPlot().getEstate().getUnit().getUnit_id();
		int divId = letout.getPlot().getEstate().getUnit().getDivision().getDivision_id();
		List<AdminUser> adminUserHONOList = adminUserBD.getNOHODUsersByMapping(unitId, divId);
		model.addAttribute("adminUsersListHONO", adminUserHONOList);

		List<AdminUser> adminUserListNO = adminUserBD.getNOUsersByMapping(unitId);
		model.addAttribute("adminUsersList", adminUserListNO);

		return EomsUITiles.INSPECTION_REPORT.getTile();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_PERSON_INFO, method = RequestMethod.POST)
	public @ResponseBody String deleteLetoutBltArea(@RequestParam("personAtSiteIdDelete") String personId,
			HttpServletRequest request, Model model) {
		logger.debug("In delete person information " + personId);
		System.out.println("personId" + personId);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Long PersonId1 = Long.parseLong(personId);
		InspectionRptPersonAtSite object = serviceInspectionReport.getPersonInfo(PersonId1);
		System.out.println("Object" + object.toString());
		object.setActive(false);
		object.setUpdateBy(currentUsername);
		object.setUpdateTimestamp(updateTimestamp);
		System.out.println("Object" + object.toString());
		Response deletepersoninfo = serviceInspectionReport.updatePersonInfo(object);
		logger.debug("InspectionRptPersonAtSite delete response " + deletepersoninfo.isStatus());
		String returnText;
		if (deletepersoninfo.isStatus()) {
			returnText = "true";
		} else {
			returnText = "false";
		}
		return returnText;
	}

	@Secured(Permissions.ROLE_LIST_BRCH_RPT)
	@RequestMapping(value = { UIActions.FORWARD_SLASH
			+ UIActions.LOAD_INSPECTION_REPORT_LIST_AS_PER_MBPT_FORMAT_TEMP }, method = RequestMethod.GET)
	public String loadInspectionReportListAsPerMbPTFormatTemp(HttpServletRequest request, Model model) {
		logger.debug("Loading List Of Inspection Report Form temp");
		List<InspectionReportTempDataEntry> inspectionReportListObj = serviceInspectionReport
				.getInspectionReportAsPerMbPTFormatTempList();
		model.addAttribute("inspectionReportListObj", inspectionReportListObj);

		logger.debug("Getting inspection list object size " + inspectionReportListObj.size());

		String currentUsername = currentUserName(request.getUserPrincipal());
		model.addAttribute("currentUserName", currentUsername);

		return EomsUITiles.INSPECTION_MBPT_FORMAT_MBPT_LIST_TEMP.getTile();
	}

	@RequestMapping(value = { UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_REPORT_TEMP }, method = {
			RequestMethod.GET })
	public String loadInspectionFormTemp(HttpServletRequest request, Model model,
			@ModelAttribute InspectionReportTempDataEntry inspectionReportTempDataEntry) {
		logger.info("Loading Inspection Form ");

		model.addAttribute("inspectionReportTempDataEntry", inspectionReportTempDataEntry);
		return EomsUITiles.INSPECTION_REPORT_TEMP.getTile();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.CREATE_INSPECTION_REPORT_TEMP_DEMO, method = RequestMethod.POST)
	public String createInsepctionReportTempDemo(
			@ModelAttribute("inspectionReportTempDataEntry") InspectionReportTempDataEntry inspectionReportTempDataEntry,
			@RequestParam("tabName") String tabName, @RequestParam("inspRptDocName") List<String> listofDocName,
			@RequestParam("file") MultipartFile[] files, Model model, HttpServletRequest request,
			RedirectAttributes redirectAttributes, @RequestParam("listofUnlawful") String listofUnlawful) {

		logger.debug("In create inspection report ");

		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		if (tabName.equals("addbreach")) {

			logger.debug("Response createInspectionReport " + inspectionReportTempDataEntry.getInspectionRptId());
			if (inspectionReportTempDataEntry.getInspectionRptId() == 0) {
				inspectionReportTempDataEntry.setUpdateBy(currentUsername);
				inspectionReportTempDataEntry.setUpdateTimestamp(updateTimestamp);
				inspectionReportTempDataEntry.setCreatedBy(currentUsername);
				inspectionReportTempDataEntry.setCreatedTimestamp(updateTimestamp);
				inspectionReportTempDataEntry.setRowUpdateBy(currentUsername);
				inspectionReportTempDataEntry.setFormStatus("S");
				int inspectionRptId = serviceInspectionReport
						.createInspectionReportDataEntry(inspectionReportTempDataEntry);
				inspectionReportTempDataEntry.setInspectionRptId(inspectionRptId);

			} else {
				inspectionReportTempDataEntry.setUpdateBy(currentUsername);
				inspectionReportTempDataEntry.setUpdateTimestamp(updateTimestamp);
				inspectionReportTempDataEntry.setCreatedBy(currentUsername);
				inspectionReportTempDataEntry.setCreatedTimestamp(updateTimestamp);
				inspectionReportTempDataEntry.setRowUpdateBy(currentUsername);
				inspectionReportTempDataEntry.setFormStatus("S");
				Response UpdateBreachresponse = serviceInspectionReport
						.updateInspReportForMbPTFormatTemp(inspectionReportTempDataEntry);

			}

			if (!listofUnlawful.equals("null")) {
				TypeReference<Collection<InpsectionUnlawfulSubletting>> mapfloorobservType = new TypeReference<Collection<InpsectionUnlawfulSubletting>>() {
				};
				try {
					Collection<InpsectionUnlawfulSubletting> readValues = new ObjectMapper().readValue(listofUnlawful,
							mapfloorobservType);

					for (InpsectionUnlawfulSubletting observationObject : readValues) {
						if (!observationObject.equals(null)) {
							observationObject.setInspectionRptId(inspectionReportTempDataEntry);
							observationObject.setUpdateTimestamp(updateTimestamp);
							observationObject.setRowUpdateBy(currentUsername);
							Response responseObservation = serviceInspectionReport
									.createInspectionUnlawfulList(observationObject);
						}
					}

				} catch (JsonParseException e) {
					logger.debug("Exception readvalue 1 " + e.getMessage());
					e.printStackTrace();
				} catch (JsonMappingException e) {
					logger.debug("Exception readvalue 2 " + e.getMessage());
					e.printStackTrace();
				} catch (IOException e) {
					logger.debug("Exception readvalue 3 " + e.getMessage());
					e.printStackTrace();
				}

			}
			int inspectionRptId = inspectionReportTempDataEntry.getInspectionRptId();
			List<InpsectionUnlawfulSubletting> inspectionUnlawful = serviceInspectionReport
					.getMbPTInspectionUnlawfulObj(inspectionRptId);

			model.addAttribute("inspectionUnlawful", inspectionUnlawful);

			AdminUser currentUser = adminUserBD.getUserByUserName(currentUsername);
			List<AdminUser> adminUserListObjMbpt = adminUserBD.getOfficerAuthorityMbpt();
			List<AdminUser> adminUserDo = adminUserBD.getOfficerAuthorityMbptDO();
			List<AdminUser> adminUserListObjMbptNO = adminUserBD.getOfficerAuthorityMbptNO();
			List<AdminUser> adminUserAll = adminUserBD.getOfficerAuthorityMbpt1();
			for (AdminUser x : adminUserDo) {
				if (currentUsername.equals(x.getUsername())) {
					model.addAttribute("adminUserListObjMbpt", adminUserListObjMbptNO);
					break;
				} else {
					for (AdminUser y : adminUserListObjMbptNO) {
						if (currentUsername.equals(y.getUsername())) {
							model.addAttribute("adminUserListObjMbpt", adminUserAll);
						} else {
							model.addAttribute("adminUserListObjMbpt", adminUserListObjMbpt);
						}
					}

				}
			}

			model.addAttribute("currentUserName", currentUsername);

			List<AdminUser> hodUsers = adminUserBD.getHODUsers();
			for (AdminUser adminHod : hodUsers) {
				if (adminHod.getUsername().equals(currentUsername)) {
					model.addAttribute("hod", true);
					break;
				} else {
					model.addAttribute("hod", false);
				}
			}

			if (inspectionRptId != 0) {
				request.setAttribute("resultMsg", "SUCCESS");
				inspectionReportTempDataEntry.setInspectionRptId(inspectionRptId);
				// save docs

				if (!files.equals(null)) {
					List<InspectionReportdocsTemp> inspectionDocList = new ArrayList<InspectionReportdocsTemp>();
					MultipartFile file;
					int i = 0;
					if (listofDocName.size() != 0) {
						for (String docName : listofDocName) {
							logger.debug(i + " Doc Name " + docName);
							// save the documents in database
							for (; i < files.length;) {
								file = files[i];
								if (!file.isEmpty()) {
									Response response = fileUploadDownload.uploadFileOnServer(
											"InspectionReportTempDataEntry", inspectionRptId, "1", file);
									logger.debug("response for file upload inspection docs " + response.isStatus() + " "
											+ response.getError());

									logger.debug("File size and doclist length " + !listofDocName.equals("null")
											+ "    " + files.length);

									if (response.isStatus()) {
										InspectionReportdocsTemp inspectionDocs = new InspectionReportdocsTemp();
										logger.debug("  File Checking divisionDocs " + file.getOriginalFilename());
										inspectionDocs.setInspReport(inspectionReportTempDataEntry);
										inspectionDocs.setInspRptDocName(docName);
										inspectionDocs.setRowUpdateBy(currentUsername);
										inspectionDocs.setDocLink(response.getError());
										inspectionDocs.setUpdateTimestamp(updateTimestamp);
										inspectionDocList.add(inspectionDocs);
									}

								}
								i++;
								break;
							} // for loop file ends
						} // for loop docName ends
					} // if not null check

					Response responseDocs = serviceInspectionReport.createInspectionDocs(inspectionDocList);
					logger.debug("created DivisionDocs " + responseDocs.isStatus());

				}

				List<InspectionReportdocsTemp> inspectionReportDocTempObj = serviceInspectionReport
						.getinspectionReportDocsComTempObjList(inspectionReportTempDataEntry.getInspectionRptId());
				model.addAttribute("inspectionReportDocTempObj", inspectionReportDocTempObj);
				model.addAttribute("inspectionRptId", inspectionRptId);
			}
			InspectionptObservationTemp inspectionObservationsAsPerMbPTFormatTemp = new InspectionptObservationTemp();
			model.addAttribute("inspectionObservationsAsPerMbPTFormatTemp", inspectionObservationsAsPerMbPTFormatTemp);
			return EomsUITiles.INSPECTION_OBSERVATION_TEMP.getTile();
		} else if (tabName.equals("finalsubmit")) {

			inspectionReportTempDataEntry.setUpdateBy(currentUsername);
			inspectionReportTempDataEntry.setUpdateTimestamp(updateTimestamp);
			inspectionReportTempDataEntry.setCreatedBy(currentUsername);
			inspectionReportTempDataEntry.setCreatedTimestamp(updateTimestamp);
			inspectionReportTempDataEntry.setRowUpdateBy(currentUsername);
			inspectionReportTempDataEntry.setFormStatus("S");

			Response UpdateBreachresponse = serviceInspectionReport
					.updateInspReportForMbPTFormatTemp(inspectionReportTempDataEntry);

			int inspectionRptId = inspectionReportTempDataEntry.getInspectionRptId();

			logger.debug("Response createInspectionReport " + inspectionRptId);

			AdminUser currentUser = adminUserBD.getUserByUserName(currentUsername);
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			if (roleOfUser.equals("HO")) {
				List<AdminUser> adminUserForHO = adminUserBD.getOfficerAuthorityMbpt();
				model.addAttribute("adminUserListObjMbpt", adminUserForHO);
			}
			if (roleOfUser.equals("NO")) {
				List<AdminUser> adminUserForNO = adminUserBD.getOfficerAuthorityMbpt1();
				model.addAttribute("adminUserListObjMbpt", adminUserForNO);
			}
			if (roleOfUser.equals("DO")) {
				List<AdminUser> adminUserForDO = adminUserBD.getOfficerAuthorityMbptNO();
				model.addAttribute("adminUserListObjMbpt", adminUserForDO);
			}

			model.addAttribute("currentUserName", currentUsername);

			List<AdminUser> hodUsers = adminUserBD.getHODUsers();
			for (AdminUser adminHod : hodUsers) {
				if (adminHod.getUsername().equals(currentUsername)) {
					model.addAttribute("hod", true);
					break;
				} else {
					model.addAttribute("hod", false);
				}
			}

			if (inspectionRptId != 0) {
				request.setAttribute("resultMsg", "SUCCESS");
				inspectionReportTempDataEntry.setInspectionRptId(inspectionRptId);
// save docs

				if (!files.equals(null)) {
					List<InspectionReportdocsTemp> inspectionDocList = new ArrayList<InspectionReportdocsTemp>();
					MultipartFile file;
					int i = 0;
					if (listofDocName.size() != 0) {
						for (String docName : listofDocName) {
							logger.debug(i + " Doc Name " + docName);
							// save the documents in database
							for (; i < files.length;) {
								file = files[i];
								if (!file.isEmpty()) {
									Response response = fileUploadDownload.uploadFileOnServer(
											"InspectionReportTempDataEntry", inspectionRptId, "1", file);
									logger.debug("response for file upload inspection docs " + response.isStatus() + " "
											+ response.getError());

									logger.debug("File size and doclist length " + !listofDocName.equals("null")
											+ "    " + files.length);

									if (response.isStatus()) {
										InspectionReportdocsTemp inspectionDocs = new InspectionReportdocsTemp();
										logger.debug("  File Checking divisionDocs " + file.getOriginalFilename());
										inspectionDocs.setInspReport(inspectionReportTempDataEntry);
										inspectionDocs.setInspRptDocName(docName);
										inspectionDocs.setRowUpdateBy(currentUsername);
										inspectionDocs.setDocLink(response.getError());
										inspectionDocs.setUpdateTimestamp(updateTimestamp);
										inspectionDocs.setUpdateBy(currentUsername);
										inspectionDocList.add(inspectionDocs);
									}

								}
								i++;
								break;
							} // for loop file ends
						} // for loop docName ends
					} // if not null check

					Response responseDocs = serviceInspectionReport.updateInspectionDocs(inspectionDocList);
					logger.debug("created DivisionDocs " + responseDocs.isStatus());

				}

				List<InspectionReportdocsTemp> inspectionReportDocTempObj = serviceInspectionReport
						.getinspectionReportDocsComTempObjList(inspectionReportTempDataEntry.getInspectionRptId());
				model.addAttribute("inspectionReportDocTempObj", inspectionReportDocTempObj);


			}

			List<InspectionptObservationTemp> inspectionObservationsAsPerMbPTFormatTempObj = serviceInspectionReport
					.getInspectionObsList(inspectionRptId);
			model.addAttribute("inspectionObservationsAsPerMbPTFormatTempObj",
					inspectionObservationsAsPerMbPTFormatTempObj);

			if (!listofUnlawful.equals("null")) {
				TypeReference<Collection<InpsectionUnlawfulSubletting>> mapfloorobservType = new TypeReference<Collection<InpsectionUnlawfulSubletting>>() {
				};
				try {
					Collection<InpsectionUnlawfulSubletting> readValues = new ObjectMapper().readValue(listofUnlawful,
							mapfloorobservType);

					for (InpsectionUnlawfulSubletting observationObject : readValues) {
						if (!observationObject.equals(null)) {
							observationObject.setInspectionRptId(inspectionReportTempDataEntry);
							observationObject.setUpdateTimestamp(updateTimestamp);
							observationObject.setRowUpdateBy(currentUsername);

							Response responseObservation = serviceInspectionReport
									.createInspectionUnlawfulList(observationObject);

						}
					}

				} catch (JsonParseException e) {
					logger.debug("Exception readvalue 1 " + e.getMessage());
					e.printStackTrace();
				} catch (JsonMappingException e) {
					logger.debug("Exception readvalue 2 " + e.getMessage());
					e.printStackTrace();
				} catch (IOException e) {
					logger.debug("Exception readvalue 3 " + e.getMessage());
					e.printStackTrace();
				}

			}
			List<InpsectionUnlawfulSubletting> inspectionUnlawful = serviceInspectionReport
					.getMbPTInspectionUnlawfulObj(inspectionRptId);

			model.addAttribute("inspectionUnlawful", inspectionUnlawful);
			return EomsUITiles.INSPECTIONREPORT_TEMP_VIEW.getTile();
		}

		logger.debug("User object null");
		redirectAttributes.addFlashAttribute("errorMsg", "INTERNAL_ERROR");
		return "redirect:" + UIActions.FORWARD_SLASH + UIActions.LOGIN;
	}

	@RequestMapping(value = {
			UIActions.FORWARD_SLASH + UIActions.EDIT_ROLE_INSPECTION_REPORT }, method = RequestMethod.POST)
	public String editInspectionRole(Model model, @RequestParam("verificationRemarks") String verificationRemarks,
			@RequestParam("forwardedTo") String forwardedTo, @RequestParam("inspectionRptId") int inspectionRptId,
			HttpServletRequest request) {
		logger.debug("Verification Mbpt report");

		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		serviceInspectionReport.updateStatusInspectionReport(inspectionRptId, "VERI");
		VerificationByDataEntryTemp mbptBreachReportVerification = new VerificationByDataEntryTemp();

		AdminUser currentUser = adminUserBD.getUserByUserName(currentUsername);

		mbptBreachReportVerification.setVerifiedBy(currentUsername);
		mbptBreachReportVerification.setVerifiedByTimestamp(updateTimestamp);

		mbptBreachReportVerification.setMbptreportId(inspectionRptId);
		mbptBreachReportVerification.setReportFormat("inspectionrepot");
		mbptBreachReportVerification.setVerificationRemarks(verificationRemarks);
		mbptBreachReportVerification.setForwadedTo(forwardedTo);

		serviceBreach.createBreachReportVerificationTemp(mbptBreachReportVerification);
		List<AdminUser> adminUserListObjMbpt = adminUserBD.getOfficerAuthorityMbpt();
		model.addAttribute("adminUserListObjMbpt", adminUserListObjMbpt);


		return "redirect:" + UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_REPORT_LIST_AS_PER_MBPT_FORMAT_TEMP;

	}

	@RequestMapping(value = { UIActions.FORWARD_SLASH
			+ UIActions.VIEW_INSPECTION_REPORT_LIST_AS_PER_MBPT_FORMAT_TEMP }, method = RequestMethod.POST)
	public String viewInspectionReportListAsPerMbPTFormatTemp(HttpServletRequest request, Model model,
			@RequestParam("inspectionRptId") int inspectionRptId) {
		InspectionReportTempDataEntry inspectionReportTempDataEntry = serviceInspectionReport
				.getMbPTInspectionReportObj(inspectionRptId);
		model.addAttribute("inspectionReportTempDataEntry", inspectionReportTempDataEntry);

		List<InspectionReportTempDataEntry> inspectionReportListObj = serviceInspectionReport
				.getInspectionReportAsPerMbPTFormatTempList();
		model.addAttribute("inspectionReportListObj", inspectionReportListObj);

		List<InspectionReportdocsTemp> inspectionReportDocTempObj = serviceInspectionReport
				.getinspectionReportDocsComTempObjList(inspectionReportTempDataEntry.getInspectionRptId());
		model.addAttribute("inspectionReportDocTempObj", inspectionReportDocTempObj);

		String currentUsername = currentUserName(request.getUserPrincipal());

		/* new */
		String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
		if (roleOfUser.equals("HO")) {
			List<AdminUser> adminUserForHO = adminUserBD.getOfficerAuthorityMbpt();
			model.addAttribute("adminUserListObjMbpt", adminUserForHO);
		}
		if (roleOfUser.equals("NO")) {
			List<AdminUser> adminUserForNO = adminUserBD.getOfficerAuthorityMbpt1();
			model.addAttribute("adminUserListObjMbpt", adminUserForNO);
		}
		if (roleOfUser.equals("DO")) {
			List<AdminUser> adminUserForDO = adminUserBD.getOfficerAuthorityMbptNO();
			model.addAttribute("adminUserListObjMbpt", adminUserForDO);
		}

		AdminUser currentUser = adminUserBD.getUserByUserName(currentUsername);

		model.addAttribute("currentUserName", currentUsername);
		List<VerificationByDataEntryTemp> leaseParticularsVerifyListTempObj = serviceInspectionReport
				.getinspectionreportVerifyListTempObjList(inspectionRptId);
		model.addAttribute("leaseParticularsVerifyListTempObj", leaseParticularsVerifyListTempObj);
		List<AdminUser> adminUserListObjMbpt1 = adminUserBD.getOfficerAuthorityMbpt1();
		model.addAttribute("adminUserListObjMbpt1", adminUserListObjMbpt1);
		List<AdminUser> hodUsers = adminUserBD.getHODUsers();
		for (AdminUser adminHod : hodUsers) {
			if (adminHod.getUsername().equals(currentUsername)) {
				model.addAttribute("hod", true);
				break;
			} else {
				model.addAttribute("hod", false);
			}
		}
		List<InpsectionUnlawfulSubletting> inspectionUnlawful = serviceInspectionReport
				.getMbPTInspectionUnlawfulObj(inspectionRptId);

		model.addAttribute("inspectionUnlawful", inspectionUnlawful);

		List<InspectionptObservationTemp> inspectionObservationsAsPerMbPTFormatTempObj = serviceInspectionReport
				.getInspectionObsList(inspectionRptId);
		model.addAttribute("inspectionObservationsAsPerMbPTFormatTempObj",
				inspectionObservationsAsPerMbPTFormatTempObj);
		return EomsUITiles.INSPECTIONREPORT_TEMP_VIEW.getTile();

	}

	@RequestMapping(value = { UIActions.FORWARD_SLASH
			+ UIActions.DELETE_INSPECTION_REPORT_LIST_AS_PER_MBPT_FORMAT_TEMP }, method = RequestMethod.POST)
	public String deleteSurveyReportList(@RequestParam("inspectionRptId") int inspectionRptId,
			HttpServletRequest request, Model model, @RequestParam("search") String search,
			@RequestParam("pageNum") int pageNum, @RequestParam("lengthPage") int lengthPage) {
		logger.debug("Inside deleteInspectionReportList ... " + inspectionRptId);

		int deleteInspectionReportList = serviceInspectionReport.deleteInspectionReportList(inspectionRptId);
		if (deleteInspectionReportList > 0) {
			List<InspectionReportTempDataEntry> inspectionReportListObj = serviceInspectionReport
					.getInspectionReportAsPerMbPTFormatTempList();
			model.addAttribute("inspectionReportListObj", inspectionReportListObj);

			logger.debug("Getting inspection list object size " + inspectionReportListObj.size());
			model.addAttribute("search", search);
			model.addAttribute("page", pageNum);
			model.addAttribute("length", lengthPage);
			return EomsUITiles.INSPECTION_MBPT_FORMAT_MBPT_LIST_TEMP.getTile();

		}
		InspectionReportTempDataEntry inspectionReportTempDataEntry = serviceInspectionReport
				.getMbPTInspectionReportObj(inspectionRptId);
		model.addAttribute("inspectionReportTempDataEntry", inspectionReportTempDataEntry);

		List<InspectionptObservationTemp> inspectionObservationsAsPerMbPTFormatTempObj = serviceInspectionReport
				.getInspectionObsList(inspectionRptId);
		// System.out.println("inspectionObservationsAsPerMbPTFormatTempObj :"
		// + inspectionObservationsAsPerMbPTFormatTempObj.toString());
		model.addAttribute("inspectionObservationsAsPerMbPTFormatTempObj",
				inspectionObservationsAsPerMbPTFormatTempObj);
		return EomsUITiles.INSPECTION_MBPT_FORMAT_MBPT_LIST_TEMP.getTile();

	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.EDIT_INSPECTION_REPORT_LIST_AS_PER_MBPT_FORMAT_TEMP, method = { RequestMethod.POST })
	public String editSurveyReport(HttpServletRequest request, Model model,
			@RequestParam("inspectionRptId") int inspectionRptId) {

		logger.debug("Inside editinspectionReport ... ");

		InspectionReportTempDataEntry inspectionReportTempDataEntry = serviceInspectionReport
				.getMbPTInspectionReportObj(inspectionRptId);
		model.addAttribute("inspectionReportTempDataEntry", inspectionReportTempDataEntry);
		// new
		List<InspectionReportdocsTemp> inspectionReportDocTempObj = serviceInspectionReport
				.getinspectionReportDocsComTempObjList(inspectionReportTempDataEntry.getInspectionRptId());
		model.addAttribute("inspectionReportDocTempObj", inspectionReportDocTempObj);
		List<InpsectionUnlawfulSubletting> inspectionUnlawful = serviceInspectionReport
				.getMbPTInspectionUnlawfulObj(inspectionRptId);
		model.addAttribute("save", true);
		model.addAttribute("inspectionUnlawful", inspectionUnlawful);
		List<InspectionptObservationTemp> inspectionObservationsAsPerMbPTFormatTempObj = serviceInspectionReport
				.getInspectionObsList(inspectionRptId);
		// System.out.println("inspectionObservationsAsPerMbPTFormatTempObj :"
		// + inspectionObservationsAsPerMbPTFormatTempObj.toString());
		model.addAttribute("inspectionObservationsAsPerMbPTFormatTempObj",
				inspectionObservationsAsPerMbPTFormatTempObj);
		model.addAttribute("update", true);
		return EomsUITiles.INSPECTION_REPORT_TEMP.getTile();

	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.UPDATE_INSPECTION_REPORT_LIST_AS_PER_MBPT_FORMAT_TEMP, method = { RequestMethod.POST })
	public String updateSurveyReport(HttpServletRequest request, Model model,
			@RequestParam("inspRptDocName") List<String> listofDocName, @RequestParam("file") MultipartFile[] files,
			@ModelAttribute("inspectionReportTempDataEntry") InspectionReportTempDataEntry inspectionReportTempDataEntryEdit,
			@RequestParam("listofUnlawful") String listofUnlawful) {

		logger.debug("Inside updateinspectionReport ... ");

		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		int inspectionRptId = inspectionReportTempDataEntryEdit.getInspectionRptId();
		inspectionReportTempDataEntryEdit.setUpdateBy(currentUsername);
		inspectionReportTempDataEntryEdit.setUpdateTimestamp(updateTimestamp);
		inspectionReportTempDataEntryEdit.setRowUpdateBy(currentUsername);
		inspectionReportTempDataEntryEdit.setCreatedBy(currentUsername);
		inspectionReportTempDataEntryEdit.setCreatedTimestamp(updateTimestamp);
		// inspectionReportTempDataEntryEdit.setFormStatus("Su");
		Response updateinspectionresponse = serviceInspectionReport
				.updateInspectionReport(inspectionReportTempDataEntryEdit);

		if (!files.equals(null)) {
			List<InspectionReportdocsTemp> inspectionDocList = new ArrayList<InspectionReportdocsTemp>();
			MultipartFile file;
			int i = 0;
			if (listofDocName.size() != 0) {
				for (String docName : listofDocName) {
					logger.debug(i + " Doc Name " + docName);
					// save the documents in database
					for (; i < files.length;) {
						file = files[i];
						if (!file.isEmpty()) {
							Response response = fileUploadDownload.uploadFileOnServer("InspectionReportTempDataEntry",
									inspectionReportTempDataEntryEdit.getInspectionRptId(), "1", file);
							logger.debug("response for file upload inspection docs " + response.isStatus() + " "
									+ response.getError());

							logger.debug("File size and doclist length " + !listofDocName.equals("null") + "    "
									+ files.length);

							if (response.isStatus()) {
								InspectionReportdocsTemp inspectionDocs = new InspectionReportdocsTemp();
								logger.debug("  File Checking divisionDocs " + file.getOriginalFilename());
								inspectionDocs.setInspReport(inspectionReportTempDataEntryEdit);
								inspectionDocs.setInspRptDocName(docName);
								// inspectionDocs.setActive(true);
								inspectionDocs.setRowUpdateBy(currentUsername);
								inspectionDocs.setDocLink(response.getError());
								inspectionDocs.setUpdateTimestamp(updateTimestamp);
								inspectionDocList.add(inspectionDocs);
								// logger.debug("Resultant inspection docs list " + inspectionDocList);
							}

						}
						i++;
						break;
					} // for loop file ends
				} // for loop docName ends
			} // if not null check

			Response responseDocs = serviceInspectionReport.createInspectionDocs(inspectionDocList);
			logger.debug("created DivisionDocs " + responseDocs.isStatus());

		}
		if (!listofUnlawful.equals("null")) {
			TypeReference<Collection<InpsectionUnlawfulSubletting>> mapfloorobservType = new TypeReference<Collection<InpsectionUnlawfulSubletting>>() {
			};
			try {
				Collection<InpsectionUnlawfulSubletting> readValues = new ObjectMapper().readValue(listofUnlawful,
						mapfloorobservType);
				// logger.debug("InpsectionUnlawfulSubletting readValues :" +
				// readValues.toString() + " Size "
				// + readValues.size());

				for (InpsectionUnlawfulSubletting observationObject : readValues) {
					observationObject.setInspectionRptId(inspectionReportTempDataEntryEdit);
					observationObject.setUpdateTimestamp(updateTimestamp);
					observationObject.setRowUpdateBy(currentUsername);
					// logger.debug("SurveyRptFloorObservation Single Obj ==> " +
					// observationObject.toString());

					Response responseObservation = serviceInspectionReport
							.createInspectionUnlawfulList(observationObject);

				}

			} catch (JsonParseException e) {
				logger.debug("Exception readvalue 1 " + e.getMessage());
				e.printStackTrace();
			} catch (JsonMappingException e) {
				logger.debug("Exception readvalue 2 " + e.getMessage());
				e.printStackTrace();
			} catch (IOException e) {
				logger.debug("Exception readvalue 3 " + e.getMessage());
				e.printStackTrace();
			}

		}

		List<InspectionptObservationTemp> inspectionObservationsAsPerMbPTFormatTempObj = serviceInspectionReport
				.getInspectionObsList(inspectionRptId);
		// System.out.println("inspectionObservationsAsPerMbPTFormatTempObj :"
		// + inspectionObservationsAsPerMbPTFormatTempObj.toString());
		model.addAttribute("inspectionObservationsAsPerMbPTFormatTempObj",
				inspectionObservationsAsPerMbPTFormatTempObj);

		return "redirect:" + UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_REPORT_LIST_AS_PER_MBPT_FORMAT_TEMP;

	}

	@RequestMapping(value = {
			UIActions.FORWARD_SLASH + UIActions.DOWNLOAD_INSPECTION_DATAENTRY_TEMP }, method = RequestMethod.POST)
	public String downloadUploadDocMbPTFormatTemp(@RequestParam("docLink") String docLink, Model model,
			HttpServletRequest request, HttpServletResponse response, HttpSession session) {
		logger.debug("In Download" + docLink);
		fileUploadDownload.downloadFileFromServer(docLink, response);
		return null;
	}

	@RequestMapping(value = {
			UIActions.FORWARD_SLASH + UIActions.APPROVAL_HOD_INSPECTION_REPORT }, method = RequestMethod.POST)
	public String hodApprovalInspection(Model model, @RequestParam("inspectionRptId") int inspectionRptId,
			HttpServletRequest request) {
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		serviceInspectionReport.updateStatusInspectionReport(inspectionRptId, "APPR");
		serviceInspectionReport.updateApprovalInspectionPart(currentUsername, updateTimestamp, inspectionRptId);
		return "redirect:" + UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_REPORT_LIST_AS_PER_MBPT_FORMAT_TEMP;
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_INSPECTION_DATAENTRY_TEMP, method = {
			RequestMethod.POST })
	public String deleteInspectionReportDoc(HttpServletRequest request, Model model,
			@RequestParam("inspectionRptId") int inspectionRptId, @RequestParam("inspRptDocId") long inspRptDocId) {

		logger.debug("Inside editinspectionReport ... ");
		serviceInspectionReport.deleteUploadedDoc(inspRptDocId);
		InspectionReportTempDataEntry inspectionReportTempDataEntry = serviceInspectionReport
				.getMbPTInspectionReportObj(inspectionRptId);
		model.addAttribute("inspectionReportTempDataEntry", inspectionReportTempDataEntry);
		// new
		List<InspectionptObservationTemp> inspectionObservationsAsPerMbPTFormatTempObj = serviceInspectionReport
				.getInspectionObsList(inspectionRptId);
		model.addAttribute("inspectionObservationsAsPerMbPTFormatTempObj",
				inspectionObservationsAsPerMbPTFormatTempObj);
		List<InpsectionUnlawfulSubletting> inspectionUnlawful = serviceInspectionReport
				.getMbPTInspectionUnlawfulObj(inspectionRptId);

		model.addAttribute("inspectionUnlawful", inspectionUnlawful);
		List<InspectionReportdocsTemp> inspectionReportDocTempObj = serviceInspectionReport
				.getinspectionReportDocsComTempObjList(inspectionReportTempDataEntry.getInspectionRptId());
		model.addAttribute("inspectionReportDocTempObj", inspectionReportDocTempObj);
		model.addAttribute("update", true);
		return EomsUITiles.INSPECTION_REPORT_TEMP.getTile();

	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.SAVE_INSPECTION_OBSERVATION_TEMP, method = RequestMethod.POST)
	public String addObservationAsPerMbPTPrevTemp(
			@ModelAttribute("inspectionObservationsAsPerMbPTFormatTemp") InspectionptObservationTemp inspectionObservationsAsPerMbPTFormatTemp,
			@ModelAttribute("inspectionReportTempDataEntry") InspectionReportTempDataEntry inspectionReportTempDataEntry,
			@RequestParam("inspectionRptId") int inspectionRptId, @RequestParam("tabName") String tabName,
			HttpServletRequest request, Model model, RedirectAttributes redirectAttributes) {

		logger.debug("Inside addObservationAsPerMbPTPrevTemp ");

		String subtye = inspectionObservationsAsPerMbPTFormatTemp.getBreachSubType();
		String[] subtyeArray = subtye.split(",");
		// System.out.println("subtyeArray :" + subtyeArray);
		if (inspectionObservationsAsPerMbPTFormatTemp.getMajorMinorBreach() == "Major"
				|| inspectionObservationsAsPerMbPTFormatTemp.getMajorMinorBreach().equals("Major")) {
			inspectionObservationsAsPerMbPTFormatTemp.setBreachSubType(subtyeArray[0]);
		} else if (inspectionObservationsAsPerMbPTFormatTemp.getMajorMinorBreach() == "Minor"
				|| inspectionObservationsAsPerMbPTFormatTemp.getMajorMinorBreach().equals("Minor")) {
			inspectionObservationsAsPerMbPTFormatTemp.setBreachSubType(subtyeArray[1]);
		}

		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		inspectionObservationsAsPerMbPTFormatTemp.setUpdateBy(currentUsername);
		inspectionObservationsAsPerMbPTFormatTemp.setUpdateTimestamp(updateTimestamp);
		inspectionObservationsAsPerMbPTFormatTemp.setCreatedBy(currentUsername);
		inspectionObservationsAsPerMbPTFormatTemp.setCreatedTimestamp(updateTimestamp);
		// inspectionObservationsAsPerMbPTFormatTemp.setRowUpdateBy(currentUsername);
		// int inspectionRptId =
		// serviceInspectionReport.createInspectionObservationDataEntry(inspectionObservationsAsPerMbPTFormatTemp);
		inspectionObservationsAsPerMbPTFormatTemp.setInspectionRptId(inspectionRptId);

		logger.debug("Response createInspectionReport " + inspectionRptId);

		if (tabName.equals("addObservartion")) {
			int inspectionRptId1 = serviceInspectionReport
					.createInspectionObservationDataEntry(inspectionObservationsAsPerMbPTFormatTemp);

		}
		InspectionReportTempDataEntry inspectionReportTempDataEntry1 = serviceInspectionReport
				.getInspectionReportDataEntryObs(inspectionRptId);
		model.addAttribute("inspectionReportTempDataEntry", inspectionReportTempDataEntry1);
		List<InspectionptObservationTemp> inspectionObservationsAsPerMbPTFormatTempObj = serviceInspectionReport
				.getInspectionObsList(inspectionRptId);
		// System.out.println("inspectionObservationsAsPerMbPTFormatTempObj :"
		// + inspectionObservationsAsPerMbPTFormatTempObj.toString());
		model.addAttribute("inspectionObservationsAsPerMbPTFormatTempObj",
				inspectionObservationsAsPerMbPTFormatTempObj);
		List<InpsectionUnlawfulSubletting> inspectionUnlawful = serviceInspectionReport
				.getMbPTInspectionUnlawfulObj(inspectionRptId);
		List<InspectionReportdocsTemp> inspectionReportDocTempObj = serviceInspectionReport
				.getinspectionReportDocsComTempObjList(inspectionReportTempDataEntry.getInspectionRptId());
		model.addAttribute("inspectionReportDocTempObj", inspectionReportDocTempObj);

		model.addAttribute("inspectionUnlawful", inspectionUnlawful);
		model.addAttribute("save", true);
		return EomsUITiles.INSPECTION_REPORT_TEMP.getTile();

	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.DELETE_INSPECTION_OBSERVATION_TEMP, method = RequestMethod.POST)
	public String deleteBreachObservationTemp(@RequestParam("inspectionObsId") int inspectionObsId,
			@RequestParam("inspectionRptId") int inspectionRptId, HttpServletRequest request, Model model) {

		logger.debug("inspectionObsId" + inspectionObsId);
		// int mbptBreachId =
		// serviceBreach.getBreachObservationsAsPerMbPTFormatTemp(inspectionObsId);

		int deleteInspectionReportList = serviceInspectionReport.deleteInspObservationTemp(inspectionObsId);

		List<InspectionptObservationTemp> inspectionObservationsAsPerMbPTFormatTempObj = serviceInspectionReport
				.getInspectionObsList(inspectionRptId);
		model.addAttribute("inspectionObservationsAsPerMbPTFormatTempObj",
				inspectionObservationsAsPerMbPTFormatTempObj);
		InspectionReportTempDataEntry inspectionReportTempDataEntry = serviceInspectionReport
				.getMbPTInspectionReportObj(inspectionRptId);
		model.addAttribute("inspectionReportTempDataEntry", inspectionReportTempDataEntry);
		// new
		if (!inspectionObservationsAsPerMbPTFormatTempObj.isEmpty()) {
			model.addAttribute("save", true);
		}
		List<InspectionReportdocsTemp> inspectionReportDocTempObj = serviceInspectionReport
				.getinspectionReportDocsComTempObjList(inspectionReportTempDataEntry.getInspectionRptId());
		model.addAttribute("inspectionReportDocTempObj", inspectionReportDocTempObj);
		// model.addAttribute("update", true);

		return EomsUITiles.INSPECTION_REPORT_TEMP.getTile();

	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.DELETE_INSPECTION_OBSERVATION, method = RequestMethod.POST)
	public String deleteInspectionObservation(@RequestParam("delete_Obs_id") Long delete_Obs_id,
			@RequestParam("inspectionRptId") Long inspRpt_Id, @RequestParam("observationType") String observationType,
			HttpServletRequest request, Model model, @RequestParam("view") String view,
			@RequestParam("unit_id") String unit_id) {

		logger.debug("In modify inspection report " + inspRpt_Id);

		// String unit_id1 = String.valueOf(unit_id);

		if (observationType.equals("encrment")) {
			String inspectionObservationTypeID = "inspRptEncroachmentId";
			observationType = "InspectionRptEncroachment";
			serviceInspectionReport.deleteObservation(delete_Obs_id, observationType, inspectionObservationTypeID);
		}
		if (observationType.equals("mobiletower")) {
			String inspectionObservationTypeID = "inspRptMobTowerId";
			observationType = "InspectionRptMobileTower";
			serviceInspectionReport.deleteObservation(delete_Obs_id, observationType, inspectionObservationTypeID);
		}

		if (observationType.equals("mortage")) {
			String inspectionObservationTypeID = "inspRptMtrgPermissionId";
			observationType = "InspectionRptMortagePermission";
			serviceInspectionReport.deleteObservation(delete_Obs_id, observationType, inspectionObservationTypeID);
		}

		if (observationType.equals("changeuser")) {
			String inspectionObservationTypeID = "inspRptChangeOfUseId";
			observationType = "InspectionRptChangeOfUse";
			serviceInspectionReport.deleteObservation(delete_Obs_id, observationType, inspectionObservationTypeID);
		}

		if (observationType.equals("constr")) {
			String inspectionObservationTypeID = "inspRptConstrId";
			observationType = "InspectionRptConstruction";
			serviceInspectionReport.deleteObservation(delete_Obs_id, observationType, inspectionObservationTypeID);
		}

		if (observationType.equals("sublet")) {
			String inspectionObservationTypeID = "inspRptSubletId";
			observationType = "InspectionRptSublet";
			serviceInspectionReport.deleteObservation(delete_Obs_id, observationType, inspectionObservationTypeID);
		}

		if (observationType.equals("assignment")) {
			String inspectionObservationTypeID = "inspRptAssignmentId";
			observationType = "InspectionRptAssignment";
			serviceInspectionReport.deleteObservation(delete_Obs_id, observationType, inspectionObservationTypeID);
		}

		if (observationType.equals("acunits")) {
			String inspectionObservationTypeID = "inspRptACUnitId";
			observationType = "InspectionRptACUnits";
			serviceInspectionReport.deleteObservation(delete_Obs_id, observationType, inspectionObservationTypeID);
		}

		if (observationType.equals("unrepair")) {
			String inspectionObservationTypeID = "insprepairsid";
			observationType = "InspRepairs";
			serviceInspectionReport.deleteObservation(delete_Obs_id, observationType, inspectionObservationTypeID);
		}

		if (observationType.equals("nonsub")) {
			String inspectionObservationTypeID = "inspsubmissionid";
			observationType = "InspectionRptNonSubmission";
			serviceInspectionReport.deleteObservation(delete_Obs_id, observationType, inspectionObservationTypeID);
		}

		if (view.equals("true")) {
			return "forward:" + UIActions.FORWARD_SLASH + UIActions.VIEW_INSPECTION_REPORT + "?inspection_Rpt_Id="
					+ inspRpt_Id;
		}
		// serviceInspectionReport.deleteObservation(delete_Obs_id,observationType ,
		// inspectionObservationTypeID);
		Inspection_Report inspectionRptObject = serviceInspectionReport.getInspectionReportSubTable(inspRpt_Id);
		// logger.debug("getting object " + inspectionRptObject.toString());
		/*
		 * if(inspectionRptObject.isMarkedBySurvey() == true) {
		 * model.addAttribute("makedbysurvey", true); } else
		 * if(inspectionRptObject.isMarkedBySurvey() == false)
		 * {model.addAttribute("makedbysurvey", false);}
		 **********/

		if (inspectionRptObject.isCreatedBySurvey() == true) {
			model.addAttribute("markedbysurvey", true);
		} else if (inspectionRptObject.isCreatedBySurvey() == false) {
			model.addAttribute("markedbysurvey", false);
		}

		model.addAttribute("update", true);
		// get logged in user id
		Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AdminUser adminUser = (AdminUser) auth;
		model.addAttribute("loggedInUserId", adminUser.getId());
		// model.addAttribute("inspRptReLoad", true);
		// get letout object
		Letout letout = serviceLetout.getLetout(inspectionRptObject.getLetout().getLetout_id());
		model.addAttribute("letoutObject", letout);

		List<BreachSubType> breachSubTypeListObj = serviceBreach.getBreachSubTypeList();
		model.addAttribute("breachSubTypeListObj", breachSubTypeListObj);

		// get plot list
		/*
		 * List<Plot> plotListObj = servicePlot.getPlotList();
		 * model.addAttribute("plotListObj",plotListObj);
		 * 
		 * // get letout list List<Letout> letoutListObj =
		 * serviceLetout.getLetoutList();
		 * model.addAttribute("letoutListObj",letoutListObj);
		 */
		// get division list
		List<Division> divisionListObj = serviceDivision.getDivisionList();
		model.addAttribute("divisionListObj", divisionListObj);

		/*
		 * List<AdminUser> adminUserList = adminUserBD.getNOUsers();
		 * model.addAttribute("adminUsersList", adminUserList);
		 * 
		 * List<AdminUser> adminUserHONOList = adminUserBD.getHODNOUsers();
		 * model.addAttribute("adminUsersListHONO", adminUserHONOList);
		 */
		// int unitId =
		// inspectionReport.getLetout().getPlot().getEstate().getUnit().getUnit_id();
		// String unit_id = String.valueOf(unitId);
		String currentUsername = currentUserName(request.getUserPrincipal());

		String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
		System.out.println("roleOfUser" + roleOfUser);
		String userList = "";
		if (roleOfUser.equals("DO")) {
			userList = "\'NO\'";
		} else if (roleOfUser.equals("NO")) {
			userList = "\'HO\',\'DO\'";
		} else if (roleOfUser.equals("HO")) {
			userList = "\'NO\'";
		}
		System.out.println("userList" + userList);
		logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
		List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList,
				String.valueOf(inspectionRptObject.getLetout().getPlot().getEstate().getUnit().getUnit_id()));

		System.err.println("list of ho  " + adminUserForHO.toString());

		logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
		model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
		// get sublet type list
		/*
		 * List<InspectionRptSubletType> inspRptSubletTypeList =
		 * serviceInspectionReport.getSubletTypeList();
		 * model.addAttribute("inspRptSubletTypeList",inspRptSubletTypeList);
		 */

		// get unauth construct type list
		/*
		 * List<InspectionRptUnauthConstrType> inspRptUnauthConstrType =
		 * serviceInspectionReport.getUnauthConstrType();
		 * model.addAttribute("inspRptUnauthConstrType",inspRptUnauthConstrType);
		 */

		// get insp rpt type list
		List<InspectionRptType> inspRptTypeList = serviceInspectionReport.getInspRptType();
		model.addAttribute("inspTypeListObj", inspRptTypeList);

		List<InspectionRptConstrType> inspConstrType = serviceInspectionReport.getConstrType();
		model.addAttribute("constrType", inspConstrType);

		model.addAttribute("inspectionRptObject", inspectionRptObject);
		model.addAttribute("inspRptDocs", inspectionRptObject.getInspreportDocs());
		model.addAttribute("inspRptRemark", inspectionRptObject.getInspreportRemarks());
		model.addAttribute("listOfPersonInformation", inspectionRptObject.getInspPersonAtSite());
		// model.addAttribute("inspRptSublet",
		// inspectionRptObject.getInspreportSublet());

		InspectionRptSublet inspSublet = new InspectionRptSublet();
		InspectionRptAssignment inspAssignment = new InspectionRptAssignment();
		InspectionRptChangeOfUse inspChangeOfUse = new InspectionRptChangeOfUse();
		InspectionRptACUnits inspACUnits = new InspectionRptACUnits();
		InspectionRptMobileTower inspMobileTower = new InspectionRptMobileTower();
		InspectionRptEncroachment inspEncroachment = new InspectionRptEncroachment();
		InspectionRptConstruction inspConstruction = new InspectionRptConstruction();
		InspectionRptMortagePermission inspMortagePermission = new InspectionRptMortagePermission();
		InspRepairs insrepairs = new InspRepairs();
		InspectionRptNonSubmission inspectionrptnonsub = new InspectionRptNonSubmission();

		model.addAttribute("inspectionreportsublet", inspSublet);
		model.addAttribute("inspectionreportassignment", inspAssignment);
		model.addAttribute("inspectionreportchangeofuse", inspChangeOfUse);
		model.addAttribute("inspectionreportacunit", inspACUnits);
		model.addAttribute("inspectionreportmobtower", inspMobileTower);
		model.addAttribute("inspectionreportencroachment", inspEncroachment);
		model.addAttribute("inspectionreportconstruction", inspConstruction);
		model.addAttribute("inspectionreportmortage", inspMortagePermission);
		model.addAttribute("inspectionreportunrepair", insrepairs);
		model.addAttribute("inspectionreportnonsubmission", inspectionrptnonsub);

		// List<InspectionRptSublet> subletList =
		// serviceInspectionReport.getSubletList(inspRpt_Id);
		// logger.debug("Length of list "+subletList.size());
		// logger.debug("sublet list " + inspectionRptObject.getInspreportSublet());
		model.addAttribute("inspSubletList", inspectionRptObject.getInspreportSublet());

		// logger.debug("assignment list " +
		// inspectionRptObject.getInspreportAssignment());
		model.addAttribute("inspRptAssign", inspectionRptObject.getInspreportAssignment());

		// logger.debug("cou list " + inspectionRptObject.getInspreportCOU());
		model.addAttribute("inspRptCOU", inspectionRptObject.getInspreportCOU());

		// logger.debug("cac unit list " + inspectionRptObject.getInspreportACUnit());
		model.addAttribute("inspRptACUnits", inspectionRptObject.getInspreportACUnit());

		// logger.debug("mobile tower list " +
		// inspectionRptObject.getInspreportMobTower());
		model.addAttribute("inspRptMobTower", inspectionRptObject.getInspreportMobTower());

		// logger.debug("encroachment list " + inspectionRptObject.getInspreportEncr());
		model.addAttribute("inspRptEncrment", inspectionRptObject.getInspreportEncr());

		// logger.debug("constr list " + inspectionRptObject.getInspreportConstr());
		model.addAttribute("inspRptConstr", inspectionRptObject.getInspreportConstr());

		// logger.debug("mortage list " +
		// inspectionRptObject.getInspreportMortageMgmt());
		model.addAttribute("inspRptMortage", inspectionRptObject.getInspreportMortageMgmt());

		// for encroachment
		List<InspectionRptEncroachmentType> encTypeList = serviceBreach.getEncTypeList();
		model.addAttribute("encTypeList", encTypeList);
		// for encroachment
		List<InspectionRptConstrType> constrTypeList = serviceInspectionReport.getConstrType();
		model.addAttribute("constrTypeList", constrTypeList);

		model.addAttribute("inspRptUnRepair",
				serviceInspectionReport.getInsprepair(inspectionRptObject.getInspection_Rpt_Id()));
		model.addAttribute("inspectionreportnonsubm",
				serviceInspectionReport.getInsnonsubmission(inspectionRptObject.getInspection_Rpt_Id()));

		List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
		model.addAttribute("docTypeList", docTypeList);
		model.addAttribute("unit_id", unit_id);

		return EomsUITiles.INSPECTION_REPORT.getTile();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.DELETE_INSPECTION_DATAENTRY_TEMP_UNLAWFUL_SETTLING, method = { RequestMethod.POST })
	public String deleteInspectionReportUnlawful(HttpServletRequest request, Model model,
			@RequestParam("inspectionRptId") int inspectionRptId,
			@RequestParam("inspRptUnlawfulId") int inspRptUnlawfulId) {

		logger.debug("Inside deleteInspectionReportUnlawful ... ");
		serviceInspectionReport.deleteUnlawfulInspection(inspRptUnlawfulId);
		InspectionReportTempDataEntry inspectionReportTempDataEntry = serviceInspectionReport
				.getMbPTInspectionReportObj(inspectionRptId);
		model.addAttribute("inspectionReportTempDataEntry", inspectionReportTempDataEntry);
		List<InpsectionUnlawfulSubletting> inspectionUnlawful = serviceInspectionReport
				.getMbPTInspectionUnlawfulObj(inspectionRptId);

		model.addAttribute("inspectionUnlawful", inspectionUnlawful);
		List<InspectionptObservationTemp> inspectionObservationsAsPerMbPTFormatTempObj = serviceInspectionReport
				.getInspectionObsList(inspectionRptId);
		model.addAttribute("inspectionObservationsAsPerMbPTFormatTempObj",
				inspectionObservationsAsPerMbPTFormatTempObj);
		// new
		List<InspectionReportdocsTemp> inspectionReportDocTempObj = serviceInspectionReport
				.getinspectionReportDocsComTempObjList(inspectionReportTempDataEntry.getInspectionRptId());
		model.addAttribute("inspectionReportDocTempObj", inspectionReportDocTempObj);
		// model.addAttribute("update", true);
		if (!inspectionObservationsAsPerMbPTFormatTempObj.isEmpty()) {
			model.addAttribute("save", true);
		}
		return EomsUITiles.INSPECTION_REPORT_TEMP.getTile();

	}

	/*
	 * @RequestMapping(value = { UIActions.FORWARD_SLASH +
	 * UIActions.DOWNLOAD_INSPECTION_REPORT_EXCELSHEET_AS_PER_MBPT_FORMAT_TEMP },
	 * method = RequestMethod.POST) public void downloadExcelSheet(Model model,
	 * HttpServletRequest request, HttpServletResponse response, HttpSession
	 * session) throws FileNotFoundException, IOException {
	 * 
	 * System.out.println("Hello ExcelSheet"); List<InspectionReportTempDataEntry>
	 * inspectionReportListObj = serviceInspectionReport
	 * .getInspectionReportTempList(); //FacesContext faces =
	 * FacesContext.getCurrentInstance();
	 * 
	 * for(int i=0;i<10;i++) {
	 * System.out.println(breachObservationsAsPerMbPTFormatTempObj.get(i).
	 * getMbptBreachId()); };
	 * 
	 * 
	 * 
	 * //Workbook wb = new XSSFWorkbook(); Workbook wb = new XSSFWorkbook();
	 * CreationHelper createHelper = wb.getCreationHelper(); Sheet sheet1 = (Sheet)
	 * wb.createSheet("new sheet");
	 * 
	 * 
	 * 
	 * 
	 * 
	 * Workbook workBook = new XSSFWorkbook(); XSSFSheet sheet = (XSSFSheet)
	 * workBook.createSheet("breach.xlsx"); //sheet.co
	 * 
	 * 
	 * int rowCount = 0;
	 * 
	 * for (InspectionReportTempDataEntry inspectionReportAsPerMbPTFormatTempObjList
	 * : inspectionReportListObj) { Row row = ((XSSFSheet)
	 * sheet).createRow(++rowCount); //
	 * writeBook(breachObservationsAsPerMbPTFormatTempObjList, row); Cell cell =
	 * row.createCell(1);
	 * 
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.);
	 * 
	 * cell = row.createCell(2);
	 * 
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.getBreachArea())
	 * ;
	 * 
	 * cell = row.createCell(3);
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.getBreachDesc())
	 * ; cell = row.createCell(4);
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.getBreachEDateT(
	 * )); cell = row.createCell(5);
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.getBreachSDateT(
	 * )); cell = row.createCell(6);
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.getBreachSubType
	 * ()); cell = row.createCell(7);
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.
	 * getFamilyTransferDate()); cell = row.createCell(8);
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.getRowUpdateBy()
	 * );
	 * 
	 * cell = row.createCell(9);
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.getUpdateBy());
	 * cell = row.createCell(10);
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.getMbptBreachId(
	 * )); cell = row.createCell(11);
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.
	 * getMbptBreachObservationId()); cell = row.createCell(12);
	 * cell.setCellValue(inspectionReportAsPerMbPTFormatTempObjList.
	 * getUpdateTimestamp());
	 * 
	 * } for (int rowNumber = 0; rowNumber < 1000; rowNumber++) {
	 * 
	 * XSSFRow row = sheet.createRow(rowNumber); for (int columnNumber = 0;
	 * columnNumber < 100; columnNumber++) { XSSFCell cell =
	 * row.createCell(columnNumber); cell.setCellValue("ROW " + rowNumber +
	 * " COLUMN " + columnNumber); } }
	 * 
	 * 
	 * if (workBook != null) {
	 * 
	 * //response = (HttpServletResponse) faces.getExternalContext() .getResponse();
	 * 
	 * response.reset(); response.setContentType("application/vns.ms-excel");
	 * response.setHeader("Content-Disposition",
	 * "attachment; filename=\"breach.xlsx");
	 * workBook.write(response.getOutputStream()); FileOutputStream out = new
	 * FileOutputStream("breach.xlsx"); workBook.close();
	 * 
	 * System.out.println("breach.xlsx written successfully ."); }
	 * 
	 * }
	 */

	@Secured(Permissions.ROLE_ADD_INSP_RPT)
	@RequestMapping(value = {
			UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_REPORT_NEW }, method = RequestMethod.GET)
	public String loadInspectionFormNew(HttpServletRequest request, Model model,
			@ModelAttribute InspectionReportNew Otherinspectionreport) {
		logger.info("Loading Inspection Form ");

		// --------------------------------------------------------------------------

		String currentUsername = currentUserName(request.getUserPrincipal());
		//int unitId = Otherinspectionreport.getEstate().getUnit().getUnit_id();
		//int unitId=	Objects.nonNull(Otherinspectionreport.getEstate().getUnit().getUnit_id())?0:Otherinspectionreport.getEstate().getUnit().getUnit_id();
//		String unit_id= String.valueOf(unitId);
		String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
		System.out.println("roleOfUser : "+ roleOfUser);
		String userList = "";
		
		if(roleOfUser.equals("DO")) {
			userList = "\'NO\'";			
		}
		else if(roleOfUser.equals("NO")) {
			userList = "\'HO\',\'DO\'";
		}
		else if(roleOfUser.equals("HO")) {
			userList = "\'NO\'";
		}
		System.out.println("userList"+userList);
		logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptProperty(userList);
			
			System.err.println("list of ho  "+adminUserForHO.toString());
			
			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
			System.out.println("List values in adminUsersListUnitWise1 : "+ adminUserForHO);

		// ---------------------------------------------------------------------------

		List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
		model.addAttribute("docTypeList", docTypeList);

		// get insp rpt type list
		List<InspectionRptType> inspRptTypeList = serviceInspectionReport.getInspRptType();
		model.addAttribute("inspTypeListObj", inspRptTypeList);
		
		//cmt list of mDepartment for custodian dropdown
		List<Department> departmentList = servicePlot.getDepartment();
		model.addAttribute("departmentListObj", departmentList);

		List<Division> estateListObj = ServiceEstate.getAllEstateList();
		model.addAttribute("estateListObj", estateListObj);
		System.out.println("this is a estatelistobj");

		model.addAttribute("Otherinspectionreport", Otherinspectionreport);

		return EomsUITiles.INSPECTION_REPORT_NEW.getTile();
	}

	@Secured(Permissions.ROLE_ADD_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.CREATE_OTHER_INSPECTION_REPORT, method = RequestMethod.POST)
	public String createOtherInspectionReport(
			@ModelAttribute("Otherinspectionreport") InspectionReportNew Otherinspectionreport,
			@RequestParam("listofDocName") String listofDocName,
			@RequestParam("listofInspRptPersonAtSite") String listofPersonInfo,
			@RequestParam("file") MultipartFile[] files, HttpServletRequest request, Model model) {

		logger.debug("listofPersonInfo " + listofPersonInfo);
		logger.debug("listofDocName " + listofDocName);
		
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		Otherinspectionreport.setUpdateBy(currentUsername);
		Otherinspectionreport.setUpdateTimestamp(updateTimestamp);
		Otherinspectionreport.setRowUpdateBy(currentUsername);
		Otherinspectionreport.setStatus("RG");

		Otherinspectionreport.setObservation_Date(Otherinspectionreport.getObservation_Date());
		logger.debug("get NO selected " + Otherinspectionreport.getAdminUser().getId());

		AdminUser au = new AdminUser();
		au.setId(Otherinspectionreport.getAdminUser().getId());
		Otherinspectionreport.setAdminUser(au);
		logger.debug("get admin id " + Otherinspectionreport.getAdminUser().getId());
		int inspRprId = serviceInspectionReport.createOtherInspectionReport(Otherinspectionreport);

		logger.debug("Response createInspectionReport " + inspRprId);
		Otherinspectionreport.setOtherInspectionRptId(inspRprId);

		if (!(listofPersonInfo.equals("null") || listofPersonInfo.equals(""))) {
			TypeReference<Collection<OtherInspectionRptPersonFoundAtSite>> mapType = new TypeReference<Collection<OtherInspectionRptPersonFoundAtSite>>() {
			};

			try {
				Collection<OtherInspectionRptPersonFoundAtSite> readValues1 = new ObjectMapper()
						.readValue(listofPersonInfo, mapType);
				logger.debug("InspectionRptPersonAtSite readValues :" + readValues1.toString() + " Size "
						+ readValues1.size());

				for (OtherInspectionRptPersonFoundAtSite inspObject : readValues1) {
					inspObject.setOtheInspectionReport(Otherinspectionreport);
					inspObject.setUpdateBy(currentUsername);
					inspObject.setUpdateTimestamp(updateTimestamp);
					// logger.debug("InspectionRptPersonAtSite Single Obj ==> " + inspObject);
					Response response = serviceInspectionReport.createInspPersonInfoOther(inspObject);
					logger.debug("After InspectionRptPersonAtSite object insert " + response.isStatus());

				}

			} catch (JsonParseException e) {
				logger.debug("Exception readvalue 1 " + e.getMessage());
				e.printStackTrace();
			} catch (JsonMappingException e) {
				logger.debug("Exception readvalue 2 " + e.getMessage());
				e.printStackTrace();
			} catch (IOException e) {
				logger.debug("Exception readvalue 3 " + e.getMessage());
				e.printStackTrace();
			}

		}

		logger.debug("Files No " + files.equals(null));

		TypeReference<Collection<OtherInspectionReportDocs>> mapType = new TypeReference<Collection<OtherInspectionReportDocs>>() {
		};
		logger.debug("File size and doclist length " + !listofDocName.equals("null") + "    " + files.length);

		if (!files.equals(null) && !listofDocName.equals("null")) {
			List<OtherInspectionReportDocs> inspReportDocList = new ArrayList<OtherInspectionReportDocs>();
			MultipartFile file;
			try {
				Collection<OtherInspectionReportDocs> readValues = new ObjectMapper().readValue(listofDocName, mapType);
				// logger.debug("InspectionReport_docs readValues :" + readValues.toString() + "
				// Size "
				// + readValues.size());
				int i = 0;

				for (OtherInspectionReportDocs inspDocObject : readValues) {
					// logger.debug(i + " InspDoc object " + inspDocObject);
					// save the documents in database
					for (; i < files.length;) {

						file = files[i];
						if (!file.isEmpty()) {

							Response response = fileUploadDownload.uploadFileOnServer("Other Inspection Report",
									inspRprId, "1", file);
							logger.debug("response for file upload inspection Report " + response.isStatus() + " "
									+ response.getError());

							if (response.isStatus()) {
								OtherInspectionReportDocs inspRptDocs = new OtherInspectionReportDocs();
								// file = files[i];
								logger.debug("  File Checking inspRptDocs " + file.getOriginalFilename());
								// System.out.println("File submitted "+i+" "+file.getName()+"
								// "+file.getOriginalFilename());
								inspRptDocs.setInspectionReportNew(Otherinspectionreport);
								inspRptDocs.setDocName(inspDocObject.getDocName());
								inspRptDocs.setDocType(inspDocObject.getDocType());
								inspRptDocs.setRowUpdateBy(currentUsername);
								inspRptDocs.setDocLink(response.getError());
								inspRptDocs.setUpdateTimestamp(updateTimestamp);
								// logger.debug("InspRptDocs object " + inspRptDocs.getInspDocTypeId() + " "
								// + inspRptDocs.toString());
								inspReportDocList.add(inspRptDocs);
								// logger.debug("Print list " + inspReportDocList);
							} // if response ends
						} // if file empty ends
						i++;
						break;
					} // for loop file ends
				} // for loop InspDoc obj ends
			} // try
			catch (JsonParseException e) {
				logger.debug("Exception readvalue 1 " + e.getMessage());
				e.printStackTrace();
			} catch (JsonMappingException e) {
				logger.debug("Exception readvalue 2 " + e.getMessage());
				e.printStackTrace();
			} catch (IOException e) {
				logger.debug("Exception readvalue 3 " + e.getMessage());
				e.printStackTrace();
			} // if list not null check
			Response responseOtherInspectionReportDoc = serviceInspectionReport
					.createInspOtherRptDocs(inspReportDocList);
			// logger.debug("created Docs " + responseCasualOccupationDocs.isStatus());

		} // if files null checking

		int inspection_Rpt_Id = Otherinspectionreport.getOtherInspectionRptId();
		model.addAttribute("inspection_Rpt_Id", inspection_Rpt_Id);
		
		
		notiService.saveNotification(adminUserBD.getAdminIdbyUsername(currentUsername),
	    		"Other Than Inspection Report","other than Insp Report Created",
	    		false,
	    		UIActions.FORWARD_SLASH + UIActions.VIEW_OTHER_INSPECTION_REPORT + "?inspection_Rpt_Id=" + inspection_Rpt_Id,
	    		currentUsername, "" );

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.VIEW_OTHER_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspection_Rpt_Id;

	}

	@Secured(Permissions.ROLE_VIEW_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.VIEW_OTHER_INSPECTION_REPORT, method = {
			RequestMethod.POST, RequestMethod.GET })
	public String viewOtherInspectionReport(@RequestParam("inspection_Rpt_Id") int otherInspectionRptId,
			HttpServletRequest request, Model model) {
		System.out.println("In view inspection report  " + otherInspectionRptId);

		InspectionReportNew inspectionReport = serviceInspectionReport
				.getOtherInspectionReportObj(otherInspectionRptId);
		model.addAttribute("inspectionReport", inspectionReport);
		if (inspectionReport != null) {
			// logger.debug("inspectionReport object " + inspectionReport.toString());

			// get logged in user id
			Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			AdminUser adminUser = (AdminUser) auth;
			model.addAttribute("loggedInUserId", adminUser.getId());
		}

		// get status details from master table
		List<Plot_status> plotstatusListObj = servicePlot.getPlotStatusList();
		model.addAttribute("statusListObj", plotstatusListObj);

//		List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
		List<OtherInspectionReportDocs> docTypeList = serviceInspectionReport.getOtherInspRptDocs(otherInspectionRptId);
		model.addAttribute("docTypeList", docTypeList);

		List<OtherInspectionReportDocs> OtherInspRptDocs = serviceInspectionReport
				.getOtherInspRptDocs(otherInspectionRptId);
		model.addAttribute("OtherInspRptDocs", OtherInspRptDocs);
		// System.out.println(OtherInspRptDocs.toString());

		String currentUsername = currentUserName(request.getUserPrincipal());
		int unitId = inspectionReport.getEstate().getUnit().getUnit_id();
		String unit_id = String.valueOf(unitId);
		String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
		System.out.println("roleOfUser" + roleOfUser);
		String userList = "";
		if (roleOfUser.equals("DO")) {
			userList = "\'NO\'";
		} else if (roleOfUser.equals("NO")) {
			userList = "\'HO\',\'DO\'";
		} else if (roleOfUser.equals("HO")) {
			userList = "\'NO\'";
		}
		System.out.println("userList" + userList);
		logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
		List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);

		System.err.println("list of ho  " + adminUserForHO.toString());

		logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
		model.addAttribute("adminUsersListUnitWise1", adminUserForHO);

		List<OtherInspectionRptPersonFoundAtSite> otherInspectionRptPersonFoundAtSite = serviceInspectionReport
				.getPersonInfoOtherList(otherInspectionRptId);
		model.addAttribute("otherInspectionRptPersonFoundAtSite", otherInspectionRptPersonFoundAtSite);
		System.out.println("otherInspectionRptPersonFoundAtSite" + otherInspectionRptPersonFoundAtSite.toString());
		return EomsUITiles.OTHERINSPECTIONREPORTVIEW.getTile();
	}

	@RequestMapping(value = { UIActions.FORWARD_SLASH + UIActions.DOWNLOAD_FILE_OTHER_INSPECTION_RPT }, method = {
			RequestMethod.POST })
	public String downloadFileOtherInspectionRpt(@RequestParam("docLink") String docLink, HttpServletRequest request,
			HttpServletResponse response, Model model) {

		logger.debug("in downloadFileOtherInspectionRpt");
		fileUploadDownload.downloadFileFromServer(docLink, response);
		return null;
	}

	@Secured(Permissions.ROLE_LIST_PLOT)
	@RequestMapping(value = {
			UIActions.FORWARD_SLASH + UIActions.LOAD_OTHER_THAN_INSPECTION_REPORT_LIST }, method = RequestMethod.GET)
	public String loadListOfPlot(HttpServletRequest request, Model model) {
		logger.info("Loading List Of inspection other Form ");
		// get division list
		List<Division> divisionListObj = serviceDivision.getDivisionList();
		model.addAttribute("divisionListObj", divisionListObj);

		// get logged in user id
		Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AdminUser adminUser = (AdminUser) auth;
		logger.debug("Get logged in user Id  " + adminUser.getId());
		model.addAttribute("loggedInUserId", adminUser.getId());
		// get plot list
		/*
		 * List<Plot> plotListObj = servicePlot.getPlotList();
		 * model.addAttribute("plotListObj",plotListObj);
		 */

		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		return EomsUITiles.OTHERINSPECTIONREPORTLIST.getTile();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.GET_OTHER_THAN_INSPECTION_LIST, method = RequestMethod.GET)
	public String getotherThanInspectionReportList(@RequestParam(value = "unitId") int unit_id,
			@RequestParam(value = "estateId") int estate_id, @RequestParam(value = "plotId") int plot_id,
			@RequestParam(value = "reportDate") @DateTimeFormat(iso = ISO.DATE) java.util.Date expectedReportDate,
			@RequestParam(value = "letoutId") int letoutId, @RequestParam(value = "isAll") boolean isAll, Model model,
			HttpServletRequest request, HttpServletResponse response, RedirectAttributes redirectAttributes,
			HttpSession session) throws Exception {
		/*
		 * java.sql.Date expectedReportsqlDate = new
		 * java.sql.Date(expectedReportDate.getTime());
		 */
		java.sql.Date expectedReportsqlDate;
		if (expectedReportDate != null) {
			expectedReportsqlDate = new java.sql.Date(expectedReportDate.getTime());
		} else {
			expectedReportsqlDate = null;
		}
		logger.debug("getInspectionList Filter Id " + unit_id + " " + estate_id + " " + plot_id + " " + isAll + " "
				+ letoutId + " " + expectedReportsqlDate);

		List<InspectionReportNew> inspRptListNewObj = new ArrayList<InspectionReportNew>();

		if (isAll) {
			// get insp rpt list
			List<InspectionReportNew> allInspRptListNewObj = serviceInspectionReport.getOtherThanInspRptList();
			model.addAttribute("inspRptListNewObj", allInspRptListNewObj);

		} /*
			 * else { List<Object[]> inspListObject =
			 * serviceInspectionReport.getInspListBasedOnFilter(unit_id, estate_id, plot_id,
			 * letoutId, expectedReportsqlDate); //
			 * logger.debug("inspListObject array received " + inspListObject.size()); //
			 * logger.debug("inspListObject array received " + inspListObject.toString());
			 * // System.out.println("inspListObject array received " + inspListObject);
			 * 
			 * if (inspListObject.size() != 0) { for (Object[] inspObj : inspListObject) {
			 * BigInteger res1 = (BigInteger) inspObj[0]; Date res2 = (Date) inspObj[1];
			 * String updateBy = (String) inspObj[2]; String res3 = (String) inspObj[3];
			 * Boolean res4 = (boolean) inspObj[4]; //
			 * System.out.println("inspListObject array received updateBy" + updateBy);
			 * String letoutName = (String) inspObj[5]; String plotRRNo = (String)
			 * inspObj[6]; String plotCode = (String) inspObj[7]; String estateName =
			 * (String) inspObj[8]; String unitCode = (String) inspObj[9];
			 * 
			 * // String updateBy = int adminId = (int) inspObj[10];
			 * logger.debug("admin ID"+adminId); // logger.debug(letoutName + " 2. " +
			 * plotRRNo + " 3. pc " + plotCode + " u code // " + unitCode); Letout letout =
			 * new Letout(); letout.setLetout_name(letoutName); Plot plot = new Plot();
			 * plot.setPlot_code(plotCode); plot.setPlot_rrNo(plotRRNo); Estate e = new
			 * Estate(); e.setEstate_name(estateName); Unit u = new Unit();
			 * u.setUnit_code(unitCode); e.setUnit(u); plot.setEstate(e);
			 * letout.setPlot(plot);
			 * 
			 * AdminUser admin = new AdminUser(); admin.setId(adminId);
			 * 
			 * AdminUser InspectionAdminUser =
			 * serviceInspectionReport.getAdminById(adminId); //
			 * logger.debug("inspRpt elements " + res1 + " " + res2 + " " + res3 + " " + //
			 * res4 + " " // + res1.longValue()); InspectionReportNew inspRpt = new
			 * InspectionReportNew(); inspRpt.setInspection_Rpt_Id(res1.longValue());
			 * inspRpt.setInspection_Date(res2); inspRpt.setStatus(res3);
			 * inspRpt.setIs_verified(res4); inspRpt.setLetout(letout);
			 * inspRpt.setAdminUser(InspectionAdminUser); inspRpt.setUpdateBy(updateBy);
			 * inspRptListNewObj.add(inspRpt);
			 * 
			 * JSONObject jsonObj = new JSONObject(); jsonObj.put("inspId",res1);
			 * jsonObj.put("inspDate",res2); jsonObj.put("inspStatus",res3);
			 * jsonObj.put("inspIsVerified",res4); jsonEstateArray.put(jsonObj);
			 * FinalJsonObj.put("reportobject",jsonEstateArray);
			 * 
			 * 
			 * } // for loop String uname = ""; String ename = ""; String pname = ""; String
			 * lname = ""; for (InspectionReportNew inspRpt : inspRptListNewObj) { lname =
			 * inspRpt.getLetout().getLetout_name(); logger.debug("1. " + lname); pname =
			 * inspRpt.getLetout().getPlot().getPlot_rrNo(); logger.debug("2. " + pname);
			 * ename = inspRpt.getLetout().getPlot().getEstate().getEstate_name();
			 * logger.debug("3. " + ename); uname =
			 * inspRpt.getLetout().getPlot().getEstate().getUnit().getUnit_code();
			 * logger.debug("4. " + uname); break; } logger.debug("lname " + lname +
			 * " pname " + pname + " ename " + ename + " uname " + uname); String finalLabel
			 * = "List of inspection report for "; if (letoutId != 0) {
			 * logger.debug("LetoutId Present"); finalLabel = finalLabel + "Letout " + lname
			 * + " "; } if (plot_id != 0) { logger.debug("PlotId Present"); finalLabel =
			 * finalLabel + "Plot " + pname + " "; } if (estate_id != 0) {
			 * logger.debug("EstateId Present"); finalLabel = finalLabel + "Estate " + ename
			 * + " "; } if (unit_id != 0) { logger.debug("UnitId Present");
			 * 
			 * finalLabel = finalLabel + "Unit " + uname + " "; } if (expectedReportsqlDate
			 * != null) { finalLabel = finalLabel + " on date " + expectedReportsqlDate;
			 * logger.debug("Final Label with date = " + finalLabel); }
			 * logger.debug("Final label = " + finalLabel); model.addAttribute("finalLabel",
			 * finalLabel); } // if //
			 * redirectAttributes.addFlashAttribute("inspRptListObj",inspRptListObj.toString
			 * ()); logger.debug("Getting inspection list object size " +
			 * inspRptListNewObj.size()); model.addAttribute("inspRptListObj",
			 * inspRptListNewObj);
			 * 
			 * }
			 */
		model.addAttribute("nolist", true);

		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		// redirectAttributes.addAttribute("unitListObj",unitListObj);
		// get logged in user id
		Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AdminUser adminUser = (AdminUser) auth;
		logger.debug("Get logged in user Id  " + adminUser.getId());
		model.addAttribute("loggedInUserId", adminUser.getId());
		// System.out.print("admonUSer==="+inspRptListObj.get(0).getAdminUser().getName());
		// model.addAttribute("adminNAmeadsds",inspRptListObj.get(0).getAdminUser().getName());
		return EomsUITiles.OTHERINSPECTIONREPORTLIST.getTile();

	}

	@Secured(Permissions.ROLE_EDIT_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.MODIFY_OTHER_INSPECTION_REPORT, method = RequestMethod.POST)
	public String modifyotherThanInspectionReportList(@RequestParam("inspection_Rpt_Id") int inspRpt_Id,
			HttpServletRequest request, Model model) {
		logger.debug("In modify inspection report " + inspRpt_Id);

		InspectionReportNew inspectionReport = serviceInspectionReport.getInspectionReportOtherSubTable(inspRpt_Id);
		logger.debug("modifyotherThanInspectionReportList" + inspectionReport.toString());

		/*
		 * if (inspectionReport.isCreatedBySurvey() == true) {
		 * model.addAttribute("markedbysurvey", true); } else if
		 * (inspectionReport.isCreatedBySurvey() == false) {
		 * model.addAttribute("markedbysurvey", false); }
		 */
		model.addAttribute("update", true);
		// get logged in user id
		Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AdminUser adminUser = (AdminUser) auth;
		model.addAttribute("loggedInUserId", adminUser.getId());
		// model.addAttribute("inspRptReLoad", true);
		// get letout object
		/*
		 * Letout letout =
		 * serviceLetout.getLetout(inspectionReport.getLetout().getLetout_id());
		 * model.addAttribute("letoutObject", letout);
		 */

		List<BreachSubType> breachSubTypeListObj = serviceBreach.getBreachSubTypeList();
		model.addAttribute("breachSubTypeListObj", breachSubTypeListObj);

		// get plot list
		/*
		 * List<Plot> plotListObj = servicePlot.getPlotList();
		 * model.addAttribute("plotListObj",plotListObj);
		 * 
		 * // get letout list List<Letout> letoutListObj =
		 * serviceLetout.getLetoutList();
		 * model.addAttribute("letoutListObj",letoutListObj);
		 */
		// get division list
		List<Division> divisionListObj = serviceDivision.getDivisionList();
		model.addAttribute("divisionListObj", divisionListObj);
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		List<Division> estateListObj = ServiceEstate.getAllEstateList();
		model.addAttribute("estateListObj", estateListObj);
		/*
		 * List<AdminUser> adminUserList = adminUserBD.getNOUsers();
		 * model.addAttribute("adminUsersList", adminUserList);
		 * 
		 * List<AdminUser> adminUserHONOList = adminUserBD.getHODNOUsers();
		 * model.addAttribute("adminUsersListHONO", adminUserHONOList);
		 */
		int unitId = inspectionReport.getEstate().getUnit().getUnit_id();
		int divId = inspectionReport.getEstate().getUnit().getDivision().getDivision_id();
		List<AdminUser> adminUserHONOList = adminUserBD.getNOHODUsersByMapping(unitId, divId);
		model.addAttribute("adminUsersListHONO", adminUserHONOList);

		List<AdminUser> adminUserListNO = adminUserBD.getNOUsersByMapping(unitId);
		// logger.debug("Admin Users List "+adminUserListNO.toString());
		model.addAttribute("adminUsersList", adminUserListNO);

		// get insp rpt type list
		/*
		 * List<InspectionRptType> inspRptTypeList =
		 * serviceInspectionReport.getInspRptType();
		 * model.addAttribute("inspTypeListObj", inspRptTypeList);
		 * 
		 * List<InspectionRptConstrType> inspConstrType =
		 * serviceInspectionReport.getConstrType(); model.addAttribute("constrType",
		 * inspConstrType);
		 */

		model.addAttribute("inspectionRptObject", inspectionReport);
		model.addAttribute("inspRptDocs", inspectionReport.getInspreportDocs());
		// model.addAttribute("inspRptRemark", inspectionReport.getInspreportRemarks());
		// model.addAttribute("listOfPersonInformation",
		// inspectionReport.getPerson_At_Site());
		// model.addAttribute("inspRptSublet",
		// inspectionRptObject.getInspreportSublet());
		List<InspectionDocType> docTypeList1 = serviceInspectionReport.getDocTypeList();
		model.addAttribute("docTypeList", docTypeList1);

		List<OtherInspectionReportDocs> docTypeList = serviceInspectionReport.getOtherInspRptDocs(inspRpt_Id);
		model.addAttribute("docTypeList1", docTypeList);
		model.addAttribute("Otherinspectionreport", inspectionReport);
		return EomsUITiles.INSPECTION_REPORT_NEW.getTile();

	}

	@Secured(Permissions.ROLE_VERIFY_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.VERIFY_OTHER_INSPECTION_REPORT, method = RequestMethod.POST)
	public String verifyotherInspectionReport(@RequestParam("inspection_Rpt_Id") int inspRpt_Id,
			@RequestParam("remark") String remark, @RequestParam("hodId") Integer hodId, HttpServletRequest request,
			Model model, HttpSession session) {

		logger.debug("In verify inspection report " + inspRpt_Id);
		System.out.println("In verify inspection report " + inspRpt_Id);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String formatteddate = CurrentDateFormat.getCurrentDate();

		logger.debug("today's formatted date " + formatteddate);
		String currentUsername = currentUserName(request.getUserPrincipal());
		logger.debug("verified by " + currentUsername);
		InspectionReportNew inspectionReport = serviceInspectionReport.getOtherInspectionReportObj(inspRpt_Id);
		inspectionReport.setVerifiedReturnTimestamp(updateTimestamp);
		inspectionReport.setIs_verified(true);
		inspectionReport.setStatus("V");
		inspectionReport.setVerifiedReturnBy(currentUsername);
		inspectionReport.setRowUpdateBy(currentUsername);
		AdminUser adminUser = new AdminUser();
		adminUser.setId(hodId);
		inspectionReport.setAdminUser(adminUser);

		Response verifyResponse = serviceInspectionReport.updateOtherInspectionReport(inspectionReport);
		logger.debug("Insp Rpt modify is_verified as true " + verifyResponse.isStatus());

		if (!remark.isEmpty()) {
			String prepareRemark = " Date: " + formatteddate + " User: " + currentUsername + " <br>Remark: " + remark
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			// inspectionRptRemarks.setInspReport(inspectionReport);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);

			// logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		int unitId = inspectionReport.getEstate().getUnit().getUnit_id();
		String unit_id = String.valueOf(unitId);
		String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
		System.out.println("roleOfUser" + roleOfUser);
		String userList = "";
		if (roleOfUser.equals("DO")) {
			userList = "\'NO\'";
		} else if (roleOfUser.equals("NO")) {
			userList = "\'HO\',\'DO\'";
		} else if (roleOfUser.equals("HO")) {
			userList = "\'NO\'";
		}
		System.out.println("userList" + userList);
		logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
		List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);

		System.err.println("list of ho  " + adminUserForHO.toString());

		logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
		model.addAttribute("adminUsersListUnitWise1", adminUserForHO);

		if (verifyResponse.isStatus()) {
			// get Inspection_Report object;
			InspectionReportNew inspObject = serviceInspectionReport.getOtherInspectionReport(inspRpt_Id);
			Response emailresponse = mailer.notifyAuthorisedPerson(inspObject.getAdminUser().getEmail(),
					inspObject.getAdminUser().getName(), "Inspection Report",
					inspObject.getInspection_Date().toString(), inspObject.getStatus(),null);
			// logger.debug("email sendig after verify " + emailresponse);
		}

		// get insp rpt list
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);

		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		request.setAttribute("resultMsg", "inspection_verified_successfully");

		return EomsUITiles.OTHERINSPECTIONREPORTLIST.getTile();

	}

	@Secured(Permissions.ROLE_APPRV_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.APPROVE_OTHER_INSPECTION_REPORT, method = RequestMethod.POST)
	public String approveotherInspectionReport(@RequestParam("inspection_Rpt_Id") int inspRpt_Id,
			@RequestParam("remark") String remark, HttpServletRequest request, Model model) {
		logger.debug("In approve insp rept " + inspRpt_Id);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String formatteddate = CurrentDateFormat.getCurrentDate();
		logger.debug("today's formatted date " + formatteddate);
		String currentUsername = currentUserName(request.getUserPrincipal());
		logger.debug("update by " + currentUsername);

		InspectionReportNew inspectionReport = serviceInspectionReport.getOtherInspectionReportObj(inspRpt_Id);
		inspectionReport.setApproveRejectTimestamp(updateTimestamp);
		inspectionReport.setApproveRejectBy(currentUsername);
		inspectionReport.setStatus("A");
		inspectionReport.setRowUpdateBy(currentUsername);

		Response approveResponse = serviceInspectionReport.updateOtherInspectionReport(inspectionReport);
		// logger.debug("Inspection Rpt modify status as Approved " +
		// approveinsprptresponse.isStatus());

		if (!remark.isEmpty()) {
			String prepareRemark = " Date: " + formatteddate + " User: " + currentUsername + " <br>Remark: " + remark
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			// inspectionRptRemarks.setInspReport(inspectionReport);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);

			// logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		// get insp rpt list
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);
		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		request.setAttribute("resultMsg", "inspection_approved_successfully");
		return EomsUITiles.OTHERINSPECTIONREPORTLIST.getTile();

	}

	@Secured(Permissions.ROLE_RETRN_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.RETURN_OTHER_INSPECTION_REPORT, method = RequestMethod.POST)
	public String returnotherInspectionReport(@RequestParam("inspection_Rpt_Id") int inspRpt_Id,
			@RequestParam("remark") String remark, HttpServletRequest request, Model model) {
		logger.debug("In return insp rept " + inspRpt_Id);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String formatteddate = CurrentDateFormat.getCurrentDate();
		logger.debug("today's formatted date " + formatteddate);
		String currentUsername = currentUserName(request.getUserPrincipal());
		logger.debug("update by " + currentUsername);

		InspectionReportNew inspectionReport = serviceInspectionReport.getOtherInspectionReportObj(inspRpt_Id);
		inspectionReport.setVerifiedReturnTimestamp(updateTimestamp);
		inspectionReport.setVerifiedReturnBy(currentUsername);
		inspectionReport.setStatus("RT");
		inspectionReport.setRowUpdateBy(currentUsername);

		Response returnResponse = serviceInspectionReport.updateOtherInspectionReport(inspectionReport);
		// logger.debug("Inspection Rpt modify status as Returned " +
		// returninsprptresponse.isStatus());

		if (!remark.isEmpty()) {
			String prepareRemark = " Date: " + formatteddate + " User: " + currentUsername + " <br>Remark: " + remark
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			// inspectionRptRemarks.setInspReport(inspectionRpt);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);

			// logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		int unitId = inspectionReport.getEstate().getUnit().getUnit_id();
		String unit_id = String.valueOf(unitId);
		String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
		System.out.println("roleOfUser" + roleOfUser);
		String userList = "";
		if (roleOfUser.equals("DO")) {
			userList = "\'NO\'";
		} else if (roleOfUser.equals("NO")) {
			userList = "\'HO\',\'DO\'";
		} else if (roleOfUser.equals("HO")) {
			userList = "\'NO\'";
		}
		System.out.println("userList" + userList);
		logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
		List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);

		System.err.println("list of ho  " + adminUserForHO.toString());

		logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
		model.addAttribute("adminUsersListUnitWise1", adminUserForHO);

		// get insp rpt list
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);
		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		return EomsUITiles.OTHERINSPECTIONREPORTLIST.getTile();

	}

	@Secured(Permissions.ROLE_REJCT_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.REJECT_OTHER_INSPECTION_REPORT, method = RequestMethod.POST)
	public String rejectotherInspectionReport(@RequestParam("inspection_Rpt_Id") int inspRpt_Id,
			@RequestParam("remark") String remark, @RequestParam("noId") Integer noId, HttpServletRequest request,
			Model model) {
		logger.debug("In reject insp rept " + inspRpt_Id);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String formatteddate = CurrentDateFormat.getCurrentDate();
		logger.debug("today's formatted date " + formatteddate);
		String currentUsername = currentUserName(request.getUserPrincipal());
		logger.debug("update by " + currentUsername);

		InspectionReportNew inspectionReport = serviceInspectionReport.getOtherInspectionReportObj(inspRpt_Id);
		inspectionReport.setApproveRejectTimestamp(updateTimestamp);
		inspectionReport.setApproveRejectBy(currentUsername);
		inspectionReport.setStatus("RJ");
		inspectionReport.setRowUpdateBy(currentUsername);

		AdminUser adminUser = new AdminUser();
		adminUser.setId(noId);
		inspectionReport.setAdminUser(adminUser);

		Response rejectinsprptresponse = serviceInspectionReport.updateOtherInspectionReport(inspectionReport);
		logger.debug("Inspection Rpt  modify status as Rejected " + rejectinsprptresponse.isStatus());

		if (!remark.isEmpty()) {
			String prepareRemark = " Date: " + formatteddate + " User: " + currentUsername + " <br>Remark: " + remark
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			// inspectionRptRemarks.setInspReport(inspectionRpt);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);

			// logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		if (rejectinsprptresponse.isStatus()) {
			// get Inspection_Report object;
			InspectionReportNew inspObject = serviceInspectionReport.getOtherInspectionReport(inspRpt_Id);
			Response emailresponse = mailer.notifyAuthorisedPerson(inspObject.getAdminUser().getEmail(),
					inspObject.getAdminUser().getName(), "Inspection Report",
					inspObject.getInspection_Date().toString(), inspObject.getStatus(),null);
			// logger.debug("email sendig after reject " + emailresponse);
		}
		// get insp rpt list
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);
		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		return EomsUITiles.OTHERINSPECTIONREPORTLIST.getTile();

	}

	@Secured(Permissions.ROLE_EDIT_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.UPDATE_OTHER_INSPECTION_REPORT, method = RequestMethod.POST)
	public String updateotherThanInspectionReportList(
			@ModelAttribute("inspectionreport") InspectionReportNew inspectionReport, HttpSession session,
			HttpServletRequest request, Model model, @RequestParam("file") MultipartFile[] files,
			@RequestParam("listofDocName") String listofDocName,
			@RequestParam("listofInspRptPersonAtSite") String listofPersonInfo,
			@RequestParam(value = "Remarks") String remarks) {
		logger.debug("In update insp Report " + inspectionReport.getOtherInspectionRptId());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String currentUsername = currentUserName(request.getUserPrincipal());
		logger.debug("update by " + currentUsername);
		AdminUser admin = adminUserBD.getUserByUserName(currentUsername);
		int loggedInAdminId = admin.getId();
		AdminRole loggedInAdminRole = adminUserBD.getAdminRoleByAdminId(loggedInAdminId);
		logger.debug(" loggedInAdminId " + loggedInAdminRole.getRoleId());

		InspectionReportNew inspectionRptDB = serviceInspectionReport
				.getOtherInspectionReport(inspectionReport.getOtherInspectionRptId());

		inspectionRptDB.setInspection_Date(inspectionReport.getInspection_Date());

		// inspectionRptDB.setInspRptType(inspRptType);
		// inspectionRptDB.setOccupantAvailable(inspectionReport.getOccupantAvailable());
		/*
		 * inspectionReport.setStatus(inspectionRptDB.getStatus());
		 * //inspectionReport.setRemarks(inspectionRptDB.getRemarks());
		 * inspectionReport.setVerifiedReturnBy(inspectionRptDB.getVerifiedReturnBy());
		 * inspectionReport.setVerifiedReturnTimestamp(inspectionRptDB.
		 * getVerifiedReturnTimestamp());
		 * inspectionReport.setIs_verified(inspectionRptDB.isIs_verified());
		 * inspectionReport.setApproveRejectBy(inspectionRptDB.getApproveRejectBy());
		 * inspectionReport.setApproveRejectTimestamp(inspectionRptDB.
		 * getApproveRejectTimestamp());
		 */

		inspectionRptDB.setUpdateBy(currentUsername);
		inspectionRptDB.setUpdateTimestamp(updateTimestamp);
		inspectionRptDB.setRowUpdateBy(currentUsername);
		if (!loggedInAdminRole.getRoleId().equals("HO")) {
			inspectionReport.setStatus("RG");
			inspectionReport.setIs_verified(false);

			AdminUser adminUser = new AdminUser();
			// logger.debug("update by " + adminUser);
			adminUser.setId(inspectionReport.getAdminUser().getId());
			logger.debug("admin id " + inspectionReport.getAdminUser().getId());
			inspectionRptDB.setAdminUser(adminUser);
			logger.debug("update by adminId " + adminUser.getId());
		} else {
			inspectionReport.setStatus("V");
			inspectionReport.setIs_verified(true);

		}
		/*
		 * AdminUser adminUser = new AdminUser();
		 * adminUser.setId(inspectionReport.getAdminUser().getId());
		 * inspectionRptDB.setAdminUser(adminUser);
		 */

		// logger.debug("Insp Rpt in DB after copy property: " + inspectionRptDB);
		Response updateinsprptresponse = serviceInspectionReport.updateOtherInspectionReport(inspectionRptDB);
		logger.debug("In updateInspectionReport modify record  " + updateinsprptresponse.isStatus());

		if (!remarks.isEmpty()) {
			String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: " + remarks
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			// inspectionRptRemarks.setInspReport(inspectionRptDB);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);

			// logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		if (!listofPersonInfo.equals("null")) {
			TypeReference<Collection<InspectionRptPersonAtSite>> mapType = new TypeReference<Collection<InspectionRptPersonAtSite>>() {
			};

			try {
				Collection<InspectionRptPersonAtSite> readValues1 = new ObjectMapper().readValue(listofPersonInfo,
						mapType);
				// logger.debug("InspectionRptPersonAtSite readValues :" +
				// readValues1.toString() + " Size "
				// + readValues1.size());

				for (InspectionRptPersonAtSite inspObject : readValues1) {
					// inspObject.setInspectionReport(inspectionReport);
					inspObject.setUpdateBy(currentUsername);
					inspObject.setUpdateTimestamp(updateTimestamp);
					inspObject.setRowUpdateBy(currentUsername);
					inspObject.setActive(true);
					// logger.debug("InspectionRptPersonAtSite Single Obj ==> " + inspObject);
					Response response = serviceInspectionReport.createInspPersonInfo(inspObject);
					logger.debug("After InspectionRptPersonAtSite object insert " + response.isStatus());

				}

			} catch (JsonParseException e) {
				logger.debug("Exception readvalue 1 " + e.getMessage());
				e.printStackTrace();
			} catch (JsonMappingException e) {
				logger.debug("Exception readvalue 2 " + e.getMessage());
				e.printStackTrace();
			} catch (IOException e) {
				logger.debug("Exception readvalue 3 " + e.getMessage());
				e.printStackTrace();
			}

		} // if checking null

		TypeReference<Collection<InspectionReport_docs>> mapType = new TypeReference<Collection<InspectionReport_docs>>() {
		};
		logger.debug("File size and doclist length " + !listofDocName.equals("null") + "    " + files.length);

		if (!files.equals(null) && !listofDocName.equals("null")) {
			List<OtherInspectionReportDocs> inspReportDocList = new ArrayList<OtherInspectionReportDocs>();
			MultipartFile file;
			try {
				Collection<OtherInspectionReportDocs> readValues = new ObjectMapper().readValue(listofDocName, mapType);
				// logger.debug(
				// "InspectionReport_docs readValues :" + readValues.toString() + " Size " +
				// readValues.size());
				int i = 0;

				for (OtherInspectionReportDocs inspDocObject : readValues) {
					logger.debug(i + " InspDoc object " + inspDocObject);
					// save the documents in database
					for (; i < files.length;) {

						file = files[i];
						if (!file.isEmpty()) {

							Response response = fileUploadDownload.uploadFileOnServer("Inspection Report",
									Math.toIntExact(inspectionRptDB.getOtherInspectionRptId()),
									inspDocObject.getDocType(), file);
							logger.debug("response for file upload inspection Report " + response.isStatus() + " "
									+ response.getError());

							if (response.isStatus()) {
								OtherInspectionReportDocs inspRptDocs = new OtherInspectionReportDocs();
								// file = files[i];
								logger.debug("  File Checking inspRptDocs " + file.getOriginalFilename());
								// System.out.println("File submitted "+i+" "+file.getName()+"
								// "+file.getOriginalFilename());
								inspRptDocs.setInspectionReportNew(inspectionReport);
								inspRptDocs.setDocName(inspDocObject.getDocName());
								inspRptDocs.setDocType(inspDocObject.getDocType());
								inspRptDocs.setRowUpdateBy(currentUsername);
								inspRptDocs.setRowUpdateBy(currentUsername);
								inspRptDocs.setDocLink(response.getError());
								inspRptDocs.setUpdateTimestamp(updateTimestamp);
								// logger.debug("InspRptDocs object " + inspRptDocs.toString());
								inspReportDocList.add(inspRptDocs);
								// logger.debug("Print list " + inspReportDocList);
							} // if response ends
						} // if file empty ends
						i++;
						break;
					} // for loop file ends
				} // for loop InspDoc obj ends
			} // try
			catch (JsonParseException e) {
				logger.debug("Exception readvalue 1 " + e.getMessage());
				e.printStackTrace();
			} catch (JsonMappingException e) {
				logger.debug("Exception readvalue 2 " + e.getMessage());
				e.printStackTrace();
			} catch (IOException e) {
				logger.debug("Exception readvalue 3 " + e.getMessage());
				e.printStackTrace();
			}
			Response responseInspRptDocs = serviceInspectionReport.createInspOtherRptDocs(inspReportDocList);
			logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());

		}

//		TypeReference<Collection<InspectionReport_docs>> mapType = new TypeReference<Collection<InspectionReport_docs>>() {
//		};
//		logger.debug("File size and doclist length " + !listofDocName.equals("null") + "    " + files.length);
//
//		if (!files.equals(null) && !listofDocName.equals("null")) {
//			List<InspectionReport_docs> inspReportDocList = new ArrayList<InspectionReport_docs>();
//			MultipartFile file;
//			try {
//				Collection<InspectionReport_docs> readValues = new ObjectMapper().readValue(listofDocName, mapType);
//				// logger.debug(
//				// "InspectionReport_docs readValues :" + readValues.toString() + " Size " +
//				// readValues.size());
//				int i = 0;
//
//				for (InspectionReport_docs inspDocObject : readValues) {
//					logger.debug(i + " InspDoc object " + inspDocObject);
//					// save the documents in database
//					for (; i < files.length;) {
//
//						file = files[i];
//						if (!file.isEmpty()) {
//
//							Response response = fileUploadDownload.uploadFileOnServer("Inspection Report",
//									Math.toIntExact(inspectionRptDB.getOtherInspectionRptId()),
//									Integer.toString(inspDocObject.getInspDocTypeId()), file);
//							logger.debug("response for file upload inspection Report " + response.isStatus() + " "
//									+ response.getError());
//
//							if (response.isStatus()) {
//								InspectionReport_docs inspRptDocs = new InspectionReport_docs();
//								// file = files[i];
//								logger.debug("  File Checking inspRptDocs " + file.getOriginalFilename());
//								// System.out.println("File submitted "+i+" "+file.getName()+"
//								// "+file.getOriginalFilename());
//							//	inspRptDocs.setInspReport(inspectionReport);
//								inspRptDocs.setInspRptDocName(inspDocObject.getInspRptDocName());
//								inspRptDocs.setInspDocTypeId(inspDocObject.getInspDocTypeId());
//								inspRptDocs.setRowUpdateBy(currentUsername);
//								inspRptDocs.setUpdateBy(currentUsername);
//								inspRptDocs.setDocLink(response.getError());
//								inspRptDocs.setUpdateTimestamp(updateTimestamp);
//								// logger.debug("InspRptDocs object " + inspRptDocs.toString());
//								inspReportDocList.add(inspRptDocs);
//								// logger.debug("Print list " + inspReportDocList);
//							} // if response ends
//						} // if file empty ends
//						i++;
//						break;
//					} // for loop file ends
//				} // for loop InspDoc obj ends
//			} // try
//			catch (JsonParseException e) {
//				logger.debug("Exception readvalue 1 " + e.getMessage());
//				e.printStackTrace();
//			} catch (JsonMappingException e) {
//				logger.debug("Exception readvalue 2 " + e.getMessage());
//				e.printStackTrace();
//			} catch (IOException e) {
//				logger.debug("Exception readvalue 3 " + e.getMessage());
//				e.printStackTrace();
//			}
//			Response responseInspRptDocs = serviceInspectionReport.createInspRptDocs(inspReportDocList);
//			logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
//
//		}
		// add method to update files
		if (inspectionReport != null) {
			// logger.debug("inspObject admin " + inspObject.getAdminUser().toString());
			Response emailresponse = mailer.notifyAuthorisedPerson(inspectionReport.getAdminUser().getEmail(),
					inspectionReport.getAdminUser().getName(), "Inspection Report",
					inspectionReport.getInspection_Date().toString(), inspectionReport.getStatus(),null);
			logger.debug("email sendig after registration " + emailresponse);
		}

		int inspRptId = inspectionReport.getOtherInspectionRptId();
		return "forward:" + UIActions.FORWARD_SLASH + UIActions.VIEW_OTHER_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptId;// return EomsUITiles.INSPECTION_REPORT.getTile();

	}

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.GET_NODAL_OFFICER_LIST_INSPECTIONOTHER, method = RequestMethod.POST)
	public @ResponseBody String getAdminListOtherThanInspection(@RequestParam int unitId, @RequestParam int divId,
			@RequestParam int typeOfNOHO, HttpServletRequest request, Model model) { // getNodalOfficer
		logger.debug("In check unit id " + unitId + "  " + divId + " " + typeOfNOHO);
		List<AdminUser> adminUserList;
		JSONObject FinalJsonObj = new JSONObject();
		String currentUsername = currentUserName(request.getUserPrincipal());
		System.out.println("currentUsername" + currentUsername);

		String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
		String userList = "";
		if (roleOfUser.equals("DO")) {
			userList = "\'NO\'";
		} else if (roleOfUser.equals("NO")) {
			userList = "\'HO\',\'DO\'";
		} else if (roleOfUser.equals("HO")) {
			userList = "\'NO\'";
		}
		List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList,
				String.valueOf(unitId));

		logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
		FinalJsonObj.put("NoList", adminUserForHO);
		return FinalJsonObj.toString();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GET_COMMENCEMENT_DATE, method = { RequestMethod.GET,
			RequestMethod.POST })
	public @ResponseBody String getCommencementDate(@RequestParam("letout_Id") String letout_Id,
			HttpServletRequest request, HttpServletResponse response, RedirectAttributes redirectAttributes,
			HttpSession session) throws Exception {
		logger.debug("in getletoutarea " + letout_Id);

		List<String> Cdate = serviceInspectionReport.getCommencementDate(letout_Id);
		System.out.println(Cdate.toString());
		System.out.println(letout_Id.toString());
		JSONObject finalObject = new JSONObject();
		if (Cdate != null) {
			finalObject.put("Cdate", Cdate);
		} else {
			finalObject.put("letoutArea", "null");
		}
		logger.debug("letoutArea " + Cdate);

		return finalObject.toString();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GET_PREVIOUS_OBSERVATIONS, method = { RequestMethod.GET,
			RequestMethod.POST })
	public @ResponseBody String getPreviousObservations(@RequestParam("letout_Id") String letout_Id,
			HttpServletRequest request, HttpServletResponse response, RedirectAttributes redirectAttributes,
			HttpSession session) throws Exception {
		logger.debug("in getletoutarea " + letout_Id);

		List<String> pObservations = serviceInspectionReport.getPreviousObservation(letout_Id);
		// System.out.println(pObservations.toString());
		System.out.println(letout_Id.toString());
		JSONObject finalObject = new JSONObject();
		if (pObservations != null) {
			finalObject.put("PreviousObservations", pObservations);
		} else {
			finalObject.put("pobservations", "null");
		}
		logger.debug("pobservations " + pObservations);

		return finalObject.toString();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GET_PREVIOUS_BREACHES, method = { RequestMethod.GET,
			RequestMethod.POST })
	public @ResponseBody String getPreviousBreaches(@RequestParam("letout_Id") String letout_Id,
			HttpServletRequest request, HttpServletResponse response, RedirectAttributes redirectAttributes,
			HttpSession session) throws Exception {

		List<String> pBreaches = serviceInspectionReport.getPreviousBreachesInInspection(letout_Id);
		System.out.println("In previous Breaches" + pBreaches.toString());
		System.out.println(letout_Id.toString());
		JSONObject finalObject = new JSONObject();
		if (pBreaches != null) {
			finalObject.put("PreviousBreaches", pBreaches);
		} else {
			finalObject.put("PreviousBreaches", "null");
		}
		logger.debug("PreviousBreaches " + pBreaches);

		return finalObject.toString();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.SHOW_ALL_SURVEY_REPORT, method = RequestMethod.POST)
	public String showSurveyReport(@RequestParam("inspectionId") Long inspId, HttpServletRequest request, Model model) {
		logger.debug("In showallSurveyReport");
		logger.debug(" inspectionId " + inspId);

		List<StructureType> structTypeList = serviceSurveyReport.getStructureType();
		model.addAttribute("structTypeList", structTypeList);

		List<ConstructionType> constructTypeList = serviceSurveyReport.getConstructionType();
		model.addAttribute("constrTypeList", constructTypeList);
		// get division list
		List<Division> divisionListObj = serviceDivision.getDivisionList();
		model.addAttribute("divisionListObj", divisionListObj);

		// Get Letout Builtup Area Type
		/*
		 * List<Letout_Builtup_Area_Type> BuiltupAreaTypeListObj =
		 * serviceLetout.getLetoutBuiltupAreaTypeList();
		 * model.addAttribute("BuiltupAreaTypeListObj", BuiltupAreaTypeListObj);
		 */
		Map<String, Object> map = new HashMap<String, Object>();
		Inspection_Report inspectionReport = serviceInspectionReport.getInspectionReportSubTable(inspId);
		// logger.debug("sublet details "+inspectionReport.getInspreportSublet());

		List<BreachSubType> breachSubTypeListObj = serviceBreach.getBreachSubTypeList();
		model.addAttribute("breachSubTypeListObj", breachSubTypeListObj);

		try {
			if (inspectionReport.getInspreportNonSubmission() != null) {

				logger.debug("In side if loop logger" + (inspectionReport.getInspreportNonSubmission()).toString());
				for (InspectionRptNonSubmission ls : inspectionReport.getInspreportNonSubmission()) {

					model.addAttribute("obsTypeId", "17");
					model.addAttribute("obsType", "Non Submission");
					model.addAttribute("area", ls.getArea());
				}
				model.addAttribute("inspectionreportnonsubm", inspectionReport.getInspreportNonSubmission());
				model.addAttribute("observationMap", map);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		try {
			if (inspectionReport.getInspreportSublet() != null) {
				for (InspectionRptSublet ls : inspectionReport.getInspreportSublet()) {
					System.out.println("In side if loop repair");
					model.addAttribute("obsTypeId", "7");
					model.addAttribute("obsType", "Sublet");
					model.addAttribute("area", ls.getArea());

				}
				model.addAttribute("inspRptSublet", inspectionReport.getInspreportSublet());
				model.addAttribute("observationMap", map);
			}
		} catch (Exception e) {

		}
		try {
			if (inspectionReport.getInspreportAssignment() != null) {
				for (InspectionRptAssignment ls : inspectionReport.getInspreportAssignment()) {
					model.addAttribute("obsTypeId", "9");
					model.addAttribute("obsType", "Assignment");
					model.addAttribute("area", ls.getArea());
				}
				model.addAttribute("inspRptAssign", inspectionReport.getInspreportAssignment());
				model.addAttribute("observationMap", map);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}

		try {
			if (inspectionReport.getInspreportCOU() != null) {
				for (InspectionRptChangeOfUse ls : inspectionReport.getInspreportCOU()) {
					model.addAttribute("obsTypeId", "6");
					model.addAttribute("obsType", "Change Of Use");
					model.addAttribute("area", ls.getArea());
				}
				model.addAttribute("inspRptCOU", inspectionReport.getInspreportCOU());
				model.addAttribute("observationMap", map);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			if (inspectionReport.getInspreportACUnit() != null) {
				for (InspectionRptACUnits ls : inspectionReport.getInspreportACUnit()) {
					model.addAttribute("obsTypeId", "13");
					model.addAttribute("obsType", "AC Units");
					model.addAttribute("area", ls.getArea());
				}
				model.addAttribute("inspRptACUnits", inspectionReport.getInspreportACUnit());
				model.addAttribute("observationMap", map);

			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			if (inspectionReport.getInspreportMobTower() != null) {
				for (InspectionRptMobileTower ls : inspectionReport.getInspreportMobTower()) {
					model.addAttribute("obsTypeId", "12");
					model.addAttribute("obsType", "Mobile Tower");
					model.addAttribute("area", 0);
				}
				model.addAttribute("inspRptMobTower", inspectionReport.getInspreportMobTower());

				model.addAttribute("observationMap", map);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}

		try {

			if (inspectionReport.getInspreportEncr() != null) {
				for (InspectionRptEncroachment ls : inspectionReport.getInspreportEncr()) {
					System.out.println("In enchroachment" + ls.toString());
					model.addAttribute("obsTypeId", "11");
					model.addAttribute("obsType", "Encroachment");
					model.addAttribute("area", ls.getArea());
				}
				model.addAttribute("inspRptEncrment", inspectionReport.getInspreportEncr());
				model.addAttribute("observationMap", map);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			if (inspectionReport.getInspreportConstr() != null) {
				for (InspectionRptConstruction ls : inspectionReport.getInspreportConstr()) {
					model.addAttribute("obsTypeId", "4");
					model.addAttribute("obsType", "Construction");
					model.addAttribute("area", ls.getArea());
				}
				model.addAttribute("inspRptConstr", inspectionReport.getInspreportConstr());
				model.addAttribute("observationMap", map);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			if (inspectionReport.getInspreportMortageMgmt() != null) {
				for (InspectionRptMortagePermission ls : inspectionReport.getInspreportMortageMgmt()) {
					model.addAttribute("obsTypeId", "15");
					model.addAttribute("obsType", "Mortgage");
					model.addAttribute("area", ls.getArea());
				}
				model.addAttribute("inspRptMortage", inspectionReport.getInspreportMortageMgmt());
				model.addAttribute("observationMap", map);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		try {
			if (inspectionReport.getInsprepair() != null) {
				for (InspRepairs ls : inspectionReport.getInsprepair()) {
					model.addAttribute("obsTypeId", "18");
					model.addAttribute("obsType", "unrepair");
					model.addAttribute("area", ls.getArea());
				}
				model.addAttribute("inspRptUnRepair", inspectionReport.getInsprepair());
				model.addAttribute("observationMap", map);
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		// String letout_Id =
		// String.valueOf(inspectionReport.getLetout().getLetout_id());
		// List<String> datesList = serviceSurveyReport.getInspRptDates(letout_Id);
		// System.out.println(datesList.toString());

		Survey_Report surveyRptObject = new Survey_Report();

		surveyRptObject.setLetout(inspectionReport.getLetout());
		surveyRptObject.setInspectionRptId(inspId);

		model.addAttribute("inspectionDate", inspectionReport.getInspection_Date());
		model.addAttribute("plot", inspectionReport.getLetout().getPlot());
		model.addAttribute("plotarea", inspectionReport.getLetout().getPlot().getPlot_area());
		model.addAttribute("estate", inspectionReport.getLetout().getPlot().getEstate());
		model.addAttribute("unit", inspectionReport.getLetout().getPlot().getEstate().getUnit());
		model.addAttribute("division", inspectionReport.getLetout().getPlot().getEstate().getUnit().getDivision());
		int letout_Id = Math.toIntExact(inspectionReport.getLetout().getLetout_id());

		LetoutTenancyUnitMapping letoutTenancyUnitMappingObj = serviceLetout.getTenancyByLetoutIdAjax(letout_Id);
		// System.out.println(letoutTenancyUnitMappingObj.toString());
		if (letoutTenancyUnitMappingObj != null) {
			try {
				logger.debug("tenancyId " + letoutTenancyUnitMappingObj.getTenancyId());
				String hello = letoutTenancyUnitMappingObj.getTenancyId();
				model.addAttribute("tenancyId", letoutTenancyUnitMappingObj.getTenancyId());

			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			// System.out.println("this is tenancy id"+hello);

		}

		else {
			logger.debug("tenancyId is null.");

			try {
				model.addAttribute("tenancyId", "");

			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		model.addAttribute("surveyRptObject", surveyRptObject);

		// String letout_Id =
		// String.valueOf(inspectionReport.getLetout().getLetout_id());

		model.addAttribute("surveyFromInspRpt", true);

		/*
		 * List<AdminUser> adminUserList = adminUserBD.getNOUsers();
		 * model.addAttribute("adminUsersList", adminUserList);
		 * 
		 * List<AdminUser> adminUserHONOList = adminUserBD.getHODNOUsers();
		 * model.addAttribute("adminUsersListHONO", adminUserHONOList);
		 */
		int unitId = inspectionReport.getLetout().getPlot().getEstate().getUnit().getUnit_id();
		int divId = inspectionReport.getLetout().getPlot().getEstate().getUnit().getDivision().getDivision_id();
		List<AdminUser> adminUserHONOList = adminUserBD.getNOHODUsersByMapping(unitId, divId);
		model.addAttribute("adminUsersListHONO", adminUserHONOList);

		List<AdminUser> adminUserListNO = adminUserBD.getNOUsersByMapping(unitId);
		// logger.debug("Admin Users List "+adminUserListNO.toString());
		model.addAttribute("adminUsersList", adminUserListNO);

		return EomsUITiles.COMBINED_SURVEY_REPORT.getTile();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GET_BILLABLE_AS, method = { RequestMethod.GET,
			RequestMethod.POST })
	public @ResponseBody String getbillableas(@RequestParam("letout_Id") String letout_Id, HttpServletRequest request,
			HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception {

		List<String> billableAs = serviceInspectionReport.getBillableAs(letout_Id);

		JSONObject finalObject = new JSONObject();
		if (billableAs != null) {
			finalObject.put("billableAs", billableAs);
		} else {
			finalObject.put("billableAs", "null");
		}

		return finalObject.toString();
	}

	// ==============================INSPECTION
	// DASHBOARD===============================================

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.INSPECTION_DASHBOARD, method = RequestMethod.GET)
	public String inspectiondashboard(HttpServletRequest request, Model model) {
		logger.debug("In reject inspection ");

		/*
		 * List<Object[]> inspectionListObj =
		 * serviceInspectionReport.getInspectionListForPDF();
		 * 
		 * 
		 * model.addAttribute("inspectionListObj", inspectionListObj);
		 */

		// get logged in user id
		Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AdminUser adminUser = (AdminUser) auth;
		logger.debug("Get logged in user Id  " + adminUser.getId());
		model.addAttribute("loggedInUserId", adminUser.getId());

		List<Object[]> inspectionListObj = serviceInspectionReport.getInspListForDashboardInsp();
		model.addAttribute("inspectionListObj", inspectionListObj);

		int noOfApproved = serviceInspectionReport.getCountOfApproved();
		int noOfRegistered = serviceInspectionReport.getCountOfRegistered();
		int noOfReturned = serviceInspectionReport.getCountOfReturned();
		int noOfVerified = serviceInspectionReport.getCountOfVerified();
		int noOfRejected = serviceInspectionReport.getCountOfRejected();

		int totalCount = noOfApproved + noOfRegistered + noOfReturned + noOfVerified + noOfRejected;

		model.addAttribute("noOfApproved", noOfApproved);
		model.addAttribute("noOfRegistered", noOfRegistered);
		model.addAttribute("noOfReturned", noOfReturned);
		model.addAttribute("noOfVerified", noOfVerified);
		model.addAttribute("noOfRejected", noOfRejected);

		model.addAttribute("totalCount", totalCount);

		return EomsUITiles.INSPECTIONDASHBOARD.getTile();

	}

	@RequestMapping(value = { UIActions.FORWARD_SLASH
			+ UIActions.GET_INSPECTION_LIST_BY_FILTER_FOR_DASHBOARD }, method = RequestMethod.POST)
	public String loadListOfInspectionFilterForDashboard(HttpServletRequest request, Model model)

	{

		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);

		return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();

		/*
		 * List<Object[]> inspListObj =
		 * serviceInspectionReport.getInspectionListForPDF();
		 * model.addAttribute("inspListObj", inspListObj); return
		 * EomsUITiles.LISTOFINSPECTIONREPORTTEMP.getTile();
		 */

	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GET_INSP_LIST_BY_LETOUT_ID, method = {
			RequestMethod.GET, RequestMethod.POST })
	public @ResponseBody String getListOfParticular(@RequestParam("letoutId") String letoutId,
			HttpServletRequest request, HttpServletResponse response, RedirectAttributes redirectAttributes,
			HttpSession session) throws Exception {
		logger.info("inside controller of list particular   " + letoutId);
		// if(ifsc==null || ifsc=="") {

		// }

		System.err.println("inside controller of list particular   " + letoutId);
		List<Object[]> inspectionList = serviceInspectionReport.getListUsingLetout(letoutId);

		JSONObject FinalJsonObj = new JSONObject();

		// Letout LetoutObj =lstLetout.get(i);
		if (inspectionList.size() != 0 || inspectionList != null) {
			FinalJsonObj.put("inspectionObj", inspectionList);
		}

		return FinalJsonObj.toString();

	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GET_INSP_DET_LIST_BY_TENANCY_ID, method = {
			RequestMethod.GET, RequestMethod.POST })
	public @ResponseBody String getInspListOfParticular(@RequestParam("tenantId") String tenancyId,
			HttpServletRequest request, HttpServletResponse response, RedirectAttributes redirectAttributes,
			HttpSession session) throws Exception {
		logger.info("inside controller of list particular   " + tenancyId);

		PropertyAllotment propertyAllotmentobj = serviceTenant.getTenancyDetailsPerTenancyId(tenancyId);

		// LetoutTenancyUnitMapping letoutTenancyUnitMappingObj =
		// serviceTenant.getTenancyDetailsPerTenancyId(tenancyId);
		System.out.println("Inside getTenancyDetailsPerTenancyId N:" + propertyAllotmentobj.toString());
		// logger.debug("propertyAllotmentobj"+propertyAllotmentobj);

		String tempKey = propertyAllotmentobj.getTempKey();

		System.out.println("Inside get temp key det:" +tempKey);
		
		LetoutTenancyUnitMapping letoutTenancyUnitMappingObj = serviceTenant.getLetoutTenancyUnitMapping(propertyAllotmentobj.getTenancyId());

		
		/*
		 * List<LetoutTenancyUnitMapping> lstLetoutTenancyUnitMapping = serviceTenant
		 * .getlstLetoutTenancyUnitMappingPertempKey(tempKey);
		 */

		JSONObject FinalJsonObj = new JSONObject();
		JSONArray jsonServiceArray = new JSONArray();

		String letoutType = letoutTenancyUnitMappingObj.getLetoutTypeId();
		long letoutId = letoutTenancyUnitMappingObj.getLetoutId();
		int letoutId1 = (int) letoutId;
		System.err.println("letoutId1  "+letoutId1);
		Letout letout = serviceLetout.getLetout(letoutId);
		String divname, unitCode = null;
		String plotrrno = null;
		String plotno = null;
		BigDecimal plotArea = null;
		String OiginEstateName = null;
		String TerminateEstateName = null;
		String estatename = null;

		if (letoutType.equals("99") || letoutType.equals("98")) {
			WayLeave wayleave = serviceWayLeave.getWayLeave(letoutId1);
			divname = wayleave.getOriginEstate().getUnit().getDivision().getDivision_name();
			OiginEstateName = wayleave.getOriginEstate().getEstate_name();
			TerminateEstateName = wayleave.getTerminateEstate().getEstate_name();
			unitCode = wayleave.getOriginEstate().getUnit().getUnit_code();

		} else {
			divname = letout.getPlot().getEstate().getUnit().getDivision().getDivision_name();
			estatename = letout.getPlot().getEstate().getEstate_name();
			unitCode = letout.getPlot().getEstate().getUnit().getUnit_code();
			plotrrno = letout.getPlot().getPlot_rrNo();
			plotno = letout.getPlot().getExistingPlotNo();
			plotArea = letout.getPlot().getPlot_area();

		}

		JSONObject jsonObj = new JSONObject();

		jsonObj.put("divnameN", divname);
		jsonObj.put("estatenameN", estatename);
		jsonObj.put("unitCodeN", unitCode);
		jsonObj.put("plotrrnoN", plotrrno);
		jsonObj.put("plotnoN", plotno);
		jsonObj.put("plotAreaN", plotArea);
		jsonServiceArray.put(jsonObj);

		FinalJsonObj.put("inspectionDet", jsonServiceArray);

		return FinalJsonObj.toString();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GET_LETOUT_LIST_BY_TENANCY_ID, method = {
			RequestMethod.GET, RequestMethod.POST })
	public @ResponseBody String getLetoutList(@RequestParam("tenancyId") String tenancyId, HttpServletRequest request,
			HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception {
		logger.info("inside controller of list particular   " + tenancyId);

		List<LetoutTenancyUnitMapping> lstLetoutTenancyUnitMapping = serviceInspectionReport
				.getlstLetoutTenancyUnitMappingPertenancyId(tenancyId);

		JSONObject FinalJsonObj = new JSONObject();
		JSONArray jsonServiceArray = new JSONArray();

		for (LetoutTenancyUnitMapping letoutTenancyUnitMapping : lstLetoutTenancyUnitMapping) {

			JSONObject jsonObj = new JSONObject();

			Letout inspectionList = serviceInspectionReport
					.getListUsingLetoutId(String.valueOf(letoutTenancyUnitMapping.getLetoutId()));
			jsonObj.put("letoutid", letoutTenancyUnitMapping.getLetoutId());
			System.err.println("inspectionList  letout " + inspectionList);
			jsonObj.put("letoutName", inspectionList.getLetout_name());

			jsonServiceArray.put(jsonObj);

			FinalJsonObj.put("letOutDet", jsonServiceArray);

		}

		return FinalJsonObj.toString();
	}
	
	
		@RequestMapping(value = {
				UIActions.FORWARD_SLASH + UIActions.LOAD_ONGOING_INSPECTION_REPORT }, method = RequestMethod.GET)
		public String loadListOfInspectionReport(HttpServletRequest request, Model model) {
		
		System.err.println("inside load list of insp");
	
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		logger.debug("update by " + currentUsername);
		
		List<Inspection_Report> inspData = serviceInspectionReport.getInspLoadListData(currentUsername);
		

		model.addAttribute("inspData", inspData);
		
		
		return EomsUITiles.LOADLISTINSPRPT.getTile();

	}
		

		
		@RequestMapping(value = { UIActions.FORWARD_SLASH + UIActions.LOAD_INSPECTION_REPORT_MODIFY }, method = RequestMethod.POST)
		public String loadInspectionRptMod(@RequestParam("inspection_Rpt_Id") String inspId,HttpServletRequest request, Model model
				
				) {
			

			logger.info("Loading Inspection Form "+inspId);
			logger.info("Loading Inspection Form "+inspId);
			model.addAttribute("inspIdNew", inspId);

			logger.info("start of load insp"+inspId);
			String currentUsername = currentUserName(request.getUserPrincipal());
			
			logger.info("currentUsername data"+currentUsername);

			List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
			model.addAttribute("docTypeList", docTypeList);

			logger.info("docTypeList data"+docTypeList);
			
			
			List<InspectionRptType> inspRptTypeList = serviceInspectionReport.getInspRptType();
			model.addAttribute("inspTypeListObj", inspRptTypeList);
			
			logger.info("before load insp");
			Inspection_Report insp=null;
			try {
				insp= serviceInspectionReport.getInspLoadData(currentUsername);
			logger.info("get load insp"+insp);
			}
			catch(Exception e)
			{
				e.printStackTrace();
				}
			
			PropertyDataCombined propInspDet=new PropertyDataCombined();
			

			if (insp != null) {
				//System.out.println("Inside Inspection Obj Not null"+insp.toString());
				if(insp.getIsTab1Submitted()) {
					propInspDet.setInspectionReport(insp);
					//System.out.println("Inside Tab1 True"+propInspDet.getInspectionReport().toString());
					List<InspectionRptPersonAtSite> personObject = serviceInspectionReport
							.getPersonAtSite(propInspDet.getInspectionReport().getInspection_Rpt_Id());
					model.addAttribute("personObject", personObject);				
					propInspDet.setInsRptPersonAtSite(null); 
					//If Inspection Table ->Is_person_on site is Yes then 
					//List -> select * from Person where insp_id = ---;
					//Pass in model attribute
					//If No then pass null
					
				}
			//	System.out.println("Inside Tab1 False"+propInspDet.getInspectionReport().toString());
				
				model.addAttribute("propInspDet", propInspDet);
			//	model.addAttribute("update", true);
				
				logger.info("insp Id  "+inspId);
				model.addAttribute("inspIdNew", inspId);
			} else {
				logger.info("Inside Inspection Obj Null");
				model.addAttribute("propInspDet", propInspDet);
				InspectionRptPersonAtSite personObject = new InspectionRptPersonAtSite();
				model.addAttribute("personObject", personObject);
				model.addAttribute("update", false);

			}
			
			//model.addAttribute("isAnyTabSaved", false);
			List<InspectionRptEncroachmentType> encTypeList = serviceBreach.getEncTypeList();
			model.addAttribute("encTypeList", encTypeList);
			logger.info("encTypeList data");
			
			List<InspectionRptConstrType> constrTypeList = serviceInspectionReport.getConstrType();
			model.addAttribute("constrTypeList", constrTypeList);
			logger.info("constrTypeList data");
			
			List<InspectionRptRepairType> repairTypeList = serviceInspectionReport.getRepairType();
			model.addAttribute("repairTypeList", repairTypeList);
			Inspection_Report inspide= serviceInspectionReport.getInspectionReportDet(Long.valueOf(inspId));
			logger.info("repairTypeList data");
			
		//	List<String> filters = new ArrayList<>();
		//	filters.add("A");
			
		//	List<Unit> unitListObj = serviceUnit.getListBasedOnFilter(String.valueOf(inspide.getDivisionId()),filters);
			
			 Unit unitdata=serviceUnit.getUnit(inspide.getUnitId());
	 		 model.addAttribute("unitdata", unitdata);
	 		logger.info("unitdata data");

			  Plot plotdata= servicePlot.getPlot(inspide.getPlotId());
			  model.addAttribute("plotdata", plotdata);
			  logger.info("plotdata data");
			  
			   Estate estateData=serviceEstate.getEstate(inspide.getEstateId());
			   model.addAttribute("estateData", estateData);
			   logger.info("estateData data");
			  
			  Letout letoutData= serviceLetout.getLetout(inspide.getLetout().getLetout_id());
			  model.addAttribute("letoutData", letoutData);
			  logger.info("letoutData data");
			  
			  Division divData=serviceDivision.getDivision(inspide.getDivisionId());
			  model.addAttribute("divData", divData);
			  logger.info("divData data");
			 
	       // List<Unit> unitListObj = serviceUnit.getUnitList();
			//model.addAttribute("unitListObj", unitListObj);
			
			/*
			 * List<Plot> plotListObj = servicePlot.getPlotList();
			 * model.addAttribute("plotListObj", plotListObj);
			 * 
			 * List<Estate> estateListObj =
			 * serviceEstate.getEstateList(inspide.getUnitId());
			 * 
			 * model.addAttribute("estateListObj", estateListObj);
			 * 
			 * List<Letout> letoutListObj =
			 * serviceLetout.getLetoutListByPlotId(inspide.getPlotId(),"A");
			 * model.addAttribute("letoutListObj", letoutListObj);
			 */
			
			model.addAttribute("inspValue",true);

			logger.info("end of load insp");
			
			
			model.addAttribute("isTab1InspSubmitted",true);
			
			model.addAttribute("update", false);
			
			model.addAttribute("forwardDet", false);
			
			model.addAttribute("beforeSave", false);
			
			
			List<String> pObservations = serviceInspectionReport.getPreviousObservation(String.valueOf(inspide.getLetout().getLetout_id()));
			model.addAttribute("pObservations", pObservations);
			List<String> pBreaches = serviceInspectionReport.getPreviousBreachesInInspection(String.valueOf(inspide.getLetout().getLetout_id()));
			model.addAttribute("pBreaches", pBreaches);
			
			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			
			
			String userList = "";
			if (roleOfUser.equals("DO")) { 
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList,String.valueOf(inspide.getUnitId()));
			
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
			
			logger.info("end insp rpt");

			return EomsUITiles.INSPECTION_REPORT.getTile();
		}
		
		
		

		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_PERSON_AT_SITE, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addPersonAtSite(@RequestParam("perName") String perName,
				@RequestParam("desg") String desg, @RequestParam("contactNo") String contactNo,
				@RequestParam("emailId") String emailId,@RequestParam("locationPfas") String locationPfas,
				@RequestParam("remarks") String remarks,
				@RequestParam("inspId") String inspId, 
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
			logger.info("inside controller of list particular   " + perName + "" + desg);
			// if(ifsc==null || ifsc=="") {

			// }
		
			
			System.out.println("ParticularYears  "+perName);
			System.out.println("ParticularMonth  "+desg);
			System.out.println("particulars  "+contactNo);
			System.out.println("particularAmounts  "+emailId);
		//	System.out.println("particularRemarks  "+particularRemarks);

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());

			
			
			
		InspectionRptPersonAtSite personDet = new InspectionRptPersonAtSite();
		personDet.setPersonAtSite(perName);
		personDet.setPersonContactNo(contactNo);
		personDet.setPersonDesg(desg);
        personDet.setPersonIdCard(emailId);
	    personDet.setUpdateBy(currentUsername);
		personDet.setUpdateTimestamp(updateTimestamp);
		personDet.setRowUpdateBy(currentUsername);
		personDet.setDeleted(false);
		personDet.setActive(true);
		personDet.setRemarks(remarks);
		personDet.setLocationPfas(locationPfas);
		
		
		
		
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		
		
	        long longValue = (long) i;
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	    
	        personDet.setInspectionReport(inspRpt);

	        Long personIdNo = serviceInspectionReport.savePersonDet(personDet);
	        int inspectionReportobj = serviceInspectionReport.updateIsTab2Submitted(longValue);
		
	        int personIdNoNew = personIdNo.intValue();
			List<Object[]> personsList = serviceInspectionReport.getListOfPersons(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("personsDetails", personsList);
			return FinalJsonObj.toString();

		}

		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_ENCROACHMENT_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addEncroachmentDet(@RequestParam("encrType") String encrType,
				@RequestParam("encrDet") String encrDet, @RequestParam("encrArea") String encrArea,
				@RequestParam("encrDate") String encrDate,
				@RequestParam("detDate") String detDate, 
				@RequestParam("remDate") String remDate, 
				@RequestParam("encrRmk") String encrRmk,
				@RequestParam("locationEnch") String locationEnch,
				@RequestParam("inspId") String inspId,
				@RequestParam("file") MultipartFile[] files,
				
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
			logger.info("inside controller of list particular   " + encrType + "" + encrArea);
			// if(ifsc==null || ifsc=="") {

			// }
		
			
			System.out.println("encrType  "+encrType);
			System.out.println("encrDet  "+encrDet);
			System.out.println("encrArea  "+encrArea);
			System.out.println("encrDate  "+encrDate);
			System.out.println("encrDate  "+detDate);
		//	System.out.println("particularRemarks  "+particularRemarks);
			
		
			

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());

		
			 InspectionRptEncroachmentType encrTypes=new InspectionRptEncroachmentType();
			 encrTypes.setEncroachmentTypeId(Integer.valueOf(encrType));
			
			InspectionRptEncroachment encrObj = new InspectionRptEncroachment();
		
			encrObj.setInspRptEncroachmentId(Long.valueOf(encrType));
			encrObj.setInspEncroachmentType(encrTypes);
		
			
			if(encrArea!=null && encrArea!="") {
				 BigDecimal AreaVal = new BigDecimal(encrArea);
				 encrObj.setArea(AreaVal);
			}
			
			if(encrDate!=null && encrDate!="") {
			encrObj.setEncroachmentDate(Date.valueOf(encrDate));
			}
			
			if(detDate!=null && detDate!="")
			{
				encrObj.setDetectionDate(Date.valueOf(detDate));
			}
			
			if( remDate!=null && remDate!="") {
			
			encrObj.setRemovalDate(Date.valueOf(remDate));
			}
			encrObj.setRemarks(encrRmk);
            encrObj.setUpdateBy(currentUsername);
			encrObj.setUpdateTimestamp(updateTimestamp);
			encrObj.setRowUpdateBy(currentUsername);
			encrObj.setLocationEnch(locationEnch);
			
			
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		Response response1;
		response1 = new Response(true, String.valueOf(i));	
		
	        long longValue = (long) i;
	        
	        
			/*
			 * MultipartFile multipartFile =
			 * ServiceInspectionReport.getStringAsMultipartFile(file);
			 * 
			 * String docTypeId="5"; int j =Integer.valueOf(docTypeId);
			 * 
			 * Response response1 =
			 * fileUploadDownload.uploadFileOnServer("Inspection Document",
			 * Math.toIntExact(i), Integer.toString(j), multipartFile);
			 */
	        MultipartFile file;
			int k = 0;
	        
	        for (; k < files.length;) {
	        	
				file = files[k];

Response response2 = fileUploadDownload.uploadFileOnServer("Inspection", Integer.valueOf(response1.getError()), "1",
							file);

encrObj.setDocLinkEncr(response2.getError());
							
								k++;
				break;
			}
			 
			
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	       
	    //   inspRpt.setIsTab4Submitted(true);
	       encrObj.setInspectionReport(inspRpt);
	      
	       

	        Long encrIdNo = serviceInspectionReport.saveEncrDet(encrObj);
		
	        int inspectionReportobj = serviceInspectionReport.updateIsTab4Submitted(longValue);
	       
			List<Object[]> EncrList = serviceInspectionReport.getListOfEncroachment(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("encrDetails", EncrList);
			return FinalJsonObj.toString();

		}
	
	
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_MORTAGE_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addMortageDet(@RequestParam("personNameMort") String personNameMort,
				@RequestParam("mortgee") String mortgee, @RequestParam("tenure") String tenure,
				@RequestParam("areaMort") String areaMort,
				@RequestParam("amount") String amount,
				@RequestParam("inspId") String inspId,
				@RequestParam("file") MultipartFile[] files, @RequestParam("locationMort") String locationMort,
				@RequestParam("remarkMort") String remarkMort,
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
			logger.info("inside controller of list particular   " + personNameMort + "" + mortgee);
			// if(ifsc==null || ifsc=="") {

			// }
		
			
			System.out.println("encrType  "+personNameMort);
			System.out.println("encrDet  "+mortgee);
			System.out.println("encrArea  "+tenure);
			System.out.println("encrDate  "+areaMort);
		//	System.out.println("particularRemarks  "+particularRemarks);

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());

		
			 
			// InspectionRptEncroachmentType encrTypes=new InspectionRptEncroachmentType();
			 //encrTypes.setEncroachmentType(encrType);
			
				InspectionRptMortagePermission inspmort = new InspectionRptMortagePermission();

				
				if(areaMort!=null && amount!=null && areaMort!="" && amount!="" )
				{
					BigDecimal AreaVal = new BigDecimal(areaMort);
					 BigDecimal amountVal = new BigDecimal(amount);
					 inspmort.setAmount(amountVal);
						inspmort.setArea(AreaVal);
				}
				
				inspmort.setMortgagee(mortgee);
				inspmort.setMortgagor(personNameMort);
				inspmort.setTenure(tenure);
				inspmort.setUpdateBy(currentUsername);
				inspmort.setUpdateTimestamp(updateTimestamp);
				inspmort.setLocationMort(locationMort);
				inspmort.setRemarkMort(remarkMort);				
	
		
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		
		
	        long longValue = (long) i;
	        
	        Response response1;
			response1 = new Response(true, String.valueOf(i));


	 MultipartFile file;
				int k = 0;
		        
		        for (; k < files.length;) {
		        	
					file = files[k];

	Response response2 = fileUploadDownload.uploadFileOnServer("Inspection", Integer.valueOf(response1.getError()), "1",
								file);

	inspmort.setDocLink(response2.getError());
								
									k++;
					break;
				}
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	    
	       inspmort.setInspectionReport(inspRpt);

	       Long id = serviceInspectionReport.insertInspMortage(inspmort);
		
	       int inspectionReportobj = serviceInspectionReport.updateIsTab5Submitted(longValue);
			List<Object[]> mortList = serviceInspectionReport.getListOfMortages(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("mortDetails", mortList);
			return FinalJsonObj.toString();

		}
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_UNAUTHORISED_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addUnauthorisedDet(@RequestParam("extentAssgn") String extentAssgn,
				@RequestParam("assigneeName") String assigneeName, @RequestParam("areaAssgn") String areaAssgn,
				@RequestParam("locationAssgn") String locationAssgn,
				@RequestParam("actualUserAssgn") String actualUserAssgn,
				@RequestParam("assignDate") String assignDate, 
				@RequestParam("detectiondate") String detectiondate, 
				@RequestParam("assgnremark") String assgnremark, 
				@RequestParam("inspId") String inspId, 
				@RequestParam("file") MultipartFile[] files,
				
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
			logger.info("inside controller of list particular   " + extentAssgn + "" + areaAssgn);
			// if(ifsc==null || ifsc=="") {

			// }
		
			
			System.out.println("assigneeName  "+assigneeName);
			System.out.println("areaAssgn  "+areaAssgn);
			System.out.println("locationAssgn  "+locationAssgn);
			System.out.println("actualUserAssgn  "+actualUserAssgn);
		//	System.out.println("particularRemarks  "+particularRemarks);

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());
			InspectionRptAssignment inspRptAssignment = new InspectionRptAssignment();
			
			if(areaAssgn=="") {
				inspRptAssignment.setArea(null);
			}else {
				BigDecimal AreaVal = new BigDecimal(areaAssgn);
				inspRptAssignment.setArea(AreaVal);
			}
			
			char extentassgn = extentAssgn.charAt(0);
			
				
				inspRptAssignment.setExtent(extentassgn);
				inspRptAssignment.setAssigneeName(assigneeName);
				
				if(assignDate!=null && assignDate!="")
				{
					inspRptAssignment.setAssignmentDate(Date.valueOf(assignDate));
				}
				
				
				if( detectiondate!=null && detectiondate!="") {
				
				inspRptAssignment.setDetectionDate(Date.valueOf(detectiondate));
				}
				
				inspRptAssignment.setLocation(locationAssgn);
				inspRptAssignment.setRemarks(assgnremark);
				inspRptAssignment.setActualUser(actualUserAssgn);
				inspRptAssignment.setUpdateBy(currentUsername);
				inspRptAssignment.setUpdateTimestamp(updateTimestamp);
			

			

				
	
		
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		
		
	        long longValue = (long) i;
	        
	        Response response1;
			response1 = new Response(true, String.valueOf(i));


	 MultipartFile file;
				int k = 0;
		        
		        for (; k < files.length;) {
		        	
					file = files[k];

	Response response2 = fileUploadDownload.uploadFileOnServer("Inspection", Integer.valueOf(response1.getError()), "1",
								file);

	inspRptAssignment.setDocLink(response2.getError());
								
									k++;
					break;
				}
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	    
	       inspRptAssignment.setInspectionReport(inspRpt);

	   	Long id = serviceInspectionReport.insertInspAssignment(inspRptAssignment);
	    int inspectionReportobj = serviceInspectionReport.updateIsTab6Submitted(longValue);
	       
			List<Object[]> assgnList = serviceInspectionReport.getListOfAssgn(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("unauthDetails", assgnList);
			return FinalJsonObj.toString();

		}
		
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_CHANGE_OF_USER_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addCOUDet(@RequestParam("extentcou") String extentcou,
				@RequestParam("presentuse") String presentuse, @RequestParam("areacou") String areacou,
				@RequestParam("sanctioneduse") String sanctioneduse,
				@RequestParam("username") String username, 
				@RequestParam("detectiondate") String detectiondate, 
				@RequestParam("remarkcou") String remarkcou,@RequestParam("locationCou") String locationCou,
				@RequestParam("inspId") String inspId,
				@RequestParam("file") MultipartFile[] files,
				
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
			logger.info("inside controller of list particular   " + presentuse + "" + areacou);
			// if(ifsc==null || ifsc=="") {

			// }
		
			
			System.out.println("encrType  "+sanctioneduse);
			System.out.println("encrDet  "+username);
			System.out.println("encrArea  "+detectiondate);
			System.out.println("encrDate  "+remarkcou);
		//	System.out.println("particularRemarks  "+particularRemarks);

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());

		
			 
			 char extentCOU = extentcou.charAt(0);
			 
				InspectionRptChangeOfUse inspRptCOU = new InspectionRptChangeOfUse();
				
				if(areacou!=null  && areacou!="" )
				{
				 BigDecimal AreaVal = new BigDecimal(areacou);
				inspRptCOU.setArea(AreaVal);
				}
				inspRptCOU.setExtent(extentCOU);
				if(detectiondate!=null && detectiondate!="") {
				inspRptCOU.setDetectionDate(Date.valueOf(detectiondate));
				}
				inspRptCOU.setPresentUse(presentuse);
				inspRptCOU.setRemarks(remarkcou);
				inspRptCOU.setSanctionedUse(sanctioneduse);
				inspRptCOU.setUserName(username);
				inspRptCOU.setUpdateBy(currentUsername);
				inspRptCOU.setUpdateTimestamp(updateTimestamp);
				inspRptCOU.setLocationCou(locationCou);
				
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		
		
	        long longValue = (long) i;
	        
	        Response response1;
			response1 = new Response(true, String.valueOf(i));


	 MultipartFile file;
				int k = 0;
		        
		        for (; k < files.length;) {
		        	
					file = files[k];

	Response response2 = fileUploadDownload.uploadFileOnServer("Inspection", Integer.valueOf(response1.getError()), "1",
								file);

	inspRptCOU.setDocLink(response2.getError());
								
									k++;
					break;
				}
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	    
	       inspRptCOU.setInspectionReport(inspRpt);

	       Long id = serviceInspectionReport.insertInspChangeOfUse(inspRptCOU);
		
	       int inspectionReportobj = serviceInspectionReport.updateIsTab7Submitted(longValue);
	       
			List<Object[]> couList = serviceInspectionReport.getListOfCOU(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("couDetails", couList);
			return FinalJsonObj.toString();

		}
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_PROJ_AC_UNIT_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addProjAcUnitDet(@RequestParam("acunitarea") String acunitarea,
				@RequestParam("location") String location, @RequestParam("height") String height,
				@RequestParam("detectiondate") String detectiondate,
				@RequestParam("remarkacunit") String remarkacunit, 
                @RequestParam("inspId") String inspId,
                @RequestParam("file") MultipartFile[] files,
				
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
			logger.info("inside controller of list particular   " + acunitarea + "" + location);
			// if(ifsc==null || ifsc=="") {

			// }
		
			
			System.out.println("encrType  "+height);
			System.out.println("encrDet  "+detectiondate);
			System.out.println("encrArea  "+detectiondate);
			System.out.println("encrDate  "+remarkacunit);
		//	System.out.println("particularRemarks  "+particularRemarks);

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());

	
		
				InspectionRptACUnits inspRptACUnits = new InspectionRptACUnits();
				if(acunitarea!=null && height!=null && acunitarea!="" && height!="") {	
					 BigDecimal AreaVal = new BigDecimal(acunitarea);
					 BigDecimal heightVal = new BigDecimal(height);
					 inspRptACUnits.setArea(AreaVal);
					 inspRptACUnits.setProjectionHeight(heightVal);
				}
				if(detectiondate!=null && detectiondate!="") {
				inspRptACUnits.setDetectionDate(Date.valueOf(detectiondate));
				}
				inspRptACUnits.setLocation(location);
				
				inspRptACUnits.setRemarks(remarkacunit);

				inspRptACUnits.setUpdateBy(currentUsername);
				inspRptACUnits.setUpdateTimestamp(updateTimestamp);

			

				
	
		
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		
		
	        long longValue = (long) i;
	        
	        Response response1;
			response1 = new Response(true, String.valueOf(i));


	 MultipartFile file;
				int k = 0;
		        
		        for (; k < files.length;) {
		        	
					file = files[k];

	Response response2 = fileUploadDownload.uploadFileOnServer("Inspection", Integer.valueOf(response1.getError()), "1",
								file);

	inspRptACUnits.setDocLink(response2.getError());
								
									k++;
					break;
				}
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	    
	       inspRptACUnits.setInspectionReport(inspRpt);

	   	Long id = serviceInspectionReport.insertInspACUnits(inspRptACUnits);
		
	    int inspectionReportobj = serviceInspectionReport.updateIsTab8Submitted(longValue);  
			List<Object[]> acUnitList = serviceInspectionReport.getListOfAcUnit(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("acUnitDetails", acUnitList);
			return FinalJsonObj.toString();

		}
	
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_MOBILE_TOWER_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addMobTowerDet(@RequestParam("installationName") String installationName,
				@RequestParam("occupantName") String occupantName, @RequestParam("rate") String rate,
				@RequestParam("agrDateMbT") String agrDateMbT,
				@RequestParam("security_deposite") String security_deposite,
				@RequestParam("refund_nonrefund") String refund_nonrefund,
				@RequestParam("detectiondate") String detectiondate,@RequestParam("locationMobT") String locationMobT, 
				@RequestParam("remarkMbT") String remarkMbT,
                @RequestParam("inspId") String inspId,
                @RequestParam("file") MultipartFile[] files,
				
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
			logger.info("inside controller of list particular   " + installationName + "" + occupantName);
			// if(ifsc==null || ifsc=="") {

			// }
		
			
			System.out.println("encrType  "+agrDateMbT);
			System.out.println("encrDet  "+detectiondate);
			System.out.println("encrArea  "+detectiondate);
			System.out.println("encrDate  "+agrDateMbT);
		//	System.out.println("particularRemarks  "+particularRemarks);

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());

		
			 
			 
		
				InspectionRptMobileTower inspRptMobileTowerData = new InspectionRptMobileTower();
				
				if(rate!=null && rate!="" )
				{
					BigDecimal rateVal = new BigDecimal(rate);
					inspRptMobileTowerData.setRate(rateVal);
				}
				
				if(security_deposite!=null  && security_deposite!="")
				{
					 BigDecimal security_depositeVal = new BigDecimal(security_deposite);
					 inspRptMobileTowerData.setAgreementAmount(security_depositeVal);
				}
				
				
				
				
				
				

				if(agrDateMbT!=null && agrDateMbT!="")
				{
					inspRptMobileTowerData.setAgreementDate(Date.valueOf(agrDateMbT));
				}
				
				
				
			//	inspRptMobileTowerData.setAgreementAmount(rateVal);
				 if( detectiondate!=null && detectiondate!="" ) {
				
				inspRptMobileTowerData.setDetectionDate(Date.valueOf(detectiondate));
				}
				 
				 
				inspRptMobileTowerData
						.setInstallationName(installationName);
				inspRptMobileTowerData.setOccupantName(occupantName);
				
				
				
				if(refund_nonrefund!=null && refund_nonrefund!="")
				{	inspRptMobileTowerData
						.setRefund_nonrefund(refund_nonrefund);
				}
				
				
				inspRptMobileTowerData.setRemarks(remarkMbT);
				inspRptMobileTowerData.setUpdateBy(currentUsername);
				inspRptMobileTowerData.setUpdateTimestamp(updateTimestamp);
				inspRptMobileTowerData.setLocationMobT(locationMobT);
				
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		
		
	        long longValue = (long) i;
	        Response response1;
			response1 = new Response(true, String.valueOf(i));


	 MultipartFile file;
				int k = 0;
		        
		        for (; k < files.length;) {
		        	
					file = files[k];

	Response response2 = fileUploadDownload.uploadFileOnServer("Inspection", Integer.valueOf(response1.getError()), "1",
								file);

	inspRptMobileTowerData.setDocLink(response2.getError());
								
									k++;
					break;
				}
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	    
	       inspRptMobileTowerData.setInspectionReport(inspRpt);

	       Long id = serviceInspectionReport.insertInspMobTower(inspRptMobileTowerData);
	       int inspectionReportobj = serviceInspectionReport.updateIsTab9Submitted(longValue);
	       
			List<Object[]> mobileTowerList = serviceInspectionReport.getListOfmobileTower(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("mobTowerDetails", mobileTowerList);
			return FinalJsonObj.toString();

		}
	
	
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_UNAUTH_CONSTR_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addUnauthConstrDet(@RequestParam("cnstrtype") String cnstrtype,
				@RequestParam("areaconstr") String areaconstr, @RequestParam("detectiondate") String detectiondate,
				@RequestParam("remarkconstr") String remarkconstr,@RequestParam("locationUnauth") String locationUnauth,
                @RequestParam("inspId") String inspId,
                @RequestParam("file") MultipartFile[] files,
				
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
			logger.info("inside controller of list particular   " + cnstrtype + "" + areaconstr);
			// if(ifsc==null || ifsc=="") {

			// }
		
			
			System.out.println("encrType  "+areaconstr);
			System.out.println("encrDet  "+detectiondate);
			System.out.println("encrArea  "+detectiondate);
			System.out.println("encrDate  "+cnstrtype);
		//	System.out.println("particularRemarks  "+particularRemarks);

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());

		
			
			
				InspectionRptConstruction inspRptConstr = new InspectionRptConstruction();
				if(areaconstr!=null && areaconstr!="" )
				{
					 BigDecimal areaconstrVal = new BigDecimal(areaconstr);
					 inspRptConstr.setArea(areaconstrVal);
				}
				
				inspRptConstr.setRemarks(remarkconstr);
				if(detectiondate!=null && detectiondate!="") {
				inspRptConstr.setDetectionDate(Date.valueOf(detectiondate));
				}
				inspRptConstr.setUpdateBy(currentUsername);
				inspRptConstr.setUpdateTimestamp(updateTimestamp);
			
				
				InspectionRptConstrType inspCnstrType=new InspectionRptConstrType();
				//inspCnstrType.setConstrType(cnstrtype);
				inspCnstrType.setConstrTypeId(Integer.valueOf(cnstrtype));
				inspRptConstr.setInspCnstrType(inspCnstrType);
				inspRptConstr.setLocationUnauth(locationUnauth);
		
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		
		
	        long longValue = (long) i;
	        
	        Response response1;
			response1 = new Response(true, String.valueOf(i));


	 MultipartFile file;
				int k = 0;
		        
		        for (; k < files.length;) {
		        	
					file = files[k];

	Response response2 = fileUploadDownload.uploadFileOnServer("Inspection", Integer.valueOf(response1.getError()), "1",
								file);

	inspRptConstr.setDocLink(response2.getError());
								
									k++;
					break;
				}
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	    
	       inspRptConstr.setInspectionReport(inspRpt);

	       Long id = serviceInspectionReport.insertInspConstruction(inspRptConstr);
	       int inspectionReportobj = serviceInspectionReport.updateIsTab10Submitted(longValue);
	       
			List<Object[]> unauthConstrList = serviceInspectionReport.getListOfunauthConstr(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("unauthConstrDetails", unauthConstrList);
			return FinalJsonObj.toString();

		}
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_UNAUTH_REPAIRS_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addUnauthRepDet(@RequestParam("repairtype") String repairtype,
				@RequestParam("repairarea") String repairarea, @RequestParam("detectiondate") String detectiondate,
				@RequestParam("remarkunrepair") String remarkunrepair,@RequestParam("locationRepair") String locationRepair,
                @RequestParam("inspId") String inspId,
                @RequestParam("file") MultipartFile[] files,
				
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
			logger.info("inside controller of list particular   " + repairtype + "" + repairarea);
			// if(ifsc==null || ifsc=="") {

			// }
		
			
			System.out.println("encrType  "+repairtype);
			System.out.println("encrDet  "+detectiondate);
			System.out.println("encrArea  "+detectiondate);
			System.out.println("encrDate  "+repairarea);
		//	System.out.println("particularRemarks  "+particularRemarks);

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());

			
			 
			
			 InspRepairs inspRptUnRepair = new InspRepairs();
			 if(repairarea!=null &&  repairarea!="")
				{
					BigDecimal areaRepVal = new BigDecimal(repairarea);
					inspRptUnRepair.setArea(areaRepVal);
				}
				
			 if(detectiondate!=null && detectiondate!="") {
				inspRptUnRepair.setDetectionDate(Date.valueOf(detectiondate));
			 }
				inspRptUnRepair.setRemarks(remarkunrepair);
				inspRptUnRepair.setUpdateBy(currentUsername);
				inspRptUnRepair.setUpdateTimestamp(updateTimestamp);
				inspRptUnRepair.setLocationRepair(locationRepair);
				
				InspectionRptRepairType inspRepairType=new InspectionRptRepairType();
				//inspCnstrType.setConstrType(cnstrtype);
				
				inspRepairType.setRepairTypeId(Integer.valueOf(repairtype));
				inspRptUnRepair.setInspRepairType(inspRepairType);
			//	inspRptConstr.setInspCnstrType(inspCnstrType);
		
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		
		
	        long longValue = (long) i;
	        
	        Response response1;
			response1 = new Response(true, String.valueOf(i));


	 MultipartFile file;
				int k = 0;
		        
		        for (; k < files.length;) {
		        	
					file = files[k];

	Response response2 = fileUploadDownload.uploadFileOnServer("Inspection", Integer.valueOf(response1.getError()), "1",
								file);

	inspRptUnRepair.setDocLink(response2.getError());
								
									k++;
					break;
				}
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	    
	       inspRptUnRepair.setInspectionReport(inspRpt);

	       Long id = serviceInspectionReport.insertUnRepairs(inspRptUnRepair);
	       int inspectionReportobj = serviceInspectionReport.updateIsTab11Submitted(longValue);
	       
			List<Object[]> unauthRepList = serviceInspectionReport.getListOfunauthRep(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("unauthRepDetails", unauthRepList);
			return FinalJsonObj.toString();

		}
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_SUBLET_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addSubletDet(@RequestParam("extentsublet") String extentsublet,
				@RequestParam("actualOccupant") String actualOccupant, @RequestParam("subletarea") String subletarea,
				@RequestParam("locationsublet") String locationsublet,
				@RequestParam("actualUserSublet") String actualUserSublet,
				@RequestParam("personContactNoSublet") String personContactNoSublet,
				@RequestParam("personEmailSublet") String personEmailSublet,
				@RequestParam("detectiondateNew") String detectiondateNew,
				@RequestParam("subletremark") String subletremark,
				@RequestParam("extensionNumber") String extensionNumber,
				@RequestParam("landlineNumber") String landlineNumber,
                @RequestParam("inspId") String inspId,
                @RequestParam("file") MultipartFile[] files,
				
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
			logger.info("inside controller of list particular   " + extensionNumber + "" + landlineNumber);
			// if(ifsc==null || ifsc=="") {

			// }
		
			
			System.out.println("encrType  "+extentsublet);
			System.out.println("encrDet  "+actualOccupant);
			System.out.println("encrArea  "+subletarea);
			System.out.println("encrDate  "+locationsublet);
		//	System.out.println("particularRemarks  "+particularRemarks);

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());
				
			InspectionRptSublet subObj = new InspectionRptSublet();
			if(subletarea == "") {
				subObj.setArea(null);
			}else {
				BigDecimal subletVal = new BigDecimal(subletarea);
				subObj.setArea(subletVal);
				
			}
			
			

			 char singlextent = extentsublet.charAt(0);
			 subObj.setExtent(singlextent);
				subObj.setActualUser(actualUserSublet);
				if(detectiondateNew!=null && detectiondateNew!="" )
				{
					subObj.setDetectionDate(Date.valueOf(detectiondateNew));
				}
				subObj.setContactNo(personContactNoSublet);
				subObj.setEmail(personEmailSublet);
				subObj.setExtensionNumber(extensionNumber);
			//	subObj.setExtent(Character.valueOf(extentsublet));
				if(landlineNumber!=null && landlineNumber!="") {
				subObj.setLandlineNumber(landlineNumber);
				}
				subObj.setLocation(locationsublet);
				subObj.setAcualOccupant(actualOccupant);
				subObj.setRemarks(subletremark);
				subObj.setUpdateBy(currentUsername);
				subObj.setUpdateTimestamp(updateTimestamp);

				
		
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		
		
	        long longValue = (long) i;
	        
	        Response response1;
			response1 = new Response(true, String.valueOf(i));


	 MultipartFile file;
				int k = 0;
		        
		        for (; k < files.length;) {
		        	
					file = files[k];

	Response response2 = fileUploadDownload.uploadFileOnServer("Inspection", Integer.valueOf(response1.getError()), "1",
								file);

	subObj.setDocLink(response2.getError());
								
									k++;
					break;
				}
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	    
	       subObj.setInspectionReport(inspRpt);

	       Long id = serviceInspectionReport.insertInspSublet(subObj);
	       int inspectionReportobj = serviceInspectionReport.updateIsTab12Submitted(longValue);
	       
			List<Object[]> subletList = serviceInspectionReport.getListOfSubletInsp(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("subletDetails", subletList);
			return FinalJsonObj.toString();

		}
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.ADD_DOC1_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String addDocDetDet(@RequestParam("docTypeId") String docTypeId,
				@RequestParam("docType") String docType, @RequestParam("docname") String docname,
				@RequestParam("remarksd") String remarksd,
                @RequestParam("inspId") String inspId,
                @RequestParam("file") MultipartFile[] files,
				
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) throws Exception,IndexOutOfBoundsException {
		//	logger.info("inside controller of list particular   " + docType + "" + docname);
			// if(ifsc==null || ifsc=="") {

			// }
		
		      
				
				  System.out.println("encrType  "+docType);
				  System.out.println("encrDet  "+docname);
				
				  System.out.println("encrDate  "+remarksd);
				 
		//	System.out.println("particularRemarks  "+particularRemarks);

			Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
			String currentUsername = currentUserName(request.getUserPrincipal());

				InspectionReport_docs docs1=new InspectionReport_docs();
			//	docs1.setDocLink(currentUsername);
			
			  docs1.setInspDocTypeId(Integer.valueOf(docTypeId));
			  docs1.setDocType(docType); 
			  docs1.setInspRptDocName(docname);
			  docs1.setRemarksd(remarksd);		 
				docs1.setUpdateBy(currentUsername);
				docs1.setRowUpdateBy(currentUsername);
				docs1.setUpdateTimestamp(updateTimestamp);
			
		
		//String s="1603";
		int i=Integer.valueOf(inspId);
		Inspection_Report inspRpt=new Inspection_Report();
		int j =Integer.valueOf(docTypeId);
		
	        long longValue = (long) i;
	        
	        
	        
	        Response response1;
			response1 = new Response(true, String.valueOf(i));


	 MultipartFile file;
				int k = 0;
		        
		        for (; k < files.length;) {
					file = files[k];
	Response response2 = fileUploadDownload.uploadFileOnServer("Inspection", Integer.valueOf(response1.getError()), "1",
								file);
	docs1.setDocLink(response2.getError());
					k++;
					break;
				}
	     
	        //inspRpt.setInspection_Rpt_Id(longValue);
		//personDet.setInspectionReport(inspRpt);
	       inspRpt.setInspection_Rpt_Id(longValue);
	    
	       docs1.setInspReport(inspRpt);
	    
	       Long id = serviceInspectionReport.insertInspDocument(docs1);
	       int inspectionReportobj = serviceInspectionReport.updateIsTab3Submitted(longValue);
	       String prepareRemark;
	   	InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
		prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: " + remarksd
				+ "<br>";
		//
		//propInspDet.getInspectionReport().setInspection_Rpt_Id(Long.valueOf(insprIde));
		inspectionRptRemarks.setInspReport(inspRpt);
		inspectionRptRemarks.setRemark(prepareRemark);
		inspectionRptRemarks.setUpdateBy(currentUsername);
		inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
		inspectionRptRemarks.setRowUpdateBy(currentUsername);

		logger.debug("Insp Remark data " + inspectionRptRemarks);
		// in.add(inspectionRptRemarks);
		Response response2 = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
		
        JSONObject jsonObj = new JSONObject();
	      
			List<Object[]> docsList = serviceInspectionReport.getListOfdocsList(i);
			List<Object[]> rmkList = serviceInspectionReport.getListOfrmk(i);
			List<String> remarkList = serviceInspectionReport.getListOfremark(i);
			// logger.info("cashIfscCode" + cashBankBranch.toString());
			// System.err.println("inside cashIfscCode "+particularList.toString());
			
			JSONObject FinalJsonObj = new JSONObject();
			JSONArray jsonServiceArray = new JSONArray();
			
			FinalJsonObj.put("docDetails", docsList);
			FinalJsonObj.put("rmkDetails", remarkList);
		//	FinalJsonObj.put("rmkDetails", rmkList);
			return FinalJsonObj.toString();

		}
		
		/*
		 * @RequestMapping(value = UIActions.FORWARD_SLASH +
		 * UIActions.DELETE_PERSON_DETAILS, method = { RequestMethod.GET,
		 * RequestMethod.POST }) public ResponseEntity<String>
		 * deletePersonDetails(@RequestParam("personId") Long personId) {
		 * logger.info("In method deletePersonDetails, personId: " + personId);
		 * System.out.println("Person ID: " + personId);
		 * 
		 * boolean response = serviceInspectionReport.deletePersonDoc(personId);
		 * 
		 * if (response) { return new
		 * ResponseEntity<>("Person details deleted successfully", HttpStatus.OK); }
		 * else { return new ResponseEntity<>("Failed to delete person details",
		 * HttpStatus.INTERNAL_SERVER_ERROR); } }
		 */
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_PERSON_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deletePersonDetails(@RequestParam("personId") Long personId,
				 HttpServletRequest request, Model model) {
			logger.debug("In view inwardNo " + personId);

			boolean response = serviceInspectionReport.deletePersonDoc(personId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_ENCROACHMENT_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deleteEncroachmentDetails(@RequestParam("encroachId") Long encroachId,
				 HttpServletRequest request, Model model) {
			logger.debug("In view inwardNo " + encroachId);

			boolean response = serviceInspectionReport.deleteEncroachmentDet(encroachId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_MORTAGES_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deleteMortagesDetails(@RequestParam("mortagesId") Long mortagesId,
				 HttpServletRequest request, Model model) {
			logger.debug("In view inwardNo " + mortagesId);

			boolean response = serviceInspectionReport.deleteMortagesDet(mortagesId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_UNAUTH_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deleteUnauthDetails(@RequestParam("unAuthorisedId") Long unAuthorisedId,
				 HttpServletRequest request, Model model) {
			logger.debug("delete unauth det " + unAuthorisedId);

			boolean response = serviceInspectionReport.deleteUnauthDet(unAuthorisedId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_COU_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deleteCOUDetails(@RequestParam("couId") Long couId,
				 HttpServletRequest request, Model model) {
			logger.debug("delete couId det " + couId);

			boolean response = serviceInspectionReport.deleteCouDet(couId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_AC_UNIT_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deleteAcUnitDetails(@RequestParam("acUnitId") Long acUnitId,
				 HttpServletRequest request, Model model) {
			logger.debug("delete acUnitId det " + acUnitId);

			boolean response = serviceInspectionReport.deleteAcUnitDet(acUnitId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_MOB_TOWER_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deleteMobTowerDetails(@RequestParam("mobTowerId") Long mobTowerId,
				 HttpServletRequest request, Model model) {
			logger.debug("delete mobTowerId det " + mobTowerId);

			boolean response = serviceInspectionReport.deleteMobTowerDet(mobTowerId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_UNAUTH_CONSTR_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deleteunauthConstrDetails(@RequestParam("unconstrId") Long unconstrId,
				 HttpServletRequest request, Model model) {
			logger.debug("delete unconstrId det " + unconstrId);

			boolean response = serviceInspectionReport.deleteUnauthConstrDet(unconstrId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_UNAUTH_REPAIRS_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deleteunauthRepDetails(@RequestParam("unRepId") Long unRepId,
				 HttpServletRequest request, Model model) {
			logger.debug("delete unRepId det " + unRepId);

			boolean response = serviceInspectionReport.deleteUnauthRepDet(unRepId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_SUBLET_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deleteSubletDetails(@RequestParam("subletId") Long subletId,
				 HttpServletRequest request, Model model) {
			logger.debug("delete subletId det " + subletId);

			boolean response = serviceInspectionReport.deleteSubletDet(subletId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_DOC_DETAILS,  method = { RequestMethod.GET,
				 RequestMethod.POST })
		public @ResponseBody String deleteDocDetails(@RequestParam("documentId") Long documentId,
				 HttpServletRequest request, Model model) {
			logger.debug("delete subletId det " + documentId);

			boolean response = serviceInspectionReport.deleteDocumentDet(documentId);
			JSONObject FinalJsonObj = new JSONObject();
			if (response) {
				FinalJsonObj.put("deleteVal", true);
			} else {
				FinalJsonObj.put("deleteVal", false);
			}
			return FinalJsonObj.toString();

		}
		
		
		
		
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GET_INSP_DET_LIST_BY_LETOUT_ID, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String getInspListOfByLetout(@RequestParam("letOutId") String letOutId,
				HttpServletRequest request, HttpServletResponse response, RedirectAttributes redirectAttributes,
				HttpSession session) throws Exception {
			logger.info("inside controller of list particular   " + letOutId);

	

			JSONObject FinalJsonObj = new JSONObject();
			JSONArray jsonServiceArray = new JSONArray();

		
			int letoutId1 = Integer.valueOf(letOutId);
			System.err.println("letoutId1  "+letoutId1);
			Letout letout = serviceLetout.getLetout(Long.valueOf(letoutId1));
			
			
			String divname, unitCode = null;
			String plotrrno = null;
			String plotno = null;
			BigDecimal plotArea = null;
			String OiginEstateName = null;
			String TerminateEstateName = null;
			String estatename = null;

			/*
			 * if (letoutType.equals("99") || letoutType.equals("98")) { WayLeave wayleave =
			 * serviceWayLeave.getWayLeave(letoutId1); divname =
			 * wayleave.getOriginEstate().getUnit().getDivision().getDivision_name();
			 * OiginEstateName = wayleave.getOriginEstate().getEstate_name();
			 * TerminateEstateName = wayleave.getTerminateEstate().getEstate_name();
			 * unitCode = wayleave.getOriginEstate().getUnit().getUnit_code();
			 * 
			 * } else {
			 */
			JSONObject jsonObj = new JSONObject();
			try {
				divname = letout.getPlot().getEstate().getUnit().getDivision().getDivision_name();
				int divId = letout.getPlot().getEstate().getUnit().getDivision().getDivision_id();
				estatename = letout.getPlot().getEstate().getEstate_name();
				int estateId = letout.getPlot().getEstate().getEstate_id();
				unitCode = letout.getPlot().getEstate().getUnit().getUnit_code();
				int unitId=letout.getPlot().getEstate().getUnit().getUnit_id();
				
				plotrrno = letout.getPlot().getPlot_rrNo();
				int plotId=letout.getPlot().getPlot_id();
				plotno = letout.getPlot().getExistingPlotNo();
				plotArea = letout.getPlot().getPlot_area();

				/* } */
			
			System.err.println("division name  "+divname);
			System.err.println("estatename name  "+estatename);
			System.err.println("unitCode name  "+unitCode);
			System.err.println("plotrrno name  "+plotrrno);
			System.err.println("plotno name  "+plotno);

			

			jsonObj.put("divnameN", divname);
			jsonObj.put("estatenameN", estatename);
			jsonObj.put("unitCodeN", unitCode);
			jsonObj.put("plotrrnoN", plotrrno);
			jsonObj.put("plotnoN", plotno);
			jsonObj.put("plotAreaN", plotArea);
			jsonObj.put("divId", divId);
			jsonObj.put("estateId", estateId);
			jsonObj.put("unitId", unitId);
			jsonObj.put("plotId", plotId);
			jsonServiceArray.put(jsonObj);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			FinalJsonObj.put("inspectionDet", jsonServiceArray);

			return FinalJsonObj.toString();
		}
		
		
		@Secured(Permissions.ROLE_VIEW_INSP_RPT)
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.UPDATE_INSPECTION_REPORT_NEW, method = RequestMethod.POST)
		public String updateInspectionReport(@RequestParam("inspIdUpdate_one") Long inspRpt_Id,
				@RequestParam("forward_idz") String forward_id,
				HttpServletRequest request,
				Model model) {
			logger.debug("In view inspection report  " + inspRpt_Id);
			System.out.println("In view inspection report  " + inspRpt_Id);
			System.out.println("In view inspection report  " + inspRpt_Id);
			System.out.println("In forward id   " + forward_id);
			
			int updatedAdminId= serviceInspectionReport.updateAdminIdInspectionReport(Integer.valueOf(forward_id),inspRpt_Id);
			
			//Inspection_Report inspectionReport = serviceInspectionReport.getInspectionReportSubTable(inspRpt_Id);
			//model.addAttribute("inspectionReport", inspectionReport);
			
			
			//	model.addAttribute("inspRptDocs", inspectionReport.getInspreportDocs());
			//	model.addAttribute("inspRptRemark", inspectionReport.getInspreportRemarks());
				model.addAttribute("sizeOfPersonInfo",
						serviceInspectionReport.getInspPersonAtSiteForInspection(inspRpt_Id));
				
				try {
				List<InspectionRptPersonAtSite> listOfPersonInformation = serviceInspectionReport
						.getPersonAtSiteForView(inspRpt_Id);
				model.addAttribute("listOfPersonInformation", listOfPersonInformation);
			//	System.err.println("Size of inspPersonSite" + inspectionReport.getInspPersonAtSite().size());
			
				if(listOfPersonInformation.size()>0)
				{
					System.err.println("list of person info  " + listOfPersonInformation.get(0).getPersonAtSite());
				}
				
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
				List<InspectionReport_docs> inspDocs=serviceInspectionReport.getInspDocList(inspRpt_Id);
				List<InspectionRptPersonAtSite> inspPerson=serviceInspectionReport.getInspPersonList(inspRpt_Id);
				List<InspectionRptSublet> inspSublet=serviceInspectionReport.getInspSubletList(inspRpt_Id);
				List<InspectionRptAssignment> inspAssgn=serviceInspectionReport.getInspAssgnList(inspRpt_Id);
				List<InspectionRptChangeOfUse> inspCou=serviceInspectionReport.getInspCOUList(inspRpt_Id);
				List<InspectionRptMobileTower> inspMobTower=serviceInspectionReport.getInspMobTowerList(inspRpt_Id);
				List<InspectionRptACUnits> inspAcUnit=serviceInspectionReport.getInspAcUnitList(inspRpt_Id);
				List<InspectionRptEncroachment> inspEncr=serviceInspectionReport.getInspEncrList(inspRpt_Id);
				List<InspectionRptMortagePermission> inspMort=serviceInspectionReport.getInspMortList(inspRpt_Id);
				List<InspectionRptConstruction> inspConstr=serviceInspectionReport.getInspConstrList(inspRpt_Id);
				List<InspRepairs> inspRep=serviceInspectionReport.getInspRepList(inspRpt_Id);
				
				model.addAttribute("inspRptDocs", inspDocs);
				model.addAttribute("inspRptSublet", inspSublet);
					model.addAttribute("inspRptAssign", inspAssgn);
					model.addAttribute("inspRptCOU", inspCou);
					model.addAttribute("inspRptACUnits", inspAcUnit);
					model.addAttribute("inspRptEncrment", inspEncr);
					model.addAttribute("inspRptMobTower", inspMobTower);
					model.addAttribute("inspRptConstr", inspConstr);
					model.addAttribute("inspRptMortage", inspMort);
					model.addAttribute("inspRptUnRepair",inspRep);
			//	model.addAttribute("inspectionreportnonsubm",
				//		serviceInspectionReport.getInsnonsubmission(inspectionReport.getInspection_Rpt_Id()));

				// get logged in user id
				Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				AdminUser adminUser = (AdminUser) auth;
				model.addAttribute("loggedInUserId", adminUser.getId());
			
			// get status details from master table
			List<Plot_status> plotstatusListObj = servicePlot.getPlotStatusList();
			model.addAttribute("statusListObj", plotstatusListObj);

			// get logged in user id
		//	Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		//	AdminUser adminUser = (AdminUser) auth;
			logger.debug("Get logged in user Id  " + adminUser.getId());
			model.addAttribute("loggedInUserId", adminUser.getId());

	
			
			try {
				
				Inspection_Report inspide= serviceInspectionReport.getInspectionReportDet(Long.valueOf(inspRpt_Id));
				
				
				 Unit unitdata=serviceUnit.getUnit(inspide.getUnitId());
		 		  model.addAttribute("unitdata", unitdata);

				  Plot plotdata= servicePlot.getPlot(inspide.getPlotId());
				  model.addAttribute("plotdata", plotdata);
				  
				   Estate estateData=serviceEstate.getEstate(inspide.getEstateId());
				   model.addAttribute("estateData", estateData);
				  
				  Letout letoutData= serviceLetout.getLetout(inspide.getLetout().getLetout_id());
				  model.addAttribute("letoutData", letoutData);
				  
				  Division divData=serviceDivision.getDivision(inspide.getDivisionId());
				  model.addAttribute("divData", divData);
		
		//	int unitId = inspectionReport.getUnitId();
			String unit_id = String.valueOf(inspide.getUnitId());
			String currentUsername = currentUserName(request.getUserPrincipal());

			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);

			
			
			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
			
			
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			
			
			
			
//				System.out.println(adminUserForHO.toString()+" this is adminUserForHO");
//				System.out.println("This is adminUserForHo object --->"+adminUserForHO);

			String resultMsg = (String) request.getAttribute("resultMsg");
			logger.debug("resultMsg " + resultMsg);
			model.addAttribute("resultMsg", resultMsg);

			List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
			model.addAttribute("docTypeList", docTypeList);
			
			int inspectionReportobj = serviceInspectionReport.updateIsTab4Submitted(inspRpt_Id);
			int inspRptobj = serviceInspectionReport.updateIsFinalTabSubmitted(inspRpt_Id);
			
			model.addAttribute("inspRpt_Id", inspRpt_Id);
			
		
			
		
			

			return EomsUITiles.INSPECTIONREPORTVIEW.getTile();
		}
		
		
		
		@Secured(Permissions.ROLE_VIEW_INSP_RPT)
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.VIEW_INSPECTION_REPORT_NEW, method = RequestMethod.POST)
		public String viewInspectionReportNew(@RequestParam("inspIdd") Long inspRpt_Id,
				HttpServletRequest request,
				Model model) {
			logger.debug("In view inspection report  " + inspRpt_Id);
			System.out.println("In view inspection report  1 " + inspRpt_Id);
		
		
		//	Inspection_Report inspectionReport = serviceInspectionReport.getInspectionReportSubTable(inspRpt_Id);
			Inspection_Report inspectionRptObj = serviceInspectionReport.getInspectionReportDet(inspRpt_Id);
			model.addAttribute("inspectionReport", inspectionRptObj);
			logger.info("In  inspection report 2  " + inspRpt_Id);
			
			
			Object[] inspectionRptObj1 = serviceInspectionReport.getInspectionReportDetails(inspRpt_Id);
			logger.info("In  inspection report 3  " + inspRpt_Id);
			model.addAttribute("inspectionReport1", inspectionRptObj1);
			
				// logger.debug("inspectionReport object " + inspectionReport.toString());
				// logger.debug("inspectionReport letout " + inspectionReport.getLetout());
				// logger.debug("inspectionReport docs " + inspectionReport.getInspreportDocs()
				// + " "
				// + inspectionReport.getInspreportDocs().size());
				// logger.debug("inspectionReport remarks " +
				// inspectionReport.getInspreportRemarks() + " "
				// + inspectionReport.getInspreportRemarks().size());
			
			List<InspectionReport_docs> inspDocs=serviceInspectionReport.getInspDocList(inspRpt_Id);
			List<InspectionRptPersonAtSite> inspPerson=serviceInspectionReport.getInspPersonList(inspRpt_Id);
			List<InspectionRptEncroachment> inspEncr=serviceInspectionReport.getInspEncrList(inspRpt_Id);
			List<InspectionRptSublet> inspSublet=serviceInspectionReport.getInspSubletList(inspRpt_Id);
			List<InspectionRptAssignment> inspAssgn=serviceInspectionReport.getInspAssgnList(inspRpt_Id);
			List<InspectionRptChangeOfUse> inspCou=serviceInspectionReport.getInspCOUList(inspRpt_Id);
			List<InspectionRptMobileTower> inspMobTower=serviceInspectionReport.getInspMobTowerList(inspRpt_Id);
			List<InspectionRptACUnits> inspAcUnit=serviceInspectionReport.getInspAcUnitList(inspRpt_Id);
			
			List<InspectionRptMortagePermission> inspMort=serviceInspectionReport.getInspMortList(inspRpt_Id);
			List<InspectionRptConstruction> inspConstr=serviceInspectionReport.getInspConstrList(inspRpt_Id);
			List<InspRepairs> inspRep=serviceInspectionReport.getInspRepList(inspRpt_Id);
			// Assuming getMbPTInspectionUnlawfulObj method returns a List<InpsectionUnlawfulSubletting>
			String stringValue = Long.toString(inspRpt_Id);
			List<InpsectionUnlawfulSubletting> inspUnlawful = serviceInspectionReport.getMbPTInspectionUnlawfulObj(Integer.valueOf(stringValue));

			
			logger.info("In  inspection report 4  " + inspRpt_Id);
			
				model.addAttribute("inspRptDocs", inspDocs);
				//model.addAttribute("inspRptRemark", inspectionReport.getInspreportRemarks());
				model.addAttribute("sizeOfPersonInfo",
						serviceInspectionReport.getInspPersonAtSiteForInspection(inspRpt_Id));
				
				try {
				List<InspectionRptPersonAtSite> listOfPersonInformation = serviceInspectionReport
						.getPersonAtSiteForView(inspRpt_Id);
				model.addAttribute("listOfPersonInformation", listOfPersonInformation);
			//	System.err.println("Size of inspPersonSite" + inspectionReport.getInspPersonAtSite().size());
				logger.info("In  inspection report 5  " + inspRpt_Id);
				if(listOfPersonInformation.size()>0)
				{
					System.err.println("list of person info  " + listOfPersonInformation.get(0).getPersonAtSite());
				}
				
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
				// get sublet type list
				/*
				 * List<InspectionRptSubletType> inspRptSubletTypeList =
				 * serviceInspectionReport.getSubletTypeList();
				 * model.addAttribute("inspRptSubletTypeList",inspRptSubletTypeList);
				 */

				// get unauth construct type list
				/*
				 * List<InspectionRptUnauthConstrType> inspRptUnauthConstrType =
				 * serviceInspectionReport.getUnauthConstrType();
				 * model.addAttribute("inspRptUnauthConstrType",inspRptUnauthConstrType);
				 */
				model.addAttribute("inspRptSublet", inspSublet);
				model.addAttribute("inspRptAssign", inspAssgn);
				model.addAttribute("inspRptCOU", inspCou);
				model.addAttribute("inspRptACUnits", inspAcUnit);
				model.addAttribute("inspRptEncrment", inspEncr);
				model.addAttribute("inspRptMobTower", inspMobTower);
				model.addAttribute("inspRptConstr", inspConstr);
				model.addAttribute("inspRptMortage", inspMort);
				model.addAttribute("inspRptUnRepair",inspRep);
			//	model.addAttribute("inspUnlawful",inspUnlawful);
				
			//	model.addAttribute("inspectionreportnonsubm",
					//	serviceInspectionReport.getInsnonsubmission(inspectionReport.getInspection_Rpt_Id()));

				// get logged in user id
				Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				AdminUser adminUser = (AdminUser) auth;
				model.addAttribute("loggedInUserId", adminUser.getId());
				logger.info("In  inspection report 5  " + inspRpt_Id);
			// get status details from master table
			List<Plot_status> plotstatusListObj = servicePlot.getPlotStatusList();
			model.addAttribute("statusListObj", plotstatusListObj);

			// get logged in user id
		//	Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		//	AdminUser adminUser = (AdminUser) auth;
			logger.debug("Get logged in user Id  " + adminUser.getId());
			model.addAttribute("loggedInUserId", adminUser.getId());

			/*
			 * List<AdminUser> adminUserList = adminUserBD.getNOUsers();
			 * model.addAttribute("adminUsersListNO", adminUserList);
			 * 
			 * List<AdminUser> adminUserHONOList = adminUserBD.getHODNOUsers();
			 * model.addAttribute("adminUsersList", adminUserHONOList);
			 */
			
			try {
		
			//int unitId = inspectionReport.getUnitId();
				Inspection_Report inspide= serviceInspectionReport.getInspectionReportDet(Long.valueOf(inspRpt_Id));
				logger.error("inspide"+inspide.toString());
				model.addAttribute("inspRpt_Id", inspRpt_Id);
				
				
						 Unit unitdata=serviceUnit.getUnit(inspide.getUnitId());
				 		  model.addAttribute("unitdata", unitdata);
				 		

						  Plot plotdata= servicePlot.getPlot(inspide.getPlotId());
						  model.addAttribute("plotdata", plotdata);
						  
						   Estate estateData=serviceEstate.getEstate(inspide.getEstateId());
						   model.addAttribute("estateData", estateData);
						  
						  Letout letoutData= serviceLetout.getLetout(inspide.getLetout().getLetout_id());
						  model.addAttribute("letoutData", letoutData);
						  
						  Division divData=serviceDivision.getDivision(inspide.getDivisionId());
						  model.addAttribute("divData", divData);
				 logger.info("division data"+divData.toString());
				
			String unit_id = String.valueOf(inspide.getUnitId());
			String currentUsername = currentUserName(request.getUserPrincipal());

			String roleOfUser = adminUserBD.getRoleByUserName(currentUsername);
			System.out.println("roleOfUser" + roleOfUser);
			String userList = "";
			if (roleOfUser.equals("DO")) {
				userList = "\'NO\'";
			} else if (roleOfUser.equals("NO")) {
				userList = "\'HO\',\'DO\'";
			} else if (roleOfUser.equals("HO")) {
				userList = "\'NO\'";
			}
			System.out.println("userList" + userList);
			logger.debug("Current User :" + currentUsername + "-" + roleOfUser + ". List of :" + userList);
			List<Object[]> adminUserForHO = adminUserBD.getOfficerAuthorityMbptPropertyUnitWise(userList, unit_id);

			logger.info("In  inspection report 6  " + inspRpt_Id);
			
			System.err.println("list of ho  " + adminUserForHO.toString());

			logger.debug("Admin Users List " + adminUserForHO.indexOf(0));
			model.addAttribute("adminUsersListUnitWise1", adminUserForHO);
			
			 logger.info("adminUserForHO data"+adminUserForHO);
			
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			
			
			
			
//				System.out.println(adminUserForHO.toString()+" this is adminUserForHO");
//				System.out.println("This is adminUserForHo object --->"+adminUserForHO);

			String resultMsg = (String) request.getAttribute("resultMsg");
			logger.debug("resultMsg " + resultMsg);
			model.addAttribute("resultMsg", resultMsg);

			logger.info("In  inspection report 7  " + inspRpt_Id);
			
			List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
			model.addAttribute("docTypeList", docTypeList);
			
			logger.info("In  inspection report 8  " + inspRpt_Id);
			
			int inspectionReportobj = serviceInspectionReport.updateIsTab4Submitted(inspRpt_Id);
			int inspRptobj = serviceInspectionReport.updateIsFinalTabSubmitted(inspRpt_Id);
			
			model.addAttribute("inspRpt_Id", inspRpt_Id);
			
			Inspection_Report inspide= serviceInspectionReport.getInspectionReportDet(Long.valueOf(inspRpt_Id));
			
			 logger.info("inspection last data   "+inspide.toString());
		
			

			return EomsUITiles.INSPECTIONREPORTVIEW.getTile();
		}

		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.SAVE_PERSON_DETAILS, method = {
				RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String savePersonDet(@RequestParam("inspId") String inspId, 
                HttpServletRequest request, Model model,
				HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session)  {
		
	
			JSONObject FinalJsonObj = new JSONObject();

			FinalJsonObj.put("personsDetails", "deleted");
			return FinalJsonObj.toString();

		}
	
		@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.NEW_PREVIOUS_PFAS_LIST, method = {
		        RequestMethod.GET, RequestMethod.POST })
		public @ResponseBody String savePersonDet(@RequestParam("inspIdNew") Long inspIdNew, 
		        HttpServletRequest request, HttpServletResponse response, RedirectAttributes redirectAttributes, HttpSession session) {

		    int plotIdLatestInspec = serviceInspectionReport.getPlotIdLatestInspec(inspIdNew);

		    Long latestInspecID = serviceInspectionReport.getLatestInspectionIDOnPlot(plotIdLatestInspec);
		    System.out.println("in the new function Controller: " + inspIdNew);
		    System.out.println("in NewController plotId of latestOne is: " + plotIdLatestInspec);
		    System.out.println("previous latestInspecID id in controller: " + latestInspecID);

		    JSONObject FinalJsonObj = new JSONObject();
		    JSONArray jsonArray = new JSONArray();

		    if (latestInspecID == null) {
		        System.out.println("No second last inspection found for plotId: " + plotIdLatestInspec);
		        FinalJsonObj.put("error", "No second last inspection found for plotId: " + plotIdLatestInspec);
		    } else {
		        List<InspectionRptPersonAtSite> inspPerson = serviceInspectionReport.getInspPersonList(latestInspecID);
		        System.out.println("NewPFAS List Fetch: " + inspPerson);
		        
		        if (inspPerson.isEmpty()) {
		            System.out.println("No person found at site: " + inspPerson);
		            FinalJsonObj.put("message", "No person found at site.");
		        } else {
		            for (InspectionRptPersonAtSite person : inspPerson) {
		                JSONObject personJson = new JSONObject();
		                // Replace these fields with the actual properties of InspectionRptPersonAtSite
		                personJson.put("personName", person.getPersonAtSite());
		                personJson.put("personDesg", person.getPersonDesg());
		                personJson.put("personContactNo", person.getPersonContactNo());
		                personJson.put("personIdCard", person.getPersonIdCard());
		                personJson.put("locationPfas", person.getLocationPfas());
		                
		                // Add additional fields as needed
		                jsonArray.put(personJson);
		            }
		            FinalJsonObj.put("inspPerson", jsonArray);
		        }
		    }

		    return FinalJsonObj.toString();
		}

		

		
	

}
