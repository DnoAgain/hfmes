package com.proiot.demo.domain;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.persistence.Column;

import com.proiot.qc.domain.MonthQcdata;
//import com.proiot.report.domain.ProductSummaryItemJson;

public class TVData {
   public String today="";
   
   public int productCompleteToday=0;
   public int productPlanToday=0;
   public String productCompletePercentToday="";
   public int productDoingToday=0;
   public int planTodoToday=0;
   
   public int productCompleteMonth=0;
   public int planTodoMonth=0;
   public int productPlanMonth=0;
   
   private int qcPassed;
   private int qcFailed;
   private int averMohe;
   private int averChubi;
   private int averNaiya;
   private int averEndtest;
   private int averHijian;
   private int averTexing;
   private int averProduce;
   private List monthDatas;
   
   private float[] hiPassArray;
   private float[] mohePassArray;
   
   
  private  List<MonthQcdata> monthQcdataList;
   
   private int actualOnlineToday=0;
   private int actualOfflineToday=0;
   private int actualDoingToday=0;
   private int onlinePlatformCount=0;
   
   
   private int AirboxDoingToday=0;
   private int BreakerDoingToday=0;
   private int RouterDoingToday=0;
   
   private int AirboxPlanToday=0;
   private int BreakerPlanToday=0;
   private int RouterPlanToday=0;
   
   private int AirboxCompleteToday=0;
   private int BreakerCompleteToday=0;
   private int RouterCompleteToday=0;
   
   private int AirboxhwsDoingToday=0;
   private int BreakerhwsDoingToday=0;
   private int RouterhwsDoingToday=0;
   
   private int AirboxhwsPlanToday=0;
   private int BreakerhwsPlanToday=0;
   private int RouterhwsPlanToday=0;
   
   private int AirboxhwsCompleteToday=0;
   private int BreakerhwsCompleteToday=0;
   private int RouterhwsCompleteToday=0;
   
  
   
   private int monthbreakerQty=0;
   private int monthrouterQty=0;
   
	public int monPlanQty = 0;
	public int tuesPlanQty = 0;
	public int wedPlanQty = 0;
	public int thurPlanQty = 0;
	public int friPlanQty = 0;
	public int satPlanQty = 0;
	public int sunPlanQty = 0;
	public int monCompleteQty = 0;
	public int tuesCompleteQty = 0;
	public int wedCompleteQty = 0;
	public int thurCompleteQty = 0;
	public int friCompleteQty = 0;
	public int satCompleteQty = 0;
	public int sunCompleteQty = 0;
	
	private int weekComplete = 0;
	private int weekNoStart = 0;
	private int weekWorking = 0;
	
	private int monthCgisQty = 0;
	private int monthHwsQty = 0;
	
