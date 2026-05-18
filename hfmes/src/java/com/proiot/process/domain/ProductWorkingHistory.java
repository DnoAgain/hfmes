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
@Table(name = "product_working_history")
public class ProductWorkingHistory  extends BaseObject<ProductWorkingHistory>{
  @Column(name="breaker_part_code")
  private String breakerPartCode;
  @Column(name="code")
  private String code;
  @Column(name="plan_detail_id")
  private int planDetailId;
  @Column(name="barcode")
  private String barcode;
  @Column(name="complete_qty")
  private int completeQty;
  @Column(name="load_location_code")
  private String loadLocationCode;
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_working_history_ID_SEQ")
  @SequenceGenerator(name="product_working_history_ID_SEQ",sequenceName="product_working_history_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  public void setBreakerPartCode(String breakerPartCode){
     this.breakerPartCode=breakerPartCode;
  }
  public String  getBreakerPartCode( ){
     return breakerPartCode;
  }
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
  }
  public String getNameCn() {
	return nameCn;
}
public String getNameEn() {
	return nameEn;
}
public void setNameCn(String nameCn) {
	this.nameCn = nameCn;
}
public void setNameEn(String nameEn) {
	this.nameEn = nameEn;
}
public void setPlanDetailId(int planDetailId){
     this.planDetailId=planDetailId;
  }
  public int  getPlanDetailId( ){
     return planDetailId;
  }
  public void setBarcode(String barcode){
     this.barcode=barcode;
  }
  public String  getBarcode( ){
     return barcode;
  }
  public void setCompleteQty(int completeQty){
     this.completeQty=completeQty;
  }
  public int  getCompleteQty( ){
     return completeQty;
  }
  public void setOperationLocationCode(String loadLocationCode){
     this.loadLocationCode=loadLocationCode;
  }
  public String  getOperationLocationCode( ){
     return loadLocationCode;
  }
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
   public String toString( ){
    return "className=ProductWorkingHistory"+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",breakerPartCode="+getBreakerPartCode( )+
      ",code="+getCode( )+
      ",planDetailId="+getPlanDetailId( )+
      ",barcode="+getBarcode( )+
      ",completeQty="+getCompleteQty( )+
      ",loadLocationCode="+getOperationLocationCode( )+
      ",id="+getId( ) ;
 }
}