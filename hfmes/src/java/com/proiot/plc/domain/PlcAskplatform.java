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
@Table(name = "plc_askplatform")
public class PlcAskplatform  extends BaseObject<PlcAskplatform>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="plc_askplatform_ID_SEQ")
  @SequenceGenerator(name="plc_askplatform_ID_SEQ",sequenceName="plc_askplatform_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="platform_type")
  private int platformType;
  @Column(name="ask_macaddr")
  private int askMacaddr;
  @Column(name="start_time")
  private Date startTime;
  @Column(name="end_time")
  private Date endTime;
  @Column(name="status")
  private int status;
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setPlatformType(int platformType){
     this.platformType=platformType;
  }
  public int  getPlatformType( ){
     return platformType;
  }
  public void setAskMacaddr(int askMacaddr){
     this.askMacaddr=askMacaddr;
  }
  public int  getAskMacaddr( ){
     return askMacaddr;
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
  public void setStatus(int status){
     this.status=status;
  }
  public int  getStatus( ){
     return status;
  }
   public String toString( ){
    return "className=PlcAskplatform"+
      ",id="+getId( )+
      ",platformType="+getPlatformType( )+
      ",askMacaddr="+getAskMacaddr( )+
      ",version="+getVersion( )+
      ",startTime="+getStartTime( )+
      ",endTime="+getEndTime( )+
      ",status="+getStatus( ) ;
 }
}