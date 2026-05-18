package com.proiot.stats.viewobject;

public class StaffPerTestView {
   private int testType;
   private double onePassRate;
   private double twoPassRate;
   private double twoMoreRate;
   public StaffPerTestView(int testType,double onePassRate,double twoPassRate,double twoMoreRate){
	   this.testType = testType;
	   this.onePassRate = onePassRate;
	   this.twoPassRate = twoPassRate;
	   this.twoMoreRate = twoMoreRate;
   }
public int getTestType() {
	return testType;
}
public void setTestType(int testType) {
	this.testType = testType;
}
public double getOnePassRate() {
	return onePassRate;
}
public void setOnePassRate(double onePassRate) {
	this.onePassRate = onePassRate;
}
public double getTwoPassRate() {
	return twoPassRate;
}
public void setTwoPassRate(double twoPassRate) {
	this.twoPassRate = twoPassRate;
}
public double getTwoMoreRate() {
	return twoMoreRate;
}
public void setTwoMoreRate(double twoMoreRate) {
	this.twoMoreRate = twoMoreRate;
}
public String toString(){
	return "StaffPerTestView:testType="+testType
			+",onePassRate="+onePassRate
			+",twoPassRate="+twoPassRate
			+",twoMoreRate="+twoMoreRate;
	
}

}
