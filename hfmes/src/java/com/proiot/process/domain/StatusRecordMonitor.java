package com.proiot.process.domain;

public class StatusRecordMonitor {
   String deviceCode;
   double digitalValue;
   String parameterCode;
   String status;
public String getDeviceCode() {
	return deviceCode;
}
public void setDeviceCode(String deviceCode) {
	this.deviceCode = deviceCode;
}
public double getDigitalValue() {
	return digitalValue;
}
public void setDigitalValue(double digitalValue) {
	this.digitalValue = digitalValue;
}
public String getParameterCode() {
	return parameterCode;
}
public void setParameterCode(String parameterCode) {
	this.parameterCode = parameterCode;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
}
