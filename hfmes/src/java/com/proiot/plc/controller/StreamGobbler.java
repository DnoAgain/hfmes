package com.proiot.plc.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StreamGobbler extends Thread {
	 InputStream is;

	 String type;

	 StreamGobbler(InputStream is, String type) {
	  this.is = is;
	  this.type = type;
	 }

	 public void run() {
	  try {
		  Logger logger ;
		  logger = LoggerFactory.getLogger("controllerLogger");		
	   InputStreamReader isr = new InputStreamReader(is);
	   BufferedReader br = new BufferedReader(isr);
	   String line = null;
	   while ((line = br.readLine()) != null) {
	    if (type.equals("Error"))
	    	logger.debug(line);
	    else
	    	logger.debug(line);
	   }
	  } catch (IOException ioe) {
	   ioe.printStackTrace();
	  }
	 }
	}
