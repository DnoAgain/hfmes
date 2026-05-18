package com.proiot.mes.megure;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
@JsonIgnoreProperties(ignoreUnknown = true) 
@JsonInclude(JsonInclude.Include.NON_NULL) 
public class WbsResponseData {
	//@JSONField(name="ResultTypes")
	@JsonProperty("ResultTypes")
	int resultCode;
	//@JSONField(name="message")
	@JsonProperty("message")
	String message;
	//@JSONField(name="PlanOrderProduction")
	@JsonProperty("PlanOrderProduction")
    ProductInfo productInfo;
	
	public ProductInfo getProductInfo() {
		return productInfo;
	}
	public void setProductInfo(ProductInfo productInfo) {
		this.productInfo = productInfo;
	}
	
	public int getResultCode() {
		return resultCode;
	}
	public void setResultCode(int resultCode) {
		this.resultCode = resultCode;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
   
}
