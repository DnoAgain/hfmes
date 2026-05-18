package com.proiot.mes.util;

public class AssembleBom {
    String sn;
    String materialNo;
    String barcode;
    int requiredQty=0;
    String seqCode;
    String stationCode;
    String wbs;
    String installTime;
	public String getSn() {
		return sn;
	}
	public String getMaterialNo() {
		return materialNo;
	}
	public String getBarcode() {
		return barcode;
	}
	public int getRequiredQty() {
		return requiredQty;
	}
	public String getSeqCode() {
		return seqCode;
	}
	public void setSn(String sn) {
		this.sn = sn;
	}
	public void setMaterialNo(String materialNo) {
		this.materialNo = materialNo;
	}
	public void setBarcode(String barcode) {
		this.barcode = barcode;
	}
	public void setRequiredQty(int requiredQty) {
		this.requiredQty = requiredQty;
	}
	public void setSeqCode(String seqCode) {
		this.seqCode = seqCode;
	}
	public String getStationCode() {
		return stationCode;
	}
	public void setStationCode(String stationCode) {
		this.stationCode = stationCode;
	}
	public String getWbs() {
		return wbs;
	}
	public String getInstallTime() {
		return installTime;
	}
	public void setInstallTime(String installTime) {
		this.installTime = installTime;
	}
	public void setWbs(String wbs) {
		this.wbs = wbs;
	}
}
