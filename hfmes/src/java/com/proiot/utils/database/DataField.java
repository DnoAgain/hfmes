package com.proiot.utils.database;

public class DataField {

	private String comments;
	private int dataLength;
	private int dataPrecision; /*小数位位数*/
	private int  dataType;
	private String fieldName; /***数据库表中字段名***/
	private boolean nullAble;
	private int scale; 
	private int radix; /*数位进率，10-10进制，2-2进制*/
	private String setterName;/**class的setter property 函数名**/
	private String getterName; /**class的getter property 函数名**/
	
	private String propertyName ;/***专门用在class里的名字***/ 
	
	private String tableName; 

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public String getComments() {
		return comments;
	}

	public int getDataLength() {
		return dataLength;
	}

	public int getDataPrecision() {
		return dataPrecision;
	}

	public int getDataType() {
		return dataType;
	}

	public String getFieldName() {
		return fieldName;
	}

	public String getPropertyName() {
		return propertyName;
	}

	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}

	public int getScale() {
		return scale;
	}

	public boolean isNullAble() {
		return nullAble;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public void setDataLength(int dataLength) {
		this.dataLength = dataLength;
	}

	public void setDataPrecision(int dataPrecision) {
		this.dataPrecision = dataPrecision;
	}

	public void setDataType(int dataType) {
		this.dataType = dataType;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public void setNullAble(boolean nullAble) {
		this.nullAble = nullAble;
	}

	public void setScale(int scale) {
		this.scale = scale;
	}

	public int getRadix() {
		return radix;
	}

	public void setRadix(int radix) {
		this.radix = radix;
	}

	public String getSetterName() {
		return setterName;
	}

	public String getGetterName() {
		return getterName;
	}

	public void setSetterName(String setterName) {
		this.setterName = setterName;
	}

	public void setGetterName(String getterName) {
		this.getterName = getterName;
	}
}