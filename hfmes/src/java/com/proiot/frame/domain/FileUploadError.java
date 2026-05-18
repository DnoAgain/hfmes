package com.proiot.frame.domain;

import java.util.ArrayList;



public class FileUploadError extends BaseError {
	private ArrayList<String> successUploadList;
	private ArrayList<String> failedUploadList;
	private ArrayList<Integer> failedUploadErrors;

	public FileUploadError() {
		successUploadList = new ArrayList<String>();
		failedUploadList = new ArrayList<String>();
		failedUploadErrors = new ArrayList<Integer>();
	}

	public ArrayList getSuccessUploadList() {
		return successUploadList;
	}

	public void setSuccessUploadList(ArrayList successUploadList) {
		this.successUploadList = successUploadList;
	}

	public ArrayList getFailedUploadList() {
		return failedUploadList;
	}

	public void setFailedUploadList(ArrayList failedUploadList) {
		this.failedUploadList = failedUploadList;
	}
	public ArrayList<Integer> getFailedUploadErrors() {
		return failedUploadErrors;
	}

	public void setFailedUploadErrors(ArrayList<Integer> failedUploadErrors) {
		this.failedUploadErrors = failedUploadErrors;
	}

	public void addUploadOKFile(String fileName){
		successUploadList.add(fileName);
		
	}
   public void addUploadFailedFile(String fileName){
	failedUploadList.add(fileName);
		
	}
   public void addUploadFailedErr(int errCode){
	   failedUploadErrors.add(new Integer(errCode));
   }
	
	

}
