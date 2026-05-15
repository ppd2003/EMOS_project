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
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.ws.Response;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.model.InspectionRptSubletDocs;
import com.example.demo.model.Inspection_Report;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import in.mbpt.estate.adminuser.bd.AdminUserBD;

import in.mbpt.estate.property.services.ServiceBreach;
import in.mbpt.estate.property.services.ServiceDivision;
import in.mbpt.estate.property.services.ServiceInspectionReport;
import in.mbpt.estate.property.services.ServiceLetout;
import in.mbpt.estate.property.services.ServicePlot;
import in.mbpt.estate.property.services.ServiceSurveyReport;
import in.mbpt.estate.property.services.ServiceUnit;
import in.mbpt.estate.ui.util.EomsUITiles;
import in.mbpt.estate.ui.util.FileUploadDownload;
import in.mbpt.estate.ui.util.UIActions;
import in.mbpt.estate.util.CurrentDateFormat;

public class InspectionReportTempController {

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

	/** The Constant logger. */
	private static final Logger logger = LoggerFactory.getLogger(InspectionReportTempController.class);

	public static String currentUserName(Principal principal) {
		return principal.getName();
	}

	/*
	 * @RequestMapping(value = { UIActions.FORWARD_SLASH +
	 * UIActions.LOAD_INSPECTION_REPORT_TEMP }, method = RequestMethod.GET) public
	 * String loadInspectionForm(HttpServletRequest request, Model model,
	 * 
	 * @ModelAttribute Inspection_Report inspectionRptObject) {
	 * logger.info("Loading Inspection Form ");
	 * 
	 * // get plot list
	 * 
	 * List<Plot> plotListObj = servicePlot.getPlotList();
	 * model.addAttribute("plotListObj",plotListObj);
	 * 
	 * 
	 * // get division list List<Division> divisionListObj =
	 * serviceDivision.getDivisionList(); model.addAttribute("divisionListObj",
	 * divisionListObj);
	 * 
	 * List<AdminUser> adminUserList = adminUserBD.getNOUsers();
	 * model.addAttribute("adminUsersList", adminUserList);
	 * 
	 * List<AdminUser> adminUserHONOList = adminUserBD.getHODNOUsers();
	 * model.addAttribute("adminUsersListHONO", adminUserHONOList);
	 * 
	 * List<InspectionDocType> docTypeList =
	 * serviceInspectionReport.getDocTypeList(); model.addAttribute("docTypeList",
	 * docTypeList); // get letout list
	 * 
	 * List<Letout> letoutListObj = serviceLetout.getLetoutList();
	 * model.addAttribute("letoutListObj",letoutListObj);
	 * 
	 * 
	 * // get sublet type list
	 * 
	 * List<InspectionRptSubletType> inspRptSubletTypeList =
	 * serviceInspectionReport.getSubletTypeList();
	 * model.addAttribute("inspRptSubletTypeList",inspRptSubletTypeList);
	 * 
	 * 
	 * // get unauth construct type list
	 * 
	 * List<InspectionRptUnauthConstrType> inspRptUnauthConstrType =
	 * serviceInspectionReport.getUnauthConstrType();
	 * model.addAttribute("inspRptUnauthConstrType",inspRptUnauthConstrType);
	 * 
	 * 
	 * // get insp rpt type list List<InspectionRptType> inspRptTypeList =
	 * serviceInspectionReport.getInspRptType();
	 * model.addAttribute("inspTypeListObj", inspRptTypeList);
	 * 
	 * model.addAttribute("inspectionRptObject", inspectionRptObject);
	 * 
	 * return EomsUITiles.INSPECTION_REPORT.getTile(); }
	 */

