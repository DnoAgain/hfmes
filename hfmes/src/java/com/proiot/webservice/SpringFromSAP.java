package com.proiot.webservice;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
//import org.springframework.context.annotation.
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.ByteArrayHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.ResourceHttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.http.converter.support.AllEncompassingFormHttpMessageConverter;
import org.springframework.http.converter.xml.Jaxb2RootElementHttpMessageConverter;
import org.springframework.http.converter.xml.SourceHttpMessageConverter;
import org.springframework.util.Base64Utils;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.itextpdf.text.pdf.qrcode.CharacterSetECI;
import com.proiot.exchange.domain.MesProductQc;
import com.proiot.exchange.domain.MesProductStart;
import com.proiot.exchange.domain.MesProductStep;
import com.proiot.exchange.service.impl.MesProductStartServiceImpl;

import com.proiot.qc.domain.ProductQcRemark;
import com.proiot.qc.service.impl.ProductQcRemarkServiceImpl;

import com.proiot.work.domain.MesIssue;

public class SpringFromSAP {
	//@Autowired
	private RestTemplate springRestTemplate;

	//@Value(value = "remoteWBSTodoUrl")
	private String remoteWBSTodoUrl;
	
	//@Value(value = "remoteWBSTodoDateUrl")
	private String remoteWBSTodoDateUrl;
	
	//@Value(value = "localWBSTodoDateUrl")
	private String localWBSTodoDateUrl;
  
	
	//@Value(value = "remoteCompleteUrl")
	private String remoteCompleteUrl;
	
	//@Value(value = "sendProductStartUrl")
	private String sendProductStartUrl;
	
	//@Value(value = "sendProductStepUrl")
	String sendProductStepUrl;
	//@Value(value = "sendProductQcUrl")
	String sendProductQcUrl;
	//@Value(value = "getFramePlanUrl")
	String getFramePlanUrl;
	//@Value(value = "sendFrameStepUrl")
	String sendFrameStepUrl;
	

	@Autowired
	private MesProductStartServiceImpl  mesProductStartService;
	
