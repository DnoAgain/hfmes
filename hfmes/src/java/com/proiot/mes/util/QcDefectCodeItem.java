package com.proiot.mes.util;

public class QcDefectCodeItem {
    private String classCode;
    private String className;
    
    private String subClassCode;
    private String subClassName;
    private String defectCode;
    private String defectName;
    private int deletemask=0;
    private int enablemask=1;
	public String getClassCode() {
		return classCode;
	}
	public void setClassCode(String classCode) {
		this.classCode = classCode;
	}
	public String getClassName() {
		return className;
	}
	public void setClassName(String className) {
		this.className = className;
	}
	public String getDefectCode() {
		return defectCode;
	}
	public void setDefectCode(String defectCode) {
		this.defectCode = defectCode;
	}
	public String getDefectName() {
		return defectName;
	}
	public void setDefectName(String defectName) {
		this.defectName = defectName;
	}
	public int getDeletemask() {
		return deletemask;
	}
	public void setDeletemask(int deletemask) {
		this.deletemask = deletemask;
	}
	public int getEnablemask() {
		return enablemask;
	}
	public void setEnablemask(int enablemask) {
		this.enablemask = enablemask;
	}
	public String getSubClassCode() {
		return subClassCode;
	}
	public void setSubClassCode(String subclassCode) {
		this.subClassCode = subclassCode;
	}
	public String getSubClassName() {
		return subClassName;
	}
	public void setSubClassName(String subclassName) {
		this.subClassName = subclassName;
	}
}
