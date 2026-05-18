package com.proiot.torque.domain;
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
@Table(name = "torquremessage")
public class Torquremessage  extends BaseObject<Torquremessage>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="torquremessage_ID_SEQ")
  @SequenceGenerator(name="torquremessage_ID_SEQ",sequenceName="torquremessage_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
@Size(min = 3, max = 6)
@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="device")
  private String device;
  @Column(name="mid")
  private String mid;
  @Column(name="hexmessage")
  private String hexmessage;
  @Column(name="asciimessage")
  private String asciimessage;
  @Column(name="wk_ip")
  private String wkIp;
  @Column(name="staff_code")
  private String staffCode;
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
  public void setDevice(String device){
     this.device=device;
  }
  public String  getDevice( ){
     return device;
  }
  public void setMid(String mid){
     this.mid=mid;
  }
  public String  getMid( ){
     return mid;
  }
  public void setHexmessage(String hexmessage){
     this.hexmessage=hexmessage;
  }
  public String  getHexmessage( ){
     return hexmessage;
  }
  public void setAsciimessage(String asciimessage){
     this.asciimessage=asciimessage;
  }
  public String  getAsciimessage( ){
     return asciimessage;
  }
  public void setWkIp(String wkIp){
     this.wkIp=wkIp;
  }
  public String  getWkIp( ){
     return wkIp;
  }
  public void setStaffCode(String staffCode){
     this.staffCode=staffCode;
  }
  public String  getStaffCode( ){
     return staffCode;
  }
   public String toString( ){
    return "className=Torquremessage"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",device="+getDevice( )+
      ",mid="+getMid( )+
      ",hexmessage="+getHexmessage( )+
      ",asciimessage="+getAsciimessage( )+
      ",wkIp="+getWkIp( )+
      ",staffCode="+getStaffCode( ) ;
 }
}