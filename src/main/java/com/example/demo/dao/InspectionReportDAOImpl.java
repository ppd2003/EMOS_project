package com.example.demo.dao;

import java.math.BigInteger;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.xml.ws.Response;

import org.hibernate.HibernateException;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.model.InspRepairs;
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
import com.example.demo.model.InspectionRptRemarks;
import com.example.demo.model.InspectionRptRepairType;
import com.example.demo.model.InspectionRptSublet;
import com.example.demo.model.InspectionRptSubletType;
import com.example.demo.model.InspectionRptType;
import com.example.demo.model.InspectionRptUnauthConstrType;
import com.example.demo.model.Inspection_Report;
import com.example.demo.model.InspectionptObservationTemp;



@Repository
public abstract class InspectionReportDAOImpl implements InspectionReportDAO {

	@Autowired
	private SessionFactory sessionFactory;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	/** The Constant logger. */
	private static final Logger logger = LoggerFactory.getLogger(InspectionReportDAOImpl.class);

	@Override
	public List<InspectionRptSubletType> getSubletTypeList() {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptSubletType> subletTypeList = null;
		Query query = session.createQuery("from InspectionRptSubletType");

		try {
			subletTypeList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getSubletTypeList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return subletTypeList;
	}

	@Override
	public List<InspectionRptUnauthConstrType> getUnauthConstrType() {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptUnauthConstrType> unauthConstrTypeList = null;
		Query query = session.createQuery("from InspectionRptUnauthConstrType");

		try {
			unauthConstrTypeList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getUnauthConstrType InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return unauthConstrTypeList;
	}

	@Override
	public Long createInspectionReport(Inspection_Report inspectionReport) {
		Session session = sessionFactory.getCurrentSession();
		Long inspRptId = null;
		logger.debug("In createInspectionReport persist" + inspectionReport.toString());
		try {
			inspRptId = (Long) session.save(inspectionReport);

		} catch (Exception e) {
			logger.debug("Exception in createInspectionReport InspectionReportDAOImpl " + e.getMessage());

		}
		return inspRptId;
	}

	@Override
	public Response createInspectionRemark(InspectionRptRemarks inspectionRptRemarks) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		logger.debug("In createInspectionRemark persist");

		try {
			session.persist(inspectionRptRemarks);
			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in createInspectionRemark InspectionReportDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	@Override
	public Response createInspRptDocs(List<InspectionReport_docs> inspReportDocList) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		logger.debug("In createInspRptDocs persist" + inspReportDocList.toString());
		try {
			/*
			 * Iterator iterator = inspReportDocList.iterator(); while(iterator.hasNext()) {
			 * InspectionReport_docs docObj = (InspectionReport_docs) iterator.next();
			 * logger.debug("createInspRptDocs InspectionReport_docs object "+docObj); }
			 */
			for (InspectionReport_docs InspRpt_doc : inspReportDocList) {
				// logger.debug("createInspRptDocs InspectionReport_docs object. 2 " +
				// InspRpt_doc);
				if (!InspRpt_doc.getInspRptDocName().equals(null)) {
					session.save(InspRpt_doc);
				}
			}

			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in createInspRptDocs InspectionReportDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}
		return response;
	}

	@Override
	public Response createInspOtherRptDocs(List<OtherInspectionReportDocs> inspReportDocList) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		logger.debug("In createInspRptDocs persist");
		try {
			/*
			 * Iterator iterator = inspReportDocList.iterator(); while(iterator.hasNext()) {
			 * InspectionReport_docs docObj = (InspectionReport_docs) iterator.next();
			 * logger.debug("createInspRptDocs InspectionReport_docs object "+docObj); }
			 */
			for (OtherInspectionReportDocs InspRpt_doc : inspReportDocList) {
				// logger.debug("createInspRptDocs InspectionReport_docs object. 2 " +
				// InspRpt_doc);
				if (!InspRpt_doc.getDocName().equals(null)) {
					session.persist(InspRpt_doc);
				}
			}

			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in createInspRptDocs InspectionReportDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}
		return response;
	}

	@Override
	public Inspection_Report getInspectionReport(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		Inspection_Report ispRpt = null;

		try {
			ispRpt = (Inspection_Report) session.get(Inspection_Report.class, inspRpt_Id);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspectionReport Object  InspectionReportDAOImpl "
					+ hibernateException.getMessage());
		}
		return ispRpt;
	}

