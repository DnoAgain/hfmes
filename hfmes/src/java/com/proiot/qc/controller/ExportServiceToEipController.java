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
import java.util.Iterator;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.imageio.ImageIO;
import javax.jws.WebParam;
import javax.servlet.http.HttpServletRequest;
import javax.sql.rowset.serial.SerialArray;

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
import com.proiot.qc.dao.QcRecordItemDao;
import com.proiot.qc.domain.AirboxQcToEip;
import com.proiot.qc.domain.EIPResponse;
import com.proiot.qc.domain.GYResponse;
import com.proiot.qc.domain.ParaItem;
import com.proiot.qc.domain.QcEipItemDetail;
import com.proiot.qc.domain.QcProductInfo;
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.domain.QcRecordItem;
import com.proiot.qc.domain.Qcdevice;
import com.proiot.qc.domain.QcdeviceAsk;
import com.proiot.qc.service.impl.QcRecordItemServiceImpl;
import com.proiot.qc.service.impl.QcRecordServiceImpl;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.ProductPlanSwitchgearService;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.webservice.SAPResponse;
import com.proiot.webservice.XMHFWebservice;

import javassist.expr.NewArray;


/**export to gy device **/
@Controller
@RequestMapping(value = "/eip")
public class ExportServiceToEipController  {
	//protected Logger mylogger= LoggerFactory.getLogger("exportToGYLoggerFile");
	protected static  Logger logger=LoggerFactory.getLogger("exportToGYLogger");   
	@PostConstruct
	public void setLogger(){
		logger=LoggerFactory.getLogger("exportToGYLogger");  	 
		
		

	}
	
