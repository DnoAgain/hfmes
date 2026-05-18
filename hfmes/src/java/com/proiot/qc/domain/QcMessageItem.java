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
@Table(name = "qc_message_item")
public class QcMessageItem  extends BaseObject<QcMessageItem>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="qc_message_item_ID_SEQ")
  @SequenceGenerator(name="qc_message_item_ID_SEQ",sequenceName="qc_message_item_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="code")
  private String code;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="para_id")
  private String paraId;
  @Column(name="para_name")
  private String paraName;
  @Column(name="para_value")
  private String paraValue;
  @Column(name="qc_message_id")
  private int qcMessageId;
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
  public void setParaId(String paraId){
     this.paraId=paraId;
  }
  public String  getParaId( ){
     return paraId;
  }
  public void setParaName(String paraName){
     this.paraName=paraName;
  }
  public String  getParaName( ){
     return paraName;
  }
  public void setParaValue(String paraValue){
     this.paraValue=paraValue;
  }
  public String  getParaValue( ){
     return paraValue;
  }
  public void setQcMessageId(int qcMessageId){
     this.qcMessageId=qcMessageId;
  }
  public int  getQcMessageId( ){
     return qcMessageId;
  }
   public String toString( ){
    return "className=QcMessageItem"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",paraId="+getParaId( )+
      ",paraName="+getParaName( )+
      ",paraValue="+getParaValue( )+
      ",qcMessageId="+getQcMessageId( ) ;
 }
}