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
@Table(name = "product_plan_detailseqflow")
public class ProductPlanDetailseqflow  extends BaseObject<ProductPlanDetailseqflow>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="product_plan_detailseqflow_ID_SEQ")
  @SequenceGenerator(name="product_plan_detailseqflow_ID_SEQ",sequenceName="product_plan_detailseqflow_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="seq_code")
  private String seqCode;
  @Column(name="seq_index")
  private int seqIndex;
  @Column(name="product_code")
  private String productCode;
  @Column(name="workstation_code")
  private String workstationCode;
  @Column(name="node_type")
  private int nodeType;
  @Column(name="plandetail_id")
  private int plandetailId;
  public void setId(int id){
     this.id=id;
  }
  public int  getId( ){
     return id;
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
  public void setSeqCode(String seqCode){
     this.seqCode=seqCode;
  }
  public String  getSeqCode( ){
     return seqCode;
  }
  public void setSeqIndex(int seqIndex){
     this.seqIndex=seqIndex;
  }
  public int  getSeqIndex( ){
     return seqIndex;
  }
  public void setProductCode(String productCode){
     this.productCode=productCode;
  }
  public String  getProductCode( ){
     return productCode;
  }
  public void setWorkstationCode(String workstationCode){
     this.workstationCode=workstationCode;
  }
  public String  getWorkstationCode( ){
     return workstationCode;
  }
  public void setNodeType(int nodeType){
     this.nodeType=nodeType;
  }
  public int  getNodeType( ){
     return nodeType;
  }
  public void setPlandetailId(int plandetailId){
     this.plandetailId=plandetailId;
  }
  public int  getPlandetailId( ){
     return plandetailId;
  }
   public String toString( ){
    return "className=ProductPlanDetailseqflow"+
      ",id="+getId( )+
      ",nameCn="+getNameCn( )+
      ",nameEn="+getNameEn( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",version="+getVersion( )+
      ",seqCode="+getSeqCode( )+
      ",seqIndex="+getSeqIndex( )+
      ",productCode="+getProductCode( )+
      ",workstationCode="+getWorkstationCode( )+
      ",nodeType="+getNodeType( )+
      ",plandetailId="+getPlandetailId( ) ;
 }
}