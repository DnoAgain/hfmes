package com.proiot.process.domain;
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
@Table(name = "vstation")

public class Vstation  extends BaseObject<Vstation>{
  @Column(name="mac_addr")
  private int macAddr;
  @Column(name="platform_code")
  private int platformCode;
  @Column(name="target_addr")
  private int targetAddr;
  @Column(name="full_indication")
  private boolean fullIndication;
  @Column(name="work_ready")
  private boolean workReady;
  @Column(name="work_complete")
  private boolean workComplete;
  @Column(name="enterable")
  private boolean enterable;
  @Column(name="entering")
  private boolean entering;
  @Column(name="exitable")
  private boolean exitable;
  @Column(name="exiting")
  private boolean exiting;
  @Column(name="int1")
  private int int1;
  @Column(name="int2")
  private int int2;
  @Column(name="boolean2")
  private boolean boolean2;
  @Column(name="boolean1")
  private boolean boolean1;
  
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="vstation_ID_SEQ")
  @SequenceGenerator(name="vstation_ID_SEQ",sequenceName="vstation_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
@Size(min = 3, max = 6)
@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Column(name="wk_namecn")
  private String wkNamecn;
  @Column(name="mes_code")
  private String mesCode;
  @Column(name="askdata")
  private boolean askdata;
  @Column(name="askremove")
  private boolean askremove;
  @Column(name="product_sn")
  private String productSn;
  @Column(name="enter_time")
  private Date enterTime;
  @Column(name="staff_code")
  private String staffCode;
  @Column(name="staff_name")
  private String staffName;
  @Column(name="qc_status")
  private int qcStatus;
  @Column(name="askhelp")
  private boolean askhelp;
  @Column(name="askleak")
  private boolean askleak;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="chubicar_in")
  private boolean chubicarIn;
  @Transient
  private String enterTimeView;
  
  private int seqmacAddr;
  @Column(name="seqmac_addr")
  
  public void setMacAddr(int macAddr){
     this.macAddr=macAddr;
  }
  public int  getMacAddr( ){
     return macAddr;
  }
  public void setPlatformCode(int platformCode){
     this.platformCode=platformCode;
  }
  public int  getPlatformCode( ){
     return platformCode;
  }
  public void setTargetAddr(int targetAddr){
     this.targetAddr=targetAddr;
  }
  public int  getTargetAddr( ){
     return targetAddr;
  }
  public void setFullIndication(boolean fullIndication){
     this.fullIndication=fullIndication;
  }
  public boolean  getFullIndication( ){
     return fullIndication;
  }
  public void setWorkReady(boolean workReady){
     this.workReady=workReady;
  }
  public boolean  getWorkReady( ){
     return workReady;
  }
  public void setWorkComplete(boolean workComplete){
     this.workComplete=workComplete;
  }
  public boolean  getWorkComplete( ){
     return workComplete;
  }
  public void setEnterable(boolean enterable){
     this.enterable=enterable;
  }
  public boolean  getEnterable( ){
     return enterable;
  }
  public void setEntering(boolean entering){
     this.entering=entering;
  }
  public boolean  getEntering( ){
     return entering;
  }
  public void setExitable(boolean exitable){
     this.exitable=exitable;
  }
  public boolean  getExitable( ){
     return exitable;
  }
  public void setExiting(boolean exiting){
     this.exiting=exiting;
  }
  public boolean  getExiting( ){
     return exiting;
  }
  public void setInt1(int int1){
     this.int1=int1;
  }
  public int  getInt1( ){
     return int1;
  }
  public void setInt2(int int2){
     this.int2=int2;
  }
  public int  getInt2( ){
     return int2;
  }
  public void setBoolean2(boolean boolean2){
     this.boolean2=boolean2;
  }
  public boolean  getBoolean2( ){
     return boolean2;
  }
  public void setBoolean1(boolean boolean1){
     this.boolean1=boolean1;
  }
  public boolean  getBoolean1( ){
     return boolean1;
  }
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
  public void setWkNamecn(String wkNamecn){
     this.wkNamecn=wkNamecn;
  }
  public String  getWkNamecn( ){
     return wkNamecn;
  }
  public void setMesCode(String mesCode){
     this.mesCode=mesCode;
  }
  public String  getMesCode( ){
     return mesCode;
  }
  public void setAskdata(boolean askdata){
     this.askdata=askdata;
  }
  public boolean  getAskdata( ){
     return askdata;
  }
  public void setAskremove(boolean askremove){
     this.askremove=askremove;
  }
  public boolean  getAskremove( ){
     return askremove;
  }
  public void setProductSn(String productSn){
     this.productSn=productSn;
  }
  public String  getProductSn( ){
     return productSn;
  }
  public void setEnterTime(Date enterTime){
     this.enterTime=enterTime;
  }
  public Date  getEnterTime( ){
     return enterTime;
  }
  public void setStaffCode(String staffCode){
     this.staffCode=staffCode;
  }
  public String  getStaffCode( ){
     return staffCode;
  }
  public void setStaffName(String staffName){
     this.staffName=staffName;
  }
  public String  getStaffName( ){
     return staffName;
  }
  public void setQcStatus(int qcStatus){
     this.qcStatus=qcStatus;
  }
  public int  getQcStatus( ){
     return qcStatus;
  }
  public void setAskhelp(boolean askhelp){
     this.askhelp=askhelp;
  }
  public boolean  getAskhelp( ){
     return askhelp;
  }
  public void setAskleak(boolean askleak){
     this.askleak=askleak;
  }
  public boolean  getAskleak( ){
     return askleak;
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
   public String getEnterTimeView() {
	return enterTimeView;
}
public void setEnterTimeView(String enterTimeView) {
	this.enterTimeView = enterTimeView;
}
public boolean isChubicarIn() {
	return chubicarIn;
}
public void setChubicarIn(boolean chubicarIn) {
	this.chubicarIn = chubicarIn;
}
public int getSeqmacAddr() {
	return seqmacAddr;
}
public void setSeqmacAddr(int seqmacAddr) {
	this.seqmacAddr = seqmacAddr;
}
public String toString( ){
    return "className=Vstation"+
      ",macAddr="+getMacAddr( )+
      ",platformCode="+getPlatformCode( )+
      ",targetAddr="+getTargetAddr( )+
      ",fullIndication="+getFullIndication( )+
      ",workReady="+getWorkReady( )+
      ",workComplete="+getWorkComplete( )+
      ",enterable="+getEnterable( )+
      ",entering="+getEntering( )+
      ",exitable="+getExitable( )+
      ",exiting="+getExiting( )+
      ",int1="+getInt1( )+
      ",int2="+getInt2( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",boolean2="+getBoolean2( )+
      ",boolean1="+getBoolean1( )+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",wkNamecn="+getWkNamecn( )+
      ",mesCode="+getMesCode( )+
      ",askdata="+getAskdata( )+
      ",askremove="+getAskremove( )+
      ",productSn="+getProductSn( )+
      ",enterTime="+getEnterTime( )+
      ",staffCode="+getStaffCode( )+
      ",staffName="+getStaffName( )+
      ",qcStatus="+getQcStatus( )+
      ",askhelp="+getAskhelp( )+
      ",askleak="+getAskleak( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( ) ;
 }
}