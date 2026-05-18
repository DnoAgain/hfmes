package com.proiot.cad.domain;

public class CADFileDesc {
    private String fileName;
    private String url;
    private String remark;
    private int seqindex;
    private String updateDate;
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public int getSeqindex() {
		return seqindex;
	}
	public void setSeqindex(int seqindex) {
		this.seqindex = seqindex;
	}
	public String getUpdateDate() {
		return updateDate;
	}
	public void setUpdateDate(String updateDate) {
		this.updateDate = updateDate;
	}
}