	@Autowired
	private ProductQcRemarkServiceImpl  productQcService;

	
	public SpringFromSAP(){
		springRestTemplate =new RestTemplate();
		List<HttpMessageConverter<?>> list=new ArrayList<HttpMessageConverter<?>>();
		StringHttpMessageConverter utf8convert=new StringHttpMessageConverter(StandardCharsets.UTF_8);
		list.add(utf8convert);
		ByteArrayHttpMessageConverter bconvert=new ByteArrayHttpMessageConverter();
		list.add(bconvert);
		MappingJackson2HttpMessageConverter mjsonvonvert=new MappingJackson2HttpMessageConverter();
		list.add(mjsonvonvert);
		Jaxb2RootElementHttpMessageConverter  jaxb= new Jaxb2RootElementHttpMessageConverter();
		list.add(jaxb);
		AllEncompassingFormHttpMessageConverter econvert=new AllEncompassingFormHttpMessageConverter();
		list.add(econvert);
		SourceHttpMessageConverter sconvert= new SourceHttpMessageConverter();
		list.add(sconvert);
		ResourceHttpMessageConverter reconvert= new ResourceHttpMessageConverter();
		list.add(reconvert);
		springRestTemplate.setMessageConverters(list);
	}
	protected Logger logger ;
	@PostConstruct
	public void setLogger(){
		 logger = LoggerFactory.getLogger("controllerLogger");		 
		 logger.info("BasController is created:");

	}
	/**air box **/
	public WBSResponse readWBSFrom() {
		
		String  url="http://172.88.2.29:50000/daqowebservice/rest/qxcx/get-shopOrder";
		WBSRequest jsonRequest =new WBSRequest();
		/**1020 默勒，1350 长江**/
		jsonRequest.setSite("1350");
		jsonRequest.setResource("DEFAULT");
		//jsonRequest.setRequeststartDate("2023-03-08 00:00:00");
		//jsonRequest.setRequestendDate("2023-03-09 23:59:59");
		jsonRequest.setRequeststartDate("2023-03-22 00:00:00");
		jsonRequest.setRequestendDate("2023-03-24 23:59:59");
		jsonRequest.setWbs("");
		String s=JSON.toJSONString(jsonRequest);
		System.out.println("ready s="+s);
		HttpHeaders headers= new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Basic " + Base64Utils.encodeToString("me_user:Init1234".getBytes()));

		HttpEntity<String> entity=new HttpEntity<String>(s,headers);
		String sret= springRestTemplate.postForObject(url  , entity,String.class);
		System.out.println("sret="+sret);
		ResponseEntity<WBSResponse> rep=springRestTemplate.postForEntity(url, entity, WBSResponse.class);
		WBSResponse wbsret=rep.getBody();
		return wbsret;
	      
		
	}
	
public WBSResponse readBreakerWBSFrom() {
		
		String  url="http://172.88.2.29:50000/daqowebservice/rest/dlqcx/get-shopOrder";
		WBSRequest jsonRequest =new WBSRequest();
		/**1020 默勒，1350 长江**/
		jsonRequest.setSite("1350");
		jsonRequest.setResource("DEFAULT");
		jsonRequest.setRequeststartDate("2023-03-22 00:00:00");
		jsonRequest.setRequestendDate("2023-03-24 23:59:59");
		jsonRequest.setWbs("");
		String s=JSON.toJSONString(jsonRequest);
		System.out.println("ready s="+s);
		HttpHeaders headers= new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Basic " + Base64Utils.encodeToString("me_user:Init1234".getBytes()));

		HttpEntity<String> entity=new HttpEntity<String>(s,headers);
		String sret= springRestTemplate.postForObject(url  , entity,String.class);
		System.out.println("sret="+sret);
		ResponseEntity<WBSResponse> rep=springRestTemplate.postForEntity(url, entity, WBSResponse.class);
		WBSResponse wbsret=rep.getBody();
		return wbsret;
	      
		
	}
	
public void readBOMFrom() {
		
		String  url="http://172.88.2.29:50000/daqowebservice/rest/shopOrderDetailService_CTCX/shopOrderDetailService_CtcxLOG";
			
		BomRequest jsonRequest =new BomRequest();
		/**1020 默勒，1350 长江**/
		jsonRequest.setSite("1350");
		jsonRequest.setResource("DEFAULT");
		jsonRequest.setRequeststartDate("2023-02-01");
		jsonRequest.setRequestendDate("2023-02-16");
		jsonRequest.setWbs("");
		ShopOrder shopOrderList[]=new ShopOrder[1];
		ShopOrder item1=new ShopOrder();
		item1.setShoporder("000060001246/AA303");
		
		shopOrderList[0]=item1;
		
		jsonRequest.setShopOrderList(shopOrderList);
		String s=JSON.toJSONString(jsonRequest);
		System.out.println("ready s="+s);
		HttpHeaders headers= new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Basic " + Base64Utils.encodeToString("me_user:Init1234".getBytes()));

		HttpEntity<String> entity=new HttpEntity<String>(s,headers);
		String sret= springRestTemplate.postForObject(url  , entity,String.class);
		System.out.println("sret="+sret);
	      
		
	}

public void returnInvoke(String airboxSn) {
	
	String  url="http://172.88.2.56:50000/daqowebservice/rest/qxcx/return-shopOrder";
		
	InvokeReturn jsonRequest =new InvokeReturn();
	ItemResult[] resultList=new ItemResult[1];
	ItemResult item= new ItemResult();
	//item.setCode("0");
	item.setCode("1");
	item.setMessage("success");
	item.setHandle("QxcxRwBO:1350,"+airboxSn);
	resultList[0]=item;
	jsonRequest.setResultList(resultList);
	
	
	String s=JSON.toJSONString(jsonRequest);
	System.out.println("ready s="+s);
	HttpHeaders headers= new HttpHeaders();
	headers.setContentType(MediaType.APPLICATION_JSON);
	headers.set("Authorization", "Basic " + Base64Utils.encodeToString("me_user:Init1234".getBytes()));

	HttpEntity<String> entity=new HttpEntity<String>(s,headers);
	String sret= springRestTemplate.postForObject(url  , entity,String.class);
	System.out.println("sret="+sret);
      
	
}

public void returnBreakerInvoke(String breakerSn) {
	
	String  url="http://172.88.2.56:50000/daqowebservice/rest/dlqcx/return-shopOrder";
		
	InvokeReturn jsonRequest =new InvokeReturn();
	ItemResult[] resultList=new ItemResult[1];
	ItemResult item= new ItemResult();
	item.setCode("0");
	item.setMessage("success");
	item.setHandle("DlqcxRwBO:1350,"+breakerSn);
	resultList[0]=item;
	jsonRequest.setResultList(resultList);
	
	
	String s=JSON.toJSONString(jsonRequest);
	System.out.println("ready s="+s);
	HttpHeaders headers= new HttpHeaders();
	headers.setContentType(MediaType.APPLICATION_JSON);
	headers.set("Authorization", "Basic " + Base64Utils.encodeToString("me_user:Init1234".getBytes()));

	HttpEntity<String> entity=new HttpEntity<String>(s,headers);
	String sret= springRestTemplate.postForObject(url  , entity,String.class);
	System.out.println("sret="+sret);
      
	
}

public void sendCompleteAirbox(String startComplete,String sn,String operation) {
	
	String  url="http://172.88.2.29:50000/daqowebservice/rest/MlCtStartOrCompleteWS/MlCtStartOrComplete  ";
		
	
	StartCompleteRequest item= new StartCompleteRequest();
	item.setQty("1");
	item.setUser("ME_USER");
	
	//item.setStatus("start");
	//item.setStatus("end");
	item.setStatus(startComplete);
	item.setResource("583-054-1350");
	//item.setOperation("PA301"); breaker
	//PA302 --airbox
	item.setOperation(operation);
	//item.setSfc("000060001307/3001/001");
	item.setSfc(sn);
	item.setSite("1350");
	
	String s=JSON.toJSONString(item);
	System.out.println("ready s="+s);
	HttpHeaders headers= new HttpHeaders();
	headers.setContentType(MediaType.APPLICATION_JSON);
	headers.set("Authorization", "Basic " + Base64Utils.encodeToString("me_user:Init1234".getBytes()));

	HttpEntity<String> entity=new HttpEntity<String>(s,headers);
	String sret= springRestTemplate.postForObject(url  , entity,String.class);
	System.out.println("sret="+sret);
      
	
}

