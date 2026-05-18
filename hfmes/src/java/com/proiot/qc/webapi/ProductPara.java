package com.proiot.qc.webapi;

public class ProductPara {
     String paraId="";
     String paraName="";
     String paraValue="";
     public ProductPara() {
    	      paraId="";
          paraName="";
          paraValue="";
     }
	public String getParaId() {
		return paraId;
	}
	public void setParaId(String paraId) {
		this.paraId = paraId;
	}
	public String getParaName() {
		return paraName;
	}
	public void setParaName(String paraName) {
		this.paraName = paraName;
	}
	public String getParaValue() {
		return paraValue;
	}
	public void setParaValue(String paraValue) {
		this.paraValue = paraValue;
	}
}
