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
@Table(name = "cabinet_bom")
public class CabinetBom  extends BaseObject<CabinetBom>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="cabinet_bom_ID_SEQ")
  @SequenceGenerator(name="cabinet_bom_ID_SEQ",sequenceName="cabinet_bom_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
//@Size(min = 3, max = 6)
//@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="cabinet_serial")
  private String cabinetSerial;
  @Column(name="cabinet_id")
  private int cabinetId;
  @Column(name="wbs")
  private String wbs;
  @Column(name="root_material_no")
  private String rootMaterialNo;
  @Column(name="root_material_name")
  private String rootMaterialName;
  @Column(name="count")
  private double count;
  
  @Column(name="root_schematic_no")
  private String rootSchematicNo;
  @Column(name="material_coding")
  private String materialCoding;
  @Column(name="material_name")
  private String materialName;
  @Column(name="consum_quato")
  private double consumQuato;
  @Column(name="material_unit")
  private String materialUnit;
  @Column(name="drawer_cab_no")
  private String drawerCabNo;
  @Column(name="material_model")
  private String materialModel;
  @Column(name="blueprint")
  private String blueprint;
  @Column(name="remarks")
  private String remarks;
  @Column(name="plan_cabinet_id")
  private int planCabinetId;
  @Column(name="inshort")
  private int inshort;
  @Column(name="seq_index")
  private int seqIndex;
  @Column(name="category")
  private int category;
  @Column(name="bom_level")
  private int bomLevel;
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
  public void setCabinetSerial(String cabinetSerial){
     this.cabinetSerial=cabinetSerial;
  }
  public String  getCabinetSerial( ){
     return cabinetSerial;
  }
  public void setCabinetId(int cabinetId){
     this.cabinetId=cabinetId;
  }
  public int  getCabinetId( ){
     return cabinetId;
  }
  public void setWbs(String wbs){
     this.wbs=wbs;
  }
  public String  getWbs( ){
     return wbs;
  }
  public void setRootMaterialNo(String rootMaterialNo){
     this.rootMaterialNo=rootMaterialNo;
  }
  public String  getRootMaterialNo( ){
     return rootMaterialNo;
  }
  public void setRootMaterialName(String rootMaterialName){
     this.rootMaterialName=rootMaterialName;
  }
  public String  getRootMaterialName( ){
     return rootMaterialName;
  }
  public void setCount(double count){
     this.count=count;
  }
  public double  getCount( ){
     return count;
  }
  
  public void setRootSchematicNo(String rootSchematicNo){
     this.rootSchematicNo=rootSchematicNo;
  }
  public String  getRootSchematicNo( ){
     return rootSchematicNo;
  }
  public void setMaterialCoding(String materialCoding){
     this.materialCoding=materialCoding;
  }
  public String  getMaterialCoding( ){
     return materialCoding;
  }
  public void setMaterialName(String materialName){
     this.materialName=materialName;
  }
  public String  getMaterialName( ){
     return materialName;
  }
  public void setConsumQuato(double consumQuato){
     this.consumQuato=consumQuato;
  }
  public double  getConsumQuato( ){
     return consumQuato;
  }
  public void setDrawerCabNo(String drawerCabNo){
     this.drawerCabNo=drawerCabNo;
  }
  public String  getDrawerCabNo( ){
     return drawerCabNo;
  }
  public void setMaterialModel(String materialModel){
     this.materialModel=materialModel;
  }
  public String  getMaterialModel( ){
     return materialModel;
  }
  public void setBlueprint(String blueprint){
     this.blueprint=blueprint;
  }
  public String  getBlueprint( ){
     return blueprint;
  }
  public void setRemarks(String remarks){
     this.remarks=remarks;
  }
  public String  getRemarks( ){
     return remarks;
  }
   public int getPlanCabinetId() {
	return planCabinetId;
}
public void setPlanCabinetId(int planCabinetId) {
	this.planCabinetId = planCabinetId;
}
public String getMaterialUnit() {
	return materialUnit;
}
public void setMaterialUnit(String materialUnit) {
	this.materialUnit = materialUnit;
}
public int getInshort() {
	return inshort;
}
public void setInshort(int inshort) {
	this.inshort = inshort;
}
public int getSeqIndex() {
	return seqIndex;
}
public void setSeqIndex(int seqIndex) {
	this.seqIndex = seqIndex;
}
public int getBomLevel() {
	return bomLevel;
}
public void setBomLevel(int bomLevel) {
	this.bomLevel = bomLevel;
}
public int getCategory() {
	return category;
}
public void setCategory(int category) {
	this.category = category;
}
public String toString( ){
    return "className=CabinetBom"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",cabinetSerial="+getCabinetSerial( )+
      ",cabinetId="+getCabinetId( )+
      ",wbs="+getWbs( )+
      ",rootMaterialNo="+getRootMaterialNo( )+
      ",rootMaterialName="+getRootMaterialName( )+
      ",count="+getCount( )+
      
      ",rootSchematicNo="+getRootSchematicNo( )+
      ",drawerMaterialCoding="+getMaterialCoding( )+
      ",drawerMaterialName="+getMaterialName( )+
      ",drawerConsumQuato="+getConsumQuato( )+
      ",drawerCabNo="+getDrawerCabNo( )+
      ",drawerProductionType="+getMaterialModel( )+
      ",drawerSchematicNo="+getBlueprint( )+
      ",remarks="+getRemarks( ) ;
 }
}