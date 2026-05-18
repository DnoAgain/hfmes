package com.proiot.rgv.domain;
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

import com.alibaba.fastjson.annotation.JSONField;
import com.proiot.frame.domain.BaseObject;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;
@Entity
@Table(name = "movetask")
public class Movetask  extends BaseObject<Movetask>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="movetask_ID_SEQ")
  @SequenceGenerator(name="movetask_ID_SEQ",sequenceName="movetask_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="from_cell")
  private int fromCell;
  @Column(name="to_cell")
  private int toCell;
  @Column(name="status")
  private int status;

  @Column(name="code")
  private String code;
  @Column(name="wbs")
  private String wbs;
  @Column(name="switch_no")
  private String switchNo;
  @Column(name="sn")
  private String sn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="priority")
  private int priority;
  @Column(name="agv_num")
  private int agvNum;
  @Column(name="plctasknum")
  private int plctasknum;
  @Column(name="platform_code")
  private int platformCode;
  @Column(name="start_time")
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date startTime;
  
  @Column(name="end_time")
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date endTime;
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setFromCell(int fromCell){
     this.fromCell=fromCell;
  }
  public int  getFromCell( ){
     return fromCell;
  }
  public void setToCell(int toCell){
     this.toCell=toCell;
  }
  public int  getToCell( ){
     return toCell;
  }
  public void setStatus(int status){
     this.status=status;
  }
  public int  getStatus( ){
     return status;
  }
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
  }
  public void setWbs(String wbs){
     this.wbs=wbs;
  }
  public String  getWbs( ){
     return wbs;
  }
  public void setSwitchNo(String switchNo){
     this.switchNo=switchNo;
  }
  public String  getSwitchNo( ){
     return switchNo;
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
   public String getSn() {
	return sn;
}
public void setSn(String sn) {
	this.sn = sn;
}
public int getPriority() {
	return priority;
}
public void setPriority(int priority) {
	this.priority = priority;
}
public Date getStartTime() {
	return startTime;
}
public Date getEndTime() {
	return endTime;
}
public void setStartTime(Date startTime) {
	this.startTime = startTime;
}
public void setEndTime(Date endTime) {
	this.endTime = endTime;
}
public String toString( ){
    return "className=Movetask"+
      ",id="+getId( )+
      ",fromCell="+getFromCell( )+
      ",toCell="+getToCell( )+
      ",status="+getStatus( )+
      ",code="+getCode( )+
      ",wbs="+getWbs( )+
      ",switchNo="+getSwitchNo( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( ) ;
 }

public static final int Status_NEW=0;
public static final int Status_Onging=1;
public static final int Status_Completed=2;
public static final int Status_Paused=3;
public static final int Status_Canceled=4;
public int getAgvNum() {
	return agvNum;
}
public void setAgvNum(int agvNum) {
	this.agvNum = agvNum;
}
public int getPlctasknum() {
	return plctasknum;
}
public void setPlctasknum(int plctasknum) {
	this.plctasknum = plctasknum;
}
public int getPlatformCode() {
	return platformCode;
}
public void setPlatformCode(int platformCode) {
	this.platformCode = platformCode;
}
}