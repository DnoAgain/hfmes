package com.proiot.webservice;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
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
import com.proiot.exchange.domain.MesProductStart;
import com.proiot.exchange.domain.MesProductStep;
import com.proiot.exchange.service.impl.MesProductStartServiceImpl;
import com.proiot.qc.domain.ProductQcRemark;
import com.proiot.qc.service.impl.ProductQcRemarkServiceImpl;
import com.proiot.work.domain.MesIssue;
import com.proiot.work.service.impl.MesIssueServiceImpl;
import com.proiot.webservice.NcList;
@Configuration
public class SAPWebservice {
	//@Autowired
	private RestTemplate springRestTemplate;
  
	
	@Value(value = "remoteCompleteUrl")
	private String remoteCompleteUrl;
	
	@Value(value = "remoteQualityUrl")
	private String remoteQualityUrl;
	
	@Value(value = "remoteDocumentUrl")
	private String remoteDocumentUrl;
	
	//@Value(value = "sendProductStartUrl")
	private String sendProductStartUrl;
	
	//@Value(value = "sendProductStepUrl")
	String sendProductStepUrl;
	//@Value(value = "sendProductQcUrl")
	String sendProductQcUrl;
	
	

	@Autowired
	private MesProductStartServiceImpl  mesProductStartService;
	
