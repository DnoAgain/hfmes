package com.proiot.process.domain;

import com.proiot.frame.domain.BaseObject;

public class PartsTraceDetail {
   private String productSerialCode;
   private String partSerialCode;
   private String planCode;
   private String productTypeCode;
   private String productTypeNameCn;
   private String assemblerCode;
   private String workstationCode;
   private String startTime;
   private String partNameCn;
   private String partTypeCode;
   
   private String providerNameCn;
   
   private String contactNo;
   private String customerNameCn;
public String getProductSerialCode() {
	return productSerialCode;
}
public void setProductSerialCode(String productSerialCode) {
	this.productSerialCode = productSerialCode;
}
public String getPartSerialCode() {
	return partSerialCode;
}
public void setPartSerialCode(String partSerialCode) {
	this.partSerialCode = partSerialCode;
}
public String getPlanCode() {
	return planCode;
}
public void setPlanCode(String planCode) {
	this.planCode = planCode;
}
public String getProductTypeCode() {
	return productTypeCode;
}
public void setProductTypeCode(String productTypeCode) {
	this.productTypeCode = productTypeCode;
}
public String getProductTypeNameCn() {
	return productTypeNameCn;
}
public void setProductTypeCn(String productTypeNameCn) {
	this.productTypeNameCn = productTypeNameCn;
}
public String getAssemblerCode() {
	return assemblerCode;
}
public void setAssemblerCode(String assemblerCode) {
	this.assemblerCode = assemblerCode;
}
public String getWorkstationCode() {
	return workstationCode;
}
public void setWorkstationCode(String workstationCode) {
	this.workstationCode = workstationCode;
}
public String getStartTime() {
	return startTime;
}
public void setStartTime(String startTime) {
	this.startTime = startTime;
}
public String getPartNameCn() {
	return partNameCn;
}
public void setPartNameCn(String partNameCn) {
	this.partNameCn = partNameCn;
}
public String getPartTypeCode() {
	return partTypeCode;
}
public void setPartTypeCode(String partTypeCode) {
	this.partTypeCode = partTypeCode;
}
public String getContactNo() {
	return contactNo;
}
public void setContactNo(String contactNo) {
	this.contactNo = contactNo;
}
public String getCustomerNameCn() {
	return customerNameCn;
}
public void setCustomerNameCn(String customerNameCn) {
	this.customerNameCn = customerNameCn;
}
public String getProviderNameCn() {
	return providerNameCn;
}
public void setProviderNameCn(String providerNameCn) {
	this.providerNameCn = providerNameCn;
}
public String toString(){
	return "partSerialno:"+partSerialCode +",productSerial:"+productSerialCode +",productTypeCode:"+this.getProductTypeCode() +",breakerNameCn:"+this.getProductTypeNameCn() + ",partType:"+this.getPartTypeCode() + ",partnameCn"+this.getPartNameCn() + ",wkstation:"+this.getWorkstationCode()+",assem:"+this.getAssemblerCode()+",starttime:"+this.getStartTime();
}
}
