package com.proiot.process.domain;

import java.util.Date;

import com.proiot.frame.domain.BaseObject;

public class OfflineProduct extends BaseObject{
	private String planCode;
	private String breakerNameCn;
	private String orderNo;
	private String customerNameCn;
	private String productType;
	private String frameModel;
	private int productPlanDetailId;
	private boolean breakinResult;
	private boolean withstandvoltageResult;
	private boolean charactersResult;
	private boolean finalTestResult;
	
	private Date completeDatetime;

	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	public String getBreakerNameCn() {
		return breakerNameCn;
	}

	public void setBreakerNameCn(String breakerNameCn) {
		this.breakerNameCn = breakerNameCn;
	}

	public String getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public String getCustomerNameCn() {
		return customerNameCn;
	}

	public void setCustomerNameCn(String customerNameCn) {
		this.customerNameCn = customerNameCn;
	}

	public String getProductType() {
		return productType;
	}

	public void setProductType(String productType) {
		this.productType = productType;
	}

	public String getFrameModel() {
		return frameModel;
	}

	public void setFrameModel(String frameModel) {
		this.frameModel = frameModel;
	}

	public int getProductPlanDetailId() {
		return productPlanDetailId;
	}

	public void setProductPlanDetailId(int productPlanDetailId) {
		this.productPlanDetailId = productPlanDetailId;
	}

	public boolean isBreakinResult() {
		return breakinResult;
	}

	public void setBreakinResult(boolean breakinResult) {
		this.breakinResult = breakinResult;
	}

	public boolean isWithstandvoltageResult() {
		return withstandvoltageResult;
	}

	public void setWithstandvoltageResult(boolean withstandvoltageResult) {
		this.withstandvoltageResult = withstandvoltageResult;
	}

	public boolean isCharactersResult() {
		return charactersResult;
	}

	public void setCharactersResult(boolean charactersResult) {
		this.charactersResult = charactersResult;
	}

	public boolean isFinalTestResult() {
		return finalTestResult;
	}

	public void setFinalTestResult(boolean finalTestResult) {
		this.finalTestResult = finalTestResult;
	}

	public Date getCompleteDatetime() {
		return completeDatetime;
	}

	public void setCompleteDatetime(Date completeDatetime) {
		this.completeDatetime = completeDatetime;
	}
	public String toString(){
		return "";
	}

}
