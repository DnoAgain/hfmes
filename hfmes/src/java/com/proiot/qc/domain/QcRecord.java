package com.proiot.qc.domain;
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
@Table(name = "qc_record")
public class QcRecord  extends BaseObject<QcRecord>{
 



public static final int Mohe = 1;

public static final int JixieTexing = 2;

public static final int NaiYa = 3;

public static final int ErciNaiya = 4;

public static final int Zhongjian = 5;

@Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="qc_record_ID_SEQ")
  @SequenceGenerator(name="qc_record_ID_SEQ",sequenceName="qc_record_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="station_code")
  private String stationCode;
  @Column(name="product_id")
  private String productId;
  @Column(name="product_type")
  private String productType;
  @Column(name="begin_time")
  private Date beginTime;
  @Column(name="end_time")
  private Date endTime;
  @Column(name="result")
  private int result;
  @Column(name="test_unit")
  private String testUnit="";
  @Column(name="unit_seq")
  private int unitSeq=0;
  @Column(name="testor")
  private String testor;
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
  public void setNameEn(String nameEn){
     this.nameEn=nameEn;
  }
  public String  getNameEn( ){
     return nameEn;
  }
  public void setNameCn(String nameCn){
     this.nameCn=nameCn;
  }
  public String  getNameCn( ){
     return nameCn;
  }
  public void setStationCode(String stationCode){
     this.stationCode=stationCode;
  }
  public String  getStationCode( ){
     return stationCode;
  }
  public void setProductId(String productId){
     this.productId=productId;
  }
  public String  getProductId( ){
     return productId;
  }
  public void setProductType(String productType){
     this.productType=productType;
  }
  public String  getProductType( ){
     return productType;
  }
  public void setBeginTime(Date beginTime){
     this.beginTime=beginTime;
  }
  public Date  getBeginTime( ){
     return beginTime;
  }
  public void setEndTime(Date endTime){
     this.endTime=endTime;
  }
  public Date  getEndTime( ){
     return endTime;
  }
  public void setResult(int result){
     this.result=result;
  }
  public int  getResult( ){
     return result;
  }
   public String getTestUnit() {
	return testUnit;
}
public void setTestUnit(String testUnit) {
	this.testUnit = testUnit;
}
public int getUnitSeq() {
	return unitSeq;
}
public void setUnitSeq(int unitSeq) {
	this.unitSeq = unitSeq;
}
public String getTestor() {
	return testor;
}
public void setTestor(String testor) {
	this.testor = testor;
}
public String toString( ){
    return "className=QcRecord"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",stationCode="+getStationCode( )+
      ",productId="+getProductId( )+
      ",productType="+getProductType( )+
      ",beginTime="+getBeginTime( )+
      ",endTime="+getEndTime( )+
      ",result="+getResult( ) ;
 }
}