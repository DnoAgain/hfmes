package com.proiot.mes.util;

public class WorkAction {
      String sn;
      String stationCode;
      String processCode;
      String actionTime;
      String operator;
      int actionType ;/**1-enter,2-exit*/
      int id;
	public String getSn() {
		return sn;
	}
	public String getStationCode() {
		return stationCode;
	}
	public String getProcessCode() {
		return processCode;
	}
	public String getActionTime() {
		return actionTime;
	}
	public String getOperator() {
		return operator;
	}
	public void setSn(String sn) {
		this.sn = sn;
	}
	public void setStationCode(String stationCode) {
		this.stationCode = stationCode;
	}
	public void setProcessCode(String processCode) {
		this.processCode = processCode;
	}
	public void setActionTime(String actionTime) {
		this.actionTime = actionTime;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getActionType() {
		return actionType;
	}
	public void setActionType(int actionType) {
		this.actionType = actionType;
	}
}
