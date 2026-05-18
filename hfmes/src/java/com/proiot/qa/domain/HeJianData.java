package com.proiot.qa.domain;

public class HeJianData {
     private String checker;
     private String approver;
     private String checktime;
     private String code;
     private String recordv;
     public HeJianData() {
    	     checker="-";
    	     approver="-";
    	     checktime="";
    	     code="-";
    	     recordv="";
    	     
    	     
     }
	public String getChecker() {
		return checker;
	}
	public void setChecker(String checker) {
		this.checker = checker;
	}
	public String getChecktime() {
		return checktime;
	}
	public void setChecktime(String checktime) {
		this.checktime = checktime;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getRecordv() {
		return recordv;
	}
	public void setRecordv(String recordv) {
		this.recordv = recordv;
	}
	public String getApprover() {
		return approver;
	}
	public void setApprover(String apporver) {
		this.approver = apporver;
	}
}
