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
@Table(name = "alarm_code")
public class AlarmCode  extends BaseObject<AlarmCode>{
  @Id
   @Column(name="id")
  private int id;
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="level")
  private int level;
  @Column(name="factory_code")
  private String factoryCode;
  @Column(name="productline_code")
  private String productlineCode;
  @Column(name="workstation_code")
  private String workstationCode;
  
  @Column(name="alarm_reason")
  private String alarmReason;
  
  @Column(name="alarm_solution")
  private String alarmSolution;
  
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
  public void setLevel(int level){
     this.level=level;
  }
  public int  getLevel( ){
     return level;
  }
  public void setFactoryCode(String factoryCode){
     this.factoryCode=factoryCode;
  }
  public String  getFactoryCode( ){
     return factoryCode;
  }
  public void setProductlineCode(String productlineCode){
     this.productlineCode=productlineCode;
  }
  public String  getProductlineCode( ){
     return productlineCode;
  }
  public void setWorkstationCode(String workstationCode){
     this.workstationCode=workstationCode;
  }
  public String  getWorkstationCode( ){
     return workstationCode;
  }
   
public String getAlarmReason() {
	return alarmReason;
}
public void setAlarmReason(String alarmReason) {
	this.alarmReason = alarmReason;
}
public String getAlarmSolution() {
	return alarmSolution;
}
public void setAlarmSolution(String alarmSolution) {
	this.alarmSolution = alarmSolution;
}
public String toString( ){
    return "className=AlarmCode"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",level="+getLevel( )+
      ",factoryCode="+getFactoryCode( )+
      ",productlineCode="+getProductlineCode( )+
      ",workstationCode="+getWorkstationCode( ) ;
 }
}