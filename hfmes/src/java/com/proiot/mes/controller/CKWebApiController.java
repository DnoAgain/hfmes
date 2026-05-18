package com.proiot.mes.controller;

import java.util.List;

import javax.jws.WebParam;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSONObject;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.Result;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.utils.spring.PaginationSupport;
@Controller
@RequestMapping(value = "/ckservice")
public class CKWebApiController  extends BaseController{
	@RequestMapping(value = "/getSn.ad",method=RequestMethod.GET)
	@ResponseBody
	public String getSn(@WebParam(name="plandate") String plandate,@WebParam(name="sn") String sn) {
		System.out.println("get param="+plandate+"," );
		return "ret sn= "+sn +",plandate="+plandate;

	}
	@Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@RequestMapping(value = "/getProduct.ad",method=RequestMethod.GET)
	@ResponseBody
	public String getProduct(@WebParam(name="sn") String sn) {
		System.out.println("get getProduct sn="+sn+"," );
		ProductPlanSwitchgear product=productPlanSwitchgearService.findByCode(sn);
		if(product==null) {
			return  "nodata";
		}else {
		 return com.alibaba.fastjson.JSON.toJSONString(product);  
		}

	}
	
	@RequestMapping(value = "/updateProduct.ad",method=RequestMethod.POST)
	@ResponseBody
	public String updateProduct(@RequestBody JSONObject requestJson) {
		Result result=new Result(Result.Success);
		String code=requestJson.getString("code");
		System.out.println("RequestBody="+requestJson.toString()+ ",parse code="+code);
		return com.alibaba.fastjson.JSON.toJSONString(result);  

	}
	
	
	/*public String getSn(@RequestParam("sn") String sn, @RequestParam("plandate") String datestr) {
		return "ret sn="+sn +",plandate="+datestr;

	}*/
	
	
	
     
}
