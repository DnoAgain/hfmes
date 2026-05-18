package com.proiot.mes.util;

public class WorkExit {
      String sn;
      String stationCode;
      String processCode;
      String exitTime;
      String operator;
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
	public String getExitTime() {
		return exitTime;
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
	public void setExitTime(String exitTime) {
		this.exitTime = exitTime;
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
}
