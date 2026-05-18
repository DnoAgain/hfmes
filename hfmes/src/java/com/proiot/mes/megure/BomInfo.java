package com.proiot.mes.megure;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
@JsonIgnoreProperties(ignoreUnknown = true) 
public class BomInfo {
	 
	//@JSONField(name="F_ContainerNumber")
	@JsonProperty("F_ContainerNumber")
	String contianerNumber;
	//@JSONField(name="F_PartName")
	@JsonProperty("F_PartName")
	String name ;
	//@JSONField(name="F_CodeName")
	@JsonProperty("F_CodeName")
	String  cadcode;
	//@JSONField(name="F_Specification")
	@JsonProperty("F_Specification")
	String spec;
	//@JSONField(name="F_PartQuality")
	@JsonProperty("F_PartQuality")
	String  quality;
	//@JSONField(name="F_Remarks")
	@JsonProperty("F_Remarks")
	String remarks ;
	//@JSONField(name="F_TechnologyRemarks")
	@JsonProperty("F_TechnologyRemarks")
	String  techreMarks;
	//@JSONField(name="F_MultiPartsRemark")
	@JsonProperty("F_MultiPartsRemark")
	String productRemarks ;
	
	//@JSONField(name="F_PartCode")
	@JsonProperty("F_PartCode")
	String code;
	//@JSONField(name="F_NumberParts")
	@JsonProperty("F_NumberParts")
	float qty ;
	public String getContianerNumber() {
		return contianerNumber;
	}
	public void setContianerNumber(String contianerNumber) {
		this.contianerNumber = contianerNumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCadcode() {
		return cadcode;
	}
	public void setCadcode(String cadcode) {
		this.cadcode = cadcode;
	}
	public String getSpec() {
		return spec;
	}
	public void setSpec(String spec) {
		this.spec = spec;
	}
	public String getQuality() {
		return quality;
	}
	public void setQuality(String quality) {
		this.quality = quality;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getTechreMarks() {
		return techreMarks;
	}
	public void setTechreMarks(String techreMarks) {
		this.techreMarks = techreMarks;
	}
	public String getProductRemarks() {
		return productRemarks;
	}
	public void setProductRemarks(String productRemarks) {
		this.productRemarks = productRemarks;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public float getQty() {
		return qty;
	}
	public void setQty(float qty) {
		this.qty = qty;
	}
	 
	
	
}
