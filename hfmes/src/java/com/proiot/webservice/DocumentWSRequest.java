package com.proiot.webservice;

public class DocumentWSRequest {
	String site;
	String keyValue;
	RequestList requestList[];
	public String getSite() {
		return site;
	}
	public void setSite(String site) {
		this.site = site;
	}
	public String getKeyValue() {
		return keyValue;
	}
	public void setKeyValue(String keyValue) {
		this.keyValue = keyValue;
	}
	public RequestList[] getRequestList() {
		return requestList;
	}
	public void setRequestList(RequestList[] requestList) {
		this.requestList = requestList;
	}
	

}
