package com.proiot.mes.megure;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
@JsonIgnoreProperties(ignoreUnknown = true) 
public class WbsResponse {
	//@JSONField(name="code")
	@JsonProperty("code")
	int code ;
	//@JSONField(name="msg")
	@JsonProperty("msg")
	String msg;
	//@JSONField(name="data")
	@JsonProperty("data")
	WbsResponseData data;
	
	//@JSONField(name="extras")
	@JsonProperty("extras")
	String  extras;
	
	//@JSONField(name="timestamp")
	@JsonProperty("timestamp")
	String timestamp;
	
	
	public int getCode() {
		return code;
	}
	public void setCode(int code) {
		this.code = code;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public WbsResponseData getData() {
		return data;
	}
	public void setData(WbsResponseData data) {
		this.data = data;
	}
	public String getExtras() {
		return extras;
	}
	public void setExtras(String extras) {
		this.extras = extras;
	}
	public String getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}
}
