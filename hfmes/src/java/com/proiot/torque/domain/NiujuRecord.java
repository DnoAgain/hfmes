package com.proiot.torque.domain;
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
@Table(name = "niuju_record")
public class NiujuRecord  extends BaseObject<NiujuRecord>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="niuju_record_ID_SEQ")
  @SequenceGenerator(name="niuju_record_ID_SEQ",sequenceName="niuju_record_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="sn")
  private String sn;
  @Column(name="seqcode")
  private String seqcode;
  @Column(name="torque")
  private String torque;
  @Column(name="angle")
  private String angle;
  @Column(name="niujutask")
  private String niujutask;
  @Column(name="tightening_status")
  private String tighteningStatus;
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
  
  
  public String getNiujutask() {
	return niujutask;
}
public void setNiujutask(String niujutask) {
	this.niujutask = niujutask;
}
public void setNameEn(String nameEn){
     this.nameEn=nameEn;
  }
  public String  getNameEn( ){
     return nameEn;
  }
  public void setSn(String sn){
     this.sn=sn;
  }
  public String  getSn( ){
     return sn;
  }
  public void setSeqcode(String seqcode){
     this.seqcode=seqcode;
  }
  public String  getSeqcode( ){
     return seqcode;
  }
  public void setTorque(String torque){
     this.torque=torque;
  }
  public String  getTorque( ){
     return torque;
  }
  public void setAngle(String angle){
     this.angle=angle;
  }
  public String  getAngle( ){
     return angle;
  }
  public void setTighteningStatus(String tighteningStatus){
     this.tighteningStatus=tighteningStatus;
  }
  public String  getTighteningStatus( ){
     return tighteningStatus;
  }
   public String toString( ){
    return "className=NiujuRecord"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",sn="+getSn( )+
      ",seqcode="+getSeqcode( )+
      ",torque="+getTorque( )+
      ",angle="+getAngle( )+
      ",tighteningStatus="+getTighteningStatus( ) ;
 }
}