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
@Table(name = "process_latest")
public class ProcessLatest  extends BaseObject<ProcessLatest>{
/*@Size(min = 3, max = 6)
@Pattern(regexp="[a-z,A-Z]\\w{2,5}")*/
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="device_code")
  private String deviceCode;
  @Column(name="parameter_code")
  private String parameterCode;
  @Column(name="digital_value")
  private double digitalValue;
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="process_latest_ID_SEQ")
  @SequenceGenerator(name="process_latest_ID_SEQ",sequenceName="process_latest_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="text_value")
  private String textValue;
  @Column(name="occur_datetime")
  private Date occurDatetime;
  @Column(name="validated")
  private boolean validated;
  @Column(name="datetime_value")
  private Date datetimeValue;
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
  public void setDeviceCode(String deviceCode){
     this.deviceCode=deviceCode;
  }
  public String  getDeviceCode( ){
     return deviceCode;
  }
  public void setParameterCode(String parameterCode){
     this.parameterCode=parameterCode;
  }
  public String  getParameterCode( ){
     return parameterCode;
  }
  public void setDigitalValue(double digitalValue){
     this.digitalValue=digitalValue;
  }
  public double  getDigitalValue( ){
     return digitalValue;
  }
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setTextValue(String textValue){
     this.textValue=textValue;
  }
  public String  getTextValue( ){
     return textValue;
  }
  public void setOccurDatetime(Date occurDatetime){
     this.occurDatetime=occurDatetime;
  }
  public Date  getOccurDatetime( ){
     return occurDatetime;
  }
  public void setValidated(boolean validated){
     this.validated=validated;
  }
  public boolean  getValidated( ){
     return validated;
  }
  public void setDatetimeValue(Date datetimeValue){
     this.datetimeValue=datetimeValue;
  }
  public Date  getDatetimeValue( ){
     return datetimeValue;
  }
   public String toString( ){
    return "className=ProcessLatest"+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",deviceCode="+getDeviceCode( )+
      ",parameterCode="+getParameterCode( )+
      ",digitalValue="+getDigitalValue( )+
      ",id="+getId( )+
      ",textValue="+getTextValue( )+
      ",occurDatetime="+getOccurDatetime( )+
      ",validated="+getValidated( )+
      ",datetimeValue="+getDatetimeValue( ) ;
 }
}