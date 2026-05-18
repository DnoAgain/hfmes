package com.proiot.mes.util;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import com.alibaba.fastjson.JSONObject;
import com.proiot.mes.controller.CKWebApiController;

public class WebCLientTest {
	public  String webapiPostWithJSON(String token,String urlPrefix,String actionUrl,String jsonPara)  {
	     
	    HttpPost httpPost = new HttpPost(urlPrefix+actionUrl);
	    System.out.println("urlPrefix+actionUrl="+(urlPrefix+actionUrl));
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
	public static void main(String args[]) {
		WebCLientTest client=new WebCLientTest();
		String token="";
		String urlPrefix="http://localhost:8080/ckpcs";
		String actionUrl="/ckservice/updateProduct.ad";
		JSONObject para= new JSONObject();
		para.put("code", "ABC1278");
		para.put("nameCn", "CNMAME99");
		String jsonPara=para.toJSONString();
		String resp=client.webapiPostWithJSON(token, urlPrefix, actionUrl, jsonPara);
		System.out.println("after invoke webapi="+resp);
	}
}
