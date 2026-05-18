package com.proiot.security.web.test;

import java.util.Locale;

import org.springframework.context.ApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MessageResourceTest {
	
	public static void main(String args[]){
		MessageResourceTest test =new MessageResourceTest();
		test.getErrorMessage();
	}
	private String getErrorMessage(){
		//String[]  config={"i18n/error_message"};
		/*String[]  config={"/WEB-INF/springmvc-servlet.xml"};		
		XmlWebApplicationContext context= new  XmlWebApplicationContext();
		context.setConfigLocation(config);*/
		
		String[]  config={"file:/WEB-INF/springmvc-servlet.xml"};		
				ApplicationContext context= new  ClassPathXmlApplicationContext(config);
				
		MessageSource ms= (MessageSource)(context.getBean("messageSource"));
		String errMsg = ms.getMessage("sys.err", null, Locale.CHINA);
		System.out.println("sessionFilter getErrorMessage:"+errMsg);
		return errMsg;
		
	}
}
