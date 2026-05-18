package com.proiot.exchange.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.proiot.frame.controller.BaseController;

@Controller
@RequestMapping(value = "/exchange")
public class MesFrameController extends BaseController {
	
	@RequestMapping(value = "/getFramePlan.ef")
	@ResponseBody 
	public String getFramePlan() {
		/*String s=springERPClient.getFramePlan("1", "2019-03-01", "2019-03-09");
	    saveFramePlan(s);*/
		return "";
	}
	private void saveFramePlan(String s) {
		JSONObject obj= JSONObject.parseObject(s);
		if(!obj.getBooleanValue("IsSuccess")) {
			return;
		}
		JSONArray arr= obj.getJSONArray("Value");
		if(arr.size()<1) return;
		String ContractName;
		String WBS;
		String ProductNO;
		String ProductModel;
		String SN;
		Date SchedulingTime;
		for(int i=0;i<arr.size();i++) {
			JSONObject item=arr.getJSONObject(i);
			ContractName=item.getString("ContractName");
			WBS=item.getString("WBS");
			ProductNO=item.getString("ProductNO");
			ProductModel=item.getString("ProductModel");
			SN=item.getString("SN");
			SchedulingTime=item.getDate("SchedulingTime");
		}
		
	}
	@RequestMapping(value = "/sendFrameStep.ef")
	@ResponseBody 
	public String sendFrameStep() {
		/*springERPClient.sendFrameStep("1", "000060400606/2000/001", 
				"2019-03-08 08:01", "2019-03-08 08:13");
		*/
	    return "";
	}

}
