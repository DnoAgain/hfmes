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
@Table(name = "qc_defect_code")
public class QcDefectCode  extends BaseObject<QcDefectCode>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="qc_defect_code_ID_SEQ")
  @SequenceGenerator(name="qc_defect_code_ID_SEQ",sequenceName="qc_defect_code_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="class_code")
  private String classCode;
  @Column(name="class_name")
  private String className;
  
  @Column(name="subclass_code")
  private String subclassCode;
  @Column(name="subclass_name")
  private String subclassName;
  
  
  @Column(name="defect_type")
  private String defectType;
  @Column(name="deletemask")
  private int deletemask;
  @Column(name="enablemask")
  private int enablemask;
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
  public void setClassCode(String classCode){
     this.classCode=classCode;
  }
  public String  getClassCode( ){
     return classCode;
  }
  public void setClassName(String className){
     this.className=className;
  }
  public String  getClassName( ){
     return className;
  }
  public void setDefectType(String defectType){
     this.defectType=defectType;
  }
  public String  getDefectType( ){
     return defectType;
  }
  public void setDeletemask(int deletemask){
     this.deletemask=deletemask;
  }
  public int  getDeletemask( ){
     return deletemask;
  }
  public void setEnablemask(int enablemask){
     this.enablemask=enablemask;
  }
  public int  getEnablemask( ){
     return enablemask;
  }
   public String getSubclassCode() {
	return subclassCode;
}
public void setSubclassCode(String subclassCode) {
	this.subclassCode = subclassCode;
}
public String getSubclassName() {
	return subclassName;
}
public void setSubclassName(String subclassName) {
	this.subclassName = subclassName;
}
public String toString( ){
    return "className=QcDefectCode"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",groupCode="+getClassCode( )+
      ",groupName="+getClassName( )+
      ",defectType="+getDefectType( )+
      ",deletemask="+getDeletemask( )+
      ",enablemask="+getEnablemask( ) ;
 }
}