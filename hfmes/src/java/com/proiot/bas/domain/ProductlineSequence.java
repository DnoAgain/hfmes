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
@Table(name = "productline_sequence")
public class ProductlineSequence  extends BaseObject<ProductlineSequence>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="productline_sequence_ID_SEQ")
  @SequenceGenerator(name="productline_sequence_ID_SEQ",sequenceName="productline_sequence_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;

  @Column(name="code")
  private String code;
  @Column(name="mac_addr")
  private int macAddr;
  @Column(name="productline_code")
  private String productlineCode;
  
  @Column(name="level")
  private short level;
  public short getLevel() {
	return level;
}
public void setLevel(short level) {
	this.level = level;
}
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
  public void setMacAddr(int macAddr){
     this.macAddr=macAddr;
  }
  public int  getMacAddr( ){
     return macAddr;
  }
  public void setProductlineCode(String productlineCode){
     this.productlineCode=productlineCode;
  }
  public String  getProductlineCode( ){
     return productlineCode;
  }
   public String toString( ){
    return "className=ProductlineSequence"+
      ",id="+getId( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",code="+getCode( )+
      ",version="+getVersion( )+
      ",macAddr="+getMacAddr( )+
      ",productlineCode="+getProductlineCode( ) ;
 }
}