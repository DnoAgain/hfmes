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
@Table(name = "product_plan_router")
public class ProductPlanRouter  extends BaseObject<ProductPlanRouter>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_plan_router_ID_SEQ")
  @SequenceGenerator(name="product_plan_router_ID_SEQ",sequenceName="product_plan_router_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="qty")
  private int qty;
  @Column(name="wbs")
  private String wbs;
  @Column(name="router_no")
  private String routerNo;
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
  @Column(name="rated_voltage")
  private double ratedVoltage;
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
  @Column(name="actual_start_datetime")
  private Date actualStartDatetime;
  @Column(name="actual_end_datetime")
  private Date actualEndDatetime;
  @Column(name="plan_start_datetime")
  private Date planStartDatetime;
  @Column(name="plan_end_datetime")
  private Date planEndDatetime;
  @Column(name="status")
  private int status;
  @Column(name="wo")
  private String wo;
  @Column(name="mo")
  private String mo;
  @Column(name="sort_no")
  private int sortNo;
  @Column(name="category")
  private String category;
  @Column(name="gasbox_num")
  private int gasboxNum;
  @Column(name="combine_type")
  private String combineType;
  @Column(name="product_code")
  private String productCode;
  @Column(name="switch_gear_sns")
  private String switchGearSns;
  @Column(name="solution_code")
  private String solutionCode;
  @Column(name="serial_code")
  private String serialCode;
  @Column(name="qc_passed")
  private int qcPassed;
  @Column(name="qc_times")
  private int qcTimes;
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
  public void setRouterNo(String routerNo){
     this.routerNo=routerNo;
  }
  public String  getRouterNo( ){
     return routerNo;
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
  public void setRatedVoltage(double ratedVoltage){
     this.ratedVoltage=ratedVoltage;
  }
  public double  getRatedVoltage( ){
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
  public void setActualStartDatetime(Date actualStartDatetime){
     this.actualStartDatetime=actualStartDatetime;
  }
  public Date  getActualStartDatetime( ){
     return actualStartDatetime;
  }
  public void setActualEndDatetime(Date actualEndDatetime){
     this.actualEndDatetime=actualEndDatetime;
  }
  public Date  getActualEndDatetime( ){
     return actualEndDatetime;
  }
  public void setPlanStartDatetime(Date planStartDatetime){
     this.planStartDatetime=planStartDatetime;
  }
  public Date  getPlanStartDatetime( ){
     return planStartDatetime;
  }
  public void setPlanEndDatetime(Date planEndDatetime){
     this.planEndDatetime=planEndDatetime;
  }
  public Date  getPlanEndDatetime( ){
     return planEndDatetime;
  }
  public void setStatus(int status){
     this.status=status;
  }
  public int  getStatus( ){
     return status;
  }
  public void setWo(String wo){
     this.wo=wo;
  }
  public String  getWo( ){
     return wo;
  }
  public void setMo(String mo){
     this.mo=mo;
  }
  public String  getMo( ){
     return mo;
  }
  public void setSortNo(int sortNo){
     this.sortNo=sortNo;
  }
  public int  getSortNo( ){
     return sortNo;
  }
  public void setCategory(String category){
     this.category=category;
  }
  public String  getCategory( ){
     return category;
  }
  public void setGasboxNum(int gasboxNum){
     this.gasboxNum=gasboxNum;
  }
  public int  getGasboxNum( ){
     return gasboxNum;
  }
  public void setCombineType(String combineType){
     this.combineType=combineType;
  }
  public String  getCombineType( ){
     return combineType;
  }
  public void setProductCode(String productCode){
     this.productCode=productCode;
  }
  public String  getProductCode( ){
     return productCode;
  }
  public void setSwitchGearSns(String switchGearSns){
     this.switchGearSns=switchGearSns;
  }
  public String  getSwitchGearSns( ){
     return switchGearSns;
  }
  public void setSolutionCode(String solutionCode){
     this.solutionCode=solutionCode;
  }
  public String  getSolutionCode( ){
     return solutionCode;
  }
  public void setSerialCode(String serialCode){
     this.serialCode=serialCode;
  }
  public String  getSerialCode( ){
     return serialCode;
  }
  public void setQcPassed(int qcPassed){
     this.qcPassed=qcPassed;
  }
  public int  getQcPassed( ){
     return qcPassed;
  }
  public void setQcTimes(int qcTimes){
     this.qcTimes=qcTimes;
  }
  public int  getQcTimes( ){
     return qcTimes;
  }
   public String toString( ){
    return "className=ProductPlanRouter"+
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
      ",routerNo="+getRouterNo( )+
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
      ",seq="+getSeq( )+
      ",actualStartDatetime="+getActualStartDatetime( )+
      ",actualEndDatetime="+getActualEndDatetime( )+
      ",planStartDatetime="+getPlanStartDatetime( )+
      ",planEndDatetime="+getPlanEndDatetime( )+
      ",status="+getStatus( )+
      ",wo="+getWo( )+
      ",mo="+getMo( )+
      ",sortNo="+getSortNo( )+
      ",category="+getCategory( )+
      ",gasboxNum="+getGasboxNum( )+
      ",combineType="+getCombineType( )+
      ",productCode="+getProductCode( )+
      ",switchGearSns="+getSwitchGearSns( )+
      ",solutionCode="+getSolutionCode( )+
      ",serialCode="+getSerialCode( )+
      ",qcPassed="+getQcPassed( )+
      ",qcTimes="+getQcTimes( ) ;
 }
}