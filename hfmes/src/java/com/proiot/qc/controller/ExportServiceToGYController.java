package com.proiot.qc.controller;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.imageio.ImageIO;
import javax.jws.WebParam;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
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
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.Result;
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.process.domain.StationStatus;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.product.service.ProductPlanBreakerService;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.qc.domain.GYResponse;
import com.proiot.qc.domain.ParaItem;
import com.proiot.qc.domain.QcProductInfo;
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.domain.QcRecordItem;
import com.proiot.qc.domain.Qcdevice;
import com.proiot.qc.domain.QcdeviceAsk;
import com.proiot.qc.service.impl.QcRecordItemServiceImpl;
import com.proiot.qc.service.impl.QcRecordServiceImpl;
import com.proiot.qc.service.impl.QcdeviceServiceImpl;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.webservice.SAPResponse;
import com.proiot.webservice.XMHFWebservice;


/**export to gy device **/
@Controller
@RequestMapping(value = "/qc")
public class ExportServiceToGYController  {
	//protected Logger mylogger= LoggerFactory.getLogger("exportToGYLoggerFile");
	protected static  Logger logger=LoggerFactory.getLogger("exportToGYLogger");   
	@PostConstruct
	public void setLogger(){
		logger=LoggerFactory.getLogger("exportToGYLogger");  	 
		
		

	}
	@ResponseBody
	@RequestMapping(value = "UpdateDeviceTestState1.ad", method = RequestMethod.POST)
	public String updateDeviceStatus1(@WebParam(name = "station_code") String stationCode,
			@WebParam(name = "status") int status,
			@WebParam(name = "fault_id") String faultId) {
		System.out.println("UpdateDeviceTestState receive stationCode="+stationCode+","+status+","+faultId);
		GYResponse  retObj=new GYResponse();
		retObj.setResult(0);
		retObj.setMessage("success");
		return com.alibaba.fastjson.JSON.toJSONString(retObj);
	}
	
	@Autowired
	QcdeviceServiceImpl qcdeviceService;
	@ResponseBody
	@RequestMapping(value = "UpdateDeviceTestState.ad", method = RequestMethod.POST)
	public String updateDeviceStatus(@RequestBody JSONObject requestJson) {
		 
		logger.debug(requestJson.toString());
		String stationCode=requestJson.getString("station_code");
		int status =requestJson.getIntValue("status");
		String faultId=requestJson.getString("fault_id");
		String productId=requestJson.getString("product_id");
		if(faultId==null)faultId="";
		if(productId==null)productId="";
		System.out.println("UpdateDeviceTestState receive stationCode="+stationCode+","+status+","+faultId);
		qcdeviceService.updateQcdevice(stationCode,status,productId,faultId);
		GYResponse  retObj=new GYResponse();
		retObj.setResult(0);
		retObj.setMessage("success");
		return com.alibaba.fastjson.JSON.toJSONString(retObj);
	}
	
	@Autowired
	ProductlineWorkstationServiceImpl productlineWorkstionService;
	
	
	@Autowired
	QcRecordItemServiceImpl qcRecordItemService;
	@Autowired
	QcRecordServiceImpl qcRecordService;
	@ResponseBody
	@RequestMapping(value = "TestResultUpload.ad", method = RequestMethod.POST)
	public String TestResultUpload(@RequestBody JSONObject requestJson)  {
		
		logger.debug(requestJson.toString());
		String stationCode=requestJson.getString("station_code");
		String productId=requestJson.getString("product_id");
		
		String productType=requestJson.getString("product_type");
		String testUnit=requestJson.getString("test_unit");
		String unitSeq=requestJson.getString("unit_seq");
		String testor= requestJson.getString("testor");
		if(StringUtils.isBlank(testor) ) {
			testor=requestJson.getString("qc_code");
		}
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
//		int seqInAirbox=0;
//		if(StringUtils.isNotBlank(unitSeq)) {
//			seqInAirbox=Integer.valueOf(unitSeq);
//		}
//		productId=productId.toUpperCase();
//		if(!productId.startsWith("P")) {
//			/***no product id product_plan_switchgear and product_plan_breaker **/
//			GYResponse  retObj=new GYResponse();
//			retObj.setResult(0);
//			retObj.setMessage("success");
//			return com.alibaba.fastjson.JSON.toJSONString(retObj);
//		}
//		if(!checkInProduct(productId)) {
//			GYResponse  retObj=new GYResponse();
//			retObj.setResult(0);
//			retObj.setMessage("success");
//			return com.alibaba.fastjson.JSON.toJSONString(retObj);
//		}
		QcRecord qcrecord= new QcRecord();
		qcrecord.setProductId(productId);
		qcrecord.setProductType(productType);
		qcrecord.setTestUnit(testUnit);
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
//		if(qcrecord.getStationCode().equalsIgnoreCase("90") && qcrecord.getResult()==1) {
//			doComplete(qcrecord);
//		}
//	     
//		if(qcrecord.getStationCode().equalsIgnoreCase("115") && qcrecord.getResult()==1) {
//			doCompleteDQCBreaker(qcrecord);
//		}
//		if((qcrecord.getStationCode().equalsIgnoreCase("15") || qcrecord.getStationCode().equalsIgnoreCase("65")) && qcrecord.getResult()==1) {
//			doCompleteDQSBreaker(qcrecord);
//		}
//		doUpdateProduct(qcrecord);
		GYResponse  retObj=new GYResponse();
		retObj.setResult(0);
		retObj.setMessage("success");
		return com.alibaba.fastjson.JSON.toJSONString(retObj);
	}
	
