package com.proiot.qc.domain;

import java.util.ArrayList;

public class QcProductInfo {
      String productId;
      String productType;
      String wlocation;
      public String getWlocation() {
		return wlocation;
	}
	public void setWlocation(String wlocation) {
		this.wlocation = wlocation;
	}
	ArrayList<ParaItem> list=null;
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getProductType() {
		return productType;
	}
	public void setProductType(String productType) {
		this.productType = productType;
	}
	public ArrayList<ParaItem> getList() {
		return list;
	}
	public void setList(ArrayList<ParaItem> list) {
		this.list = list;
	}
}
