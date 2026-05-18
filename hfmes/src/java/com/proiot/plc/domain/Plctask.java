package com.proiot.plc.domain;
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
@Table(name = "plctask")
public class Plctask  extends BaseObject<Plctask>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="plctask_ID_SEQ")
  @SequenceGenerator(name="plctask_ID_SEQ",sequenceName="plctask_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="bytepos")
  private int bytepos;
  @Column(name="bytevalue")
  private int bytevalue;
  @Column(name="code")
  private String code;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="priority")
  private int priority;
  @Column(name="start_time")
  private Date startTime;
  @Column(name="end_time")
  private Date endTime;
  
  @Column(name="status")
  private  int status;
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setBytepos(int bytepos){
     this.bytepos=bytepos;
  }
  public int  getBytepos( ){
     return bytepos;
  }
  public void setBytevalue(int bytevalue){
     this.bytevalue=bytevalue;
  }
  public int  getBytevalue( ){
     return bytevalue;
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
  public void setPriority(int priority){
     this.priority=priority;
  }
  public int  getPriority( ){
     return priority;
  }
  public void setStartTime(Date startTime){
     this.startTime=startTime;
  }
  public Date  getStartTime( ){
     return startTime;
  }
  public void setEndTime(Date endTime){
     this.endTime=endTime;
  }
  public Date  getEndTime( ){
     return endTime;
  }
   public int getStatus() {
	return status;
}
public void setStatus(int status) {
	this.status = status;
}
public String toString( ){
    return "className=Plctask"+
      ",id="+getId( )+
      ",bytepos="+getBytepos( )+
      ",bytevalue="+getBytevalue( )+
      ",code="+getCode( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",priority="+getPriority( )+
      ",startTime="+getStartTime( )+
      ",endTime="+getEndTime( ) ;
 }
}