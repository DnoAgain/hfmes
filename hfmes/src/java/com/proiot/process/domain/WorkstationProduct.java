package com.proiot.process.domain;
import java.io.Serializable;
import java.util.Date;
import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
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
import com.proiot.product.domain.ProductPlan;
import com.proiot.bas.domain.ProductlineWorkstation;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;
@Entity
@Table(name = "workstation_product")
public class WorkstationProduct  extends BaseObject<WorkstationProduct>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="workstation_product_ID_SEQ")
  @SequenceGenerator(name="workstation_product_ID_SEQ",sequenceName="workstation_product_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
//@Size(min = 3, max = 6)
//@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  //@Column(name="workstation_code")
  @Transient
  private String workstationCode;

  @Column(name="arrive_datetime")
  private Date arriveDatetime;
  @Column(name="factory_code")
  private String factoryCode;
  @Column(name="productline_code")
  private String productlineCode;


  
  @OneToOne( cascade = CascadeType.REFRESH,optional = false)
  @JoinColumn(name = "workstation_code", referencedColumnName = "code", insertable = true, updatable=true, unique = false)
  ProductlineWorkstation workstation; 
  
  public ProductlineWorkstation getWorkstation() {
	return workstation;
}
public void setWorkstation(ProductlineWorkstation workstation) {
	this.workstation = workstation;
}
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
    return "className=WorkstationProduct"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",workstationCode="+getWorkstationCode( )+
      ",arriveDatetime="+getArriveDatetime( ) +
      ",factoryCode="+getFactoryCode( )+
      ",productlineCode="+getProductlineCode( );
 }
}