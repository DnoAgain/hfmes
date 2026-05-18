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
@Table(name = "qc_sendgy_message")
public class QcSendgyMessage  extends BaseObject<QcSendgyMessage>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="qc_sendgy_message_ID_SEQ")
  @SequenceGenerator(name="qc_sendgy_message_ID_SEQ",sequenceName="qc_sendgy_message_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="station_code")
  private String stationCode;
  @Column(name="product_id")
  private String productId;
  @Column(name="command")
  private String command;
  @Column(name="status")
  private int status;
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
  public void setStationCode(String stationCode){
     this.stationCode=stationCode;
  }
  public String  getStationCode( ){
     return stationCode;
  }
  public void setProductId(String productId){
     this.productId=productId;
  }
  public String  getProductId( ){
     return productId;
  }
  public void setCommand(String command){
     this.command=command;
  }
  public String  getCommand( ){
     return command;
  }
  public void setStatus(int status){
     this.status=status;
  }
  public int  getStatus( ){
     return status;
  }
   public String toString( ){
    return "className=QcSendgyMessage"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",stationCode="+getStationCode( )+
      ",productId="+getProductId( )+
      ",command="+getCommand( )+
      ",status="+getStatus( ) ;
 }
}