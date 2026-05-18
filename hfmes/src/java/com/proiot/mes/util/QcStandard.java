package com.proiot.mes.util;

public class QcStandard {
    private String  ID;
    private String GroupCode;
    private String  GroupName;
    private QcStandardItem[] Items;
	public String getID() {
		return ID;
	}
	public void setID(String iD) {
		ID = iD;
	}
	public String getGroupCode() {
		return GroupCode;
	}
	public void setGroupCode(String groupCode) {
		GroupCode = groupCode;
	}
	public String getGroupName() {
		return GroupName;
	}
	public void setGroupName(String groupName) {
		GroupName = groupName;
	}
	public QcStandardItem[] getItems() {
		return Items;
	}
	public void setItems(QcStandardItem[] items) {
		Items = items;
	}
}