	@Autowired
	ProductPlanBreakerServiceImpl productPlanBreakerService;
	private boolean checkInProduct(String productId) {
		ProductPlanSwitchgear item = productPlanSwitchgearService.findByCode(productId);
		if(item!=null) return  true;
		ProductPlanBreaker breaker=productPlanBreakerService.findByCode(productId);
		if(breaker!=null) {
			return true;
		}else {
			return  false;
		}
		
	}
	private void doUpdateProduct(QcRecord qcrecord) {
		String code=qcrecord.getProductId();
		int i= code.indexOf("V");
		if(i>0)code=code.substring(0,i);
		ProductPlanSwitchgear item= productPlanSwitchgearService.findByCode(code);
		if(code.substring(9,11).equalsIgnoreCase("27")  || code.substring(9,11).equalsIgnoreCase("28") || 
				code.substring(9,11).equalsIgnoreCase("29") || code.substring(9,11).equalsIgnoreCase("30")) {
			if(item==null) {
				item=productPlanSwitchgearService.findByCode(code+".2-1");
			}
		}
		
		if(item==null) return;
		
		if(qcrecord.getStationCode().equalsIgnoreCase("11")  || qcrecord.getStationCode().equalsIgnoreCase("12")
				 || qcrecord.getStationCode().equalsIgnoreCase("13") || qcrecord.getStationCode().equalsIgnoreCase("14")) {
			  item.setDqsMoheResult(qcrecord.getResult());
			  item.setDqsMoheSum(item.getDqsMoheSum()+1);
		}
		
		if(qcrecord.getStationCode().equalsIgnoreCase("15")  || qcrecord.getStationCode().equalsIgnoreCase("65")  ) {
			  item.setDqsJixieResult(qcrecord.getResult());
			  item.setDqsJixieSum(item.getDqsJixieSum()+1);
			  
			  
		}
		if(qcrecord.getStationCode().equalsIgnoreCase("90")  ) {
			  item.setNaiyaResult(qcrecord.getResult());
			  item.setNaiyaSum(item.getNaiyaSum()+1);
		}
		if(qcrecord.getStationCode().equalsIgnoreCase("41")  || qcrecord.getStationCode().equalsIgnoreCase("42")  ) {
			  item.setHejianResult(qcrecord.getResult());
			  item.setHejianSum(item.getHejianSum()+1);
		}
		
		if(qcrecord.getStationCode().equalsIgnoreCase("111")  ) {
			  item.setDqcMoheResult(qcrecord.getResult());
			  item.setDqcMoheSum(item.getDqcMoheSum()+1);
		}
		if(qcrecord.getStationCode().equalsIgnoreCase("112")  || qcrecord.getStationCode().equalsIgnoreCase("115") ) {
			  item.setDqcJixieResult(qcrecord.getResult());
			  item.setDqcJixieSum(item.getDqcJixieSum()+1);
			 
		}
		
		if(qcrecord.getStationCode().equalsIgnoreCase("35")  || qcrecord.getStationCode().equalsIgnoreCase("85") || 
				qcrecord.getStationCode().equalsIgnoreCase("34")  || qcrecord.getStationCode().equalsIgnoreCase("84")) {
			  item.setDqcSangongweiResult(qcrecord.getResult());
			  item.setDqcSangongweiSum(item.getDqcSangongweiSum()+1);
		}
		item.setUpdateBy("testupload");
		item.setUpdateDatetime(new Date());
		productPlanSwitchgearService.updateProductPlanSwitchgear(item);
		
		
		
	}
	
	
	@Autowired
	XMHFWebservice sapWebservice;
	@Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@Autowired
	ProductPlanServiceImpl productPlanService;
	private void doComplete(QcRecord qcrecord) {
		String code= qcrecord.getProductId();
		Date completeTime= qcrecord.getEndTime();
		ProductPlanSwitchgear item= productPlanSwitchgearService.findByCode(code);
		if(item!=null) {
			item.setCompleteQty(1);
			item.setWorkingQty(0);
			item.setStatus(ProductPlan.Status_Completed);
			item.setActualEndDatetime(completeTime);
			productPlanSwitchgearService.updateProductPlanSwitchgear(item);
			String planCode= item.getWbs();
			productPlanService.updateWorkingQty(planCode);
			productPlanService.updateCompleteQty(planCode);
			SAPResponse rep=sapWebservice.sendStartEnd("end", item.getSerialCode(), item.getCode(),item.getWbs(),"PA302","583-054-1350");
		     System.out.println("airbox  "+item.getSerialCode() + " end rep="+rep.getCode()+","+rep.getMessage());
		      
		
		}
		
	}
	/**change by clark ,20230520 **/
	private void doCompleteDQCBreaker(QcRecord qcrecord) {
		String code= qcrecord.getProductId();
		Date completeTime= qcrecord.getEndTime();
		ProductPlanBreaker item= productPlanBreakerService.findByCode(code);
		if(item!=null) {
			item.setCompleteQty(1);
			item.setWorkingQty(0);
			
			item.setActualEndDatetime(completeTime);
			productPlanBreakerService.updateProductPlanBreaker(item);
			
			String resource = "583-080-1350";
			String group = "DC_583-080_1";
			String parameter = "583-080001-001";
			String sfc=item.getSerialCode();
			String firstresult="True";
			SAPResponse rep=sapWebservice.sendQualityRequest(resource, sfc,item.getCode(),item.getWbs(), firstresult, group, parameter);
			System.out.println("DQC airbox  "+item.getSerialCode() + " QC rep="+rep.getCode()+","+rep.getMessage());
		      
			rep=sapWebservice.sendStartEnd("end", sfc, item.getCode(),item.getWbs(),"PA301","583-080-1350");
		     System.out.println("DQC airbox  "+item.getSerialCode() + " END rep="+rep.getCode()+","+rep.getMessage());
		      
		
		}
		
	}
	/*** scan planswitchgear code and find breaker **/
	private void doCompleteDQSBreaker(QcRecord qcrecord) {
		String code= qcrecord.getProductId();
		Date completeTime= qcrecord.getEndTime();
		System.out.println("doCompleteDQSBreaker swgear="+qcrecord.getProductId());
		logger.debug("doCompleteDQSBreaker ="+qcrecord.getProductId());
		List<ProductPlanBreaker> itemList= productPlanBreakerService.findListBySwitchgearCode(code);
		for(ProductPlanBreaker item:itemList) {
			logger.debug("doCompleteDQSBreaker breaker code="+qcrecord.getProductId());
				item.setCompleteQty(1);
				item.setWorkingQty(0);
				
				item.setActualEndDatetime(completeTime);
				productPlanBreakerService.updateProductPlanBreaker(item);
				/*String planCode= item.getWbs();
				productPlanService.updateWorkingQty(planCode);
				productPlanService.updateCompleteQty(planCode);*/
				//SAPResponse rep=sapWebservice.sendStartEnd("start", item.getSerialCode(), "PA301","583-080-1350");
				/**DQS breaker **/
				String resource = "583-054-1350";
				String group = "DC_583-054_2";
				String parameter = "583-054002-001";
				String firstresult="True";
				SAPResponse rep=sapWebservice.sendQualityRequest(resource, item.getSerialCode(),item.getCode(),item.getWbs(), firstresult, group, parameter);
				 System.out.println("DQS breaker quality "+item.getSerialCode() + " QC rep="+rep.getCode()+","+rep.getMessage());
			     /***change by clark 20230711 **/
				rep=sapWebservice.sendStartEnd("end", item.getSerialCode(), item.getCode(),item.getWbs(),"PA301","583-080-1350");
			    System.out.println("DQS breaker complete  "+item.getSerialCode() + " END rep="+rep.getCode()+","+rep.getMessage());
			      
			
			
		}
		
		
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
	
	
	
	@Autowired
	PlcStatusServiceImpl plcStatusService;
	@Autowired
	ProductPlanSwitchgearServiceImpl productService;
	@ResponseBody
	@RequestMapping(value = "getProductInfo.ad", method = RequestMethod.GET)
	public String getProductInfo(@WebParam(name = "sn" )String sn) {
		System.out.println("getProductInfo.ad sn="+sn);
		ProductPlanSwitchgear  item= productService.findByCode(sn);
		
		GYResponse  retObj=new GYResponse();
        QcProductInfo product= new QcProductInfo();
		if(item!=null) {
			product.setProductId(item.getCode());
		    product.setProductType(item.getCategory());
		    ArrayList<ParaItem> list=new ArrayList<ParaItem>();
		    ParaItem pitem1=new ParaItem();
		    pitem1.setParaId("101");
		    pitem1.setParaName("RatedVoltage");
		    pitem1.setParaValue(""+item.getRatedVoltage());
		    list.add(pitem1);
		    
		    ParaItem pitem2=new ParaItem();
		    pitem2.setParaId("102");
		    pitem2.setParaName("CombineType");
		    pitem2.setParaValue(""+item.getCombineType());
		    list.add(pitem2);
		    
		   
		    PlcStatus wstatus=plcStatusService.getLocationBySn(sn);
		    if(wstatus!=null) {
		     product.setWlocation(""+wstatus.getMacAddr());
		    }else {
		    	 product.setWlocation("");
		    }
		    
		    
		    
		    product.setList(list);
		  
		    retObj.setItem(product);
		   retObj.setResult(0);
		    retObj.setMessage("success");
		}else {
			
			retObj.setResult(1);
			retObj.setMessage("No datafound");
		}
		
		return com.alibaba.fastjson.JSON.toJSONString(retObj);
	}
	
	
	
	
}
