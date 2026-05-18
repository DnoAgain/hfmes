package com.proiot.security.domain;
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
@Table(name = "lubrication_steps")
public class LubricationSteps  extends BaseObject<LubricationSteps>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="lubrication_steps_ID_SEQ")
  @SequenceGenerator(name="lubrication_steps_ID_SEQ",sequenceName="lubrication_steps_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
//@Size(min = 3, max = 6)
//@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="lubrication_spec_code")
  private String lubricationSpec;
  @Column(name="seqindex")
  private int seqindex;
  @Column(name="guideline")
  private String guideline;
  @Column(name="imagefile")
  private String imagefile;
  @Column(name="imagefile2")
  private String imagefile2;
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
  public void setLubricationSpec(String lubricationSpec){
     this.lubricationSpec=lubricationSpec;
  }
  public String  getLubricationSpec( ){
     return lubricationSpec;
  }
  public void setSeqindex(int seqindex){
     this.seqindex=seqindex;
  }
  public int  getSeqindex( ){
     return seqindex;
  }
  public void setGuideline(String guideline){
     this.guideline=guideline;
  }
  public String  getGuideline( ){
     return guideline;
  }
  public void setImagefile(String imagefile){
     this.imagefile=imagefile;
  }
  public String  getImagefile( ){
     return imagefile;
  }
  public void setImagefile2(String imagefile2){
     this.imagefile2=imagefile2;
  }
  public String  getImagefile2( ){
     return imagefile2;
  }
   public String toString( ){
    return "className=LubricationSteps"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",lubricationSpec="+getLubricationSpec( )+
      ",seqindex="+getSeqindex( )+
      ",guideline="+getGuideline( )+
      ",imagefile="+getImagefile( )+
      ",imagefile2="+getImagefile2( ) ;
 }
}