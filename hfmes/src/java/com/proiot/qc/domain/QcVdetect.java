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
@Table(name = "qc_vdetect")
public class QcVdetect  extends BaseObject<QcVdetect>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="qc_vdetect_ID_SEQ")
  @SequenceGenerator(name="qc_vdetect_ID_SEQ",sequenceName="qc_vdetect_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="product_id")
  private String productId;
  @Column(name="product_type")
  private String productType;
  @Column(name="chubi_type")
  private int chubiType;
  @Column(name="jizhu_type")
  private int jizhuType;
  @Column(name="phrase_distance")
  private int phraseDistance;
  @Column(name="downshell_distance")
  private int downshellDistance;
  @Column(name="updown_distance")
  private int updownDistance;
  
  
  @Column(name="x1")
  private int x1;
  
  @Column(name="x2")
  private int x2;
  
  @Column(name="x3")
  private int x3;
  
  @Column(name="x4")
  private int x4;
  
  @Column(name="y1")
  private int y1;
  
  @Column(name="y2")
  private int y2;
  
  
  @Column(name="y3")
  private int y3;
  
  @Column(name="y4")
  private int y4;
  
 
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
  public void setProductId(String productId){
     this.productId=productId;
  }
  public String  getProductId( ){
     return productId;
  }
  public void setProductType(String productType){
     this.productType=productType;
  }
  public String  getProductType( ){
     return productType;
  }
  public void setChubiType(int chubiType){
     this.chubiType=chubiType;
  }
  public int  getChubiType( ){
     return chubiType;
  }
  public void setJizhuType(int jizhuType){
     this.jizhuType=jizhuType;
  }
  public int  getJizhuType( ){
     return jizhuType;
  }
  public void setPhraseDistance(int phraseDistance){
     this.phraseDistance=phraseDistance;
  }
  public int  getPhraseDistance( ){
     return phraseDistance;
  }
  public void setDownshellDistance(int downshellDistance){
     this.downshellDistance=downshellDistance;
  }
  public int  getDownshellDistance( ){
     return downshellDistance;
  }
   public int getUpdownDistance() {
	return updownDistance;
}
public void setUpdownDistance(int updownDistance) {
	this.updownDistance = updownDistance;
}
public int getX1() {
	return x1;
}
public void setX1(int x1) {
	this.x1 = x1;
}
public int getX2() {
	return x2;
}
public void setX2(int x2) {
	this.x2 = x2;
}
public int getX3() {
	return x3;
}
public void setX3(int x3) {
	this.x3 = x3;
}
public int getX4() {
	return x4;
}
public void setX4(int x4) {
	this.x4 = x4;
}
public int getY1() {
	return y1;
}
public void setY1(int y1) {
	this.y1 = y1;
}
public int getY2() {
	return y2;
}
public void setY2(int y2) {
	this.y2 = y2;
}
public int getY3() {
	return y3;
}
public void setY3(int y3) {
	this.y3 = y3;
}
public int getY4() {
	return y4;
}
public void setY4(int y4) {
	this.y4 = y4;
}
public String toString( ){
    return "className=QcVdetect"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",productId="+getProductId( )+
      ",productType="+getProductType( )+
      ",chubiType="+getChubiType( )+
      ",jizhuType="+getJizhuType( )+
      ",phraseDistance="+getPhraseDistance( )+
      ",downshellDistance="+getDownshellDistance( ) ;
 }
}