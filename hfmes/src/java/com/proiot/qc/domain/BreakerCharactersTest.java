package com.proiot.qc.domain;
import java.io.Serializable;
import java.sql.Blob;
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
@Table(name = "product_breaker_characters_test")
public class BreakerCharactersTest  extends BaseObject<BreakerCharactersTest>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="breaker_characters_test_ID_SEQ")
  @SequenceGenerator(name="breaker_characters_test_ID_SEQ",sequenceName="breaker_characters_test_id_seq",allocationSize=1)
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
  @Column(name="product_time")
  private Date productTime;
  @Column(name="breaker_type_code")
  private String breakerTypeCode;
  @Column(name="line_name")
  private String lineName;
  @Column(name="operator_name")
  private String operatorName;
  @Column(name="num_vacuumroom_a")
  private String numVacuumroomA;
  @Column(name="num_vacuumroom_b")
  private String numVacuumroomB;
  @Column(name="num_vacuumroom_c")
  private String numVacuumroomC;
  @Column(name="action_current")
  private String actionCurrent;
  @Column(name="action_time_a")
  private double actionTimeA;
  @Column(name="action_time_b")
  private double actionTimeB;
  @Column(name="action_time_c")
  private double actionTimeC;
  @Column(name="speed_a")
  private double speedA;
  @Column(name="speed_b")
  private double speedB;
  @Column(name="speed_c")
  private double speedC;
  @Column(name="distance_a")
  private double distanceA;
  @Column(name="distance_b")
  private double distanceB;
  @Column(name="distance_c")
  private double distanceC;
  @Column(name="super_distance_a")
  private double superDistanceA;
  @Column(name="super_distance_b")
  private double superDistanceB;
  @Column(name="super_distance_c")
  private double superDistanceC;
  @Column(name="clearance_a")
  private double clearanceA;
  @Column(name="clearance_b")
  private double clearanceB;
  @Column(name="clearance_c")
  private double clearanceC;
  @Column(name="overshoot_a")
  private double overshootA;
  @Column(name="overshoot_b")
  private double overshootB;
  @Column(name="overshoot_c")
  private double overshootC;
  @Column(name="ricochet_a")
  private double ricochetA;
  @Column(name="ricochet_b")
  private double ricochetB;
  @Column(name="ricochet_c")
  private double ricochetC;
  @Column(name="bound_a")
  private double boundA;
  @Column(name="bound_b")
  private double boundB;
  @Column(name="bound_c")
  private double boundC;
  @Column(name="corresponding_period")
  private double correspondingPeriod;
  @Column(name="action_current1")
  private String actionCurrent1;
  @Column(name="action_time_a1")
  private double actionTimeA1;
  @Column(name="action_time_b1")
  private double actionTimeB1;
  @Column(name="action_time_c1")
  private double actionTimeC1;
  @Column(name="speed_a1")
  private double speedA1;
  @Column(name="speed_b1")
  private double speedB1;
  @Column(name="speed_c1")
  private double speedC1;
  @Column(name="distance_a1")
  private double distanceA1;
  @Column(name="distance_b1")
  private double distanceB1;
  @Column(name="distance_c1")
  private double distanceC1;
  @Column(name="super_distance_a1")
  private double superDistanceA1;
  @Column(name="super_distance_b1")
  private double superDistanceB1;
  @Column(name="super_distance_c1")
  private double superDistanceC1;
  @Column(name="clearance_a1")
  private double clearanceA1;
  @Column(name="clearance_b1")
  private double clearanceB1;
  @Column(name="clearance_c1")
  private double clearanceC1;
  @Column(name="overshoot_a1")
  private double overshootA1;
  @Column(name="overshoot_b1")
  private double overshootB1;
  @Column(name="overshoot_c1")
  private double overshootC1;
  @Column(name="ricochet_a1")
  private double ricochetA1;
  @Column(name="ricochet_b1")
  private double ricochetB1;
  @Column(name="ricochet_c1")
  private double ricochetC1;
  @Column(name="bound_a1")
  private double boundA1;
  @Column(name="bound_b1")
  private double boundB1;
  @Column(name="bound_c1")
  private double boundC1;
  @Column(name="corresponding_period1")
  private double correspondingPeriod1;
  /*@Column(name="switchon_image")
  private byte[]  switchonImage;
  @Column(name="switchoff_image")
  private byte[]  switchoffImage;*/
  @Column(name="combind_format")
  private int combindFormat;
  @Column(name="divide_format")
  private int divideFormat;
  /********允许为空，默认****/
  @Column(name="workstation_code" ,nullable=true)
  private String workstationCode;
 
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
  public void setProductTime(Date productTime){
     this.productTime=productTime;
  }
  public Date  getProductTime( ){
     return productTime;
  }
  public void setBreakerTypeCode(String breakerTypeCode){
     this.breakerTypeCode=breakerTypeCode;
  }
  public String  getBreakerTypeCode( ){
     return breakerTypeCode;
  }
  public void setLineName(String lineName){
     this.lineName=lineName;
  }
  public String  getLineName( ){
     return lineName;
  }
  public void setOperatorName(String operatorName){
     this.operatorName=operatorName;
  }
  public String  getOperatorName( ){
     return operatorName;
  }
  public void setNumVacuumroomA(String numVacuumroomA){
     this.numVacuumroomA=numVacuumroomA;
  }
  public String  getNumVacuumroomA( ){
     return numVacuumroomA;
  }
  public void setNumVacuumroomB(String numVacuumroomB){
     this.numVacuumroomB=numVacuumroomB;
  }
  public String  getNumVacuumroomB( ){
     return numVacuumroomB;
  }
  public void setNumVacuumroomC(String numVacuumroomC){
     this.numVacuumroomC=numVacuumroomC;
  }
  public String  getNumVacuumroomC( ){
     return numVacuumroomC;
  }
  public void setActionCurrent(String  actionCurrent){
     this.actionCurrent=actionCurrent;
  }
  public String  getActionCurrent( ){
     return actionCurrent;
  }
  public void setActionTimeA(double actionTimeA){
     this.actionTimeA=actionTimeA;
  }
  public double  getActionTimeA( ){
     return actionTimeA;
  }
  public void setActionTimeB(double actionTimeB){
     this.actionTimeB=actionTimeB;
  }
  public double  getActionTimeB( ){
     return actionTimeB;
  }
  public void setActionTimeC(double actionTimeC){
     this.actionTimeC=actionTimeC;
  }
  public double  getActionTimeC( ){
     return actionTimeC;
  }
  public void setSpeedA(double speedA){
     this.speedA=speedA;
  }
  public double  getSpeedA( ){
     return speedA;
  }
  public void setSpeedB(double speedB){
     this.speedB=speedB;
  }
  public double  getSpeedB( ){
     return speedB;
  }
  public void setSpeedC(double speedC){
     this.speedC=speedC;
  }
  public double  getSpeedC( ){
     return speedC;
  }
  public void setDistanceA(double distanceA){
     this.distanceA=distanceA;
  }
  public double  getDistanceA( ){
     return distanceA;
  }
  public void setDistanceB(double distanceB){
     this.distanceB=distanceB;
  }
  public double  getDistanceB( ){
     return distanceB;
  }
  public void setDistanceC(double distanceC){
     this.distanceC=distanceC;
  }
  public double  getDistanceC( ){
     return distanceC;
  }
  public void setSuperDistanceA(double superDistanceA){
     this.superDistanceA=superDistanceA;
  }
  public double  getSuperDistanceA( ){
     return superDistanceA;
  }
  public void setSuperDistanceB(double superDistanceB){
     this.superDistanceB=superDistanceB;
  }
  public double  getSuperDistanceB( ){
     return superDistanceB;
  }
  public void setSuperDistanceC(double superDistanceC){
     this.superDistanceC=superDistanceC;
  }
  public double  getSuperDistanceC( ){
     return superDistanceC;
  }
  public void setClearanceA(double clearanceA){
     this.clearanceA=clearanceA;
  }
  public double  getClearanceA( ){
     return clearanceA;
  }
  public void setClearanceB(double clearanceB){
     this.clearanceB=clearanceB;
  }
  public double  getClearanceB( ){
     return clearanceB;
  }
  public void setClearanceC(double clearanceC){
     this.clearanceC=clearanceC;
  }
  public double  getClearanceC( ){
     return clearanceC;
  }
  public void setOvershootA(double overshootA){
     this.overshootA=overshootA;
  }
  public double  getOvershootA( ){
     return overshootA;
  }
  public void setOvershootB(double overshootB){
     this.overshootB=overshootB;
  }
  public double  getOvershootB( ){
     return overshootB;
  }
  public void setOvershootC(double overshootC){
     this.overshootC=overshootC;
  }
  public double  getOvershootC( ){
     return overshootC;
  }
  public void setRicochetA(double ricochetA){
     this.ricochetA=ricochetA;
  }
  public double  getRicochetA( ){
     return ricochetA;
  }
  public void setRicochetB(double ricochetB){
     this.ricochetB=ricochetB;
  }
  public double  getRicochetB( ){
     return ricochetB;
  }
  public void setRicochetC(double ricochetC){
     this.ricochetC=ricochetC;
  }
  public double  getRicochetC( ){
     return ricochetC;
  }
  public void setBoundA(double boundA){
     this.boundA=boundA;
  }
  public double  getBoundA( ){
     return boundA;
  }
  public void setBoundB(double boundB){
     this.boundB=boundB;
  }
  public double  getBoundB( ){
     return boundB;
  }
  public void setBoundC(double boundC){
     this.boundC=boundC;
  }
  public double  getBoundC( ){
     return boundC;
  }
  public void setCorrespondingPeriod(double correspondingPeriod){
     this.correspondingPeriod=correspondingPeriod;
  }
  public double  getCorrespondingPeriod( ){
     return correspondingPeriod;
  }
  public void setActionCurrent1(String actionCurrent1){
     this.actionCurrent1=actionCurrent1;
  }
  public String  getActionCurrent1( ){
     return actionCurrent1;
  }
  public void setActionTimeA1(double actionTimeA1){
     this.actionTimeA1=actionTimeA1;
  }
  public double  getActionTimeA1( ){
     return actionTimeA1;
  }
  public void setActionTimeB1(double actionTimeB1){
     this.actionTimeB1=actionTimeB1;
  }
  public double  getActionTimeB1( ){
     return actionTimeB1;
  }
  public void setActionTimeC1(double actionTimeC1){
     this.actionTimeC1=actionTimeC1;
  }
  public double  getActionTimeC1( ){
     return actionTimeC1;
  }
  public void setSpeedA1(double speedA1){
     this.speedA1=speedA1;
  }
  public double  getSpeedA1( ){
     return speedA1;
  }
  public void setSpeedB1(double speedB1){
     this.speedB1=speedB1;
  }
  public double  getSpeedB1( ){
     return speedB1;
  }
  public void setSpeedC1(double speedC1){
     this.speedC1=speedC1;
  }
  public double  getSpeedC1( ){
     return speedC1;
  }
  public void setDistanceA1(double distanceA1){
     this.distanceA1=distanceA1;
  }
  public double  getDistanceA1( ){
     return distanceA1;
  }
  public void setDistanceB1(double distanceB1){
     this.distanceB1=distanceB1;
  }
  public double  getDistanceB1( ){
     return distanceB1;
  }
  public void setDistanceC1(double distanceC1){
     this.distanceC1=distanceC1;
  }
  public double  getDistanceC1( ){
     return distanceC1;
  }
  public void setSuperDistanceA1(double superDistanceA1){
     this.superDistanceA1=superDistanceA1;
  }
  public double  getSuperDistanceA1( ){
     return superDistanceA1;
  }
  public void setSuperDistanceB1(double superDistanceB1){
     this.superDistanceB1=superDistanceB1;
  }
  public double  getSuperDistanceB1( ){
     return superDistanceB1;
  }
  public void setSuperDistanceC1(double superDistanceC1){
     this.superDistanceC1=superDistanceC1;
  }
  public double  getSuperDistanceC1( ){
     return superDistanceC1;
  }
  public void setClearanceA1(double clearanceA1){
     this.clearanceA1=clearanceA1;
  }
  public double  getClearanceA1( ){
     return clearanceA1;
  }
  public void setClearanceB1(double clearanceB1){
     this.clearanceB1=clearanceB1;
  }
  public double  getClearanceB1( ){
     return clearanceB1;
  }
  public void setClearanceC1(double clearanceC1){
     this.clearanceC1=clearanceC1;
  }
  public double  getClearanceC1( ){
     return clearanceC1;
  }
  public void setOvershootA1(double overshootA1){
     this.overshootA1=overshootA1;
  }
  public double  getOvershootA1( ){
     return overshootA1;
  }
  public void setOvershootB1(double overshootB1){
     this.overshootB1=overshootB1;
  }
  public double  getOvershootB1( ){
     return overshootB1;
  }
  public void setOvershootC1(double overshootC1){
     this.overshootC1=overshootC1;
  }
  public double  getOvershootC1( ){
     return overshootC1;
  }
  public void setRicochetA1(double ricochetA1){
     this.ricochetA1=ricochetA1;
  }
  public double  getRicochetA1( ){
     return ricochetA1;
  }
  public void setRicochetB1(double ricochetB1){
     this.ricochetB1=ricochetB1;
  }
  public double  getRicochetB1( ){
     return ricochetB1;
  }
  public void setRicochetC1(double ricochetC1){
     this.ricochetC1=ricochetC1;
  }
  public double  getRicochetC1( ){
     return ricochetC1;
  }
  public void setBoundA1(double boundA1){
     this.boundA1=boundA1;
  }
  public double  getBoundA1( ){
     return boundA1;
  }
  public void setBoundB1(double boundB1){
     this.boundB1=boundB1;
  }
  public double  getBoundB1( ){
     return boundB1;
  }
  public void setBoundC1(double boundC1){
     this.boundC1=boundC1;
  }
  public double  getBoundC1( ){
     return boundC1;
  }
  public void setCorrespondingPeriod1(double correspondingPeriod1){
     this.correspondingPeriod1=correspondingPeriod1;
  }
  public double  getCorrespondingPeriod1( ){
     return correspondingPeriod1;
  }
  /*public void setSwitchonImage(byte[] switchonImage){
     this.switchonImage=switchonImage;
  }
  public byte[]  getSwitchonImage( ){
     return switchonImage;
  }
  public void setSwitchoffImage(byte[] switchoffImage){
     this.switchoffImage=switchoffImage;
  }
  public byte[]  getSwitchoffImage( ){
     return switchoffImage;
  }*/
  public void setCombindFormat(int combindFormat){
     this.combindFormat=combindFormat;
  }
  public int  getCombindFormat( ){
     return combindFormat;
  }
  public void setDivideFormat(int divideFormat){
     this.divideFormat=divideFormat;
  }
  public int  getDivideFormat( ){
     return divideFormat;
  }
   public String getWorkstationCode() {
	return workstationCode;
}
public void setWorkstationCode(String workstationCode) {
	this.workstationCode = workstationCode;
}
public String toString( ){
    return "className=BreakerCharactersTest"+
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
      ",result="+getResult( )+
      ",productTime="+getProductTime( )+
      ",breakerTypeCode="+getBreakerTypeCode( )+
      ",lineName="+getLineName( )+
      ",operatorName="+getOperatorName( )+
      ",numVacuumroomA="+getNumVacuumroomA( )+
      ",numVacuumroomB="+getNumVacuumroomB( )+
      ",numVacuumroomC="+getNumVacuumroomC( )+
      ",actionCurrent="+getActionCurrent( )+
      ",actionTimeA="+getActionTimeA( )+
      ",actionTimeB="+getActionTimeB( )+
      ",actionTimeC="+getActionTimeC( )+
      ",speedA="+getSpeedA( )+
      ",speedB="+getSpeedB( )+
      ",speedC="+getSpeedC( )+
      ",distanceA="+getDistanceA( )+
      ",distanceB="+getDistanceB( )+
      ",distanceC="+getDistanceC( )+
      ",superDistanceA="+getSuperDistanceA( )+
      ",superDistanceB="+getSuperDistanceB( )+
      ",superDistanceC="+getSuperDistanceC( )+
      ",clearanceA="+getClearanceA( )+
      ",clearanceB="+getClearanceB( )+
      ",clearanceC="+getClearanceC( )+
      ",overshootA="+getOvershootA( )+
      ",overshootB="+getOvershootB( )+
      ",overshootC="+getOvershootC( )+
      ",ricochetA="+getRicochetA( )+
      ",ricochetB="+getRicochetB( )+
      ",ricochetC="+getRicochetC( )+
      ",boundA="+getBoundA( )+
      ",boundB="+getBoundB( )+
      ",boundC="+getBoundC( )+
      ",correspondingPeriod="+getCorrespondingPeriod( )+
      ",actionCurrent1="+getActionCurrent1( )+
      ",actionTimeA1="+getActionTimeA1( )+
      ",actionTimeB1="+getActionTimeB1( )+
      ",actionTimeC1="+getActionTimeC1( )+
      ",speedA1="+getSpeedA1( )+
      ",speedB1="+getSpeedB1( )+
      ",speedC1="+getSpeedC1( )+
      ",distanceA1="+getDistanceA1( )+
      ",distanceB1="+getDistanceB1( )+
      ",distanceC1="+getDistanceC1( )+
      ",superDistanceA1="+getSuperDistanceA1( )+
      ",superDistanceB1="+getSuperDistanceB1( )+
      ",superDistanceC1="+getSuperDistanceC1( )+
      ",clearanceA1="+getClearanceA1( )+
      ",clearanceB1="+getClearanceB1( )+
      ",clearanceC1="+getClearanceC1( )+
      ",overshootA1="+getOvershootA1( )+
      ",overshootB1="+getOvershootB1( )+
      ",overshootC1="+getOvershootC1( )+
      ",ricochetA1="+getRicochetA1( )+
      ",ricochetB1="+getRicochetB1( )+
      ",ricochetC1="+getRicochetC1( )+
      ",boundA1="+getBoundA1( )+
      ",boundB1="+getBoundB1( )+
      ",boundC1="+getBoundC1( )+
      ",correspondingPeriod1="+getCorrespondingPeriod1( );
 }
}