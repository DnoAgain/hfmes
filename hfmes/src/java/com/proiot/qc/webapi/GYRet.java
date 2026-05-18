package com.proiot.qc.webapi;

import java.util.Date;

public class GYRet {
    int result;
    String message;
    String stationCode;
    String productId;
    String productType;
    Date beginTime;
    Date endTime;
    int testResult;
    RecordDetail[] recordDetails;
	public int getResult() {
		return result;
	}
	public void setResult(int result) {
		this.result = result;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getStationCode() {
		return stationCode;
	}
	public void setStationCode(String stationCode) {
		this.stationCode = stationCode;
	}
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getProductType() {
		return productType;
	}
	public void setProductType(String productType) {
		this.productType = productType;
	}
	public Date getBeginTime() {
		return beginTime;
	}
	public void setBeginTime(Date beginTime) {
		this.beginTime = beginTime;
	}
	public Date getEndTime() {
		return endTime;
	}
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}
	public int getTestResult() {
		return testResult;
	}
	public void setTestResult(int testResult) {
		this.testResult = testResult;
	}
	public RecordDetail[] getRecordDetails() {
		return recordDetails;
	}
	public void setRecordDetails(RecordDetail[] recordDetails) {
		this.recordDetails = recordDetails;
	}
}
