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

public class QcEipItemDetail {
 
  
  
  private String recordId;
  
  private String recordName;
  
  private String recordValue;
  
  
  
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
  
public String getRecordId() {
	return recordId;
}
public void setRecordId(String recordId) {
	this.recordId = recordId;
}
public String toString( ){
    return "className=QcRecordItem"+
      ",recordName="+getRecordName( )+
      ",recordValue="+getRecordValue( ) ;
 }
}