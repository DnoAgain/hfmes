package com.proiot.process.controller;

import java.text.SimpleDateFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.Result;
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.process.domain.Vstation;
import com.proiot.process.service.impl.VstationServiceImpl;
@Controller
@RequestMapping(value = "/process")
public class PlineVstationController extends BaseController {
	 
	  @Autowired
	  VstationServiceImpl vstationService;
	 
	  @RequestMapping(value = "/getVstations.ef")
		@ResponseBody 
      public String getAllStations() {
		 
		  List<Vstation> list=vstationService.getStationsToDisplay();
		  
    	    for(Vstation item:list) {
    	    	    if(item.getStaffName()==null) {
    	    	    	    item.setStaffName("");
    	    	    }
    	    	    if(item.getEnterTime()==null) {
    	    	    	    item.setEnterTimeView("");
    	    	    }else {
    	    	       	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    	    	       	System.out.println("==="+sdf.format(item.getEnterTime()));
    				item.setEnterTimeView(sdf.format(item.getEnterTime()));
    	    	    	     
    	    	    }
    	    	    if(item.getStaffCode()==null) {
    	    	    	  item.setStaffCode("");
    	    	    }
    	    }
    	   Result result =new Result(Result.Success);
    	   result.setSimpleObject(list);
    	  return com.alibaba.fastjson.JSON.toJSONString(result);
      }
} 
