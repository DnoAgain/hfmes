package com.proiot.mes.util;

public class WorkEnter {
      String sn;
      String stationCode;
      String processCode;
      String enterTime;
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
	public String getEnterTime() {
		return enterTime;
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
	public void setEnterTime(String enterTime) {
		this.enterTime = enterTime;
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
