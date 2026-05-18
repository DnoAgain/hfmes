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
@Table(name = "product_breaker_final_test")
public class BreakerFinalTest  extends BaseObject<BreakerFinalTest>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="breaker_final_test_ID_SEQ")
  @SequenceGenerator(name="breaker_final_test_ID_SEQ",sequenceName="breaker_final_test_id_seq",allocationSize=1)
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
  @Column(name="withstand_voltage_result")
  private int withstandVoltageResult;
  @Column(name="resistance_result")
  private int resistanceResult;
  @Column(name="switchonoff_result")
  private int switchonoffResult;
  @Column(name="line_result")
  private int lineResult;
  @Column(name="resistance_a")
  private double resistanceA;
  @Column(name="resistance_b")
  private double resistanceB;
  @Column(name="resistance_c")
  private double resistanceC;
  @Column(name="inspector_code")
  private String inspectorCode;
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
  public void setWithstandVoltageResult(int withstandVoltageResult){
     this.withstandVoltageResult=withstandVoltageResult;
  }
  public int  getWithstandVoltageResult( ){
     return withstandVoltageResult;
  }
  public void setResistanceResult(int resistanceResult){
     this.resistanceResult=resistanceResult;
  }
  public int  getResistanceResult( ){
     return resistanceResult;
  }
  public void setSwitchonoffResult(int switchonoffResult){
     this.switchonoffResult=switchonoffResult;
  }
  public int  getSwitchonoffResult( ){
     return switchonoffResult;
  }
  public void setLineResult(int lineResult){
     this.lineResult=lineResult;
  }
  public int  getLineResult( ){
     return lineResult;
  }
  public void setResistanceA(double resistanceA){
     this.resistanceA=resistanceA;
  }
  public double  getResistanceA( ){
     return resistanceA;
  }
  public void setResistanceB(double resistanceB){
     this.resistanceB=resistanceB;
  }
  public double  getResistanceB( ){
     return resistanceB;
  }
  public void setResistanceC(double resistanceC){
     this.resistanceC=resistanceC;
  }
  public double  getResistanceC( ){
     return resistanceC;
  }
  public void setInspectorCode(String inspectorCode){
     this.inspectorCode=inspectorCode;
  }
  public String  getInspectorCode( ){
     return inspectorCode;
  }
   public String getWorkstationCode() {
	return workstationCode;
}
public String getBreakerTypeCode() {
	return breakerTypeCode;
}
public void setBreakerTypeCode(String breakerTypeCode) {
	this.breakerTypeCode = breakerTypeCode;
}
public void setWorkstationCode(String workstationCode) {
	this.workstationCode = workstationCode;
}
public String toString( ){
    return "className=BreakerFinalTest"+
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
      ",withstandVoltageResult="+getWithstandVoltageResult( )+
      ",resistanceResult="+getResistanceResult( )+
      ",switchonoffResult="+getSwitchonoffResult( )+
      ",lineResult="+getLineResult( )+
      ",resistanceA="+getResistanceA( )+
      ",resistanceB="+getResistanceB( )+
      ",resistanceC="+getResistanceC( )+
      ",inspectorCode="+getInspectorCode( ) ;
 }
}