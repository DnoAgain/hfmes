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
@Table(name = "pline_status")
public class PlineStatus  extends BaseObject<PlineStatus>{
  @Id
  @Column(name="id")
  private int id;
@Size(min = 3, max = 6)
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="agv1_currentpos")
  private int agv1Currentpos;
  @Column(name="agv1_target")
  private int agv1Target;
  @Column(name="agv1_tasknum")
  private int agv1Tasknum;
  @Column(name="agv1_from")
  private int agv1From;
  @Column(name="agv1_to")
  private int agv1To;
  @Column(name="agv1_platform")
  private int agv1Platform;
  @Column(name="agv2_currentpos")
  private int agv2Currentpos;
  @Column(name="agv2_target")
  private int agv2Target;
  @Column(name="agv2_tasknum")
  private int agv2Tasknum;
  @Column(name="agv2_from")
  private int agv2From;
  @Column(name="agv2_to")
  private int agv2To;
  @Column(name="agv2_platform")
  private int agv2Platform;
  @Column(name="platform_long_num")
  private int platformLongNum;
  @Column(name="platform_short_num")
  private int platformShortNum;
  
  @Column(name="err1")
  private int err1;
  @Column(name="err2")
  private int err2;
  
  @Column(name="err3")
  private int err3;
  
  @Column(name="err4")
  private int err4;
  
  @Column(name="err5")
  private int err5;
  
  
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
  public void setAgv1Currentpos(int agv1Currentpos){
     this.agv1Currentpos=agv1Currentpos;
  }
  public int  getAgv1Currentpos( ){
     return agv1Currentpos;
  }
  public void setAgv1Target(int agv1Target){
     this.agv1Target=agv1Target;
  }
  public int  getAgv1Target( ){
     return agv1Target;
  }
  public void setAgv1Tasknum(int agv1Tasknum){
     this.agv1Tasknum=agv1Tasknum;
  }
  public int  getAgv1Tasknum( ){
     return agv1Tasknum;
  }
  public void setAgv1From(int agv1From){
     this.agv1From=agv1From;
  }
  public int  getAgv1From( ){
     return agv1From;
  }
  public void setAgv1To(int agv1To){
     this.agv1To=agv1To;
  }
  public int  getAgv1To( ){
     return agv1To;
  }
  public void setAgv1Platform(int agv1Platform){
     this.agv1Platform=agv1Platform;
  }
  public int  getAgv1Platform( ){
     return agv1Platform;
  }
  public void setAgv2Currentpos(int agv2Currentpos){
     this.agv2Currentpos=agv2Currentpos;
  }
  public int  getAgv2Currentpos( ){
     return agv2Currentpos;
  }
  public void setAgv2Target(int agv2Target){
     this.agv2Target=agv2Target;
  }
  public int  getAgv2Target( ){
     return agv2Target;
  }
  public void setAgv2Tasknum(int agv2Tasknum){
     this.agv2Tasknum=agv2Tasknum;
  }
  public int  getAgv2Tasknum( ){
     return agv2Tasknum;
  }
  public void setAgv2From(int agv2From){
     this.agv2From=agv2From;
  }
  public int  getAgv2From( ){
     return agv2From;
  }
  public void setAgv2To(int agv2To){
     this.agv2To=agv2To;
  }
  public int  getAgv2To( ){
     return agv2To;
  }
  public void setAgv2Platform(int agv2Platform){
     this.agv2Platform=agv2Platform;
  }
  public int  getAgv2Platform( ){
     return agv2Platform;
  }
  public void setPlatformLongNum(int platformLongNum){
     this.platformLongNum=platformLongNum;
  }
  public int  getPlatformLongNum( ){
     return platformLongNum;
  }
  public void setPlatformShortNum(int platformShortNum){
     this.platformShortNum=platformShortNum;
  }
  public int  getPlatformShortNum( ){
     return platformShortNum;
  }
   public int getErr1() {
	return err1;
}
public void setErr1(int err1) {
	this.err1 = err1;
}
public int getErr2() {
	return err2;
}
public void setErr2(int err2) {
	this.err2 = err2;
}
public int getErr3() {
	return err3;
}
public void setErr3(int err3) {
	this.err3 = err3;
}
public int getErr4() {
	return err4;
}
public void setErr4(int err4) {
	this.err4 = err4;
}
public int getErr5() {
	return err5;
}
public void setErr5(int err5) {
	this.err5 = err5;
}
public String toString( ){
    return "className=PlineStatus"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",agv1Currentpos="+getAgv1Currentpos( )+
      ",agv1Target="+getAgv1Target( )+
      ",agv1Tasknum="+getAgv1Tasknum( )+
      ",agv1From="+getAgv1From( )+
      ",agv1To="+getAgv1To( )+
      ",agv1Platform="+getAgv1Platform( )+
      ",agv2Currentpos="+getAgv2Currentpos( )+
      ",agv2Target="+getAgv2Target( )+
      ",agv2Tasknum="+getAgv2Tasknum( )+
      ",agv2From="+getAgv2From( )+
      ",agv2To="+getAgv2To( )+
      ",agv2Platform="+getAgv2Platform( )+
      ",platformLongNum="+getPlatformLongNum( )+
      ",platformShortNum="+getPlatformShortNum( ) ;
 }
}