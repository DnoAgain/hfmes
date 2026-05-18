package com.proiot.qa.domain;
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
@Table(name = "yidun_map")
public class YidunMap  extends BaseObject<YidunMap>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="yidun_map_ID_SEQ")
  @SequenceGenerator(name="yidun_map_ID_SEQ",sequenceName="yidun_map_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="part_name")
  private String partName;
  @Column(name="neizhui")
  private int neizhui;
  /**vtgeli-VTD**/
  @Column(name="vtgeli")
  private int vtgeli;
  
  @Column(name="vcb")
  private int vcb;
  
  @Column(name="ps3")
  private int ps3;
  
  public YidunMap() {
	  vcb=0;
	  ps3=0;
	  vtgeli=0;
	  neizhui=0;
	  partName="";
	  code="";
	  nameCn="";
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
  public void setPartName(String partName){
     this.partName=partName;
  }
  public String  getPartName( ){
     return partName;
  }
  public void setNeizhui(int neizhui){
     this.neizhui=neizhui;
  }
  public int  getNeizhui( ){
     return neizhui;
  }
  public void setVtgeli(int vtgeli){
     this.vtgeli=vtgeli;
  }
  public int  getVtgeli( ){
     return vtgeli;
  }
  
   public String toString( ){
    return "className=YidunMap"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",partName="+getPartName( )+
      ",neizhui="+getNeizhui( )+
      ",vtgeli="+getVtgeli( )
       ;
 }
public int getVcb() {
	return vcb;
}
public void setVcb(int vcb) {
	this.vcb = vcb;
}
public int getPs3() {
	return ps3;
}
public void setPs3(int ps3) {
	this.ps3 = ps3;
}
}