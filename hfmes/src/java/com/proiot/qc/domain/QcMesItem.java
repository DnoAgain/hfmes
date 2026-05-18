package com.proiot.qc.domain;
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
@Table(name = "qc_mes_item")
public class QcMesItem  extends BaseObject<QcMesItem>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="qc_mes_item_ID_SEQ")
  @SequenceGenerator(name="qc_mes_item_ID_SEQ",sequenceName="qc_mes_item_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="sn")
  private String sn;
  @Column(name="item_id")
  private String itemId;
  @Column(name="item_name")
  private String itemName;
  @Column(name="process_code")
  private String processCode;
  @Column(name="group_id")
  private String groupId;
  @Column(name="maxvalue")
  private String maxvalue;
  @Column(name="minvalue")
  private String minvalue;
  @Column(name="operater_user_name")
  private String operaterUserName;
  @Column(name="qc_method")
  private String qcMethod;
  @Column(name="group_name")
  private String groupName;
  @Column(name="group_code")
  private String groupCode;
  @Column(name="qc_value")
  private String qcValue;
  @Column(name="qc_passed")
  private boolean qcPassed;
  @Column(name="value_type")
  private String valueType;
  
  @Column(name="value_unit")
  private String valueUnit;
  
  @Column(name="sort_code")
  private int sortCode;
  
  @Column(name="collect_mode")
  private String collectMode;
  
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
  public void setSn(String sn){
     this.sn=sn;
  }
  public String  getSn( ){
     return sn;
  }
  public void setItemId(String itemId){
     this.itemId=itemId;
  }
  public String  getItemId( ){
     return itemId;
  }
  public void setItemName(String itemName){
     this.itemName=itemName;
  }
  public String  getItemName( ){
     return itemName;
  }
  public void setProcessCode(String processCode){
     this.processCode=processCode;
  }
  public String  getProcessCode( ){
     return processCode;
  }
  public void setGroupId(String groupId){
     this.groupId=groupId;
  }
  public String  getGroupId( ){
     return groupId;
  }
  public void setMaxvalue(String maxvalue){
     this.maxvalue=maxvalue;
  }
  public String  getMaxvalue( ){
     return maxvalue;
  }
  public void setMinvalue(String minvalue){
     this.minvalue=minvalue;
  }
  public String  getMinvalue( ){
     return minvalue;
  }
  public void setOperaterUserName(String operaterUserName){
     this.operaterUserName=operaterUserName;
  }
  public String  getOperaterUserName( ){
     return operaterUserName;
  }
  public void setQcMethod(String qcMethod){
     this.qcMethod=qcMethod;
  }
  public String  getQcMethod( ){
     return qcMethod;
  }
  public void setGroupName(String groupName){
     this.groupName=groupName;
  }
  public String  getGroupName( ){
     return groupName;
  }
   public String getGroupCode() {
	return groupCode;
}
public void setGroupCode(String groupCode) {
	this.groupCode = groupCode;
}
public String getQcValue() {
	return qcValue;
}
public void setQcValue(String qcValue) {
	this.qcValue = qcValue;
}
public boolean isQcPassed() {
	return qcPassed;
}
public void setQcPassed(boolean qcPassed) {
	this.qcPassed = qcPassed;
}
public String getValueType() {
	return valueType;
}
public void setValueType(String valueType) {
	this.valueType = valueType;
}
public String getValueUnit() {
	return valueUnit;
}
public void setValueUnit(String valueUnit) {
	this.valueUnit = valueUnit;
}
public int getSortCode() {
	return sortCode;
}
public void setSortCode(int sortCode) {
	this.sortCode = sortCode;
}
public String getCollectMode() {
	return collectMode;
}
public void setCollectMode(String collectMode) {
	this.collectMode = collectMode;
}
public String toString( ){
    return "className=QcMesItem"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",sn="+getSn( )+
      ",itemId="+getItemId( )+
      ",itemName="+getItemName( )+
      ",processCode="+getProcessCode( )+
      ",groupId="+getGroupId( )+
      ",maxvalue="+getMaxvalue( )+
      ",minvalue="+getMinvalue( )+
      ",operaterUserName="+getOperaterUserName( )+
      ",qcMethod="+getQcMethod( )+
      ",groupName="+getGroupName( ) ;
 }
}