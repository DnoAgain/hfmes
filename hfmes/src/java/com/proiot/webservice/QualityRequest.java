package com.proiot.webservice;

public class QualityRequest {
	String site;
	String resource;
	String product;
	String sfc;
	String operation;
	Parameters parameters[];
	NcList ncList[];
	
	public void setNcList(NcList[] ncList) {
		this.ncList = ncList;
	}
	public String getSite() {
		return site;
	}
	public void setSite(String site) {
		this.site = site;
	}
	public String getResource() {
		return resource;
	}
	public void setResource(String resourse) {
		this.resource = resourse;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public String getSfc() {
		return sfc;
	}
	public void setSfc(String sfc) {
		this.sfc = sfc;
	}
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}
	public Parameters[] getParameters() {
		return parameters;
	}
	public void setParameters(Parameters[] parameters) {
		this.parameters = parameters;
	}
	public NcList[] getNcList() {
		return ncList;
	}

	
}
