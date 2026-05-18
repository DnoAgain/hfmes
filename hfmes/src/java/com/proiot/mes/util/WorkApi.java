package com.proiot.mes.util;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.zip.GZIPInputStream;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.slf4j.LoggerFactory;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.slf4j.Logger;

public class WorkApi extends MesService {
	public  Hashtable stTable=new Hashtable();
	public  Statement statement=null;
	public WorkApi() {
		logger= LoggerFactory.getLogger("MESLogger");	
	}
	public Logger logger;	
	public void initDBConn(Connection dbConn) throws Exception {
		//dbConn= getDBConnection(dbUrl,dbUser,dbPwd);
		this.dbConn=dbConn;
		statement=dbConn.createStatement();
	}
	public void setStTable() throws SQLException {
		logger.debug("ready set table ");
		System.out.println("ready set table workapi");
		Statement st= dbConn.createStatement();
		ResultSet rs= st.executeQuery("select  mac_addr,code from productline_workstation order by mac_addr");
		while(rs.next()) {
			stTable.put(rs.getInt(1), rs.getString(2));
		}
		rs.close();
		/***update mes_in ,out due to MES system fault after 5 days */
		String sql="update product_seqflow  set mes_in=1 , mes_out=1 where  update_datetime< (now()- interval '5 days' )";
		st.execute(sql);
		
	}
	public int sendEnter(String token,String sn,String processCode,String stationCode, String trackingInTime,String operatorUserName) {
		JSONObject para= new JSONObject();
		para.put("ProductionLineCode", companyCode);
		para.put("SN", sn);
		para.put("ProductFamilyId", "K65");
		para.put("ProcessCode", processCode);
		para.put("StationCode", stationCode);
		para.put("TrackingInTime",trackingInTime );
		para.put("OperatorUserName", operatorUserName);
		para.put("StationType", "");
		para.put("PreviousStationCode", "");
		System.out.println("prepare send enter="+para.toString());
		String  s= webapiPostWithJSON(token,workUrlBase,"ProductAssembly/TrackingIn",
				para.toJSONString());
		//System.out.println("s="+s);
		logger.debug("send "+sn+ " enter ret="+s);
		JSONObject json=JSONObject.parseObject(s);
		System.out.println(json.toJSONString());
		int retCode=json.getIntValue("code");
		return retCode;
	}
	public int sendExit(String token, String sn,String processState,String stationCode,String trackingOutTime) {
		JSONObject para= new JSONObject();
		//para.put("ProductionLineCode", companyCode);
		para.put("SN", sn);
		para.put("ProcessState", processState);
		para.put("StationCode", stationCode);
		para.put("TrackingOutTime",trackingOutTime);
		System.out.println("prepare send="+para.toString());
		String  s= webapiPostWithJSON(token,workUrlBase,"ProductAssembly/TrackingOut",
				para.toJSONString());
		//System.out.println("s="+s);
		logger.debug("send "+sn+ " exit ret="+s);
		JSONObject json=JSONObject.parseObject(s);
		System.out.println(json.toJSONString());
		
		int retCode=json.getIntValue("code");
		return retCode;
	}
	public int sendCompleteWork(String token,String sn, String wipStatus, String offLineTime) {
		JSONObject para= new JSONObject();
		para.put("ProductionLineCode", companyCode);
		para.put("SN", sn);
		para.put("WipStatus", wipStatus);
		para.put("OffLineTime", offLineTime);
		System.out.println("prepare="+para.toString());
		String  s= webapiPostWithJSON(token,workUrlBase,"ProductAssembly/Report",
				para.toJSONString());
		System.out.println("s="+s);
		JSONObject json=JSONObject.parseObject(s);
		System.out.println(json.toJSONString());
		int retCode=json.getIntValue("code");
		return retCode;
	}
	public int sendAssemble(String token,String sn,String stationCode,String materialNo,String materialBarcode,int actualQty, String installTime) {
		JSONArray arr= new JSONArray();
		JSONObject para= new JSONObject();
		para.put("StationCode", stationCode);
		para.put("SN", sn);
		para.put("MaterialNo", materialNo);
		para.put("MaterialBarcode", materialBarcode);
		para.put("ActualQty", actualQty);
		para.put("InstallTime", installTime);
		arr.add(para);
		String src=arr.toJSONString();
		System.out.println(src);
		
		//arr=JSONArray.parseArray(src);
		
		String  s= webapiPostWithJSON(token,workUrlBase,"ProductAssembly/RecordMaterials",
				arr.toJSONString());
		System.out.println("s="+s);
		JSONObject json=JSONObject.parseObject(s);
		System.out.println(json.toJSONString());
		int retCode=json.getIntValue("code");
		return retCode;
	}
	
