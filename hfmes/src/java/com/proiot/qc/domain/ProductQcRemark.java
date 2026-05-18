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
@Table(name = "product_qc_remark")
public class ProductQcRemark  extends BaseObject<ProductQcRemark>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_qc_remark_ID_SEQ")
  @SequenceGenerator(name="product_qc_remark_ID_SEQ",sequenceName="product_qc_remark_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="wbs")
  private String wbs;
  @Column(name="product_plan_cabinet_id")
  private int productPlanCabinetId;
  @Column(name="plan_id")
  private int planId;
  @Column(name="product_plan_cabinet_output_id")
  private int productPlanCabinetOutputId;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="q01001")
  private String q01001;
  @Column(name="q01002")
  private String q01002;
  @Column(name="q01003")
  private String q01003;
  @Column(name="q01004")
  private String q01004;
  @Column(name="q01005")
  private String q01005;
  @Column(name="q01006")
  private String q01006;
  @Column(name="q01007")
  private String q01007;
  @Column(name="q01008")
  private String q01008;
  @Column(name="q01009")
  private String q01009;
  @Column(name="q01010")
  private String q01010;
  @Column(name="q01011")
  private String q01011;
  @Column(name="q01012")
  private String q01012;
  @Column(name="q01013")
  private String q01013;
  @Column(name="q01014")
  private String q01014;
  @Column(name="q01015")
  private String q01015;
  @Column(name="q01016")
  private String q01016;
  @Column(name="q04001")
  private String q04001;
  @Column(name="q04002")
  private String q04002;
  @Column(name="q04003")
  private String q04003;
  @Column(name="q04004")
  private String q04004;
  @Column(name="q04005")
  private String q04005;
  @Column(name="q04006")
  private String q04006;
  @Column(name="q04007")
  private String q04007;
  @Column(name="q04008")
  private String q04008;
  @Column(name="q03001")
  private String q03001;
  @Column(name="q03002")
  private String q03002;
  @Column(name="q03003")
  private String q03003;
  @Column(name="q03004")
  private String q03004;
  @Column(name="q03005")
  private String q03005;
  @Column(name="q03006")
  private String q03006;
  @Column(name="q03007")
  private String q03007;
  @Column(name="q02001")
  private String q02001;
  @Column(name="q02002")
  private String q02002;
  @Column(name="q02003")
  private String q02003;
  @Column(name="q02004")
  private String q02004;
  @Column(name="q02005")
  private String q02005;
  @Column(name="q02006")
  private String q02006;
  @Column(name="q02007")
  private String q02007;
  @Column(name="q02008")
  private String q02008;
  @Column(name="q02009")
  private String q02009;
  @Column(name="q02010")
  private String q02010;
  @Column(name="q04009")
  private String q04009;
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
  public void setWbs(String wbs){
     this.wbs=wbs;
  }
  public String  getWbs( ){
     return wbs;
  }
  public void setProductPlanCabinetId(int productPlanCabinetId){
     this.productPlanCabinetId=productPlanCabinetId;
  }
  public int  getProductPlanCabinetId( ){
     return productPlanCabinetId;
  }
  public void setPlanId(int planId){
     this.planId=planId;
  }
  public int  getPlanId( ){
     return planId;
  }
  public void setProductPlanCabinetOutputId(int productPlanCabinetOutputId){
     this.productPlanCabinetOutputId=productPlanCabinetOutputId;
  }
  public int  getProductPlanCabinetOutputId( ){
     return productPlanCabinetOutputId;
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
  public void setQ01001(String q01001){
     this.q01001=q01001;
  }
  public String getQ01001( ){
     return q01001;
  }
  public void setQ01002(String q01002){
     this.q01002=q01002;
  }
  public String  getQ01002( ){
     return q01002;
  }
  public void setQ01003(String q01003){
     this.q01003=q01003;
  }
  public String  getQ01003( ){
     return q01003;
  }
  public void setQ01004(String q01004){
     this.q01004=q01004;
  }
  public String  getQ01004( ){
     return q01004;
  }
  public void setQ01005(String q01005){
     this.q01005=q01005;
  }
  public String getQ01005( ){
     return q01005;
  }
  public void setQ01006(String q01006){
     this.q01006=q01006;
  }
  public String  getQ01006( ){
     return q01006;
  }
  public void setQ01007(String q01007){
     this.q01007=q01007;
  }
  public String  getQ01007( ){
     return q01007;
  }
  public void setQ01008(String q01008){
     this.q01008=q01008;
  }
  public String  getQ01008( ){
     return q01008;
  }
  public void setQ01009(String q01009){
     this.q01009=q01009;
  }
  public String  getQ01009( ){
     return q01009;
  }
  public void setQ01010(String q01010){
     this.q01010=q01010;
  }
  public String  getQ01010( ){
     return q01010;
  }
  public void setQ01011(String q01011){
     this.q01011=q01011;
  }
  public String  getQ01011( ){
     return q01011;
  }
  public void setQ01012(String q01012){
     this.q01012=q01012;
  }
  public String  getQ01012( ){
     return q01012;
  }
  public void setQ01013(String q01013){
     this.q01013=q01013;
  }
  public String  getQ01013( ){
     return q01013;
  }
  public void setQ01014(String q01014){
     this.q01014=q01014;
  }
  public String getQ01014( ){
     return q01014;
  }
  public void setQ01015(String q01015){
     this.q01015=q01015;
  }
  public String  getQ01015( ){
     return q01015;
  }
  public void setQ01016(String q01016){
     this.q01016=q01016;
  }
  public String  getQ01016( ){
     return q01016;
  }
  public void setQ04001(String q04001){
     this.q04001=q04001;
  }
  public String  getQ04001( ){
     return q04001;
  }
  public void setQ04002(String q04002){
     this.q04002=q04002;
  }
  public String getQ04002( ){
     return q04002;
  }
  public void setQ04003(String q04003){
     this.q04003=q04003;
  }
  public String  getQ04003( ){
     return q04003;
  }
  public void setQ04004(String q04004){
     this.q04004=q04004;
  }
  public String  getQ04004( ){
     return q04004;
  }
  public void setQ04005(String q04005){
     this.q04005=q04005;
  }
  public String  getQ04005( ){
     return q04005;
  }
  public void setQ04006(String q04006){
     this.q04006=q04006;
  }
  public String  getQ04006( ){
     return q04006;
  }
  public void setQ04007(String q04007){
     this.q04007=q04007;
  }
  public String  getQ04007( ){
     return q04007;
  }
  public void setQ04008(String q04008){
     this.q04008=q04008;
  }
  public String  getQ04008( ){
     return q04008;
  }
  public void setQ03001(String q03001){
     this.q03001=q03001;
  }
  public String  getQ03001( ){
     return q03001;
  }
  public void setQ03002(String q03002){
     this.q03002=q03002;
  }
  public String  getQ03002( ){
     return q03002;
  }
  public void setQ03003(String q03003){
     this.q03003=q03003;
  }
  public String  getQ03003( ){
     return q03003;
  }
  public void setQ03004(String q03004){
     this.q03004=q03004;
  }
  public String  getQ03004( ){
     return q03004;
  }
  public void setQ03005(String q03005){
     this.q03005=q03005;
  }
  public String  getQ03005( ){
     return q03005;
  }
  public void setQ03006(String q03006){
     this.q03006=q03006;
  }
  public String  getQ03006( ){
     return q03006;
  }
  public void setQ03007(String q03007){
     this.q03007=q03007;
  }
  public String  getQ03007( ){
     return q03007;
  }
  public void setQ02001(String q02001){
     this.q02001=q02001;
  }
  public String  getQ02001( ){
     return q02001;
  }
  public void setQ02002(String q02002){
     this.q02002=q02002;
  }
  public String getQ02002( ){
     return q02002;
  }
  public void setQ02003(String q02003){
     this.q02003=q02003;
  }
  public String  getQ02003( ){
     return q02003;
  }
  public void setQ02004(String q02004){
     this.q02004=q02004;
  }
  public String  getQ02004( ){
     return q02004;
  }
  public void setQ02005(String q02005){
     this.q02005=q02005;
  }
  public String  getQ02005( ){
     return q02005;
  }
  public void setQ02006(String q02006){
     this.q02006=q02006;
  }
  public String  getQ02006( ){
     return q02006;
  }
  public void setQ02007(String q02007){
     this.q02007=q02007;
  }
  public String  getQ02007( ){
     return q02007;
  }
  public void setQ02008(String q02008){
     this.q02008=q02008;
  }
  public String  getQ02008( ){
     return q02008;
  }
  public void setQ02009(String q02009){
     this.q02009=q02009;
  }
  public String  getQ02009( ){
     return q02009;
  }
  public void setQ02010(String q02010){
     this.q02010=q02010;
  }
  public String  getQ02010( ){
     return q02010;
  }
  public void setQ04009(String q04009){
     this.q04009=q04009;
  }
  public String  getQ04009( ){
     return q04009;
  }
   public String toString( ){
    return "className=ProductQcRemark"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",wbs="+getWbs( )+
      ",productPlanCabinetId="+getProductPlanCabinetId( )+
      ",planId="+getPlanId( )+
      ",productPlanCabinetOutputId="+getProductPlanCabinetOutputId( )+
      ",createBy="+getCreateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",updateBy="+getUpdateBy( )+
      ",version="+getVersion( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",q01001="+getQ01001( )+
      ",q01002="+getQ01002( )+
      ",q01003="+getQ01003( )+
      ",q01004="+getQ01004( )+
      ",q01005="+getQ01005( )+
      ",q01006="+getQ01006( )+
      ",q01007="+getQ01007( )+
      ",q01008="+getQ01008( )+
      ",q01009="+getQ01009( )+
      ",q01010="+getQ01010( )+
      ",q01011="+getQ01011( )+
      ",q01012="+getQ01012( )+
      ",q01013="+getQ01013( )+
      ",q01014="+getQ01014( )+
      ",q01015="+getQ01015( )+
      ",q01016="+getQ01016( )+
      ",q04001="+getQ04001( )+
      ",q04002="+getQ04002( )+
      ",q04003="+getQ04003( )+
      ",q04004="+getQ04004( )+
      ",q04005="+getQ04005( )+
      ",q04006="+getQ04006( )+
      ",q04007="+getQ04007( )+
      ",q04008="+getQ04008( )+
      ",q03001="+getQ03001( )+
      ",q03002="+getQ03002( )+
      ",q03003="+getQ03003( )+
      ",q03004="+getQ03004( )+
      ",q03005="+getQ03005( )+
      ",q03006="+getQ03006( )+
      ",q03007="+getQ03007( )+
      ",q02001="+getQ02001( )+
      ",q02002="+getQ02002( )+
      ",q02003="+getQ02003( )+
      ",q02004="+getQ02004( )+
      ",q02005="+getQ02005( )+
      ",q02006="+getQ02006( )+
      ",q02007="+getQ02007( )+
      ",q02008="+getQ02008( )+
      ",q02009="+getQ02009( )+
      ",q02010="+getQ02010( )+
      ",q04009="+getQ04009( ) ;
 }
}