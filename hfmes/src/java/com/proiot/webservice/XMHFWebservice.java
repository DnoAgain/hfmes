package com.proiot.webservice;

import java.net.ConnectException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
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
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.ByteArrayHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.ResourceHttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.http.converter.support.AllEncompassingFormHttpMessageConverter;
import org.springframework.http.converter.xml.Jaxb2RootElementHttpMessageConverter;
import org.springframework.http.converter.xml.SourceHttpMessageConverter;
import org.springframework.util.Base64Utils;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itextpdf.text.pdf.qrcode.CharacterSetECI;
import com.proiot.exchange.domain.MesProductStart;
import com.proiot.exchange.domain.MesProductStep;
import com.proiot.exchange.service.impl.MesProductStartServiceImpl;
import com.proiot.mes.megure.WbsResponse;
import com.proiot.qc.domain.ProductQcRemark;
import com.proiot.qc.service.impl.ProductQcRemarkServiceImpl;
import com.proiot.work.domain.MesIssue;
import com.proiot.work.service.impl.MesIssueServiceImpl;
import com.proiot.webservice.HFEndCompleteRequest.ITOrder;
import com.proiot.webservice.HFEndCompleteRequest.Item;

import com.proiot.webservice.NcList;
import java.util.Collections;
import java.util.Arrays;


import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.security.cert.X509Certificate;
import org.springframework.web.client.RestTemplate;

