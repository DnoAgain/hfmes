package com.proiot.switchgear.domain;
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
@Table(name = "product_bominstall")
public class ProductBominstall  extends BaseObject<ProductBominstall>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_bominstall_ID_SEQ")
  @SequenceGenerator(name="product_bominstall_ID_SEQ",sequenceName="product_bominstall_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="code")
  private String code;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  private String nameCn;  
  @Column(name="olinecode")
  private String olinecode;
  @Column(name="kaiguancode")
  private String kaiguancode;
  @Column(name="jigoucode")
  private String jigoucode;
  @Column(name="tongpaicode")
  private String tongpaicode;
  
  @Column(name="oline")
  private int oline;
  @Column(name="kaiguan")
  private int kaiguan;
  @Column(name="jigou")
  private int jigou;
  @Column(name="tongpai")
  private int tongpai;
  
  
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
 
  
  
  
  public String getOlinecode() {
	return olinecode;
}
public void setOlinecode(String olinecode) {
	this.olinecode = olinecode;
}
public String getKaiguancode() {
	return kaiguancode;
}
public void setKaiguancode(String kaiguancode) {
	this.kaiguancode = kaiguancode;
}
public String getJigoucode() {
	return jigoucode;
}
public void setJigoucode(String jigoucode) {
	this.jigoucode = jigoucode;
}
public String getTongpaicode() {
	return tongpaicode;
}
public void setTongpaicode(String tongpaicode) {
	this.tongpaicode = tongpaicode;
}
public void setOline(int oline){
     this.oline=oline;
  }
  public int  getOline( ){
     return oline;
  }
  public void setKaiguan(int kaiguan){
     this.kaiguan=kaiguan;
  }
  public int  getKaiguan( ){
     return kaiguan;
  }
  public void setJigou(int jigou){
     this.jigou=jigou;
  }
  public int  getJigou( ){
     return jigou;
  }
  public void setTongpai(int tongpai){
     this.tongpai=tongpai;
  }
  public int  getTongpai( ){
     return tongpai;
  }
   public String toString( ){
    return "className=ProductBominstall"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",oline="+getOline( )+
      ",kaiguan="+getKaiguan( )+
      ",jigou="+getJigou( )+
      ",tongpai="+getTongpai( ) ;
 }
}