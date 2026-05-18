package com.proiot.stats.viewobject;

public class StaffStatsView {
     private String createBy;
     private String breakerPartCode;
     private int completeQty;
	public String getCreateBy() {
		return createBy;
	}
	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}
	public String getBreakerPartCode() {
		return breakerPartCode;
	}
	public void setBreakerPartCode(String breakerPartCode) {
		this.breakerPartCode = breakerPartCode;
	}
	public int getCompleteQty() {
		return completeQty;
	}
	public void setCompleteQty(int completeQty) {
		this.completeQty = completeQty;
	}
}
