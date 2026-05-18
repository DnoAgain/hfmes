package com.proiot.qc.service.impl;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.itextpdf.text.pdf.PdfStructTreeController.returnType;
import com.proiot.qc.domain.ParaItem;
import com.proiot.qc.domain.QcProductInfo;

import cn.hutool.http.server.HttpServerRequest;
@Service
public class QCSendService {
	
	final static String  qcserver="http://10.37.101.40:8866/";
	
	public  String webapiPostWithJSON(String actionUrl,String jsonPara)  {
	     
	    HttpPost httpPost = new HttpPost(actionUrl);
	    
	    CloseableHttpClient client = HttpClients.createDefault();
	    //httpPost.addHeader("Authorization", "token "+token);
	    String respContent = null;
	    
	    StringEntity entity = new StringEntity(jsonPara,"utf-8");  
	    
	    entity.setContentEncoding("UTF-8");  
	    entity.setContentType("application/json");  
	    httpPost.setEntity(entity);
	     
	    try{
	    HttpResponse resp = client.execute(httpPost);
	    System.out.println("webapi post retrun status="+resp.getStatusLine().getStatusCode());
	     if(resp.getStatusLine().getStatusCode() == 200) {
	       HttpEntity he = (HttpEntity) resp.getEntity();
	       respContent = EntityUtils.toString( he,"UTF-8");
	     }else {
	    	   respContent="{'Code':"+resp.getStatusLine().getStatusCode()+"}";
	     }
	     if(resp.getStatusLine().getStatusCode() == 600) {
		      HttpEntity he = (HttpEntity) resp.getEntity();
		      respContent = EntityUtils.toString( he,"UTF-8");
		  }
	     
	  
	     } catch (Exception e) {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	     return respContent;
	    
	  }
	
	
	

	
	public void sendProductInfo(QcProductInfo info, String productline) {
		
        //String actionUrl="http://192.168.1.40:8867/SynProductInfo.aspx";
        //String actionUrl="http://192.168.1.40:8866/SynProductInfo.aspx";
		
		String actionUrl =qcserver+"SynProductInfo.aspx";
        
		JSONObject para= new JSONObject();
		para.put("product_id", info.getProductId());
		para.put("product_type", info.getProductType());
		
		
		JSONArray items= new JSONArray();
		for(ParaItem item:info.getList()) {
			JSONObject paraItem= new JSONObject();
			paraItem.put("para_id",item.getParaId());
			paraItem.put("para_name", item.getParaName());
			paraItem.put("para_value", item.getParaValue());
			items.add(paraItem);
		}
		para.put("product_infos", items);
		String jsonPara=para.toJSONString();
		System.out.println("ready to send jsonPara="+jsonPara);
		String resp=webapiPostWithJSON( actionUrl, jsonPara);
		System.out.println("after invoke webapi="+resp);
		System.err.println("send service start");
	}
	public String  startProductToStation(String stationCode, String productId,String status) {
		
			
			//String actionUrl="http://192.168.10.120:8867/MesStateNotify.aspx";
			
			String actionUrl =qcserver+"MesStateNotify.aspx";
			
			JSONObject para= new JSONObject();
			para.put("station_code", stationCode);
			para.put("status", status);
			para.put("product_id", productId);
			
			String jsonPara=para.toJSONString();
			String resp=webapiPostWithJSON( actionUrl, jsonPara);
			System.out.println("after invoke webapi="+resp);
			return  resp;
		
	}
}