	@Autowired
	private ProductQcRemarkServiceImpl  productQcService;

	
	public SAPWebservice(){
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
	@Value(value="remoteSAPFactory")
	private String remoteSAPFactory;
	@Value(value = "remoteSAPUser")
	private String remoteSAPUser;
	@Value(value = "remoteSAPPassword")
	private String remoteSAPPassword;
	/***date YYYY-MM-DD  **/
	@Value(value = "remoteFrameWBSTodoUrl")
	private String remoteFrameWBSTodoUrl;
	public WBSResponse  readWBSFrom( String requestStartDate,String requestEndDate) {
		if(StringUtils.isBlank(remoteFrameWBSTodoUrl) ||remoteFrameWBSTodoUrl.equalsIgnoreCase("NULL")) {
			WBSResponse rep=new WBSResponse();
			rep.setCode("0");
			rep.setMessage("OK");
			return rep;
		}

		WBSRequest jsonRequest =new WBSRequest();
		/**1020 默勒，1350 长江**/
		jsonRequest.setSite(remoteSAPFactory);
		jsonRequest.setResource("DEFAULT");
		jsonRequest.setRequeststartDate(requestStartDate);
		jsonRequest.setRequestendDate(requestEndDate);
		jsonRequest.setWbs("");
		String s=JSON.toJSONString(jsonRequest);
		System.out.println("ready s="+s);
		HttpHeaders headers= new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Basic " + Base64Utils.encodeToString((remoteSAPUser+":"+remoteSAPPassword).getBytes()));

		HttpEntity<String> entity=new HttpEntity<String>(s,headers);
		//String sret= springRestTemplate.postForObject(remoteWBSTodoUrl  , entity,String.class);
		//System.out.println("sret="+sret);
		System.out.println("getWBS url="+remoteFrameWBSTodoUrl );
		ResponseEntity<WBSResponse> rep=springRestTemplate.postForEntity(remoteFrameWBSTodoUrl , entity, WBSResponse.class);
		WBSResponse wbsret=rep.getBody();
	    return wbsret;
		
	}
	
	@Value(value = "remoteBreakerWBSTodoUrl")
	private String remoteBreakerWBSTodoUrl;
	public WBSResponse  readBreakerWBSFrom( String requestStartDate,String requestEndDate) {
		if(StringUtils.isBlank(remoteBreakerWBSTodoUrl ) ||remoteBreakerWBSTodoUrl.equalsIgnoreCase("NULL")) {
			WBSResponse rep=new WBSResponse();
			rep.setCode("0");
			rep.setMessage("OK");
			return rep;
		}
		WBSRequest jsonRequest =new WBSRequest();
		/**1020 默勒，1350 长江**/
		jsonRequest.setSite(remoteSAPFactory);
		jsonRequest.setResource("DEFAULT");
		jsonRequest.setRequeststartDate(requestStartDate);
		jsonRequest.setRequestendDate(requestEndDate);
		jsonRequest.setWbs("");
		String s=JSON.toJSONString(jsonRequest);
		System.out.println("ready s="+s);
		HttpHeaders headers= new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Basic " + Base64Utils.encodeToString((remoteSAPUser+":"+remoteSAPPassword).getBytes()));

		HttpEntity<String> entity=new HttpEntity<String>(s,headers);
		//String sret= springRestTemplate.postForObject(remoteWBSTodoUrl  , entity,String.class);
		//System.out.println("sret="+sret);
		ResponseEntity<WBSResponse> rep=springRestTemplate.postForEntity(remoteBreakerWBSTodoUrl , entity, WBSResponse.class);
		WBSResponse wbsret=rep.getBody();

		
		
	    return wbsret;
		
	}
	
	
public void readBOMFrom() {
		
		String  url="http://172.88.2.71:50000/daqowebservice/rest/shopOrderDetailService_CTCX/shopOrderDetailService_CtcxLOG";
			
		BomRequest jsonRequest =new BomRequest();
		/**1020 默勒，1350 长江**/
		jsonRequest.setSite("1030");
		jsonRequest.setResource("DEFAULT");
		jsonRequest.setRequeststartDate("2023-01-04");
		jsonRequest.setRequestendDate("2023-01-06");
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
		headers.set("Authorization", "Basic " + Base64Utils.encodeToString((remoteSAPUser+":"+remoteSAPPassword).getBytes()));

		HttpEntity<String> entity=new HttpEntity<String>(s,headers);
		String sret= springRestTemplate.postForObject(url  , entity,String.class);
		System.out.println("sret="+sret);
	      
		
	}
@Value(value = "returnInvokeUrl")
private String returnInvokeUrl;
public void returnInvoke(String handle,String code ,String message) {
	
	if(StringUtils.isBlank(remoteCompleteUrl ) ||remoteCompleteUrl.equalsIgnoreCase("NULL")) {
		SAPResponse rep=new SAPResponse();
		rep.setCode("0");
		rep.setMessage("OK");
		
	}
	InvokeReturn jsonRequest =new InvokeReturn();
	ItemResult[] resultList=new ItemResult[1];
	ItemResult item= new ItemResult();
	item.setCode(code);
	item.setMessage(message);
	item.setHandle(handle);
	resultList[0]=item;
	jsonRequest.setResultList(resultList);
	
	
	String s=JSON.toJSONString(jsonRequest);
	System.out.println("ready s="+s);
	HttpHeaders headers= new HttpHeaders();
	headers.setContentType(MediaType.APPLICATION_JSON);
	headers.set("Authorization", "Basic " + Base64Utils.encodeToString((remoteSAPUser+":"+remoteSAPPassword).getBytes()));

	HttpEntity<String> entity=new HttpEntity<String>(s,headers);
	String sret= springRestTemplate.postForObject(returnInvokeUrl  , entity,String.class);
	System.out.println("sret="+sret);
      
	
}



	public String getRemoteFrameWBSTodoUrl() {
		return remoteFrameWBSTodoUrl;
	}



	public void setremoteFrameWBSTodoUrl(String remoteWBSTodoUrl) {
		this.remoteFrameWBSTodoUrl = remoteWBSTodoUrl;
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
	@Autowired
	MesIssueServiceImpl mesIssueService;
	public SAPResponse sendStartEnd(String startEnd,String sn,String swCode,String wbs,String operation,String lineNo) {
		
		if(StringUtils.isBlank(remoteCompleteUrl ) ||remoteCompleteUrl.equalsIgnoreCase("NULL")) {
			SAPResponse rep=new SAPResponse();
			rep.setCode("0");
			rep.setMessage("OK");
			return rep;
		}
		
		StartCompleteRequest item= new StartCompleteRequest();
		item.setQty("1");
		item.setUser("ME_USER");
		
		//item.setStatus("start");
		//item.setStatus("end");
		item.setStatus(startEnd);
		//item.setResource("583-054-1350");
		item.setResource(lineNo);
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
		System.out.println("remoteCompleteUrl="+remoteCompleteUrl);
		//SAPResponse rep= springRestTemplate.postForObject(remoteCompleteUrl  , entity,SAPResponse.class);
		ResponseEntity<SAPResponse> rep= springRestTemplate.postForEntity(remoteCompleteUrl  , entity,SAPResponse.class);
		System.out.println("sap start or end response="+rep.getBody().getCode() +","+rep.getBody().getMessage());
		if(!rep.getBody().getCode().equalsIgnoreCase("0")) {
			MesIssue issue=new MesIssue();
			issue.setCode(swCode);
			issue.setWbs(wbs);
			issue.setSn(sn);
			issue.setNameCn(rep.getBody().getMessage());
			issue.setNameEn(rep.getBody().getCode());
			issue.setCreateBy("SAPMES");
			/**indicate start or end  ,20230711, clark**/
			issue.setUpdateBy(startEnd);
			mesIssueService.addMesIssue(issue);
		}
		return rep.getBody();
	      
		
	}
	
	
	
	public SAPResponse sendQualityRequest(String resource, String sn, String swCode, String wbs,String value, String group, String parameter) {
		if(StringUtils.isBlank(remoteQualityUrl) ||remoteQualityUrl.equalsIgnoreCase("NULL")) {
			SAPResponse rep=new SAPResponse();
			rep.setCode("0");
			rep.setMessage("OK");
			return rep;
		}
		
		QualityRequest qitem= new QualityRequest();
		qitem.setSite("1350");
		qitem.setResource(resource);
		qitem.setSfc(sn);
		qitem.setOperation("PA302");
		
		Parameters param[] = new Parameters[1];
		Parameters item1 = new Parameters();
		item1.setGroup(group);
		item1.setParameter(parameter);
		item1.setType("B");
		item1.setValue(value);
		param[0] = item1;
		qitem.setParameters(param);
		
		NcList param1[] = new NcList[1];
		NcList item2 = new NcList();
		item2.setNcCode("");
		item2.setQty("");
		param1[0] = item2;
		qitem.setNcList(param1);
		
		String s=JSON.toJSONString(qitem);
		System.out.println("ready s="+s);
		HttpHeaders headers= new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Basic " + Base64Utils.encodeToString("me_user:Init1234".getBytes()));
		
		HttpEntity<String> entity=new HttpEntity<String>(s,headers);
		System.out.println("remoteQualityUrl="+ remoteQualityUrl);
		ResponseEntity<SAPResponse> rep= springRestTemplate.postForEntity(remoteQualityUrl, entity,SAPResponse.class);
		if(!rep.getBody().getCode().equalsIgnoreCase("0")) {
			MesIssue issue=new MesIssue();
			issue.setCode(swCode);
			issue.setWbs(wbs);
			issue.setSn(sn);
			issue.setNameCn(rep.getBody().getMessage());
			issue.setNameEn(rep.getBody().getCode());
			issue.setCreateBy("SAPMES");
			mesIssueService.addMesIssue(issue);
		}		
		
		return rep.getBody();
	      
			
	}
	
	
	public SAPResponse sendBreakerQualityRequest(String resource, String group, String parameter, String sn, String value) {
		if(StringUtils.isBlank(remoteQualityUrl) ||remoteQualityUrl.equalsIgnoreCase("NULL")) {
			SAPResponse rep=new SAPResponse();
			rep.setCode("0");
			rep.setMessage("OK");
			return rep;
		}
		
		QualityRequest qitem= new QualityRequest();
		qitem.setSite("1350");
		qitem.setResource(resource);
		qitem.setSfc(sn);
		qitem.setOperation("PA301");
		
		Parameters param[] = new Parameters[1];
		Parameters item1 = new Parameters();
		item1.setGroup(group);
		item1.setParameter(parameter);
		item1.setType("B");
		item1.setValue(value);
		param[0] = item1;
		qitem.setParameters(param);
		
		NcList param1[] = new NcList[1];
		NcList item2 = new NcList();
		item2.setNcCode("");
		item2.setQty("");
		param1[0] = item2;
		qitem.setNcList(param1);
		
		String s=JSON.toJSONString(qitem);
		System.out.println("ready s="+s);
		HttpHeaders headers= new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Basic " + Base64Utils.encodeToString("me_user:Init1234".getBytes()));
		
		HttpEntity<String> entity=new HttpEntity<String>(s,headers);
		System.out.println("remoteQualityUrl="+ remoteQualityUrl);
		ResponseEntity<SAPResponse> rep= springRestTemplate.postForEntity(remoteQualityUrl, entity,SAPResponse.class);
		
		
		return rep.getBody();
	      
			
	}
	
	public DocumentWSResponse sendFirstCircuit(String wbs) {
		
		if(StringUtils.isBlank(remoteDocumentUrl) ||remoteDocumentUrl.equalsIgnoreCase("NULL")) {
			DocumentWSResponse rep=new DocumentWSResponse();
			rep.setCode("0");
			rep.setMessage("OK");
			return rep;
		}
		
		DocumentWSRequest item = new DocumentWSRequest();
		item.setSite("1350");
		item.setKeyValue("P016");
		RequestList param[] = new RequestList[1];
		RequestList item1 = new RequestList();
		item1.setWbs(wbs);
		param[0] = item1;
		item.setRequestList(param);
		String s=JSON.toJSONString(item);
		HttpHeaders headers= new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", "Basic " + Base64Utils.encodeToString("me_user:Init1234".getBytes()));
		
		HttpEntity<String> entity=new HttpEntity<String>(s,headers);
		System.out.println("remoteDocumentUrl="+ remoteDocumentUrl);
		ResponseEntity<DocumentWSResponse> rep= springRestTemplate.postForEntity(remoteDocumentUrl, entity,DocumentWSResponse.class);
		DocumentWSResponse body = rep.getBody();
		ResultList[] resultList = body.getResultList();
		if (body.getResultList() != null && body.getResultList().length > 0 && body.getResultList()[0].getUrl() != null) {
			String url = resultList[0].getUrl();
			System.err.println("url = " + url);
		}else {
			System.err.println("resultList is NULL");
		}
		return body;
		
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
    public String getRemoteSAPFactory() {
		return remoteSAPFactory;
	}

	public void setRemoteSAPFactory(String remoteSAPFactory) {
		this.remoteSAPFactory = remoteSAPFactory;
	}

	public String getRemoteSAPUser() {
		return remoteSAPUser;
	}

	public void setRemoteSAPUser(String remoteSAPUser) {
		this.remoteSAPUser = remoteSAPUser;
	}

	public String getRemoteSAPPassword() {
		return remoteSAPPassword;
	}

	public void setRemoteSAPPassword(String remoteSAPPassword) {
		this.remoteSAPPassword = remoteSAPPassword;
	}

	public String getReturnInvokeUrl() {
		return returnInvokeUrl;
	}

	public void setReturnInvokeUrl(String returnInvokeUrl) {
		this.returnInvokeUrl = returnInvokeUrl;
	}

	public String getRemoteBreakerWBSTodoUrl() {
		return remoteBreakerWBSTodoUrl;
	}
	
	public String getRemoteQualityUrl() {
		return remoteQualityUrl;
	}
	
	

	public String getRemoteDocumentUrl() {
		return remoteDocumentUrl;
	}


	public void setRemoteDocumentUrl(String remoteDocumentUrl) {
		this.remoteDocumentUrl = remoteDocumentUrl;
	}


	public void setRemoteBreakerWBSTodoUrl(String remoteBreakerWBSTodoUrl) {
		this.remoteBreakerWBSTodoUrl = remoteBreakerWBSTodoUrl;
	}
	
	public void setRemoteQualityUrl(String remoteQualityUrl) {
		this.remoteQualityUrl = remoteQualityUrl;
	}


	public static void main(String args[]) {
    	SAPWebservice client=new SAPWebservice();
    //	client.readWBSFrom();
    	client.readBOMFrom();
    	//client.returnInvoke();
    }
}
