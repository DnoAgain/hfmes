package com.proiot.security.domain;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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

import com.alibaba.fastjson.annotation.JSONField;
import com.proiot.frame.domain.BaseObject;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;
@Entity
@Table(name = "sys_menu")
public class Menu  extends BaseObject<Menu>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="menu_ID_SEQ")
  @SequenceGenerator(name="menu_ID_SEQ",sequenceName="menu_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
@Size(min = 3, max = 50)
@Pattern(regexp="[a-z,A-Z]\\w{2,50}")
  @Column(name="code")
  private String code;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  @JSONField(name="name") 
  private String nameCn;
  @Column(name="murl")
  private String murl;
  @Column(name="parent_code")
  private String parentCode;
  @Column(name="haschild")
  @JSONField(name="isParent") 
  private boolean haschild;  
  @Column(name="seqindex")
  private int seqindex;
  
  
  @Column(name="screenid")
  private String screenid;   
  
 
  @Transient
  private List<Menu> children;
  
  @Transient
  private boolean checked;
  @Transient
  private boolean open;
  
 

public List<Menu> getChildren() {
	return children;
}
public void setChildren(List<Menu> children) {
	this.children = children;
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
  public void setNameEn(String nameEn){
     this.nameEn=nameEn;
  }
  public String  getNameEn( ){
     return nameEn;
  }
  public void setNameCn(String nameCn){
     this.nameCn=nameCn;
  }
  public String  getNameCn( ){
     return nameCn;
  }
  public void setMurl(String url){
     this.murl=url;
  }
  public String  getMurl( ){
     return murl;
  }
  public void setParentCode(String parentCode){
     this.parentCode=parentCode;
  }
  public String  getParentCode( ){
     return parentCode;
  }
  public void setHaschild(boolean haschild){
     this.haschild=haschild;
  }
  public boolean  getHaschild( ){
     return haschild;
  }
   public int getSeqindex() {
	return seqindex;
}
public void setSeqindex(int seqindex) {
	this.seqindex = seqindex;
}
public boolean isChecked() {
	return checked;
}
public boolean isOpen() {
	return open;
}
public void setChecked(boolean checked) {
	this.checked = checked;
}
public void setOpen(boolean open) {
	this.open = open;
}
public String getScreenid() {
	return screenid;
}
public void setScreenid(String screenid) {
	this.screenid = screenid;
}
public String toString( ){
    return "className=Menu"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",url="+getMurl( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",parentCode="+getParentCode( )+
      ",haschild="+getHaschild( )+
      ",seqindex="+getSeqindex();
 }
}