package com.proiot.mes.util;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.zip.GZIPInputStream;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class PrintApi extends MesService{
	

	public String printBar(String sn, String wbs,String switchNo,String productName) throws IOException  {
		String token=webapiLogin("ApiUser", "ApiUser", "EcoFA_SSO");
		System.out.println("token="+token);
		JSONObject para= new JSONObject();
		para.put("SN", sn);
		para.put("LineName", "KYN28");
		para.put("WBS", wbs);
		para.put("CabinetNo", switchNo);
		para.put("ProductName", productName);
		
		System.out.println("actionUtl="+workUrlBase+"PrintTest/PrintLineSn?fileName=LineSN.btw&printName=10.212.31.70");
		
		String  s= webapiPostWithJSON(token,workUrlBase,"PrintTest/PrintLineSn?fileName=LineSN.btw&printName=10.212.31.70",
				para.toJSONString());
		JSONObject json=JSONObject.parseObject(s);
		System.out.println(json.getString("Code"));
		String retCode=json.getString("Code");
		return retCode;
	}
	
	

	public static void main(String args[]) {
		PrintApi instance= new PrintApi();
		try {
			instance.printBar("K652020000024230", "C-190242.1.06.003.3", "W1", "出线柜");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
}
