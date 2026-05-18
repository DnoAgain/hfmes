package com.proiot.mes.util;

public class BomItem {
    public String wo;
    public String materialNo;
    public String materialDesc;
    public float requiredQty;
    public short keyed;
    public short controlled;
    public String processCode;
    public String productSn;
    public String bomUnit;
	public String getWo() {
		return wo;
	}
	public String getMaterialNo() {
		return materialNo;
	}
	public String getMaterialDesc() {
		return materialDesc;
	}
	public float getRequiredQty() {
		return requiredQty;
	}
	public short getKeyed() {
		return keyed;
	}
	public short getControlled() {
		return controlled;
	}
	public String getProcessCode() {
		return processCode;
	}
	public String getProductSn() {
		return productSn;
	}
	public void setWo(String wo) {
		this.wo = wo;
	}
	public void setMaterialNo(String materialNo) {
		this.materialNo = materialNo;
	}
	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}
	public void setRequiredQty(float requiredQty) {
		this.requiredQty = requiredQty;
	}
	public void setKeyed(short keyed) {
		this.keyed = keyed;
	}
	public void setControlled(short controlled) {
		this.controlled = controlled;
	}
	public void setProcessCode(String processCode) {
		this.processCode = processCode;
	}
	public void setProductSn(String productSn) {
		this.productSn = productSn;
	}
	public String getBomUnit() {
		return bomUnit;
	}
	public void setBomUnit(String bomUnit) {
		this.bomUnit = bomUnit;
	}
    
}