	public void sendAirBoxQuality() {
		
		
		String  url="http://172.88.2.29:50000/daqowebservice/rest/logDCNCByEquipmentJsonRequest/logDCNCByEquipmentJsonCT";
		
		
		QualityRequest item= new QualityRequest();
		
		item.setSite("1350");
		item.setResource("CQ-EV07");
		item.setProduct("");
		item.setSfc("60204973/2000/001");
		item.setOperation("PA403");
		
		Parameters param[] = new Parameters[1];
		Parameters item1 = new Parameters();
		item1.setGroup("CQ-EV07001_01");
		item1.setParameter("CQ-EV07001-001");
		item1.setType("N");
		item1.setValue("11");
		param[0] = item1;
		item.setParameters(param);
		
		NcList param1[] = new NcList[1];
		NcList item2 = new NcList();
		item2.setNcCode("");
		item2.setQty("");
		param1[0] = item2;
		item.setNcList(param1);
		
		
		String s=JSON.toJSONString(item);
		System.out.println("ready s="+s);
		HttpHeaders headers= new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Basic " + Base64Utils.encodeToString("me_user:Init1234".getBytes()));

		HttpEntity<String> entity=new HttpEntity<String>(s,headers);
		String sret= springRestTemplate.postForObject(url  , entity,String.class);
		System.out.println("sret="+sret);
	}
	
	

	public String getRemoteWBSTodoUrl() {
		return remoteWBSTodoUrl;
	}



	public void setRemoteWBSTodoUrl(String remoteWBSTodoUrl) {
		this.remoteWBSTodoUrl = remoteWBSTodoUrl;
	}



		
		

	public String removeEscape(String s) {
		s = s.substring(1);
		s = s.substring(0, s.length() - 1);
		logger.debug("trim s=" + s);
		s = s.replaceAll("\\\\", "");
		return s;
	}

	public String getRemoteCompleteUrl() {
		return remoteCompleteUrl;
	}



	public void setRemoteCompleteUrl(String remoteCompleteUrl) {
		this.remoteCompleteUrl = remoteCompleteUrl;
	}



	public String getRemoteWBSTodoDateUrl() {
		return remoteWBSTodoDateUrl;
	}

	public void setRemoteWBSTodoDateUrl(String remoteWBSTodoDateUrl) {
		this.remoteWBSTodoDateUrl = remoteWBSTodoDateUrl;
	}

	public String getLocalWBSTodoDateUrl() {
		return localWBSTodoDateUrl;
	}

	public void setLocalWBSTodoDateUrl(String localWBSTodoDateUrl) {
		this.localWBSTodoDateUrl = localWBSTodoDateUrl;
	}

	public String getSendProductStartUrl() {
		return sendProductStartUrl;
	}

	public void setSendProductStartUrl(String sendProductStartUrl) {
		this.sendProductStartUrl = sendProductStartUrl;
	}

	public String getSendProductStepUrl() {
		return sendProductStepUrl;
	}

	public void setSendProductStepUrl(String sendProductStepUrl) {
		this.sendProductStepUrl = sendProductStepUrl;
	}

	public String getSendProductQcUrl() {
		return sendProductQcUrl;
	}

	public void setSendProductQcUrl(String sendProductQcUrl) {
		this.sendProductQcUrl = sendProductQcUrl;
	}

	

	

	private String formateDate(Date date) {
		SimpleDateFormat sdf3=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		return sdf3.format(date);
	}

	

	
	
	
	public String getFramePlan(String factoryId, String StartTime, String EndTime) {
		String s="";
		String requestUrl=getFramePlanUrl+"?StartTime=" + StartTime+ "&EndTime="+EndTime 
				 +"&FactoryNo=1";
				
		logger.debug("getFramePlan :" + requestUrl);
		try {
			
			JSONObject json=springRestTemplate.getForEntity(requestUrl, JSONObject.class).getBody();
			
		    
		    System.out.println("ret json status="+json.toString());
		    
		}catch(Exception e ) {
			 e.printStackTrace();
			 s="NETWORKFAILED";
		}
		
		return s;
		
	}