	private int deviceTotalQty = 0;
	private int deviceWorkingQty = 0;
	private int deviceIdleQty = 0;
	private int deviceFaultQty = 0;

	
	
	
	
	
//	ArrayList<ProductSummaryItemJson> weekDayAirBoxList=new ArrayList<ProductSummaryItemJson>();
	

public String getToday() {
	return today;
}

public void setToday(String today) {
	this.today = today;
}

public int getProductCompleteToday() {
	return productCompleteToday;
}

public void setProductCompleteToday(int productCompleteToday) {
	this.productCompleteToday = productCompleteToday;
}

public int getPlanTodoToday() {
	return planTodoToday;
}

public void setPlanTodoToday(int planTodoToday) {
	this.planTodoToday = planTodoToday;
}

public String getProductCompletePercentToday() {
	return productCompletePercentToday;
}

public void setProductCompletePercentToday(String productCompletePercentToday) {
	this.productCompletePercentToday = productCompletePercentToday;
}

public int getProductPlanToday() {
	return productPlanToday;
}

public void setProductPlanToday(int productPlanToday) {
	this.productPlanToday = productPlanToday;
}

public int getProductDoingToday() {
	return productDoingToday;
}

public void setProductDoingToday(int productDoingToday) {
	this.productDoingToday = productDoingToday;
}

public int getQcPassed() {
	return qcPassed;
}

public void setQcPassed(int qcPassed) {
	this.qcPassed = qcPassed;
}

public int getAverMohe() {
	return averMohe;
}

public void setAverMohe(int averMohe) {
	this.averMohe = averMohe;
}

public int getAverChubi() {
	return averChubi;
}

public void setAverChubi(int averChubi) {
	this.averChubi = averChubi;
}

public int getAverNaiya() {
	return averNaiya;
}

public void setAverNaiya(int averNaiya) {
	this.averNaiya = averNaiya;
}

public int getAverEndtest() {
	return averEndtest;
}

public void setAverEndtest(int averEndtest) {
	this.averEndtest = averEndtest;
}

public int getAverProduce() {
	return averProduce;
}

public void setAverProduce(int averProduce) {
	this.averProduce = averProduce;
}

public int getQcFailed() {
	return qcFailed;
}

public void setQcFailed(int qcFailed) {
	this.qcFailed = qcFailed;
}

public List getMonthDatas() {
	return monthDatas;
}

public void setMonthDatas(List monthDatas) {
	this.monthDatas = monthDatas;
}

public int getProductCompleteMonth() {
	return productCompleteMonth;
}

public void setProductCompleteMonth(int productCompleteMonth) {
	this.productCompleteMonth = productCompleteMonth;
}

public int getPlanTodoMonth() {
	return planTodoMonth;
}

public void setPlanTodoMonth(int planTodoMonth) {
	this.planTodoMonth = planTodoMonth;
}

public int getProductPlanMonth() {
	return productPlanMonth;
}

public void setProductPlanMonth(int productPlanMonth) {
	this.productPlanMonth = productPlanMonth;
}



public int getActualOnlineToday() {
	return actualOnlineToday;
}

public void setActualOnlineToday(int actualOnlineToday) {
	this.actualOnlineToday = actualOnlineToday;
}

public int getActualOfflineToday() {
	return actualOfflineToday;
}

public void setActualOfflineToday(int actualOfflineToday) {
	this.actualOfflineToday = actualOfflineToday;
}

public int getActualDoingToday() {
	return actualDoingToday;
}

public void setActualDoingToday(int actualDoingToday) {
	this.actualDoingToday = actualDoingToday;
}

public int getOnlinePlatformCount() {
	return onlinePlatformCount;
}

public void setOnlinePlatformCount(int onlinePlatformCount) {
	this.onlinePlatformCount = onlinePlatformCount;
}

public int getAverHijian() {
	return averHijian;
}

public void setAverHijian(int averHijian) {
	this.averHijian = averHijian;
}

public int getAverTexing() {
	return averTexing;
}

public void setAverTexing(int averTexing) {
	this.averTexing = averTexing;
}

public List<MonthQcdata> getMonthQcdataList() {
	return monthQcdataList;
}

public int getAirboxDoingToday() {
	return AirboxDoingToday;
}

public void setAirboxDoingToday(int airboxDoingToday) {
	AirboxDoingToday = airboxDoingToday;
}

public int getBreakerDoingToday() {
	return BreakerDoingToday;
}

public void setBreakerDoingToday(int breakerDoingToday) {
	BreakerDoingToday = breakerDoingToday;
}

public int getRouterDoingToday() {
	return RouterDoingToday;
}

public int getAirboxPlanToday() {
	return AirboxPlanToday;
}

public void setAirboxPlanToday(int airboxPlanToday) {
	AirboxPlanToday = airboxPlanToday;
}

public int getBreakerPlanToday() {
	return BreakerPlanToday;
}

public void setBreakerPlanToday(int breakerPlanToday) {
	BreakerPlanToday = breakerPlanToday;
}

public int getRouterPlanToday() {
	return RouterPlanToday;
}

public void setRouterPlanToday(int routerPlanToday) {
	RouterPlanToday = routerPlanToday;
}

public void setRouterDoingToday(int routerDoingToday) {
	RouterDoingToday = routerDoingToday;
}

public int getAirboxCompleteToday() {
	return AirboxCompleteToday;
}

public void setAirboxCompleteToday(int airboxCompleteToday) {
	AirboxCompleteToday = airboxCompleteToday;
}

public int getBreakerCompleteToday() {
	return BreakerCompleteToday;
}

public void setBreakerCompleteToday(int breakerCompleteToday) {
	BreakerCompleteToday = breakerCompleteToday;
}

public int getRouterCompleteToday() {
	return RouterCompleteToday;
}

public void setRouterCompleteToday(int routerCompleteToday) {
	RouterCompleteToday = routerCompleteToday;
}

public void setMonthQcdataList(List<MonthQcdata> monthQcdataList) {
	this.monthQcdataList = monthQcdataList;
}

public int getMonPlanQty() {
	return monPlanQty;
}

public void setMonPlanQty(int monPlanQty) {
	this.monPlanQty = monPlanQty;
}

public int getTuesPlanQty() {
	return tuesPlanQty;
}

public void setTuesPlanQty(int tuesPlanQty) {
	this.tuesPlanQty = tuesPlanQty;
}

public int getWedPlanQty() {
	return wedPlanQty;
}

public void setWedPlanQty(int wedPlanQty) {
	this.wedPlanQty = wedPlanQty;
}

public int getThurPlanQty() {
	return thurPlanQty;
}

public void setThurPlanQty(int thurPlanQty) {
	this.thurPlanQty = thurPlanQty;
}

public int getFriPlanQty() {
	return friPlanQty;
}

public void setFriPlanQty(int friPlanQty) {
	this.friPlanQty = friPlanQty;
}

public int getSatPlanQty() {
	return satPlanQty;
}

public void setSatPlanQty(int satPlanQty) {
	this.satPlanQty = satPlanQty;
}

public int getSunPlanQty() {
	return sunPlanQty;
}

public void setSunPlanQty(int sunPlanQty) {
	this.sunPlanQty = sunPlanQty;
}

public int getMonCompleteQty() {
	return monCompleteQty;
}

public void setMonCompleteQty(int monCompleteQty) {
	this.monCompleteQty = monCompleteQty;
}

public int getTuesCompleteQty() {
	return tuesCompleteQty;
}

public void setTuesCompleteQty(int tuesCompleteQty) {
	this.tuesCompleteQty = tuesCompleteQty;
}

public int getWedCompleteQty() {
	return wedCompleteQty;
}

public void setWedCompleteQty(int wedCompleteQty) {
	this.wedCompleteQty = wedCompleteQty;
}

public int getThurCompleteQty() {
	return thurCompleteQty;
}

public void setThurCompleteQty(int thurCompleteQty) {
	this.thurCompleteQty = thurCompleteQty;
}

public int getFriCompleteQty() {
	return friCompleteQty;
}

public void setFriCompleteQty(int friCompleteQty) {
	this.friCompleteQty = friCompleteQty;
}

public int getSatCompleteQty() {
	return satCompleteQty;
}

public void setSatCompleteQty(int satCompleteQty) {
	this.satCompleteQty = satCompleteQty;
}

public int getSunCompleteQty() {
	return sunCompleteQty;
}

public void setSunCompleteQty(int sunCompleteQty) {
	this.sunCompleteQty = sunCompleteQty;
}

//public float[] getHiPassArray() {
//	
//	int monlen=Calendar.getInstance().get(Calendar.MONTH)+1;
//	hiPassArray=new float[monlen];
//	for(int i=0;i<monlen;i++) {
//		hiPassArray[i]=monthQcdataList.get(i).getHijianPassPercent();
//	}
//	return hiPassArray;
//}

public void setHiPassArray(float[] hiPassArray) {
	this.hiPassArray = hiPassArray;
}

//public float[] getMohePassArray() {
//	int monlen=Calendar.getInstance().get(Calendar.MONTH)+1;
//	mohePassArray=new float[monlen];
//	for(int i=0;i<monlen;i++) {
//		mohePassArray[i]=monthQcdataList.get(i).getMohePassPercent();
//	}
//	return mohePassArray;
//}

public void setMohePassArray(float[] mohePassArray) {
	this.mohePassArray = mohePassArray;
}

public int getWeekComplete() {
	return weekComplete;
}

public void setWeekComplete(int weekComplete) {
	this.weekComplete = weekComplete;
}

public int getWeekNoStart() {
	return weekNoStart;
}

public void setWeekNoStart(int weekNoStart) {
	this.weekNoStart = weekNoStart;
}

public int getWeekWorking() {
	return weekWorking;
}

public void setWeekWorking(int weekWorking) {
	this.weekWorking = weekWorking;
}

public int getAirboxhwsDoingToday() {
	return AirboxhwsDoingToday;
}

public void setAirboxhwsDoingToday(int airboxhwsDoingToday) {
	AirboxhwsDoingToday = airboxhwsDoingToday;
}

public int getBreakerhwsDoingToday() {
	return BreakerhwsDoingToday;
}

public void setBreakerhwsDoingToday(int breakerhwsDoingToday) {
	BreakerhwsDoingToday = breakerhwsDoingToday;
}

public int getRouterhwsDoingToday() {
	return RouterhwsDoingToday;
}

public void setRouterhwsDoingToday(int routerhwsDoingToday) {
	RouterhwsDoingToday = routerhwsDoingToday;
}

public int getAirboxhwsPlanToday() {
	return AirboxhwsPlanToday;
}

public void setAirboxhwsPlanToday(int airboxhwsPlanToday) {
	AirboxhwsPlanToday = airboxhwsPlanToday;
}

public int getBreakerhwsPlanToday() {
	return BreakerhwsPlanToday;
}

public void setBreakerhwsPlanToday(int breakerhwsPlanToday) {
	BreakerhwsPlanToday = breakerhwsPlanToday;
}

public int getRouterhwsPlanToday() {
	return RouterhwsPlanToday;
}

public void setRouterhwsPlanToday(int routerhwsPlanToday) {
	RouterhwsPlanToday = routerhwsPlanToday;
}

public int getAirboxhwsCompleteToday() {
	return AirboxhwsCompleteToday;
}

public void setAirboxhwsCompleteToday(int airboxhwsCompleteToday) {
	AirboxhwsCompleteToday = airboxhwsCompleteToday;
}

public int getBreakerhwsCompleteToday() {
	return BreakerhwsCompleteToday;
}

public void setBreakerhwsCompleteToday(int breakerhwsCompleteToday) {
	BreakerhwsCompleteToday = breakerhwsCompleteToday;
}

public int getRouterhwsCompleteToday() {
	return RouterhwsCompleteToday;
}

public void setRouterhwsCompleteToday(int routerhwsCompleteToday) {
	RouterhwsCompleteToday = routerhwsCompleteToday;
}







public int getMonthbreakerQty() {
	return monthbreakerQty;
}

public void setMonthbreakerQty(int monthbreakerQty) {
	this.monthbreakerQty = monthbreakerQty;
}

public int getMonthrouterQty() {
	return monthrouterQty;
}

public void setMonthrouterQty(int monthrouterQty) {
	this.monthrouterQty = monthrouterQty;
}

public int getMonthCgisQty() {
	return monthCgisQty;
}

public void setMonthCgisQty(int monthCgisQty) {
	this.monthCgisQty = monthCgisQty;
}

public int getMonthHwsQty() {
	return monthHwsQty;
}

public void setMonthHwsQty(int monthHwsQty) {
	this.monthHwsQty = monthHwsQty;
}

public float[] getHiPassArray() {
	return hiPassArray;
}

public float[] getMohePassArray() {
	return mohePassArray;
}

//public ArrayList<ProductSummaryItemJson> getWeekDayAirBoxList() {
//	return weekDayAirBoxList;
//}

public int getDeviceTotalQty() {
	return deviceTotalQty;
}

public void setDeviceTotalQty(int deviceTotalQty) {
	this.deviceTotalQty = deviceTotalQty;
}

public int getDeviceWorkingQty() {
	return deviceWorkingQty;
}

public void setDeviceWorkingQty(int deviceWorkingQty) {
	this.deviceWorkingQty = deviceWorkingQty;
}

public int getDeviceIdleQty() {
	return deviceIdleQty;
}

public void setDeviceIdleQty(int deviceIdleQty) {
	this.deviceIdleQty = deviceIdleQty;
}

public int getDeviceFaultQty() {
	return deviceFaultQty;
}

public void setDeviceFaultQty(int deviceFaultQty) {
	this.deviceFaultQty = deviceFaultQty;
}

//public void setWeekDayAirBoxList(ArrayList<ProductSummaryItemJson> weekDayAirBoxList) {
//	this.weekDayAirBoxList = weekDayAirBoxList;
//}




}
