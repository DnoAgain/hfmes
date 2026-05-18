package com.proiot.stats.viewobject;

public class TempClass {
	public String code;
	public int testType;
	public int totalNum;
	public int totalResult;
	public int onePass;
	public int twoPass;
	public int twoMorePass;
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public int getTestType() {
		return testType;
	}
	public void setTestType(int testType) {
		this.testType = testType;
	}
	public int getTotalNum() {
		return totalNum;
	}
	public void setTotalNum(int totalNum) {
		this.totalNum = totalNum;
	}
	public int getTotalResult() {
		return totalResult;
	}
	public void setTotalResult(int totalResult) {
		this.totalResult = totalResult;
	}
	public int getOnePass() {
		return onePass;
	}
	public void setOnePass(int onePass) {
		this.onePass = onePass;
	}
	public int getTwoPass() {
		return twoPass;
	}
	public void setTwoPass(int twoPass) {
		this.twoPass = twoPass;
	}
	public int getTwoMorePass() {
		return twoMorePass;
	}
	public void setTwoMorePass(int twoMorePass) {
		this.twoMorePass = twoMorePass;
	}
	public String toString(){
		return "TempClass:code="+code
				+",testType="+testType
				+",totalNum="+totalNum
				+",totalResult="+totalResult
				+",onePass="+onePass
				+",twoPass="+twoPass
				+",twoMorePass="+twoMorePass;
		
	}

}
