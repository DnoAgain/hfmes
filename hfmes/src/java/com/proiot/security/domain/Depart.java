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

import com.alibaba.fastjson.annotation.JSONField;
import com.proiot.frame.domain.BaseObject;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;
/***部门树***/
@Entity
@Table(name = "depart")
public class Depart  extends BaseObject<Depart>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="depart_ID_SEQ")
  @SequenceGenerator(name="depart_ID_SEQ",sequenceName="depart_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
@Size(min = 3, max = 50)
  @Column(name="code")
  private String code;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  @JSONField(name="name") 
  private String nameCn;
  @Column(name="parent_code")
  private String parentCode;
  @Column(name = "haschild")  
  @JSONField(name="isParent") 
	private boolean haschild;
  
  @Column(name = "node_type")
  private int nodeType;
  public int getNodeType() {
	return nodeType;
}
public void setNodeType(int nodeType) {
	this.nodeType = nodeType;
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
  public void setParentCode(String parentCode){
     this.parentCode=parentCode;
  }
  public String  getParentCode( ){
     return parentCode;
  }
   public boolean isHaschild() {
	return haschild;
}
public void setHaschild(boolean haschild) {
	this.haschild = haschild;
}
public String toString( ){
    return "className=Departs"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",parentCode="+getParentCode( ) ;
 }
}