package com.proiot.qa.domain;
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
@Table(name = "abnormal_item")
public class AbnormalItem  extends BaseObject<AbnormalItem>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="abnormal_item_ID_SEQ")
  @SequenceGenerator(name="abnormal_item_ID_SEQ",sequenceName="abnormal_item_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="category")
  private String category;
 /* @Column(name="wk_addr")
  private int wkAddr;
  
  @Column(name="sn")
  private String sn;
  
  @Column(name="bomcode")
  private String bomcode;
  
  @Column(name="reason")
  private String reason;
  */
  @Column(name="display_index")
  private int displayIndex;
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
  public void setCategory(String category){
     this.category=category;
  }
  public String  getCategory( ){
     return category;
  }
  public void setDisplayIndex(int displayIndex){
     this.displayIndex=displayIndex;
  }
  public int  getDisplayIndex( ){
     return displayIndex;
  }
   public String toString( ){
    return "className=AbnormalItem"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",category="+getCategory( )+
      ",displayIndex="+getDisplayIndex( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( ) ;
 }
}