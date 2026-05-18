package com.proiot.product.domain;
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
@Table(name = "product_plan_breaker")
public class ProductPlanBreaker  extends BaseObject<ProductPlanBreaker>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_plan_breaker_ID_SEQ")
  @SequenceGenerator(name="product_plan_breaker_ID_SEQ",sequenceName="product_plan_breaker_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="serial_code")
  private String serialCode;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="qty")
  private int qty;
  @Column(name="wbs")
  private String wbs;
  @Column(name="order_no")
  private String orderNo;
  @Column(name="complete_qty")
  private int completeQty;
  @Column(name="working_qty")
  private int workingQty;
  @Column(name="customer_name_cn")
  private String customerNameCn;
  @Column(name="asn")
  private String asn;
  @Column(name="bsn")
  private String bsn;
  @Column(name="csn")
  private String csn;
  @Column(name="jasn")
  private String jasn;
  @Column(name="jbsn")
  private String jbsn;
  @Column(name="jcsn")
  private String jcsn;
  
  
  @Column(name="lijua1")
  private String lijua1;
  
  @Column(name="lijua2")
  private String lijua2;
  
  @Column(name="lijub1")
  private String lijub1;
  
  @Column(name="lijub2")
  private String lijub2;
  
  @Column(name="lijuc1")
  private String lijuc1;
  
  @Column(name="lijuc2")
  private String lijuc2;
  
  @Column(name="complete_date")
  private Date completeDate;
  
  @Column(name="plan_start_datetime")
  private Date planStartDatetime;
  
  @Column(name="plan_end_datetime")
  private Date planEndDatetime;
  
  @Column(name="actual_start_datetime")
  @JSONField(format = "yyyy-MM-dd HH:mm")
  private Date actualStartDatetime;
  
  @Column(name="actual_end_datetime")
  @JSONField(format = "yyyy-MM-dd HH:mm")
  private Date actualEndDatetime;
  
  
  @Column(name="insulatedbarrela")
  private String insulatedbarrela;
  @Column(name="insulatedbarrelb")
  private String insulatedbarrelb;
  @Column(name="insulatedbarrelc")
  private String insulatedbarrelc;
  
  public String getInsulatedbarrela() {
	return insulatedbarrela;
}
public void setInsulatedbarrela(String insulatedbarrela) {
	this.insulatedbarrela = insulatedbarrela;
}
public String getInsulatedbarrelb() {
	return insulatedbarrelb;
}
public void setInsulatedbarrelb(String insulatedbarrelb) {
	this.insulatedbarrelb = insulatedbarrelb;
}
public String getInsulatedbarrelc() {
	return insulatedbarrelc;
}
public void setInsulatedbarrelc(String insulatedbarrelc) {
	this.insulatedbarrelc = insulatedbarrelc;
}
@Transient
  private String checker;
  public String getChecker() {
	return checker;
}
public void setChecker(String checker) {
	this.checker = checker;
}
public String getCheckTime() {
	return checkTime;
}
public void setCheckTime(String checkTime) {
	this.checkTime = checkTime;
}
@Transient
  private String checkTime;
  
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
  public void setQty(int qty){
     this.qty=qty;
  }
  public int  getQty( ){
     return qty;
  }
  public void setWbs(String wbs){
     this.wbs=wbs;
  }
  public String  getWbs( ){
     return wbs;
  }
  public void setOrderNo(String orderNo){
     this.orderNo=orderNo;
  }
  public String  getOrderNo( ){
     return orderNo;
  }
  public void setCompleteQty(int completeQty){
     this.completeQty=completeQty;
  }
  public int  getCompleteQty( ){
     return completeQty;
  }
  public void setWorkingQty(int workingQty){
     this.workingQty=workingQty;
  }
  public int  getWorkingQty( ){
     return workingQty;
  }
  public void setCustomerNameCn(String customerNameCn){
     this.customerNameCn=customerNameCn;
  }
  public String  getCustomerNameCn( ){
     return customerNameCn;
  }
  public void setAsn(String asn){
     this.asn=asn;
  }
  public String  getAsn( ){
     return asn;
  }
  public void setBsn(String bsn){
     this.bsn=bsn;
  }
  public String  getBsn( ){
     return bsn;
  }
  public void setCsn(String csn){
     this.csn=csn;
  }
  public String  getCsn( ){
     return csn;
  }
  public void setJasn(String jasn){
     this.jasn=jasn;
  }
  public String  getJasn( ){
     return jasn;
  }
  public void setJbsn(String jbsn){
     this.jbsn=jbsn;
  }
  public String  getJbsn( ){
     return jbsn;
  }
  public void setJcsn(String jcsn){
     this.jcsn=jcsn;
  }
  public String  getJcsn( ){
     return jcsn;
  }
 
   public Date getCompleteDate() {
	return completeDate;
}
public void setCompleteDate(Date completeDate) {
	this.completeDate = completeDate;
}
public String getLijua1() {
	return lijua1;
}
public void setLijua1(String lijua1) {
	this.lijua1 = lijua1;
}
public String getLijua2() {
	return lijua2;
}
public void setLijua2(String lijua2) {
	this.lijua2 = lijua2;
}
public String getLijub1() {
	return lijub1;
}
public void setLijub1(String lijub1) {
	this.lijub1 = lijub1;
}
public String getLijub2() {
	return lijub2;
}
public void setLijub2(String lijub2) {
	this.lijub2 = lijub2;
}
public String getLijuc1() {
	return lijuc1;
}
public void setLijuc1(String lijuc1) {
	this.lijuc1 = lijuc1;
}
public String getLijuc2() {
	return lijuc2;
}
public void setLijuc2(String lijuc2) {
	this.lijuc2 = lijuc2;
}
public String getSerialCode() {
	return serialCode;
}
public void setSerialCode(String serialCode) {
	this.serialCode = serialCode;
}
public Date getPlanStartDatetime() {
	return planStartDatetime;
}
public void setPlanStartDatetime(Date planStartDatetime) {
	this.planStartDatetime = planStartDatetime;
}
public Date getPlanEndDatetime() {
	return planEndDatetime;
}
public void setPlanEndDatetime(Date planEndDatetime) {
	this.planEndDatetime = planEndDatetime;
}
public Date getActualStartDatetime() {
	return actualStartDatetime;
}
public void setActualStartDatetime(Date actualStartDatetime) {
	this.actualStartDatetime = actualStartDatetime;
}
public Date getActualEndDatetime() {
	return actualEndDatetime;
}
public void setActualEndDatetime(Date actualEndDatetime) {
	this.actualEndDatetime = actualEndDatetime;
}
public String toString( ){
    return "className=ProductPlanBreaker"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",qty="+getQty( )+
      ",wbs="+getWbs( )+
      ",orderNo="+getOrderNo( )+
      ",completeQty="+getCompleteQty( )+
      ",workingQty="+getWorkingQty( )+
      ",customerNameCn="+getCustomerNameCn( )+
      ",asn="+getAsn( )+
      ",bsn="+getBsn( )+
      ",csn="+getCsn( )+
      ",jasn="+getJasn( )+
      ",jbsn="+getJbsn( )+
      ",jcsn="+getJcsn( ) ;
 }
}