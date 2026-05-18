package com.proiot.mes.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import com.alibaba.fastjson.JSONObject;

public class MesService {
	public static String dbUrl="jdbc:postgresql://127.0.0.1:5432/xmhf";
	public static String dbUser="proiotsmart";
	public static String dbPwd="smartproiot";
	public String loginUrlBase="http://10.212.100.28:60000/api/";
	public String wbsUrlBase="http://10.212.100.28:60003/api/";
	public String workUrlBase="http://10.212.100.28:60002/api/";
	public String qcUrlBase="http://10.212.100.28:60002/api/";
	public String baseDataUrlBase="http://10.212.100.28:60006/api/";
	public String companyCode="012211";
	
	public  String webapiPostWithJSON(String token,String urlPrefix,String actionUrl,String jsonPara)  {
	     
	    HttpPost httpPost = new HttpPost(urlPrefix+actionUrl);
	    CloseableHttpClient client = HttpClients.createDefault();
	    httpPost.addHeader("Authorization", "token "+token);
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
	     /*if(resp.getStatusLine().getStatusCode() == 600) {
		      HttpEntity he = (HttpEntity) resp.getEntity();
		      respContent = EntityUtils.toString( he,"UTF-8");
		  }*/
	     
	  
	     } catch (Exception e) {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	     return respContent;
	    
	  }
	
	
	
	/*
	 * WoRecords/GetWosByPlannedStartDate?plannedStartDate=2020-04-13
	 */
	public String webapiGet(String token,String urlBase,String url)  {
	    url=urlBase+url;
	    HttpGet httpGet = new HttpGet(url);
	    httpGet.addHeader("Authorization", "token "+token);
	    CloseableHttpClient client = HttpClients.createDefault();
	    
	    String respContent = null;
	    try{
	    HttpResponse resp = client.execute(httpGet);
	    System.out.println(resp.getStatusLine().getStatusCode());
	    if(resp.getStatusLine().getStatusCode() == 200) {
	      HttpEntity he = (HttpEntity) resp.getEntity();
	      respContent = EntityUtils.toString( he,"UTF-8");
	      System.out.println(respContent) ;
	    }
	  
	     } catch (Exception e) {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	     return respContent;
	    
	  }
	public String webapiLogin(String user,String pwd,String appKey) throws IOException  {

		
		String actionUrl="Check/Login";
	    JSONObject item=new JSONObject();	
	    item.put("Account", user);
	    item.put("Password", pwd);
	    item.put("AppKey",appKey);
	    String token="";
		String s=webapiPostWithJSON(token,loginUrlBase,actionUrl,item.toJSONString());
		System.out.println("login result s="+s);
		if(s==null) {
			System.out.println("login return null");
			return "";
		}
		JSONObject ret= JSONObject.parseObject(s);
		if(ret.getIntValue("Code")==200) {
			//String tocken=ret.getString("Token");
			return ret.getString("Token");
		}else {
			return "";
		}
		
		
	}
	
	public JSONObject webapiGet(String actionUrl) throws IOException  {

		URL realUrl = null;
		String url=wbsUrlBase+actionUrl;
		
			// 真实地址
			realUrl = new URL(url);
			HttpURLConnection connection = (HttpURLConnection) realUrl.openConnection();

			// 设置连接属性
			connection.setRequestProperty("accept",
					"application/xhtml+xml,application/json,application/xml;charset=utf-8, text/javascript, */*");
			connection.setRequestProperty("connection", "Keep-Alive");
			connection.setRequestProperty("contentType", "utf-8");
			connection.setRequestMethod("GET");
			connection.setRequestProperty("user-agent",
					"Mozilla/5.0 (Windows NT 6.1; WOW64; Trident/7.0; rv:11.0) like Gecko");

			
			BufferedReader streamReader = new BufferedReader( new InputStreamReader( connection.getInputStream() ));
			StringBuilder respomseStrBuilder = new StringBuilder();
			String inputStr = "";
			while ((inputStr = streamReader.readLine())!= null){
				respomseStrBuilder.append( inputStr );
			}
			JSONObject jsonObject = JSONObject.parseObject( respomseStrBuilder.toString() );
			System.out.println("ret="+respomseStrBuilder.toString());
			connection.disconnect();
			return  jsonObject;
		
	}
	
	public Connection dbConn=null;
	public Connection getDBConnection(String databaseUrl, String user, String password)
			throws Exception {
		if(dbConn==null ) {
			Class.forName("org.postgresql.Driver");
			dbConn = DriverManager.getConnection(databaseUrl, user, password);
		}
		if(dbConn.isClosed()) {
			Class.forName("org.postgresql.Driver");
			dbConn = DriverManager.getConnection(databaseUrl, user, password);
		}
		
         return dbConn;
	}
	public void closeConn() {
		try {
			dbConn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
