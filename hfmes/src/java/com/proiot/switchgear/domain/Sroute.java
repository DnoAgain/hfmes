package com.proiot.switchgear.domain;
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
@Table(name = "sroute")
public class Sroute  extends BaseObject<Sroute>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="sroute_ID_SEQ")
  @SequenceGenerator(name="sroute_ID_SEQ",sequenceName="sroute_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;

  @Column(name="code")
  private String code;
  @Column(name="is_active")
  private boolean isActive;
  @Column(name="productline_code")
  private String productlineCode;
  @Column(name="factory_code")
  private String factoryCode;
  @Column(name="wkip_1")
  private int wkip1;
  @Column(name="wkip_2")
  private int wkip2;
  @Column(name="wkip_3")
  private int wkip3;
  @Column(name="wkip_4")
  private int wkip4;
  @Column(name="wkip_5")
  private int wkip5;
  @Column(name="wkip_6")
  private int wkip6;
  @Column(name="wkip_7")
  private int wkip7;
  @Column(name="wkip_8")
  private int wkip8;
  @Column(name="wkip_9")
  private int wkip9;
  @Column(name="wkip_10")
  private int wkip10;
  @Column(name="wkip_11")
  private int wkip11;
  @Column(name="wkip_12")
  private int wkip12;
  @Column(name="wkip_13")
  private int wkip13;
  @Column(name="wkip_14")
  private int wkip14;
  @Column(name="wkip_15")
  private int wkip15;
  @Column(name="wkip_16")
  private int wkip16;
  @Column(name="wkip_17")
  private int wkip17;
  @Column(name="wkip_18")
  private int wkip18;
  @Column(name="wkip_19")
  private int wkip19;
  @Column(name="wkip_20")
  private int wkip20;
  @Column(name="wkip_21")
  private int wkip21;
  @Column(name="wkip_22")
  private int wkip22;
  @Column(name="wkip_23")
  private int wkip23;
  @Column(name="wkip_24")
  private int wkip24;
  @Column(name="wkip_25")
  private int wkip25;
  @Column(name="wkip_26")
  private int wkip26;
  @Column(name="wkip_27")
  private int wkip27;
  @Column(name="wkip_28")
  private int wkip28;
  @Column(name="wkip_29")
  private int wkip29;
  @Column(name="wkip_30")
  private int wkip30;
  @Column(name="wkip_31")
  private int wkip31;
  @Column(name="wkip_32")
  private int wkip32;
  @Column(name="wkip_33")
  private int wkip33;
  @Column(name="wkip_34")
  private int wkip34;
  @Column(name="wkip_35")
  private int wkip35;
  @Column(name="wkip_36")
  private int wkip36;
  @Column(name="wkip_37")
  private int wkip37;
  @Column(name="wkip_38")
  private int wkip38;
  @Column(name="wkip_39")
  private int wkip39;
  @Column(name="wkip_40")
  private int wkip40;
  @Column(name="wkip_41")
  private int wkip41;
  @Column(name="wkip_42")
  private int wkip42;
  @Column(name="wkip_43")
  private int wkip43;
  @Column(name="wkip_44")
  private int wkip44;
  @Column(name="wkip_45")
  private int wkip45;
  @Column(name="wkip_46")
  private int wkip46;
  @Column(name="wkip_47")
  private int wkip47;
  @Column(name="wkip_48")
  private int wkip48;
  @Column(name="wkip_49")
  private int wkip49;
  @Column(name="wkip_50")
  private int wkip50;
  @Column(name="route_num")
  private int routeNum;
  @Column(name="serial_type")
  private int serialType;
  @Column(name="category")
  private String category;
  @Column(name="rated_voltage")
  
  private float ratedVoltage;
  
  @Column(name="wkip1_st")
  private String wkip1St;
  
  @Column(name="wkip2_st")
  private String wkip2St;
  
  @Column(name="wkip3_st")
  private String wkip3St;
  @Column(name="wkip4_st")
  private String wkip4St;
  @Column(name="wkip5_st")
  private String wkip5St;
  @Column(name="wkip6_st")
  private String wkip6St;
  @Column(name="wkip7_st")
  private String wkip7St;
  @Column(name="wkip8_st")
  private String wkip8St;
  @Column(name="wkip9_st")
  private String wkip9St;
  @Column(name="wkip10_st")
  private String wkip10St;
  @Column(name="wkip11_st")
  private String wkip11St;
  
  @Column(name="wkip12_st")
  private String wkip12St;
  @Column(name="wkip13_st")
  private String wkip13St;
  @Column(name="wkip14_st")
  private String wkip14St;
  
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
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
  public void setCode(String code){
     this.code=code;
  }
  public String  getCode( ){
     return code;
  }
  public void setIsActive(boolean isActive){
     this.isActive=isActive;
  }
  public boolean  getIsActive( ){
     return isActive;
  }
  public void setProductlineCode(String productlineCode){
     this.productlineCode=productlineCode;
  }
  public String  getProductlineCode( ){
     return productlineCode;
  }
  public void setFactoryCode(String factoryCode){
     this.factoryCode=factoryCode;
  }
  public String  getFactoryCode( ){
     return factoryCode;
  }
  public void setWkip1(int wkip1){
     this.wkip1=wkip1;
  }
  public int  getWkip1( ){
     return wkip1;
  }
  public void setWkip2(int wkip2){
     this.wkip2=wkip2;
  }
  public int  getWkip2( ){
     return wkip2;
  }
  public void setWkip3(int wkip3){
     this.wkip3=wkip3;
  }
  public int  getWkip3( ){
     return wkip3;
  }
  public void setWkip4(int wkip4){
     this.wkip4=wkip4;
  }
  public int  getWkip4( ){
     return wkip4;
  }
  public void setWkip5(int wkip5){
     this.wkip5=wkip5;
  }
  public int  getWkip5( ){
     return wkip5;
  }
  public void setWkip6(int wkip6){
     this.wkip6=wkip6;
  }
  public int  getWkip6( ){
     return wkip6;
  }
  public void setWkip7(int wkip7){
     this.wkip7=wkip7;
  }
  public int  getWkip7( ){
     return wkip7;
  }
  public void setWkip8(int wkip8){
     this.wkip8=wkip8;
  }
  public int  getWkip8( ){
     return wkip8;
  }
  public void setWkip9(int wkip9){
     this.wkip9=wkip9;
  }
  public int  getWkip9( ){
     return wkip9;
  }
  public void setWkip10(int wkip10){
     this.wkip10=wkip10;
  }
  public int  getWkip10( ){
     return wkip10;
  }
  public void setWkip11(int wkip11){
     this.wkip11=wkip11;
  }
  public int  getWkip11( ){
     return wkip11;
  }
  public void setWkip12(int wkip12){
     this.wkip12=wkip12;
  }
  public int  getWkip12( ){
     return wkip12;
  }
  public void setWkip13(int wkip13){
     this.wkip13=wkip13;
  }
  public int  getWkip13( ){
     return wkip13;
  }
  public void setWkip14(int wkip14){
     this.wkip14=wkip14;
  }
  public int  getWkip14( ){
     return wkip14;
  }
  public void setWkip15(int wkip15){
     this.wkip15=wkip15;
  }
  public int  getWkip15( ){
     return wkip15;
  }
  public void setWkip16(int wkip16){
     this.wkip16=wkip16;
  }
  public int  getWkip16( ){
     return wkip16;
  }
  public void setWkip17(int wkip17){
     this.wkip17=wkip17;
  }
  public int  getWkip17( ){
     return wkip17;
  }
  public void setWkip18(int wkip18){
     this.wkip18=wkip18;
  }
  public int  getWkip18( ){
     return wkip18;
  }
  public void setWkip19(int wkip19){
     this.wkip19=wkip19;
  }
  public int  getWkip19( ){
     return wkip19;
  }
  public void setWkip20(int wkip20){
     this.wkip20=wkip20;
  }
  public int  getWkip20( ){
     return wkip20;
  }
  public void setWkip21(int wkip21){
     this.wkip21=wkip21;
  }
  public int  getWkip21( ){
     return wkip21;
  }
  public void setWkip22(int wkip22){
     this.wkip22=wkip22;
  }
  public int  getWkip22( ){
     return wkip22;
  }
  public void setWkip23(int wkip23){
     this.wkip23=wkip23;
  }
  public int  getWkip23( ){
     return wkip23;
  }
  public void setWkip24(int wkip24){
     this.wkip24=wkip24;
  }
  public int  getWkip24( ){
     return wkip24;
  }
  public void setWkip25(int wkip25){
     this.wkip25=wkip25;
  }
  public int  getWkip25( ){
     return wkip25;
  }
  public void setWkip26(int wkip26){
     this.wkip26=wkip26;
  }
  public int  getWkip26( ){
     return wkip26;
  }
  public void setWkip27(int wkip27){
     this.wkip27=wkip27;
  }
  public int  getWkip27( ){
     return wkip27;
  }
  public void setWkip28(int wkip28){
     this.wkip28=wkip28;
  }
  public int  getWkip28( ){
     return wkip28;
  }
  public void setWkip29(int wkip29){
     this.wkip29=wkip29;
  }
  public int  getWkip29( ){
     return wkip29;
  }
  public void setWkip30(int wkip30){
     this.wkip30=wkip30;
  }
  public int  getWkip30( ){
     return wkip30;
  }
  public void setWkip31(int wkip31){
     this.wkip31=wkip31;
  }
  public int  getWkip31( ){
     return wkip31;
  }
  public void setWkip32(int wkip32){
     this.wkip32=wkip32;
  }
  public int  getWkip32( ){
     return wkip32;
  }
  public void setWkip33(int wkip33){
     this.wkip33=wkip33;
  }
  public int  getWkip33( ){
     return wkip33;
  }
  public void setWkip34(int wkip34){
     this.wkip34=wkip34;
  }
  public int  getWkip34( ){
     return wkip34;
  }
  public void setWkip35(int wkip35){
     this.wkip35=wkip35;
  }
  public int  getWkip35( ){
     return wkip35;
  }
  public void setWkip36(int wkip36){
     this.wkip36=wkip36;
  }
  public int  getWkip36( ){
     return wkip36;
  }
  public void setWkip37(int wkip37){
     this.wkip37=wkip37;
  }
  public int  getWkip37( ){
     return wkip37;
  }
  public void setWkip38(int wkip38){
     this.wkip38=wkip38;
  }
  public int  getWkip38( ){
     return wkip38;
  }
  public void setWkip39(int wkip39){
     this.wkip39=wkip39;
  }
  public int  getWkip39( ){
     return wkip39;
  }
  public void setWkip40(int wkip40){
     this.wkip40=wkip40;
  }
  public int  getWkip40( ){
     return wkip40;
  }
  public void setWkip41(int wkip41){
     this.wkip41=wkip41;
  }
  public int  getWkip41( ){
     return wkip41;
  }
  public void setWkip42(int wkip42){
     this.wkip42=wkip42;
  }
  public int  getWkip42( ){
     return wkip42;
  }
  public void setWkip43(int wkip43){
     this.wkip43=wkip43;
  }
  public int  getWkip43( ){
     return wkip43;
  }
  public void setWkip44(int wkip44){
     this.wkip44=wkip44;
  }
  public int  getWkip44( ){
     return wkip44;
  }
  public void setWkip45(int wkip45){
     this.wkip45=wkip45;
  }
  public int  getWkip45( ){
     return wkip45;
  }
  public void setWkip46(int wkip46){
     this.wkip46=wkip46;
  }
  public int  getWkip46( ){
     return wkip46;
  }
  public void setWkip47(int wkip47){
     this.wkip47=wkip47;
  }
  public int  getWkip47( ){
     return wkip47;
  }
  public void setWkip48(int wkip48){
     this.wkip48=wkip48;
  }
  public int  getWkip48( ){
     return wkip48;
  }
  public void setWkip49(int wkip49){
     this.wkip49=wkip49;
  }
  public int  getWkip49( ){
     return wkip49;
  }
  public void setWkip50(int wkip50){
     this.wkip50=wkip50;
  }
  public int  getWkip50( ){
     return wkip50;
  }
  public void setRouteNum(int routeNum){
     this.routeNum=routeNum;
  }
  public int  getRouteNum( ){
     return routeNum;
  }
  public void setSerialType(int serialType){
     this.serialType=serialType;
  }
  public int  getSerialType( ){
     return serialType;
  }
   public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public float getRatedVoltage() {
	return ratedVoltage;
}
public void setRatedVoltage(float ratedVoltage) {
	this.ratedVoltage = ratedVoltage;
}
public String getWkip1St() {
	return wkip1St;
}
public void setWkip1St(String wkip1St) {
	this.wkip1St = wkip1St;
}
public String getWkip2St() {
	return wkip2St;
}
public void setWkip2St(String wkip2St) {
	this.wkip2St = wkip2St;
}
public String getWkip3St() {
	return wkip3St;
}
public void setWkip3St(String wkip3St) {
	this.wkip3St = wkip3St;
}
public String getWkip4St() {
	return wkip4St;
}
public void setWkip4St(String wkip4St) {
	this.wkip4St = wkip4St;
}
public String getWkip5St() {
	return wkip5St;
}
public void setWkip5St(String wkip5St) {
	this.wkip5St = wkip5St;
}
public String getWkip6St() {
	return wkip6St;
}
public void setWkip6St(String wkip6St) {
	this.wkip6St = wkip6St;
}
public String getWkip7St() {
	return wkip7St;
}
public void setWkip7St(String wkip7St) {
	this.wkip7St = wkip7St;
}
public String getWkip8St() {
	return wkip8St;
}
public void setWkip8St(String wkip8St) {
	this.wkip8St = wkip8St;
}
public String getWkip9St() {
	return wkip9St;
}
public void setWkip9St(String wkip9St) {
	this.wkip9St = wkip9St;
}
public String getWkip10St() {
	return wkip10St;
}
public void setWkip10St(String wkip10St) {
	this.wkip10St = wkip10St;
}
public String getWkip11St() {
	return wkip11St;
}
public void setWkip11St(String wkip11St) {
	this.wkip11St = wkip11St;
}

public String getWkip12St() {
	return wkip12St;
}
public void setWkip12St(String wkip12St) {
	this.wkip12St = wkip12St;
}
public String getWkip13St() {
	return wkip13St;
}
public void setWkip13St(String wkip13St) {
	this.wkip13St = wkip13St;
}
public String getWkip14St() {
	return wkip14St;
}
public void setWkip14St(String wkip14St) {
	this.wkip14St = wkip14St;
}
public void setActive(boolean isActive) {
	this.isActive = isActive;
}
public String toString( ){
    return "className=Sroute"+
      ",id="+getId( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",code="+getCode( )+
      ",version="+getVersion( )+
      ",isActive="+getIsActive( )+
      ",productlineCode="+getProductlineCode( )+
      ",factoryCode="+getFactoryCode( )+
      ",wkip1="+getWkip1( )+
      ",wkip2="+getWkip2( )+
      ",wkip3="+getWkip3( )+
      ",wkip4="+getWkip4( )+
      ",wkip5="+getWkip5( )+
      ",wkip6="+getWkip6( )+
      ",wkip7="+getWkip7( )+
      ",wkip8="+getWkip8( )+
      ",wkip9="+getWkip9( )+
      ",wkip10="+getWkip10( )+
      ",wkip11="+getWkip11( )+
      ",wkip12="+getWkip12( )+
      ",wkip13="+getWkip13( )+
      ",wkip14="+getWkip14( )+
      ",wkip15="+getWkip15( )+
      ",wkip16="+getWkip16( )+
      ",wkip17="+getWkip17( )+
      ",wkip18="+getWkip18( )+
      ",wkip19="+getWkip19( )+
      ",wkip20="+getWkip20( )+
      ",wkip21="+getWkip21( )+
      ",wkip22="+getWkip22( )+
      ",wkip23="+getWkip23( )+
      ",wkip24="+getWkip24( )+
      ",wkip25="+getWkip25( )+
      ",wkip26="+getWkip26( )+
      ",wkip27="+getWkip27( )+
      ",wkip28="+getWkip28( )+
      ",wkip29="+getWkip29( )+
      ",wkip30="+getWkip30( )+
      ",wkip31="+getWkip31( )+
      ",wkip32="+getWkip32( )+
      ",wkip33="+getWkip33( )+
      ",wkip34="+getWkip34( )+
      ",wkip35="+getWkip35( )+
      ",wkip36="+getWkip36( )+
      ",wkip37="+getWkip37( )+
      ",wkip38="+getWkip38( )+
      ",wkip39="+getWkip39( )+
      ",wkip40="+getWkip40( )+
      ",wkip41="+getWkip41( )+
      ",wkip42="+getWkip42( )+
      ",wkip43="+getWkip43( )+
      ",wkip44="+getWkip44( )+
      ",wkip45="+getWkip45( )+
      ",wkip46="+getWkip46( )+
      ",wkip47="+getWkip47( )+
      ",wkip48="+getWkip48( )+
      ",wkip49="+getWkip49( )+
      ",wkip50="+getWkip50( )+
      ",routeNum="+getRouteNum( )+
      ",serialType="+getSerialType( ) ;
 }
}