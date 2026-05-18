package com.proiot.utils.spring;

import java.util.ResourceBundle;
import java.util.Locale;

public class MessageResouceManager {
  private ResourceBundle re;
  private MessageResouceManager mgr;
  
  public MessageResouceManager getInstance(Locale locale){
	 if(mgr==null){
		 return  (new MessageResouceManager());
		   
	 }else{
		 return mgr;
	 }
		 
  }
  public MessageResouceManager(){
	  
  }
  
  
  
}
