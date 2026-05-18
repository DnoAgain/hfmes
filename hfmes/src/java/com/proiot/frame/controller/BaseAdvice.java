package com.proiot.frame.controller;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaseAdvice {
	protected Logger logger ;
	@PostConstruct
	public void setLogger(){
		 logger = LoggerFactory.getLogger("controllerLogger");		 
		 logger.info("BaseAdvice is created:");

	}
}
