package com.proiot.product.domain;
import java.io.Serializable;
import java.util.Date;
import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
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
import com.proiot.switchgear.domain.ProductPlanSwitchgear;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;
@Entity
@Table(name = "product_plan_detail_output")
public class ProductPlanDetailOutput  extends BaseObject<ProductPlanDetailOutput>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_plan_detail_output_ID_SEQ")
  @SequenceGenerator(name="product_plan_detail_output_ID_SEQ",sequenceName="product_plan_detail_output_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="serial_no")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="product_code")
  private String productCode;
  @Column(name="plan_code")
  private String planCode;
  
  
  
  @Column(name="complete_datetime")
  private Date completeDatetime;
  @Transient
  private int planDetailId;
  
  
  @OneToOne( cascade = CascadeType.REFRESH,optional = false)
  @JoinColumn(name = "plan_detail_id", referencedColumnName = "id", insertable = true, updatable=true, unique = false)
  ProductPlanSwitchgear  planDetail;
 
  
  @Column(name="completed")
  private int completed;
  
  
  @Column(name="tested")
  private int tested;
  
  @Column(name="platformCode")
  private int platformCode;
  public int getPlatformCode() {
	return platformCode;
}
public void setPlatformCode(int platformCode) {
	this.platformCode = platformCode;
}
  
  public ProductPlanSwitchgear getPlanDetail() {
	return planDetail;
}
public void setPlanDetail(ProductPlanSwitchgear planDetail) {
	this.planDetail = planDetail;
}

public int getPlanDetailId() {
	return planDetailId;
}
public void setPlanDetailId(int planDetailId) {
	this.planDetailId = planDetailId;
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
  public void setProductCode(String productCode){
     this.productCode=productCode;
  }
  public String  getProductCode( ){
     return productCode;
  }
  public void setPlanCode(String planCode){
     this.planCode=planCode;
  }
  public String  getPlanCode( ){
     return planCode;
  }
 
  
  
  public void setCompleteDatetime(Date completeDatetime){
     this.completeDatetime=completeDatetime;
  }
  public Date  getCompleteDatetime( ){
     return completeDatetime;
  }
   public int getCompleted() {
	return completed;
}
public void setCompleted(int completed) {
	this.completed = completed;
}
public int getTested() {
	return tested;
}
public void setTested(int tested) {
	this.tested = tested;
}
public String toString( ){
    return "className=ProductPlanDetailOutput"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",productCode="+getProductCode( )+
      ",planCode="+getPlanCode( )+  
      ",completeDatetime="+getCompleteDatetime( ) ;
 }
}