package com.proiot.bas.domain;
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
@Table(name = "bas_dict_data")
public class BasDictData  extends BaseObject<BasDictData>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="bas_dict_data_ID_SEQ")
  @SequenceGenerator(name="bas_dict_data_ID_SEQ",sequenceName="bas_dict_data_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="type_id")
  private int typeId;
  @Column(name="value")
  private String value;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setTypeId(int typeId){
     this.typeId=typeId;
  }
  public int  getTypeId( ){
     return typeId;
  }
  public void setValue(String value){
     this.value=value;
  }
  public String  getValue( ){
     return value;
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
   public String toString( ){
    return "className=BasDictData"+
      ",id="+getId( )+
      ",typeId="+getTypeId( )+
      ",value="+getValue( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( ) ;
 }
}