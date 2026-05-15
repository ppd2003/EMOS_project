package com.example.demo.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "m_unauth_constr_type")
public class InspectionRptUnauthConstrType {

	@Id
	@Column(name = "unauth_constr_type_id")
	private String unauthConstrTypeId;
	
	@Column(name = "unauth_constr_type")
	private String unauthConstrType;
	
	@Column(name = "update_by")
	private String updateBy;

	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;
	
	@Column(name="survey_area")
	private BigDecimal surveyarea;
	
	@Column(name="survey_remarks")
	private String surveyremarks;
	
	@Column(name="breach_autho_unautho")
	private boolean breachauthounautho;
	
	

	public BigDecimal getSurveyarea() {
		return surveyarea;
	}

	public void setSurveyarea(BigDecimal surveyarea) {
		this.surveyarea = surveyarea;
	}

	public String getSurveyremarks() {
		return surveyremarks;
	}

	public void setSurveyremarks(String surveyremarks) {
		this.surveyremarks = surveyremarks;
	}

	public boolean isBreachauthounautho() {
		return breachauthounautho;
	}

	public void setBreachauthounautho(boolean breachauthounautho) {
		this.breachauthounautho = breachauthounautho;
	}

	public String getUnauthConstrTypeId() {
		return unauthConstrTypeId;
	}

	public void setUnauthConstrTypeId(String unauthConstrTypeId) {
		this.unauthConstrTypeId = unauthConstrTypeId;
	}

	public String getUnauthConstrType() {
		return unauthConstrType;
	}

	public void setUnauthConstrType(String unauthConstrType) {
		this.unauthConstrType = unauthConstrType;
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

	@Override
	public String toString() {
		return "InspectionRptUnauthConstrType [unauthConstrTypeId=" + unauthConstrTypeId + ", unauthConstrType="
				+ unauthConstrType + ", updateBy=" + updateBy + ", updateTimestamp=" + updateTimestamp + ", surveyarea="
				+ surveyarea + ", surveyremarks=" + surveyremarks + ", breachauthounautho=" + breachauthounautho + "]";
	}

	/*
	 * @Override public String toString() { return
	 * "InspectionRptUnauthConstrType [unauthConstrTypeId=" + unauthConstrTypeId +
	 * ", unauthConstrType=" + unauthConstrType + ", updateBy=" + updateBy +
	 * ", updateTimestamp=" + updateTimestamp + "]"; }
	 */
	
	
}
