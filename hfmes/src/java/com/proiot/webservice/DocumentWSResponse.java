package com.proiot.webservice;

public class DocumentWSResponse extends SAPResponse{
	String type;
	String keyValue;
	String drawingType;
	ResultList[] resultList;
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getKeyValue() {
		return keyValue;
	}
	public void setKeyValue(String keyValue) {
		this.keyValue = keyValue;
	}
	public String getDrawingType() {
		return drawingType;
	}
	public void setDrawingType(String drawingType) {
		this.drawingType = drawingType;
	}
	public ResultList[] getResultList() {
		return resultList;
	}
	public void setResultList(ResultList[] resultList) {
		this.resultList = resultList;
	} 
}
