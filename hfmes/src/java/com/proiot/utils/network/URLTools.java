package com.proiot.utils.network;

import javax.servlet.http.HttpServletRequest;

public interface URLTools {
	 /*
	  * example
	  * return http://localhost:8080/emspro
	  * @return the app url ,like http://localhost:8080/emspro/
	  */
	
	public static  String getContextFullURL(HttpServletRequest request){
		String fullurl= request.getRequestURL().toString();/***http://localhost:8080/emspro/security/exportOrganizationCurrentListToPDF.ef*/
		String contextPath= request.getContextPath();/*/emspro**/
		int i= fullurl.indexOf(contextPath);
		String tempstr= fullurl.substring(0, i);
		tempstr= tempstr+contextPath;
		//System.out.println("url tool get contextfull url :"+tempstr );
		return tempstr;
	}
	/*
	  * example
	  * return http://localhost:8080/emspro
	  * @return the mapping url in controller ,like admin/loginCheck.ef in .
	  */
	public static String getSpringUrlMapping(HttpServletRequest request){
		String relPath="";
		String contextPath=request.getContextPath();
		String requestURI=request.getRequestURI();
		int i= requestURI.indexOf(contextPath);
		
		//System.out.println(request.getContextPath()); /*/emspro*/
		//System.out.println(request.getRequestURL());/*http://localhost:8080/emspro/security/exportOrganizationCurrentListToPDF.ef*/
		//System.out.println(request.getRequestURI()); /*/emspro/security/exportOrganizationCurrentListToPDF.ef*/
		
		relPath= requestURI.substring(i+contextPath.length()+1);
		return relPath;
	}
	
	
}
