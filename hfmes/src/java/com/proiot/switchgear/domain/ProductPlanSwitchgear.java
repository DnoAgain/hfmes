package com.proiot.switchgear.domain;
import java.io.Serializable;
import java.util.Date;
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
@Table(name = "product_plan_switchgear")
public class ProductPlanSwitchgear  extends BaseObject<ProductPlanSwitchgear>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_plan_switchgear_ID_SEQ")
  @SequenceGenerator(name="product_plan_switchgear_ID_SEQ",sequenceName="product_plan_switchgear_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="product_code")
  private String productCode;
  @Column(name="code")
  private String code;
  @Column(name="serial_code")
  private String serialCode;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="qty")
  private int qty;
  @Column(name="wbs")
  private String wbs;
  @Column(name="switch_no")
  private String switchNo;
  @Column(name="order_no")
  private String orderNo;
  @Column(name="complete_qty")
  private int completeQty;
  @Column(name="working_qty")
  private int workingQty;
  @Column(name="customer_name_cn")
  private String customerNameCn;
  @Column(name="height")
  private int height;
  @Column(name="depth")
  private int depth;
  @Column(name="weight")
  private double weight;
  @Column(name="width")
  private int width;
  @Column(name="serial_type")
  private int serialType;
  @Column(name="category")
  private String category;
  
  @Column(name="gasbox_num")
  private int gasboxNum;
  
  
  @Column(name="combine_type ")
  private String  combineType ;
  
  @Column(name="breakersn ")
  private String  breakersn ;
  
  
  
  @Column(name="rated_voltage")
  
  private float ratedVoltage;
  
  
  @Column(name="rated_current")
  private double ratedCurrent;
  @Column(name="rate_frquency")
  private int rateFrquency;
  @Column(name="rated_shortcircuit_breaking_current")
  private double ratedShortcircuitBreakingCurrent;
  @Column(name="rated_shortcircuit_making_peak_current")
  private double ratedShortcircuitMakingPeakCurrent;
  @Column(name="rated_peak_withstand_peak_current")
  private double ratedPeakWithstandPeakCurrent;
  @Column(name="rated_shorttime_withstand_current")
  private double ratedShorttimeWithstandCurrent;
  @Column(name="rated_short_duration")
  private double ratedShortDuration;
  @Column(name="rated_lightning_impulse_withstand_phase_voltage")
  private double ratedLightningImpulseWithstandPhaseVoltage;
  @Column(name="rated_lightning_impulse_withstand_across_voltage")
  private double ratedLightningImpulseWithstandAcrossVoltage;
  @Column(name="rated_powerfrequency_withstand_phase_voltage")
  private double ratedPowerfrequencyWithstandPhaseVoltage;
  @Column(name="rated_powerfrequency_withstand_across_voltage")
  private double ratedPowerfrequencyWithstandAcrossVoltage;
  @Column(name="rated_powerfrequency_withstand_voltage")
  private double ratedPowerfrequencyWithstandVoltage;
  @Column(name="rated_voltage_auxiliary")
  private String ratedVoltageAuxiliary;
  @Column(name="remark1")
  private String remark1;
  @Column(name="remark2")
  private String remark2;
  @Column(name="seq")
  private int seq;
  @Column(name="sort_no")
  private int sortNo;
  
  @Column(name="plan_start_datetime")
  private Date planStartDatetime;
  
  @Column(name="plan_end_datetime")
  private Date planEndDatetime;
  
  @Column(name="actual_start_datetime")
  @JSONField(format = "yyyy-MM-dd HH:mm")
  private Date actualStartDatetime;
  
  @Column(name="actual_end_datetime")
  @JSONField(format = "yyyy-MM-dd HH:mm")
  private Date actualEndDatetime;
  
  
  
  @Column(name="status")
  private int status;
  
  
  
  
  @Transient
  private String serialTypeName;
 
  @Transient
  private String routeDesc;
  
  
  @Column(name="dqc_mohe_result")
  private int dqcMoheResult=0;
  
  @Column(name="dqc_jixie_result")
  private int dqcJixieResult=0;
  
  @Column(name="dqc_sangongwei_result")
  private int dqcSangongweiResult=0;
  
  @Column(name="dqs_mohe_result")
  private int dqsMoheResult=0;
  
  @Column(name="dqs_jixie_result")
  private int dqsJixieResult=0;
  
  @Column(name="hejian_result")
  private int hejianResult=0;
  
  @Column(name="naiya_result")
  private int naiyaResult=0;
  
  @Column(name="solution_code")
  private String solutionCode;
  
  /**add by clark  20230309 **/
 
  
  @Column(name="dqs_mohe_sum")
  private int dqsMoheSum;
  
  @Column(name="dqs_jixie_sum")
  private int dqsJixieSum;
  
  @Column(name="dqc_mohe_sum")
  private int dqcMoheSum;
  
  @Column(name="dqc_jixie_sum")
  private int dqcJixieSum;
  
  @Column(name="dqc_sangongwei_sum")
  private int dqcSangongweiSum;
  
  @Column(name="hejian_sum")
  private int hejianSum;
  
  @Column(name="naiya_sum")
  private int naiyaSum;
  
  
  public String getSerialTypeName() {
	return serialTypeName;
}
public void setSerialTypeName(String serialTypeName) {
	this.serialTypeName = serialTypeName;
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
  public void setQty(int qty){
     this.qty=qty;
  }
  public int  getQty( ){
     return qty;
  }
  public void setWbs(String wbs){
     this.wbs=wbs;
  }
  public String  getWbs( ){
     return wbs;
  }
  public void setSwitchNo(String switchNo){
     this.switchNo=switchNo;
  }
  public String  getSwitchNo( ){
     return switchNo;
  }
  public void setOrderNo(String orderNo){
     this.orderNo=orderNo;
  }
  public String  getOrderNo( ){
     return orderNo;
  }
  public void setCompleteQty(int completeQty){
     this.completeQty=completeQty;
  }
  public int  getCompleteQty( ){
     return completeQty;
  }
  public void setWorkingQty(int workingQty){
     this.workingQty=workingQty;
  }
  public int  getWorkingQty( ){
     return workingQty;
  }
  public void setCustomerNameCn(String customerNameCn){
     this.customerNameCn=customerNameCn;
  }
  public String  getCustomerNameCn( ){
     return customerNameCn;
  }
  public void setHeight(int height){
     this.height=height;
  }
  public int  getHeight( ){
     return height;
  }
  public void setDepth(int depth){
     this.depth=depth;
  }
  public int  getDepth( ){
     return depth;
  }
  public void setWeight(double weight){
     this.weight=weight;
  }
  public double  getWeight( ){
     return weight;
  }
  public void setWidth(int width){
     this.width=width;
  }
  public int  getWidth( ){
     return width;
  }
  public void setSerialType(int serialType){
     this.serialType=serialType;
  }
  public int  getSerialType( ){
     return serialType;
  }
  public void setRatedVoltage(float ratedVoltage){
     this.ratedVoltage=ratedVoltage;
  }
  public float  getRatedVoltage( ){
     return ratedVoltage;
  }
  public void setRatedCurrent(double ratedCurrent){
     this.ratedCurrent=ratedCurrent;
  }
  public double  getRatedCurrent( ){
     return ratedCurrent;
  }
  public void setRateFrquency(int rateFrquency){
     this.rateFrquency=rateFrquency;
  }
  public int  getRateFrquency( ){
     return rateFrquency;
  }
  public void setRatedShortcircuitBreakingCurrent(double ratedShortcircuitBreakingCurrent){
     this.ratedShortcircuitBreakingCurrent=ratedShortcircuitBreakingCurrent;
  }
  public double  getRatedShortcircuitBreakingCurrent( ){
     return ratedShortcircuitBreakingCurrent;
  }
  public void setRatedShortcircuitMakingPeakCurrent(double ratedShortcircuitMakingPeakCurrent){
     this.ratedShortcircuitMakingPeakCurrent=ratedShortcircuitMakingPeakCurrent;
  }
  public double  getRatedShortcircuitMakingPeakCurrent( ){
     return ratedShortcircuitMakingPeakCurrent;
  }
  public void setRatedPeakWithstandPeakCurrent(double ratedPeakWithstandPeakCurrent){
     this.ratedPeakWithstandPeakCurrent=ratedPeakWithstandPeakCurrent;
  }
  public double  getRatedPeakWithstandPeakCurrent( ){
     return ratedPeakWithstandPeakCurrent;
  }
  public void setRatedShorttimeWithstandCurrent(double ratedShorttimeWithstandCurrent){
     this.ratedShorttimeWithstandCurrent=ratedShorttimeWithstandCurrent;
  }
  public double  getRatedShorttimeWithstandCurrent( ){
     return ratedShorttimeWithstandCurrent;
  }
  public void setRatedShortDuration(double ratedShortDuration){
     this.ratedShortDuration=ratedShortDuration;
  }
  public double  getRatedShortDuration( ){
     return ratedShortDuration;
  }
  public void setRatedLightningImpulseWithstandPhaseVoltage(double ratedLightningImpulseWithstandPhaseVoltage){
     this.ratedLightningImpulseWithstandPhaseVoltage=ratedLightningImpulseWithstandPhaseVoltage;
  }
  public double  getRatedLightningImpulseWithstandPhaseVoltage( ){
     return ratedLightningImpulseWithstandPhaseVoltage;
  }
  public void setRatedLightningImpulseWithstandAcrossVoltage(double ratedLightningImpulseWithstandAcrossVoltage){
     this.ratedLightningImpulseWithstandAcrossVoltage=ratedLightningImpulseWithstandAcrossVoltage;
  }
  public double  getRatedLightningImpulseWithstandAcrossVoltage( ){
     return ratedLightningImpulseWithstandAcrossVoltage;
  }
  public void setRatedPowerfrequencyWithstandPhaseVoltage(double ratedPowerfrequencyWithstandPhaseVoltage){
     this.ratedPowerfrequencyWithstandPhaseVoltage=ratedPowerfrequencyWithstandPhaseVoltage;
  }
  public double  getRatedPowerfrequencyWithstandPhaseVoltage( ){
     return ratedPowerfrequencyWithstandPhaseVoltage;
  }
  public void setRatedPowerfrequencyWithstandAcrossVoltage(double ratedPowerfrequencyWithstandAcrossVoltage){
     this.ratedPowerfrequencyWithstandAcrossVoltage=ratedPowerfrequencyWithstandAcrossVoltage;
  }
  public double  getRatedPowerfrequencyWithstandAcrossVoltage( ){
     return ratedPowerfrequencyWithstandAcrossVoltage;
  }
  public void setRatedPowerfrequencyWithstandVoltage(double ratedPowerfrequencyWithstandVoltage){
     this.ratedPowerfrequencyWithstandVoltage=ratedPowerfrequencyWithstandVoltage;
  }
  public double  getRatedPowerfrequencyWithstandVoltage( ){
     return ratedPowerfrequencyWithstandVoltage;
  }
  public void setRatedVoltageAuxiliary(String ratedVoltageAuxiliary){
     this.ratedVoltageAuxiliary=ratedVoltageAuxiliary;
  }
  public String  getRatedVoltageAuxiliary( ){
     return ratedVoltageAuxiliary;
  }
  public void setRemark1(String remark1){
     this.remark1=remark1;
  }
  public String  getRemark1( ){
     return remark1;
  }
  public void setRemark2(String remark2){
     this.remark2=remark2;
  }
  public String  getRemark2( ){
     return remark2;
  }
  public void setSeq(int seq){
     this.seq=seq;
  }
  public int  getSeq( ){
     return seq;
  }
   public Date getPlanStartDatetime() {
	return planStartDatetime;
}
public Date getPlanEndDatetime() {
	return planEndDatetime;
}
public Date getActualStartDatetime() {
	return actualStartDatetime;
}
public Date getActualEndDatetime() {
	return actualEndDatetime;
}
public int getStatus() {
	return status;
}
public void setPlanStartDatetime(Date planStartDatetime) {
	this.planStartDatetime = planStartDatetime;
}
public void setPlanEndDatetime(Date planEndDatetime) {
	this.planEndDatetime = planEndDatetime;
}
public void setActualStartDatetime(Date actualStartDatetime) {
	this.actualStartDatetime = actualStartDatetime;
}
public void setActualEndDatetime(Date actualEndDatetime) {
	this.actualEndDatetime = actualEndDatetime;
}
public void setStatus(int status) {
	this.status = status;
}
public String getRouteDesc() {
	return routeDesc;
}
public void setRouteDesc(String routeDesc) {
	this.routeDesc = routeDesc;
}
public int getSortNo() {
	return sortNo;
}
public void setSortNo(int sortNo) {
	this.sortNo = sortNo;
}
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public int getGasboxNum() {
	return gasboxNum;
}
public void setGasboxNum(int gasboxNum) {
	this.gasboxNum = gasboxNum;
}
public String getCombineType() {
	return combineType;
}
public void setCombineType(String combineType) {
	this.combineType = combineType;
}
public String getProductCode() {
	return productCode;
}
public void setProductCode(String productCode) {
	this.productCode = productCode;
}
public String getBreakersn() {
	return breakersn;
}
public void setBreakersn(String breakersn) {
	this.breakersn = breakersn;
}
public int getDqcMoheResult() {
	return dqcMoheResult;
}
public void setDqcMoheResult(int dqcMoheResult) {
	this.dqcMoheResult = dqcMoheResult;
}
public int getDqcJixieResult() {
	return dqcJixieResult;
}
public void setDqcJixieResult(int dqcJixieResult) {
	this.dqcJixieResult = dqcJixieResult;
}
public int getDqcSangongweiResult() {
	return dqcSangongweiResult;
}
public void setDqcSangongweiResult(int dqcSangongweiResult) {
	this.dqcSangongweiResult = dqcSangongweiResult;
}
public int getDqsMoheResult() {
	return dqsMoheResult;
}
public void setDqsMoheResult(int dqsMoheResult) {
	this.dqsMoheResult = dqsMoheResult;
}
public int getDqsJixieResult() {
	return dqsJixieResult;
}
public void setDqsJixieResult(int dqsJixieResult) {
	this.dqsJixieResult = dqsJixieResult;
}
public int getHejianResult() {
	return hejianResult;
}
public void setHejianResult(int hejianResult) {
	this.hejianResult = hejianResult;
}
public int getNaiyaResult() {
	return naiyaResult;
}
public void setNaiyaResult(int naiyaResult) {
	this.naiyaResult = naiyaResult;
}
public String getSolutionCode() {
	return solutionCode;
}
public void setSolutionCode(String solutionCode) {
	this.solutionCode = solutionCode;
}
public String getSerialCode() {
	return serialCode;
}
public void setSerialCode(String serialCode) {
	this.serialCode = serialCode;
}
public int getDqsMoheSum() {
	return dqsMoheSum;
}
public void setDqsMoheSum(int dqsMoheSum) {
	this.dqsMoheSum = dqsMoheSum;
}
public int getDqsJixieSum() {
	return dqsJixieSum;
}
public void setDqsJixieSum(int dqsJixieSum) {
	this.dqsJixieSum = dqsJixieSum;
}
public int getDqcMoheSum() {
	return dqcMoheSum;
}
public void setDqcMoheSum(int dqcMoheSum) {
	this.dqcMoheSum = dqcMoheSum;
}
public int getDqcJixieSum() {
	return dqcJixieSum;
}
public void setDqcJixieSum(int dqcJixieSum) {
	this.dqcJixieSum = dqcJixieSum;
}
public int getDqcSangongweiSum() {
	return dqcSangongweiSum;
}
public void setDqcSangongweiSum(int dqcSangongweiSum) {
	this.dqcSangongweiSum = dqcSangongweiSum;
}
public int getHejianSum() {
	return hejianSum;
}
public void setHejianSum(int hejianSum) {
	this.hejianSum = hejianSum;
}
public int getNaiyaSum() {
	return naiyaSum;
}
public void setNaiyaSum(int naiyaSum) {
	this.naiyaSum = naiyaSum;
}
public String toString( ){
    return "className=ProductPlanSwitchgear"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",qty="+getQty( )+
      ",wbs="+getWbs( )+
      ",switchNo="+getSwitchNo( )+
      ",orderNo="+getOrderNo( )+
      ",completeQty="+getCompleteQty( )+
      ",workingQty="+getWorkingQty( )+
      ",customerNameCn="+getCustomerNameCn( )+
      ",height="+getHeight( )+
      ",depth="+getDepth( )+
      ",weight="+getWeight( )+
      ",width="+getWidth( )+
      ",serialType="+getSerialType( )+
      ",ratedVoltage="+getRatedVoltage( )+
      ",ratedCurrent="+getRatedCurrent( )+
      ",rateFrquency="+getRateFrquency( )+
      ",ratedShortcircuitBreakingCurrent="+getRatedShortcircuitBreakingCurrent( )+
      ",ratedShortcircuitMakingPeakCurrent="+getRatedShortcircuitMakingPeakCurrent( )+
      ",ratedPeakWithstandPeakCurrent="+getRatedPeakWithstandPeakCurrent( )+
      ",ratedShorttimeWithstandCurrent="+getRatedShorttimeWithstandCurrent( )+
      ",ratedShortDuration="+getRatedShortDuration( )+
      ",ratedLightningImpulseWithstandPhaseVoltage="+getRatedLightningImpulseWithstandPhaseVoltage( )+
      ",ratedLightningImpulseWithstandAcrossVoltage="+getRatedLightningImpulseWithstandAcrossVoltage( )+
      ",ratedPowerfrequencyWithstandPhaseVoltage="+getRatedPowerfrequencyWithstandPhaseVoltage( )+
      ",ratedPowerfrequencyWithstandAcrossVoltage="+getRatedPowerfrequencyWithstandAcrossVoltage( )+
      ",ratedPowerfrequencyWithstandVoltage="+getRatedPowerfrequencyWithstandVoltage( )+
      ",ratedVoltageAuxiliary="+getRatedVoltageAuxiliary( )+
      ",remark1="+getRemark1( )+
      ",remark2="+getRemark2( )+
      ",seq="+getSeq( ) ;
 }
}