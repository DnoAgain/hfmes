package com.proiot.mes.util;

public class QcRet {
	 private int code ;
	 private String testId;
	 private String finalResult;
	 public int getCode() {
		return code;
	}
	public void setCode(int code) {
		this.code = code;
	}
	public String getInfo() {
		return info;
	}
	public void setInfo(String info) {
		this.info = info;
	}
	public String getReturnStatus() {
		return returnStatus;
	}
	public void setReturnStatus(String returnStatus) {
		this.returnStatus = returnStatus;
	}
	private String info;
	 private String returnStatus;
	 
	 private QcStandard data=null;
	public QcStandard getData() {
		return data;
	}
	public void setData(QcStandard data) {
		this.data = data;
	}
	private QcDefectCodeItem[] qcDefectItems;
	public QcDefectCodeItem[] getQcDefectItems() {
		return qcDefectItems;
	}
	public void setQcDefectItems(QcDefectCodeItem[] qcDefectItems) {
		this.qcDefectItems = qcDefectItems;
	}
	public String getTestId() {
		return testId;
	}
	public void setTestId(String testId) {
		this.testId = testId;
	}
	public String getFinalResult() {
		return finalResult;
	}
	public void setFinalResult(String finalResult) {
		this.finalResult = finalResult;
	}
}
