package com.proiot.bas.domain;

import java.util.ArrayList;

public class WorkFlowNode {
	public  static final int RootNode=1;
	public  static final int SequenceNode=2;
	public static final int WorkStation =3;
	private int id;
	
	private String name;
	private String nameEn;
	private int nodeType; /***:1-root 根节点,2-sequence工序,3-workstation 工作站**/
	
	private String code;
	private boolean checked;
	private ArrayList children;
	private boolean open=false;
	private String parentCode; 
	
	public String getParentCode() {
		return parentCode;
	}
	public void setParentCode(String parentCode) {
		this.parentCode = parentCode;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public int getNodeType() {
		return nodeType;
	}
	public String getCode() {
		return code;
	}
	public ArrayList getChildren() {
		return children;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setNodeType(int nodeType) {
		this.nodeType = nodeType;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public void setChildren(ArrayList children) {
		this.children = children;
	}
	public boolean isChecked() {
		return checked;
	}
	public void setChecked(boolean checked) {
		this.checked = checked;
	}
	public boolean isOpen() {
		return open;
	}
	public void setOpen(boolean open) {
		this.open = open;
	}
	public String getNameEn() {
		return nameEn;
	}
	public void setNameEn(String nameEn) {
		this.nameEn = nameEn;
	}
	
	
	

}
