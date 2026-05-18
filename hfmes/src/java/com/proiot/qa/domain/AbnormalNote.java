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
@Table(name = "abnormal_note")
public class AbnormalNote  extends BaseObject<AbnormalNote>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="abnormal_note_ID_SEQ")
  @SequenceGenerator(name="abnormal_note_ID_SEQ",sequenceName="abnormal_note_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
@Size(min = 3, max = 6)
@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="category")
  private String category;
  @Column(name="display_index")
  private int displayIndex;
  @Column(name="wk_addr")
  private int wkAddr;
  @Column(name="sn")
  private String sn;
  @Column(name="bomcode")
  private String bomcode;
  @Column(name="reason")
  private String reason;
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
  public void setWkAddr(int wkAddr){
     this.wkAddr=wkAddr;
  }
  public int  getWkAddr( ){
     return wkAddr;
  }
  public void setSn(String sn){
     this.sn=sn;
  }
  public String  getSn( ){
     return sn;
  }
  public void setBomcode(String bomcode){
     this.bomcode=bomcode;
  }
  public String  getBomcode( ){
     return bomcode;
  }
  public void setReason(String reason){
     this.reason=reason;
  }
  public String  getReason( ){
     return reason;
  }
   public String toString( ){
    return "className=AbnormalNote"+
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
      ",wkAddr="+getWkAddr( )+
      ",sn="+getSn( )+
      ",bomcode="+getBomcode( )+
      ",reason="+getReason( )+
      ",version="+getVersion( ) ;
 }
}