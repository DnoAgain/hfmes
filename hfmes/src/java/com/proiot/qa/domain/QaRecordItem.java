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
@Table(name = "qa_record_item")
public class QaRecordItem  extends BaseObject<QaRecordItem>{
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="qa_record_item_ID_SEQ")
  @SequenceGenerator(name="qa_record_item_ID_SEQ",sequenceName="qa_record_item_id_seq",allocationSize=1)
  @Column(name="id")
  private int id;
  
  @Column(name="qa_category_id")
  private int qaCategoryId;
  @Column(name="code")
  private String code;
  @Column(name="category_code")
  private String categoryCode;
  @Column(name="seq")
  private int seq;
  @Column(name="seq_code")
  private String seqCode;
  @Column(name="name_en")
  private String nameEn;
  @Column(name="name_cn")
  private String nameCn;
  @Column(name="record_id")
  private String recordId;
  @Column(name="record_name")
  private String recordName;
  @Column(name="record_value")
  private String recordValue;
  @Column(name="qcpassed")
  private int qcpassed;
  @Column(name="approver")
  private String approver;
  @Column(name="approve_time")
  private Date approveTime;
  @Column(name="checker")
  private String  checker;
  @Column(name="check_time")
  private Date checkTime;
  
  @Column(name="checker_staffno")
  private String  checkerStaffno;
  
  @Column(name="approver_staffno")
  private String  approverStaffno;
  
  @Column(name="textvalue")
  private String  textvalue;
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
  public void setRecordId(String recordId){
     this.recordId=recordId;
  }
  public String  getRecordId( ){
     return recordId;
  }
  public void setRecordName(String recordName){
     this.recordName=recordName;
  }
  public String  getRecordName( ){
     return recordName;
  }
  public void setRecordValue(String recordValue){
     this.recordValue=recordValue;
  }
  public String  getRecordValue( ){
     return recordValue;
  }
  public void setQcpassed(int qcpassed){
     this.qcpassed=qcpassed;
  }
  public int  getQcpassed( ){
     return qcpassed;
  }
  public void setApprover(String approver){
     this.approver=approver;
  }
  public String  getApprover( ){
     return approver;
  }
  public void setApproveTime(Date approveDatetime){
     this.approveTime=approveDatetime;
  }
  public Date  getApproveTime( ){
     return approveTime;
  }
   public int getQaCategoryId() {
	return qaCategoryId;
}
public void setQaCategoryId(int qaCategoryId) {
	this.qaCategoryId = qaCategoryId;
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

public String getTextvalue() {
	return textvalue;
}
public void setTextvalue(String textvalue) {
	this.textvalue = textvalue;
}

public int getInputType() {
	return inputType;
}
public void setInputType(int inputType) {
	this.inputType = inputType;
}
public Date getCheckTime() {
	return checkTime;
}
public void setCheckTime(Date checkTime) {
	this.checkTime = checkTime;
}
public String toString( ){
    return "className=QaRecordItem"+
      ",id="+getId( )+
      ",code="+getCode( )+
      ",categoryCode="+getCategoryCode( )+
      ",seq="+getSeq( )+
      ",seqCode="+getSeqCode( )+
      ",nameEn="+getNameEn( )+
      ",nameCn="+getNameCn( )+
      ",version="+getVersion( )+
      ",createDatetime="+getCreateDatetime( )+
      ",updateDatetime="+getUpdateDatetime( )+
      ",createBy="+getCreateBy( )+
      ",updateBy="+getUpdateBy( )+
      ",recordId="+getRecordId( )+
      ",recordName="+getRecordName( )+
      ",recordValue="+getRecordValue( )+
      ",qcpassed="+getQcpassed( )+
      ",approveBy="+getApprover( )+
      ",approveDatetime="+getApproveTime( ) ;
 }
}