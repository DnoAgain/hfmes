package com.proiot.exchange.domain;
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
@Table(name = "mes_product_qc")
public class MesProductQc  extends BaseObject<MesProductQc>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="mes_product_qc_ID_SEQ")
  @SequenceGenerator(name="mes_product_qc_ID_SEQ",sequenceName="mes_product_qc_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="upload_status")
  private int uploadStatus;
  
  @Column(name="qc_station")
  private String qcStation;
  @Column(name="staff_no")
  private String staffNo;
  
  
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
  public void setUploadStatus(int uploadStatus){
     this.uploadStatus=uploadStatus;
  }
  public int  getUploadStatus( ){
     return uploadStatus;
  }
   public String getQcStation() {
	return qcStation;
}
public String getStaffNo() {
	return staffNo;
}
public void setQcStation(String qcStation) {
	this.qcStation = qcStation;
}
public void setStaffNo(String staffNo) {
	this.staffNo = staffNo;
}
public String toString( ){
    return "className=MesProductQc"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",uploadStatus="+getUploadStatus( ) ;
 }
}