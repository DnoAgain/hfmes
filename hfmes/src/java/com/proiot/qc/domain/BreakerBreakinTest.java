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
@Table(name = "product_breaker_breakin_test")
public class BreakerBreakinTest  extends BaseObject<BreakerBreakinTest>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="breaker_breakin_test_ID_SEQ")
  @SequenceGenerator(name="breaker_breakin_test_ID_SEQ",sequenceName="breaker_breakin_test_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="breaker_type_code")
  private String breakerTypeCode;
  @Column(name="start_time")
  private Date startTime;
  @Column(name="end_time")
  private Date endTime;
  @Column(name="result")
  private int result;
  @Column(name="count_of_ratedvoltage")
  private int countOfRatedvoltage;
  @Column(name="count_of_lowvoltate")
  private int countOfLowvoltate;
  @Column(name="count_of_hightvoltage")
  private int countOfHightvoltage;
  @Column(name="workstation_code")
  private String workstationCode;
  
  @Column(name="re_close_count")
  private int  reCloseCount;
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
  public void setBreakerTypeCode(String breakerTypeCode){
     this.breakerTypeCode=breakerTypeCode;
  }
  public String  getBreakerTypeCode( ){
     return breakerTypeCode;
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
  public void setResult(int result){
     this.result=result;
  }
  public int  getResult( ){
     return result;
  }
  public void setCountOfRatedvoltage(int countOfRatedvoltage){
     this.countOfRatedvoltage=countOfRatedvoltage;
  }
  public int  getCountOfRatedvoltage( ){
     return countOfRatedvoltage;
  }
  public void setCountOfLowvoltate(int countOfLowvoltate){
     this.countOfLowvoltate=countOfLowvoltate;
  }
  public int  getCountOfLowvoltate( ){
     return countOfLowvoltate;
  }
  public void setCountOfHightvoltage(int countOfHightvoltage){
     this.countOfHightvoltage=countOfHightvoltage;
  }
  public int  getCountOfHightvoltage( ){
     return countOfHightvoltage;
  }
   public String getWorkstationCode() {
	return workstationCode;
}
public void setWorkstationCode(String workstationCode) {
	this.workstationCode = workstationCode;
}
public int getReCloseCount() {
	return reCloseCount;
}
public void setReCloseCount(int reCloseCount) {
	this.reCloseCount = reCloseCount;
}
public String toString( ){
    return "className=BreakerBreakinTest"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",breakerTypeCode="+getBreakerTypeCode( )+
      ",startTime="+getStartTime( )+
      ",endTime="+getEndTime( )+
      ",result="+getResult( )+
      ",countOfRatedvoltage="+getCountOfRatedvoltage( )+
      ",countOfLowvoltate="+getCountOfLowvoltate( )+
      ",countOfHightvoltage="+getCountOfHightvoltage( ) ;
 }
}