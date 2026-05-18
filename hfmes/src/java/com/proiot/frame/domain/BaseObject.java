package com.proiot.frame.domain;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;

import org.springframework.format.annotation.DateTimeFormat;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;


@MappedSuperclass
public abstract  class BaseObject<T>   implements Serializable {
  /**
	 * 
	 */

  private int version;
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")
  private Date createDatetime;
  @JSONField(format = "yyyy-MM-dd HH:mm:ss")

  private Date updateDatetime;
  private String createBy;
  private String updateBy;

  
  @PrePersist
	public void prePersist(){
		/***做一些存储前的操作**/
	}
  
public int getVersion() {
	return version;
}

public void setVersion(int version) {
	this.version = version;
}
public void increaseVersion(){
	this.version = version+1;
}

public String getCreateBy() {
	return createBy;
}

public void setCreateBy(String createBy) {
	this.createBy = createBy;
}

public String getUpdateBy() {
	return updateBy;
}

public void setUpdateBy(String updateBy) {
	this.updateBy = updateBy;
}

public Date getCreateDatetime() {
	return createDatetime;
}

public void setCreateDatetime(Date createDatetime) {
	this.createDatetime = createDatetime;
}

public Date getUpdateDatetime() {
	return updateDatetime;
}/*
@DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") 
@JsonFormat(pattern="yyyy-MM-dd HH:mm",timezone = "GMT+8")*/
/***已经统一在Objectmapper中****/
public void setUpdateDatetime(Date updateDatetime) {
	this.updateDatetime = updateDatetime;
}
public  abstract String toString();

  
}
