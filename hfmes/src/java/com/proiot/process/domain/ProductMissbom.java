package com.proiot.process.domain;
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
@Table(name = "product_missbom")
public class ProductMissbom  extends BaseObject<ProductMissbom>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_missbom_ID_SEQ")
  @SequenceGenerator(name="product_missbom_ID_SEQ",sequenceName="product_missbom_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="product_seqcode")
  private String productSeqcode;
  @Column(name="missbom")
  private String missbom;
  @Column(name="needbom")
  private int needbom;
  @Column(name="registrant")
  private String registrant;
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
  public void setProductSeqcode(String productSeqcode){
     this.productSeqcode=productSeqcode;
  }
  public String  getProductSeqcode( ){
     return productSeqcode;
  }
  public void setMissbom(String missbom){
     this.missbom=missbom;
  }
  public String  getMissbom( ){
     return missbom;
  }
  public void setNeedbom(int needbom){
     this.needbom=needbom;
  }
  public int  getNeedbom( ){
     return needbom;
  }
  public void setRegistrant(String registrant){
     this.registrant=registrant;
  }
  public String  getRegistrant( ){
     return registrant;
  }
   public String toString( ){
    return "className=ProductMissbom"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",productSeqcode="+getProductSeqcode( )+
      ",missbom="+getMissbom( )+
      ",needbom="+getNeedbom( )+
      ",registrant="+getRegistrant( ) ;
 }
}