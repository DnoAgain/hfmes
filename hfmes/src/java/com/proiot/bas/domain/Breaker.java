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
@Table(name = "breaker")
public class Breaker  extends BaseObject<Breaker>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="breaker_ID_SEQ")
  @SequenceGenerator(name="breaker_ID_SEQ",sequenceName="breaker_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
//@Size(min = 3, max = 6)
//@Pattern(regexp="[a-z,A-Z]\\w{2,5}")
  @Column(name="highland")
  private boolean highland;
  
  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="barcode")
  private String barcode;
  @Column(name="rated_voltage")
  private double ratedVoltage;
  @Column(name="withstand_voltage")
  private double withstandVoltage;
  @Column(name="rated_current")
  private double ratedCurrent;
  @Column(name="impulse_withstand_voltage")
  private double impulseWithstandVoltage;
  @Column(name="rated_frequency")
  private int ratedFrequency;
  @Column(name="rated_breakingwithstandcurrent")
  private double ratedBreakingwithstandcurrent;
  @Column(name="rated_makingcurrent")
  private double ratedMakingcurrent;
  @Column(name="opening_mintime")
  private int openingMintime;
  @Column(name="opening_maxtime")
  private int openingMaxtime;
  @Column(name="closing_mintime")
  private int closingMintime;
  @Column(name="closing_maxtime")
  private int closingMaxtime;
  @Column(name="rated_peakwithstand_current")
  private double ratedPeakwithstandCurrent;
  @Column(name="rated_shortcuttime")
  private int ratedShortcuttime;
  @Column(name="rated_withstand_current")
  private double ratedWithstandCurrent;
  @Column(name="phrase_distance")
  private int phraseDistance;
  
  @Column(name="outer_length")
  private int outerLength;
  
  
  @Column(name="outer_width")
  private int outerWidth;
  
  
  @Column(name="outer_height")
  private int outerHeight;
  
  @Column(name="weight")
  private double weight;
  
  
  @Column(name="phrase_withstand_voltage")
  private double phraseWithstandVoltage;
  
  @Column(name="ground_withstand_voltage")
  private double groundWithstandVoltage;
  
  @Column(name="contact_updown_distance")
  private int contactUpdownDistance;
  
  @Column(name="contact_ground_distance")
  private int contactGroundDistance;
  
  @Column(name="contactarm_length")
  private int contactarmLength;
  @Column(name="poll_choice")
  private short pollChoice;
  
  @Column(name="turnon_safe_voltage")
  private double turnonSafeVoltage;
  @Column(name="turnoff_safe_voltage")
  private double turnoffSafeVoltage;
  @Column(name="storage_voltage")
  private double storageVoltage;
  @Column(name="lock")
  private boolean lock;
 @Column(name="frame_model")
 private int frameModel;
  
 @Column(name="frame_list")
 private String frameList;
 
 @Column(name="rated_current_list")
 private String ratedCurrentList;
 
 @Column(name="functioncar")
 private boolean functioncar;
  
  public String getRatedCurrentList() {
	return ratedCurrentList;
}
public void setRatedCurrentList(String ratedCurrentList) {
	this.ratedCurrentList = ratedCurrentList;
}
public String getFrameList() {
	return frameList;
}
public void setFrameList(String frameList) {
	this.frameList = frameList;
}
public int getFrameModel() {
	return frameModel;
}
public void setFrameModel(int frameModel) {
	this.frameModel = frameModel;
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
  public void setBarcode(String barcode){
     this.barcode=barcode;
  }
  public String  getBarcode( ){
     return barcode;
  }
  public void setRatedVoltage(double ratedVoltage){
     this.ratedVoltage=ratedVoltage;
  }
  public double  getRatedVoltage( ){
     return ratedVoltage;
  }
  public void setWithstandVoltage(double withstandVoltage){
     this.withstandVoltage=withstandVoltage;
  }
  public double  getWithstandVoltage( ){
     return withstandVoltage;
  }
  public void setRatedCurrent(double ratedCurrent){
     this.ratedCurrent=ratedCurrent;
  }
  public double  getRatedCurrent( ){
     return ratedCurrent;
  }
  public void setImpulseWithstandVoltage(double impulseWithstandVoltage){
     this.impulseWithstandVoltage=impulseWithstandVoltage;
  }
  public double  getImpulseWithstandVoltage( ){
     return impulseWithstandVoltage;
  }
  public void setRatedFrequency(int ratedFrequency){
     this.ratedFrequency=ratedFrequency;
  }
  public int  getRatedFrequency( ){
     return ratedFrequency;
  }
  public void setRatedBreakingwithstandcurrent(double ratedBreakingwithstandcurrent){
     this.ratedBreakingwithstandcurrent=ratedBreakingwithstandcurrent;
  }
  public double  getRatedBreakingwithstandcurrent( ){
     return ratedBreakingwithstandcurrent;
  }
  public void setRatedMakingcurrent(double ratedMakingcurrent){
     this.ratedMakingcurrent=ratedMakingcurrent;
  }
  public double  getRatedMakingcurrent( ){
     return ratedMakingcurrent;
  }
  public void setOpeningMintime(int openingMintime){
     this.openingMintime=openingMintime;
  }
  public int  getOpeningMintime( ){
     return openingMintime;
  }
  public void setOpeningMaxtime(int openingMaxtime){
     this.openingMaxtime=openingMaxtime;
  }
  public int  getOpeningMaxtime( ){
     return openingMaxtime;
  }
  public void setClosingMintime(int closingMintime){
     this.closingMintime=closingMintime;
  }
  public int  getClosingMintime( ){
     return closingMintime;
  }
  public void setClosingMaxtime(int closingMaxtime){
     this.closingMaxtime=closingMaxtime;
  }
  public int  getClosingMaxtime( ){
     return closingMaxtime;
  }
  public void setRatedPeakwithstandCurrent(double ratedPeakwithstandCurrent){
     this.ratedPeakwithstandCurrent=ratedPeakwithstandCurrent;
  }
  public double  getRatedPeakwithstandCurrent( ){
     return ratedPeakwithstandCurrent;
  }
  public void setRatedShortcuttime(int ratedShortcuttime){
     this.ratedShortcuttime=ratedShortcuttime;
  }
  public int  getRatedShortcuttime( ){
     return ratedShortcuttime;
  }
  public void setRatedWithstandCurrent(double ratedWithstandCurrent){
     this.ratedWithstandCurrent=ratedWithstandCurrent;
  }
  public double  getRatedWithstandCurrent( ){
     return ratedWithstandCurrent;
  }
  public void setPhraseDistance(int poleDistance){
     this.phraseDistance=poleDistance;
  }
  public int  getPhraseDistance( ){
     return phraseDistance;
  }
   public int getOuterLength() {
	return outerLength;
}
public int getOuterWidth() {
	return outerWidth;
}
public int getOuterHeight() {
	return outerHeight;
}
public double getWeight() {
	return weight;
}
public void setOuterLength(int outerLength) {
	this.outerLength = outerLength;
}
public void setOuterWidth(int outerWidth) {
	this.outerWidth = outerWidth;
}
public void setOuterHeight(int outerHeight) {
	this.outerHeight = outerHeight;
}
public void setWeight(double weight) {
	this.weight = weight;
}

public double getPhraseWithstandVoltage() {
	return phraseWithstandVoltage;
}

public void setPhraseWithstandVoltage(double poleWithstandVoltage) {
	this.phraseWithstandVoltage = poleWithstandVoltage;
}

public double getGroundWithstandVoltage() {
	return groundWithstandVoltage;
}

public void setGroundWithstandVoltage(double groundWithstandVoltage) {
	this.groundWithstandVoltage = groundWithstandVoltage;
}

public int getContactUpdownDistance() {
	return contactUpdownDistance;
}

public void setContactUpdownDistance(int contactUpdownDistance) {
	this.contactUpdownDistance = contactUpdownDistance;
}

public int getContactGroundDistance() {
	return contactGroundDistance;
}

public void setContactGroundDistance(int contactGroundDistance) {
	this.contactGroundDistance = contactGroundDistance;
}

public int getContactarmLength() {
	return contactarmLength;
}

public void setContactarmLength(int contactarmLength) {
	this.contactarmLength = contactarmLength;
}

public double getTurnonSafeVoltage() {
	return turnonSafeVoltage;
}
public double getTurnoffSafeVoltage() {
	return turnoffSafeVoltage;
}
public double getStorageVoltage() {
	return storageVoltage;
}
public boolean getLock() {
	return lock;
}
public void setTurnonSafeVoltage(double turnonSafeVoltage) {
	this.turnonSafeVoltage = turnonSafeVoltage;
}
public void setTurnoffSafeVoltage(double turnoffSafeVoltage) {
	this.turnoffSafeVoltage = turnoffSafeVoltage;
}
public void setStorageVoltage(double storageVoltage) {
	this.storageVoltage = storageVoltage;
}
public void setLock(boolean lock) {
	this.lock = lock;
}
public boolean getHighland() {
	return highland;
}
public void setHighland(boolean highland) {
	this.highland = highland;
}
public boolean getFunctioncar() {
	return functioncar;
}
public void setFunctioncar(boolean functioncar) {
	this.functioncar = functioncar;
}
public short getPollChoice() {
	return pollChoice;
}
public void setPollChoice(short pollChoice) {
	this.pollChoice = pollChoice;
}
public String toString( ){
    return "className=Breaker"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",barcode="+getBarcode( )+
      ",ratedValtage="+getRatedVoltage( )+
      ",withstandVoltage="+getWithstandVoltage( )+
      ",ratedCurrent="+getRatedCurrent( )+
      ",impulseWithstandVoltage="+getImpulseWithstandVoltage( )+
      ",ratedFrequency="+getRatedFrequency( )+
      ",ratedBreakingwithstandcurrent="+getRatedBreakingwithstandcurrent( )+
      ",ratedMakingcurrent="+getRatedMakingcurrent( )+
      ",openingMintime="+getOpeningMintime( )+
      ",openingMaxtime="+getOpeningMaxtime( )+
      ",closingMintime="+getClosingMintime( )+
      ",closingMaxtime="+getClosingMaxtime( )+
      ",ratedPeakwithstandCurrent="+getRatedPeakwithstandCurrent( )+
      ",ratedShortcuttime="+getRatedShortcuttime( )+
      ",ratedWithstandCurrent="+getRatedWithstandCurrent( )+
      ",poleDistance="+getPhraseDistance( )+
      ",OuterLength="+getOuterLength()+
      ",OuterWidth="+getOuterWidth()+
      ",OuterHeight="+getOuterHeight()+
      ",Weight="+getWeight();
 }
}
