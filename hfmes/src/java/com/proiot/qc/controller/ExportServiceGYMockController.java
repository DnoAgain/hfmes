package com.proiot.qc.controller;



import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;

import javax.annotation.PostConstruct;
import javax.imageio.ImageIO;
import javax.jws.WebParam;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.proiot.qc.domain.GYResponse;
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.domain.QcRecordItem;
import com.proiot.qc.service.impl.QcRecordItemServiceImpl;
import com.proiot.qc.service.impl.QcRecordServiceImpl;
import com.proiot.qc.webapi.GYRet;
import com.proiot.qc.webapi.ProductPara;


/**export to gy device **/
@Controller
@RequestMapping(value = "/qc")
public class ExportServiceGYMockController  {
	//protected Logger mylogger= LoggerFactory.getLogger("exportToGYLoggerFile");
	protected static  Logger logger=LoggerFactory.getLogger("exportToGYLogger");   
	@PostConstruct
	public void setLogger(){
		logger=LoggerFactory.getLogger("exportToGYLogger");  	 
		
		

	}
	
	@ResponseBody
	@RequestMapping(value = "MockProductNeedTest.ad", method = RequestMethod.POST)
	public String sendProductTestCondition(@RequestBody JSONObject requestJson)  {
		
		logger.debug(requestJson.toString());
		String stationCode=requestJson.getString("station_code");
		String productId=requestJson.getString("product_id");
		String productType=requestJson.getString("product_type");
		JSONArray recordList = requestJson.getJSONArray("product_infos");
		for(int i=0;i<recordList.size();i++) {
			JSONObject item= recordList.getJSONObject(i);
			System.out.println("get para:"+item.getString("para_id")+","+item.getString("para_name")+","+item.getString("para_value"));
		}
		
		GYRet ret= new GYRet();
		ret.setResult(0);
		ret.setMessage("success");
		return com.alibaba.fastjson.JSON.toJSONString(ret);
	}
	
	
	
