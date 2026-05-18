package com.proiot.product.domain;

public class ToConfirm {
   private String secondCircuit;
   private short skipEnable;
   private short carLock;
   private short haveLock;
   private int   productDetailId;
   
public int getProductDetailId() {
	return productDetailId;
}
public void setProductDetailId(int productDetailId) {
	this.productDetailId = productDetailId;
}
public String getSecondCircuit() {
	return secondCircuit;
}
public void setSecondCircuit(String secondCircuit) {
	this.secondCircuit = secondCircuit;
}
public short getSkipEnable() {
	return skipEnable;
}
public void setSkipEnable(short skipEnable) {
	this.skipEnable = skipEnable;
}
public short getCarLock() {
	return carLock;
}
public void setCarLock(short carLock) {
	this.carLock = carLock;
}
public short getHaveLock() {
	return haveLock;
}
public void setHaveLock(short haveLock) {
	this.haveLock = haveLock;
}
   
}
