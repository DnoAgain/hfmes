package com.proiot.plc.domain;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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

import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.frame.domain.BaseObject;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;
@Entity
@Table(name = "plc_status")
public class PlcStatus  extends BaseObject<PlcStatus>{
	
 @Column(name="code") 
 private String  code;	
 @Column(name="wk_namecn") 
 private String  wkNamecn;	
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
  @Column(name="mes_control")
  private boolean mesControl;
  @Column(name="plc_start")
  private boolean plcStart;
  @Column(name="plc_ask_stop")
  private boolean plcAskStop;
  @Column(name="boolean2")
  private boolean boolean2;
  @Column(name="boolean1")
  private boolean boolean1;
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="plc_status_ID_SEQ")
  @SequenceGenerator(name="plc_status_ID_SEQ",sequenceName="plc_status_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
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
  public void setFullIndication(boolean fullIndiction){
     this.fullIndication=fullIndiction;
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
  public void setMesControl(boolean mesControl){
     this.mesControl=mesControl;
  }
  public boolean  getMesControl( ){
     return mesControl;
  }
  public void setPlcStart(boolean plcStart){
     this.plcStart=plcStart;
  }
  public boolean  getPlcStart( ){
     return plcStart;
  }
  public void setPlcAskStop(boolean plcAskStop){
     this.plcAskStop=plcAskStop;
  }
  public boolean  getPlcAskStop( ){
     return plcAskStop;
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
   public String getCode() {
	return code;
}
public void setCode(String code) {
	this.code = code;
}
public String toString( ){
    return "className=PlcStatus"+
      ",macAddr="+getMacAddr( )+
      ",platformCode="+getPlatformCode( )+
      ",targetAddr="+getTargetAddr( )+
      ",fullIndiction="+getFullIndication( )+
      ",workReady="+getWorkReady( )+
      ",workComplete="+getWorkComplete( )+
      ",enterable="+getEnterable( )+
      ",entering="+getEntering( )+
      ",exitable="+getExitable( )+
      ",exiting="+getExiting( )+
      ",int1="+getInt1( )+
      ",int2="+getInt2( )+
      ",mesControl="+getMesControl( )+
      ",plcStart="+getPlcStart( )+
      ",plcAskStop="+getPlcAskStop( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",boolean2="+getBoolean2( )+
      ",boolean1="+getBoolean1( )+
      ",id="+getId( ) ;
 }
@Transient
private String productSns[]=null;
@Transient
private ArrayList<String>  breakersns=new  ArrayList<String>();
public void setProductSns(String[] productSn) {
	
	 this.productSns=productSn;
}
public  String[] getProductSns() {
	
	return productSns;
}

@Transient
private String productInfos[]=null;
public void setProductInfos(String[] productInfos) {
	
	 this.productInfos=productInfos;
}
public  String[] getProductInfos() {
	
	return productInfos;
}

@Transient
private String category="";
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}

@Transient
private String wbs="";


public String getWbs() {
	return wbs;
}
public void setWbs(String wbs) {
	this.wbs = wbs;
}
@Transient
private String customer="";


public String getCustomer() {
	return customer;
}
public void setCustomer(String customer) {
	this.customer = customer;
}
@Transient
private List<ProductlineSequence> seqs=null;
public List<ProductlineSequence> getSeqs() {
	return seqs;
}
public void setSeqs(List<ProductlineSequence> seqs) {
	this.seqs = seqs;
}
public ArrayList<String> getBreakersns() {
	return breakersns;
}
public void setBreakersns(ArrayList<String> breakersns) {
	this.breakersns = breakersns;
}

@Transient
private int longPlatformInDuiduo=0;
@Transient
private int shortPlatformInDuiduo=0;
public int getLongPlatformInDuiduo() {
	return longPlatformInDuiduo;
}
public void setLongPlatformInDuiduo(int longPlatformInDuiduo) {
	this.longPlatformInDuiduo = longPlatformInDuiduo;
}
public int getShortPlatformInDuiduo() {
	return shortPlatformInDuiduo;
}
public void setShortPlatformInDuiduo(int shortPlatformInDuiduo) {
	this.shortPlatformInDuiduo = shortPlatformInDuiduo;
}
public String getWkNamecn() {
	return wkNamecn;
}
public void setWkNamecn(String wkNamecn) {
	this.wkNamecn = wkNamecn;
}
}