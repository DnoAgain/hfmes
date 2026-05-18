package com.proiot.stats.domain;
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
@Table(name = "month_plan")
public class MonthPlan  extends BaseObject<MonthPlan>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="month_plan_ID_SEQ")
  @SequenceGenerator(name="month_plan_ID_SEQ",sequenceName="month_plan_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="year")
  private int year;
  @Column(name="month")
  private int month;
  @Column(name="plan_qty")
  private int planQty;
  @Column(name="actual_qty")
  private int actualQty;
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setYear(int year){
     this.year=year;
  }
  public int  getYear( ){
     return year;
  }
  public void setMonth(int month){
     this.month=month;
  }
  public int  getMonth( ){
     return month;
  }
  public void setPlanQty(int planQty){
     this.planQty=planQty;
  }
  public int  getPlanQty( ){
     return planQty;
  }
  public void setActualQty(int actualQty){
     this.actualQty=actualQty;
  }
  public int  getActualQty( ){
     return actualQty;
  }
   public String toString( ){
    return "className=MonthPlan"+
      ",id="+getId( )+
      ",year="+getYear( )+
      ",month="+getMonth( )+
      ",planQty="+getPlanQty( )+
      ",actualQty="+getActualQty( )+
      ",createBy="+getCreateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateBy="+getUpdateBy( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( ) ;
 }
}