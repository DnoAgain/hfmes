package com.proiot.qc.domain;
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
@Table(name = "prodcut_breaker_withstandvoltage_test")
public class BreakerWithstandvoltageTest  extends BaseObject<BreakerWithstandvoltageTest>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="breaker_withstandvoltage_test_ID_SEQ")
  @SequenceGenerator(name="breaker_withstandvoltage_test_ID_SEQ",sequenceName="breaker_withstandvoltage_test_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
//@Size(min = 3, max = 6)
//@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="start_time")
  private Date startTime;
  @Column(name="end_time")
  private Date endTime;
  @Column(name="result")
  private int result;
  @Column(name="open_test_result")
  private float openTestResult;
  @Column(name="ground_test_result")
  private float groundTestResult;
  @Column(name="workstation_code")
  private String workstationCode;
  
  @Column(name="breaker_type_code")
  private String breakerTypeCode;
  
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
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
  public void setStartTime(Date startTime){
     this.startTime=startTime;
  }
  public Date  getStartTime( ){
     return startTime;
  }
  public void setEndTime(Date endTime){
     this.endTime=endTime;
  }
  public Date  getEndTime( ){
     return endTime;
  }
  public void setResult(int result){
     this.result=result;
  }
  public int  getResult( ){
     return result;
  }
   public float getOpenTestResult() {
	return openTestResult;
}
public float getGroundTestResult() {
	return groundTestResult;
}
public void setOpenTestResult(float openTestResult) {
	this.openTestResult = openTestResult;
}
public void setGroundTestResult(float groundTestResult) {
	this.groundTestResult = groundTestResult;
}
public String getWorkstationCode() {
	return workstationCode;
}
public void setWorkstationCode(String workstationCode) {
	this.workstationCode = workstationCode;
}
public String getBreakerTypeCode() {
	return breakerTypeCode;
}
public void setBreakerTypeCode(String breakerTypeCode) {
	this.breakerTypeCode = breakerTypeCode;
}
public String toString( ){
    return "className=BreakerWithstandvoltageTest"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",startTime="+getStartTime( )+
      ",endTime="+getEndTime( )+
      ",result="+getResult( ) ;
 }
}