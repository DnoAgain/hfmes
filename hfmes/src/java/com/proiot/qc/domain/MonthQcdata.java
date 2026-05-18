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
@Table(name = "month_qcdata")
public class MonthQcdata  extends BaseObject<MonthQcdata>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="month_qcdata_ID_SEQ")
  @SequenceGenerator(name="month_qcdata_ID_SEQ",sequenceName="month_qcdata_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
@Size(min = 3, max = 6)
@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Column(name="mohe_num_ng")
  private int moheNumNg;
  @Column(name="mohe_num_passed")
  private int moheNumPassed;
  @Column(name="mohe_first_ng_product")
  private int moheFirstNgProduct;
  @Column(name="mohe_first_passed_product")
  private int moheFirstPassedProduct;
  @Column(name="tx_num_ng")
  private int txNumNg;
  @Column(name="tx_num_passed")
  private int txNumPassed;
  @Column(name="tx_first_ng_product")
  private int txFirstNgProduct;
  @Column(name="tx_first_passed_product")
  private int txFirstPassedProduct;
  @Column(name="hi_num_ng")
  private int hiNumNg;
  @Column(name="hi_num_passed")
  private int hiNumPassed;
  @Column(name="hi_first_ng_product")
  private int hiFirstNgProduct;
  @Column(name="hi_first_passed_product")
  private int hiFirstPassedProduct;
  @Column(name="ny_num_ng")
  private int nyNumNg;
  @Column(name="ny_num_passed")
  private int nyNumPassed;
  @Column(name="ny_first_ng_product")
  private int nyFirstNgProduct;
  @Column(name="ny_first_passed_product")
  private int nyFirstPassedProduct;
  @Column(name="end_num_ng")
  private int endNumNg;
  @Column(name="end_num_passed")
  private int endNumPassed;
  @Column(name="end_first_ng_product")
  private int endFirstNgProduct;
  @Column(name="end_first_passed_product")
  private int endFirstPassedProduct;
  
  @Transient
  private float hijianPassPercent=0;
  
  @Transient
  private float mohePassPercent=0;
  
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
  public void setMoheNumNg(int moheNumNg){
     this.moheNumNg=moheNumNg;
  }
  public int  getMoheNumNg( ){
     return moheNumNg;
  }
  public void setMoheNumPassed(int moheNumPassed){
     this.moheNumPassed=moheNumPassed;
  }
  public int  getMoheNumPassed( ){
     return moheNumPassed;
  }
  public void setMoheFirstNgProduct(int moheFirstNgProduct){
     this.moheFirstNgProduct=moheFirstNgProduct;
  }
  public int  getMoheFirstNgProduct( ){
     return moheFirstNgProduct;
  }
  public void setMoheFirstPassedProduct(int moheFirstPassedProduct){
     this.moheFirstPassedProduct=moheFirstPassedProduct;
  }
  public int  getMoheFirstPassedProduct( ){
     return moheFirstPassedProduct;
  }
  public void setTxNumNg(int txNumNg){
     this.txNumNg=txNumNg;
  }
  public int  getTxNumNg( ){
     return txNumNg;
  }
  public void setTxNumPassed(int txNumPassed){
     this.txNumPassed=txNumPassed;
  }
  public int  getTxNumPassed( ){
     return txNumPassed;
  }
  public void setTxFirstNgProduct(int txFirstNgProduct){
     this.txFirstNgProduct=txFirstNgProduct;
  }
  public int  getTxFirstNgProduct( ){
     return txFirstNgProduct;
  }
  public void setTxFirstPassedProduct(int txFirstPassedProduct){
     this.txFirstPassedProduct=txFirstPassedProduct;
  }
  public int  getTxFirstPassedProduct( ){
     return txFirstPassedProduct;
  }
  public void setHiNumNg(int hiNumNg){
     this.hiNumNg=hiNumNg;
  }
  public int  getHiNumNg( ){
     return hiNumNg;
  }
  public void setHiNumPassed(int hiNumPassed){
     this.hiNumPassed=hiNumPassed;
  }
  public int  getHiNumPassed( ){
     return hiNumPassed;
  }
  public void setHiFirstNgProduct(int hiFirstNgProduct){
     this.hiFirstNgProduct=hiFirstNgProduct;
  }
  public int  getHiFirstNgProduct( ){
     return hiFirstNgProduct;
  }
  public void setHiFirstPassedProduct(int hiFirstPassedProduct){
     this.hiFirstPassedProduct=hiFirstPassedProduct;
  }
  public int  getHiFirstPassedProduct( ){
     return hiFirstPassedProduct;
  }
  public void setNyNumNg(int nyNumNg){
     this.nyNumNg=nyNumNg;
  }
  public int  getNyNumNg( ){
     return nyNumNg;
  }
  public void setNyNumPassed(int nyNumPassed){
     this.nyNumPassed=nyNumPassed;
  }
  public int  getNyNumPassed( ){
     return nyNumPassed;
  }
  public void setNyFirstNgProduct(int nyFirstNgProduct){
     this.nyFirstNgProduct=nyFirstNgProduct;
  }
  public int  getNyFirstNgProduct( ){
     return nyFirstNgProduct;
  }
  public void setNyFirstPassedProduct(int nyFirstPassedProduct){
     this.nyFirstPassedProduct=nyFirstPassedProduct;
  }
  public int  getNyFirstPassedProduct( ){
     return nyFirstPassedProduct;
  }
  public void setEndNumNg(int endNumNg){
     this.endNumNg=endNumNg;
  }
  public int  getEndNumNg( ){
     return endNumNg;
  }
  public void setEndNumPassed(int endNumPassed){
     this.endNumPassed=endNumPassed;
  }
  public int  getEndNumPassed( ){
     return endNumPassed;
  }
  public void setEndFirstNgProduct(int endFirstNgProduct){
     this.endFirstNgProduct=endFirstNgProduct;
  }
  public int  getEndFirstNgProduct( ){
     return endFirstNgProduct;
  }
  public void setEndFirstPassedProduct(int endFirstPassedProduct){
     this.endFirstPassedProduct=endFirstPassedProduct;
  }
  public int  getEndFirstPassedProduct( ){
     return endFirstPassedProduct;
  }
   public float getHijianPassPercent() {
	
	return hijianPassPercent;
}
public void setHijianPassPercent(float hijianPassPercent) {
	this.hijianPassPercent = hijianPassPercent;
}
public float getMohePassPercent() {
	
	return mohePassPercent;
}
public void setMohePassPercent(float mohePassPercent) {
	this.mohePassPercent = mohePassPercent;
}
public String toString( ){
    return "className=MonthQcdata"+
      ",id="+getId( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",code="+getCode( )+
      ",version="+getVersion( )+
      ",moheNumNg="+getMoheNumNg( )+
      ",moheNumPassed="+getMoheNumPassed( )+
      ",moheFirstNgProduct="+getMoheFirstNgProduct( )+
      ",moheFirstPassedProduct="+getMoheFirstPassedProduct( )+
      ",txNumNg="+getTxNumNg( )+
      ",txNumPassed="+getTxNumPassed( )+
      ",txFirstNgProduct="+getTxFirstNgProduct( )+
      ",txFirstPassedProduct="+getTxFirstPassedProduct( )+
      ",hiNumNg="+getHiNumNg( )+
      ",hiNumPassed="+getHiNumPassed( )+
      ",hiFirstNgProduct="+getHiFirstNgProduct( )+
      ",hiFirstPassedProduct="+getHiFirstPassedProduct( )+
      ",nyNumNg="+getNyNumNg( )+
      ",nyNumPassed="+getNyNumPassed( )+
      ",nyFirstNgProduct="+getNyFirstNgProduct( )+
      ",nyFirstPassedProduct="+getNyFirstPassedProduct( )+
      ",endNumNg="+getEndNumNg( )+
      ",endNumPassed="+getEndNumPassed( )+
      ",endFirstNgProduct="+getEndFirstNgProduct( )+
      ",endFirstPassedProduct="+getEndFirstPassedProduct( ) ;
 }
public void calHiPassPercent() {
	int s=   hiNumNg+hiNumPassed;
	if(s==0) {
		hijianPassPercent=0;
	}else {
	  hijianPassPercent=hiNumPassed*100/s;
	}
	//System.out.println("cal hijianPassPercent="+hiNumNg + ","+hiNumPassed +","+hijianPassPercent);
	
}
public void calMohePassPercent() {
	int s=moheNumPassed+moheNumNg;
	if(s==0) {
	mohePassPercent=0;
	}else {
	mohePassPercent= moheNumPassed*100/s;
	}
	
}
}