	@ResponseBody
	@RequestMapping(value = "MockGetTestRecord.ad", method = RequestMethod.GET)
	public String GetTestRecord(HttpServletRequest request)  {
	
		String stationCode=request.getParameter("StationCode");
		String productId=request.getParameter("ProductID");
		JSONObject para = new JSONObject();
		para.put("result", 0);
		para.put("message", "succcess");
		para.put("station_code",stationCode);
		para.put("product_id", productId);
		para.put("product_type", "AAA");
		SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		para.put("begin_time", ft.format(new Date()));
		para.put("end_time", ft.format(new Date()));
		
		JSONArray items = new JSONArray();
		
			JSONObject item = new JSONObject();
			item.put("record_id", "33");
			item.put("record_name", "相间耐电压");
			item.put("record_value", "通过");
			items.add(item);
			
			JSONObject item1 = new JSONObject();
			item1.put("record_id", "34");
			item1.put("record_name", "断口耐电压");
			item1.put("record_value", "通过");
			items.add(item1);
		
		   para.put("record_details", items);
		
		return com.alibaba.fastjson.JSON.toJSONString(para);
	}
	
	
	
	
	@Autowired
	QcRecordItemServiceImpl qcRecordItemService;
	@Autowired
	QcRecordServiceImpl qcRecordService;
	@ResponseBody
	@RequestMapping(value = "MockTestResultUpload.ad", method = RequestMethod.POST)
	public String TestResultUpload(@RequestBody JSONObject requestJson)  {
		
		logger.debug(requestJson.toString());
		String stationCode=requestJson.getString("station_code");
		String productId=requestJson.getString("product_id");
		String productType=requestJson.getString("product_type");
		String testor= requestJson.getString("testor");
		//2020-11-14T09:03:12
		    
			SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			
			//Date beginTime=requestJson.getDate("begin_time");
			Date beginTime;
			Date endTime;
			try {
				String bs=requestJson.getString("begin_time");
				if(bs==null) {
					System.out.println("error in TestResultUpload begin time is leak");
					GYResponse  retObj=new GYResponse();
					retObj.setResult(1);
					retObj.setMessage("缺少开始时间");
					return com.alibaba.fastjson.JSON.toJSONString(retObj);
				}
				bs=bs.replace("T", " ");
				beginTime = ft.parse(bs);
				String es= requestJson.getString("end_time");
				if(es==null) {
					System.out.println("error in TestResultUpload endtime is leak");
					GYResponse  retObj=new GYResponse();
					retObj.setResult(1);
					retObj.setMessage("缺少结束时间");
					return com.alibaba.fastjson.JSON.toJSONString(retObj);
				}
				es=es.replace("T", " ");
				//Date endTime=requestJson.getDate("end_time");
				endTime=ft.parse(es);
			} catch (ParseException e) {
				System.out.println("error in TestResultUpload parse date");
				GYResponse  retObj=new GYResponse();
				retObj.setResult(1);
				retObj.setMessage("日期格式错误");
				return com.alibaba.fastjson.JSON.toJSONString(retObj);
			}
			
		
		int result =requestJson.getIntValue("result");
		
		
		
		QcRecord qcrecord= new QcRecord();
		qcrecord.setProductId(productId);
		qcrecord.setProductType(productType);
		qcrecord.setBeginTime(beginTime);
		qcrecord.setEndTime(endTime);
		qcrecord.setResult(result);
		qcrecord.setStationCode(stationCode);
		qcrecord.setTestor(testor);
		qcRecordService.addQcRecord(qcrecord);
		
		JSONArray recordList=requestJson.getJSONArray("record_details");
		for(int i=0;i<recordList.size();i++) {
			JSONObject item= recordList.getJSONObject(i);
			String recordId=item.getString("record_id");
			String recordName=item.getString("record_name");
			String recordValue=item.getString("record_value");
			String jpgbase64=item.getString("record_array");
			
			saveAsJpg(productId,recordName,jpgbase64);
			System.out.println("TestResultUpload receive record="+","+recordId+","+recordName+","+recordValue);
			QcRecordItem qcitem= new QcRecordItem();
			qcitem.setQcRecordId(qcrecord.getId());
			qcitem.setRecordId(recordId);
			qcitem.setRecordName(recordName);
			qcitem.setRecordValue(recordValue);
			
			qcRecordItemService.addQcRecordItem(qcitem);
			
		}		
		
		GYResponse  retObj=new GYResponse();
		retObj.setResult(0);
		retObj.setMessage("success");
		return com.alibaba.fastjson.JSON.toJSONString(retObj);
	}
	
	public void saveAsJpg(String productId,String suffix,String base64Jpg) {
		   if(base64Jpg==null)return;
		   if(base64Jpg.length()==0)return;
		  try {
		    //String fpath="/Users/raohanmin/Documents/temp/rjpg/"+productId+"_"+suffix+".jpg";
			  String fpath="d:/qc/rjpg/"+productId+"_"+suffix+".jpg";
		    //BASE64Decoder decoder = new BASE64Decoder();
		    Base64.Decoder decoder = Base64.getDecoder();
		    //byte[] jps=decoder.decodeBuffer(base64Jpg);
		    //byte[] jps=decoder.decode(base64Jpg);
		    byte[] jps=Base64.getMimeDecoder().decode(base64Jpg);
		    /***/
		    
            ByteArrayInputStream bais = new ByteArrayInputStream(jps);
            BufferedImage bi1 = ImageIO.read(bais);
            File f1 = new File(fpath);
            ImageIO.write(bi1, "jpg", f1);
		    /**/
			/*System.out.println("output file:" + fpath);
			OutputStream ops = null;		
			File file = new File(fpath);
			int offset=0;
			try {
				ops = new FileOutputStream(file);
				
				ops.write(jps,0,jps.length);
				ops.flush();
				
			} catch (Exception ex) {
				ex.printStackTrace(System.out);
			} finally {
				
				try {
					ops.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}*/
		  }catch(Exception e) {
			  e.printStackTrace();
		  }
	}
	
	
	
	
}
