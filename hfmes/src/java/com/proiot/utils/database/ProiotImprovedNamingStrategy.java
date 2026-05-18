package com.proiot.utils.database;

import org.hibernate.cfg.ImprovedNamingStrategy;

public class ProiotImprovedNamingStrategy extends ImprovedNamingStrategy{
	/***将class 映射成数据库 table ***/
	public String classToTableName(String className){
		System.out.println("ProiotImprovedNamingStrategy className="+className);
		if(className.equalsIgnoreCase("product")){
			return "breaker";
		}else {
			return super.classToTableName(className);
		}
	}
}
