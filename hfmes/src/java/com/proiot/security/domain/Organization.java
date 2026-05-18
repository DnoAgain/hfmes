package com.proiot.security.domain;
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
@Table(name = "organization")
public class Organization  extends BaseObject<Organization>{
@Size(min = 3, max = 6)
@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="organization_ID_SEQ")
  @SequenceGenerator(name="organization_ID_SEQ",sequenceName="organization_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="super_code")
  private String superCode;
  @Column(name="contact")
  private String contact;
  @Column(name="telephone")
  private String telephone;
  @Column(name="fax")
  private String fax;
  @Column(name="address")
  private String address;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="weixin_no")
  private String weixinNo;
  @Column(name="email")
  private String email;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="country_code")
  private String countryCode;
  @Column(name="province_code")
  private String provinceCode;
  @Column(name="city_code")
  private String cityCode;
  @Column(name="zone_code")
  private String zoneCode;
  @Column(name="stree_code")
  private String streeCode;
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
  }
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setSuperCode(String superCode){
     this.superCode=superCode;
  }
  public String  getSuperCode( ){
     return superCode;
  }
  public void setContact(String contact){
     this.contact=contact;
  }
  public String  getContact( ){
     return contact;
  }
  public void setTelephone(String telephone){
     this.telephone=telephone;
  }
  public String  getTelephone( ){
     return telephone;
  }
  public void setFax(String fax){
     this.fax=fax;
  }
  public String  getFax( ){
     return fax;
  }
  public void setAddress(String address){
     this.address=address;
  }
  public String  getAddress( ){
     return address;
  }
  public void setNameCn(String nameCn){
     this.nameCn=nameCn;
  }
  public String  getNameCn( ){
     return nameCn;
  }
  public void setWeixinNo(String weixinNo){
     this.weixinNo=weixinNo;
  }
  public String  getWeixinNo( ){
     return weixinNo;
  }
  public void setEmail(String email){
     this.email=email;
  }
  public String  getEmail( ){
     return email;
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
  public void setZoneCode(String zoneCode){
     this.zoneCode=zoneCode;
  }
  public String  getZoneCode( ){
     return zoneCode;
  }
  public void setStreeCode(String streeCode){
     this.streeCode=streeCode;
  }
  public String  getStreeCode( ){
     return streeCode;
  }
   public String toString( ){
    return "className=Organization"+
      ",code="+getCode( )+
      ",id="+getId( )+
      ",superCode="+getSuperCode( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",contact="+getContact( )+
      ",telephone="+getTelephone( )+
      ",fax="+getFax( )+
      ",address="+getAddress( )+
      ",nameCn="+getNameCn( )+
      ",weixinNo="+getWeixinNo( )+
      ",email="+getEmail( )+
      ",nameEn="+getNameEn( )+
      ",countryCode="+getCountryCode( )+
      ",provinceCode="+getProvinceCode( )+
      ",cityCode="+getCityCode( )+
      ",zoneCode="+getZoneCode( )+
      ",streeCode="+getStreeCode( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( ) ;
 }
}