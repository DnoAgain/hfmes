package com.proiot.mes.megure;

import com.alibaba.fastjson.annotation.JSONField;

public class WbsRequest {
	 @JSONField(name="F_Contractino")
     String contractino;
	 public String getContractino() {
		return contractino;
	}
	public void setContractino(String contractino) {
		this.contractino = contractino;
	}
	public String getCabinettype() {
		return cabinettype;
	}
	public void setCabinettype(String cabinettype) {
		this.cabinettype = cabinettype;
	}
	public String getProname() {
		return proname;
	}
	public void setProname(String proname) {
		this.proname = proname;
	}
	@JSONField(name="F_Cabinettype")
     String cabinettype;
	 @JSONField(name="F_Proname")
     String proname;
}