	@Override
	public InspectionReportNew getOtherInspectionReport(int inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		InspectionReportNew ispRpt = null;
		System.out.println(inspRpt_Id);
		try {
			ispRpt = (InspectionReportNew) session.get(InspectionReportNew.class, inspRpt_Id);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspectionReport Object  InspectionReportDAOImpl "
					+ hibernateException.getMessage());
		}
		return ispRpt;
	}

	@Override
	public Response updateInspectionReport(Inspection_Report inspectionReport) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		try {
			session.update(inspectionReport);
			response = new Response(true, null);
		} catch (Exception e) {
			response = new Response(false, "INTERNAL_ERROR");
			logger.debug("Exception in updateInspectionReport InspectionReportDAOImpl" + e.getMessage());
			e.printStackTrace();
		}
		return response;
	}

	@Override
	public Response updateOtherInspectionReport(InspectionReportNew inspectionReport) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		try {
			session.update(inspectionReport);
			response = new Response(true, null);
			System.out.println(inspectionReport.toString());
		} catch (Exception e) {
			response = new Response(false, "INTERNAL_ERROR");
			logger.debug("Exception in updateInspectionReport InspectionReportDAOImpl" + e.getMessage());
			e.printStackTrace();
		}
		return response;
	}

	@Override
	public List<LetoutTenancyUnitMapping> getLetoutListByLetOutId(Long letoutId) {
		Session session = sessionFactory.getCurrentSession();
		List<LetoutTenancyUnitMapping> letoutRptListObj = null;
		Query query = session.createQuery("from LetoutTenancyUnitMapping where letoutId=:letoutId");

		try {
			query.setParameter("letoutId", letoutId);
			letoutRptListObj = query.list();
			System.out.println(letoutRptListObj.toString());
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspRptList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return letoutRptListObj;
	}

	@Override
	public List<Inspection_Report> getInspRptList() {
		Session session = sessionFactory.getCurrentSession();
		List<Inspection_Report> inspRptListObj = null;
		Query query = session.createQuery("from Inspection_Report");

		try {
			inspRptListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspRptList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspRptListObj;
	}

	@Override
	public List<InspectionReportNew> getOtherThanInspRptList() {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionReportNew> inspRptListNewObj = null;
		Query query = session.createQuery("from InspectionReportNew");

		try {
			inspRptListNewObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspRptList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspRptListNewObj;
	}

	@Override
	public Inspection_Report getInspectionReportSubTable(Long inspRpt_Id) {
	    Session session = sessionFactory.getCurrentSession();
	    Inspection_Report inspRptObject = null;
	    
	    logger.info("Fetching inspection report for ID: {}", inspRpt_Id);
	    
	    try {
	        Query<Inspection_Report> query = session.createQuery(
	            "from Inspection_Report inspRpt " +
	            "LEFT JOIN FETCH inspRpt.inspreportDocs inspdocs " +
	            "LEFT JOIN FETCH inspRpt.inspPersonAtSite pinfo " +
	            "LEFT JOIN FETCH inspRpt.inspreportRemarks inspremark " +
	            "LEFT JOIN FETCH inspRpt.inspreportSublet inspsublet " +
	            "LEFT JOIN FETCH inspRpt.inspreportAssignment inspAssgn " +
	            "LEFT JOIN FETCH inspRpt.inspreportCOU inspcou " +
	            "LEFT JOIN FETCH inspRpt.inspreportMobTower inspmobtower " +
	            "LEFT JOIN FETCH inspRpt.inspreportACUnit inspacunit " +
	            "LEFT JOIN FETCH inspRpt.inspreportEncr inspencr " +
	            "LEFT JOIN FETCH inspRpt.inspreportConstr inspconstr " +
	            "LEFT JOIN FETCH inspRpt.inspreportMortageMgmt inspmortage " +
	            "LEFT JOIN FETCH inspRpt.inspreportNonSubmission inspnonsub " +
	            "LEFT JOIN FETCH inspRpt.insprepair inspunrepair " +
	            "where inspRpt.inspection_Rpt_Id = :inspRpt_Id", Inspection_Report.class
	        );
	        
	        // Set the parameter for the query
	        query.setParameter("inspRpt_Id", inspRpt_Id);

	        // Execute the query and get the result list
	        List<Inspection_Report> results = query.getResultList();
	        
	        // Check if there are any results and process the first one
	        if (!results.isEmpty()) {
	            inspRptObject = results.get(0);
	            logger.debug("Found inspection report with ID {}: {}", inspRpt_Id, inspRptObject);
	        } else {
	            logger.warn("No inspection report found with ID: {}", inspRpt_Id);
	        }
	    } catch (Exception e) {
	        // Log the error with a more descriptive message
	        logger.error("Error while fetching inspection report with ID {}: {}", inspRpt_Id, e.getMessage(), e);
	        
	        // Rethrow the exception to propagate it further if necessary
	        throw e;
	    }

	    // Return the found object or null if not found
	    return inspRptObject;
	}


	@Override
	public List<InspectionRptPersonAtSite> getPersonAtSite(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptPersonAtSite> inspRptListObj = null;
		InspectionRptPersonAtSite inspRptObject = null;
		Query query = session.createQuery("from InspectionRptPersonAtSite inspRpt "
				+ "where inspRpt.inspectionReport = " + inspRpt_Id + " and isActive=true",
				InspectionRptPersonAtSite.class);

		try {
			inspRptListObj = query.list();
			// logger.debug("Getting inspRptListObj " + inspRptObject);
			// logger.debug("Getting inspRptListObj docs " +
			// inspRptObject.getInspreportDocs());
			/*
			 * if(inspRptListObj.size() != 0) { inspRptObject = inspRptListObj.get(0); }
			 */
		} catch (Exception e) {
			logger.debug("Exception in getInspectionReportSubTable InspectionReportDAOImpl " + e.getMessage());
		}

		// logger.debug("Single inspection report object " + inspRptObject);

		return inspRptListObj;
	}

	@Override
	public List<InspectionRptPersonAtSite> getPersonAtSiteForView(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptPersonAtSite> inspRptListObj = null;
		InspectionRptPersonAtSite inspRptObject = null;
		// Query query = session.createNativeQuery("select * from
		// inspection_person_found_at_site where inspection_rpt_id="+inspRpt_Id+" and
		// is_active='true'");
		Query query = session.createQuery("from InspectionRptPersonAtSite inspRpt where inspRpt.inspectionReport = "
				+ inspRpt_Id + " and inspRpt.isActive='true'", InspectionRptPersonAtSite.class);
		try {
			inspRptListObj = query.list();
			// logger.debug("Getting inspRptListObj " + inspRptObject);
			// logger.debug("Getting inspRptListObj docs " +
			// inspRptObject.getInspreportDocs());
			/*
			 * if(inspRptListObj.size() != 0) { inspRptObject = inspRptListObj.get(0); }
			 */
		} catch (Exception e) {
			logger.debug("Exception in getInspectionReportSubTable InspectionReportDAOImpl " + e.getMessage());
		}

		// logger.debug("Single inspection report object " + inspRptObject);

		return inspRptListObj;
	}

	@Override
	public InspectionReportNew getInspectionReportOtherSubTable(int inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		System.out.println("in getInspectionReportOtherSubTable ");
		InspectionReportNew inspRptOtherObject = null;
		Query query = session
				.createQuery("from InspectionReportNew\r\n" + "where otherInspectionRptId IN (:inspRpt_Id)");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			inspRptOtherObject = (InspectionReportNew) query.list().get(0);

		} catch (Exception e) {
			logger.debug("Exception in getInspectionReportSubTable InspectionReportDAOImpl " + e.getMessage());
		}
		return inspRptOtherObject;
	}

	/*
	 * @Override public List<Object[]> getInspListBasedOnFilter(int unit_id, int
	 * estate_id, int plot_id, int letoutId, Date expectedReportsqlDate) { Session
	 * session = sessionFactory.getCurrentSession();
	 * 
	 * List<Object[]> inspRptListObj = null;
	 * 
	 * String finalQuery = null;
	 * 
	 * String sql =
	 * "select inspection_rpt_id,inspection_date,ins.update_by ,ins.status,ins.is_verified, l.let_out_name, p.rr_no, p.plot_code,e.estate_name,u.unit_code, ins.admin_id,lt.tenancy_id,ins.customer_code from inspection_rpt as ins "
	 * +
	 * "INNER JOIN letout_tenancy_unit_mapping as lt ON ins.let_out_id = lt.letout_id "
	 * + "INNER JOIN let_out as l ON ins.let_out_id = l.let_out_id " +
	 * "INNER JOIN plot p ON p.plot_id = l.plot_id " +
	 * "INNER JOIN estate e ON e.estate_id = p.estate_id " +
	 * "INNER JOIN unit u ON u.unit_id = e.unit_id "; String sqlletout =
	 * "WHERE ins.let_out_id = '" + letoutId + "'"; String sql2 =
	 * "WHERE l.plot_id = '" + plot_id + "'"; String sql4 = "WHERE p.estate_id ='" +
	 * estate_id + "'"; String sql5 = "WHERE e.unit_id = '" + unit_id + "'"; String
	 * ReportDate = " ins.inspection_date = '" + expectedReportsqlDate + "'";
	 * 
	 * // System.out.println("expectedReportsqlDate"+expectedReportsqlDate); //
	 * logger.debug("expectedReportsqlDate"+expectedReportsqlDate); if (letoutId !=
	 * 0) { logger.debug("LetoutId Present dao"); finalQuery = sql + sqlletout; }
	 * else if (plot_id != 0) { logger.debug("PlotId Present dao"); finalQuery = sql
	 * + sql2; } else if (estate_id != 0) { logger.debug("EstateId Present dao");
	 * finalQuery = sql + sql4; } else if (unit_id != 0) {
	 * logger.debug("UnitId Present dao"); finalQuery = sql + sql5; }
	 * 
	 * if (expectedReportsqlDate != null) { if (unit_id != 0) finalQuery =
	 * finalQuery + " and " + ReportDate; else finalQuery = sql + " where " +
	 * ReportDate; }
	 * 
	 * logger.debug("Query to be submitted = " + finalQuery);
	 * 
	 * SQLQuery query = session.createSQLQuery(finalQuery);
	 * logger.debug("After query "); try { inspRptListObj = query.list(); //
	 * query.setParameter("plot_id",plot_id);
	 * 
	 * inspRptListObj = jdbcTemplate.query(finalQuery, new Object[] { plot_id }, new
	 * RowMapper() { public Inspection_Report mapRow(ResultSet rs, int arg1) throws
	 * SQLException { Inspection_Report applicationTenderPayment = new
	 * Inspection_Report();
	 * 
	 * applicationTenderPayment.setInspection_Rpt_Id(rs.getLong("inspection_date"));
	 * return applicationTenderPayment; } });
	 * 
	 * } catch (HibernateException hibernateException) { logger.info(
	 * "Exception in getInspListBasedOnFilter InspectionReportDAOImpl " +
	 * hibernateException.getMessage()); } return inspRptListObj; //
	 * (List<Inspection_Report>) inspRptListObj.get(0); }
	 */
	
	@Override
	public List<Object[]> getInspListBasedOnFilter(int unit_id, int estate_id, int plot_id, int letoutId, Date expectedReportsqlDate) {
	    Session session = sessionFactory.getCurrentSession();
	    List<Object[]> inspRptListObj = null;

	    // Constructing the WHERE clause based on the provided parameters
	    String whereClause = " WHERE 1 = 1 "; // A true condition to start with
	    logger.info("inside getInspListBasedOnFilter");
logger.info("unit_id  "+unit_id);
logger.info("estate_id"+estate_id);
logger.info("plot_id"+plot_id);
logger.info("letoutId"+letoutId);
	    if (letoutId != 0) {
	        whereClause += "AND ins.let_out_id = :letoutId ";
	    }
	    if (plot_id != 0) {
	        whereClause += "AND l.plot_id = :plotId ";
	    }
	    if (estate_id != 0) {
	        whereClause += "AND p.estate_id = :estateId ";
	    }
	    if (unit_id != 0) {
	        whereClause += "AND e.unit_id = :unitId ";
	    }
	    if (expectedReportsqlDate != null) {
	        whereClause += "AND ins.inspection_date = :expectedDate ";
	    }

	    String sql = "SELECT ins.inspection_rpt_id, ins.customer_code, lo.let_out_name, ins.inspection_date, ins.update_by, ins.status, ins.is_verified, ins.admin_id "
	    		+ " FROM inspection_rpt AS ins, let_out lo WHERE ins.let_out_id = lo.let_out_id  and ins.let_out_id IN "
	    		+ " (SELECT l.let_out_id FROM let_out l "
	    		+ "  INNER JOIN plot p ON p.plot_id = l.plot_id "
	    		+ "  INNER JOIN estate e ON e.estate_id = p.estate_id "
	    		+ "  INNER JOIN unit u ON u.unit_id = e.unit_id "
	            + ""   + whereClause + 
	             ")";


	    logger.info("Query to be submitted = " + sql);

	    SQLQuery query = session.createSQLQuery(sql);

	    // Set parameters if they are provided
	    if (letoutId != 0) {
	        query.setParameter("letoutId", letoutId);
	    }
	    if (plot_id != 0) {
	        query.setParameter("plotId", plot_id);
	    }
	    if (estate_id != 0) {
	        query.setParameter("estateId", estate_id);
	    }
	    if (unit_id != 0) {
	        query.setParameter("unitId", unit_id);
	    }
	    if (expectedReportsqlDate != null) {
	        query.setParameter("expectedDate", expectedReportsqlDate);
	    }

	    try {
	        inspRptListObj = query.list();
	    } catch (HibernateException hibernateException) {
	        logger.info("Exception in getInspListBasedOnFilter InspectionReportDAOImpl " + hibernateException.getMessage());
	    }
	    return inspRptListObj;
	}



	@Override
	public List<InspectionRptType> getInspRptType() {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptType> inspRptTypeListObj = null;
		Query query = session.createQuery("from InspectionRptType order by inspType ASC");

		try {
			inspRptTypeListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspRptType InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspRptTypeListObj;
	}

	@Override
	public Long insertInspSublet(InspectionRptSublet inspsubletObj) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		Long id = null;
		try {
			id = (Long) session.save(inspsubletObj);
			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in insertInspSublet InspectionReportDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}
		return id;
	}

	@Override
	public List<InspectionRptSublet> getSubletList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptSublet> inspSubletListObj = null;
		Query query = session
				.createQuery("from InspectionRptSublet i where i.inspectionReport.inspection_Rpt_Id = :inspectionId");

		try {
			query.setParameter("inspectionId", inspRpt_Id);
			inspSubletListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getSubletList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspSubletListObj;
	}

	@Override
	public Long insertInspAssignment(InspectionRptAssignment inspassgnObj) {
		Session session = sessionFactory.getCurrentSession();
		Long id = null;

		try {
			id = (Long) session.save(inspassgnObj);
		} catch (Exception e) {
			logger.debug("Exception in insertInspAssignment InspectionReportDAOImpl " + e.getMessage());
		}
		return id;
	}

	@Override
	public List<InspectionRptAssignment> getAssignmentList(Long inspId) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptAssignment> inspAssgnListObj = null;
		Query query = session.createQuery(
				"from InspectionRptAssignment i where i.inspectionReport.inspection_Rpt_Id = :inspectionId");

		try {
			query.setParameter("inspectionId", inspId);
			inspAssgnListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getAssignmentList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspAssgnListObj;
	}

	@Override
	public Long insertInspChangeOfUse(InspectionRptChangeOfUse inspsubtableObj) {
		Session session = sessionFactory.getCurrentSession();

		Long id = null;
		try {
			id = (Long) session.save(inspsubtableObj);

		} catch (Exception e) {
			logger.debug("Exception in insertInspChangeOfUse InspectionReportDAOImpl " + e.getMessage());
		}
		return id;
	}

	@Override
	public List<InspectionRptChangeOfUse> getChangeOfUseList(Long inspId) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptChangeOfUse> inspCOUListObj = null;
		Query query = session.createQuery(
				"from InspectionRptChangeOfUse i where i.inspectionReport.inspection_Rpt_Id = :inspectionId");

		try {
			query.setParameter("inspectionId", inspId);
			inspCOUListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getChangeOfUseList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspCOUListObj;
	}

	@Override
	public Long insertInspACUnits(InspectionRptACUnits inspRptACUnits) {
		Session session = sessionFactory.getCurrentSession();
		Long id = null;
		try {
			id = (Long) session.save(inspRptACUnits);

		} catch (Exception e) {
			logger.debug("Exception in insertInspACUnits InspectionReportDAOImpl " + e.getMessage());

		}
		return id;
	}

	@Override
	public Long insertUnRepairs(InspRepairs inspRptUnRepair) {
		Session session = sessionFactory.getCurrentSession();
		Long id = null;
		try {
			id = (Long) session.save(inspRptUnRepair);

		} catch (Exception e) {
			logger.debug("Exception in insertInspACUnits InspectionReportDAOImpl " + e.getMessage());

		}
		return id;
	}

	@Override
	public Long insertNonSubmission(InspectionRptNonSubmission inspRptnonsubmission) {
		Session session = sessionFactory.getCurrentSession();
		Long id = null;
		try {
			id = (Long) session.save(inspRptnonsubmission);

		} catch (Exception e) {
			logger.debug("Exception in insertInspACUnits InspectionReportDAOImpl " + e.getMessage());

		}
		return id;
	}

	@Override
	public List<InspectionRptACUnits> getACUnitList(Long inspection_Rpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptACUnits> inspACUnitsListObj = null;
		Query query = session
				.createQuery("from InspectionRptACUnits i where i.inspectionReport.inspection_Rpt_Id = :inspectionId");

		try {
			query.setParameter("inspectionId", inspection_Rpt_Id);
			inspACUnitsListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getACUnitList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspACUnitsListObj;
	}

	@Override
	public Long insertInspMobTower(InspectionRptMobileTower inspRptMobileTowerData) {
		Session session = sessionFactory.getCurrentSession();
		Long id = null;
		try {
			id = (Long) session.save(inspRptMobileTowerData);

		} catch (Exception e) {
			logger.debug("Exception in insertInspMobTower InspectionReportDAOImpl " + e.getMessage());

		}
		return id;
	}

	@Override
	public List<InspectionRptMobileTower> getMobTowerList(Long inspection_Rpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptMobileTower> inspMobTowerListObj = null;
		Query query = session.createQuery(
				"from InspectionRptMobileTower i where i.inspectionReport.inspection_Rpt_Id = :inspectionId");

		try {
			query.setParameter("inspectionId", inspection_Rpt_Id);
			inspMobTowerListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getMobTowerList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspMobTowerListObj;
	}

	@Override
	public List<InspectionRptEncroachment> getEncroachmentList(Long inspection_Rpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptEncroachment> inspEncrmentListObj = null;
		Query query = session.createQuery(
				"from InspectionRptEncroachment i where i.inspectionReport.inspection_Rpt_Id = :inspectionId");

		try {
			query.setParameter("inspectionId", inspection_Rpt_Id);
			inspEncrmentListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getEncroachmentList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspEncrmentListObj;
	}

	@Override
	public Long insertInspEncroachment(InspectionRptEncroachment inspRptEncrment) {
		Session session = sessionFactory.getCurrentSession();
		Long id = null;
		try {
			id = (Long) session.save(inspRptEncrment);

		} catch (Exception e) {
			logger.debug("Exception in insertInspEncroachment InspectionReportDAOImpl " + e.getMessage());

		}
		return id;
	}

	@Override
	public List<InspectionRptConstrType> getConstrType() {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptConstrType> constrTypeList = null;
		Query query = session.createQuery("from InspectionRptConstrType");

		try {
			constrTypeList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getConstrType InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return constrTypeList;
	}

	@Override
	public List<InspectionRptRepairType> getRepairType() {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptRepairType> repairTypeList = null;
		Query query = session.createQuery("from InspectionRptRepairType");

		try {
			repairTypeList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getConstrType InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return repairTypeList;
	}

	@Override
	public Long insertInspConstruction(InspectionRptConstruction inspRptConstr) {
		Session session = sessionFactory.getCurrentSession();
		Long id = null;
		try {
			id = (Long) session.save(inspRptConstr);

		} catch (Exception e) {
			logger.debug("Exception in insertInspConstruction InspectionReportDAOImpl " + e.getMessage());

		}
		return id;
	}

	@Override
	public List<InspectionRptConstruction> getConstructionList(Long inspection_Rpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptConstruction> unauthConstrList = null;
		Query query = session.createQuery(
				"from InspectionRptConstruction i where i.inspectionReport.inspection_Rpt_Id = :inspectionId");

		try {
			query.setParameter("inspectionId", inspection_Rpt_Id);
			unauthConstrList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getConstructionList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return unauthConstrList;
	}

	@Override
	public Long insertInspMortage(InspectionRptMortagePermission inspRptMortage) {
		Session session = sessionFactory.getCurrentSession();
		Long id = null;
		try {
			id = (Long) session.save(inspRptMortage);

		} catch (Exception e) {
			logger.debug("Exception in insertInspMortage InspectionReportDAOImpl " + e.getMessage());

		}
		return id;
	}

	@Override
	public List<InspectionRptMortagePermission> getMortageList(Long inspection_Rpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptMortagePermission> mortagePList = null;
		Query query = session.createQuery(
				"from InspectionRptMortagePermission i where i.inspectionReport.inspection_Rpt_Id = :inspectionId");

		try {
			query.setParameter("inspectionId", inspection_Rpt_Id);
			mortagePList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getMortageList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return mortagePList;
	}

	@Override
	public Response createInspRptSubtableDocs(List<Object> docList) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		logger.debug("In createInspRptSubtableDocs persist");
		try {
			/*
			 * Iterator iterator = inspReportDocList.iterator(); while(iterator.hasNext()) {
			 * InspectionReport_docs docObj = (InspectionReport_docs) iterator.next();
			 * logger.debug("createInspRptDocs InspectionReport_docs object "+docObj); }
			 */
			for (Object InspRpt_doc : docList) {
				// logger.debug("createInspRptSubtableDocs object. " + InspRpt_doc);
				/*
				 * if(!( InspRpt_doc).getInspRptDocName().equals(null)) {
				 */
				session.persist(InspRpt_doc);
				/* } */
			}

			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in createInspRptSubtableDocs InspectionReportDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}
		return response;
	}

	@Override
	public InspectionRptSublet getSubletObjectById(Long valueId) {
		Session session = sessionFactory.getCurrentSession();
		InspectionRptSublet object = null;
		try {
			object = session.get(InspectionRptSublet.class, valueId);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getSubletObjectById InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return object;
	}

	@Override
	public InspectionRptAssignment getAssignmentObjectById(Long valueId) {
		Session session = sessionFactory.getCurrentSession();
		InspectionRptAssignment object = null;
		try {
			object = session.get(InspectionRptAssignment.class, valueId);
		} catch (HibernateException hibernateException) {
			logger.info(
					"Exception in getAssignmentObjectById InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return object;
	}

	@Override
	public InspectionRptChangeOfUse getCOUObjectById(Long valueId) {
		Session session = sessionFactory.getCurrentSession();
		InspectionRptChangeOfUse object = null;
		try {
			object = session.get(InspectionRptChangeOfUse.class, valueId);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getCOUObjectById InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return object;
	}

	@Override
	public InspectionRptACUnits getACUObjectById(Long valueId) {
		Session session = sessionFactory.getCurrentSession();
		InspectionRptACUnits object = null;
		try {
			object = session.get(InspectionRptACUnits.class, valueId);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getACUObjectById InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return object;
	}

	@Override
	public InspectionRptMobileTower getMobileTowerObjectById(Long valueId) {
		Session session = sessionFactory.getCurrentSession();
		InspectionRptMobileTower object = null;
		try {
			object = session.get(InspectionRptMobileTower.class, valueId);
		} catch (HibernateException hibernateException) {
			logger.info(
					"Exception in getMobileTowerObjectById InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return object;
	}

	@Override
	public InspectionRptEncroachment getEncroachmentObjectById(Long valueId) {
		Session session = sessionFactory.getCurrentSession();
		InspectionRptEncroachment object = null;
		try {
			object = session.get(InspectionRptEncroachment.class, valueId);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getEncroachmentObjectById InspectionReportDAOImpl "
					+ hibernateException.getMessage());
		}

		return object;
	}

	@Override
	public InspectionRptConstruction getConstructionObjectById(Long valueId) {
		Session session = sessionFactory.getCurrentSession();
		InspectionRptConstruction object = null;
		try {
			object = session.get(InspectionRptConstruction.class, valueId);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getConstructionObjectById InspectionReportDAOImpl "
					+ hibernateException.getMessage());
		}

		return object;
	}

	@Override
	public InspectionRptMortagePermission getMortageObjectById(Long valueId) {
		Session session = sessionFactory.getCurrentSession();
		InspectionRptMortagePermission object = null;
		try {
			object = session.get(InspectionRptMortagePermission.class, valueId);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getMortageObjectById InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return object;
	}

	@Override
	public List<InspectionDocType> getDocTypeList() {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionDocType> docTypeList = null;
		Query query = session.createQuery("from InspectionDocType");

		try {
			docTypeList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getDocTypeList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return docTypeList;
	}

	@Override
	public InspectionRptPersonAtSite getPersonInfo(Long personId) {
		Session session = sessionFactory.getCurrentSession();
		InspectionRptPersonAtSite object = null;

		try {
			object = (InspectionRptPersonAtSite) session.get(InspectionRptPersonAtSite.class, personId);
		} catch (HibernateException hibernateException) {
			logger.info(
					"Exception in getPersonInfo Object  InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return object;
	}

	@Override
	public Response updatePersonInfo(InspectionRptPersonAtSite object) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		try {
			session.update(object);
			response = new Response(true, "UPDATE_SUCCESS");
		} catch (Exception e) {
			response = new Response(false, "UPDATE_FAILED");
			logger.debug("Exception in updatePersonInfo InspectionReportDAOImpl" + e.getMessage());
			e.printStackTrace();
		}
		return response;
	}

	@Override
	public Response createInspPersonInfo(InspectionRptPersonAtSite inspObject) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		logger.debug("In createInspPersonInfo persist");
		System.out.println("In createInspPersonInfo persist");
		try {
			// logger.debug("createInspPersonInfo object. " + inspObject);
			session.persist(inspObject);
			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in createInspPersonInfo InspectionReportDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}
		return response;
	}

	@Override
	public Long createInspectionReportTemp(Inspection_ReportTemp inspectionReport) {
		Session session = sessionFactory.getCurrentSession();
		Long inspRptId = null;
		logger.debug("In createInspectionReport persist");
		try {
			inspRptId = (Long) session.save(inspectionReport);

		} catch (Exception e) {
			logger.debug("Exception in createInspectionReport InspectionReportDAOImpl " + e.getMessage());

		}
		return inspRptId;
	}

	@Override
	public Response createInspectionRemarkTemp(InspectionRptRemarksTemp inspectionRptRemarks) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		logger.debug("In createInspectionRemark persist");

		try {
			session.persist(inspectionRptRemarks);
			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in createInspectionRemark InspectionReportDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	@Override
	public Response createInspPersonInfo(InspectionRptPersonAtSiteTemp inspObject) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Response createInspPersonInfoTemp(InspectionRptPersonAtSiteTemp inspObject) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		logger.debug("In createInspPersonInfo persist");
		try {
			// logger.debug("createInspPersonInfo object. " + inspObject);
			session.persist(inspObject);
			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in createInspPersonInfo InspectionReportDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}
		return response;
	}

	/*
	 * @Override public Response
	 * createInspRptDocsTemp(List<InspectionReport_docsTemp> inspReportDocList) {
	 * Session session = sessionFactory.getCurrentSession(); Response response;
	 * logger.debug("In createInspRptDocs persist"); try {
	 * 
	 * Iterator iterator = inspReportDocList.iterator(); while(iterator.hasNext()) {
	 * InspectionReport_docs docObj = (InspectionReport_docs) iterator.next();
	 * logger.debug("createInspRptDocs InspectionReport_docs object "+docObj); }
	 * 
	 * for (InspectionReport_docsTemp InspRpt_doc : inspReportDocList) {
	 * logger.debug("createInspRptDocs InspectionReport_docs object. 2 " +
	 * InspRpt_doc); if (!InspRpt_doc.getInspRptDocName().equals(null)) {
	 * session.persist(InspRpt_doc); } }
	 * 
	 * response = new Response(true, ""); } catch (Exception e) {
	 * logger.debug("Exception in createInspRptDocs InspectionReportDAOImpl " +
	 * e.getMessage()); response = new Response(false, "INTERNAL_ERROR"); } return
	 * response; }
	 */
	@Override
	public Inspection_ReportTemp getInspectionReportSubTableTemp(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<Inspection_ReportTemp> inspRptListObj = null;
		Inspection_ReportTemp inspRptObject = null;
		Query<Inspection_ReportTemp> query = session
				.createQuery("from Inspection_ReportTemp inspRpt LEFT JOIN FETCH inspRpt.inspreportDocs inspdocs "
						+ "LEFT JOIN FETCH inspRpt.inspPersonAtSite pinfo "
						+ "LEFT JOIN FETCH inspRpt.inspreportRemarks inspremark "
						+ "LEFT JOIN FETCH inspRpt.inspreportSublet inspsublet "
						+ "LEFT JOIN FETCH inspRpt.inspreportAssignment inspAssgn "
						+ "LEFT JOIN FETCH inspRpt.inspreportCOU inspcou "
						+ "LEFT JOIN FETCH inspRpt.inspreportMobTower inspmobtower "
						+ "LEFT JOIN FETCH inspRpt.inspreportACUnit inspacunit "
						+ "LEFT JOIN FETCH inspRpt.inspreportEncr inspencr "
						+ "LEFT JOIN FETCH inspRpt.inspreportConstr inspconstr "
						+ "LEFT JOIN FETCH inspRpt.inspreportMortageMgmt inspmortage "
						+ "where inspRpt.inspection_Rpt_Id = " + inspRpt_Id + "", Inspection_ReportTemp.class);

		try {
			inspRptObject = query.getSingleResult();
			// logger.debug("Getting inspRptListObj " + inspRptObject);
			// logger.debug("Getting inspRptListObj docs " +
			// inspRptObject.getInspreportDocs());
			/*
			 * if(inspRptListObj.size() != 0) { inspRptObject = inspRptListObj.get(0); }
			 */
		} catch (Exception e) {
			logger.debug("Exception in getInspectionReportSubTable InspectionReportDAOImpl " + e.getMessage());
		}

		// logger.debug("Single inspection report object " + inspRptObject);

		return inspRptObject;
	}

	@Override
	public List<InspectionReportTempDataEntry> getBreachReportAsPerMbPTFormatTempList() {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionReportTempDataEntry> inspRptListObj = null;
		Query query = session.createQuery("from InspectionReportTempDataEntry where isDelete =:isDelete");

		try {
			query.setParameter("isDelete", false);
			inspRptListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspRptList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspRptListObj;
	}

	public int createInspectionReportDataEntry(InspectionReportTempDataEntry inspectionReportTempDataEntry) {
		Session session = sessionFactory.getCurrentSession();
		int inspectionRptId = 0;
		logger.debug("In createInspectionReporttemp persist");

		try {

			inspectionRptId = (int) session.save(inspectionReportTempDataEntry);

		} catch (Exception e) {
			logger.debug("Exception in createInspectionReporttemp InspectionReportDAOImpl " + e.getMessage());

		}
		return inspectionRptId;
	}

	@Override
	public InspectionReportTempDataEntry getMbPTInspectionReportObj(int inspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In getInspectionReport");
		InspectionReportTempDataEntry inspectionReportTempDataEntry = null;
		try {
			inspectionReportTempDataEntry = (InspectionReportTempDataEntry) session
					.get(InspectionReportTempDataEntry.class, inspectionRptId);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getMbPTInspectionReportObj Object InspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return inspectionReportTempDataEntry;

	}

	@Override
	public int deleteInspectionReportList(int inspectionRptId) {

		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In deleteInspectionReportList");

		Query qry = session.createQuery(
				"update InspectionReportTempDataEntry set isDelete =:is_delete where inspectionRptId =:inspectionRptId");
		qry.setParameter("inspectionRptId", inspectionRptId);
		qry.setParameter("is_delete", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteinspectionReportListDAOImpl " + e.getMessage());
		}
		return returnResult;

	}

	@Override
	public Response updateInspectionReport(InspectionReportTempDataEntry inspectionReportTempDataEntry) {

		Session session = sessionFactory.getCurrentSession();
		Response response;
		try {
			session.update(inspectionReportTempDataEntry);
			response = new Response(true, null);
		} catch (Exception e) {
			response = new Response(false, "INTERNAL_ERROR");
			logger.debug("Exception in updateInspectionReport InspectionDAOImpl" + e.getMessage());
			e.printStackTrace();
		}
		return response;

	}
	// select * from inspection_rpt i INNER JOIN let_out l ON i.let_out_id =
	// l.let_out_id INNER JOIN plot p ON p.plot_id =l.plot_id INNER JOIN estate e ON
	// e.estate_id = p.estate_id INNER JOIN unit u ON u.unit_id = '4';

	@Override
	public Response createInspectionDocs(List<InspectionReportdocsTemp> inspectionDocList) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		logger.debug("In createDivisionDocs persist");
		try {
			for (InspectionReportdocsTemp inspectionDoc : inspectionDocList) {
				// logger.debug("createinspectionDoc object "+inspectionDoc);
				if (!inspectionDoc.getInspRptDocName().equals(null)) {
					session.persist(inspectionDoc);
				}
			}

			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in createinspectionDocs inspectionDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}
		return response;
	}

	@Override
	public List<InspectionReportdocsTemp> getinspectionReportDocsComTempObjList(int inspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionReportdocsTemp> inspectionReportDocTempObj = null;
		// System.out.println(" id in dao" + inspectionRptId);
		Query query = session
				.createQuery("from  InspectionReportdocsTemp where inspReport.inspectionRptId = :inspection_rpt_id ");

		try {
			query.setParameter("inspection_rpt_id", inspectionRptId);
			inspectionReportDocTempObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return inspectionReportDocTempObj;

	}

	@Override
	public void updateStatusInspectionReport(int inspectionRptId, String status) {
		Session session = sessionFactory.getCurrentSession();
		logger.debug(" in updateStatus mbptinspectionId :" + inspectionRptId);
		Query query = session.createQuery(
				"update InspectionReportTempDataEntry set formStatus=:formStatus where inspectionRptId =:inspectionRptId");
		query.setParameter("inspectionRptId", inspectionRptId);
		query.setParameter("formStatus", status);
		query.executeUpdate();

	}

	@Override
	public List<VerificationByDataEntryTemp> getinspectionreportVerifyListTempObjList(int inspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		List<VerificationByDataEntryTemp> leaseVerifyListTempObj = null;
		logger.debug(" in getBreachVerifyListTempObjList mbptreportId :" + inspectionRptId);
		Query query = session.createQuery(
				"from VerificationByDataEntryTemp where mbptreportId =:mbptreportId and reportFormat=:reportFormat");
		query.setParameter("mbptreportId", inspectionRptId);
		query.setParameter("reportFormat", "inspectionrepot");
		leaseVerifyListTempObj = query.list();
		logger.debug("breachVerifyListTempObj " + leaseVerifyListTempObj.size());
		return leaseVerifyListTempObj;
	}

	@Override
	public void updateApprovalInspectionPart(String currentUsername, Timestamp updateTimestamp, int inspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		logger.debug(" in updateApproval mbptBreachId");
		Query query = session.createQuery(
				"Update InspectionReportTempDataEntry set approvedBy=:approvedBy,approvedByTimestamp=:approvedByTimestamp where inspectionRptId =:inspectionRptId");
		query.setParameter("approvedBy", currentUsername);
		query.setParameter("approvedByTimestamp", updateTimestamp);
		query.setParameter("inspectionRptId", inspectionRptId);
		try {
			query.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteUploadedDoc(long inspRptDocId) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In inspRptDocId" + inspRptDocId);

		Query qry = session.createQuery("delete from InspectionReportdocsTemp where inspRptDocId = :inspRptDocId");
		qry.setParameter("inspRptDocId", inspRptDocId);
		try {
			int res = qry.executeUpdate();
		} catch (Exception e) {
			logger.debug("Exception in deleteUploadedDoc " + e.getMessage());
		}
	}

	@Override
	public int createInspectionObservationDataEntry(
			InspectionptObservationTemp inspectionObservationsAsPerMbPTFormatTemp) {
		Session session = sessionFactory.getCurrentSession();
		int inspectionRptId = 0;
		logger.debug("In createBreachReport persist");
		try {
			inspectionRptId = (int) session.save(inspectionObservationsAsPerMbPTFormatTemp);

		} catch (Exception e) {
			logger.debug("Exception in createBreachReport BreachDAOImpl " + e.getMessage());

		}
		return inspectionRptId;

	}

	@Override
	public InspectionReportTempDataEntry getInspectionReportDataEntryObs(int inspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionReportTempDataEntry> inspectionReportTempDataEntry = null;
		// System.out.println(" id in dao getInspectionReportDataEntryObs" +
		// inspectionRptId);
		Query query = session
				.createQuery("from  InspectionReportTempDataEntry where inspectionRptId = :inspectionRptId ");

		try {
			query.setParameter("inspectionRptId", inspectionRptId);
			inspectionReportTempDataEntry = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspectionReportDataEntryObs inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return inspectionReportTempDataEntry.get(0);
	}

	@Override
	public List<InspectionptObservationTemp> getInspectionObsList(int inspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionptObservationTemp> inspectionptObservationTempListObj = null;
		System.out.println("inspectionRptId :" + inspectionRptId);
		Query query = session.createQuery(
				"from InspectionptObservationTemp  where inspectionRptId = :inspectionRptId and isDelete =:is_delete ");

		try {
			query.setParameter("inspectionRptId", inspectionRptId);
			query.setParameter("is_delete", false);
			inspectionptObservationTempListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspectionObsList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		System.out.println("inspectionptObservationTempListObj size" + inspectionptObservationTempListObj.size());
		return inspectionptObservationTempListObj;
	}

	@Override
	public int deleteInspObservationTemp(int inspectionObsId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In deleteInspObservationTemp");

		Query qry = session.createQuery(
				"update InspectionptObservationTemp set isDelete =:is_delete where inspectionObsId =:inspectionObsId");
		qry.setParameter("inspectionObsId", inspectionObsId);
		qry.setParameter("is_delete", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public Response updateInspReportForMbPTFormatTemp(InspectionReportTempDataEntry inspectionReportTempDataEntry) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		try {
			session.update(inspectionReportTempDataEntry);
			response = new Response(true, null);
		} catch (Exception e) {
			response = new Response(false, "INTERNAL_ERROR");
			logger.debug("Exception in inspectionReportTempDataEntry InspDAOImpl" + e.getMessage());
			e.printStackTrace();
		}
		return response;
	}

	@Override
	public List<InspectionptObservationTemp> getInspectionObsListMajor(int inspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionptObservationTemp> inspectionptObservationTempListObj = null;
		Query query = session.createQuery(
				"from InspectionptObservationTemp  where inspectionRptId = :inspectionRptId and majorMinorBreach =:Major");

		try {
			query.setParameter("inspectionRptId", inspectionRptId);
			query.setParameter("Major", "Major");
			inspectionptObservationTempListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspectionObsList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspectionptObservationTempListObj;
	}

	@Override
	public List<InspectionptObservationTemp> getInspectionObsListMinor(int inspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionptObservationTemp> inspectionptObservationTempListObj = null;
		Query query = session.createQuery(
				"from InspectionptObservationTemp  where inspectionRptId = :inspectionRptId and majorMinorBreach =:Minor");

		try {
			query.setParameter("inspectionRptId", inspectionRptId);
			query.setParameter("Minor", "Minor");
			inspectionptObservationTempListObj = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspectionObsList InspectionReportDAOImpl " + hibernateException.getMessage());
		}
		return inspectionptObservationTempListObj;
	}

	@Override
	public Response updateInspectionDocs(List<InspectionReportdocsTemp> inspectionDocList) {
		Session session = sessionFactory.getCurrentSession();
		Response response;
		logger.debug("In createbreachRptDocs persist");
		try {
			for (InspectionReportdocsTemp InspRpt_doc : inspectionDocList) {
				logger.debug("updateInspectionDocs object " + InspRpt_doc);
				if (!InspRpt_doc.getInspRptDocName().equals(null)) {
					session.persist(InspRpt_doc);
				}
			}

			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in updateInspectionDocs InspDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}
		return response;
	}

	@Override
	public Response createInspectionUnlawfulList(InpsectionUnlawfulSubletting observationObject) {
		Session session = sessionFactory.getCurrentSession();
		// logger.debug("In createInspectionUnlawfulList"+observationObject);
		Response resp;

		session.saveOrUpdate(observationObject);
		resp = new Response(true, "");

		return resp;
	}

	@Override
	public void deleteUnlawfulInspection(int inspRptUnlawfulId) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In inspRptUnlawfulId" + inspRptUnlawfulId);

		Query qry = session.createQuery(
				"delete from InpsectionUnlawfulSubletting where inspectionUnlawfulSublettingId = :inspectionUnlawfulSublettingId");
		qry.setParameter("inspectionUnlawfulSublettingId", inspRptUnlawfulId);
		try {
			int res = qry.executeUpdate();
		} catch (Exception e) {
			logger.debug("Exception in deleteUnlawfulInspection " + e.getMessage());
		}
	}

	@Override
	public List<InpsectionUnlawfulSubletting> getMbPTInspectionUnlawfulObj(int inspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		List<InpsectionUnlawfulSubletting> inpsectionUnlawfulSubletting = null;
		logger.debug(" in getBreachVerifyListTempObjList mbptreportId :" + inspectionRptId);
		try {
			Query query = session.createQuery(
					"from InpsectionUnlawfulSubletting where inspectionRptId.inspectionRptId =:inspectionRptId");
			query.setParameter("inspectionRptId", inspectionRptId);
			inpsectionUnlawfulSubletting = query.list();
		} catch (Exception e) {
			logger.debug("Exception in getMbPTInspectionUnlawfulObj " + e.getMessage());
		}

		return inpsectionUnlawfulSubletting;
	}

	@Override
	public void deleteObservation(Long delete_Obs_id, String observationType, String inspectionObservationTypeID) {

		// TODO Auto-generated method stub
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In deleteobsevation" + delete_Obs_id);

		Query qry = session.createQuery("delete from  " + observationType + " where " + inspectionObservationTypeID
				+ " = :inspectionObservationTypeID");
		qry.setParameter("inspectionObservationTypeID", delete_Obs_id);
		try {
			int res = qry.executeUpdate();
		} catch (Exception e) {
			logger.debug("Exception in deleteobsevation " + e.getMessage());
		}
	}

	@Override
	public List<InspectionReportTempDataEntry> getInspectionReportTempList() {
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In getListLeaseParticulars");
		List<InspectionReportTempDataEntry> list = null;
		Query query = session.createQuery("from InspectionReportTempDataEntry ");
		// query.setParameter("is_delete", "false");
		list = query.list();
		return list;
	}

	@Override
	public int createOtherInspectionReport(InspectionReportNew otherinspectionreport) {
		Session session = sessionFactory.getCurrentSession();
		int inspRptId = 0;
		logger.debug("In createOtheInspectionReport persist");
		try {
			inspRptId = (int) session.save(otherinspectionreport);

		} catch (Exception e) {
			logger.debug("Exception in createOtheInspectionReport InspectionReportDAOImpl " + e.getMessage());

		}
		return inspRptId;
	}

	@Override
	public Response createOtherInspectionReportDoc(List<OtherInspectionReportDocs> otherInspectionReportDocsList) {
		Session session = sessionFactory.getCurrentSession();
		Response response;

		logger.debug("In  createOtherInspectionReportDoc persist");

		try {
			for (OtherInspectionReportDocs otherInspectionReportDocs : otherInspectionReportDocsList) {
				logger.debug("createOtherInspectionReportDoc object " + otherInspectionReportDocs);
				if (!otherInspectionReportDocs.getDocName().equals(null)) {
					session.persist(otherInspectionReportDocs);
				}
			}

			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in  createOtherInspectionReportDoc InspectionDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}
		return response;
	}

	@Override
	public Response createInspPersonInfoOther(OtherInspectionRptPersonFoundAtSite inspObject) {

		Session session = sessionFactory.getCurrentSession();
		Response response;
		logger.debug("In createInspPersonInfoOther persist");
		try {
			// logger.debug("createInspPersonInfo object. " + inspObject);
			session.persist(inspObject);
			response = new Response(true, "");
		} catch (Exception e) {
			logger.debug("Exception in createInspPersonInfoOther InspectionReportDAOImpl " + e.getMessage());
			response = new Response(false, "INTERNAL_ERROR");
		}
		return response;
	}

	@Override
	public InspectionReportNew getOtherInspectionReportObj(int otherInspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In getOtherInspectionReportObj");
		InspectionReportNew otherInspectionReport = null;
		try {
			otherInspectionReport = (InspectionReportNew) session.get(InspectionReportNew.class, otherInspectionRptId);
		} catch (HibernateException hibernateException) {
			logger.info(
					"Exception in getOtherInspectionReportObj InspectionDAOImpl " + hibernateException.getMessage());
		}
		return otherInspectionReport;

	}

	@Override
	public List<OtherInspectionRptPersonFoundAtSite> getPersonInfoOtherList(int otherInspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		List<OtherInspectionRptPersonFoundAtSite> otherInspectionRptPersonFoundAtSiteObj = null;
		// System.out.println(" id in dao" + otherInspectionRptId);
		Query query = session.createQuery(
				"from  OtherInspectionRptPersonFoundAtSite where otheInspectionReport.otherInspectionRptId=:other_inspection_rpt_id");

		try {
			query.setParameter("other_inspection_rpt_id", otherInspectionRptId);
			otherInspectionRptPersonFoundAtSiteObj = query.list();
			System.out.println(otherInspectionRptPersonFoundAtSiteObj.toString());
			logger.info("otherInspectionRptPersonFoundAtSiteObj ***" + query.toString());
			logger.info("otherInspectionRptPersonFoundAtSiteObj.size " + otherInspectionRptPersonFoundAtSiteObj.size());
			logger.info("otherInspectionRptPersonFoundAtSiteObj " + otherInspectionRptPersonFoundAtSiteObj);
			System.out.println("otherInspectionRptPersonFoundAtSiteObj " + otherInspectionRptPersonFoundAtSiteObj);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getPersonInfoOtherList inspectionDAOImpl " + hibernateException.getMessage());
		}
		return otherInspectionRptPersonFoundAtSiteObj;

	}

	@Override
	public List<OtherInspectionReportDocs> getOtherInspRptDocs(int otherInspectionRptId) {
		Session session = sessionFactory.getCurrentSession();
		logger.debug("in getOtherInspRptDocs" + otherInspectionRptId);
		List<OtherInspectionReportDocs> OtherInspRptDocsObj = null;
		Query query = session.createQuery(
				"from  OtherInspectionReportDocs where inspectionReportNew.otherInspectionRptId =:other_inspection_rpt_id");
		try {
			query.setParameter("other_inspection_rpt_id", otherInspectionRptId);
			OtherInspRptDocsObj = query.list();

		} catch (Exception e) {
			logger.debug("exception in getOtherInspRptDocs" + e.getMessage());
		}
		return OtherInspRptDocsObj;

	}

	@Override
	public AdminUser getAdminById(int adminId) {
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In getAdminById");
		AdminUser adminobj = null;
		try {
			adminobj = (AdminUser) session.get(AdminUser.class, adminId);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getAdminById InspectionDAOImpl " + hibernateException.getMessage());
		}
		return adminobj;
	}

	@Override
	public List<Object[]> getInspectionListForPDF() {

		Session session = sessionFactory.getCurrentSession();
		List<Object[]> inspectionListObjpdf = null;
		SQLQuery query = session.createSQLQuery("select\r\n"
				+ "(select d.div_name from division d,unit u,estate e,plot p,let_out l where d.div_id=u.div_id and\r\n"
				+ " u.unit_id=e.unit_id and\r\n"
				+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) div_name,\r\n"
				+ "(select u.unit_code from unit u,estate e,plot p,let_out l where u.unit_id=e.unit_id and\r\n"
				+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) unit_code,\r\n"
				+ "(select e.estate_name from estate e,plot p,let_out l where e.estate_id=p.estate_id and \r\n"
				+ " p.plot_id=l.plot_id and l.let_out_id=i.let_out_id)\r\n" + "estate_name,\r\n"
				+ "(select p.rr_no from plot p,let_out l where p.plot_id=l.plot_id and l.let_out_id=i.let_out_id ) rr_no,\r\n"
				+ "(select l.let_out_name from let_out l where l.let_out_id=i.let_out_id) letout_name,\r\n"
				+ "(select mit.insp_type from m_inspection_type mit where mit.insp_type_id=i.insp_type_id) inspection_type,\r\n"
				+ "inspection_date,observation_date,is_occupant_available\r\n" + "from inspection_rpt i;\r\n" + ";");

		try {
			inspectionListObjpdf = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getInspectionList InspectionDAOImpl " + hibernateException.getMessage());
		}
		return inspectionListObjpdf;
	}

	@Override
	public List<Object[]> getInspectionListBasedOnFilterPDF(String unit_id, String estate_id, String plot_id,
			String letoutId, Date expectedReportsqlDate) {

		Session session = sessionFactory.getCurrentSession();
		List<Object[]> inspectionListObjpdf = null;
		Query query = null;

		logger.debug("unit_id " + unit_id);
		logger.debug("estate_id " + estate_id);
		logger.debug("plot_id " + plot_id);
		logger.debug("letoutId" + letoutId);
		logger.debug("inspectiondate" + expectedReportsqlDate);

		String[] valuesU = unit_id.split(",");
		List<Integer> listOfIntegerUnit = new ArrayList<Integer>();
		for (String v : valuesU) {
			int result = Integer.parseInt(v);
			listOfIntegerUnit.add(result);
		}

		String[] valuesE = estate_id.split(",");
		List<Integer> listOfIntegerEstate = new ArrayList<Integer>();
		for (String v : valuesE) {
			if (!estate_id.equals("")) {
				int result = Integer.parseInt(v);

				listOfIntegerEstate.add(result);
			}
		}

		String[] valuesP = plot_id.split(",");
		List<Integer> listOfIntegerPlot = new ArrayList<Integer>();
		for (String v : valuesP) {
			if (!plot_id.equals("")) {
				int result = Integer.parseInt(v);
				listOfIntegerPlot.add(result);
			}
		}

		String[] valuesl = letoutId.split(",");
		List<Integer> listOfIntegerLetout = new ArrayList<Integer>();
		for (String v : valuesl) {
			if (!letoutId.equals("")) {
				int result = Integer.parseInt(v);
				listOfIntegerLetout.add(result);
			}
		}

		if (!unit_id.equals("0") && estate_id.equals("0") && plot_id.equals("0") && letoutId.equals("0")
				&& Objects.isNull(expectedReportsqlDate)) {

			query = session.createNativeQuery("select"
					+ "(select d.div_name from division d,unit u,estate e,plot p,let_out l where d.div_id=u.div_id and"
					+ "	u.unit_id=e.unit_id and"
					+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) div_name,"
					+ "(select u.unit_code from unit u,estate e,plot p,let_out l where u.unit_id=e.unit_id and "
					+ "	e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) unit_code,"
					+ "(select e.estate_name from estate e,plot p,let_out l where e.estate_id=p.estate_id and "
					+ "	p.plot_id=l.plot_id and l.let_out_id=i.let_out_id)" + "	estate_name,"
					+ "	(select p.rr_no from plot p,let_out l where p.plot_id=l.plot_id and l.let_out_id=i.let_out_id ) rr_no,"
					+ "(select l.let_out_name from let_out l where l.let_out_id=i.let_out_id) letout_name,"
					+ "	(select mit.insp_type from m_inspection_type mit where mit.insp_type_id=i.insp_type_id) inspection_type,"
					+ "inspection_date,observation_date,is_occupant_available" + "	from inspection_rpt i  where\r\n"
					+ "let_out_id in (select let_out_id from let_out where plot_id IN (select plot_id from plot where estate_id in (select estate_id from estate where unit_id IN (:unit_id))))");

			query.setParameter("unit_id", listOfIntegerUnit);

			inspectionListObjpdf = query.list();

		} else if (!unit_id.equals("0") && !estate_id.equals("0") && plot_id.equals("0") && letoutId.equals("0")
				&& Objects.isNull(expectedReportsqlDate)) {
			query = session.createNativeQuery("select"
					+ "(select d.div_name from division d,unit u,estate e,plot p,let_out l where d.div_id=u.div_id and"
					+ "	u.unit_id=e.unit_id and"
					+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) div_name,"
					+ "(select u.unit_code from unit u,estate e,plot p,let_out l where u.unit_id=e.unit_id and "
					+ "	e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) unit_code,"
					+ "(select e.estate_name from estate e,plot p,let_out l where e.estate_id=p.estate_id and "
					+ "	p.plot_id=l.plot_id and l.let_out_id=i.let_out_id)" + "	estate_name,"
					+ "	(select p.rr_no from plot p,let_out l where p.plot_id=l.plot_id and l.let_out_id=i.let_out_id ) rr_no,"
					+ "(select l.let_out_name from let_out l where l.let_out_id=i.let_out_id) letout_name,"
					+ "	(select mit.insp_type from m_inspection_type mit where mit.insp_type_id=i.insp_type_id) inspection_type,"
					+ "inspection_date,observation_date,is_occupant_available" + "	from inspection_rpt i  where\r\n"
					+ "let_out_id in (select let_out_id from let_out where plot_id IN (select plot_id from plot where estate_id IN (:estate_id)))");

			try {

				if (!estate_id.equals("")) {
					query.setParameter("estate_id", listOfIntegerEstate);
				}
			} catch (HibernateException hibernateException) {
				logger.info("Exception in getListBasedOnFilter inspectionDAOImpl " + hibernateException.getMessage());
			}

			inspectionListObjpdf = query.list();

		}

		else if (!unit_id.equals("0") && !estate_id.equals("0") && !plot_id.equals("0") && letoutId.equals("0")
				&& Objects.isNull(expectedReportsqlDate)) {
			query = session.createNativeQuery("select"
					+ "(select d.div_name from division d,unit u,estate e,plot p,let_out l where d.div_id=u.div_id and"
					+ "	u.unit_id=e.unit_id and"
					+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) div_name,"
					+ "(select u.unit_code from unit u,estate e,plot p,let_out l where u.unit_id=e.unit_id and "
					+ "	e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) unit_code,"
					+ "(select e.estate_name from estate e,plot p,let_out l where e.estate_id=p.estate_id and "
					+ "	p.plot_id=l.plot_id and l.let_out_id=i.let_out_id)" + "	estate_name,"
					+ "	(select p.rr_no from plot p,let_out l where p.plot_id=l.plot_id and l.let_out_id=i.let_out_id ) rr_no,"
					+ "(select l.let_out_name from let_out l where l.let_out_id=i.let_out_id) letout_name,"
					+ "	(select mit.insp_type from m_inspection_type mit where mit.insp_type_id=i.insp_type_id) inspection_type,"
					+ "inspection_date,observation_date,is_occupant_available" + "	from inspection_rpt i  where\r\n"
					+ "let_out_id in (select let_out_id from let_out where  plot_id IN (:plot_id))");

			try {
				if (!plot_id.equals("")) {
					query.setParameter("plot_id", listOfIntegerPlot);
				}
				inspectionListObjpdf = query.list();
				System.out.println("reportssssssssss" + inspectionListObjpdf.toString());
				logger.debug("inspection size " + inspectionListObjpdf.size());
			} catch (HibernateException hibernateException) {
				logger.info("Exception in getListBasedOnFilter inspectionDAOImpl " + hibernateException.getMessage());
			}

		}

		else if (!unit_id.equals("0") && !estate_id.equals("0") && !plot_id.equals("0") && !letoutId.equals("0")
				&& Objects.isNull(expectedReportsqlDate)) {
			query = session.createNativeQuery("select"
					+ "(select d.div_name from division d,unit u,estate e,plot p,let_out l where d.div_id=u.div_id and"
					+ "	u.unit_id=e.unit_id and"
					+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) div_name,"
					+ "(select u.unit_code from unit u,estate e,plot p,let_out l where u.unit_id=e.unit_id and "
					+ "	e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) unit_code,"
					+ "(select e.estate_name from estate e,plot p,let_out l where e.estate_id=p.estate_id and "
					+ "	p.plot_id=l.plot_id and l.let_out_id=i.let_out_id)" + "	estate_name,"
					+ "	(select p.rr_no from plot p,let_out l where p.plot_id=l.plot_id and l.let_out_id=i.let_out_id ) rr_no,"
					+ "(select l.let_out_name from let_out l where l.let_out_id=i.let_out_id) letout_name,"
					+ "	(select mit.insp_type from m_inspection_type mit where mit.insp_type_id=i.insp_type_id) inspection_type,"
					+ "inspection_date,observation_date,is_occupant_available" + "	from inspection_rpt i where\r\n"
					+ "let_out_id in (select let_out_id from let_out where let_out_id IN (:let_out_id))");

			try {
				if (!letoutId.equals("")) {
					query.setParameter("let_out_id", listOfIntegerLetout);
				}
				inspectionListObjpdf = query.list();
				logger.debug("inspection size " + inspectionListObjpdf.size());
			} catch (HibernateException hibernateException) {
				logger.info("Exception in getListBasedOnFilter inspectionDAOImpl " + hibernateException.getMessage());
			}

		}

		else if (!unit_id.equals("0") && estate_id.equals("0") && plot_id.equals("0") && letoutId.equals("0")
				&& Objects.nonNull(expectedReportsqlDate)) {
			query = session.createNativeQuery("select"
					+ "(select d.div_name from division d,unit u,estate e,plot p,let_out l where d.div_id=u.div_id and"
					+ "	u.unit_id=e.unit_id and"
					+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) div_name,"
					+ "(select u.unit_code from unit u,estate e,plot p,let_out l where u.unit_id=e.unit_id and "
					+ "	e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) unit_code,"
					+ "(select e.estate_name from estate e,plot p,let_out l where e.estate_id=p.estate_id and "
					+ "	p.plot_id=l.plot_id and l.let_out_id=i.let_out_id)" + "	estate_name,"
					+ "	(select p.rr_no from plot p,let_out l where p.plot_id=l.plot_id and l.let_out_id=i.let_out_id ) rr_no,"
					+ "(select l.let_out_name from let_out l where l.let_out_id=i.let_out_id) letout_name,"
					+ "	(select mit.insp_type from m_inspection_type mit where mit.insp_type_id=i.insp_type_id) inspection_type,"
					+ "inspection_date,observation_date,is_occupant_available" + "	from inspection_rpt i where\r\n"
					+ "let_out_id in (select let_out_id from let_out where plot_id IN (select plot_id from plot where estate_id in (select estate_id from estate where unit_id IN (:unit_id) and inspection_date IN (:inspection_date))))");

			try {
				if (!unit_id.equals("")) {
					query.setParameter("unit_id", listOfIntegerUnit);
				}
				query.setParameter("inspection_date", expectedReportsqlDate);
				inspectionListObjpdf = query.list();
				logger.debug("inspection size " + inspectionListObjpdf.size());
			} catch (HibernateException hibernateException) {
				logger.info("Exception in getListBasedOnFilter inspectionDAOImpl " + hibernateException.getMessage());
			}

		}

		else if (!unit_id.equals("0") && !estate_id.equals("0") && plot_id.equals("0") && letoutId.equals("0")
				&& Objects.nonNull(expectedReportsqlDate)) {
			query = session.createNativeQuery("select"
					+ "(select d.div_name from division d,unit u,estate e,plot p,let_out l where d.div_id=u.div_id and"
					+ "	u.unit_id=e.unit_id and"
					+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) div_name,"
					+ "(select u.unit_code from unit u,estate e,plot p,let_out l where u.unit_id=e.unit_id and "
					+ "	e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) unit_code,"
					+ "(select e.estate_name from estate e,plot p,let_out l where e.estate_id=p.estate_id and "
					+ "	p.plot_id=l.plot_id and l.let_out_id=i.let_out_id)" + "	estate_name,"
					+ "	(select p.rr_no from plot p,let_out l where p.plot_id=l.plot_id and l.let_out_id=i.let_out_id ) rr_no,"
					+ "(select l.let_out_name from let_out l where l.let_out_id=i.let_out_id) letout_name,"
					+ "	(select mit.insp_type from m_inspection_type mit where mit.insp_type_id=i.insp_type_id) inspection_type,"
					+ "inspection_date,observation_date,is_occupant_available" + "	from inspection_rpt i where\r\n"
					+ "let_out_id in (select let_out_id from let_out where plot_id IN (select plot_id from plot where estate_id IN (:estate_id) and inspection_date IN (:inspection_date)))");

			try {

				if (!estate_id.equals("")) {
					query.setParameter("estate_id", listOfIntegerEstate);
				}
				query.setParameter("inspection_date", expectedReportsqlDate);
			} catch (HibernateException hibernateException) {
				logger.info("Exception in getListBasedOnFilter inspectionDAOImpl " + hibernateException.getMessage());
			}

			inspectionListObjpdf = query.list();

		}

		else if (!unit_id.equals("0") && !estate_id.equals("0") && !plot_id.equals("0") && letoutId.equals("0")
				&& Objects.nonNull(expectedReportsqlDate)) {
			query = session.createNativeQuery("select"
					+ "(select d.div_name from division d,unit u,estate e,plot p,let_out l where d.div_id=u.div_id and"
					+ "	u.unit_id=e.unit_id and"
					+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) div_name,"
					+ "(select u.unit_code from unit u,estate e,plot p,let_out l where u.unit_id=e.unit_id and "
					+ "	e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) unit_code,"
					+ "(select e.estate_name from estate e,plot p,let_out l where e.estate_id=p.estate_id and "
					+ "	p.plot_id=l.plot_id and l.let_out_id=i.let_out_id)" + "	estate_name,"
					+ "	(select p.rr_no from plot p,let_out l where p.plot_id=l.plot_id and l.let_out_id=i.let_out_id ) rr_no,"
					+ "(select l.let_out_name from let_out l where l.let_out_id=i.let_out_id) letout_name,"
					+ "	(select mit.insp_type from m_inspection_type mit where mit.insp_type_id=i.insp_type_id) inspection_type,"
					+ "inspection_date,observation_date,is_occupant_available" + "	from inspection_rpt i where\r\n"
					+ "let_out_id in (select let_out_id from let_out where  plot_id IN (:plot_id) and inspection_date IN (:inspection_date))");

			try {

				if (!plot_id.equals("")) {
					query.setParameter("plot_id", listOfIntegerPlot);
				}
				query.setParameter("inspection_date", expectedReportsqlDate);
			} catch (HibernateException hibernateException) {
				logger.info("Exception in getListBasedOnFilter inspectionDAOImpl " + hibernateException.getMessage());
			}

			inspectionListObjpdf = query.list();

		}

		else if (unit_id.equals("0") && estate_id.equals("0") && plot_id.equals("0") && letoutId.equals("0")
				&& Objects.nonNull(expectedReportsqlDate)) {

			query = session.createNativeQuery("select"
					+ "(select d.div_name from division d,unit u,estate e,plot p,let_out l where d.div_id=u.div_id and"
					+ "	u.unit_id=e.unit_id and"
					+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) div_name,"
					+ "(select u.unit_code from unit u,estate e,plot p,let_out l where u.unit_id=e.unit_id and "
					+ "	e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) unit_code,"
					+ "(select e.estate_name from estate e,plot p,let_out l where e.estate_id=p.estate_id and "
					+ "	p.plot_id=l.plot_id and l.let_out_id=i.let_out_id)" + "	estate_name,"
					+ "	(select p.rr_no from plot p,let_out l where p.plot_id=l.plot_id and l.let_out_id=i.let_out_id ) rr_no,"
					+ "(select l.let_out_name from let_out l where l.let_out_id=i.let_out_id) letout_name,"
					+ "	(select mit.insp_type from m_inspection_type mit where mit.insp_type_id=i.insp_type_id) inspection_type,"
					+ "inspection_date,observation_date,is_occupant_available" + "	from inspection_rpt i  where\r\n"
					+ "inspection_date IN (:inspection_date)");

			query.setParameter("inspection_date", expectedReportsqlDate);

			inspectionListObjpdf = query.list();

		}

		else

		{
			query = session.createNativeQuery("select"
					+ "(select d.div_name from division d,unit u,estate e,plot p,let_out l where d.div_id=u.div_id and"
					+ "	u.unit_id=e.unit_id and"
					+ " e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) div_name,"
					+ "(select u.unit_code from unit u,estate e,plot p,let_out l where u.unit_id=e.unit_id and "
					+ "	e.estate_id=p.estate_id and p.plot_id=l.plot_id and l.let_out_id=i.let_out_id) unit_code,"
					+ "(select e.estate_name from estate e,plot p,let_out l where e.estate_id=p.estate_id and "
					+ "	p.plot_id=l.plot_id and l.let_out_id=i.let_out_id)" + "	estate_name,"
					+ "	(select p.rr_no from plot p,let_out l where p.plot_id=l.plot_id and l.let_out_id=i.let_out_id ) rr_no,"
					+ "(select l.let_out_name from let_out l where l.let_out_id=i.let_out_id) letout_name,"
					+ "	(select mit.insp_type from m_inspection_type mit where mit.insp_type_id=i.insp_type_id) inspection_type,"
					+ "inspection_date,observation_date,is_occupant_available" + "	from inspection_rpt i where\r\n"
					+ "let_out_id in (select let_out_id from let_out where let_out_id IN (:let_out_id) and inspection_date IN (:inspection_date))");

			try {
				if (!letoutId.equals("")) {
					query.setParameter("let_out_id", listOfIntegerLetout);
				}

				query.setParameter("inspection_date", expectedReportsqlDate);
				inspectionListObjpdf = query.list();
				logger.debug("inspection size " + inspectionListObjpdf.size());
			} catch (HibernateException hibernateException) {
				logger.info("Exception in getListBasedOnFilter inspectionDAOImpl " + hibernateException.getMessage());
			}

		}

		return inspectionListObjpdf;
	}

	@Override
	public Object getInspPersonAtSiteForInspection(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		Boolean res = false;
		Query query = session.createNativeQuery(
				"select count(*) from inspection_person_found_at_site where inspection_rpt_id=:inspRpt_Id");
		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			BigInteger x = (BigInteger) query.getSingleResult();
			if (x.intValue() != 0) {
				res = true;
			}
		} catch (Exception e) {
			logger.info("Exception in getInspPersonAtSiteForInspection inspectionDAOImpl " + e.getMessage());
		}

		return res;

	}

	@Override
	public List<String> getCommencementDate(String letout_Id) {

		Session session = sessionFactory.getCurrentSession();
		List<String> Cdate = null;

		Query<String> query = session
				.createNativeQuery("select allotment_status from let_out where let_out_id =" + letout_Id);
		System.out.println(query.toString());

		if (query.equals("PR")) {

			Query<String> query1 = session.createNativeQuery(
					"select from_date from letout_tenancy_unit_mapping where letout_id =" + letout_Id);

			try {

				Cdate = query1.list();
				System.out.println(Cdate.toString());
			} catch (HibernateException hibernateException) {
				logger.info("Exception in get Object  getAllTenancyID " + hibernateException.getMessage());
			}
		} else {

			Query<String> query2 = session.createNativeQuery(
					"select to_date from letout_tenancy_unit_mapping where letout_id = " + letout_Id);
			try {

				Cdate = query2.list();
				System.out.println(Cdate.toString());
			} catch (HibernateException hibernateException) {
				logger.info("Exception in get Object  getAllTenancyID " + hibernateException.getMessage());
			}
		}

		return Cdate;
	}

	/**
	 *
	 */
	@Override
	public List<InspRepairs> getInsprepair(Long inspection_Rpt_Id) {

		Session session = sessionFactory.getCurrentSession();
		List<InspRepairs> list = null;
		try {
			Query query = session
					.createQuery("from InspRepairs where inspectionReport.inspection_Rpt_Id=:inspection_Rpt_Id");
			query.setParameter("inspection_Rpt_Id", inspection_Rpt_Id);
			list = query.list();
			logger.debug("repair list obs =" + list.size());
		} catch (Exception e) {

			logger.info("Exception in get Object  getInsprepair " + e.getMessage());
		}
		return list;
	}

	@Override
	public List<InspectionRptNonSubmission> getInsnonsubmission(Long inspection_Rpt_Id) {

		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptNonSubmission> list = null;
		try {
			Query query = session.createQuery(
					"from InspectionRptNonSubmission where inspectionReport.inspection_Rpt_Id=:inspection_Rpt_Id");
			query.setParameter("inspection_Rpt_Id", inspection_Rpt_Id);
			list = query.list();
			logger.debug("repair list obs =" + list.size());
		} catch (Exception e) {

			logger.info("Exception in get Object  getInsprepair " + e.getMessage());
		}
		return list;
	}

	/*
	 * @Override public List<String> getPreviousObservation(String letout_Id) {
	 * 
	 * 
	 * Session session = sessionFactory.getCurrentSession(); List<String>
	 * pobservations= null; System.out.println("in letout id"+letout_Id);
	 * 
	 * try { Query query = session.
	 * createQuery("select * from vw_inspection_observation where inspection_rpt_id in (select inspection_rpt_id from inspection_rpt where let_out_id =:letout_Id"
	 * ); System.out.println(query.toString());
	 * 
	 * query.setParameter("letout_Id",letout_Id); pobservations = query.list();
	 * logger.debug("repair list obs ="+pobservations.size()); } catch(Exception e)
	 * {
	 * 
	 * logger.info("Exception in get Object  getPreviousObservation " +
	 * e.getMessage()); } return pobservations; }
	 */

	@Override
	public List<String> getPreviousObservation(String letout_Id) {

		Session session = sessionFactory.getCurrentSession();
		List<String> pobservations = null;
		System.out.println("in letout id" + letout_Id);
		logger.info("in letout id" + letout_Id);
		try {

			String str = "select * from vw_inspection_observation where inspection_rpt_id in (select inspection_rpt_id from inspection_rpt where let_out_id="
					+ letout_Id + ")";
			System.out.println(str);
			SQLQuery query = session.createSQLQuery(str);
			// query.setParameter("letout_Id",letout_Id);
			pobservations = query.list();
			logger.debug("in getpreviousobservation" + pobservations.toString());
			logger.debug("repair list obs =" + pobservations.size());
		} catch (Exception e) {

			logger.info("Exception in get Object  getPreviousObservation " + e.getMessage());
		}
		return pobservations;
	}

	@Override
	public List<String> getPreviousObservationByInspId(String Insprptid) {

		Session session = sessionFactory.getCurrentSession();
		List<String> pobservations = null;
		System.out.println("in inspection id" + Insprptid);

		try {

			String str = "select * from vw_inspection_observation where inspection_rpt_id in (select inspection_rpt_id from inspection_rpt where inspection_rpt_id="
					+ Insprptid + ")";
			System.out.println(str);
			SQLQuery query = session.createSQLQuery(str);
			// query.setParameter("letout_Id",letout_Id);
			pobservations = query.list();
			logger.debug("in getpreviousobservation" + pobservations.toString());
			logger.debug("repair list obs =" + pobservations.size());
		} catch (Exception e) {

			logger.info("Exception in get Object  getPreviousObservation " + e.getMessage());
		}
		return pobservations;
	}

	@Override
	public InspectionRptNonSubmission getNonSubmissionObjectById(Long valueOf) {
		Session session = sessionFactory.getCurrentSession();
		InspectionRptNonSubmission object = null;
		try {
			object = session.get(InspectionRptNonSubmission.class, valueOf);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getConstructionObjectById InspectionReportDAOImpl "
					+ hibernateException.getMessage());
		}

		return object;

	}

	@Override
	public InspRepairs getUnRepairObjectById(Long valueOf) {
		Session session = sessionFactory.getCurrentSession();
		InspRepairs object = null;
		try {
			object = session.get(InspRepairs.class, valueOf);
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getConstructionObjectById InspectionReportDAOImpl "
					+ hibernateException.getMessage());
		}

		return object;
	}

	@Override
	public List<String> getBillableAs(String letout_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<String> billableas = null;
		Query<String> query = session.createNativeQuery(
				"select billable_as from applicant_tenant_mapping where tenancy_id in (select tenancy_id from letout_tenancy_unit_mapping where letout_id="
						+ letout_Id + ")limit 1");
		try {
			billableas = query.list();

		} catch (HibernateException hibernateException) {
			logger.info("Exception in get Object  getBillableAs " + hibernateException.getMessage());
		}
		return billableas;

	}

	@Override
	public List<AdminUser> getAdminList() {
		Session session = sessionFactory.getCurrentSession();
		List<AdminUser> adminUser = null;
		Query query = session.createQuery("from AdminUser");
		try {
			adminUser = query.list();

		} catch (HibernateException hibernateException) {
			logger.info("Exception in get Object  getAdminList " + hibernateException.getMessage());
		}
		return adminUser;
	}

	@Override
	public List<String> getPreviousBreachesInInspection(String letout_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<String> pbreaches = null;

		try {
			String str = "select subtable_name,breach_rpt_date,breach_area,desc_of_breach from breach_rpt where let_out_id="
					+ letout_Id;
			SQLQuery query = session.createSQLQuery(str);
			pbreaches = query.list();
			System.out.println(pbreaches.toString());
		} catch (Exception e) {

			logger.info("Exception in get Object  getPreviousBreaches " + e.getMessage());
		}
		return pbreaches;

	}

	// ======================================Inspection
	// Dashboard================================================================

	@Override
	public int getCountOfRegistered() {
		Session session = sessionFactory.getCurrentSession();

		List<BigInteger> inspObj = null;

		int counti = 0;
		Query query = session.createNativeQuery("select count(status) from inspection_rpt where status='RG'");

		try {

			inspObj = query.list();
			counti = ((BigInteger) inspObj.get(0)).intValue();

			System.out.println(inspObj.get(0) + "---->this is estate object");
		} catch (HibernateException hibernateException) {
			logger.info("Exception in  Object InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return counti;
	}

	@Override
	public int getCountOfApproved() {
		Session session = sessionFactory.getCurrentSession();

		List<BigInteger> inspObj = null;

		int counti = 0;
		Query query = session.createNativeQuery("select count(status) from inspection_rpt where status='A'");

		try {

			inspObj = query.list();
			counti = ((BigInteger) inspObj.get(0)).intValue();

			System.out.println(inspObj.get(0) + "---->this is estate object");
		} catch (HibernateException hibernateException) {
			logger.info("Exception in  Object InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return counti;
	}

	@Override
	public int getCountOfReturned() {
		Session session = sessionFactory.getCurrentSession();

		List<BigInteger> inspObj = null;

		int counti = 0;
		Query query = session.createNativeQuery("select count(status) from inspection_rpt where status='RT'");

		try {

			inspObj = query.list();
			counti = ((BigInteger) inspObj.get(0)).intValue();

			System.out.println(inspObj.get(0) + "---->this is estate object");
		} catch (HibernateException hibernateException) {
			logger.info("Exception in  Object InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return counti;
	}

	@Override
	public int getCountOfVerified() {
		Session session = sessionFactory.getCurrentSession();

		List<BigInteger> inspObj = null;

		int counti = 0;
		Query query = session.createNativeQuery("select count(status) from inspection_rpt where status='VR'");

		try {

			inspObj = query.list();
			counti = ((BigInteger) inspObj.get(0)).intValue();

			System.out.println(inspObj.get(0) + "---->this is estate object");
		} catch (HibernateException hibernateException) {
			logger.info("Exception in  Object InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return counti;
	}

	@Override
	public int getCountOfRejected() {
		Session session = sessionFactory.getCurrentSession();

		List<BigInteger> inspObj = null;

		int counti = 0;
		Query query = session.createNativeQuery("select count(status) from inspection_rpt where status='RJ'");

		try {

			inspObj = query.list();
			counti = ((BigInteger) inspObj.get(0)).intValue();

			System.out.println(inspObj.get(0) + "---->this is estate object");
		} catch (HibernateException hibernateException) {
			logger.info("Exception in  Object InspectionReportDAOImpl " + hibernateException.getMessage());
		}

		return counti;
	}

	@Override
	public List<Object[]> getInspListForDashboardInsp() {
		Session session = sessionFactory.getCurrentSession();
		List<Object[]> inspListObjNew = null;
		SQLQuery query = session.createSQLQuery(
				"select  inspection_rpt_id,inspection_date,status from inspection_rpt where status='A' order by inspection_rpt_id desc limit 5");

		try {

			inspListObjNew = query.list();

		} catch (HibernateException hibernateException) {
			logger.info("Exception in getDivisionList DivisionDAOImpl " + hibernateException.getMessage());
		}
		return inspListObjNew;
	}

	@Override
	public List<Object[]> getListUsingLetout(String letoutId) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);

		int letoutIde = Integer.valueOf(letoutId);
		List<Object[]> letoutInspDetails = null;
		System.err.println("inside get bank branch  " + letoutIde);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			SQLQuery query = session.createSQLQuery(
					"select inspection_rpt_id,inspection_date,ins.update_by ,ins.status,ins.is_verified,\n"
							+ " l.let_out_name, p.rr_no, p.plot_code,e.estate_name,u.unit_code, ins.admin_id,lt.tenancy_id from inspection_rpt as ins\n"
							+ "INNER JOIN letout_tenancy_unit_mapping as lt ON ins.let_out_id = lt.letout_id\n"
							+ "	INNER JOIN let_out as l ON ins.let_out_id = l.let_out_id \n"
							+ " INNER JOIN plot p ON p.plot_id = l.plot_id  INNER JOIN estate e ON e.estate_id = p.estate_id \n"
							+ " INNER JOIN unit u ON u.unit_id = e.unit_id\n" + "	WHERE ins.let_out_id =" + letoutIde
							+ "");

			// query.setParameter("bankNameNew",bankNameNewid);
			letoutInspDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getCashMdTenancyDetails catch statement" + e.getMessage());

		}
		return letoutInspDetails;
	}

	@Override
	public List<LetoutTenancyUnitMapping> getlstLetoutTenancyUnitMappingPertenancyId(String tenancyId) {
		Session session = sessionFactory.getCurrentSession();
		List<LetoutTenancyUnitMapping> letoutList = null;
		// System.out.println(" id in dao" + tenancyId);
		Query query = session.createQuery("from  LetoutTenancyUnitMapping where tenancy_id = :tenancyId ");

		try {
			query.setParameter("tenancyId", tenancyId);
			letoutList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return letoutList;

	}

	@Override
	public int updateIsTab2Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 2Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab2Submitted =:is_tab2_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab2_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsTab1Submitted(Long inspRprId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 2Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab1Submitted =:is_tab1_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspRprId);
		qry.setParameter("is_tab1_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public Inspection_Report getInspLoadData(String adminId) {

		Session session = sessionFactory.getCurrentSession();
		List<Inspection_Report> ref = null;

		logger.info("admin id: " + adminId);
		System.out.println("admin id: " + adminId);
		logger.info("DAO of inspection load");

		Query query = session.createQuery("from Inspection_Report where updateBy = :adminId and isFormSubmitted = :isFormSubmitted");

		try {
			query.setParameter("adminId", adminId);
			query.setParameter("isFormSubmitted", false);
			System.out.println("DB");
			ref = query.list();
			logger.info("Ref list: " + ref);

			logger.info("New value: " + ref);
		} catch (HibernateException hibernateException) {
			logger.error("Exception in inspection report load data", hibernateException);
		}

		if (ref != null && !ref.isEmpty()) {
			return ref.get(0);
		} else {
			return null; // or throw an exception, depending on the desired behavior
		}
	}

	
	
	//-------------------------------

	@Override
	public Object[] getInspectionReportDetails(Long inspRpt_Id) {
	    Session session = sessionFactory.getCurrentSession();
	    Object[] details = null;
	    logger.info("inside dao of inspection 1"+inspRpt_Id);
	   
	    Query query = session.createSQLQuery("select ir.status,ir.inspection_rpt_id, ir.customer_code, ir.inspection_date, ir.tenancy_type, ir.tenant_name, ir.is_fresh_survey, ir.division_id,ir.plot_id, ir.estate_id, ir.unit_id from inspection_rpt ir where ir.inspection_rpt_id="+inspRpt_Id);
	    
	    logger.info("inside dao of inspection 2"+inspRpt_Id);
	    
	   // query.setParameter("inspRptId", inspRpt_Id);

	    try {
	        List<Object[]> resultList = query.list();
	        if (!resultList.isEmpty()) {
	            details = resultList.get(0);
	            logger.info("inside dao of inspection 3"+details);
	        }
	    } catch (HibernateException hibernateException) {
	        logger.error("Exception in getInspectionReportDetails method of InspectionReportDAOImpl: " + hibernateException.getMessage(), hibernateException);
	    }
	    
	    return details;
	}


	
		
	@Override
	public Inspection_Report getInspectionReportDet(Long inspRpt_Id) {

		Session session = sessionFactory.getCurrentSession();
		List<Inspection_Report> Det = null;
		Inspection_Report Details = null;
		System.err.println("inside dao modify  " + inspRpt_Id);

		Query query = session.createQuery("from Inspection_Report where inspection_rpt_id=:inspRptId");
		//

		try {
			System.out.println("DB");
			System.out.println("Det modify " + Det);
			query.setParameter("inspRptId", inspRpt_Id);
			Det = query.list();
			Details = Det.get(0);

		} catch (HibernateException hibernateException) {
			logger.info("Exception in getSuitCase Object  SuitDAOImpl " + hibernateException.getMessage());
		}
		return Details;

	}

	/*
	 * @Override public Letout getListUsingLetoutId(String letoutId) {
	 * logger.info("dao-Inside getCashMdTenancyDetails "); Session session =
	 * sessionFactory.getCurrentSession(); int letoutIde =
	 * Integer.valueOf(letoutId); Letout Det = null; List<Letout> letoutInspDetails
	 * = null; System.err.println("inside get bank branch  " + letoutIde); try {
	 * 
	 * Query query = session.createNativeQuery(
	 * "select let_out_name from let_out where let_out_id = :letoutId");
	 * query.setParameter("letoutId", letoutIde); letoutInspDetails = query.list();
	 * Det = letoutInspDetails.get(0); } catch (Exception e) {
	 * logger.debug("Inside getCashMdTenancyDetails catch statement" +
	 * e.getMessage()); } return Det; }
	 */

	@Override
	public Letout getListUsingLetoutId(String letoutId) {

		Session session = sessionFactory.getCurrentSession();
		int letoutIde = Integer.valueOf(letoutId);
		Letout Det = null;
		List<Letout> letoutInspDetails = null;
		System.err.println("inside dao modify  " + letoutIde);

		Query query = session.createQuery("from Letout where let_out_id=:letoutIde");
		//

		try {
			System.out.println("DB");
			System.out.println("Det modify " + Det);
			query.setParameter("letoutIde", letoutIde);
			letoutInspDetails = query.list();
			Det = letoutInspDetails.get(0);

		} catch (HibernateException hibernateException) {
			logger.info("Exception in getSuitCase Object  SuitDAOImpl " + hibernateException.getMessage());
		}
		return Det;

	}

	;

	@Override
	public List<Inspection_Report> getInspLoadListData(String currentUsername) {
		Session session = sessionFactory.getCurrentSession();
		List<Inspection_Report> inspList = null;
		// System.out.println(" id in dao" + currentUsername);

		Query query = session.createQuery("from Inspection_Report where updateBy=:currentUsername and status=:status");

		// Query query = session.createQuery("from Inspection_Report where
		// updateBy=:adminId and isFormSubmitted=:is_form_submitted");

		try {
			query.setParameter("currentUsername", currentUsername);
			query.setParameter("status", "RG");
			// query.setParameter("is_form_submitted", false);
			inspList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspLoadList inspectionDAOImpl " + hibernateException.getMessage());
		}
		return inspList;

	}

	public Long savePersonDet(InspectionRptPersonAtSite personDet) {
		Long rows = null;
		Session session = sessionFactory.getCurrentSession();

		logger.debug("In create PersonFoundAtSite persist" + personDet.toString());

		rows = (Long) session.save(personDet);

		System.err.println("rows    " + rows);

		return rows;
	}

	@Override
	public List<Object[]> getListOfPersons(int personIdNo) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> personDetails = null;
		System.err.println("inside get bank branch  " + personIdNo);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery(
					"SELECT person_at_site, person_desg_lgl_status, person_contact_no, person_id_card,location,remark,person_at_site_id  "
							+ " FROM inspection_person_found_at_site "
							+ "WHERE inspection_rpt_id = :personIdNo AND is_deleted = false")
					.setParameter("personIdNo", personIdNo);

			// query.setParameter("bankNameNew",bankNameNewid);
			personDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return personDetails;
	}

	public Long saveEncrDet(InspectionRptEncroachment encrObj) {
		Long rows = null;
		Session session = sessionFactory.getCurrentSession();

		logger.debug("In createBreachReportVerificationTemp persist" + encrObj.toString());

		rows = (Long) session.save(encrObj);

		System.err.println("rows    " + rows);

		return rows;
	}

	@Override
	public List<Object[]> getListOfEncroachment(int encrIdNo) {
		logger.info("dao-Inside getListOfEncroachment");
		Session session = sessionFactory.getCurrentSession();
		List<Object[]> encrDetails = null;
		try {
			Query query = session.createSQLQuery("SELECT en_type_id, encroachment_details, area, enchroachment_date, "
					+ "detection_date, removal_date, remarks,location_ench, insp_encroachment_id,doc_link_encr "
					+ "FROM inspection_encroachment " + "WHERE inspection_rpt_id = :encrIdNo AND is_deleted = false")
					.setParameter("encrIdNo", encrIdNo);

			encrDetails = query.list();
		} catch (Exception e) {
			logger.error("Error in getListOfEncroachment: " + e.getMessage(), e);
		}
		return encrDetails;
	}

	@Override
	public List<Object[]> getListOfMortages(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> mortDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery(
					"select mortgagor,mortgagee,tenure,area,amount,location_mort,remarkmort,insp_mrtg_perm_id,doc_link from inspection_mortage_permission where is_deleted = false AND inspection_rpt_id="
							+ i);

			// query.setParameter("bankNameNew",bankNameNewid);
			mortDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return mortDetails;
	}

	@Override
	public List<Object[]> getListOfAssgn(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> assgnDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery(
					"select extent,assignee_name,area,location,actual_user,assignment_date,detection_date,remarks,inspection_assignment_id,doc_link from inspection_assignment  where is_deleted = false AND inspection_rpt_id="
							+ i);

			// query.setParameter("bankNameNew",bankNameNewid);
			assgnDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return assgnDetails;
	}

	@Override
	public List<Object[]> getListOfCOU(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> couDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery(
					"select extent,present_use,existing_use_area,sanctioned_use,user_name,detection_date,remarks,location_cou,inspection_change_id,doc_link from inspection_change_of_use where is_deleted = false AND inspection_rpt_id="
							+ i);

			// query.setParameter("bankNameNew",bankNameNewid);
			couDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return couDetails;
	}

	@Override
	public List<Object[]> getListOfAcUnit(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> acUnitDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery(
					"select area,location,projection_height,detection_date,remarks,inspection_ac_unit_id,doc_link from inspection_projection_ac_units where is_deleted = false AND inspection_rpt_id="
							+ i);

			// query.setParameter("bankNameNew",bankNameNewid);
			acUnitDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return acUnitDetails;
	}

	@Override
	public List<Object[]> getListOfmobileTower(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> mobTowerDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery(
					"select installation_name,occupant_name,rate,agreement_date,agreement_amount,refund_nonrefund,detection_date,remarks,location_mobt,inspection_mobile_tower_id,doc_link from inspection_mobile_tower where is_deleted = false AND inspection_rpt_id="
							+ i);

			// query.setParameter("bankNameNew",bankNameNewid);
			mobTowerDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return mobTowerDetails;
	}

	;

	@Override
	public List<Object[]> getListOfunauthConstr(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> unauthConstrDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery(
					"select constr_type_id,area,detection_date,location_unauth,remarks,inspection_constr_id,doc_link from inspection_construction where is_deleted = false AND inspection_rpt_id="
							+ i);

			// query.setParameter("bankNameNew",bankNameNewid);
			unauthConstrDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return unauthConstrDetails;
	}

	@Override
	public List<Object[]> getListOfunauthRep(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> unauthRepDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery(
					"select repair_type_id,area,detection_date,location_repair,remarks,inspection_repairs_id,doc_link from inspection_unauthorized_repairs where is_deleted = false AND inspection_rpt_id="
							+ i);

			// query.setParameter("bankNameNew",bankNameNewid);
			unauthRepDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return unauthRepDetails;
	}

	@Override
	public List<Object[]> getListOfSubletInsp(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> subletDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery(
					"select extent,actual_occupant,area,location,actual_user,contact_no,email,detection_date,remarks,extension_number,landline_number,inspection_sublet_id,doc_link from inspection_sublet where is_deleted = false AND inspection_rpt_id="
							+ i);

			// query.setParameter("bankNameNew",bankNameNewid);
			subletDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return subletDetails;
	}

	@Override
	public List<Object[]> getListOfdocsList(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> docDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery(
					"select  ids.doc_type,ids.doc_name,ids.doc_link,ids.inspection_rpt_id,inspection_doc_id from inspection_docs ids\r\n"
							+ "where ids.is_deleted = false AND ids.inspection_rpt_id=" + i);

			// query.setParameter("bankNameNew",bankNameNewid);
			docDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return docDetails;
	}

	@Override
	public List<Object[]> getListOfrmk(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<Object[]> rmkDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery("select remark from inspection_rmk where inspection_rpt_id=" + i);

			// query.setParameter("bankNameNew",bankNameNewid);
			rmkDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return rmkDetails;
	}

	public Long insertInspDocument(InspectionReport_docs docs1) {
		Long rows = null;
		Session session = sessionFactory.getCurrentSession();

		logger.debug("In createBreachReportVerificationTemp persist" + docs1.toString());

		rows = (Long) session.save(docs1);

		System.err.println("rows    " + rows);

		return rows;
	}

	@Override
	public int updateIsTab3Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 2Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab3Submitted =:is_tab3_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab3_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsTab4Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 4Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab4Submitted =:is_tab4_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab4_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsTab5Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 5 Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab5Submitted =:is_tab5_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab5_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsTab6Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 6 Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab2Submitted =:is_tab6_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab6_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsTab7Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 2Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab7Submitted =:is_tab7_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab7_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsTab8Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 8Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab8Submitted =:is_tab8_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab8_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsTab9Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 9Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab9Submitted =:is_tab9_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab9_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsTab10Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 10 Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab10Submitted =:is_tab10_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab10_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsTab11Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 11Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab11Submitted =:is_tab11_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab11_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsTab12Submitted(Long inspId) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 12 Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isTab12Submitted =:is_tab12_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspId);
		qry.setParameter("is_tab12_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	@Override
	public int updateIsFinalTabSubmitted(Long inspRpt_Id) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 12 Temp");

		Query qry = session.createQuery(
				"update Inspection_Report set isFormSubmitted =:is_final_sub where inspection_Rpt_Id =:inspId");
		qry.setParameter("inspId", inspRpt_Id);
		qry.setParameter("is_final_sub", true);

		try {
			returnResult = qry.executeUpdate();

		} catch (Exception e) {
			logger.debug("Exception in deleteInspObservationTempDAOImpl " + e.getMessage());
		}
		return returnResult;
	}

	public boolean deletePersonDoc(Long perId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deletePersonDoc");

		try {
			Query query = session.createQuery(
					"update InspectionRptPersonAtSite set isDeleted = :isDeleted where personAtSiteId = :personId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("personId", perId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	public boolean deleteEncroachmentDet(Long encroachId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deleteEncroachment" + encroachId);

		try {
			Query query = session.createQuery(
					"update InspectionRptEncroachment set isDeleted = :isDeleted where inspRptEncroachmentId = :encroachId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("encroachId", encroachId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	public boolean deleteMortagesDet(Long mortagesId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deletemortagesId" + mortagesId);

		try {
			Query query = session.createQuery(
					"update InspectionRptMortagePermission set isDeleted = :isDeleted where inspRptMtrgPermissionId = :mortagesId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("mortagesId", mortagesId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	public boolean deleteUnauthDet(Long unAuthorisedId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deletemortagesId" + unAuthorisedId);

		try {
			Query query = session.createQuery(
					"update InspectionRptAssignment set isDeleted = :isDeleted where inspRptAssignmentId = :unAuthorisedId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("unAuthorisedId", unAuthorisedId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	public boolean deleteCouDet(Long couId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deletecouId" + couId);

		try {
			Query query = session.createQuery(
					"update InspectionRptChangeOfUse set isDeleted = :isDeleted where inspRptChangeOfUseId = :couId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("couId", couId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	public boolean deleteAcUnitDet(Long acUnitId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deletecouId" + acUnitId);

		try {
			Query query = session.createQuery(
					"update InspectionRptACUnits set isDeleted = :isDeleted where inspRptACUnitId = :acUnitId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("acUnitId", acUnitId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	public boolean deleteMobTowerDet(Long mobTowerId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deletecouId" + mobTowerId);

		try {
			Query query = session.createQuery(
					"update InspectionRptMobileTower set isDeleted = :isDeleted where inspRptMobTowerId = :mobTowerId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("mobTowerId", mobTowerId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	public boolean deleteUnauthConstrDet(Long unconstrId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deletecouId" + unconstrId);

		try {
			Query query = session.createQuery(
					"update InspectionRptConstruction set isDeleted = :isDeleted where inspRptConstrId = :unconstrId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("unconstrId", unconstrId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	public boolean deleteUnauthRepDet(Long unRepId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deletecouId" + unRepId);

		try {
			Query query = session
					.createQuery("update InspRepairs set isDeleted = :isDeleted where insprepairsid = :unRepId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("unRepId", unRepId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	public boolean deleteSubletDet(Long subletId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deleteSubletId" + subletId);

		try {
			Query query = session.createQuery(
					"update InspectionRptSublet set isDeleted = :isDeleted where inspRptSubletId = :subletId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("subletId", subletId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	public boolean deleteDocumentDet(Long documentId) {
		Session session = sessionFactory.getCurrentSession();
		boolean response = false; // Assuming 'Response' is the correct class name

		logger.debug("In deletedocumentIdId" + documentId);

		try {
			Query query = session.createQuery(
					"update InspectionReport_docs set isDeleted = :isDeleted where inspRptDocId = :documentId");

			logger.debug("deletePersonDoc query " + query.toString());

			query.setParameter("documentId", documentId);
			query.setParameter("isDeleted", true);

			int rowsUpdated = query.executeUpdate();

			if (rowsUpdated > 0) {
				response = true;
			} else {
				response = false;
			}
		} catch (Exception e) {
			logger.debug("Exception in deletePersonDoc: " + e.getMessage());
			// response = new Response(false, "INTERNAL_ERROR");
		}

		return response;
	}

	@Override
	public List<String> getListOfremark(int i) {
		logger.info("dao-Inside getCashMdTenancyDetails ");
		Session session = sessionFactory.getCurrentSession();
		// int ifscId=Integer.valueOf(bankNameNewid);
		List<String> rmkDetails = null;
		System.err.println("inside get bank branch  " + i);
		try {

			// Query query = session.createQuery("from CashIfscCode where
			// bank_name=:bankNameNew");
			Query query = session.createSQLQuery("select remark from inspection_rmk where inspection_rpt_id=" + i);

			// query.setParameter("bankNameNew",bankNameNewid);
			rmkDetails = query.list();
		} catch (Exception e) {
			logger.debug("Inside getPersonDetails catch statement" + e.getMessage());

		}
		return rmkDetails;
	}

	@Override
	public int updateAdminIdInspectionReport(Integer forwardId, Long inspRpt_Id) {
		int returnResult = 0;
		Session session = sessionFactory.getCurrentSession();
		logger.debug("In update tab 12 Temp");

		try {
			Query qry = session.createSQLQuery(
					"UPDATE inspection_rpt SET admin_id = :forwardId WHERE inspection_rpt_id = :inspRpt_Id");
			qry.setParameter("forwardId", forwardId);
			qry.setParameter("inspRpt_Id", inspRpt_Id);

			returnResult = qry.executeUpdate();
		} catch (Exception e) {
			logger.error("Exception in updateAdminIdInspectionReport: " + e.getMessage());
		}

		return returnResult;
	}

	@Override
	public List<InspectionReport_docs> getInspDocList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionReport_docs> docList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspectionReport_docs where inspReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			docList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return docList;

	}

	@Override
	public List<InspectionRptPersonAtSite> getInspPersonList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptPersonAtSite> personList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspectionRptPersonAtSite where inspectionReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			personList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return personList;

	}

	@Override
	public List<InspectionRptSublet> getInspSubletList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptSublet> subletList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspectionRptSublet where inspectionReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			subletList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return subletList;

	}

	@Override
	public List<InspectionRptAssignment> getInspAssgnList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptAssignment> assgnList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspectionRptAssignment where inspectionReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			assgnList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return assgnList;

	}

	@Override
	public List<InspectionRptChangeOfUse> getInspCOUList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptChangeOfUse> couList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspectionRptChangeOfUse where inspectionReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			couList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return couList;

	}

	@Override
	public List<InspectionRptMobileTower> getInspMobTowerList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptMobileTower> mobTowerList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspectionRptMobileTower where inspectionReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			mobTowerList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return mobTowerList;

	}

	@Override
	public List<InspectionRptACUnits> getInspAcUnitList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptACUnits> acUnitList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspectionRptACUnits where inspectionReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			acUnitList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return acUnitList;

	}

	@Override
	public List<InspectionRptEncroachment> getInspEncrList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptEncroachment> encrList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspectionRptEncroachment where inspectionReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			encrList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return encrList;

	}

	@Override
	public List<InspectionRptMortagePermission> getInspMortList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptMortagePermission> mortList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspectionRptMortagePermission where inspectionReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			mortList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return mortList;

	}

	@Override
	public List<InspectionRptConstruction> getInspConstrList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspectionRptConstruction> constrList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspectionRptConstruction where inspectionReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			constrList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return constrList;

	}

	@Override
	public List<InspRepairs> getInspRepList(Long inspRpt_Id) {
		Session session = sessionFactory.getCurrentSession();
		List<InspRepairs> repairsList = null;
		// System.out.println(" id in dao" + inspRpt_Id);
		Query query = session.createQuery(
				"from  InspRepairs where inspectionReport.inspection_Rpt_Id = :inspRpt_Id and isDeleted=:deleted");

		try {
			query.setParameter("inspRpt_Id", inspRpt_Id);
			query.setParameter("deleted", false);
			repairsList = query.list();
		} catch (HibernateException hibernateException) {
			logger.info("Exception in getinspectionReportDocsTempObjList inspectionDAOImpl "
					+ hibernateException.getMessage());
		}
		return repairsList;

	}
	
	/*
	 * @Override public int getPlotIdLatestInspec(Long inspIdNew ) { Session
	 * session= sessionFactory.getCurrentSession(); int plotIdLatestInspec =0;
	 * 
	 * Query query=session.
	 * createQuery(" Select plotId from Inspection_Report where inspection_Rpt_Id =:inspIdNew and isDeleted =:deleted "
	 * ); query.setParameter("inspIdNew", inspIdNew); query.setParameter("deleted",
	 * false); }
	 */
	
	@Override
	public int getPlotIdLatestInspec(Long inspIdNew) {
	    int plotId = 0;
	    String hql = "Select plotId from Inspection_Report where inspection_Rpt_Id =:inspIdNew";
	    try (Session session = sessionFactory.openSession()) {
	        Query<Integer> query = session.createQuery(hql, Integer.class);
	        query.setParameter("inspIdNew", inspIdNew);
	     
	        plotId = query.uniqueResult();
	    } catch (Exception e) {
	        e.printStackTrace();
	        // Optionally, log the exception or rethrow it
	    }
	    return plotId;
	}
	
	@Override
	public Long getLatestInspectionIDOnPlot(int plotIdLatestInspec) {
		Long inspectionId =null;
		String hql="Select inspection_Rpt_Id from Inspection_Report where plotId =:plotIdLatestInspec order by updateTimestamp desc";
		try (Session session = sessionFactory.openSession()){
			
			Query<Long> query =session.createQuery(hql,Long.class);
			query.setParameter("plotIdLatestInspec", plotIdLatestInspec);
			query.setFirstResult(1); // Skip the first result (latest inspection)
	        query.setMaxResults(1);
			
			inspectionId=query.uniqueResult();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return inspectionId;
	}

	@Override
	public Long createInspectionReport(com.example.demo.dao.Inspection_Report inspectionReport) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspectionRemark(
			com.example.demo.dao.InspectionRptRemarks inspectionRptRemarks) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspRptDocs(
			List<com.example.demo.dao.InspectionReport_docs> inspReportDocList) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspOtherRptDocs(List<OtherInspectionReportDocs> inspReportDocList) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Inspection_Report getInspectionReport(Long inspRpt_Id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response updateInspectionReport(
			com.example.demo.dao.Inspection_Report inspectionReport) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Inspection_Report getInspectionReportSubTable(Long inspRpt_Id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertInspSublet(com.example.demo.dao.InspectionRptSublet inspsubletObj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertInspAssignment(com.example.demo.dao.InspectionRptAssignment inspassgnObj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertInspChangeOfUse(com.example.demo.dao.InspectionRptChangeOfUse inspsubtableObj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertInspACUnits(com.example.demo.dao.InspectionRptACUnits inspRptACUnits) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertInspMobTower(com.example.demo.dao.InspectionRptMobileTower inspRptMobileTowerData) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertInspEncroachment(com.example.demo.dao.InspectionRptEncroachment inspRptEncrment) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertInspConstruction(com.example.demo.dao.InspectionRptConstruction inspRptConstr) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertInspMortage(com.example.demo.dao.InspectionRptMortagePermission inspRptMortage) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspRptSubtableDocs(List<Object> docList) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionRptSublet getSubletObjectById(Long valueId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionRptAssignment getAssignmentObjectById(Long valueId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionRptChangeOfUse getCOUObjectById(Long valueId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionRptACUnits getACUObjectById(Long valueId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionRptMobileTower getMobileTowerObjectById(Long valueId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionRptEncroachment getEncroachmentObjectById(Long valueId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionRptConstruction getConstructionObjectById(Long valueId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionRptMortagePermission getMortageObjectById(Long valueId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionRptPersonAtSite getPersonInfo(Long personId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response updatePersonInfo(com.example.demo.dao.InspectionRptPersonAtSite object) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspPersonInfo(
			com.example.demo.dao.InspectionRptPersonAtSite inspObject) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspectionRemarkTemp(InspectionRptRemarksTemp inspectionRptRemarks) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspPersonInfo(InspectionRptPersonAtSiteTemp inspObject) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspPersonInfoTemp(InspectionRptPersonAtSiteTemp inspObject) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Inspection_ReportTemp getInspectionReportSubTableTemp(Long inspRpt_Id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int createInspectionReportDataEntry(
			com.example.demo.dao.InspectionReportTempDataEntry inspectionReportTempDataEntry) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public com.example.demo.dao.InspectionReportTempDataEntry getMbPTInspectionReportObj(int inspectionRptId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response updateInspectionReport(
			com.example.demo.dao.InspectionReportTempDataEntry inspectionReportTempDataEntry) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspectionDocs(
			List<com.example.demo.dao.InspectionReportdocsTemp> inspectionDocList) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int createInspectionObservationDataEntry(
			com.example.demo.dao.InspectionptObservationTemp inspectionObservationsAsPerMbPTFormatTemp) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public com.example.demo.dao.InspectionReportTempDataEntry getInspectionReportDataEntryObs(int inspectionRptId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response updateInspReportForMbPTFormatTemp(
			com.example.demo.dao.InspectionReportTempDataEntry inspectionReportTempDataEntry) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response updateInspectionDocs(
			List<com.example.demo.dao.InspectionReportdocsTemp> inspectionDocList) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspectionUnlawfulList(InpsectionUnlawfulSubletting observationObject) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int createOtherInspectionReport(com.example.demo.dao.InspectionReportNew otherinspectionreport) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public com.example.demo.dao.Response createOtherInspectionReportDoc(
			List<OtherInspectionReportDocs> otherInspectionReportDocsList) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response createInspPersonInfoOther(OtherInspectionRptPersonFoundAtSite inspObject) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionReportNew getOtherInspectionReportObj(int otherInspectionRptId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AdminUser getAdminById(int adminId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionReportNew getInspectionReportOtherSubTable(int inspRpt_Id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionReportNew getOtherInspectionReport(int inspRpt_Id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Response updateOtherInspectionReport(
			com.example.demo.dao.InspectionReportNew inspectionReport) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertUnRepairs(com.example.demo.dao.InspRepairs inspRptUnRepair) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertNonSubmission(com.example.demo.dao.InspectionRptNonSubmission inspRptnonsubmission) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspectionRptNonSubmission getNonSubmissionObjectById(Long valueOf) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.InspRepairs getUnRepairObjectById(Long valueOf) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Inspection_Report getInspLoadData(String adminId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public com.example.demo.dao.Inspection_Report getInspectionReportDet(Long inspRpt_Id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Letout getListUsingLetoutId(String letoutId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long savePersonDet(com.example.demo.dao.InspectionRptPersonAtSite personDet) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long saveEncrDet(com.example.demo.dao.InspectionRptEncroachment encrObj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long insertInspDocument(com.example.demo.dao.InspectionReport_docs docs1) {
		// TODO Auto-generated method stub
		return null;
	}

	
}