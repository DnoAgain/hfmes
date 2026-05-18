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
@Table(name = "product_bom")
public class ProductBom  extends BaseObject<ProductBom>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_bom_ID_SEQ")
  @SequenceGenerator(name="product_bom_ID_SEQ",sequenceName="product_bom_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="product_sn")
  private String productSn;
  @Column(name="material_no")
  private String materialNo;
  @Column(name="material_description")
  private String materialDescription;
  @Column(name="required_qty")
  private float requiredQty;
  @Column(name="bom_unit")
  private String bomUnit;
  @Column(name="keyed")
  private int keyed;
  @Column(name="controlled")
  private int controlled;
  @Column(name="inshort")
  private double inshort;
  @Column(name="process_code")
  private String processCode;
  @Column(name="pick_macaddr")
  private int pickMacaddr;
  @Column(name="serial_sns")
  private String serialSns;
  @Column(name="wo")
  private String wo;
  @Transient
  private String processName;
  
  @Column(name="checkin_qty")
  private float checkinQty;
  
  
  
  @Column(name="seq_index")
  private int seqIndex;
  
  
  @Column(name="remarks")
  private String remarks;
  
  @Column(name="caddrawing")
  private String caddrawing;
  
  public float getCheckinQty() {
	return checkinQty;
}
public void setCheckinQty(float checkinQty) {
	this.checkinQty = checkinQty;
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
  public void setProductSn(String productSn){
     this.productSn=productSn;
  }
  public String  getProductSn( ){
     return productSn;
  }
  public void setMaterialNo(String materialNo){
     this.materialNo=materialNo;
  }
  public String  getMaterialNo( ){
     return materialNo;
  }
  public void setMaterialDescription(String materialDescription){
     this.materialDescription=materialDescription;
  }
  public String  getMaterialDescription( ){
     return materialDescription;
  }
  public void setRequiredQty(float requiredQty){
     this.requiredQty=requiredQty;
  }
  public float  getRequiredQty( ){
     return requiredQty;
  }
  public void setBomUnit(String bomUnit){
     this.bomUnit=bomUnit;
  }
  public String  getBomUnit( ){
     return bomUnit;
  }
  public void setKeyed(int keyed){
     this.keyed=keyed;
  }
  public int  getKeyed( ){
     return keyed;
  }
  public void setControlled(int controlled){
     this.controlled=controlled;
  }
  public int  getControlled( ){
     return controlled;
  }
  public void setInshort(double inshort){
     this.inshort=inshort;
  }
  public double  getInshort( ){
     return inshort;
  }
  public void setProcessCode(String processCode){
     this.processCode=processCode;
  }
  public String  getProcessCode( ){
     return processCode;
  }
  public void setPickMacaddr(int pickMacaddr){
     this.pickMacaddr=pickMacaddr;
  }
  public int  getPickMacaddr( ){
     return pickMacaddr;
  }
  public void setSerialSns(String serialSns){
     this.serialSns=serialSns;
  }
  public String  getSerialSns( ){
     return serialSns;
  }
  public void setWo(String wo){
     this.wo=wo;
  }
  public String  getWo( ){
     return wo;
  }
  
public String getProcessName() {
	return processName;
}
public void setProcessName(String processName) {
	this.processName = processName;
}
public int getSeqIndex() {
	return seqIndex;
}
public void setSeqIndex(int seqIndex) {
	this.seqIndex = seqIndex;
}
public String getRemarks() {
	return remarks;
}
public void setRemarks(String remarks) {
	this.remarks = remarks;
}
public String getCaddrawing() {
	return caddrawing;
}
public void setCaddrawing(String caddrawing) {
	this.caddrawing = caddrawing;
}
public String toString( ){
    return "className=ProductBom"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",productSn="+getProductSn( )+
      ",materialNo="+getMaterialNo( )+
      ",materialDescription="+getMaterialDescription( )+
      ",requiredQty="+getRequiredQty( )+
      ",bomUnit="+getBomUnit( )+
      ",keyed="+getKeyed( )+
      ",controlled="+getControlled( )+
      ",inshort="+getInshort( )+
      ",processCode="+getProcessCode( )+
      ",pickMacaddr="+getPickMacaddr( )+
      ",serialSns="+getSerialSns( )+
      ",wo="+getWo( )+
      ",remartks="+remarks;
 }
}