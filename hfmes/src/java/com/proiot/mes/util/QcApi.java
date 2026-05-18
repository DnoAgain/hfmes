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
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class QcApi extends MesService{
	
	public Logger logger;	
	//public  Hashtable stTable=new Hashtable();
	public QcApi() {
		logger= LoggerFactory.getLogger("MESLogger");	
		/*Connection dbConn;
		try {
			dbConn = getDBConnection(MesService.dbUrl,MesService.dbUser,MesService.dbPwd);
			initDBConn(dbConn);
			setStTable() ;
		} catch (Exception e) {
			
			e.printStackTrace();
		}*/
		
	}
	/*public void setStTable() throws SQLException {
		logger.debug("ready set table ");
		System.out.println("ready set table workapi");
		Statement st= dbConn.createStatement();
		ResultSet rs= st.executeQuery("select  mac_addr,code from productline_workstation order by mac_addr");
		while(rs.next()) {
			stTable.put(rs.getInt(1), rs.getString(2));
		}
		rs.close();
		
		
	}*/
	
	public String getToken() {
		String token="-1";
		try {
			 token=webapiLogin("ApiUser", "ApiUser", "EcoFA_SSO");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return token;
	}
	
	

	
	
	
	
	public void initDBConn(Connection dbConn) throws Exception {
		//dbConn= getDBConnection(dbUrl,dbUser,dbPwd);
		this.dbConn=dbConn;
		
	}
     
     public QcRet addTraceIn(String token,String sn, String processCode,int  stationAddr,java.util.Date  operateDate,String  operatorUserName, int preWkAddr) {
    	 JSONObject para= new JSONObject();
 		para.put("ProductionLineCode", companyCode);
 		para.put("Sn", sn);
 		para.put("ProcessCode", processCode);
 		//para.put("StationCode","K1"+stTable.get(stationAddr));
 		para.put("StationCode","K1ST"+stationAddr);
 		String operateTime=getMesDateFormate(operateDate);
 		para.put("OperateTime",operateTime );
 		para.put("OperatorUserName", operatorUserName);
 		//para.put("PreviousStationCode", "K1"+stTable.get(preWkAddr));
 		para.put("PreviousStationCode", "K1ST"+preWkAddr);
 		System.out.println("prepare send enter="+para.toString());
 		String  s= webapiPostWithJSON(token,qcUrlBase,"Kyn28TestProdoction/TrackingIn",
 				para.toJSONString());
 		//System.out.println("s="+s);
 		logger.debug("send "+sn+ " enter ret="+s);
 		JSONObject json=JSONObject.parseObject(s);
 		System.out.println(json.toJSONString());
 		int retCode=json.getIntValue("code");
 		QcRet ret= new QcRet();
 		ret.setCode(retCode);
 		ret.setInfo(json.getString("info"));
 		ret.setReturnStatus(json.getString("returnStatus"));
 		return ret;
     }
     
     
     public QcRet addTraceOut(String token,String sn, String processCode,int  stationAddr,java.util.Date operateDate,String  operatorUserName) {
 	    JSONObject para= new JSONObject();
		para.put("ProductionLineCode", companyCode);
		para.put("Sn", sn);
		para.put("ProcessCode", processCode);
		//para.put("StationCode","K1"+stTable.get(stationAddr));
		para.put("StationCode","K1ST"+stationAddr);
		String operateTime=getMesDateFormate(operateDate);
		para.put("OperateTime",operateTime );
		para.put("OperatorUserName", operatorUserName);
		
		System.out.println("prepare send enter="+para.toString());
		String  s= webapiPostWithJSON(token,qcUrlBase,"Kyn28TestProdoction/TrackingOut",
				para.toJSONString());
		System.out.println("qc Kyn28TestProdoction/TrackingOutout s="+s);
		//logger.debug("send "+sn+ " enter ret="+s);
		JSONObject json=JSONObject.parseObject(s);
		System.out.println(json.toJSONString());
		int retCode=json.getIntValue("code");
		QcRet ret= new QcRet();
		ret.setCode(retCode);
		ret.setInfo(json.getString("info"));
		ret.setReturnStatus(json.getString("returnStatus"));
		return ret;
  }
  
     
     private String getMesDateFormate(java.util.Date operateDate) {
    	    SimpleDateFormat df= new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    	    
		return df.format(operateDate);
		
	}
	public QcRet submitFinalJudge(String token,String sn, String processCode,int  stationAddr,java.util.Date operateDate,String  operatorUserName,String testId, String defectCode,String defectDescribe, String finalResult, boolean isContinue) {
    	    JSONObject para= new JSONObject();
 		para.put("ProductionLineCode", companyCode);
 		para.put("Sn", sn);
 		para.put("ProcessCode", processCode);
 		//para.put("StationCode","K1"+stTable.get(stationAddr));
 		para.put("StationCode","K1ST"+stationAddr);
 		String operateTime=getMesDateFormate(operateDate);
 		para.put("OperateTime",operateTime );
 		para.put("OperatorUserName", operatorUserName);
 		para.put("DefectDescribe", defectDescribe);
 		para.put("FinalResult", finalResult);
 		para.put("IsContinue", isContinue);
 		para.put("DefectCode", defectCode);
 		para.put("TestId", testId);
 		System.out.println("DefectCode="+defectCode);
 		System.out.println("prepare send enter="+para.toString());
 		String  s= webapiPostWithJSON(token,qcUrlBase,"Kyn28TestProdoction/SubmitFinalJudge",
 				para.toJSONString());
 		System.out.println("qc send judge ="+s);
 		//logger.debug("send "+sn+ " enter ret="+s);
 		JSONObject json=JSONObject.parseObject(s);
 		System.out.println(json.toJSONString());
 		int retCode=json.getIntValue("code");
 		QcRet ret= new QcRet();
 		ret.setCode(retCode);
 		ret.setInfo(json.getString("info"));
 		ret.setReturnStatus(json.getString("returnStatus"));
 		return ret;
     }
     
     public QcRet getQcStandard(String token,String sn, String processCode) {
 		String url="Kyn28TestProdoction/QualityStandard?sn="+sn+"&processCode="+processCode;
 		System.out.println("get qcstanard="+url);
 		String s=webapiGet(token, qcUrlBase, url);
 		
 		//System.out.println("s="+s);
 		logger.debug("send "+sn+ " enter ret="+s);
 		JSONObject json=JSONObject.parseObject(s);
 		System.out.println(json.toJSONString());
 		int retCode=json.getIntValue("code");
 		QcRet ret= new QcRet();
 		ret.setCode(retCode);
 		ret.setInfo(json.getString("info"));
 		ret.setReturnStatus(json.getString("returnStatus"));
 		if(retCode==200) {
 			JSONObject jsondata =json.getJSONObject("data");
 			QcStandard data= new QcStandard();
 			data.setID(jsondata.getString("ID"));
 			data.setGroupCode(jsondata.getString("GroupCode"));
 			data.setGroupName(jsondata.getString("GroupName"));
 			
 			JSONArray items=jsondata.getJSONArray("Items");
 			if(items!=null && items.size()>0) {
 				QcStandardItem qcItems[]= new QcStandardItem[items.size()];
 				for(int i=0;i<items.size();i++) {
 					QcStandardItem item= new QcStandardItem();
 					JSONObject jsonobj= items.getJSONObject(i);
 					item.setID(jsonobj.getString("ID"));
 					item.setItemId(jsonobj.getString("ItemId"));
 					item.setItemCode(jsonobj.getString("ItemCode"));
 					item.setItemName(jsonobj.getString("ItemName"));
 					item.setUnit(jsonobj.getString("Unit"));
 					item.setMaxValue(jsonobj.getString("MaxValue"));
 					item.setMinValue(jsonobj.getString("MinValue"));
 					item.setValueType(jsonobj.getString("ValueType"));
 					item.setSortCode(jsonobj.getString("SortCode"));
 					item.setCollectMode(jsonobj.getString("CollectMode"));
 					qcItems[i]=item;
 				}
 				data.setItems(qcItems);
 			}
 			ret.setData(data);
 		}
 		return ret;
     }
     
     public QcRet commitQcResult(String token,String sn, String processCode,String operatorUserName,QcItem[] items) {
  		String url="Kyn28TestProdoction/QualityInspectionResult";
  		System.out.println("commitQcResult="+url);
  		JSONObject para= new JSONObject();
 		para.put("ProductionLineCode", companyCode);
 		para.put("Sn", sn);
 		para.put("ProcessCode", processCode);
 		para.put("OperatorUserName", operatorUserName);
 		para.put("Items", items);
 		System.out.println("commit para="+para.toJSONString());
  		String s=webapiPostWithJSON(token,qcUrlBase,url,
 				para.toJSONString());
  		System.out.println("commit qcresult to mes ="+s);
  		//logger.debug("send "+sn+ " enter ret="+s);
  		JSONObject json=JSONObject.parseObject(s);
  		
  		int retCode=json.getIntValue("code");
  		JSONObject  data=json.getJSONObject("data");
  		String testId= "0";
  		String finalResult="";
  		QcRet ret= new QcRet();
  		if(data!=null) {
	  		 testId= data.getString("ID");
	  		 finalResult=data.getString("FinalResult");
  		}
  		System.out.println("retCode="+retCode+",ret testId="+testId+",finalResult="+finalResult);
  		
 		ret.setCode(retCode);
 		ret.setInfo(json.getString("info"));
 		ret.setReturnStatus(json.getString("returnStatus"));
 		ret.setTestId(testId);
 		ret.setFinalResult(finalResult);
 		return ret;
      }
     
     public QcRet getDefectCodes(String token) {
   		
  		
   		String s=webapiGet(token,baseDataUrlBase,"DefectRecords/GetDefectCodeList");
   		
   		JSONObject json=JSONObject.parseObject(s);
   		System.out.println(json.toJSONString());
   		int retCode=json.getIntValue("code");
   		QcRet ret= new QcRet();
  		ret.setCode(retCode);
  		ret.setInfo(json.getString("info"));
  		ret.setReturnStatus(json.getString("returnStatus"));
  	    ret.setQcDefectItems(getQcDefectCodes(json.getJSONArray("data")));
  		return ret;
       }

   private QcDefectCodeItem[] getQcDefectCodes(JSONArray jsonArray) {
		if(jsonArray==null || jsonArray.size()==0)return null;
		QcDefectCodeItem[] retList=new QcDefectCodeItem[jsonArray.size()];
		for(int i=0;i<jsonArray.size();i++) {
			JSONObject jsonobj=jsonArray.getJSONObject(i);
			QcDefectCodeItem item=new QcDefectCodeItem();
			item.setDefectCode(jsonobj.getString("DefectCode"));
			item.setDefectName(jsonobj.getString("DefectName"));
			item.setEnablemask(jsonobj.getIntValue("EnabledMark"));
			item.setDeletemask(jsonobj.getIntValue("DeletedMark"));
			item.setClassCode(jsonobj.getString("ClassCode"));
			item.setClassName(jsonobj.getString("ClassName"));
			item.setSubClassCode(jsonobj.getString("SubClassCode"));
			item.setSubClassName(jsonobj.getString("SubClassName"));
			retList[i]=item;
		}
		return retList;
	}
/***add for qc  20210302 **/
	public static void main(String args[]) {
		QcApi instance= new QcApi();
		try {
			String token=instance.webapiLogin("ApiUser", "ApiUser", "EcoFA_SSO");
			System.out.println("login token="+token);
			
			//instance.getDefectCodes(token);
			
			//instance.getSNListTodo(token,"2020-05-31");
			//instance.addTraceIn(token,"K652021000282680","K1A11",13,new java.util.Date(),"00199",11);
			//instance.addTraceOut(token,"K652021000273780","K1A11",13,"2021-03-15T05:10:47","00199","T1","","","通过",false);
			/*QcRet qcRet=instance.getQcStandard(token, "K652021000273780","K1A11");
			if(qcRet.getCode()==200) {
				QcStandardItem[] items=qcRet.getData().getItems();
				for(QcStandardItem item:items) {
					System.out.println(item.getID()+","+item.getItemCode()+","+item.getItemName()+","+item.getMaxValue()+","+item.getMinValue() +","+item.getValueType());
				}
			}*/
			/*QcItem[] items=new  QcItem[1];
			QcItem item =new QcItem();
			item.setItemId("4c077bb2-1614-4e94-a475-de6ca1d4347a");
			item.setTestValue("通过");
			items[0]=item;
			instance.commitQcResult(token, "K652021000271440","K1A11","1222",items);
			*/
			//addTraceOut(String token,String sn, String processCode,int  stationAddr,Date operateDate,String  operatorUserName,String testId, String defectCode,String defectDescribe, String finalResult, boolean isContinue)
			java.util.Date operateDate=new java.util.Date();
			instance.submitFinalJudge(token,"K652021000273780","K1A11",13,operateDate,"00199","11","","","Y",true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
}
