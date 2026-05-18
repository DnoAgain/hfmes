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
@Table(name = "product_test_head")
public class ProductTestHead  extends BaseObject<ProductTestHead>{
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="test_type")
  private int testType;
  @Column(name="start_time")
  private Date startTime;
  @Column(name="end_time")
  private Date endTime;
  @Column(name="result")
  private int result;
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_test_head_ID_SEQ")
  @SequenceGenerator(name="product_test_head_ID_SEQ",sequenceName="product_test_head_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="workstation_code")
  private String workstationCode;
  @Column(name="record_id")
  private int recordId;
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
  public void setTestType(int testType){
     this.testType=testType;
  }
  public int  getTestType( ){
     return testType;
  }
  public void setStartTime(Date startTime){
     this.startTime=startTime;
  }
  public Date  getStartTime( ){
     return startTime;
  }
  public void setEndTime(Date endTime){
     this.endTime=endTime;
  }
  public Date  getEndTime( ){
     return endTime;
  }
  public void setResult(int result){
     this.result=result;
  }
  public int  getResult( ){
     return result;
  }
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setWorkstationCode(String workstationCode){
     this.workstationCode=workstationCode;
  }
  public String  getWorkstationCode( ){
     return workstationCode;
  }
  public void setRecordId(int recordId){
     this.recordId=recordId;
  }
  public int  getRecordId( ){
     return recordId;
  }
   public String toString( ){
    return "className=ProductTestHead"+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",testType="+getTestType( )+
      ",startTime="+getStartTime( )+
      ",endTime="+getEndTime( )+
      ",result="+getResult( )+
      ",id="+getId( )+
      ",workstationCode="+getWorkstationCode( )+
      ",recordId="+getRecordId( ) ;
 }
}