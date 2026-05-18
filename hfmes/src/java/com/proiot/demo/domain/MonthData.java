package com.proiot.demo.domain;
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
@Table(name = "month_data")
public class MonthData  extends BaseObject<MonthData>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="month_data_ID_SEQ")
  @SequenceGenerator(name="month_data_ID_SEQ",sequenceName="month_data_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;

  @Column(name="code")
  private String code;
  @Column(name="report_month")
  private Date reportMonth;
  @Column(name="plan_qty")
  private int planQty;
  @Column(name="complete_qty")
  private int completeQty;
  @Column(name="working_qty")
  private int workingQty;
  @Column(name="qc_passed")
  private int qcPassed;
  @Column(name="qc_failed")
  private int qcFailed;
  @Column(name="aver_mohe")
  private int averMohe;
  @Column(name="aver_chubi")
  private int averChubi;
  @Column(name="aver_naiya")
  private int averNaiya;
  @Column(name="aver_endtest")
  private int averEndtest;
  @Column(name="aver_produce")
  private int averProduce;
  @Column(name="plans_todo")
  private int plansTodo;
  @Column(name="fixed")
  private int fixed;
 @Column(name="cgis_qty")
  private int cgisQty;
  @Column(name="hws_qty")
  private int hwsQty;  
  
  
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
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
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
  }
  public void setReportMonth(Date reportMonth){
     this.reportMonth=reportMonth;
  }
  public Date  getReportMonth( ){
     return reportMonth;
  }
  public void setPlanQty(int planQty){
     this.planQty=planQty;
  }
  public int  getPlanQty( ){
     return planQty;
  }
  public void setCompleteQty(int completeQty){
     this.completeQty=completeQty;
  }
  public int  getCompleteQty( ){
     return completeQty;
  }
  public void setWorkingQty(int workingQty){
     this.workingQty=workingQty;
  }
  public int  getWorkingQty( ){
     return workingQty;
  }
  public void setQcPassed(int qcPassed){
     this.qcPassed=qcPassed;
  }
  public int  getQcPassed( ){
     return qcPassed;
  }
  public void setAverMohe(int averMohe){
     this.averMohe=averMohe;
  }
  public int  getAverMohe( ){
     return averMohe;
  }
  public void setAverChubi(int averChubi){
     this.averChubi=averChubi;
  }
  public int  getAverChubi( ){
     return averChubi;
  }
  public void setAverNaiya(int averNaiya){
     this.averNaiya=averNaiya;
  }
  public int  getAverNaiya( ){
     return averNaiya;
  }
  public void setAverEndtest(int averEndtest){
     this.averEndtest=averEndtest;
  }
  public int  getAverEndtest( ){
     return averEndtest;
  }
  public void setAverProduce(int averProduce){
     this.averProduce=averProduce;
  }
  public int  getAverProduce( ){
     return averProduce;
  }
  public void setPlansTodo(int plansTodo){
     this.plansTodo=plansTodo;
  }
  public int  getPlansTodo( ){
     return plansTodo;
  }
   public int getQcFailed() {
	return qcFailed;
}
public void setQcFailed(int qcFailed) {
	this.qcFailed = qcFailed;
}
public int getFixed() {
	return fixed;
}
public void setFixed(int fixed) {
	this.fixed = fixed;
}
public int getCgisQty() {
	return cgisQty;
}
public void setCgisQty(int cgisQty) {
	this.cgisQty = cgisQty;
}
public int getHwsQty() {
	return hwsQty;
}
public void setHwsQty(int hwsQty) {
	this.hwsQty = hwsQty;
}
public String toString( ){
    return "className=MonthData"+
      ",id="+getId( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",code="+getCode( )+
      ",version="+getVersion( )+
      ",reportMonth="+getReportMonth( )+
      ",planQty="+getPlanQty( )+
      ",completeQty="+getCompleteQty( )+
      ",workingQty="+getWorkingQty( )+
      ",qcPassed="+getQcPassed( )+
      ",averMohe="+getAverMohe( )+
      ",averChubi="+getAverChubi( )+
      ",averNaiya="+getAverNaiya( )+
      ",averEndtest="+getAverEndtest( )+
      ",averProduce="+getAverProduce( )+
      ",plansTodo="+getPlansTodo( ) ;
 }
}