	public String getGetFramePlanUrl() {
		return getFramePlanUrl;
	}

	public String getSendFrameStepUrl() {
		return sendFrameStepUrl;
	}

	public void setGetFramePlanUrl(String getFramePlanUrl) {
		this.getFramePlanUrl = getFramePlanUrl;
	}

	public void setSendFrameStepUrl(String sendFrameStepUrl) {
		this.sendFrameStepUrl = sendFrameStepUrl;
	}

	public String sendFrameStep(String factoryId, String sn, String StartTime, String EndTime) {
		String s="";
		logger.debug("send product start sendProductStepUrl :" + sendProductStepUrl +","+factoryId);
		try {
			
			
			JSONObject postData = new JSONObject();
			postData.put("sn", sn);
			
			postData.put("StartTime", StartTime);
			postData.put("EndTime", EndTime);
			
			
			
		    JSONObject json=springRestTemplate.postForEntity(sendProductStepUrl, postData, JSONObject.class).getBody();
		    System.out.println("ret json status="+json.toString());
		    
		}catch(Exception e ) {
			 e.printStackTrace();
			 s="NETWORKFAILED";
		}
		
		return s;
		
	}
	/***add by clark 20190726***/
	/*public String sendProductCabinetQcToMES(String factoryId,  ProductCabinetQc qcDetail, String qcStationCode, String qcStaffNo) {
		String s="OK";
		ProductQcRemark qcRemark=productQcService.getByProductPlanCabinetId(qcDetail.getProductPlanCabinetId());
		if(qcRemark==null) {
			qcRemark=new ProductQcRemark();
		}
		try {
			
			
			JSONObject postData = new JSONObject();
			postData.put("sn", qcDetail.getCode());
			postData.put("date", formateDate(new Date()));
			if(qcStationCode==null) {
				postData.put("qcStation", "GD01");
			}else {
				postData.put("qcStation", qcStationCode);
			}
			
			//postData.put("qcWorker", "邓方");
			postData.put("staffNo", qcStaffNo);
			
			JSONArray jsonArray = new JSONArray();
			
			jsonArray=getQcItems(jsonArray,qcDetail.getCode(),qcDetail,qcRemark);
			
			postData.put("items", jsonArray);
			System.out.println("send qc source="+postData.toJSONString());
		    JSONObject json=springRestTemplate.postForEntity(sendProductQcUrl, postData, JSONObject.class).getBody();
		    System.out.println("ret json status="+json.toString());
		    
		}catch(Exception e ) {
			 e.printStackTrace();
			 s="NETWORKFAILED";
		}
		
		return s;
		
	}
    public JSONArray getQcItems(JSONArray jsonArray,String sn, ProductCabinetQc qcDetail,ProductQcRemark qcRemark) {
		
		return QcUtil.getQcItems(jsonArray, sn, qcDetail,qcRemark);
	}*/
	public Date getDateFromSAP(String dateStr) {
		 if(StringUtils.isBlank(dateStr))return null;
		 dateStr= dateStr.replace("T" , " " );
		 dateStr= dateStr.replace("Z" , "" );
		 dateStr=dateStr.replaceFirst("00", "01");
		System.out.println("dateStr="+dateStr);
		 SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss",Locale.CHINA);
		 try {
			return  sdf.parse(dateStr);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 return null;
		
	}
    public static void main(String args[]) {
    	SpringFromSAP client=new SpringFromSAP();
    	client.sendAirBoxQuality();
//   	WBSResponse wret= 	client.readWBSFrom();
//    WBSResponse wret= 	client.readBreakerWBSFrom();
   	/*if(wret.getCode().equalsIgnoreCase("0")) {
    		ShopOrder[] list=wret.getShopOrderList();
    		for(ShopOrder item:list) {
    			System.out.println("item:"+item.getWbsname()+","+item.getWbs()+","+item.getSfc() +","+item.getShoporder() +","+item.getZcpdl()+","+item.getSpecification()+","+item.getPlannedStartDate()+","+item.getPlannedEndDate());
    		}
    	}*/
   // 	client.readBOMFrom();
   	//client.returnInvoke();
   	 client.returnBreakerInvoke("000061482379/3010/001");
//   	client.sendCompleteAirbox("end","000060204844/3020/001","PA302");
   // 	client.sendCompleteAirbox("end","000060204844/3010/001","PA301");
    	//SAPWebservice sapclient=new SAPWebservice ();
    	//SAPResponse rep=sapclient.sendStartEnd("start", "000060204845/3010/001", "PA301");
    	//System.out.println(rep.getCode()+","+rep.getMessage());
    }
}