	/*
	 * @Secured(Permissions.ROLE_LIST_INSP_RPT)
	 * 
	 * @RequestMapping(value = { UIActions.FORWARD_SLASH +
	 * UIActions.LOAD_INSPECTION_REPORT_LIST_TEMP }, method = { RequestMethod.GET,
	 * RequestMethod.POST }) public String loadListOfInspection(HttpServletRequest
	 * request, Model model) {
	 * logger.info("Loading List Of Inspection Report Form "); // get insp rpt list
	 * 
	 * List<Inspection_Report> inspRptListObj =
	 * serviceInspectionReport.getInspRptList();
	 * model.addAttribute("inspRptListObj",inspRptListObj);
	 * 
	 * 
	 * // get unit list List<Unit> unitListObj = serviceUnit.getUnitList();
	 * model.addAttribute("unitListObj", unitListObj);
	 * 
	 * return EomsUITiles.LISTOFINSPECTIONREPORT.getTile(); }
	 */

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.GET_INSPECTION_LIST, method = RequestMethod.POST)
	public String getInspectionList(@RequestParam(value = "unitId") int unit_id,
			@RequestParam(value = "estateId") int estate_id, @RequestParam(value = "plotId") int plot_id,
			@RequestParam(value = "reportDate") @DateTimeFormat(iso = ISO.DATE) java.util.Date expectedReportDate,
			@RequestParam(value = "letoutId") int letoutId, @RequestParam(value = "isAll") boolean isAll, Model model,
			HttpServletRequest request, HttpServletResponse response, RedirectAttributes redirectAttributes,
			HttpSession session) throws Exception {
		/*
		 * java.sql.Date expectedReportsqlDate = new
		 * java.sql.Date(expectedReportDate.getTime());
		 */
		logger.debug("Inside temp controller");
		System.out.println("Inside temp controller");
		java.sql.Date expectedReportsqlDate;
		if (expectedReportDate != null) {
			expectedReportsqlDate = new java.sql.Date(expectedReportDate.getTime());
		} else {
			expectedReportsqlDate = null;
		}
		logger.debug("getInspectionList Filter Id " + unit_id + " " + estate_id + " " + plot_id + "  " + isAll + "  "
				+ letoutId + "  " + expectedReportsqlDate);

		List<Inspection_Report> inspRptListObj = new ArrayList<Inspection_Report>();
		/*
		 * JSONArray jsonEstateArray=new JSONArray(); JSONObject FinalJsonObj = new
		 * JSONObject();
		 */
		if (isAll) {
			// get insp rpt list
			List<Inspection_Report> allInspRptListObj = serviceInspectionReport.getInspRptList();
			model.addAttribute("inspRptListObj", allInspRptListObj);
			logger.debug("Getting inspection list object size " + allInspRptListObj.size());

		} else {
			List<Object[]> inspListObject = serviceInspectionReport.getInspListBasedOnFilter(unit_id, estate_id,
					plot_id, letoutId, expectedReportsqlDate);
			logger.debug("inspListObject array received  " + inspListObject.size());
			logger.debug("inspListObject array received  " + inspListObject.toString());
			System.out.println("inspListObject array received  " + inspListObject);

			if (inspListObject.size() != 0) {
				for (Object[] inspObj : inspListObject) {
					BigInteger res1 = (BigInteger) inspObj[0];
					Date res2 = (Date) inspObj[1];
					String updateBy = (String) inspObj[2];
					String res3 = (String) inspObj[3];
					Boolean res4 = (boolean) inspObj[4];
					System.out.println("inspListObject array received  updateBy" + updateBy);
					String letoutName = (String) inspObj[5];
					String plotRRNo = (String) inspObj[6];
					String plotCode = (String) inspObj[7];
					String estateName = (String) inspObj[8];
					String unitCode = (String) inspObj[9];

					// String updateBy =
					int adminId = (int) inspObj[10];

					logger.debug(letoutName + " 2. " + plotRRNo + "  3. pc " + plotCode + " u code " + unitCode);
					Letout letout = new Letout();
					letout.setLetout_name(letoutName);
					Plot plot = new Plot();
					plot.setPlot_code(plotCode);
					plot.setPlot_rrNo(plotRRNo);
					Estate e = new Estate();
					e.setEstate_name(estateName);
					Unit u = new Unit();
					u.setUnit_code(unitCode);
					e.setUnit(u);
					plot.setEstate(e);
					letout.setPlot(plot);

					AdminUser admin = new AdminUser();
					admin.setId(adminId);
					logger.debug("inspRpt elements " + res1 + "  " + res2 + "  " + res3 + "  " + res4 + " "
							+ res1.longValue());
					Inspection_Report inspRpt = new Inspection_Report();
					inspRpt.setInspection_Rpt_Id(res1.longValue());
					inspRpt.setInspection_Date(res2);
					inspRpt.setStatus(res3);
					inspRpt.setIs_verified(res4);
					inspRpt.setLetout(letout);
					inspRpt.setAdminUser(admin);
					inspRpt.setUpdateBy(updateBy);
					inspRptListObj.add(inspRpt);
					/*
					 * JSONObject jsonObj = new JSONObject(); jsonObj.put("inspId",res1);
					 * jsonObj.put("inspDate",res2); jsonObj.put("inspStatus",res3);
					 * jsonObj.put("inspIsVerified",res4); jsonEstateArray.put(jsonObj);
					 * FinalJsonObj.put("reportobject",jsonEstateArray);
					 */

				} // for loop
				String uname = "";
				String ename = "";
				String pname = "";
				String lname = "";
				for (Inspection_Report inspRpt : inspRptListObj) {
					lname = inspRpt.getLetout().getLetout_name();
					logger.debug("1. " + lname);
					pname = inspRpt.getLetout().getPlot().getPlot_rrNo();
					logger.debug("2. " + pname);
					ename = inspRpt.getLetout().getPlot().getEstate().getEstate_name();
					logger.debug("3. " + ename);
					uname = inspRpt.getLetout().getPlot().getEstate().getUnit().getUnit_code();
					logger.debug("4. " + uname);
					break;
				}
				logger.debug("lname " + lname + " pname " + pname + " ename " + ename + " uname " + uname);
				String finalLabel = "List of inspection report for ";
				if (letoutId != 0) {
					logger.debug("LetoutId Present");
					finalLabel = finalLabel + "Letout " + lname + " ";
				}
				if (plot_id != 0) {
					logger.debug("PlotId Present");
					finalLabel = finalLabel + "Plot " + pname + " ";
				}
				if (estate_id != 0) {
					logger.debug("EstateId Present");
					finalLabel = finalLabel + "Estate " + ename + " ";
				}
				if (unit_id != 0) {
					logger.debug("UnitId Present");

					finalLabel = finalLabel + "Unit " + uname + " ";
				}
				if (expectedReportsqlDate != null) {
					finalLabel = finalLabel + " on date " + expectedReportsqlDate;
					logger.debug("Final Label with date = " + finalLabel);
				}
				logger.debug("Final label = " + finalLabel);
				model.addAttribute("finalLabel", finalLabel);
			} // if
				// redirectAttributes.addFlashAttribute("inspRptListObj",inspRptListObj.toString());
			logger.debug("Getting inspection list object size " + inspRptListObj.size());
			model.addAttribute("inspRptListObj", inspRptListObj);

		}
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
		return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();
		// return "forward:"+UIActions.FORWARD_SLASH +
		// UIActions.LOAD_INSPECTION_REPORT_LIST;

	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.CREATE_INSP_RPT_SUBLET, method = RequestMethod.POST)
	public String createSublet(@ModelAttribute("inspectionreportsublet") InspectionRptSublet inspRptSublet,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			HttpServletRequest request, Model model) {
		logger.debug("In create sublet with object " + inspRptSublet.toString());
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
			/*
			 * BreachReport breach = new BreachReport(); Inspection_Report inspRpt =
			 * serviceInspectionReport.getInspectionReport(inspRptSublet.getInspectionReport
			 * ().getInspection_Rpt_Id());
			 * 
			 * Letout letout = new Letout();
			 * letout.setLetout_id(inspRpt.getLetout().getLetout_id());
			 * 
			 * breach.setLetout(letout);
			 * breach.setInspRptId(inspRptSublet.getInspectionReport().getInspection_Rpt_Id(
			 * )); breach.setStatus("RG");
			 * breach.setBreachStartDate(inspRptSublet.getFromDate());
			 * breach.setBreachSubtypeId(inspRptSublet.getBreachsubtypeId());
			 * breach.setBreachStatusId("1");
			 * 
			 * breach.setSubtableName("sublet"); breach.setSubtableId(id);
			 * 
			 * // area and major/minor i.e. type of breach BigDecimal affectedArea =
			 * inspRptSublet.getArea(); BigDecimal plotArea =
			 * inspRpt.getLetout().getPlot().getPlot_area();
			 * logger.debug("divide values "+affectedArea+"  "+plotArea); BigDecimal
			 * totalarea = calculateAreaPercentage(affectedArea, plotArea);
			 * 
			 * breach.setBreachArea(totalarea); breach.setBreachTypeId("1");
			 * breach.setRowUpdateBy(currentUsername);
			 * logger.debug("breach before submit "+breach.toString());
			 * 
			 * int breachRptId = serviceBreach.createBreachReport(breach);
			 * logger.debug("submit breach "+breachRptId);
			 */

			logger.debug("file length " + files.length);
			logger.debug("docname size " + listofDocName.size());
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
									// file = files[i];
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									// System.out.println("File submitted "+i+" "+file.getName()+"
									// "+file.getOriginalFilename());
									rptDocs.setInspReportSublet(inspRptSublet);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									logger.debug("InspRptDocs object " + rptDocs.toString());
									docList.add(rptDocs);
									logger.debug("Print list " + docList);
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

		// List<InspectionRptSublet> subletList =
		// serviceInspectionReport.getSubletList(inspRptSublet.getInspectionReport().getInspection_Rpt_Id());
		// logger.debug("Length of list "+subletList.size());

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.MODIFY_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ inspRptSublet.getInspectionReport().getInspection_Rpt_Id();
		// return new ResponseEntity<List<InspectionRptSublet>>(subletList,
		// HttpStatus.OK);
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
			/*
			 * BreachType breachType = new BreachType(); breachType.setBreachTypeId("1");
			 * breachSubType.setBreachType(breachType);
			 */
			/* breach.setBreachSubtypeId("7"); */
			breach.setBreachSubType(breachSubType);
			breach.setBreachStatusId("1");

			breach.setSubtableName("sublet");
			breach.setSubtableId(sublet.getInspRptSubletId());

			// area and major/minor i.e. type of breach
			BigDecimal affectedArea = sublet.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);
			// breach.setBreachTypeId("1");
			breach.setRowUpdateBy(currentUsername);
			logger.debug("breach before submit " + breach.toString());

			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("assignment")) {
			InspectionRptAssignment assignment = serviceInspectionReport.getAssignmentObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			// breach.setInspRptId(assignment.getInspectionReport().getInspection_Rpt_Id());
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(inspRpt.getInspection_Date());// assignment from date is not there So put insp
																	// date
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("9");
			breach.setBreachSubType(breachSubType);
			/* breach.setBreachSubtypeId("9"); */
			breach.setBreachStatusId("1");

			breach.setSubtableName("assignment");
			breach.setSubtableId(assignment.getInspRptAssignmentId());

			// area and major/minor i.e. type of breach
			BigDecimal affectedArea = assignment.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);
			// breach.setBreachTypeId("1");
			breach.setRowUpdateBy(currentUsername);
			logger.debug("breach before submit " + breach.toString());

			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("changeuser")) {
			InspectionRptChangeOfUse cou = serviceInspectionReport.getCOUObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			breach.setInspectionReport(inspRpt);
			// breach.setInspRptId(cou.getInspectionReport().getInspection_Rpt_Id());
			breach.setStatus("RG");
			breach.setBreachStartDate(cou.getFromDate());
			/* breach.setBreachSubtypeId("6"); */
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("6");
			breach.setBreachSubType(breachSubType);
			breach.setBreachStatusId("1");

			breach.setSubtableName("changeuser");
			breach.setSubtableId(cou.getInspRptChangeOfUseId());

			// area and major/minor i.e. type of breach
			BigDecimal affectedArea = cou.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);
			// breach.setBreachTypeId("1"); // major/minor
			breach.setRowUpdateBy(currentUsername);
			logger.debug("breach before submit " + breach.toString());

			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("acunits")) {
			InspectionRptACUnits acu = serviceInspectionReport.getACUObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			// breach.setInspRptId(acu.getInspectionReport().getInspection_Rpt_Id());
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(acu.getFromDate());
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("13");
			breach.setBreachSubType(breachSubType);
			/* breach.setBreachSubtypeId("13"); */
			breach.setBreachStatusId("1");

			breach.setSubtableName("acunits");
			breach.setSubtableId(acu.getInspRptACUnitId());

			// area and major/minor i.e. type of breach
			BigDecimal affectedArea = acu.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);
			// breach.setBreachTypeId("1"); // major/minor
			breach.setRowUpdateBy(currentUsername);
			logger.debug("breach before submit " + breach.toString());

			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("mobiletower")) {
			InspectionRptMobileTower mobileTower = serviceInspectionReport.getMobileTowerObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			// breach.setInspRptId(mobileTower.getInspectionReport().getInspection_Rpt_Id());
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(mobileTower.getFromDate());
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("12");
			breach.setBreachSubType(breachSubType);
			/* breach.setBreachSubtypeId("12"); */
			breach.setBreachStatusId("1");

			breach.setSubtableName("mobiletower");
			breach.setSubtableId(mobileTower.getInspRptMobTowerId());

			// area and major/minor i.e. type of breach
			/*
			 * BigDecimal affectedArea = mobileTower.getArea(); BigDecimal plotArea =
			 * inspRpt.getLetout().getPlot().getPlot_area();
			 * logger.debug("divide values "+affectedArea+"  "+plotArea); BigDecimal
			 * totalarea = calculateAreaPercentage(affectedArea, plotArea);
			 * 
			 * breach.setBreachArea(totalarea);
			 */ // Mobile Tower does not contain any area field

			// breach.setBreachTypeId("1"); // major/minor
			breach.setRowUpdateBy(currentUsername);
			logger.debug("breach before submit " + breach.toString());

			breachRptId = serviceBreach.createBreachReport(breach);
			logger.debug("submit breach " + breachRptId);
		} else if (subtableName.equals("encrment")) {
			InspectionRptEncroachment encroachment = serviceInspectionReport.getEncroachmentObjectById(valueId);

			BreachReport breach = new BreachReport();
			breach.setLetout(letout);
			// breach.setInspRptId(encroachment.getInspectionReport().getInspection_Rpt_Id());
			breach.setInspectionReport(inspRpt);
			breach.setStatus("RG");
			breach.setBreachStartDate(inspRpt.getInspection_Date());
			BreachSubType breachSubType = new BreachSubType();
			breachSubType.setBreachSubTypeId("11");
			breach.setBreachSubType(breachSubType);
			/* breach.setBreachSubtypeId("11"); */
			breach.setBreachStatusId("1");

			breach.setSubtableName("encrment");
			breach.setSubtableId(encroachment.getInspRptEncroachmentId());

			// area and major/minor i.e. type of breach
			BigDecimal affectedArea = encroachment.getArea();
			BigDecimal plotArea = inspRpt.getLetout().getPlot().getPlot_area();
			logger.debug("divide values " + affectedArea + "  " + plotArea);
			BigDecimal totalarea = calculateAreaPercentage(affectedArea, plotArea);

			breach.setBreachArea(totalarea);

			// breach.setBreachTypeId("1"); // major/minor
			breach.setRowUpdateBy(currentUsername);
			logger.debug("breach before submit " + breach.toString());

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
			logger.debug("breach before submit " + breach.toString());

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
			logger.debug("breach before submit " + breach.toString());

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
		logger.debug("In go to breach rpt breach Id " + breachId);
		if (breachId != 0) {
			// get breach object based on id and table name
			logger.debug("In go to breach report " + breachId);
			BreachReport breachObject = serviceBreach.getSubtableObject(breachId);
			model.addAttribute("breachRptObject", breachObject);
			logger.debug("breach object by id " + breachObject);
			// Inspection_Report inspRpt =
			// serviceInspectionReport.getInspectionReport(breachObject.getInspRptId());
			// model.addAttribute("inspectionReport", breachObject.getInspectionReport());
			logger.debug("get insp obj " + breachObject.getInspectionReport());
			// only constructiona nd encroachment doesnt have from and to date

			// get plot list
			List<Plot> plotListObj = servicePlot.getPlotList();
			model.addAttribute("plotListObj", plotListObj);

			// get letout list
			List<Letout> letoutListObj = serviceLetout.getLetoutList();
			model.addAttribute("letoutListObj", letoutListObj);

			List<BreachStatus> breachStatusListObj = serviceBreach.getBreachStatusList();
			model.addAttribute("breachStatusListObj", breachStatusListObj);

			List<BreachSubType> breachSubTypeListObj = serviceBreach.getBreachSubTypeList();
			model.addAttribute("breachSubTypeListObj", breachSubTypeListObj);

			/*
			 * List<BreachType> breachTypeListObj = serviceBreach.getBreachTypeList();
			 * model.addAttribute("breachTypeListObj", breachTypeListObj);
			 */
			List<Plot_status> plotstatusListObj = servicePlot.getPlotStatusList();
			model.addAttribute("statusListObj", plotstatusListObj);

			int unitId = breachObject.getLetout().getPlot().getEstate().getUnit().getUnit_id();
			int divId = breachObject.getLetout().getPlot().getEstate().getUnit().getDivision().getDivision_id();
			List<AdminUser> adminUserHONOList = adminUserBD.getNOHODUsersByMapping(unitId, divId);
			model.addAttribute("adminUsersListHONO", adminUserHONOList);

			List<AdminUser> adminUserListNO = adminUserBD.getNOUsersByMapping(unitId);
			// logger.debug("Admin Users List "+adminUserListNO.toString());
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
			HttpServletRequest request, Model model) {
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
			/*
			 * BreachReport breach = new BreachReport(); Inspection_Report inspRpt =
			 * serviceInspectionReport.getInspectionReport(inspRptAssignment.
			 * getInspectionReport().getInspection_Rpt_Id());
			 * 
			 * Letout letout = new Letout();
			 * letout.setLetout_id(inspRpt.getLetout().getLetout_id());
			 * 
			 * breach.setLetout(letout);
			 * breach.setInspRptId(inspRptAssignment.getInspectionReport().
			 * getInspection_Rpt_Id()); breach.setStatus("RG");
			 * breach.setBreachStartDate(inspRpt.getInspection_Date());// assign from date
			 * is not there So put insp date
			 * breach.setBreachSubtypeId(inspRptAssignment.getBreachsubtypeId());
			 * breach.setBreachStatusId("1");
			 * 
			 * breach.setSubtableName("assignment"); breach.setSubtableId(id);
			 * 
			 * // area and major/minor i.e. type of breach BigDecimal affectedArea =
			 * inspRptAssignment.getArea(); BigDecimal plotArea =
			 * inspRpt.getLetout().getPlot().getPlot_area();
			 * logger.debug("divide values "+affectedArea+"  "+plotArea); BigDecimal
			 * totalarea = calculateAreaPercentage(affectedArea, plotArea);
			 * 
			 * breach.setBreachArea(totalarea); breach.setBreachTypeId("1");
			 * breach.setRowUpdateBy(currentUsername);
			 * logger.debug("breach before submit "+breach.toString());
			 * 
			 * int breachRptId = serviceBreach.createBreachReport(breach);
			 * logger.debug("submit breach "+breachRptId);
			 */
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
								logger.debug("response for file upload inspection Report " + response.isStatus() + " "
										+ response.getError());

								if (response.isStatus()) {
									InspectionRptAssignmentDocs rptDocs = new InspectionRptAssignmentDocs();
									// file = files[i];
									logger.debug("  File Checking RptDocs " + file.getOriginalFilename());
									// System.out.println("File submitted "+i+" "+file.getName()+"
									// "+file.getOriginalFilename());
									rptDocs.setInspReportAssignment(inspRptAssignment);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									logger.debug("InspRptDocs object " + rptDocs.toString());
									docList.add(rptDocs);
									logger.debug("Print list " + docList);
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

		/*
		 * List<InspectionRptAssignment> subtableList =
		 * serviceInspectionReport.getAssignmentList(inspRptAssignment.
		 * getInspectionReport().getInspection_Rpt_Id());
		 * logger.debug("Length of list "+subtableList.size());
		 */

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
			HttpServletRequest request, Model model) {
		logger.debug("In create change of use with object " + inspRptCOU.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: "
				+ inspRptCOU.getRemarks() + "<br>";
		inspRptCOU.setRemarks(prepareRemark);
		inspRptCOU.setUpdateBy(currentUsername);
		inspRptCOU.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertInspChangeOfUse(inspRptCOU);
		logger.debug("After InspectionRptChangeOfUse object insert " + id);
		inspRptCOU.setInspRptChangeOfUseId(id);
		if (id != null) {
			/*
			 * BreachReport breach = new BreachReport(); Inspection_Report inspRpt =
			 * serviceInspectionReport.getInspectionReport(inspRptCOU.getInspectionReport().
			 * getInspection_Rpt_Id());
			 * 
			 * Letout letout = new Letout();
			 * letout.setLetout_id(inspRpt.getLetout().getLetout_id());
			 * 
			 * breach.setLetout(letout);
			 * breach.setInspRptId(inspRptCOU.getInspectionReport().getInspection_Rpt_Id());
			 * breach.setStatus("RG"); breach.setBreachStartDate(inspRptCOU.getFromDate());
			 * breach.setBreachSubtypeId(inspRptCOU.getBreachsubtypeId());
			 * breach.setBreachStatusId("1");
			 * 
			 * breach.setSubtableName("changeuser"); breach.setSubtableId(id);
			 * 
			 * // area and major/minor i.e. type of breach BigDecimal affectedArea =
			 * inspRptCOU.getArea(); BigDecimal plotArea =
			 * inspRpt.getLetout().getPlot().getPlot_area();
			 * logger.debug("divide values "+affectedArea+"  "+plotArea); BigDecimal
			 * totalarea = calculateAreaPercentage(affectedArea, plotArea);
			 * 
			 * breach.setBreachArea(totalarea); breach.setBreachTypeId("1"); // major/minor
			 * breach.setRowUpdateBy(currentUsername);
			 * logger.debug("breach before submit "+breach.toString());
			 * 
			 * int breachRptId = serviceBreach.createBreachReport(breach);
			 * logger.debug("submit breach "+breachRptId);
			 */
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
									// System.out.println("File submitted "+i+" "+file.getName()+"
									// "+file.getOriginalFilename());
									rptDocs.setInspReportChangeOfUse(inspRptCOU);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									logger.debug("InspRptDocs object " + rptDocs.toString());
									docList.add(rptDocs);
									logger.debug("Print list " + docList);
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
			HttpServletRequest request, Model model) {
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
			/*
			 * BreachReport breach = new BreachReport(); Inspection_Report inspRpt =
			 * serviceInspectionReport.getInspectionReport(inspRptACUnits.
			 * getInspectionReport().getInspection_Rpt_Id());
			 * 
			 * Letout letout = new Letout();
			 * letout.setLetout_id(inspRpt.getLetout().getLetout_id());
			 * 
			 * breach.setLetout(letout);
			 * breach.setInspRptId(inspRptACUnits.getInspectionReport().getInspection_Rpt_Id
			 * ()); breach.setStatus("RG");
			 * breach.setBreachStartDate(inspRptACUnits.getFromDate());
			 * breach.setBreachSubtypeId(inspRptACUnits.getBreachsubtypeId());
			 * breach.setBreachStatusId("1");
			 * 
			 * breach.setSubtableName("acunits"); breach.setSubtableId(id);
			 * 
			 * // area and major/minor i.e. type of breach BigDecimal affectedArea =
			 * inspRptACUnits.getArea(); BigDecimal plotArea =
			 * inspRpt.getLetout().getPlot().getPlot_area();
			 * logger.debug("divide values "+affectedArea+"  "+plotArea); BigDecimal
			 * totalarea = calculateAreaPercentage(affectedArea, plotArea);
			 * 
			 * breach.setBreachArea(totalarea); breach.setBreachTypeId("1"); // major/minor
			 * breach.setRowUpdateBy(currentUsername);
			 * logger.debug("breach before submit "+breach.toString());
			 * 
			 * int breachRptId = serviceBreach.createBreachReport(breach);
			 * logger.debug("submit breach "+breachRptId);
			 */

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
									logger.debug("InspRptDocs object " + rptDocs.toString());
									docList.add(rptDocs);
									logger.debug("Print list " + docList);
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

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.CREATE_INSP_RPT_MOBILE_TOWER, method = RequestMethod.POST)
	public String createMobileTower(
			@ModelAttribute("inspectionreportmobtower") InspectionRptMobileTower inspRptMobileTowerData,
			@RequestParam("file") MultipartFile[] files, @RequestParam("listofDocName") List<String> listofDocName,
			HttpServletRequest request, Model model) {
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
			/*
			 * BreachReport breach = new BreachReport(); Inspection_Report inspRpt =
			 * serviceInspectionReport.getInspectionReport(inspRptMobileTowerData.
			 * getInspectionReport().getInspection_Rpt_Id());
			 * 
			 * Letout letout = new Letout();
			 * letout.setLetout_id(inspRpt.getLetout().getLetout_id());
			 * 
			 * breach.setLetout(letout);
			 * breach.setInspRptId(inspRptMobileTowerData.getInspectionReport().
			 * getInspection_Rpt_Id()); breach.setStatus("RG");
			 * breach.setBreachStartDate(inspRptMobileTowerData.getFromDate());
			 * breach.setBreachSubtypeId(inspRptMobileTowerData.getBreachsubtypeId());
			 * breach.setBreachStatusId("1");
			 * 
			 * breach.setSubtableName("mobiletower"); breach.setSubtableId(id);
			 * 
			 * // area and major/minor i.e. type of breach BigDecimal affectedArea =
			 * inspRptMobileTowerData.getArea(); BigDecimal plotArea =
			 * inspRpt.getLetout().getPlot().getPlot_area();
			 * logger.debug("divide values "+affectedArea+"  "+plotArea); BigDecimal
			 * totalarea = calculateAreaPercentage(affectedArea, plotArea);
			 * 
			 * breach.setBreachArea(totalarea); //Mobile Tower does not contain any area
			 * field
			 * 
			 * breach.setBreachTypeId("1"); // major/minor
			 * breach.setRowUpdateBy(currentUsername);
			 * logger.debug("breach before submit "+breach.toString());
			 * 
			 * int breachRptId = serviceBreach.createBreachReport(breach);
			 * logger.debug("submit breach "+breachRptId);
			 */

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
									// System.out.println("File submitted "+i+" "+file.getName()+"
									// "+file.getOriginalFilename());
									rptDocs.setInspectionRptMobileTower(inspRptMobileTowerData);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									logger.debug("InspRptDocs object " + rptDocs.toString());
									docList.add(rptDocs);
									logger.debug("Print list " + docList);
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
			HttpServletRequest request, Model model) {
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
			/*
			 * BreachReport breach = new BreachReport(); Inspection_Report inspRpt =
			 * serviceInspectionReport.getInspectionReport(inspRptEncrment.
			 * getInspectionReport().getInspection_Rpt_Id());
			 * 
			 * Letout letout = new Letout();
			 * letout.setLetout_id(inspRpt.getLetout().getLetout_id());
			 * 
			 * breach.setLetout(letout);
			 * breach.setInspRptId(inspRptEncrment.getInspectionReport().
			 * getInspection_Rpt_Id()); breach.setStatus("RG");
			 * breach.setBreachStartDate(inspRpt.getInspection_Date());
			 * breach.setBreachSubtypeId(inspRptEncrment.getBreachsubtypeId());
			 * breach.setBreachStatusId("1");
			 * 
			 * breach.setSubtableName("encrment"); breach.setSubtableId(id);
			 * 
			 * // area and major/minor i.e. type of breach BigDecimal affectedArea =
			 * inspRptEncrment.getArea(); BigDecimal plotArea =
			 * inspRpt.getLetout().getPlot().getPlot_area();
			 * logger.debug("divide values "+affectedArea+"  "+plotArea); BigDecimal
			 * totalarea = calculateAreaPercentage(affectedArea, plotArea);
			 * 
			 * breach.setBreachArea(totalarea);
			 * 
			 * breach.setBreachTypeId("1"); // major/minor
			 * breach.setRowUpdateBy(currentUsername);
			 * logger.debug("breach before submit "+breach.toString());
			 * 
			 * int breachRptId = serviceBreach.createBreachReport(breach);
			 * logger.debug("submit breach "+breachRptId);
			 */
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
									// System.out.println("File submitted "+i+" "+file.getName()+"
									// "+file.getOriginalFilename());
									rptDocs.setInspectionRptEncroachment(inspRptEncrment);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									logger.debug("InspRptDocs object " + rptDocs.toString());
									docList.add(rptDocs);
									logger.debug("Print list " + docList);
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
			HttpServletRequest request, Model model) {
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
			/*
			 * BreachReport breach = new BreachReport(); Inspection_Report inspRpt =
			 * serviceInspectionReport.getInspectionReport(inspRptEncrment.
			 * getInspectionReport().getInspection_Rpt_Id());
			 * 
			 * Letout letout = new Letout();
			 * letout.setLetout_id(inspRpt.getLetout().getLetout_id());
			 * 
			 * breach.setLetout(letout);
			 * breach.setInspRptId(inspRptEncrment.getInspectionReport().
			 * getInspection_Rpt_Id()); breach.setStatus("RG");
			 * breach.setBreachStartDate(inspRpt.getInspection_Date());
			 * breach.setBreachSubtypeId(inspRptEncrment.getBreachsubtypeId());
			 * breach.setBreachStatusId("1");
			 * 
			 * breach.setSubtableName("constr"); breach.setSubtableId(id);
			 * 
			 * // area and major/minor i.e. type of breach BigDecimal affectedArea =
			 * inspRptEncrment.getArea(); BigDecimal plotArea =
			 * inspRpt.getLetout().getPlot().getPlot_area();
			 * logger.debug("divide values "+affectedArea+"  "+plotArea); BigDecimal
			 * totalarea = calculateAreaPercentage(affectedArea, plotArea);
			 * 
			 * breach.setBreachArea(totalarea);
			 * 
			 * breach.setBreachTypeId("1"); // major/minor
			 * breach.setRowUpdateBy(currentUsername);
			 * logger.debug("breach before submit "+breach.toString());
			 * 
			 * int breachRptId = serviceBreach.createBreachReport(breach);
			 * logger.debug("submit breach "+breachRptId);
			 */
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
									// System.out.println("File submitted "+i+" "+file.getName()+"
									// "+file.getOriginalFilename());
									rptDocs.setInspectionRptConstruction(inspRptConstr);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									logger.debug("InspRptDocs object " + rptDocs.toString());
									docList.add(rptDocs);
									logger.debug("Print list " + docList);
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
			HttpServletRequest request, Model model) {
		logger.debug("In create mortage data with object " + inspRptMortage.toString());
		String currentUsername = currentUserName(request.getUserPrincipal());
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());

		/*
		 * String prepareRemark =
		 * " Date: "+updateTimestamp+" User: "+currentUsername+" <br>Remark: "
		 * +inspRptMortage.getRemarks()+"<br>";
		 * inspRptMortage.setRemarks(prepareRemark);
		 */
		inspRptMortage.setUpdateBy(currentUsername);
		inspRptMortage.setUpdateTimestamp(updateTimestamp);

		Long id = serviceInspectionReport.insertInspMortage(inspRptMortage);
		logger.debug("After InspectionRptMortagePermission object insert " + id);

		inspRptMortage.setInspRptMtrgPermissionId(id);
		if (id != null) {
			/*
			 * BreachReport breach = new BreachReport(); Inspection_Report inspRpt =
			 * serviceInspectionReport.getInspectionReport(inspRptEncrment.
			 * getInspectionReport().getInspection_Rpt_Id());
			 * 
			 * Letout letout = new Letout();
			 * letout.setLetout_id(inspRpt.getLetout().getLetout_id());
			 * 
			 * breach.setLetout(letout);
			 * breach.setInspRptId(inspRptEncrment.getInspectionReport().
			 * getInspection_Rpt_Id()); breach.setStatus("RG");
			 * breach.setBreachStartDate(inspRpt.getInspection_Date());
			 * breach.setBreachSubtypeId(inspRptEncrment.getBreachsubtypeId());
			 * breach.setBreachStatusId("1");
			 * 
			 * breach.setSubtableName("mortage"); breach.setSubtableId(id);
			 * 
			 * // area and major/minor i.e. type of breach BigDecimal affectedArea =
			 * inspRptEncrment.getArea(); BigDecimal plotArea =
			 * inspRpt.getLetout().getPlot().getPlot_area();
			 * logger.debug("divide values "+affectedArea+"  "+plotArea); BigDecimal
			 * totalarea = calculateAreaPercentage(affectedArea, plotArea);
			 * 
			 * breach.setBreachArea(totalarea);
			 * 
			 * breach.setBreachTypeId("1"); // major/minor
			 * breach.setRowUpdateBy(currentUsername);
			 * logger.debug("breach before submit "+breach.toString());
			 * 
			 * int breachRptId = serviceBreach.createBreachReport(breach);
			 * logger.debug("submit breach "+breachRptId);
			 */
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
									// System.out.println("File submitted "+i+" "+file.getName()+"
									// "+file.getOriginalFilename());
									rptDocs.setInspMortagePermission(inspRptMortage);
									rptDocs.setInspRptDocName(docName);
									rptDocs.setRowUpdateBy(currentUsername);
									rptDocs.setUpdateBy(currentUsername);
									rptDocs.setDocLink(response.getError());
									rptDocs.setUpdateTimestamp(updateTimestamp);
									logger.debug("InspRptDocs object " + rptDocs.toString());
									docList.add(rptDocs);
									logger.debug("Print list " + docList);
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

	/*
	 * @Secured(Permissions.ROLE_ADD_INSP_RPT)
	 * 
	 * @RequestMapping(value = UIActions.FORWARD_SLASH +
	 * UIActions.CREATE_INSPECTION_REPORT_TEMP, method = RequestMethod.POST) public
	 * String createInspectionReportTemp(@ModelAttribute("inspectionreport")
	 * Inspection_ReportTemp inspectionReport,
	 * 
	 * @RequestParam("listofDocName") String listofDocName,
	 * 
	 * @RequestParam("listofInspRptPersonAtSite") String listofPersonInfo,
	 * 
	 * @RequestParam("listofInspRptSublet") String listofInspRptSublet,
	 * 
	 * @RequestParam("file") MultipartFile[] files, @RequestParam(value = "Remarks")
	 * String remarks, HttpServletRequest request, Model model) {
	 * logger.debug("In create inspection report " + inspectionReport.toString() +
	 * " remarks = " + remarks + " doc Name " + listofDocName.length());
	 * logger.debug("markedBySurvey create inspection " +
	 * inspectionReport.isCreatedBySurvey()); logger.debug("listofPersonInfo " +
	 * listofPersonInfo);
	 * 
	 * if (inspectionReport.isCreatedBySurvey()) { logger.debug("srvObs object " +
	 * inspectionReport.getSurveyRptObservation()); logger.debug("srvObs object id "
	 * + inspectionReport.getSurveyRptObservation().getSurveyRptObservationId());
	 * logger.debug("breach sub type create inspection " +
	 * inspectionReport.getSurveyRptObservation().getBreachSubType()); } //
	 * logger.debug("In create inspection report 1 //
	 * "+inspectionReport.getInspreportRemarks().toString()); String currentUsername
	 * = currentUserName(request.getUserPrincipal()); Timestamp updateTimestamp =
	 * new Timestamp(System.currentTimeMillis());
	 * inspectionReport.setUpdateBy(currentUsername);
	 * inspectionReport.setUpdateTimestamp(updateTimestamp);
	 * inspectionReport.setRowUpdateBy(currentUsername);
	 * inspectionReport.setStatus("RG");
	 * 
	 * DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter
	 * .ofPattern("dd/MM/uuuu'T'HH:mm:ss");
	 * 
	 * 
	 * //Instance with given offset OffsetDateTime odtInstanceAtOffset =
	 * OffsetDateTime.parse(inspectionReport.getObservation_Date(),
	 * DATE_TIME_FORMATTER);
	 * 
	 * //Formatting to string String dateStringInUTC =
	 * odtInstanceAtOffset.format(DATE_TIME_FORMATTER);
	 * 
	 * inspectionReport.setObservation_Date(inspectionReport.getObservation_Date());
	 * logger.debug("get NO selected " + inspectionReport.getAdminUser().getId());
	 * Long inspRprId =
	 * serviceInspectionReport.createInspectionReportTemp(inspectionReport);
	 * 
	 * logger.debug("Response createInspectionReport " + inspRprId);
	 * inspectionReport.setInspection_Rpt_Id(inspRprId);
	 * 
	 * // List<InspectionRptRemarks> in = new ArrayList<InspectionRptRemarks>();
	 * 
	 * TypeReference<Collection<InspectionRptSublet>> mapSublet = new
	 * TypeReference<Collection<InspectionRptSublet>>() {}; try{
	 * if(!listofInspRptSublet.equals("null")) { Collection<InspectionRptSublet>
	 * readSublet = new ObjectMapper().readValue(listofInspRptSublet, mapSublet);
	 * logger.debug("InspectionRptSublet readValues :"+readSublet.toString()
	 * +" Size "+readSublet.size());
	 * 
	 * //model.addAttribute("listofRRLandValue", readRRLandValues);
	 * 
	 * for(InspectionRptSublet inspsubletObj:readSublet) { String prepareRemark =
	 * " Date: "+updateTimestamp+" User: "+currentUsername+" <br>Remark: "
	 * +inspsubletObj.getRemarks()+"<br>"; inspsubletObj.setRemarks(prepareRemark);
	 * inspsubletObj.setUpdateBy(currentUsername);
	 * inspsubletObj.setUpdateTimestamp(updateTimestamp);
	 * //inspsubletObj.setRowUpdateBy(currentUsername);
	 * inspsubletObj.setInspectionReport(inspectionReport);
	 * //logger.debug("InspectionRptSublet Single Obj ==> "+inspsubletObj); Response
	 * responseInspSublet = serviceInspectionReport.insertInspSublet(inspsubletObj);
	 * logger.debug("After InspectionRptSublet object insert "+responseInspSublet.
	 * isStatus()); } } } catch (JsonParseException e) {
	 * logger.debug("Exception readInspRptSubtableValues 1 "+e.getMessage());
	 * e.printStackTrace(); } catch (JsonMappingException e) {
	 * logger.debug("Exception readInspRptSubtableValues 2 "+e.getMessage());
	 * e.printStackTrace(); } catch (IOException e) {
	 * logger.debug("Exception readInspRptSubtableValues 3 "+e.getMessage());
	 * e.printStackTrace(); }
	 * 
	 * String prepareRemark = null; if (inspRprId != null) { if (!remarks.isEmpty())
	 * { InspectionRptRemarksTemp inspectionRptRemarks = new
	 * InspectionRptRemarksTemp(); prepareRemark = " Date: " + updateTimestamp +
	 * " User: " + currentUsername + " <br>Remark: " + remarks + "<br>";
	 * inspectionRptRemarks.setInspReport(inspectionReport);
	 * inspectionRptRemarks.setRemark(prepareRemark);
	 * inspectionRptRemarks.setUpdateBy(currentUsername);
	 * inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
	 * inspectionRptRemarks.setRowUpdateBy(currentUsername);
	 * 
	 * logger.debug("Insp Remark data " + inspectionRptRemarks); //
	 * in.add(inspectionRptRemarks); Response response =
	 * serviceInspectionReport.createInspectionRemarkTemp(inspectionRptRemarks);
	 * logger.debug("Insp Remark create response " + response.isStatus()); }
	 * 
	 * if (!listofPersonInfo.equals("null")) {
	 * TypeReference<Collection<InspectionRptPersonAtSiteTemp>> mapType = new
	 * TypeReference<Collection<InspectionRptPersonAtSiteTemp>>() { };
	 * 
	 * try { Collection<InspectionRptPersonAtSiteTemp> readValues1 = new
	 * ObjectMapper().readValue(listofPersonInfo, mapType);
	 * logger.debug("InspectionRptPersonAtSite readValues :" +
	 * readValues1.toString() + " Size " + readValues1.size());
	 * 
	 * for (InspectionRptPersonAtSiteTemp inspObject : readValues1) {
	 * inspObject.setInspectionReport(inspectionReport);
	 * inspObject.setUpdateBy(currentUsername);
	 * inspObject.setUpdateTimestamp(updateTimestamp);
	 * inspObject.setRowUpdateBy(currentUsername); inspObject.setActive(true);
	 * logger.debug("InspectionRptPersonAtSite Single Obj ==> " + inspObject);
	 * Response response =
	 * serviceInspectionReport.createInspPersonInfoTemp(inspObject);
	 * logger.debug("After InspectionRptPersonAtSite object insert " +
	 * response.isStatus());
	 * 
	 * }
	 * 
	 * } catch (JsonParseException e) { logger.debug("Exception readvalue 1 " +
	 * e.getMessage()); e.printStackTrace(); } catch (JsonMappingException e) {
	 * logger.debug("Exception readvalue 2 " + e.getMessage()); e.printStackTrace();
	 * } catch (IOException e) { logger.debug("Exception readvalue 3 " +
	 * e.getMessage()); e.printStackTrace(); }
	 * 
	 * } // if checking null
	 * 
	 * logger.debug("Files No " + files.equals(null));
	 * 
	 * TypeReference<Collection<InspectionReport_docsTemp>> mapType = new
	 * TypeReference<Collection<InspectionReport_docsTemp>>() { };
	 * logger.debug("File size and doclist length " + !listofDocName.equals("null")
	 * + "    " + files.length);
	 * 
	 * if (!files.equals(null) && !listofDocName.equals("null")) {
	 * List<InspectionReport_docsTemp> inspReportDocList = new
	 * ArrayList<InspectionReport_docsTemp>(); MultipartFile file; try {
	 * Collection<InspectionReport_docsTemp> readValues = new
	 * ObjectMapper().readValue(listofDocName, mapType);
	 * logger.debug("InspectionReport_docs readValues :" + readValues.toString() +
	 * " Size " + readValues.size()); int i = 0;
	 * 
	 * for (InspectionReport_docsTemp inspDocObject : readValues) { logger.debug(i +
	 * " InspDoc object " + inspDocObject); // save the documents in database for (;
	 * i < files.length;) {
	 * 
	 * file = files[i]; if (!file.isEmpty()) {
	 * 
	 * Response response =
	 * fileUploadDownload.uploadFileOnServer("Inspection Report",
	 * Math.toIntExact(inspRprId),
	 * Integer.toString(inspDocObject.getInspDocTypeId()), file);
	 * logger.debug("response for file upload inspection Report " +
	 * response.isStatus() + " " + response.getError());
	 * 
	 * if (response.isStatus()) { InspectionReport_docsTemp inspRptDocs = new
	 * InspectionReport_docsTemp(); // file = files[i];
	 * logger.debug("  File Checking inspRptDocs " + file.getOriginalFilename()); //
	 * System.out.println("File submitted "+i+" "+file.getName()+" //
	 * "+file.getOriginalFilename()); inspRptDocs.setInspReport(inspectionReport);
	 * inspRptDocs.setInspRptDocName(inspDocObject.getInspRptDocName());
	 * inspRptDocs.setInspDocTypeId(inspDocObject.getInspDocTypeId());
	 * inspRptDocs.setRowUpdateBy(currentUsername);
	 * inspRptDocs.setUpdateBy(currentUsername);
	 * inspRptDocs.setDocLink(response.getError());
	 * inspRptDocs.setUpdateTimestamp(updateTimestamp);
	 * logger.debug("InspRptDocs object " + inspRptDocs.getInspDocTypeId() + "  " +
	 * inspRptDocs.toString()); inspReportDocList.add(inspRptDocs);
	 * logger.debug("Print list " + inspReportDocList); } // if response ends } //
	 * if file empty ends i++; break; } // for loop file ends } // for loop InspDoc
	 * obj ends } // try catch (JsonParseException e) {
	 * logger.debug("Exception readvalue 1 " + e.getMessage()); e.printStackTrace();
	 * } catch (JsonMappingException e) { logger.debug("Exception readvalue 2 " +
	 * e.getMessage()); e.printStackTrace(); } catch (IOException e) {
	 * logger.debug("Exception readvalue 3 " + e.getMessage()); e.printStackTrace();
	 * } Response responseInspRptDocs =
	 * serviceInspectionReport.createInspRptDocsTemp(inspReportDocList);
	 * logger.debug("created InspRptDocs " + responseInspRptDocs.isStatus());
	 * 
	 * }
	 * 
	 * if (inspectionReport.isCreatedBySurvey()) { // update SurveyRptObservation
	 * field 'createdInspection' as true int result =
	 * serviceBreach.updateSurveyObservation(
	 * inspectionReport.getSurveyRptObservation().getSurveyRptObservationId(), 2);
	 * logger.debug("updated SurveyRptObservation result for inspection rpt " +
	 * result); } // Mail sending function. Get Inspection_Report object;
	 * Inspection_Report inspObject =
	 * serviceInspectionReport.getInspectionReport(inspRprId); if (inspObject !=
	 * null) { logger.debug("inspObject admin " +
	 * inspObject.getAdminUser().toString()); Response emailresponse =
	 * mailer.notifyAuthorisedPerson(inspObject.getAdminUser().getEmail(),
	 * inspObject.getAdminUser().getName(), "Inspection Report",
	 * inspObject.getInspection_Date().toString(), inspObject.getStatus());
	 * logger.debug("email sendig after registration " + emailresponse); } } // if
	 * insp else {
	 * logger.debug("Inspection id null. Could not create inspection report");
	 * 
	 * // update inspection_report field createdBySurvey as 'false' as creation
	 * failed // int resultInspUpdate = serviceInspectionReport.update
	 * 
	 * } // return "forward:"+UIActions.FORWARD_SLASH + //
	 * UIActions.VIEW_INSPECTION_REPORT+"?inspection_Rpt_Id="+inspRprId;//
	 * EomsUITiles.INSPECTIONREPORTVIEW.getTile();
	 * 
	 * ////////////////////////////////////////////////////////////////////
	 * 
	 * // Inspection_Report inspectionRptObject = //
	 * serviceInspectionReport.getInspectionReportSubTable(inspRpt_Id);
	 * 
	 * // logger.debug("getting object "+inspectionRptObject.toString()); //
	 * model.addAttribute("update",true);
	 * 
	 * // get division list
	 * 
	 * List<Division> divisionListObj = serviceDivision.getDivisionList();
	 * model.addAttribute("divisionListObj", divisionListObj);
	 * 
	 * 
	 * // get letout object
	 * 
	 * Letout letout =
	 * serviceLetout.getLetout(inspectionReport.getLetout().getLetout_id());
	 * model.addAttribute("letoutObject", letout);
	 * 
	 * 
	 * // get insp rpt type list
	 * 
	 * List<InspectionRptType> inspRptTypeList =
	 * serviceInspectionReport.getInspRptType();
	 * model.addAttribute("inspTypeListObj", inspRptTypeList);
	 * model.addAttribute("inspRptReLoad", true);
	 * model.addAttribute("inspectionRptObject", inspectionReport);
	 * model.addAttribute("inspRptRemark", prepareRemark);
	 * 
	 * // model.addAttribute("inspRptDocs",
	 * inspectionRptObject.getInspreportDocs());
	 * 
	 * model.addAttribute("inspRptDocs", inspectionRptObject.getInspreportDocs());
	 * model.addAttribute("inspRptRemark",
	 * inspectionRptObject.getInspreportRemarks());
	 * model.addAttribute("inspRptSublet",
	 * inspectionRptObject.getInspreportSublet());
	 * 
	 * 
	 * // return EomsUITiles.INSPECTION_REPORT.getTile();
	 * 
	 * return "forward:" + UIActions.FORWARD_SLASH +
	 * UIActions.MODIFY_INSPECTION_REPORT_TEMP + "?inspection_Rpt_Id=" +
	 * inspectionReport.getInspection_Rpt_Id(); }
	 */
	@Secured(Permissions.ROLE_VIEW_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.VIEW_INSPECTION_REPORT, method = RequestMethod.POST)
	public String viewInspectionReport(@RequestParam("inspection_Rpt_Id") Long inspRpt_Id, HttpServletRequest request,
			Model model) {
		logger.debug("In view inspection report  " + inspRpt_Id);

		Inspection_Report inspectionReport = serviceInspectionReport.getInspectionReportSubTable(inspRpt_Id);
		model.addAttribute("inspectionReport", inspectionReport);
		if (inspectionReport != null) {
			logger.debug("inspectionReport object " + inspectionReport.toString());
			logger.debug("inspectionReport letout " + inspectionReport.getLetout());
			logger.debug("inspectionReport docs " + inspectionReport.getInspreportDocs() + "  "
					+ inspectionReport.getInspreportDocs().size());
			logger.debug("inspectionReport remarks " + inspectionReport.getInspreportRemarks() + "  "
					+ inspectionReport.getInspreportRemarks().size());
			model.addAttribute("inspRptDocs", inspectionReport.getInspreportDocs());
			model.addAttribute("inspRptRemark", inspectionReport.getInspreportRemarks());
			model.addAttribute("listOfPersonInformation", inspectionReport.getInspPersonAtSite());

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
			model.addAttribute("inspRptSublet", inspectionReport.getInspreportSublet());
			model.addAttribute("inspRptAssign", inspectionReport.getInspreportAssignment());
			model.addAttribute("inspRptCOU", inspectionReport.getInspreportCOU());
			model.addAttribute("inspRptACUnits", inspectionReport.getInspreportACUnit());
			model.addAttribute("inspRptEncrment", inspectionReport.getInspreportEncr());
			model.addAttribute("inspRptMobTower", inspectionReport.getInspreportMobTower());
			model.addAttribute("inspRptConstr", inspectionReport.getInspreportConstr());
			model.addAttribute("inspRptMortage", inspectionReport.getInspreportMortageMgmt());
			// get logged in user id
			Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			AdminUser adminUser = (AdminUser) auth;
			model.addAttribute("loggedInUserId", adminUser.getId());
		}
		// get status details from master table
		List<Plot_status> plotstatusListObj = servicePlot.getPlotStatusList();
		model.addAttribute("statusListObj", plotstatusListObj);

		// get logged in user id
		Object auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		AdminUser adminUser = (AdminUser) auth;
		logger.debug("Get logged in user Id  " + adminUser.getId());
		model.addAttribute("loggedInUserId", adminUser.getId());

		/*
		 * List<AdminUser> adminUserList = adminUserBD.getNOUsers();
		 * model.addAttribute("adminUsersListNO", adminUserList);
		 * 
		 * List<AdminUser> adminUserHONOList = adminUserBD.getHODNOUsers();
		 * model.addAttribute("adminUsersList", adminUserHONOList);
		 */
		int unitId = inspectionReport.getLetout().getPlot().getEstate().getUnit().getUnit_id();
		int divId = inspectionReport.getLetout().getPlot().getEstate().getUnit().getDivision().getDivision_id();
		List<AdminUser> adminUserHONOList = adminUserBD.getNOHODUsersByMapping(unitId, divId);
		// logger.debug("Admin Users List "+adminUserHONOList.toString());
		model.addAttribute("adminUsersList", adminUserHONOList);

		List<AdminUser> adminUserListNO = adminUserBD.getNOUsersByMapping(unitId);
		// logger.debug("Admin Users List "+adminUserListNO.toString());
		model.addAttribute("adminUsersListNO", adminUserListNO);

		List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
		model.addAttribute("docTypeList", docTypeList);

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

	@RequestMapping(value = UIActions.FORWARD_SLASH
			+ UIActions.DELETE_INSPECTION_OBSERVATION, method = RequestMethod.POST)
	public String deleteInspectionObservation(@RequestParam("delete_Obs_id") int delete_Obs_id,
			HttpServletRequest request, Model model) {
		logger.debug("In delete inspObservation " + delete_Obs_id);

		return "forward:" + UIActions.FORWARD_SLASH + UIActions.VIEW_INSPECTION_REPORT + "?inspection_Rpt_Id="
				+ delete_Obs_id;
		// return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();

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

			logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		if (verifyResponse.isStatus()) {
			// get Inspection_Report object;
			Inspection_Report inspObject = serviceInspectionReport.getInspectionReport(inspRpt_Id);
			Response emailresponse = mailer.notifyAuthorisedPerson(inspObject.getAdminUser().getEmail(),
					inspObject.getAdminUser().getName(), "Inspection Report",
					inspObject.getInspection_Date().toString(), inspObject.getStatus(),null);
			logger.debug("email sendig after verify " + emailresponse);
		}

		// get insp rpt list
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);

		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();

	}

	/*
	 * @Secured(Permissions.ROLE_EDIT_INSP_RPT)
	 * 
	 * @RequestMapping(value = UIActions.FORWARD_SLASH +
	 * UIActions.MODIFY_INSPECTION_REPORT_TEMP, method = RequestMethod.POST) public
	 * String modifyInspectionReportTemp(@RequestParam("inspection_Rpt_Id") Long
	 * inspRpt_Id, HttpServletRequest request, Model model) {
	 * logger.debug("In modify inspection report " + inspRpt_Id);
	 * 
	 * Inspection_ReportTemp inspectionRptObject =
	 * serviceInspectionReport.getInspectionReportSubTableTemp(inspRpt_Id);
	 * logger.debug("getting object " + inspectionRptObject.toString());
	 * 
	 * if(inspectionRptObject.isMarkedBySurvey() == true) {
	 * model.addAttribute("makedbysurvey", true); } else
	 * if(inspectionRptObject.isMarkedBySurvey() == false)
	 * {model.addAttribute("makedbysurvey", false);}
	 *****************************
	 * 
	 * if (inspectionRptObject.isCreatedBySurvey() == true) {
	 * model.addAttribute("markedbysurvey", true); } else if
	 * (inspectionRptObject.isCreatedBySurvey() == false) {
	 * model.addAttribute("markedbysurvey", false); }
	 * 
	 * model.addAttribute("update", true); // get logged in user id Object auth =
	 * SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	 * AdminUser adminUser = (AdminUser) auth; model.addAttribute("loggedInUserId",
	 * adminUser.getId()); // model.addAttribute("inspRptReLoad", true); // get
	 * letout object Letout letout =
	 * serviceLetout.getLetout(inspectionRptObject.getLetout().getLetout_id());
	 * model.addAttribute("letoutObject", letout);
	 * 
	 * List<BreachSubType> breachSubTypeListObj =
	 * serviceBreach.getBreachSubTypeList();
	 * model.addAttribute("breachSubTypeListObj", breachSubTypeListObj);
	 * 
	 * // get plot list
	 * 
	 * List<Plot> plotListObj = servicePlot.getPlotList();
	 * model.addAttribute("plotListObj",plotListObj);
	 * 
	 * // get letout list List<Letout> letoutListObj =
	 * serviceLetout.getLetoutList();
	 * model.addAttribute("letoutListObj",letoutListObj);
	 * 
	 * // get division list List<Division> divisionListObj =
	 * serviceDivision.getDivisionList(); model.addAttribute("divisionListObj",
	 * divisionListObj);
	 * 
	 * 
	 * List<AdminUser> adminUserList = adminUserBD.getNOUsers();
	 * model.addAttribute("adminUsersList", adminUserList);
	 * 
	 * List<AdminUser> adminUserHONOList = adminUserBD.getHODNOUsers();
	 * model.addAttribute("adminUsersListHONO", adminUserHONOList);
	 * 
	 * int unitId =
	 * inspectionRptObject.getLetout().getPlot().getEstate().getUnit().getUnit_id();
	 * int divId =
	 * inspectionRptObject.getLetout().getPlot().getEstate().getUnit().getDivision()
	 * .getDivision_id(); List<AdminUser> adminUserHONOList =
	 * adminUserBD.getNOHODUsersByMapping(unitId, divId);
	 * model.addAttribute("adminUsersListHONO", adminUserHONOList);
	 * 
	 * List<AdminUser> adminUserListNO = adminUserBD.getNOUsersByMapping(unitId); //
	 * logger.debug("Admin Users List "+adminUserListNO.toString());
	 * model.addAttribute("adminUsersList", adminUserListNO); // get sublet type
	 * list
	 * 
	 * List<InspectionRptSubletType> inspRptSubletTypeList =
	 * serviceInspectionReport.getSubletTypeList();
	 * model.addAttribute("inspRptSubletTypeList",inspRptSubletTypeList);
	 * 
	 * 
	 * // get unauth construct type list
	 * 
	 * List<InspectionRptUnauthConstrType> inspRptUnauthConstrType =
	 * serviceInspectionReport.getUnauthConstrType();
	 * model.addAttribute("inspRptUnauthConstrType",inspRptUnauthConstrType);
	 * 
	 * 
	 * // get insp rpt type list List<InspectionRptType> inspRptTypeList =
	 * serviceInspectionReport.getInspRptType();
	 * model.addAttribute("inspTypeListObj", inspRptTypeList);
	 * 
	 * List<InspectionRptConstrType> inspConstrType =
	 * serviceInspectionReport.getConstrType(); model.addAttribute("constrType",
	 * inspConstrType);
	 * 
	 * model.addAttribute("inspectionRptObject", inspectionRptObject);
	 * model.addAttribute("inspRptDocs", inspectionRptObject.getInspreportDocs());
	 * model.addAttribute("inspRptRemark",
	 * inspectionRptObject.getInspreportRemarks());
	 * model.addAttribute("listOfPersonInformation",
	 * inspectionRptObject.getInspPersonAtSite()); //
	 * model.addAttribute("inspRptSublet", //
	 * inspectionRptObject.getInspreportSublet());
	 * 
	 * InspectionRptSubletTemp inspSublet = new InspectionRptSubletTemp();
	 * InspectionRptAssignmentTemp inspAssignment = new
	 * InspectionRptAssignmentTemp(); InspectionRptChangeOfUseTemp inspChangeOfUse =
	 * new InspectionRptChangeOfUseTemp(); InspectionRptACUnitsTemp inspACUnits =
	 * new InspectionRptACUnitsTemp(); InspectionRptMobileTowerTemp inspMobileTower
	 * = new InspectionRptMobileTowerTemp(); InspectionRptEncroachmentTemp
	 * inspEncroachment = new InspectionRptEncroachmentTemp();
	 * InspectionRptConstructionTemp inspConstruction = new
	 * InspectionRptConstructionTemp(); InspectionRptMortagePermissionTemp
	 * inspMortagePermission = new InspectionRptMortagePermissionTemp();
	 * 
	 * model.addAttribute("inspectionreportsublet", inspSublet);
	 * model.addAttribute("inspectionreportassignment", inspAssignment);
	 * model.addAttribute("inspectionreportchangeofuse", inspChangeOfUse);
	 * model.addAttribute("inspectionreportacunit", inspACUnits);
	 * model.addAttribute("inspectionreportmobtower", inspMobileTower);
	 * model.addAttribute("inspectionreportencroachment", inspEncroachment);
	 * model.addAttribute("inspectionreportconstruction", inspConstruction);
	 * model.addAttribute("inspectionreportmortage", inspMortagePermission);
	 * 
	 * // List<InspectionRptSublet> subletList = //
	 * serviceInspectionReport.getSubletList(inspRpt_Id); //
	 * logger.debug("Length of list "+subletList.size());
	 * logger.debug("sublet list " + inspectionRptObject.getInspreportSublet());
	 * model.addAttribute("inspSubletList",
	 * inspectionRptObject.getInspreportSublet());
	 * 
	 * logger.debug("assignment list " +
	 * inspectionRptObject.getInspreportAssignment());
	 * model.addAttribute("inspRptAssign",
	 * inspectionRptObject.getInspreportAssignment());
	 * 
	 * logger.debug("cou list " + inspectionRptObject.getInspreportCOU());
	 * model.addAttribute("inspRptCOU", inspectionRptObject.getInspreportCOU());
	 * 
	 * logger.debug("cac unit list " + inspectionRptObject.getInspreportACUnit());
	 * model.addAttribute("inspRptACUnits",
	 * inspectionRptObject.getInspreportACUnit());
	 * 
	 * logger.debug("mobile tower list " +
	 * inspectionRptObject.getInspreportMobTower());
	 * model.addAttribute("inspRptMobTower",
	 * inspectionRptObject.getInspreportMobTower());
	 * 
	 * logger.debug("encroachment list " + inspectionRptObject.getInspreportEncr());
	 * model.addAttribute("inspRptEncrment",
	 * inspectionRptObject.getInspreportEncr());
	 * 
	 * logger.debug("constr list " + inspectionRptObject.getInspreportConstr());
	 * model.addAttribute("inspRptConstr",
	 * inspectionRptObject.getInspreportConstr());
	 * 
	 * logger.debug("mortage list " +
	 * inspectionRptObject.getInspreportMortageMgmt());
	 * model.addAttribute("inspRptMortage",
	 * inspectionRptObject.getInspreportMortageMgmt());
	 * 
	 * // for encroachment List<InspectionRptEncroachmentType> encTypeList =
	 * serviceBreach.getEncTypeList(); model.addAttribute("encTypeList",
	 * encTypeList); // for encroachment List<InspectionRptConstrType>
	 * constrTypeList = serviceInspectionReport.getConstrType();
	 * model.addAttribute("constrTypeList", constrTypeList);
	 * 
	 * List<InspectionDocType> docTypeList =
	 * serviceInspectionReport.getDocTypeList(); model.addAttribute("docTypeList",
	 * docTypeList);
	 * 
	 * return EomsUITiles.INSPECTION_REPORT_TEMP.getTile();
	 * 
	 * }
	 */
	@Secured(Permissions.ROLE_EDIT_INSP_RPT)
	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.UPDATE_INSPECTION_REPORT, method = RequestMethod.POST)
	public String updateInspectionReport(@ModelAttribute("inspectionreport") Inspection_Report inspectionReport,
			HttpSession session, HttpServletRequest request, Model model, @RequestParam("file") MultipartFile[] files,
			@RequestParam("listofDocName") String listofDocName,
			@RequestParam("listofInspRptPersonAtSite") String listofPersonInfo,
			@RequestParam(value = "Remarks") String remarks) {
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
		logger.debug("Inspection Report in DB: " + inspectionRptDB);

		InspectionRptType inspRptType = new InspectionRptType();
		inspRptType.setInspTypeId(inspectionReport.getInspRptType().getInspTypeId());

		inspectionRptDB.setInspection_Date(inspectionReport.getInspection_Date());
		// inspectionRptDB.setUnauth_Constr_Type_Id(inspectionReport.getUnauth_Constr_Type_Id());
		/*
		 * inspectionRptDB.setPerson_At_Site(inspectionReport.getPerson_At_Site());
		 * inspectionRptDB.setPerson_Contact_No(inspectionReport.getPerson_Contact_No())
		 * ; inspectionRptDB.setPerson_Desg_Lgl_Status(inspectionReport.
		 * getPerson_Desg_Lgl_Status());
		 * inspectionRptDB.setOccupied_Since(inspectionReport.getOccupied_Since());
		 */
		// inspectionRptDB.setSublet_Type_Id(inspectionReport.getSublet_Type_Id());
		inspectionRptDB.setInspRptType(inspRptType);
		inspectionRptDB.setOccupantAvailable(inspectionReport.getOccupantAvailable());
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
			adminUser.setId(inspectionRptDB.getAdminUser().getId());
			inspectionReport.setAdminUser(adminUser);
			logger.debug("update by adminId " + adminUser);
		} else {
			inspectionReport.setStatus("V");
			inspectionReport.setIs_verified(true);

		}
		/*
		 * AdminUser adminUser = new AdminUser();
		 * adminUser.setId(inspectionReport.getAdminUser().getId());
		 * inspectionRptDB.setAdminUser(adminUser);
		 */

		logger.debug("Insp Rpt in DB after copy property: " + inspectionRptDB);
		Response updateinsprptresponse = serviceInspectionReport.updateInspectionReport(inspectionRptDB);
		logger.debug("In updateInspectionReport modify record  " + updateinsprptresponse.isStatus());

		if (!remarks.isEmpty()) {
			String prepareRemark = " Date: " + updateTimestamp + " User: " + currentUsername + " <br>Remark: " + remarks
					+ "<br>";
			InspectionRptRemarks inspectionRptRemarks = new InspectionRptRemarks();
			inspectionRptRemarks.setInspReport(inspectionRptDB);
			inspectionRptRemarks.setRemark(prepareRemark);
			inspectionRptRemarks.setUpdateBy(currentUsername);
			inspectionRptRemarks.setUpdateTimestamp(updateTimestamp);
			inspectionRptRemarks.setRowUpdateBy(currentUsername);

			logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		if (!listofPersonInfo.equals("null")) {
			TypeReference<Collection<InspectionRptPersonAtSite>> mapType = new TypeReference<Collection<InspectionRptPersonAtSite>>() {
			};

			try {
				Collection<InspectionRptPersonAtSite> readValues1 = new ObjectMapper().readValue(listofPersonInfo,
						mapType);
				logger.debug("InspectionRptPersonAtSite readValues :" + readValues1.toString() + " Size "
						+ readValues1.size());

				for (InspectionRptPersonAtSite inspObject : readValues1) {
					inspObject.setInspectionReport(inspectionReport);
					inspObject.setUpdateBy(currentUsername);
					inspObject.setUpdateTimestamp(updateTimestamp);
					inspObject.setRowUpdateBy(currentUsername);
					inspObject.setActive(true);
					logger.debug("InspectionRptPersonAtSite Single Obj ==> " + inspObject);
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
			List<InspectionReport_docs> inspReportDocList = new ArrayList<InspectionReport_docs>();
			MultipartFile file;
			try {
				Collection<InspectionReport_docs> readValues = new ObjectMapper().readValue(listofDocName, mapType);
				logger.debug(
						"InspectionReport_docs readValues :" + readValues.toString() + " Size " + readValues.size());
				int i = 0;

				for (InspectionReport_docs inspDocObject : readValues) {
					logger.debug(i + " InspDoc object " + inspDocObject);
					// save the documents in database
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
								// file = files[i];
								logger.debug("  File Checking inspRptDocs " + file.getOriginalFilename());
								// System.out.println("File submitted "+i+" "+file.getName()+"
								// "+file.getOriginalFilename());
								//inspRptDocs.setInspReport(inspectionReport);
								inspRptDocs.setInspRptDocName(inspDocObject.getInspRptDocName());
								inspRptDocs.setInspDocTypeId(inspDocObject.getInspDocTypeId());
								inspRptDocs.setRowUpdateBy(currentUsername);
								inspRptDocs.setUpdateBy(currentUsername);
								inspRptDocs.setDocLink(response.getError());
								inspRptDocs.setUpdateTimestamp(updateTimestamp);
								logger.debug("InspRptDocs object " + inspRptDocs.toString());
								inspReportDocList.add(inspRptDocs);
								logger.debug("Print list " + inspReportDocList);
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
		// add method to update files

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

			logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		// get insp rpt list
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);
		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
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

			logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		if (rejectinsprptresponse.isStatus()) {
			// get Inspection_Report object;
			Inspection_Report inspObject = serviceInspectionReport.getInspectionReport(inspRpt_Id);
			Response emailresponse = mailer.notifyAuthorisedPerson(inspObject.getAdminUser().getEmail(),
					inspObject.getAdminUser().getName(), "Inspection Report",
					inspObject.getInspection_Date().toString(), inspObject.getStatus(),null);
			logger.debug("email sendig after reject " + emailresponse);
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

			logger.debug("Insp Remark data " + inspectionRptRemarks);
			Response response = serviceInspectionReport.createInspectionRemark(inspectionRptRemarks);
			logger.debug("Insp Remark create response " + response.isStatus());
		}

		// get insp rpt list
		List<Inspection_Report> inspRptListObj = serviceInspectionReport.getInspRptList();
		model.addAttribute("inspRptListObj", inspRptListObj);
		// get unit list
		List<Unit> unitListObj = serviceUnit.getUnitList();
		model.addAttribute("unitListObj", unitListObj);
		return EomsUITiles.LISTOFINSPECTIONREPORT.getTile();

	}

	// get inspection marked list from survey
//	@Secured(Permissions.ROLE_RETRN_INSP_RPT)
	/*
	 * @RequestMapping(value = UIActions.FORWARD_SLASH +
	 * UIActions.LOAD_INSPECTION_OBSERVATION_TEMP, method = { RequestMethod.POST,
	 * RequestMethod.GET }) public String
	 * getSurveyInspectionObservation(HttpServletRequest request, Model model) {
	 * // @RequestParam("inspection_Rpt_Id") Long inspRpt_Id,@RequestParam("remark")
	 * // String remark, logger.debug("In getSurveyInspectionObservation ");
	 * 
	 * Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis()); String
	 * formatteddate = CurrentDateFormat.getCurrentDate();
	 * logger.debug("today's formatted date " + formatteddate); String
	 * currentUsername = currentUserName(request.getUserPrincipal());
	 * logger.debug("update by " + currentUsername);
	 * 
	 * List<SurveyRptObservation> listInspObervation =
	 * serviceSurveyReport.getInspectionObervations();
	 * 
	 * logger.debug("Inspection Observation list from Survey Observation " +
	 * listInspObervation.size());
	 * 
	 * model.addAttribute("listInspObervation", listInspObervation);
	 * 
	 * // get insp rpt list List<Inspection_Report> inspRptListObj =
	 * serviceInspectionReport.getInspRptList();
	 * model.addAttribute("inspRptListObj", inspRptListObj);
	 * 
	 * return EomsUITiles.LISTOFINSPECTIONOBSERVATIONTEMP.getTile();
	 * 
	 * }
	 */
	/*
	 * @RequestMapping(value = UIActions.FORWARD_SLASH +
	 * UIActions.CREATE_INSPECTION_FROM_SURVEY_OBSERVATION, method =
	 * {RequestMethod.POST, RequestMethod.GET}) public String
	 * createInspectionFromSurveyObservation(HttpServletRequest request, Model
	 * model,
	 * 
	 * @RequestParam("inspRpt_id_srv_obs") Long
	 * srvObsId,@RequestParam("letout_id_srv_obs") Long letoutId,
	 * 
	 * @RequestParam("breach_subtype_id") String breachSubtypeId,
	 * 
	 * @ModelAttribute Inspection_Report inspectionRptObject) {
	 * logger.debug("In createInspectionFromSurveyObservation srvObsId "
	 * +srvObsId+" letout id "+letoutId);
	 * 
	 * // get division list List<Division> divisionListObj =
	 * serviceDivision.getDivisionList(); model.addAttribute("divisionListObj",
	 * divisionListObj);
	 * 
	 * List<AdminUser> adminUserList = adminUserBD.getNOUsers();
	 * model.addAttribute("adminUsersList", adminUserList);
	 * 
	 * List<InspectionDocType> docTypeList =
	 * serviceInspectionReport.getDocTypeList(); model.addAttribute("docTypeList",
	 * docTypeList);
	 * 
	 * List<BreachSubType> breachSubTypeListObj =
	 * serviceBreach.getBreachSubTypeList();
	 * model.addAttribute("breachSubTypeListObj", breachSubTypeListObj);
	 * 
	 * List<InspectionRptConstrType> inspConstrType =
	 * serviceInspectionReport.getConstrType(); model.addAttribute("constrType",
	 * inspConstrType);
	 * 
	 * // get insp rpt type list List<InspectionRptType> inspRptTypeList =
	 * serviceInspectionReport.getInspRptType();
	 * model.addAttribute("inspTypeListObj", inspRptTypeList);
	 * 
	 * // for encroachment List<InspectionRptEncroachmentType> encTypeList =
	 * serviceBreach.getEncTypeList(); model.addAttribute("encTypeList",
	 * encTypeList); // for encroachment List<InspectionRptConstrType>
	 * constrTypeList = serviceInspectionReport.getConstrType();
	 * model.addAttribute("constrTypeList", constrTypeList);
	 * 
	 * 
	 * //model.addAttribute("inspectionRptObject", inspectionRptObject);
	 * //model.addAttribute("inspRptDocs", inspectionRptObject.getInspreportDocs());
	 * //model.addAttribute("inspRptRemark",
	 * inspectionRptObject.getInspreportRemarks());
	 * 
	 * Letout letout = serviceLetout.getLetout(letoutId);
	 * 
	 * inspectionRptObject.setLetout(letout); model.addAttribute("makedbysurvey",
	 * true); model.addAttribute("inspectionRptObject", inspectionRptObject);
	 * model.addAttribute("breachSubtypeId", breachSubtypeId);
	 * 
	 * InspectionRptSublet inspSublet = new InspectionRptSublet();
	 * InspectionRptAssignment inspAssignment = new InspectionRptAssignment();
	 * InspectionRptChangeOfUse inspChangeOfUse = new InspectionRptChangeOfUse();
	 * InspectionRptACUnits inspACUnits = new InspectionRptACUnits();
	 * InspectionRptMobileTower inspMobileTower = new InspectionRptMobileTower();
	 * InspectionRptEncroachment inspEncroachment = new InspectionRptEncroachment();
	 * InspectionRptConstruction inspConstruction = new InspectionRptConstruction();
	 * InspectionRptMortagePermission inspMortagePermission = new
	 * InspectionRptMortagePermission();
	 * 
	 * model.addAttribute("inspectionreportsublet", inspSublet);
	 * model.addAttribute("inspectionreportassignment", inspAssignment);
	 * model.addAttribute("inspectionreportchangeofuse", inspChangeOfUse);
	 * model.addAttribute("inspectionreportacunit", inspACUnits);
	 * model.addAttribute("inspectionreportmobtower", inspMobileTower);
	 * model.addAttribute("inspectionreportencroachment", inspEncroachment);
	 * model.addAttribute("inspectionreportconstruction", inspConstruction);
	 * model.addAttribute("inspectionreportmortage", inspMortagePermission);
	 * 
	 * return EomsUITiles.INSPECTION_REPORT_FROM_SURVEY.getTile();
	 * 
	 * 
	 * }
	 */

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

		/*
		 * List<AdminUser> adminUserList = adminUserBD.getNOUsers();
		 * model.addAttribute("adminUsersList", adminUserList);
		 */

		List<InspectionDocType> docTypeList = serviceInspectionReport.getDocTypeList();
		model.addAttribute("docTypeList", docTypeList);

		/*
		 * List<BreachSubType> breachSubTypeListObj =
		 * serviceBreach.getBreachSubTypeList();
		 * model.addAttribute("breachSubTypeListObj", breachSubTypeListObj);
		 * 
		 * List<InspectionRptConstrType> inspConstrType =
		 * serviceInspectionReport.getConstrType(); model.addAttribute("constrType",
		 * inspConstrType);
		 */

		// get insp rpt type list
		List<InspectionRptType> inspRptTypeList = serviceInspectionReport.getInspRptType();
		model.addAttribute("inspTypeListObj", inspRptTypeList);

		/*
		 * // for encroachment List<InspectionRptEncroachmentType> encTypeList =
		 * serviceBreach.getEncTypeList(); model.addAttribute("encTypeList",
		 * encTypeList); // for encroachment List<InspectionRptConstrType>
		 * constrTypeList = serviceInspectionReport.getConstrType();
		 * model.addAttribute("constrTypeList", constrTypeList);
		 */

		Letout letout = serviceLetout.getLetout(letoutId);
		inspectionRptObject.setLetout(letout);

		SurveyRptObservation srvObs = new SurveyRptObservation();
		srvObs.setSurveyRptObservationId(srvObsId);
		BreachSubType breachSubType = new BreachSubType();
		breachSubType.setBreachSubTypeId(breachSubtypeId);
		srvObs.setBreachSubType(breachSubType);
		inspectionRptObject.setSurveyRptObservation(srvObs);
		logger.debug("final inspection object " + inspectionRptObject.toString());
		logger.debug("survey observation " + inspectionRptObject.getSurveyRptObservation().getSurveyRptObservationId());
		logger.debug("survey observation brch type "
				+ inspectionRptObject.getSurveyRptObservation().getBreachSubType().getBreachSubTypeId());
		model.addAttribute("markedbysurvey", true);
		model.addAttribute("letoutObject", letout);
		model.addAttribute("inspectionRptObject", inspectionRptObject);
		// model.addAttribute("breachSubtypeId", breachSubtypeId);

		int unitId = letout.getPlot().getEstate().getUnit().getUnit_id();
		int divId = letout.getPlot().getEstate().getUnit().getDivision().getDivision_id();
		List<AdminUser> adminUserHONOList = adminUserBD.getNOHODUsersByMapping(unitId, divId);
		model.addAttribute("adminUsersListHONO", adminUserHONOList);

		List<AdminUser> adminUserListNO = adminUserBD.getNOUsersByMapping(unitId);
		// logger.debug("Admin Users List "+adminUserListNO.toString());
		model.addAttribute("adminUsersList", adminUserListNO);

		return EomsUITiles.INSPECTION_REPORT.getTile();
	}

	@RequestMapping(value = UIActions.FORWARD_SLASH + UIActions.DELETE_PERSON_INFO, method = RequestMethod.POST)
	public @ResponseBody String deleteLetoutBltArea(@RequestParam("personAtSiteIdDelete") Long personId,
			HttpServletRequest request, Model model) {
		logger.debug("In delete person information " + personId);
		Timestamp updateTimestamp = new Timestamp(System.currentTimeMillis());
		String currentUsername = currentUserName(request.getUserPrincipal());

		InspectionRptPersonAtSite object = serviceInspectionReport.getPersonInfo(personId);

		object.setActive(false);
		object.setUpdateBy(currentUsername);
		object.setUpdateTimestamp(updateTimestamp);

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

}