	@Autowired
	ProductlineWorkstationServiceImpl productlineWorkstionService;	
	@Autowired
	QcRecordItemServiceImpl qcRecordItemService;
	@Autowired
	QcRecordServiceImpl qcRecordService;
	@Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@Autowired
	ProductPlanBreakerServiceImpl productPlanBreakerService;
	@ResponseBody
	@RequestMapping(value = "getAirboxQc.ad", method = RequestMethod.POST)
	public String getAirboxQc(@RequestBody JSONObject requestJson)  {
		
		logger.debug(requestJson.toString());
		//向接口传入3个参数
		String sn=requestJson.getString("sn");
		String wbs=requestJson.getString("wbs");
		String qccategory=requestJson.getString("category");
		
		System.err.println("qcccategory="+qccategory);
		
		if (!(sn.isEmpty())) {
			String categorytype = sn.substring(9,11);
			System.err.println("category="+categorytype);
			int category = Integer.parseInt(categorytype);
			EIPResponse eipResponse = new EIPResponse();
			ArrayList<AirboxQcToEip> qcEipList = new ArrayList<AirboxQcToEip>();		
	        
	        if (qccategory.equals("JXTEST")) {   	
	        	if (category==27 || category==28 || category==29) {
					ProductPlanSwitchgear productSwitchgear = productPlanSwitchgearService.findByCode(sn);
					if (productSwitchgear==null) {
						EIPResponse eipResponseErr = new EIPResponse();
						eipResponseErr.setResult(1);
						eipResponseErr.setMessage("Air tank not found");
						return com.alibaba.fastjson.JSON.toJSONString(eipResponseErr);
					}
					String serialCode = productSwitchgear.getSerialCode();
					String serialCodeReplaced = serialCode.replace("3020", "3010");
					ProductPlanBreaker productBreaker = productPlanBreakerService.findBySN(serialCodeReplaced);
					System.err.println("brekaercode="+productBreaker.getCode());
					List<QcRecord> qcRecordList1 = qcRecordService.findByProductId(productBreaker.getCode());
					for (QcRecord qcRecord : qcRecordList1) {
	    				String station = qcRecord.getStationCode();
	    				System.err.println("station="+station);
	    				if(qcRecord.getResult()==2)continue;
	    				if (!(station.equals("115"))) continue;
	    				AirboxQcToEip  qcItemToEip = new AirboxQcToEip();
	    				qcItemToEip.setSn(sn);
	    				qcItemToEip.setTestType(qccategory);
	    				Integer qcRecordId = qcRecord.getId();
	    				System.err.println("qcrecordid="+qcRecordId);
	    				List<QcRecordItem> qcRecordItems = qcRecordItemService.getItemByQcRecordId(qcRecordId);					
	    				qcItemToEip.setQcRecordItems(getQcEipItemDetail(qcRecordItems));
	    				qcEipList.add(qcItemToEip);
	    				
	    			} 
				}else {
					List<QcRecord> qcRecordList = qcRecordService.findByProductId(sn);
					if (qcRecordList.isEmpty()) {
						EIPResponse eipResponseErr = new EIPResponse();
						eipResponseErr.setResult(1);
						eipResponseErr.setMessage("JXTEST record not found");
						return com.alibaba.fastjson.JSON.toJSONString(eipResponseErr);
					}
	    			for (QcRecord qcRecord : qcRecordList) {
	    				String station = qcRecord.getStationCode();
	    				System.err.println("station="+station);
	    				if(qcRecord.getResult()==2)continue;
	    				if (!(station.equals("15") || station.equals("65"))) continue;
	    				AirboxQcToEip  qcItemToEip = new AirboxQcToEip();
	    				qcItemToEip.setSn(sn);
	    				qcItemToEip.setTestType(qccategory);
	    				Integer qcRecordId = qcRecord.getId();
	    				System.err.println("qcrecordid="+qcRecordId);
	    				List<QcRecordItem> qcRecordItems = qcRecordItemService.getItemByQcRecordId(qcRecordId);					
	    				qcItemToEip.setQcRecordItems(getQcEipItemDetail(qcRecordItems));
	    				qcEipList.add(qcItemToEip);   				
	    			}
				}
			}
	        if (qccategory.equals("NYTEST")) {
	        	List<QcRecord> qcRecordList = qcRecordService.findByProductId(sn);
	        	if (qcRecordList.isEmpty()) {
					EIPResponse eipResponseErr = new EIPResponse();
					eipResponseErr.setResult(1);
					eipResponseErr.setMessage("NYTEST record not found");
					return com.alibaba.fastjson.JSON.toJSONString(eipResponseErr);
				}
    			for (QcRecord qcRecord : qcRecordList) {
    				String station = qcRecord.getStationCode();
    				System.err.println("station="+station);
    				if(qcRecord.getResult()==2)continue;
    				if (!(station.equals("90"))) continue;
    				AirboxQcToEip  qcItemToEip = new AirboxQcToEip();
    				qcItemToEip.setSn(sn);
    				qcItemToEip.setTestType(qccategory);
    				Integer qcRecordId = qcRecord.getId();
    				System.err.println("qcrecordid="+qcRecordId);
    				List<QcRecordItem> qcRecordItems = qcRecordItemService.getItemByQcRecordId(qcRecordId);					
    				qcItemToEip.setQcRecordItems(getQcEipItemDetail(qcRecordItems));
    				qcEipList.add(qcItemToEip);
	        	
    			}
	        }
	        if (qccategory.equals("HJTEST")) {
	        	List<QcRecord> qcRecordList = qcRecordService.findByProductId(sn);
	        	if (qcRecordList.isEmpty()) {
					EIPResponse eipResponseErr = new EIPResponse();
					eipResponseErr.setResult(1);
					eipResponseErr.setMessage("HJTEST record not found");
					return com.alibaba.fastjson.JSON.toJSONString(eipResponseErr);
				}
    			for (QcRecord qcRecord : qcRecordList) {
    				String station = qcRecord.getStationCode();
    				System.err.println("station="+station);
    				if(qcRecord.getResult()==2)continue;
    				if (!(station.equals("41") || station.equals("42"))) continue;
    				AirboxQcToEip  qcItemToEip = new AirboxQcToEip();
    				qcItemToEip.setSn(sn);
    				qcItemToEip.setTestType(qccategory);
    				Integer qcRecordId = qcRecord.getId();
    				System.err.println("qcrecordid="+qcRecordId);
    				List<QcRecordItem> qcRecordItems = qcRecordItemService.getItemByQcRecordId(qcRecordId);					
    				qcItemToEip.setQcRecordItems(getQcEipItemDetail(qcRecordItems));
    				qcEipList.add(qcItemToEip);
	        	
    			}
			}
	        eipResponse.setQcItemToEipList(qcEipList);
			eipResponse.setResult(0);
			eipResponse.setMessage("success");
			return com.alibaba.fastjson.JSON.toJSONString(eipResponse);
		}
		if (!(wbs.isEmpty()) && sn.isEmpty()) {
			String categorytype= wbs.substring(10, 12);
			System.err.println("category="+categorytype);
			int category = Integer.parseInt(categorytype);
			EIPResponse eipResponse = new EIPResponse();
			ArrayList<AirboxQcToEip> qcEipList = new ArrayList<AirboxQcToEip>();
			if (qccategory.equals("JXTEST")) {   	
	        	if (category==27 || category==28 || category==29) {
	        		List<ProductPlanBreaker> productPlanBreakers= productPlanBreakerService.findListByWbs(wbs);
	        		if(productPlanBreakers.isEmpty()){
	        			EIPResponse eipResponseErr = new EIPResponse();
						eipResponseErr.setResult(1);
						eipResponseErr.setMessage("DQC Breaker not found");
						return com.alibaba.fastjson.JSON.toJSONString(eipResponseErr);
	        		}
	        		for (ProductPlanBreaker productPlanBreaker : productPlanBreakers) {
	        			System.err.println("productplanBreker="+productPlanBreaker.getCode());
	        			List<QcRecord> qcRecordList1 = qcRecordService.findByProductId(productPlanBreaker.getCode());
						for (QcRecord qcRecord : qcRecordList1) {
							
		    				String station = qcRecord.getStationCode();
		    				System.err.println("station="+station);
		    				if(qcRecord.getResult()==2)continue;
		    				if (!(station.equals("115"))) continue;
		    				String breakerSerialCodeString = productPlanBreaker.getSerialCode();
		    				String switchgearSerialCode = breakerSerialCodeString.replace("3010", "3020");
		    				ProductPlanSwitchgear switchgear = productPlanSwitchgearService.findBySN(switchgearSerialCode);
		    				if (switchgear==null) {
								System.out.println("productplanbreaker is code="+productPlanBreaker.getCode());
								System.out.println("switchgear not found");
							}
		    				AirboxQcToEip  qcItemToEip = new AirboxQcToEip();
		    				qcItemToEip.setSn(switchgear.getCode());
		    				qcItemToEip.setTestType(qccategory);
		    				Integer qcRecordId = qcRecord.getId();
		    				System.err.println("qcrecordid="+qcRecordId);
		    				List<QcRecordItem> qcRecordItems = qcRecordItemService.getItemByQcRecordId(qcRecordId);					
		    				qcItemToEip.setQcRecordItems(getQcEipItemDetail(qcRecordItems));
		    				qcEipList.add(qcItemToEip);
		    				
		    			} 
					}
					
	        	}else {
	        		List<ProductPlanSwitchgear> productPlanSwitchgears = productPlanSwitchgearService.findByWbs(wbs);
	        		if(productPlanSwitchgears.isEmpty()) {
	        			EIPResponse eipResponseErr = new EIPResponse();
						eipResponseErr.setResult(1);
						eipResponseErr.setMessage("JXTEST switchgear not found");
						return com.alibaba.fastjson.JSON.toJSONString(eipResponseErr);
	        		}
	        		for (ProductPlanSwitchgear productPlanSwitchgear : productPlanSwitchgears) {
	        			
						String switchgearCode = productPlanSwitchgear.getCode();
						List<QcRecord> qcRecordList = qcRecordService.findByProductId(switchgearCode);
						for (QcRecord qcRecord : qcRecordList) {
							String station = qcRecord.getStationCode();
		    				System.err.println("station="+station);
		    				if(qcRecord.getResult()==2)continue;
		    				if (!(station.equals("15") || station.equals("65"))) continue;
		    				AirboxQcToEip  qcItemToEip = new AirboxQcToEip();
		    				qcItemToEip.setSn(switchgearCode);
		    				qcItemToEip.setTestType(qccategory);
		    				Integer qcRecordId = qcRecord.getId();
		    				System.err.println("qcrecordid="+qcRecordId);
		    				List<QcRecordItem> qcRecordItems = qcRecordItemService.getItemByQcRecordId(qcRecordId);					
		    				qcItemToEip.setQcRecordItems(getQcEipItemDetail(qcRecordItems));
		    				qcEipList.add(qcItemToEip);
						}
					}
				}

			}
			if (qccategory.equals("NYTEST")) {
				List<ProductPlanSwitchgear> productPlanSwitchgears = productPlanSwitchgearService.findByWbs(wbs);
        		if(productPlanSwitchgears.isEmpty()) {
        			EIPResponse eipResponseErr = new EIPResponse();
					eipResponseErr.setResult(1);
					eipResponseErr.setMessage("NYTEST switchgear not found");
					return com.alibaba.fastjson.JSON.toJSONString(eipResponseErr);
        		}
        		for (ProductPlanSwitchgear productPlanSwitchgear : productPlanSwitchgears) {
        			
					String switchgearCode = productPlanSwitchgear.getCode();
					List<QcRecord> qcRecordList = qcRecordService.findByProductId(switchgearCode);
					for (QcRecord qcRecord : qcRecordList) {
						String station = qcRecord.getStationCode();
	    				System.err.println("station="+station);
	    				if(qcRecord.getResult()==2)continue;
	    				if (!(station.equals("90"))) continue;
	    				AirboxQcToEip  qcItemToEip = new AirboxQcToEip();
	    				qcItemToEip.setSn(switchgearCode);
	    				qcItemToEip.setTestType(qccategory);
	    				Integer qcRecordId = qcRecord.getId();
	    				System.err.println("qcrecordid="+qcRecordId);
	    				List<QcRecordItem> qcRecordItems = qcRecordItemService.getItemByQcRecordId(qcRecordId);					
	    				qcItemToEip.setQcRecordItems(getQcEipItemDetail(qcRecordItems));
	    				qcEipList.add(qcItemToEip);
					}
        	
			
        		}
			}
			if (qccategory.equals("HJTEST")) {
				List<ProductPlanSwitchgear> productPlanSwitchgears = productPlanSwitchgearService.findByWbs(wbs);
        		if(productPlanSwitchgears.isEmpty()) {
        			EIPResponse eipResponseErr = new EIPResponse();
					eipResponseErr.setResult(1);
					eipResponseErr.setMessage("HJTEST switchgear not found");
					return com.alibaba.fastjson.JSON.toJSONString(eipResponseErr);
        		}
        		for (ProductPlanSwitchgear productPlanSwitchgear : productPlanSwitchgears) {
        			
					String switchgearCode = productPlanSwitchgear.getCode();
					List<QcRecord> qcRecordList = qcRecordService.findByProductId(switchgearCode);
					for (QcRecord qcRecord : qcRecordList) {
						String station = qcRecord.getStationCode();
	    				System.err.println("station="+station);
	    				if(qcRecord.getResult()==2)continue;
	    				if (!(station.equals("41") || station.equals("42")) ) continue;
	    				AirboxQcToEip  qcItemToEip = new AirboxQcToEip();
	    				qcItemToEip.setSn(switchgearCode);
	    				qcItemToEip.setTestType(qccategory);
	    				Integer qcRecordId = qcRecord.getId();
	    				System.err.println("qcrecordid="+qcRecordId);
	    				List<QcRecordItem> qcRecordItems = qcRecordItemService.getItemByQcRecordId(qcRecordId);					
	    				qcItemToEip.setQcRecordItems(getQcEipItemDetail(qcRecordItems));
	    				qcEipList.add(qcItemToEip);
					}
        	
			
        		}
			}
			eipResponse.setQcItemToEipList(qcEipList);
			eipResponse.setResult(0);
			eipResponse.setMessage("success");
			return com.alibaba.fastjson.JSON.toJSONString(eipResponse);
		}
		
		EIPResponse eipResponse = new EIPResponse();
		eipResponse.setMessage("Mismatch");
		return com.alibaba.fastjson.JSON.toJSONString(eipResponse);
				
	}
	
	private List<QcEipItemDetail> getQcEipItemDetail(List<QcRecordItem> qcRecordItems) {
		ArrayList<QcEipItemDetail> retList=new ArrayList<QcEipItemDetail> ();
		for(QcRecordItem item:qcRecordItems) {
			QcEipItemDetail retItemDetail=new QcEipItemDetail();
			retItemDetail.setRecordId(item.getRecordId());
			retItemDetail.setRecordName(item.getRecordName());
			retItemDetail.setRecordValue(item.getRecordValue());
			retList.add(retItemDetail);
		}
		return retList;
	}
	
	
	
	
	
	
}
