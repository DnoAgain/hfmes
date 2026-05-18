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
import javax.validation.constraints.Null;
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
@Table(name = "product_plan")
public class ProductPlan  extends BaseObject<ProductPlan>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_plan_ID_SEQ")
  @SequenceGenerator(name="product_plan_ID_SEQ",sequenceName="product_plan_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
//@Size(min = 3, max = 6)
//@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  
  @Column(name="customer_order")
  private String customerOrder;
  
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="actual_start_time",nullable=true) 
  //@NullableDate
  private Date actualStartTime;
  @Column(name="actual_end_time",nullable=true) 
  //@NullableDate
  private Date actualEndTime;
  @Column(name="status")
  private int status;
  @Column(name="factory_code")
  private String factoryCode;
  @Column(name="productline_code")
  private String productlineCode;
  @Column(name="plan_start_time")
  private Date planStartTime;
  @Column(name="plan_end_time")
  private Date planEndTime;
  
  @Column(name="plan_qty")
  private int planQty;
  @Column(name="complete_qty")
  private int completeQty;
  @Column(name="working_qty")
  private int workingQty;
  
  @Column(name="breaker_qty")
  private int breakerQty;
  @Column(name="breaker_complete_qty")
  private int breakerCompleteQty;
  
  @Column(name="router_qty")
  private int routerQty;
  @Column(name="router_complete_qty")
  private int routerCompleteQty;
  
  @Column(name="plan_complete_breaker_time")
  private Date planCompleteBreakerTime;
  @Column(name="plan_complete_router_time")
  private Date planCompleteRouterTime;


@Transient
  public static int Status_New=0;/**新建**/
  @Transient
  public static int Status_Approved=1; /***已经下发***/
  @Transient
  public static int Status_Running=2; /***正在生产运行***/
  @Transient
  public static int Status_Completed=3;/***已经完成***/
  @Transient
  public static int Status_Frozen=4;/***已经冻结，执行中止，可以变成Status_Running(重启)***/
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
  public void setActualStartTime(Date actualStartTime){
     this.actualStartTime=actualStartTime;
  }
  public Date  getActualStartTime( ){
     return actualStartTime;
  }
  public void setActualEndTime(Date actualEndEnd){
     this.actualEndTime=actualEndEnd;
  }
  public Date  getActualEndTime(){
     return actualEndTime;
  }
  public void setStatus(int status){
     this.status=status;
  }
  public int  getStatus( ){
     return status;
  }
  public void setFactoryCode(String factoryCode){
     this.factoryCode=factoryCode;
  }
  public String  getFactoryCode( ){
     return factoryCode;
  }
  public void setProductlineCode(String productlineCode){
     this.productlineCode=productlineCode;
  }
  public String  getProductlineCode( ){
     return productlineCode;
  }
  public void setPlanStartTime(Date planStartTime){
     this.planStartTime=planStartTime;
  }
  public Date  getPlanStartTime( ){
     return planStartTime;
  }
  public void setPlanEndTime(Date planEndTime){
     this.planEndTime=planEndTime;
  }
  public Date  getPlanEndTime( ){
     return planEndTime;
  }
  public int getPlanQty() {
		return planQty;
  }

  public void setPlanQty(int planQty) {
		this.planQty = planQty;
  }

  public int getCompleteQty() {
		return completeQty;
  }

  public void setCompleteQty(int completeQty) {
		this.completeQty = completeQty;
  }

  public int getWorkingQty() {
		return workingQty;
  }

  public void setWorkingQty(int workingQty) {
		this.workingQty = workingQty;
  }
   public String getCustomerOrder() {
	return customerOrder;
}
public void setCustomerOrder(String customerOrder) {
	this.customerOrder = customerOrder;
}
public int getBreakerQty() {
	return breakerQty;
}
public void setBreakerQty(int breakerQty) {
	this.breakerQty = breakerQty;
}
public int getBreakerCompleteQty() {
	return breakerCompleteQty;
}
public void setBreakerCompleteQty(int breakerCompleteQty) {
	this.breakerCompleteQty = breakerCompleteQty;
}
public int getRouterQty() {
	return routerQty;
}
public void setRouterQty(int routerQty) {
	this.routerQty = routerQty;
}
public int getRouterCompleteQty() {
	return routerCompleteQty;
}
public void setRouterCompleteQty(int routerCompleteQty) {
	this.routerCompleteQty = routerCompleteQty;
}
public Date getPlanCompleteBreakerTime() {
	return planCompleteBreakerTime;
}
public void setPlanCompleteBreakerTime(Date planCompleteBreakerTime) {
	this.planCompleteBreakerTime = planCompleteBreakerTime;
}
public Date getPlanCompleteRouterTime() {
	return planCompleteRouterTime;
}
public void setPlanCompleteRouterTime(Date planCompleteRouterTime) {
	this.planCompleteRouterTime = planCompleteRouterTime;
}
public String toString( ){
    return "className=ProductPlan"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",actualStartTime="+getActualStartTime( )+
      ",actualEndEnd="+getActualEndTime( )+
      ",status="+getStatus( )+
      ",factoryCode="+getFactoryCode( )+
      ",productlineCode="+getProductlineCode( )+
      ",planStartTime="+getPlanStartTime( )+
      ",planEndTime="+getPlanEndTime( ) ;
 }
}