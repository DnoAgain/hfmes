package com.proiot.qa.domain;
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
@Table(name = "qa_template_item")
public class QaTemplateItem  extends BaseObject<QaTemplateItem>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="qa_template_item_ID_SEQ")
  @SequenceGenerator(name="qa_template_item_ID_SEQ",sequenceName="qa_template_item_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="product_code")
  private String productCode;
  @Column(name="category_code")
  private String categoryCode;
  @Column(name="category_id")
  private int categoryId;
  @Column(name="seq")
  private int seq;
  @Column(name="seq_code")
  private String seqCode;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="input_type")
  private int  inputType;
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
  public void setProductCode(String productCode){
     this.productCode=productCode;
  }
  public String  getProductCode( ){
     return productCode;
  }
  public void setCategoryCode(String categoryCode){
     this.categoryCode=categoryCode;
  }
  public String  getCategoryCode( ){
     return categoryCode;
  }
  public void setSeq(int seq){
     this.seq=seq;
  }
  public int  getSeq( ){
     return seq;
  }
  public void setSeqCode(String seqCode){
     this.seqCode=seqCode;
  }
  public String  getSeqCode( ){
     return seqCode;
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
   public int getCategoryId() {
	return categoryId;
}
public void setCategoryId(int categoryId) {
	this.categoryId = categoryId;
}

public int getInputType() {
	return inputType;
}
public void setInputType(int inputype) {
	this.inputType = inputype;
}
public String toString( ){
    return "className=QaTemplateItem"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",productCode="+getProductCode( )+
      ",categoryCode="+getCategoryCode( )+
      ",seq="+getSeq( )+
      ",seqCode="+getSeqCode( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( ) ;
 }
}