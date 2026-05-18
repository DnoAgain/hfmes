package com.proiot.webservice;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSetter;
@JsonAutoDetect(fieldVisibility= JsonAutoDetect.Visibility.ANY,getterVisibility= JsonAutoDetect.Visibility.NONE)
public class ShopOrder {
   String shoporder;
   String handle;
   String site;
   String wbs;
   String wbsName;
   String item;
   String zitem;
   String zwlmc;
   String zzhlx;
   
   String Specification;
   String zth;
   String zmaterial;
   String zcpdl;
   String sfc;
   String plannedEndDate;
   String plannedStartDate;
   

public String getShoporder() {
	return shoporder;
}

public void setShoporder(String shoporder) {
	this.shoporder = shoporder;
}

public String getHandle() {
	return handle;
}

public void setHandle(String handle) {
	this.handle = handle;
}

public String getSite() {
	return site;
}

public void setSite(String site) {
	this.site = site;
}

public String getWbs() {
	return wbs;
}

public void setWbs(String wbs) {
	this.wbs = wbs;
}
@JsonSetter("wbsName")
public String getWbsName() {
	return wbsName;
}
@JsonSetter("wbsName")
public void setWbsName(String wbsname) {
	this.wbsName = wbsname;
}

public String getItem() {
	return item;
}

public void setItem(String item) {
	this.item = item;
}

public String getZwlmc() {
	return zwlmc;
}

public void setZwlmc(String zwlmc) {
	this.zwlmc = zwlmc;
}
@JsonGetter("Specification")
public String getSpecification() {
	return Specification;
}
@JsonSetter("Specification")
public void setSpecification(String specification) {
	Specification = specification;
}

public String getZth() {
	return zth;
}

public void setZth(String zth) {
	this.zth = zth;
}

public String getZmaterial() {
	return zmaterial;
}

public void setZmaterial(String zmaterial) {
	this.zmaterial = zmaterial;
}

public String getZcpdl() {
	return zcpdl;
}

public void setZcpdl(String zcpdl) {
	this.zcpdl = zcpdl;
}

public String getSfc() {
	return sfc;
}

public void setSfc(String sfc) {
	this.sfc = sfc;
}
@JsonGetter("plannedEndDate")
public String getPlannedEndDate() {
	return plannedEndDate;
}
@JsonSetter("plannedEndDate")
public void setPlannedEndDate(String plannedEndDate) {
	this.plannedEndDate = plannedEndDate;
}
@JsonGetter("plannedStartDate")
public String getPlannedStartDate() {
	return plannedStartDate;
}
@JsonSetter("plannedStartDate")
public void setPlannedStartDate(String plannedStartDate) {
	this.plannedStartDate = plannedStartDate;
}

public String getZitem() {
	return zitem;
}

public void setZitem(String zitem) {
	this.zitem = zitem;
}

public String getZzhlx() {
	return zzhlx;
}

public void setZzhlx(String zzhlx) {
	this.zzhlx = zzhlx;
}
}
