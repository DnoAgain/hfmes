package com.proiot.mes.util;

public class QcStandardItem {
	private String ID;
	private String ItemCode;
    private String ItemName;
    private String MinValue;
    private String MaxValue;
    private String ValueType;
    private String Unit;
    private String sortCode;
    private String collectMode;
    private String itemId;
    public String getID() {
		return ID;
	}
	public void setID(String iD) {
		ID = iD;
	}
	public String getItemCode() {
		return ItemCode;
	}
	public void setItemCode(String itemCode) {
		ItemCode = itemCode;
	}
	public String getItemName() {
		return ItemName;
	}
	public void setItemName(String itemName) {
		ItemName = itemName;
	}
	public String getMinValue() {
		return MinValue;
	}
	public void setMinValue(String minValue) {
		MinValue = minValue;
	}
	public String getMaxValue() {
		return MaxValue;
	}
	public void setMaxValue(String maxValue) {
		MaxValue = maxValue;
	}
	public String getValueType() {
		return ValueType;
	}
	public void setValueType(String valueType) {
		ValueType = valueType;
	}
	public String getUnit() {
		return Unit;
	}
	public void setUnit(String unit) {
		Unit = unit;
	}
	public String getSortCode() {
		return sortCode;
	}
	public void setSortCode(String sortCode) {
		this.sortCode = sortCode;
	}
	public String getCollectMode() {
		return collectMode;
	}
	public void setCollectMode(String collectMode) {
		this.collectMode = collectMode;
	}
	public String getItemId() {
		return itemId;
	}
	public void setItemId(String itemId) {
		this.itemId = itemId;
	}

}
