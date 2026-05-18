package com.proiot.qc.domain;

import java.util.ArrayList;
import java.util.List;

import com.proiot.frame.domain.BaseObject;
import com.proiot.webservice.ResultList;

public class EIPResponse {
	  
      private int result ;
      private String message;
      ArrayList<AirboxQcToEip>  qcItemToEipList;
	public List<AirboxQcToEip> getQcItemToEipList() {
		return qcItemToEipList;
	}

	public void setQcItemToEipList(ArrayList<AirboxQcToEip> qcItemToEipList) {
		this.qcItemToEipList = qcItemToEipList;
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
