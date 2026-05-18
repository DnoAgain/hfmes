package com.proiot.mes.megure;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;

public class WbsProductInfo {
	
	@JSONField(name="F_Contractino")
	@JsonProperty("F_Contractino")
	String contactNo;

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}
	

}
