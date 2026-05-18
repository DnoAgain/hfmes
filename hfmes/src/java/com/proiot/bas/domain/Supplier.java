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
@Table(name = "supplier")
public class Supplier  extends BaseObject<Supplier>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="supplier_ID_SEQ")
  @SequenceGenerator(name="supplier_ID_SEQ",sequenceName="supplier_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
@Size(min = 2, max = 6)
//@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="country_code")
  private String countryCode;
  @Column(name="province_code")
  private String provinceCode;
  @Column(name="city_code")
  private String cityCode;
  @Column(name="address")
  private String address;
  @Column(name="telephone")
  private String telephone;
  @Column(name="post_code")
  private String postCode;
  @Column(name="fax")
  private String fax;
  @Column(name="email")
  private String email;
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
  public void setCountryCode(String countryCode){
     this.countryCode=countryCode;
  }
  public String  getCountryCode( ){
     return countryCode;
  }
  public void setProvinceCode(String provinceCode){
     this.provinceCode=provinceCode;
  }
  public String  getProvinceCode( ){
     return provinceCode;
  }
  public void setCityCode(String cityCode){
     this.cityCode=cityCode;
  }
  public String  getCityCode( ){
     return cityCode;
  }
  public void setAddress(String address){
     this.address=address;
  }
  public String  getAddress( ){
     return address;
  }
  public void setTelephone(String telephone){
     this.telephone=telephone;
  }
  public String  getTelephone( ){
     return telephone;
  }
  public void setPostCode(String postCode){
     this.postCode=postCode;
  }
  public String  getPostCode( ){
     return postCode;
  }
  public void setFax(String fax){
     this.fax=fax;
  }
  public String  getFax( ){
     return fax;
  }
  public void setEmail(String email){
     this.email=email;
  }
  public String  getEmail( ){
     return email;
  }
   public String toString( ){
    return "className=Supplier"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",countryCode="+getCountryCode( )+
      ",provinceCode="+getProvinceCode( )+
      ",cityCode="+getCityCode( )+
      ",address="+getAddress( )+
      ",telephone="+getTelephone( )+
      ",postCode="+getPostCode( )+
      ",fax="+getFax( )+
      ",email="+getEmail( ) ;
 }
}