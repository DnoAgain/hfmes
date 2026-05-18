package com.proiot.qa.domain;

public class JixieCheck {
	private String checker = "";
	private String approver = "";
	private String checktime = "";
	private String code = "";

	public JixieCheck() {
		checker = "-";
		approver = "-";
		checktime = "";
		code = "-";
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

	public String getApprover() {
		return approver;
	}

	public void setApprover(String approver) {
		this.approver = approver;
	}
}
