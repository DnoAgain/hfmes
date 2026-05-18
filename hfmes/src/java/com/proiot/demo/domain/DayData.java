package com.proiot.demo.domain;
import java.io.Serializable;
import java.util.Date;
import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.Where;
import com.proiot.frame.domain.BaseObject;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;
@Entity
@Table(name = "day_data")
public class DayData  extends BaseObject<DayData>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="day_data_ID_SEQ")
  @SequenceGenerator(name="day_data_ID_SEQ",sequenceName="day_data_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;

  @Column(name="code")
  private String code;
  @Column(name="report_date")
  private Date reportDate;
  
  @Column(name="qc_passed")
  private int qcPassed;
  @Column(name="qc_failed")
  private int qcFailed;
  @Column(name="aver_mohe")
  private int averMohe;
  @Column(name="aver_chubi")
  private int averChubi;
  @Column(name="aver_naiya")
  private int averNaiya;
  @Column(name="aver_endtest")
  private int averEndtest;
  @Column(name="aver_produce")
  private int averProduce;
  @Column(name="plans_todo")
  private int plansTodo;
  @Column(name="fixed")
  private int fixed;
  /**actual online on date **/
  @Column(name="online_count")
  private int onlineCount;
  
  @Column(name="chubi_count")
  private int chubiCount;
  
  @Column(name="offline_count")
  private int offlineCount;
  
  @Column(name="robot_online_status")
  private int robotOnlineStatus;
  
  @Column(name="robot_offline_status")
  private int robotOfflineStatus;
  
  @Column(name="robot_chubi_status")
  private int robotChubiStatus;
  
  @Column(name="working_count")
  private int workingCount;
  
  @Column(name="platform_count")
  private int platformCount;
  
  @Column(name="aver_hijian")
  private int averHijian;
  
  @Column(name="aver_texing")
  private int averTexing;
  
  
  @Column(name="monthcgis_qty")
  private int monthcgisQty;
  @Column(name="monthhwg_qty")
  private int monthhwgQty;
  

  @Column(name="monday_fin")
  private int mondayFin;
  @Column(name="tuesday_fin")
  private int tuesdayFin;
  @Column(name="wednesday_fin")
  private int wednesdayFin;
  @Column(name="thursday_fin")
  private int thursdayFin;
  @Column(name="friday_fin")
  private int fridayFin;
  @Column(name="saturday_fin")
  private int saturdayFin; 
  @Column(name="sunday_fin")
  private int sundayFin;
  
  @Column(name="day_summary")
  private String daySummary;
  
  @Column(name="week_summary")
  private String weekSummary;
  
  @Column(name="month_summary")
  private String monthSummary;
  
  
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setNameCn(String nameCn){
     this.nameCn=nameCn;
  }
  public String  getNameCn( ){
     return nameCn;
  }
  public void setNameEn(String nameEn){
     this.nameEn=nameEn;
  }
  public String  getNameEn( ){
     return nameEn;
  }
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
  }
  public void setReportDate(Date reportDate){
     this.reportDate=reportDate;
  }
  public Date  getReportDate( ){
     return reportDate;
  }
  
  public void setQcPassed(int qcPassed){
     this.qcPassed=qcPassed;
  }
  public int  getQcPassed( ){
     return qcPassed;
  }
  public void setAverMohe(int averMohe){
     this.averMohe=averMohe;
  }
  public int  getAverMohe( ){
     return averMohe;
  }
  public void setAverChubi(int averChubi){
     this.averChubi=averChubi;
  }
  public int  getAverChubi( ){
     return averChubi;
  }
  public void setAverNaiya(int averNaiya){
     this.averNaiya=averNaiya;
  }
  public int  getAverNaiya( ){
     return averNaiya;
  }
  public void setAverEndtest(int averEndtest){
     this.averEndtest=averEndtest;
  }
  public int  getAverEndtest( ){
     return averEndtest;
  }
  public void setAverProduce(int averProduce){
     this.averProduce=averProduce;
  }
  public int  getAverProduce( ){
     return averProduce;
  }
  public void setPlansTodo(int plansTodo){
     this.plansTodo=plansTodo;
  }
  public int  getPlansTodo( ){
     return plansTodo;
  }
   public int getQcFailed() {
	return qcFailed;
}
public void setQcFailed(int qcFailed) {
	this.qcFailed = qcFailed;
}
public int getFixed() {
	return fixed;
}
public void setFixed(int fixed) {
	this.fixed = fixed;
}
public int getOnlineCount() {
	return onlineCount;
}
public void setOnlineCount(int onlineCount) {
	this.onlineCount = onlineCount;
}
public int getChubiCount() {
	return chubiCount;
}
public void setChubiCount(int chubiCount) {
	this.chubiCount = chubiCount;
}
public int getOfflineCount() {
	return offlineCount;
}
public void setOfflineCount(int offlineCount) {
	this.offlineCount = offlineCount;
}
public int getRobotOnlineStatus() {
	return robotOnlineStatus;
}
public void setRobotOnlineStatus(int robotOnlineStatus) {
	this.robotOnlineStatus = robotOnlineStatus;
}
public int getRobotOfflineStatus() {
	return robotOfflineStatus;
}
public void setRobotOfflineStatus(int robotOfflineStatus) {
	this.robotOfflineStatus = robotOfflineStatus;
}
public int getRobotChubiStatus() {
	return robotChubiStatus;
}
public void setRobotChubiStatus(int robotChubiStatus) {
	this.robotChubiStatus = robotChubiStatus;
}
public int getWorkingCount() {
	return workingCount;
}
public void setWorkingCount(int workingCount) {
	this.workingCount = workingCount;
}
public int getPlatformCount() {
	return platformCount;
}
public void setPlatformCount(int platformCount) {
	this.platformCount = platformCount;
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


public int getMondayFin() {
	return mondayFin;
}
public void setMondayFin(int mondayFin) {
	this.mondayFin = mondayFin;
}
public int getTuesdayFin() {
	return tuesdayFin;
}
public void setTuesdayFin(int tuesdayFin) {
	this.tuesdayFin = tuesdayFin;
}
public int getWednesdayFin() {
	return wednesdayFin;
}
public void setWednesdayFin(int wednesdayFin) {
	this.wednesdayFin = wednesdayFin;
}
public int getThursdayFin() {
	return thursdayFin;
}
public void setThursdayFin(int thursdayFin) {
	this.thursdayFin = thursdayFin;
}
public int getFridayFin() {
	return fridayFin;
}
public void setFridayFin(int fridayFin) {
	this.fridayFin = fridayFin;
}
public int getSaturdayFin() {
	return saturdayFin;
}
public void setSaturdayFin(int saturdayFin) {
	this.saturdayFin = saturdayFin;
}
public int getSundayFin() {
	return sundayFin;
}
public void setSundayFin(int sundayFin) {
	this.sundayFin = sundayFin;
}

public int getMonthcgisQty() {
	return monthcgisQty;
}
public void setMonthcgisQty(int monthcgisQty) {
	this.monthcgisQty = monthcgisQty;
}
public int getMonthhwgQty() {
	return monthhwgQty;
}
public void setMonthhwsQty(int monthhwgQty) {
	this.monthhwgQty = monthhwgQty;
}

public String getDaySummary() {
	return daySummary;
}
public String getWeekSummary() {
	return weekSummary;
}
public String getMonthSummary() {
	return monthSummary;
}
public void setDaySummary(String daySummary) {
	this.daySummary = daySummary;
}
public void setWeekSummary(String weekSummary) {
	this.weekSummary = weekSummary;
}
public void setMonthSummary(String monthSummary) {
	this.monthSummary = monthSummary;
}

public String toString( ){
    return "className=DayData"+
      ",id="+getId( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",code="+getCode( )+
      ",version="+getVersion( )+
      ",reportDate="+getReportDate( )+
      
      ",qcPassed="+getQcPassed( )+
      ",averMohe="+getAverMohe( )+
      ",averChubi="+getAverChubi( )+
      ",averNaiya="+getAverNaiya( )+
      ",averEndtest="+getAverEndtest( )+
      ",averProduce="+getAverProduce( )+
      ",plansTodo="+getPlansTodo( );
 }
}