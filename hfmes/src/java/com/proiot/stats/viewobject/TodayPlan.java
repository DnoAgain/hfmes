package com.proiot.stats.viewobject;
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

public class TodayPlan  {
  
  
  
  private String code;
  
  private String nameCn;
  
  private String nameEn;
  
  
  private String customerCn;
  
  
  private Date actualStartTime;
 
  
  private Date actualEndTime;
  
  private int status;
  
  private String factoryCode;
  
  private String productlineCode;
  
  private Date planStartTime;
  
  private Date planEndTime;
  
  
  private int planQty;
  
  private int completeQty;
  
  private int workingQty;

 
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
  }
  public String getCustomerCn() {
	return customerCn;
}
public void setCustomerCn(String customerCn) {
	this.customerCn = customerCn;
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
   public String toString( ){
    return "className=ProductPlan"+
      ",code="+getCode( )+
      ",actualStartTime="+getActualStartTime( )+
      ",actualEndEnd="+getActualEndTime( )+
      ",status="+getStatus( )+
      ",factoryCode="+getFactoryCode( )+
      ",productlineCode="+getProductlineCode( )+
      ",planStartTime="+getPlanStartTime( )+
      ",planEndTime="+getPlanEndTime( ) ;
 }
}