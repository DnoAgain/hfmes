package com.proiot.frame.domain;

import java.util.ArrayList;
import java.util.Locale;
import java.util.ResourceBundle;

public class Result {
	public static String Success="success";
	public static String Failed="failed";
	public static String NoDataFound="NoDataFound";
	
	public static String versionChanged="data.version.changed";
	private String resultCode;
	private BaseObject retObject;
	private Object simpleObject;
	
	private ArrayList<BaseError> baseErrors;
	
	
	private String message;
	
	public Result(){
		
	}
	public Result(String resultCode){
		this.resultCode=resultCode;		
		this.message=getLocalMessage(resultCode);
		this.baseErrors= new ArrayList<BaseError>();
	}
	public Result(String resultCode, String message){
		this.resultCode=resultCode;
		this.message=message;
		this.baseErrors= new ArrayList<BaseError>();
	}

	public String getResultCode() {
		return resultCode;
	}

	public void setResultCode(String resultCode) {
		this.resultCode = resultCode;
	}

	public ArrayList<BaseError> getBaseErrors() {
		return baseErrors;
	}

	public void setBaseErrors(ArrayList<BaseError> baseErrors) {
		this.baseErrors = baseErrors;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	public BaseObject getRetObject() {
		return retObject;
	}
	public void setRetObject(BaseObject retObject) {
		this.retObject = retObject;
	}
	public Object getSimpleObject() {
		return simpleObject;
	}
	public void setSimpleObject(Object simpleObject) {
		this.simpleObject = simpleObject;
	}
	public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
	
    

}
