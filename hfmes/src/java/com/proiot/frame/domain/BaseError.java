package com.proiot.frame.domain;

public class BaseError {
  private int code;
  private String description;
  private String fieldName;
  private String codeName;
public int getCode() {
	return code;
}
public void setCode(int code) {
	this.code = code;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public String getFieldName() {
	return fieldName;
}
public void setFieldName(String fieldName) {
	this.fieldName = fieldName;
}
public String getCodeName() {
	return codeName;
}
public void setCodeName(String codeName) {
	this.codeName = codeName;
}
 
}
