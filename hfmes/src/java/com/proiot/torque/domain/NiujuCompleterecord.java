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
@Table(name = "niuju_completerecord")
public class NiujuCompleterecord  extends BaseObject<NiujuCompleterecord>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="niuju_completerecord_ID_SEQ")
  @SequenceGenerator(name="niuju_completerecord_ID_SEQ",sequenceName="niuju_completerecord_id_seq",allocationSize=1)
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
  @Column(name="niujutask")
  private String niujutask;
  @Column(name="task_complete")
  private int taskComplete;
  @Column(name="task_gun")
  private String taskGun;
  @Column(name="task_user")
  private String taskUser;
  
  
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
  public void setNiujutask(String niujutask){
     this.niujutask=niujutask;
  }
  public String  getNiujutask( ){
     return niujutask;
  }
  public void setTaskComplete(int taskComplete){
     this.taskComplete=taskComplete;
  }
  public int  getTaskComplete( ){
     return taskComplete;
  }
  public void setTaskUser(String taskUser){
     this.taskUser=taskUser;
  }
  public String  getTaskUser( ){
     return taskUser;
  }
  
	public String getTaskGun() {
		return taskGun;
	}
	public void setTaskGun(String taskGun) {
		this.taskGun = taskGun;
	}
	
public String toString( ){
    return "className=NiujuCompleterecord"+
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
      ",niujutask="+getNiujutask( )+
      ",taskComplete="+getTaskComplete( )+
      ",taskUser="+getTaskUser( ) ;
 }
}