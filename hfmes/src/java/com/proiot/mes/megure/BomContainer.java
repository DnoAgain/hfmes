package com.proiot.mes.megure;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
@JsonIgnoreProperties(ignoreUnknown = true) 
public class BomContainer {
	 
	//@JSONField(name="F_ContainerNumber")
	@JsonProperty("F_ContainerNumber")
	String contianerNumber;
	//@JSONField(name="F_PartName")
	@JsonProperty("BOMProductionList")
	BomInfo[] bomList ;
	public String getContianerNumber() {
		return contianerNumber;
	}
	public void setContianerNumber(String contianerNumber) {
		this.contianerNumber = contianerNumber;
	}
	public BomInfo[] getBomList() {
		return bomList;
	}
	public void setBomList(BomInfo[] bomList) {
		this.bomList = bomList;
	}
	
	
	
}