@Configuration
public class XMHFWebservice {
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

	
	public XMHFWebservice(){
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
	
	private String remoteFrameWBSTodoUrl;
	
	
	@Value(value = "remoteBreakerWBSTodoUrl")
	private String remoteBreakerWBSTodoUrl;
	public String  readWBSFromHF( String wbs) {
		if(StringUtils.isBlank(remoteBreakerWBSTodoUrl ) ||remoteBreakerWBSTodoUrl.equalsIgnoreCase("NULL")) {
			
            return "failed";
		}
		HFWBSRequest jsonRequest =new HFWBSRequest();
		jsonRequest.setWerks(remoteSAPFactory);
		jsonRequest.setIvLan("1");
		jsonRequest.setIvAps("X");
		HFWBSRequest.Item item = new HFWBSRequest.Item();
		item.setValue(wbs);

		HFWBSRequest.ItemList itemList = new HFWBSRequest.ItemList();
		itemList.addItem(item);              // 添加工单到列表
		jsonRequest.setItOrder(itemList);    // 设置工单列表
		
		try {
			//String s=JSON.toJSONString(jsonRequest);
			ObjectMapper mapper = new ObjectMapper();
	        String s = mapper.writeValueAsString(jsonRequest);
			System.out.println("ready sap s="+s+",url="+remoteBreakerWBSTodoUrl+",user="+remoteSAPUser+",password="+remoteSAPPassword);
			
			HttpHeaders headers= new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.set("Authorization", "Basic " + Base64Utils.encodeToString((remoteSAPUser+":"+remoteSAPPassword).getBytes()));
			HttpEntity<String> entity=new HttpEntity<String>(s,headers);
			
			// 配置忽略 SSL 证书验证
	        SSLContext sslContext = SSLContext.getInstance("TLS");
	        TrustManager[] trustAllCerts = new TrustManager[] {
	            new X509TrustManager() {
	                public X509Certificate[] getAcceptedIssuers() { return null; }
	                public void checkClientTrusted(X509Certificate[] certs, String authType) {}
	                public void checkServerTrusted(X509Certificate[] certs, String authType) {}
	            }
	        };
	        sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

	        // 创建 HttpClient 并设置 SSLContext
	        CloseableHttpClient httpClient = HttpClients.custom().setSSLContext(sslContext).build();
	        HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);

	        // 使用无参构造函数创建 RestTemplate 并设置请求工厂
	        RestTemplate springRestTemplate = new RestTemplate();
	        springRestTemplate.setRequestFactory(requestFactory);
	        String wbsret = springRestTemplate.postForObject(remoteBreakerWBSTodoUrl, entity, String.class);
			//ResponseEntity<HFWBSResponse> rep=springRestTemplate.postForEntity(remoteBreakerWBSTodoUrl , entity, HFWBSResponse.class);
			//HFWBSResponse wbsret=rep.getBody();
		    return wbsret;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "failed";
		
	}
	
	/** read Wbs from HF Test **/
	public void readWBSFromHFTest() {	
		String  url="https://sappoq.hongfa.cn:50001/RESTAdapter/PCS/ZFMPP118?Language=E";
		HFWBSRequest jsonRequest =new HFWBSRequest();
		jsonRequest.setWerks("1220");
		jsonRequest.setIvLan("1");
		jsonRequest.setIvAps("X");
		HFWBSRequest.Item item = new HFWBSRequest.Item();
		item.setValue("10000000193");
		HFWBSRequest.ItemList itemList = new HFWBSRequest.ItemList();
		itemList.addItem(item);              // 添加工单到列表
		jsonRequest.setItOrder(itemList); 
		try {
	        ObjectMapper mapper = new ObjectMapper();
	        String s = mapper.writeValueAsString(jsonRequest);
	        System.out.println("ready s=" + s);

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);
	        headers.set("Authorization", "Basic " + Base64Utils.encodeToString("HF_TEST:abc123456".getBytes()));

	        HttpEntity<String> entity = new HttpEntity<>(s, headers);
	        
	        // 配置忽略 SSL 证书验证
	        SSLContext sslContext = SSLContext.getInstance("TLS");
	        TrustManager[] trustAllCerts = new TrustManager[] {
	            new X509TrustManager() {
	                public X509Certificate[] getAcceptedIssuers() { return null; }
	                public void checkClientTrusted(X509Certificate[] certs, String authType) {}
	                public void checkServerTrusted(X509Certificate[] certs, String authType) {}
	            }
	        };
	        sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

	        // 创建 HttpClient 并设置 SSLContext
	        CloseableHttpClient httpClient = HttpClients.custom().setSSLContext(sslContext).build();
	        HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);

	        // 使用无参构造函数创建 RestTemplate 并设置请求工厂
	        RestTemplate springRestTemplate = new RestTemplate();
	        springRestTemplate.setRequestFactory(requestFactory);
	        
	        
	        String sret = springRestTemplate.postForObject(url, entity, String.class);
	        System.out.println("sret=" + sret);
	        
	        // 解析响应
	        JsonNode jsonNode = mapper.readTree(sret);
	        // 假设JSON中有一个 "ET_ORDER" -> "item" 数组
	        JsonNode items = jsonNode.path("ET_ORDER").path("item");
	        Iterator<JsonNode> iterator = items.elements();
	        // 定义日期格式
	        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	        while (iterator.hasNext()) {
	            JsonNode itemNode = iterator.next();
	            // 只提取需要的字段
	            String orderNumber = itemNode.path("AUFNR").asText(); // 订单编号
	            int totalQuantity = itemNode.path("PSMNG").asInt(); // 总数量
	            // 动态生成的代码，假设每个项目中数量递增
	            for (int currentNumber = 1; currentNumber <= totalQuantity; currentNumber++) {
	                String sitchgerCode = orderNumber + "-" + totalQuantity + "-" + currentNumber;
	                System.out.println("生成的 Sitchger Code: " + sitchgerCode);
	            }
	            String materialNumber = itemNode.path("MATNR").asText(); // 物料编号
	            String description = itemNode.path("MAKTX").asText(); // 物料描述
	            String startTime = itemNode.path("GSTRP").asText(); // 开始日期
	            String endTime = itemNode.path("GLTRP").asText(); // 开始日期
	            // 将日期字符串转换为 Date 对象
	            Date startDate = dateFormat.parse(startTime);
	            Date endDate = dateFormat.parse(endTime);
	            // 输出或处理提取的数据
	            System.out.println("订单编号: " + orderNumber);
	            System.out.println("物料编号: " + materialNumber);
	            System.out.println("物料描述: " + description);
	            System.out.println("开始日期: " + startDate);
	            System.out.println("结束日期: " + endDate);

	        }
	    } catch (Exception e) {
	        e.printStackTrace();  // 打印完整的异常堆栈，以便分析问题
	    }
		
	}
	
	/** read Bom from HF Test **/
	public String readBOMFromHFTest(String orderCode) {
		
		String  url="https://sappop.hongfa.cn:44300/RESTAdapter/PCS/ZFMPP119";
		//String  url="https://sappoq.hongfa.cn:50001/RESTAdapter/PCS/ZFMPP119";
			
		HFBomRequest jsonRequest =new HFBomRequest();
		jsonRequest.setIV_WERKS("1220");
		jsonRequest.setIV_LAN("1"); 
        HFBomRequest.ITOrder itOrder = new HFBomRequest.ITOrder();
        HFBomRequest.Item item = new HFBomRequest.Item();
        item.setAUFNR(orderCode);
        itOrder.setItem(Collections.singletonList(item));
        jsonRequest.setIT_ORDER(itOrder);
        try {
//        	ObjectMapper mapper = new ObjectMapper();
//	        String s = mapper.writeValueAsString(jsonRequest);
        	String s=JSON.toJSONString(jsonRequest);
    		
	        System.out.println("ready s=" + s);
	        HttpHeaders headers= new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.set("Authorization", "Basic " + Base64Utils.encodeToString("HF_PCS:HFsf85%^&PCS".getBytes()));
			HttpEntity<String> entity=new HttpEntity<String>(s,headers);
			
			// 配置忽略 SSL 证书验证
	        SSLContext sslContext = SSLContext.getInstance("TLS");
	        TrustManager[] trustAllCerts = new TrustManager[] {
	            new X509TrustManager() {
	                public X509Certificate[] getAcceptedIssuers() { return null; }
	                public void checkClientTrusted(X509Certificate[] certs, String authType) {}
	                public void checkServerTrusted(X509Certificate[] certs, String authType) {}
	            }
	        };
	        sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

	        // 创建 HttpClient 并设置 SSLContext
	        CloseableHttpClient httpClient = HttpClients.custom().setSSLContext(sslContext).build();
	        HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);

	        // 使用无参构造函数创建 RestTemplate 并设置请求工厂
	        RestTemplate springRestTemplate = new RestTemplate();
	        springRestTemplate.setRequestFactory(requestFactory);
	        String wbsret = springRestTemplate.postForObject(url, entity, String.class);
	        System.out.println("bomSret="+wbsret);
	        return wbsret;
		} catch (Exception e) {
			// TODO: handle exception
			System.err.println("bom failed");
		}
		return "failed";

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
	
	
	/** Test HF End Order **/
	public String sendhfEnd(String order,String vornd,String arbpl,String user,String budat) {	
		//String  url="https://sappod.hongfa.cn:50001/RESTAdapter/PCS/ZFMPP248";		
		String  url="https://sappop.hongfa.cn:44300/RESTAdapter/PCS/ZFMPP248";		
		HFEndCompleteRequest jsonRequest =new HFEndCompleteRequest();
		jsonRequest.setIV_WERKS("1220");
		HFEndCompleteRequest.ITOrder itOrder = new HFEndCompleteRequest.ITOrder();
		HFEndCompleteRequest.Item item = new HFEndCompleteRequest.Item();
		item.setAUFNR(order);
		item.setVORNR(vornd);
		item.setARBPL(arbpl);
		item.setZZPD_UNAME(user);
		item.setZZPD_MACH("TEST");
		//item.setBUDAT("2024-08-22");
		item.setBUDAT(budat);
		item.setAUERU("");
		item.setGMNGA("1");
		item.setGMEIN("EA");
		item.setISM01("1");
        item.setILE01("H");
        item.setISM02("2");
        item.setILE02("H");
        itOrder.setItem(Collections.singletonList(item));
		jsonRequest.setIT_ORDER(itOrder);
		
		
		
		 try {
//	        	ObjectMapper mapper = new ObjectMapper();
//		        String s = mapper.writeValueAsString(jsonRequest);
	        	String s=JSON.toJSONString(jsonRequest);
	    		
		        System.out.println("ready s=" + s);
		        HttpHeaders headers= new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_JSON);
				headers.set("Authorization", "Basic " + Base64Utils.encodeToString("HF_PCS:HFsf85%^&PCS".getBytes()));
				HttpEntity<String> entity=new HttpEntity<String>(s,headers);
				
				// 配置忽略 SSL 证书验证
		        SSLContext sslContext = SSLContext.getInstance("TLS");
		        TrustManager[] trustAllCerts = new TrustManager[] {
		            new X509TrustManager() {
		                public X509Certificate[] getAcceptedIssuers() { return null; }
		                public void checkClientTrusted(X509Certificate[] certs, String authType) {}
		                public void checkServerTrusted(X509Certificate[] certs, String authType) {}
		            }
		        };
		        sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

		        // 创建 HttpClient 并设置 SSLContext
		        CloseableHttpClient httpClient = HttpClients.custom().setSSLContext(sslContext).build();
		        HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);

		        // 使用无参构造函数创建 RestTemplate 并设置请求工厂
		        RestTemplate springRestTemplate = new RestTemplate();
		        springRestTemplate.setRequestFactory(requestFactory);
		        String endret = springRestTemplate.postForObject(url, entity, String.class);
		        System.out.println("bomSret="+endret);
		      
		        
		    	MesIssue issue=new MesIssue();
				issue.setCode(order);
				issue.setWbs(order);
				issue.setSn(order);
				issue.setNameCn(endret);
				issue.setNameEn(endret);
				issue.setCreateBy("HFMES");
				issue.setUpdateBy("Offline");
				mesIssueService.addMesIssue(issue);        
		    
		        return endret;
			} catch (Exception e) {
				// TODO: handle exception
				System.err.println("bom failed");
			}
		return "fail";
		
	
	}
	
	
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
    	XMHFWebservice client=new XMHFWebservice();
    	//client.readBOMFromHFTest("10000000003");
    	//client.sendEnd();
    	//client.readWBSFromHFTest();
    }
}
