package com.proiot.product.domain;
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
@Table(name = "load_product")
public class LoadProduct  extends BaseObject<LoadProduct>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="load_product_ID_SEQ")
  @SequenceGenerator(name="load_product_ID_SEQ",sequenceName="load_product_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="container_code")
  private int containerCode;
  @Column(name="productline_code")
  private String productlineCode;
  @Column(name="serial_code")
  private String serialCode;
  @Column(name="product_type")
  private String productType;
  @Column(name="workstation_flow")
  private String workstationFlow;
  @Column(name="turnon_safe_voltage")
  private String turnonSafeVoltage;
  @Column(name="turnoff_safe_voltage")
  private String turnoffSafeVoltage;
  @Column(name="storage_voltage")
  private String storageVoltage;
  @Column(name="lock")
  private boolean lock;
  @Column(name="read")
  private boolean read;
  @Column(name="phrasewithstand_voltage")
  private double phrasewithstandVoltage;
  @Column(name="groundwithstand_voltage")
  private double groundwithstandVoltage;
  @Column(name="phrase_distance")
  private double phraseDistance;
  @Column(name="updown_distance")
  private double updownDistance;
  @Column(name="downshell_distance")
  private double downshellDistance;
  @Column(name="arm_length")
  private double armLength;
  @Column(name="contact_size")
  private double contactSize;
  @Column(name="platformCode")
  private int platformCode;
  @Column(name="across_withstand_voltage")
  private int acrossWithstandVoltage;
  @Column(name="impulse_withstand_voltage")
  private float impulseWithstandVoltage;
  
  @Column(name="cross_next_seqmac")
  private float crossNextSeqmac;
  
  public float getImpulseWithstandVoltage() {
	return impulseWithstandVoltage;
}
  
  @Column(name="car_lock")
  private boolean carLock;

  @Column(name="online_macaddr")
  private int onlineMacaddr;
  
  
  
  
  public boolean getCarLock() {
  	return carLock;
  }
  public void setCarLock(boolean carLock) {
  	this.carLock = carLock;
  }
public void setImpulseWithstandVoltage(float impulseWithstandVoltage) {
	this.impulseWithstandVoltage = impulseWithstandVoltage;
}
public int getPlatformCode() {
	return platformCode;
}
public void setPlatformCode(int platformCode) {
	this.platformCode = platformCode;
}
public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
  }
  public void setContainerCode(int containerCode){
     this.containerCode=containerCode;
  }
  public int  getContainerCode( ){
     return containerCode;
  }
  public void setProductlineCode(String productlineCode){
     this.productlineCode=productlineCode;
  }
  public String  getProductlineCode( ){
     return productlineCode;
  }
  public void setSerialCode(String serialCode){
     this.serialCode=serialCode;
  }
  public String  getSerialCode( ){
     return serialCode;
  }
  public void setProductType(String productType){
     this.productType=productType;
  }
  public String  getProductType( ){
     return productType;
  }
  public void setWorkstationFlow(String workstationFlow){
     this.workstationFlow=workstationFlow;
  }
  public String  getWorkstationFlow( ){
     return workstationFlow;
  }
  public void setTurnonsafeVoltage(String turnonVoltage){
     this.turnonSafeVoltage=turnonVoltage;
  }
  public String  getTurnonSafeVoltage( ){
     return turnonSafeVoltage;
  }
  public void setTurnoffSafeVoltage(String turnoffVoltage){
     this.turnoffSafeVoltage=turnoffVoltage;
  }
  public String  getTurnoffSafeVoltage( ){
     return turnoffSafeVoltage;
  }
  public void setStorageVoltage(String storageVoltage){
     this.storageVoltage=storageVoltage;
  }
  public String  getStorageVoltage( ){
     return storageVoltage;
  }
  public void setLock(boolean lock){
     this.lock=lock;
  }
  public boolean  getLock( ){
     return lock;
  }
  public void setRead(boolean read){
     this.read=read;
  }
  public boolean  getRead( ){
     return read;
  }
  public double getContactSize() {
	return contactSize;
}
public int getAcrossWithstandVoltage() {
	return acrossWithstandVoltage;
}
public void setAcrossWithstandVoltage(int acrossWithstandVoltage) {
	this.acrossWithstandVoltage = acrossWithstandVoltage;
}
public void setContactSize(double contactSize) {
	this.contactSize = contactSize;
}
public void setPhrasewithstandVoltage(double phrasewithstandVoltage){
     this.phrasewithstandVoltage=phrasewithstandVoltage;
  }
  public double  getPhrasewithstandVoltage( ){
     return phrasewithstandVoltage;
  }
  public void setGroundwithstandVoltage(double groundwithstandVoltage){
     this.groundwithstandVoltage=groundwithstandVoltage;
  }
  public double  getGroundwithstandVoltage( ){
     return groundwithstandVoltage;
  }
  public void setPhraseDistance(double phraseDistance){
     this.phraseDistance=phraseDistance;
  }
  public double  getPhraseDistance( ){
     return phraseDistance;
  }
  public void setUpdownDistance(double updownDistance){
     this.updownDistance=updownDistance;
  }
  public double  getUpdownDistance( ){
     return updownDistance;
  }
  public void setDownshellDistance(double downshellDistance){
     this.downshellDistance=downshellDistance;
  }
  public double  getDownshellDistance( ){
     return downshellDistance;
  }
  public void setArmLength(double armLength){
     this.armLength=armLength;
  }
  public double  getArmLength( ){
     return armLength;
  }
   public int getOnlineMacaddr() {
	return onlineMacaddr;
}
public void setOnlineMacaddr(int onlineMacaddr) {
	this.onlineMacaddr = onlineMacaddr;
}
public float getCrossNextSeqmac() {
	return crossNextSeqmac;
}
public void setCrossNextSeqmac(float crossNextSeqmac) {
	this.crossNextSeqmac = crossNextSeqmac;
}

public String toString( ){
    return "className=LoadProduct"+
      ",id="+getId( )+
      ",containerCode="+getContainerCode( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",productlineCode="+getProductlineCode( )+
      ",serialCode="+getSerialCode( )+
      ",productType="+getProductType( )+
      ",workstationFlow="+getWorkstationFlow( )+
      ",turnonVoltage="+getTurnonSafeVoltage( )+
      ",turnoffVoltage="+getTurnoffSafeVoltage( )+
      ",storageVoltage="+getStorageVoltage( )+
      ",lock="+getLock( )+
      ",read="+getRead( )+
      ",phrasewithstandVoltage="+getPhrasewithstandVoltage( )+
      ",groundwithstandVoltage="+getGroundwithstandVoltage( )+
      ",phraseDistance="+getPhraseDistance( )+
      ",updownDistance="+getUpdownDistance( )+
      ",downshellDistance="+getDownshellDistance( )+
      ",armLength="+getArmLength( ) ;
 }
}