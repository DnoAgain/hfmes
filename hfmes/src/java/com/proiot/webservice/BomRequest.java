package com.proiot.webservice;

public class BomRequest {
	
	
			
	 String  site;
	 String resource;
	 String requeststartDate;
	 String requestendDate;
	 String wbs;
	 ShopOrder shopOrderList[];
	public String getSite() {
		return site;
	}
	public void setSite(String site) {
		this.site = site;
	}
	public String getResource() {
		return resource;
	}
	public void setResource(String resource) {
		this.resource = resource;
	}
	
	public String getRequestendDate() {
		return requestendDate;
	}
	public void setRequestendDate(String requestendDate) {
		this.requestendDate = requestendDate;
	}
	public String getWbs() {
		return wbs;
	}
	public void setWbs(String wbs) {
		this.wbs = wbs;
	}
	public String getRequeststartDate() {
		return requeststartDate;
	}
	public void setRequeststartDate(String requeststartDate) {
		this.requeststartDate = requeststartDate;
	}
	public ShopOrder[] getShopOrderList() {
		return shopOrderList;
	}
	public void setShopOrderList(ShopOrder[] shopOrderList) {
		this.shopOrderList = shopOrderList;
	}
		

		
}
