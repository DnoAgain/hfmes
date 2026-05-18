package com.proiot.bas.domain;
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

import com.alibaba.fastjson.annotation.JSONField;
import com.proiot.frame.domain.BaseObject;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;
@Entity
@Table(name = "productline_workstation")
public class ProductlineWorkstation  extends BaseObject<ProductlineWorkstation>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="productline_workstation_ID_SEQ")
  @SequenceGenerator(name="productline_workstation_ID_SEQ",sequenceName="productline_workstation_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
 
  //@Pattern(regexp="[a-z,A-Z,-]\\w{1,5}")
 //@Pattern(regexp="[A-Z][A-Z][0-9]*[0-9]*[-]*[0-9]*")
  //@Pattern(regexp="[A-Z][0-9][A-Z][A-Z][0-9]*[0-9]*")
  @Column(name="code")
  private String code;
  @Column(name="productlineseq_code")
  private String productlineseqCode;
  
  @Column(name="productline_seqmac")
  private int  productlineSeqmac;
  
  @Column(name="is_active")
  private boolean isActive;

  
  @Column(name="mac_addr")
  private int macAddr;
  @Column(name="productline_code")
  private String productlineCode;
  @Column(name="factory_code")
  private String factoryCode;
  
  @Column(name="have_computer")
  private boolean haveComputer;
  
  @Column(name="platform_length")
  private short platformLength;
  
  @Column(name="ip_addr")
  private String ipAddr;
  
  @Transient
  private int rfid ;
  
  @Column(name="wbs")
  private String wbs;
  
  @Column(name="switch_no")
  private String switchNo;
  
  @Column(name="sn")
  private String sn;
  
  @Column(name="safelock")
  private int safelock;
  
  @Column(name="enter_datetime")
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date enterDatetime;
  @Column(name="exit_datetime") 
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date exitDatetime;
  
  @Column(name="staff_code")
  private String staffCode;
  
  @Column(name="loadon_enable")
  private int loadonEnable;
  
  @Column(name="loadoff_enable")
  private int loadoffEnable;
  
  @Column(name="mes_code")
  private String mesCode;
  
  
  
  @Column(name="askleave_datetime") 
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date askleaveDatetime;
  
  @Column(name="pc_complete")
  private int pcComplete;
  
  @Column(name="next_macaddr")
  private int nextMacaddr;
  
  
  @Column(name="next_seqcode")
  private String nextSeqcode;
  
  @Column(name="next_seqmac")
  private int nextSeqmac;
  
  @Column(name="asking_platform")
  private boolean askingPlatform;
  
  
  @Column(name="next_wks")
  private String nextWks;
  
  @Column(name="abs_pos")
  private int absPos=0;
  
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
  public void setProductlineseqCode(String productlineseqCode){
     this.productlineseqCode=productlineseqCode;
  }
  public String  getProductlineseqCode( ){
     return productlineseqCode;
  }
  public void setIsActive(boolean isActive){
     this.isActive=isActive;
  }
  public boolean  getIsActive( ){
     return isActive;
  }
  public boolean getHaveComputer() {
	return haveComputer;
}
public void setHaveComputer(boolean haveComputer) {
	this.haveComputer = haveComputer;
}
public void setMacAddr(int macAddr){
     this.macAddr=macAddr;
  }
  public int  getMacAddr( ){
     return macAddr;
  }
  public void setProductlineCode(String productlineCode){
     this.productlineCode=productlineCode;
  }
  public String  getProductlineCode( ){
     return productlineCode;
  }
  public void setFactoryCode(String factoryCode){
     this.factoryCode=factoryCode;
  }
  public String  getFactoryCode( ){
     return factoryCode;
  }
   public short getPlatformLength() {
	return platformLength;
}
public void setPlatformLength(short platformLength) {
	this.platformLength = platformLength;
}
public String getIpAddr() {
	return ipAddr;
}
public void setIpAddr(String ipAddr) {
	this.ipAddr = ipAddr;
}
public int getRfid() {
	return rfid;
}
public void setRfid(int rfid) {
	this.rfid = rfid;
}
public String getWbs() {
	return wbs;
}
public String getSwitchNo() {
	return switchNo;
}
public String getSn() {
	return sn;
}
public void setActive(boolean isActive) {
	this.isActive = isActive;
}
public void setWbs(String wbs) {
	this.wbs = wbs;
}
public void setSwitchNo(String switchNo) {
	this.switchNo = switchNo;
}
public void setSn(String sn) {
	this.sn = sn;
}
public Date getEnterDatetime() {
	return enterDatetime;
}
public Date getExitDatetime() {
	return exitDatetime;
}
public void setEnterDatetime(Date enterDatetime) {
	this.enterDatetime = enterDatetime;
}
public void setExitDatetime(Date exitDatetime) {
	this.exitDatetime = exitDatetime;
}
public String getStaffCode() {
	return staffCode;
}
public void setStaffCode(String staffCode) {
	this.staffCode = staffCode;
}
public int getLoadonEnable() {
	return loadonEnable;
}
public int getLoadoffEnable() {
	return loadoffEnable;
}
public void setLoadonEnable(int loadonEnable) {
	this.loadonEnable = loadonEnable;
}
public void setLoadoffEnable(int loadoffEnable) {
	this.loadoffEnable = loadoffEnable;
}
public int getSafelock() {
	return safelock;
}
public void setSafelock(int safelock) {
	this.safelock = safelock;
}
public Date getAskleaveDatetime() {
	return askleaveDatetime;
}
public void setAskleaveDatetime(Date askleaveDatetime) {
	this.askleaveDatetime = askleaveDatetime;
}

public int getPcComplete() {
	return pcComplete;
}
public void setPcComplete(int pcComplete) {
	this.pcComplete = pcComplete;
}
public int getNextMacaddr() {
	return nextMacaddr;
}
public void setNextMacaddr(int nextMacaddr) {
	this.nextMacaddr = nextMacaddr;
}
public String toString( ){
    return "className=ProductlineWorkstation"+
      ",id="+getId( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",code="+getCode( )+
      ",productlineseqCode="+getProductlineseqCode( )+
      ",version="+getVersion( )+
      ",isActive="+getIsActive( )+
      ",macAddr="+getMacAddr( )+
      ",productlineCode="+getProductlineCode( )+
      ",factoryCode="+getFactoryCode( ) ;
 }

public void  setMesCode(String mesCode) {
	this.mesCode=mesCode;
}
public String getMesCode() {
	return mesCode;
}
public String getNextSeqcode() {
	return nextSeqcode;
}
public void setNextSeqcode(String nextSeqcode) {
	this.nextSeqcode = nextSeqcode;
}
public int getNextSeqmac() {
	return nextSeqmac;
}
public void setNextSeqmac(int nextSeqmac) {
	this.nextSeqmac = nextSeqmac;
}
public int getProductlineSeqmac() {
	return productlineSeqmac;
}
public void setProductlineSeqmac(int productlineSeqmac) {
	this.productlineSeqmac = productlineSeqmac;
}
public boolean isAskingPlatform() {
	return askingPlatform;
}
public void setAskingPlatform(boolean askingPlatform) {
	this.askingPlatform = askingPlatform;
}
public String getNextWks() {
	return nextWks;
}
public void setNextWks(String nextWks) {
	this.nextWks = nextWks;
}
public int getAbsPos() {
	return absPos;
}
public void setAbsPos(int absPos) {
	this.absPos = absPos;
}

}