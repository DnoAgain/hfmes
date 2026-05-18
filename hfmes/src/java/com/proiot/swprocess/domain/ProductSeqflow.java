package com.proiot.swprocess.domain;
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
@Table(name = "product_seqflow")
public class ProductSeqflow  extends BaseObject<ProductSeqflow>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_seqflow_ID_SEQ")
  @SequenceGenerator(name="product_seqflow_ID_SEQ",sequenceName="product_seqflow_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="operator_name")
  private String operatorName;
  @Column(name="seq_code")
  private String seqCode;
  @Column(name="flow_index")
  private int flowIndex;
  @Column(name="product_id")
  private int productId;
  @Column(name="seq_mac_addr")
  private int seqMacAddr;
  @Column(name="wk_mac_addr")
  private int wkMacAddr;
  @Column(name="wk_namecn")
  private String wkNamecn;
  
  @Column(name="enter_time")
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date enterTime;
  
  @Column(name="exit_time")
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date exitTime;
  
  @Column(name="plan_exit_time")
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date planExitTime;
  
  @Column(name="apply_exit_time")
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date applyExitTime;
  
  @Column(name="plan_enter_time")
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date planEnterTime;
  @Column(name="operator_id")
  private int operatorId;

  @Column(name="code")
  private String code;
  
  @Column(name="locked")
  private int locked;
  @Column(name="canceled")
  private int canceled;
  
  @Column(name="bypass")
  private int bypass;
  
  @Column(name="mes_in")
  private int mesIn;
  @Column(name="mes_out")
  private int mesOut;
  
  @Column(name="platformCode")
  private int platformCode;
  
  @Transient
  private String remark1;
  
  @Transient
  private String wbs;
  
  
  public String getWbs() {
	return wbs;
}
public void setWbs(String wbs) {
	this.wbs = wbs;
}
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
  public void setOperatorName(String operatorName){
     this.operatorName=operatorName;
  }
  public String  getOperatorName( ){
     return operatorName;
  }
  public void setSeqCode(String seqCode){
     this.seqCode=seqCode;
  }
  public String  getSeqCode( ){
     return seqCode;
  }
  public void setFlowIndex(int flowIndex){
     this.flowIndex=flowIndex;
  }
  public int  getFlowIndex( ){
     return flowIndex;
  }
  public void setProductId(int productId){
     this.productId=productId;
  }
  public int  getProductId( ){
     return productId;
  }
  public void setSeqMacAddr(int seqMacAddr){
     this.seqMacAddr=seqMacAddr;
  }
  public int  getSeqMacAddr( ){
     return seqMacAddr;
  }
  public void setWkMacAddr(int wkMacAddr){
     this.wkMacAddr=wkMacAddr;
  }
  public int  getWkMacAddr( ){
     return wkMacAddr;
  }
  public void setWkNamecn(String wkNamecn){
     this.wkNamecn=wkNamecn;
  }
  public String  getWkNamecn( ){
     return wkNamecn;
  }
  public void setEnterTime(Date enterTime){
     this.enterTime=enterTime;
  }
  public Date  getEnterTime( ){
     return enterTime;
  }
  public void setExitTime(Date exitTime){
     this.exitTime=exitTime;
  }
  public Date  getExitTime( ){
     return exitTime;
  }
  public void setPlanExitTime(Date planExitTime){
     this.planExitTime=planExitTime;
  }
  public Date  getPlanExitTime( ){
     return planExitTime;
  }
  public void setPlanEnterTime(Date planEnterTime){
     this.planEnterTime=planEnterTime;
  }
  public Date  getPlanEnterTime( ){
     return planEnterTime;
  }
  public void setOperatorId(int operatorId){
     this.operatorId=operatorId;
  }
  public int  getOperatorId( ){
     return operatorId;
  }
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
  }
  
public Date getApplyExitTime() {
	return applyExitTime;
}
public void setApplyExitTime(Date applyExitTime) {
	this.applyExitTime = applyExitTime;
}
public int getLocked() {
	return locked;
}
public void setLocked(int locked) {
	this.locked = locked;
}
public String getRemark1() {
	return remark1;
}
public void setRemark1(String remark1) {
	this.remark1 = remark1;
}
public int getCanceled() {
	return canceled;
}
public void setCanceled(int canceled) {
	this.canceled = canceled;
}
public int getBypass() {
	return bypass;
}
public void setBypass(int bypass) {
	this.bypass = bypass;
}
public int getMesIn() {
	return mesIn;
}
public int getMesOut() {
	return mesOut;
}
public void setMesIn(int mesIn) {
	this.mesIn = mesIn;
}
public void setMesOut(int mesOut) {
	this.mesOut = mesOut;
}
public int getPlatformCode() {
	return platformCode;
}
public void setPlatformCode(int platformCode) {
	this.platformCode = platformCode;
}
public String toString( ){
    return "className=ProductSeqflow"+
      ",id="+getId( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",operatorName="+getOperatorName( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",seqCode="+getSeqCode( )+
      ",flowIndex="+getFlowIndex( )+
      ",productId="+getProductId( )+
      ",seqMacAddr="+getSeqMacAddr( )+
      ",wkMacAddr="+getWkMacAddr( )+
      ",wkNamecn="+getWkNamecn( )+
      ",enterTime="+getEnterTime( )+
      ",exitTime="+getExitTime( )+
      ",planExitTime="+getPlanExitTime( )+
      ",planEnterTime="+getPlanEnterTime( )+
      ",operatorId="+getOperatorId( )+
      ",code="+getCode( ) ;
 }
}