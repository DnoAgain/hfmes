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
@Table(name = "alarm_history")
public class AlarmHistory  extends BaseObject<AlarmHistory>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="alarm_history_ID_SEQ")
  @SequenceGenerator(name="alarm_history_ID_SEQ",sequenceName="alarm_history_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
@Size(min = 3, max = 6)
@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Column(name="reason")
  private String reason;
  @Column(name="handle_description")
  private String handleDescription;
  @Column(name="status")
  private int status;
  @Column(name="handler")
  private String handler;
  @Column(name="handle_startdatetime")
  private Date handleStartdatetime;
  @Column(name="complete_datetime")
  private Date completeDatetime;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  
  @Column(name="workstation_code")
  private String workstationCode;
  
  @Column(name="factory_code")
  String factoryCode;
  @Column(name="productline_code")
  String productlineCode;
  
  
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
  public void setReason(String reason){
     this.reason=reason;
  }
  public String  getReason( ){
     return reason;
  }
  public void setHandleDescription(String handleDescription){
     this.handleDescription=handleDescription;
  }
  public String  getHandleDescription( ){
     return handleDescription;
  }
  public void setStatus(int status){
     this.status=status;
  }
  public int  getStatus( ){
     return status;
  }
  public void setHandler(String handler){
     this.handler=handler;
  }
  public String  getHandler( ){
     return handler;
  }
  public void setHandleStartdatetime(Date handleStartdatetime){
     this.handleStartdatetime=handleStartdatetime;
  }
  public Date  getHandleStartdatetime( ){
     return handleStartdatetime;
  }
  public void setCompleteDatetime(Date completeDatetime){
     this.completeDatetime=completeDatetime;
  }
  public Date  getCompleteDatetime( ){
     return completeDatetime;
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
   public String getFactoryCode() {
	return factoryCode;
}
public void setFactoryCode(String factoryCode) {
	this.factoryCode = factoryCode;
}
public String getProductlineCode() {
	return productlineCode;
}
public String getWorkstationCode() {
	return workstationCode;
}
public void setWorkstationCode(String workstationCode) {
	this.workstationCode = workstationCode;
}
public void setProductlineCode(String productlineCode) {
	this.productlineCode = productlineCode;
}
public String toString( ){
    return "className=AlarmHistory"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",reason="+getReason( )+
      ",handleDescription="+getHandleDescription( )+
      ",status="+getStatus( )+
      ",handler="+getHandler( )+
      ",handleStartdatetime="+getHandleStartdatetime( )+
      ",completeDatetime="+getCompleteDatetime( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( ) ;
 }
}