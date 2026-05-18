package com.proiot.qc.domain;

import java.util.ArrayList;
import java.util.List;

public class AirboxQcToEip {
	String testType;
	public String getTestType() {
		return testType;
	}
	public void setTestType(String testType) {
		this.testType = testType;
	}
	String sn;
	String wbs;
	List <QcEipItemDetail> qcRecordItems;
	public List<QcEipItemDetail> getQcRecordItems() {
		return qcRecordItems;
	}
	public void setQcRecordItems(List<QcEipItemDetail> qcRecordItems) {
		this.qcRecordItems = qcRecordItems;
	}
	public String getSn() {
		return sn;
	}
	public void setSn(String sn) {
		this.sn = sn;
	}
	public String getWbs() {
		return wbs;
	}
	public void setWbs(String wbs) {
		this.wbs = wbs;
	}
	

}
