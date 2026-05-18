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
import com.proiot.frame.domain.BaseObject;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;
@Entity
@Table(name = "platform")
public class Platform  extends BaseObject<Platform>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="platform_ID_SEQ")
  @SequenceGenerator(name="platform_ID_SEQ",sequenceName="platform_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;

  @Column(name="code")
  private String code;
  @Column(name="is_active")
  private boolean isActive;
  @Column(name="productline_code")
  private String productlineCode;
  @Column(name="factory_code")
  private String factoryCode;
  @Column(name="platform_length")
  private int platformLength;
  @Column(name="platform_type")
  private int platformType;
  @Column(name="platform_width")
  private int platformWidth;
  @Column(name="serial_num")
  private int serialNum;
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
  public void setIsActive(boolean isActive){
     this.isActive=isActive;
  }
  public boolean  getIsActive( ){
     return isActive;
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
  public void setPlatformLength(int platformLength){
     this.platformLength=platformLength;
  }
  public int  getPlatformLength( ){
     return platformLength;
  }
  public void setPlatformType(int platformType){
     this.platformType=platformType;
  }
  public int  getPlatformType( ){
     return platformType;
  }
  public void setPlatformWidth(int platformWidth){
     this.platformWidth=platformWidth;
  }
  public int  getPlatformWidth( ){
     return platformWidth;
  }
  public void setSerialNum(int serialNum){
     this.serialNum=serialNum;
  }
  public int  getSerialNum( ){
     return serialNum;
  }
   public String toString( ){
    return "className=Platform"+
      ",id="+getId( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",code="+getCode( )+
      ",version="+getVersion( )+
      ",isActive="+getIsActive( )+
      ",productlineCode="+getProductlineCode( )+
      ",factoryCode="+getFactoryCode( )+
      ",platformLength="+getPlatformLength( )+
      ",platformType="+getPlatformType( )+
      ",platformWidth="+getPlatformWidth( )+
      ",serialNum="+getSerialNum( ) ;
 }
}