	public int sendAssembleArray(String token,ArrayList<AssembleBom> srcArr) {
		JSONArray arr= new JSONArray();
		for(AssembleBom item:srcArr) {
		JSONObject para= new JSONObject();
		para.put("StationCode", item.getStationCode());
		para.put("SN", item.getSn());
		para.put("MaterialNo", item.getMaterialNo());
		para.put("MaterialBarcode", item.getBarcode());
		para.put("ActualQty", item.getRequiredQty());
		para.put("InstallTime", item.getInstallTime());
		para.put("StationCode", item.getStationCode());
		arr.add(para);
		}
		String src=arr.toJSONString();
		System.out.println(src);
		
		//arr=JSONArray.parseArray(src);
		
		String  s= webapiPostWithJSON(token,workUrlBase,"ProductAssembly/RecordMaterials",
				arr.toJSONString());
		System.out.println("s="+s);
		JSONObject json=JSONObject.parseObject(s);
		System.out.println(json.toJSONString());
		int retCode=json.getIntValue("code");
		return retCode;
	}
	//String getMesEnterSql="select code,seq_code,wk_mac_addr ,to_char(enter_time,'YYYY-MM-DD hh24:mi:ss') as ent,create_by ,id from product_seqflow  where mes_in=0 and enter_time is not null  and seq_code <>'BUFFER'  and create_datetime>  (now()- interval '3 days' ) order by update_datetime";
	String getMesEnterSql="select code,seq_code,wk_mac_addr ,to_char(enter_time,'YYYY-MM-DD hh24:mi:ss') as ent,create_by ,id from product_seqflow  where (mes_in=0 ) and enter_time is not null  and seq_code <>'BUFFER'  and seq_code<> 'PINBUFFER'  order by update_datetime";
	
