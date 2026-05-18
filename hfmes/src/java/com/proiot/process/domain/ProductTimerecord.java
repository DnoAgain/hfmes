package com.proiot.process.domain;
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
@Table(name = "product_timerecord")
public class ProductTimerecord  extends BaseObject<ProductTimerecord>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_timerecord_ID_SEQ")
  @SequenceGenerator(name="product_timerecord_ID_SEQ",sequenceName="product_timerecord_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
//@Size(min = 3, max = 6)
//@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Column(name="workstation_code")
  private String workstationCode;
  @Column(name="arrive_datetime")
  private Date arriveDatetime;
  @Column(name="exit_datetime")
  private Date  exitDatetime;
  @Column(name="remark")
  private String remark; 
  @Column(name="factory_code")
  private String factoryCode;
  @Column(name="productline_code")
  private String productlineCode;
  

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
  public void setWorkstationCode(String workstationCode){
     this.workstationCode=workstationCode;
  }
  public String  getWorkstationCode( ){
     return workstationCode;
  }
  public void setArriveDatetime(Date arriveDatetime){
     this.arriveDatetime=arriveDatetime;
  }
  public Date  getArriveDatetime( ){
     return arriveDatetime;
  }
  public void setExitDatetime(Date exitDatetime){
     this.exitDatetime=exitDatetime;
  }
  public Date  getExitDatetime( ){
     return exitDatetime;
  }
  public void setRemark(String remark){
     this.remark=remark;
  }
  public String  getRemark( ){
     return remark;
  }
  public String getFactoryCode() {
		return factoryCode;
  }

  public void setFactoryCode(String factoryCode) {
		this.factoryCode = factoryCode;
  }

  public String getProductlineCode() {
		return productlineCode;
  }

  public void setProductlineCode(String productlineCode) {
		this.productlineCode = productlineCode;
  }
   public String toString( ){
    return "className=ProductTimerecord"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",workstationCode="+getWorkstationCode( )+
      ",arriveDatetime="+getArriveDatetime( )+
      ",exitDatetime="+getExitDatetime( )+
      ",remark="+getRemark( ) ;
 }
}