package com.proiot.process.controller;

import java.util.Calendar;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.Result;
@Controller
@RequestMapping(value = "/process")
public class StationMonitorController extends BaseController {
	  @Autowired
	  ProductlineWorkstationServiceImpl productlineWorkstationService;
	  @RequestMapping(value = "/getWorkingTime.ad")
	   @ResponseBody
	  public String getWorkingTime(HttpServletRequest request) {
		  
		  String macs=request.getParameter("macaddr");
		  if(StringUtils.isBlank(macs)) {
			  Result result=new Result(Result.Failed);
			  return com.alibaba.fastjson.JSON.toJSONString(result);  
		  }
		  int macaddr= Integer.valueOf(macs).intValue();
		  ProductlineWorkstation wk= productlineWorkstationService.getbyMacAddr(macaddr);
		  Result result =new Result(Result.Success);
		  if(wk==null) {
			  result.setSimpleObject("");
			  return com.alibaba.fastjson.JSON.toJSONString(result); 
		  }
		  if(wk.getEnterDatetime()==null) {
			  result.setSimpleObject("");
			  return com.alibaba.fastjson.JSON.toJSONString(result); 
		  }
		  java.util.Date fromTime=wk.getEnterDatetime();
		  java.util.Date now=new java.util.Date();
		  long diff=now.getTime()-fromTime.getTime();
		  long minutes=diff/(1000*60);
		  long hours=0;
		  if(minutes>60) {
			  //System.out.println("cal hours");
			  hours=diff/(60*1000*60);
			  //minutes=diff-hours*1000*60*60%(60*1000*60);
			  minutes=(diff-hours*60*60*1000)/(1000*60);
		  }
		  long seconds= (diff%(1000*60))/1000;
		  
		  String s=hours+":"+minutes+":"+seconds;
		  
		  result.setSimpleObject(s);
		  return com.alibaba.fastjson.JSON.toJSONString(result);  
      }
}
