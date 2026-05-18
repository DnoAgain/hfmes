package com.proiot.product.domain;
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
@Table(name = "product_serialcode")
public class ProductSerialcode  extends BaseObject<ProductSerialcode>{
  @Column(name="number_code")
  private int numberCode;
  @Column(name="serial_code")
  private String serialCode;
  @Column(name="in_used")
  private boolean inUsed;
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_serialcode_ID_SEQ")
  @SequenceGenerator(name="product_serialcode_ID_SEQ",sequenceName="product_serialcode_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  public void setNumberCode(int numberCode){
     this.numberCode=numberCode;
  }
  public int  getNumberCode( ){
     return numberCode;
  }
  public void setSerialCode(String serialCode){
     this.serialCode=serialCode;
  }
  public String  getSerialCode( ){
     return serialCode;
  }
  public void setInUsed(boolean inUsed){
     this.inUsed=inUsed;
  }
  public boolean  getInUsed( ){
     return inUsed;
  }
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
   public String toString( ){
    return "className=ProductSerialcode"+
      ",numberCode="+getNumberCode( )+
      ",serialCode="+getSerialCode( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",inUsed="+getInUsed( )+
      ",id="+getId( ) ;
 }
}