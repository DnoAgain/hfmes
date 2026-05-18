package com.proiot.mes.megure;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ProductInfo {
	//@JSONField(name="F_CustomerName")
	@JsonProperty("F_CustomerName")
	String customerName;
	//@JSONField(name="F_Circuitbreakertime")
	@JsonProperty("F_Circuitbreakertime")
	long completeTime=0L;
	//@JSONField(name="F_MakinglineItem")
	@JsonProperty("F_MakinglineItem")
	String productline;
	//@JSONField(name="F_Contractino")
	@JsonProperty("F_Contractino")
	String contactNo;
	//@JSONField(name="F_Promodel")
	@JsonProperty("F_Promodel")
	String promodel;
	//@JSONField(name="F_Proname")
	@JsonProperty("F_Proname")
	String proname;
	//@JSONField(name="F_Platnumber")
	@JsonProperty("F_Platnumber")
	float qty;
	//@JSONField(name="F_ProSpecs")
	@JsonProperty("F_ProSpecs")
	String combineType;
	
	
	@JsonProperty("F_MJContainerNumber")
	String groupNo;
	
	//@JSONField(name="BOMContainerNumberList")
	@JsonProperty("BOMContainerNumberList")
	BomContainer[] bomContainerList;
	
	public BomContainer[] getBomContainerList() {
		return bomContainerList;
	}
	public void setBomContainerList(BomContainer[] bomContainerList) {
		this.bomContainerList = bomContainerList;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public long getCompleteTime() {
		return completeTime;
	}
	public void setCompleteTime(long completeTime) {
		this.completeTime = completeTime;
	}
	public String getProductline() {
		return productline;
	}
	public void setProductline(String productline) {
		this.productline = productline;
	}
	public String getContactNo() {
		return contactNo;
	}
	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}
	public String getPromodel() {
		return promodel;
	}
	public void setPromodel(String promodel) {
		this.promodel = promodel;
	}
	public String getProname() {
		return proname;
	}
	public void setProname(String proname) {
		this.proname = proname;
	}
	public float getQty() {
		return qty;
	}
	public void setQty(float platnumber) {
		this.qty= platnumber;
	}
	public String getCombineType() {
		return combineType;
	}
	public void setCombineType(String combineType) {
		this.combineType = combineType;
	}
	public String getGroupNo() {
		return groupNo;
	}
	public void setGroupNo(String groupNo) {
		this.groupNo = groupNo;
	}

}
