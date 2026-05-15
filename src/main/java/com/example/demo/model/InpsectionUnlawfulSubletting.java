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


@Entity
@Table(name = "inspection_unlawful")
public class InpsectionUnlawfulSubletting {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "inspection_unlawful_id", columnDefinition = "serial")
	private int inspectionUnlawfulSublettingId;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "inspection_rpt_id")
	private InspectionReportTempDataEntry inspectionRptId;
	
	@Column(name = "name_occupant")
	private String nameOccupant;
	
	@Column(name = "area_assigned")
	private String areaAssigned;
	
	@Column(name = "location_floor_room_shop_no")
	private String locationFloorRoomShopNo;
	
	@Column(name = "actual_use")
	private String actualUse;
	
	@Column(name = "remark")
	private String remark;
	
	@Column(name = "update_timestamp")
	private Timestamp updateTimestamp;

	@Column(name = "row_update_by")
	private String rowUpdateBy;

	@Override
	public String toString() {
		return "InpsectionUnlawfulSubletting [inspectionUnlawfulSublettingId=" + inspectionUnlawfulSublettingId
				+ ", inspectionRptId=" + inspectionRptId + ", nameOccupant=" + nameOccupant + ", areaAssigned="
				+ areaAssigned + ", locationFloorRoomShopNo=" + locationFloorRoomShopNo + ", actualUse=" + actualUse
				+ ", remark=" + remark + ", updateTimestamp=" + updateTimestamp + ", rowUpdateBy=" + rowUpdateBy + "]";
	}

	public int getInspectionUnlawfulSublettingId() {
		return inspectionUnlawfulSublettingId;
	}

	public void setInspectionUnlawfulSublettingId(int inspectionUnlawfulSublettingId) {
		this.inspectionUnlawfulSublettingId = inspectionUnlawfulSublettingId;
	}

	public InspectionReportTempDataEntry getInspectionRptId() {
		return inspectionRptId;
	}

	public void setInspectionRptId(InspectionReportTempDataEntry inspectionRptId) {
		this.inspectionRptId = inspectionRptId;
	}

	public String getNameOccupant() {
		return nameOccupant;
	}

	public void setNameOccupant(String nameOccupant) {
		this.nameOccupant = nameOccupant;
	}

	public String getAreaAssigned() {
		return areaAssigned;
	}

	public void setAreaAssigned(String areaAssigned) {
		this.areaAssigned = areaAssigned;
	}

	public String getLocationFloorRoomShopNo() {
		return locationFloorRoomShopNo;
	}

	public void setLocationFloorRoomShopNo(String locationFloorRoomShopNo) {
		this.locationFloorRoomShopNo = locationFloorRoomShopNo;
	}

	public String getActualUse() {
		return actualUse;
	}

	public void setActualUse(String actualUse) {
		this.actualUse = actualUse;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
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