	public void sendEnterRecords(String token) {
		ArrayList<WorkEnter> arr= new ArrayList<WorkEnter>();
		try {
			
			
			ResultSet rs= statement.executeQuery(getMesEnterSql);
			while(rs.next()) {
				WorkEnter ws=new WorkEnter();
				ws.setSn(rs.getString(1));
				ws.setProcessCode(rs.getString(2));
				ws.setStationCode("K1"+stTable.get(rs.getInt(3)));
				ws.setEnterTime(rs.getString(4));
				ws.setOperator(rs.getString(5));
				ws.setId(rs.getInt(6));
				arr.add(ws);
			}
			rs.close();
			System.out.println("enter arr size="+arr.size());
			for(WorkEnter item:arr) {
				
				int ret=sendEnter(token, item.getSn(), item.getProcessCode(), item.getStationCode(), item.getEnterTime(), item.getOperator());
			    
				statement.execute("update product_seqflow set mes_in="+ret+" ,update_datetime=now(),version=version+1 where id="+item.getId());
			    
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void sendAssembleGroup(String token,String sn,String wbs,String seqcode,String stationCode,String installTime) {
		String getWbsSql="select wbs from product_plan_switchgear where code='"+sn+"'";
		String getMesAssembleSql="select  material_no,serial_sns,required_qty  from product_bom where controlled=1 and product_sn='"+sn+"' and process_code='"+seqcode+"'";
		ArrayList<AssembleBom> arr=new ArrayList<AssembleBom>();
		try {
		   
		   ResultSet rs=statement.executeQuery(getWbsSql);
		   if(rs.next()) {
			   wbs= rs.getString(1);
		   }
		   rs.close();
		   rs=statement.executeQuery(getMesAssembleSql);
		   while(rs.next()) {
			   AssembleBom item= new AssembleBom();
			   item.setSn(sn);
			   item.setSeqCode(seqcode);
			   item.setMaterialNo(rs.getString(1));
			   if(rs.getString(2)==null) {
				  item.setBarcode(wbs+"&"+item.getMaterialNo());
			   }else {
			     item.setBarcode(rs.getString(2));
			   }
			   item.setRequiredQty(rs.getInt(3));
			   item.setStationCode(stationCode);
			   item.setInstallTime(installTime);
			   arr.add(item);
		   }
		   rs.close();
		   sendAssembleArray(token,arr);
		   
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	//String getMesExitSql="select code,seq_code,wk_mac_addr ,to_char(exit_time,'YYYY-MM-DD hh24:mi:ss') as ext,create_by ,id from product_seqflow  where  create_datetime>  (now()- interval '3 days' ) and  mes_out=0 and exit_time is not null  and seq_code <>'BUFFER'";
	String getMesExitSql="select code,seq_code,wk_mac_addr ,to_char(exit_time,'YYYY-MM-DD hh24:mi:ss') as ext,create_by ,id from product_seqflow  where   (mes_out=0 )  and exit_time is not null  and seq_code <>'BUFFER' and seq_code<> 'PINBUFFER'";
	public void sendExitRecords(String token) {
		ArrayList<WorkExit> arr= new ArrayList<WorkExit>();
		try {
			
			ResultSet rs= statement.executeQuery(getMesExitSql);
			while(rs.next()) {
				WorkExit ws=new WorkExit();
				ws.setSn(rs.getString(1));
				ws.setProcessCode(rs.getString(2));
				ws.setStationCode("K1"+stTable.get(rs.getInt(3)));
				ws.setExitTime(rs.getString(4));
				ws.setOperator(rs.getString(5));
				ws.setId(rs.getInt(6));
				arr.add(ws);
			}
			rs.close();
			System.out.println("exit arr size="+arr.size());
			for(WorkExit item:arr) {
				int ret=sendExit(token, item.getSn(), "C002OK", item.getStationCode(), item.getExitTime());
				String wbs="";
				sendAssembleGroup(token,item.getSn(),wbs,item.getProcessCode(),item.getStationCode(),item.getExitTime());
				statement.execute("update product_seqflow set mes_out="+ret+" ,update_datetime=now(),version=version+1 where id="+item.getId());
			    	if(item.getProcessCode().equalsIgnoreCase("K1A13")) {
			    		sendCompleteWork(token, item.getSn(), "C04_Complete",  item.getExitTime());
			    	}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	public void sendActionRecords(String token) {
		ArrayList<WorkAction> actArr=new ArrayList<WorkAction>();
		try {
			
			//ResultSet rs= statement.executeQuery(getMesEnterSql);
			Statement inst= dbConn.createStatement();
			ResultSet rs=inst.executeQuery(getMesEnterSql);
			System.out.println(" sendActionRecords getMesEnterSql="+getMesEnterSql);
			
			while(rs.next()) {
				WorkAction ws=new WorkAction();
				ws.setSn(rs.getString(1));
				System.out.println("to update enter sn"+ rs.getString(1));
				ws.setProcessCode(rs.getString(2));
				ws.setStationCode("K1"+stTable.get(rs.getInt(3)));
				ws.setActionTime(rs.getString(4));
				ws.setOperator(rs.getString(5));
				ws.setId(rs.getInt(6));
				ws.setActionType(1);
				actArr.add(ws);
			}
			rs.close();
			inst.close();
			
			
			//rs= statement.executeQuery(getMesExitSql);
			Statement outst= dbConn.createStatement();
			ResultSet rsout= outst.executeQuery(getMesExitSql);
			System.out.println(" sendActionRecords getMesExitSql="+getMesExitSql);
			while(rsout.next()) {
				WorkAction ws=new WorkAction();
				System.out.println("to update exit sn"+ rsout.getString(1));
				ws.setSn(rsout.getString(1));
				ws.setProcessCode(rsout.getString(2));
				ws.setStationCode("K1"+stTable.get(rsout.getInt(3)));
				ws.setActionTime(rsout.getString(4));
				ws.setOperator(rsout.getString(5));
				ws.setId(rsout.getInt(6));
				ws.setActionType(2);
				actArr.add(ws);
			}
			rsout.close();
			outst.close();
			
			System.out.println("send mes in-out before sort action arr size="+actArr.size());
			logger.debug("send mes in-out before sort action arr size="+actArr.size());
			Collections.sort(actArr,new WorkActionCompare());
			System.out.println("after send mes sort size="+actArr.size());
			for(WorkAction item:actArr) {
				//System.out.println(item.getSn()+","+item.getActionType()+","+item.getActionTime() +","+item.getProcessCode());
				if(item.getActionType()==1) {
						int ret=sendEnter(token, item.getSn(), item.getProcessCode(), item.getStationCode(), item.getActionTime(), item.getOperator());
						statement.execute("update product_seqflow set mes_in="+ret+" ,update_datetime=now(),version=version+1 where id="+item.getId());
				}
				if(item.getActionType()==2) {
					int ret=sendExit(token, item.getSn(), "C002OK", item.getStationCode(), item.getActionTime());
					String wbs="";
					sendAssembleGroup(token,item.getSn(),wbs,item.getProcessCode(),item.getStationCode(),item.getActionTime());
					statement.execute("update product_seqflow set mes_out="+ret+" ,update_datetime=now(),version=version+1 where id="+item.getId());
				    	if(item.getProcessCode().equalsIgnoreCase("K1A13")) {
				    		sendCompleteWork(token, item.getSn(), "C04_Complete",  item.getActionTime());
				    	}
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	

	public void doWork() {
		
		try {
			setStTable();
			String token=webapiLogin("ApiUser", "ApiUser", "EcoFA_SSO");
			//sendEnterRecords(token);
			//sendExitRecords(token);
			sendActionRecords(token);
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String args[]) {
		WorkApi instance= new WorkApi();
		try {
			String token=instance.webapiLogin("ApiUser", "ApiUser", "EcoFA_SSO");
			Connection dbConn=instance.getDBConnection(MesService.dbUrl,MesService.dbUser,MesService.dbPwd);
			instance.initDBConn(dbConn);
			instance.doWork();
			//instance.sendEnter(token, "K652020000015770", "K1A09", "K1ST10", "2020-05-09 15:37:12", "ST010");
		    //instance.sendExit(token, "K652020000015880", "C002OK","K1ST7",  "2020-05-09 18:36:12");
			//instance.sendAssemble(token,"K652020000015880","K1ST7","3924010010020008","C-200086.1.01.001.3"+"&"+"3924010010020008",1,"2020-05-09 15:30:13");
			//instance.sendCompleteWork(token, "K652020000015880", "C04_Complete",  "2020-05-09 15:36:12");
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	
	
}
