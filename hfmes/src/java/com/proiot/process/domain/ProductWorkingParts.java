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
@Table(name = "product_working_parts")
public class ProductWorkingParts  extends BaseObject<ProductWorkingParts>{
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  
  @Column(name="breaker_part_code")
  private String breakerPartCode;
  @Column(name="plan_code")
  private String planCode;

  @Column(name="code")
  private String code;
  @Column(name="plan_detail_id")
  private int planDetailId;
  @Column(name="order_code")
  private String orderCode;
  @Column(name="barcode")
  private String barcode;
  @Column(name="need_barcodescan")
  private boolean needBarcodescan;
  @Column(name="qty")
  private int qty;
  @Column(name="complete_qty")
  private int completeQty;
  @Column(name="load_location_code")
  private String loadLocationCode;
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_working_parts_ID_SEQ")
  @SequenceGenerator(name="product_working_parts_ID_SEQ",sequenceName="product_working_parts_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  
  @Column(name="part_serial_codes")
  private String partSerialCodes;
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
  public void setBreakerPartCode(String breakerCode){
     this.breakerPartCode=breakerCode;
  }
  public String  getBreakerPartCode( ){
     return breakerPartCode;
  }
  public void setPlanCode(String planCode){
     this.planCode=planCode;
  }
  public String  getPlanCode( ){
     return planCode;
  }
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
  }
  public void setPlanDetailId(int planDetailId){
     this.planDetailId=planDetailId;
  }
  public int  getPlanDetailId( ){
     return planDetailId;
  }
  public void setOrderCode(String orderCode){
     this.orderCode=orderCode;
  }
  public String  getOrderCode( ){
     return orderCode;
  }
  public void setBarcode(String barcode){
     this.barcode=barcode;
  }
  public String  getBarcode( ){
     return barcode;
  }
  public void setNeedBarcodescan(boolean needBarcodescan){
     this.needBarcodescan=needBarcodescan;
  }
  public boolean  getNeedBarcodescan( ){
     return needBarcodescan;
  }
  public void setQty(int qty){
     this.qty=qty;
  }
  public int  getQty( ){
     return qty;
  }
  public void setCompleteQty(int completeQty){
     this.completeQty=completeQty;
  }
  public int  getCompleteQty( ){
     return completeQty;
  }
  public void setLoadLocationCode(String loadLocationCode){
     this.loadLocationCode=loadLocationCode;
  }
  public String  getLoadLocationCode( ){
     return loadLocationCode;
  }
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
   public String getPartSerialCodes() {
	return partSerialCodes;
}
public void setPartSerialCodes(String partSerialCodes) {
	this.partSerialCodes = partSerialCodes;
}
public String toString( ){
    return "className=ProductWorkingParts"+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",breakerCode="+getBreakerPartCode( )+
      ",planCode="+getPlanCode( )+
      ",code="+getCode( )+
      ",planDetailId="+getPlanDetailId( )+
      ",orderCode="+getOrderCode( )+
      ",barcode="+getBarcode( )+
      ",needBarcodescan="+getNeedBarcodescan( )+
      ",qty="+getQty( )+
      ",completeQty="+getCompleteQty( )+
      ",loadLocationCode="+getLoadLocationCode( )+
      ",id="+getId( ) ;
 }
}