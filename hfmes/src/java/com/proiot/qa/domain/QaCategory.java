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

import com.alibaba.fastjson.annotation.JSONField;
import com.proiot.frame.domain.BaseObject;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;
@Entity
@Table(name = "qa_category")
public class QaCategory  extends BaseObject<QaCategory>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="qa_category_ID_SEQ")
  @SequenceGenerator(name="qa_category_ID_SEQ",sequenceName="qa_category_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;

  @Column(name="code")
  private String code;
  @Column(name="product_code")
  private String productCode;
  @Column(name="seq")
  private int seq;
  @Column(name="seq_code")
  private String seqCode;
  @Column(name="audited")
  private boolean audited;
  @Column(name="approved")
  private boolean approved;
  @Column(name="approver")
  private String approver;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="passed")
  private int passed;
  
  
  @Column(name="checker")
  private String  checker;
  
  @Column(name="checker_staffno")
  private String  checkerStaffno;
  
  @Column(name="approver_staffno")
  private String  approverStaffno;
  
  
  @Column(name="check_time")
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date  checkTime;
  
  @Column(name="approve_time")
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date approveTime;
  
  @Column(name="autoinput")
  private int autoinput;
  
  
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
  public void setAudited(boolean audited){
     this.audited=audited;
  }
  public boolean  getAudited( ){
     return audited;
  }
  public void setApproved(boolean approved){
     this.approved=approved;
  }
  public boolean  getApproved( ){
     return approved;
  }
  public void setApprover(String approver){
     this.approver=approver;
  }
  public String  getApprover( ){
     return approver;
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
   public int getPassed() {
	return passed;
}
public void setPassed(int passed) {
	this.passed = passed;
}
public String getChecker() {
	return checker;
}
public void setChecker(String checker) {
	this.checker = checker;
}
public String getCheckerStaffno() {
	return checkerStaffno;
}
public void setCheckerStaffno(String checkerStaffno) {
	this.checkerStaffno = checkerStaffno;
}
public String getApproverStaffno() {
	return approverStaffno;
}
public void setApproverStaffno(String approverStaffno) {
	this.approverStaffno = approverStaffno;
}

public Date getCheckTime() {
	return checkTime;
}
public void setCheckTime(Date checkTime) {
	this.checkTime = checkTime;
}
public Date getApproveTime() {
	return approveTime;
}
public void setApproveTime(Date approveTime) {
	this.approveTime = approveTime;
}
public int getAutoinput() {
	return autoinput;
}
public void setAutoinput(int autoinput) {
	this.autoinput = autoinput;
}
public String toString( ){
    return "className=QaCategory"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",productCode="+getProductCode( )+
      ",seq="+getSeq( )+
      ",seqCode="+getSeqCode( )+
      ",audited="+getAudited( )+
      ",approved="+getApproved( )+
      ",approver="+getApprover( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( ) ;
 }
}