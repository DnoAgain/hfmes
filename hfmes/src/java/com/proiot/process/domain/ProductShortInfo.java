package com.proiot.process.domain;

public class ProductShortInfo {
   private String planNo;
   private int planDetailId;
   private String customerName;
   private String orderNo;
   private String productCode;
   private String serialCode;
public int getPlanDetailId() {
	return planDetailId;
}
public void setPlanDetailId(int planDetailId) {
	this.planDetailId = planDetailId;
}
public String getPlanNo() {
	return planNo;
}
public void setPlanNo(String planNo) {
	this.planNo = planNo;
}
public String getCustomerName() {
	return customerName;
}
public void setCustomerName(String customerName) {
	this.customerName = customerName;
}
public String getOrderNo() {
	return orderNo;
}
public void setOrderNo(String orderNo) {
	this.orderNo = orderNo;
}
public String getProductCode() {
	return productCode;
}
public void setProductCode(String productCode) {
	this.productCode = productCode;
}
public String getSerialCode() {
	return serialCode;
}
public void setSerialCode(String serialCode) {
	this.serialCode = serialCode;
}
   
}
