package com.proiot.qc.domain;

import com.proiot.frame.domain.BaseObject;

public class GYResponse {
      private int result ;
      private String message;
      private Object item;
	public Object getItem() {
		return item;
	}
	public void setItem(Object item) {
		this.item = item;
	}
	public int getResult() {
		return result;
	}
	public void setResult(int result) {
		this.result = result;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	private BaseObject retObj;
	public BaseObject getRetObj() {
		return retObj;
	}
	
	public void setRetObj(BaseObject retObj) {
		this.retObj = retObj;
	}
      
}
