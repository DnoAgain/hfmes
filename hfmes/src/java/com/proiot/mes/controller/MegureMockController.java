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
import com.proiot.mes.megure.BomInfo;
import com.proiot.mes.megure.ProductInfo;
import com.proiot.mes.megure.WbsResponse;
import com.proiot.mes.megure.WbsResponseData;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.utils.spring.PaginationSupport;
@Controller
@RequestMapping(value = "/api")
public class MegureMockController  extends BaseController{
	@RequestMapping(value = "/mes/ProductionProcessing/GetProductionordersynchronizationinterface1",method=RequestMethod.POST)
	@ResponseBody
	public String getWbs1(@RequestBody JSONObject requestJson) {
		
		String wbs=requestJson.getString("F_Contractino");
		String cabinettype=requestJson.getString("F_Cabinettype");
		String productName=requestJson.getString("F_Proname");
		System.out.println("getWbs"+wbs+","+cabinettype+","+productName);
		
		WbsResponse ret=new  WbsResponse();
		ret.setCode(200);
		ret.setMsg("操作成功");
		WbsResponseData data=new WbsResponseData();
		data.setResultCode(0);
		data.setMessage("查询成功");
		ProductInfo productInfo=new ProductInfo();
		productInfo.setCompleteTime(21000L);
		productInfo.setContactNo("D2304");
		productInfo.setCustomerName("江西九江");
		productInfo.setProductline("A100");
		//data.setProductInfo(productInfo);
		
		BomInfo[] bomList=new BomInfo[1];
		BomInfo bom=new BomInfo();
		bom.setCode("DAN01");
		bom.setContianerNumber("202304001");
		bom.setCadcode("20Y01");
		bom.setQty(2);
		bomList[0]=bom;
		
		data.setProductInfo(productInfo);
		ret.setData(data);
		
		System.out.println("com.alibaba.fastjson.JSON.toJSONString(ret)="+com.alibaba.fastjson.JSON.toJSONString(ret));
		return com.alibaba.fastjson.JSON.toJSONString(ret);   

	}
	
	@RequestMapping(value = "/mes/ProductionProcessing/GetProductionordersynchronizationinterface",method=RequestMethod.GET)
	@ResponseBody
	public String getWbs(@WebParam(name = "F_Contractino") String wbs,
			@WebParam(name = "F_Cabinettype") String cabinettype,
			@WebParam(name = "F_Proname") String productName
			) {
		
		
		System.out.println("getWbs"+wbs+","+cabinettype+","+productName);
		
		WbsResponse ret=new  WbsResponse();
		ret.setCode(200);
		ret.setMsg("操作成功");
		WbsResponseData data=new WbsResponseData();
		data.setResultCode(0);
		data.setMessage("查询成功");
		ProductInfo productInfo=new ProductInfo();
		productInfo.setCompleteTime(21000L);
		productInfo.setContactNo("D2304");
		productInfo.setCustomerName("江西九江");
		productInfo.setProductline("A100");
		productInfo.setQty(1);
		
		
		BomInfo[] bomList=new BomInfo[1];
		BomInfo bom=new BomInfo();
		bom.setCode("DAN01");
		bom.setContianerNumber("202304001");
		bom.setCadcode("20Y01");
		bom.setQty(2);
		bomList[0]=bom;
		
		data.setProductInfo(productInfo);
		ret.setData(data);
		
		System.out.println("com.alibaba.fastjson.JSON.toJSONString(ret)="+com.alibaba.fastjson.JSON.toJSONString(ret));
		return com.alibaba.fastjson.JSON.toJSONString(ret);   

	}
	
	
	
	
     
}
