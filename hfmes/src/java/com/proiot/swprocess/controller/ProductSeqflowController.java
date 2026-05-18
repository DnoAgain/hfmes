package com.proiot.swprocess.controller;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.util.StatusPrinter;

import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.swprocess.domain.ProductSeqflow;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.domain.ProductPeriodStandard;
import com.proiot.process.service.impl.ProductPeriodStandardServiceImpl;
import com.proiot.swprocess.service.ProductSeqflowService;
import com.proiot.swprocess.service.impl.ProductSeqflowServiceImpl;
import com.proiot.bas.domain.BasDictData;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.swprocess.view.ProductSeqflowListExcelView;
import com.proiot.swprocess.view.ProductSeqflowListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/swprocess")
public class ProductSeqflowController extends BaseController {
	@Autowired
	private ProductSeqflowServiceImpl productSeqflowService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductSeqflowController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductSeqflowController will destory");
	}

	@RequestMapping(value = "/productSeqflowList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("swprocess/productSeqflowList");
	    return mv;
		//return "swprocess/productSeqflowList";
	}

	@RequestMapping(value = "/ajaxSearchProductSeqflowList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductSeqflowList(
			HttpServletRequest request) {
		logger.info("ProductSeqflow Controller ajaxSearch ProductSeqflow List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = productSeqflowService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
    /***swprocess trace **/
	@Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@RequestMapping(value = "/swTrace.ef")
	@ResponseBody 
	public ModelAndView swTrace(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("swprocess/swTrace");
	    String sn=request.getParameter("sn");
	    sn=sn.replace("_", "");
	    mv.addObject("sn",sn);
	    ProductPlanSwitchgear sw= productPlanSwitchgearService.findByCode(sn);
	    List<BasDictData> switchTypeList=basDictDataService.getDataListByTypeCode("SWITCH_TYPE",""+sw.getSerialType());
	    
	    if(switchTypeList.size()>0) {
	    	    BasDictData data=switchTypeList.get(0);
	    	    sw.setSerialTypeName(data.getNameCn());
	    }
	    mv.addObject("product",sw);
        List<ProductSeqflow> items = productSeqflowService.getTraceBySN(sn
				
				);
        for(ProductSeqflow item:items) {
	        if(item.getEnterTime()!=null && item.getExitTime()!=null) {
		       	long from = item.getEnterTime().getTime();  
	    	        long to = item.getExitTime().getTime();  
	    	        int minutes = (int) ((to - from)/(1000 * 60)); 
	    	        int sec=(int)((to - from)-minutes*60*1000)/1000;
	    	        item.setRemark1(""+minutes + "m" +sec + "s");
	       	}
        }
        mv.addObject("traceList",items);
	    return mv;
		//return "swprocess/productSeqflowList";
	}
	
	@Autowired
	private ProductPeriodStandardServiceImpl productPeriodStandardService;
   
	@RequestMapping(value = "/processTrace.ef")
	@ResponseBody 
	public ModelAndView processTrace(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("swprocess/processTrace");
	    String sn=request.getParameter("sn");
	    sn=sn.replace("_", "");
	    mv.addObject("sn",sn);
	    ProductPlanSwitchgear sw= productPlanSwitchgearService.findByCode(sn);
	    List<BasDictData> switchTypeList=basDictDataService.getDataListByTypeCode("SWITCH_TYPE",""+sw.getSerialType());
	    
	    if(switchTypeList.size()>0) {
	    	    BasDictData data=switchTypeList.get(0);
	    	    sw.setSerialTypeName(data.getNameCn());
	    }
	    mv.addObject("product",sw);
	    
	    String[] snlist = sn.split("-");
	    String wbs = snlist[0];
	    System.err.println("wbs"+wbs);
	    
	    List<ProductPeriodStandard> list = productPeriodStandardService.findbyproductcode(wbs);
	    mv.addObject("processList",com.alibaba.fastjson.JSON.toJSONString(list));
	    
	    
        List<ProductSeqflow> items = productSeqflowService.getTraceBySN(sn
				
				);
        for(ProductSeqflow item:items) {
	        if(item.getEnterTime()!=null && item.getExitTime()!=null) {
		       	long from = item.getEnterTime().getTime();  
	    	        long to = item.getExitTime().getTime();  
	    	        int minutes = (int) ((to - from)/(1000 * 60)); 
	    	        int sec=(int)((to - from)-minutes*60*1000)/1000;
	    	        item.setRemark1(""+minutes + "m" +sec + "s");
	       	}
        }
        mv.addObject("traceList",items);
	    return mv;
		//return "swprocess/productSeqflowList";
	}
	
	
	   
	@RequestMapping(value = "/returnwbs.ef", method = RequestMethod.POST)
	@ResponseBody
	public String returnprocessTrace(HttpServletRequest request) {
		
		  	String wbs = request.getParameter("wbs");
		  	
		    List<ProductPeriodStandard> list = productPeriodStandardService.findbyproductcode(wbs);
		  
			Result result = new Result(Result.Success);
			result.setSimpleObject(list);
			System.out.println(com.alibaba.fastjson.JSON.toJSONString(result));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		
	}
	
	@RequestMapping(value = "/returnprocesssn.ef", method = RequestMethod.POST)
	@ResponseBody
	public String seqflowTrace(HttpServletRequest request) {
		
		  	String sn = request.getParameter("sn");
		  	
		       List<ProductSeqflow> items = productSeqflowService.getTraceBySN(sn);
		        for(ProductSeqflow item:items) {
			        if(item.getEnterTime()!=null && item.getExitTime()!=null) {
				       	long from = item.getEnterTime().getTime();  
			    	        long to = item.getExitTime().getTime();  
			    	        int minutes = (int) ((to - from)/(1000 * 60)); 
			    	        int sec=(int)((to - from)-minutes*60*1000)/1000;
			    	        item.setRemark1(""+minutes + "m" +sec + "s");
			       	}
		      }
		        
			Result result = new Result(Result.Success);
			result.setSimpleObject(items);
			System.out.println(com.alibaba.fastjson.JSON.toJSONString(result));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		
	}
	
	
	/***prepare to append flow to  one product(switchear with sn), re-start online**/
	@RequestMapping(value = "/swFlowToSet.ef")
	@ResponseBody 
	public ModelAndView swFlowToSet(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("swprocess/productFlowSet");
	    String sn=request.getParameter("sn");
	    mv.addObject("sn",sn);
	    ProductPlanSwitchgear sw= productPlanSwitchgearService.findByCode(sn);
	    List<BasDictData> switchTypeList=basDictDataService.getDataListByTypeCode("SWITCH_TYPE",""+sw.getSerialType());
	    
	    if(switchTypeList.size()>0) {
	    	    BasDictData data=switchTypeList.get(0);
	    	    sw.setSerialTypeName(data.getNameCn());
	    }
	    mv.addObject("product",sw);
        List<ProductSeqflow> items = productSeqflowService.getProductFlowForAppendEdit(sn
				
				);
        for(ProductSeqflow item:items) {
        	    item.setEnterTime(null);
        	    item.setExitTime(null);
        	    item.setPlanEnterTime(null);
        	    item.setPlanExitTime(null);
	        item.setApplyExitTime(null);
	        item.setOperatorId(0);
	        item.setOperatorName("");
	    	    item.setRemark1("");
	       	
        }
        mv.addObject("productId",sw.getId());
        mv.addObject("traceList",items);
	    return mv;
		//return "swprocess/productSeqflowList";
	}
	
	/***append flow end point for one product ***/
	@Autowired
	ProductlineSequenceServiceImpl productlineSequenceService;
	@RequestMapping(value = "/ajaxSaveAppendSwitchgearFlow.ef")
    @ResponseBody 
    public String   ajaxSaveAppendSwitchgearFlow(HttpServletRequest request) {
    	      logger.debug("ajax Append Flow :=");
    	     String productIdStr=request.getParameter("productId");
    	     int productId=Integer.valueOf(productIdStr).intValue();
    	     ProductPlanSwitchgear sw= productPlanSwitchgearService.getById(productId);
    	     User user= (User)(request.getSession().getAttribute("user"));
    	     String seqCodeArr[]=request.getParameterValues("seqCode");
    	     int i=productSeqflowService.getCountByProductId(productId);
    	     i=i+1;/**ST0=1,ST1=200**/
    	     /***delete not bypassed flow point , wait for append **/
    	     productSeqflowService.deleteNotBypassSeqflows(productId);
    	     for(String seqCode:seqCodeArr) {
    	    	     if(StringUtils.isBlank(seqCode))continue;
    	    	     System.out.println("1 seqCode="+seqCode);
    	    	     ProductlineSequence seq=productlineSequenceService.findByCode(seqCode);
    	    	     if(seq==null)continue;
    	    	     System.out.println("2 seqCode="+seqCode);
    	    	     i=i+1;
    	    	     ProductSeqflow flowEndpoint=new ProductSeqflow();
    	    	     flowEndpoint.setCode(sw.getCode());
    	    	     flowEndpoint.setProductId(productId);
    	    	     flowEndpoint.setSeqMacAddr(seq.getMacAddr());
    	    	     flowEndpoint.setSeqCode(seqCode);
    	    	     flowEndpoint.setNameCn(seq.getNameCn());
    	    	     flowEndpoint.setCanceled(0);
    	    	     flowEndpoint.setLocked(0);
    	    	     flowEndpoint.setBypass(0);
    	    	     flowEndpoint.setFlowIndex(i*100);
    	    	     flowEndpoint.setCreateBy(user.getUserCode());
    	    	     flowEndpoint.setUpdateBy(user.getUserCode());
    	    	     flowEndpoint.setCreateDatetime(new Date());
    	    	     flowEndpoint.setUpdateDatetime(new Date());
    	    	     productSeqflowService.addProductSeqflow(flowEndpoint);
    	    	     System.out.println("3 seqCode="+seqCode+",flowIndex="+flowEndpoint.getFlowIndex());
    	       }
	        Result result=new Result(Result.Success);
	        result.setMessage(result.getResultCode());
           	return com.alibaba.fastjson.JSON.toJSONString(result);   
	      
    }

	@RequestMapping(value = "/ajaxTraceflowList.ef")
	@ResponseBody
	public PaginationSupport ajaxTraceflowList(
			HttpServletRequest request) {
		logger.info("ProductSeqflow Controller ajaxTraceflowList----");

		
		String sn = request.getParameter("sn");
		int startIndex = 0;
		int rowsPerPage = 50;
		String orderProperty="flowIndex";
		String orderAsc="ASC";

		PaginationSupport page = productSeqflowService.getTraceToPage(sn,
				
				startIndex, rowsPerPage, orderProperty, orderAsc);
		//System.out.println("total records:" + page.getTotalCount());
		//List retList = page.getItems();
		// return retList;
		return page;

	}
	/***end trace **/
	@RequestMapping(value = "/ajaxUpdateProductSeqflow.ef")
	@ResponseBody
	public String ajaxUpdateProductSeqflow(HttpServletRequest request) {
		System.out.println("ProductSeqflow Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductSeqflow productSeqflow = (ProductSeqflow) (productSeqflowService
					.getById(id));

			productSeqflow.setCode(code);
			productSeqflow.setNameCn(nameCn);
			productSeqflow.setNameEn(nameEn);
			

			productSeqflow.increaseVersion();
			productSeqflow.setUpdateDatetime(new Date());
			productSeqflowService.updateProductSeqflow(productSeqflow);
			logger.debug("updateproductSeqflow nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productSeqflow.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductSeqflow productSeqflow = new ProductSeqflow();
			productSeqflow.setCode(code);
			productSeqflow.setNameCn(nameCn);
			productSeqflow.setNameEn(nameEn);
			productSeqflow.setVersion(1);
			productSeqflow.setUpdateDatetime(new Date());
			productSeqflow.setCreateDatetime(new Date());
			productSeqflowService.addProductSeqflow(productSeqflow);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductSeqflowes.ef")
	@ResponseBody
	public String ajaxDeleteProductSeqflowes(HttpServletRequest request) {
		System.out
				.println("ProductSeqflow controller :ajaxDelete ProductSeqflowes.ef ");
		String productSeqflowIdStr = request.getParameter("productSeqflowId");
		String[] productSeqflowIdStrs = StringUtils.split(productSeqflowIdStr, ",");
		for (int i = 0; i < productSeqflowIdStrs.length; i++) {
			System.out
					.println("productSeqflow controller :start delete rows  data productSeqflow:"
							+ productSeqflowIdStrs[i]);
			int productSeqflowId = Integer.valueOf(productSeqflowIdStrs[i])
					.intValue();
			//productSeqflowService.deleteProductSeqflow(productSeqflowId);
			
			
			Result result=productSeqflowService.deleteProductSeqflow(productSeqflowId);
			if(!result.getResultCode().equalsIgnoreCase(Result.Success)) {
				 result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@RequestMapping(value = "/exportProductSeqflowListToExcel.ef")
	public ModelAndView exportProductSeqflowListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductSeqflowListToExcel  rowsPerPageStr:"
				+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		List retList = productSeqflowService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductSeqflowListExcelView view = new ProductSeqflowListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productSeqflowList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductSeqflowListToPDF.ef")
	public ModelAndView exportProductSeqflowListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductSeqflowListToPDF   rowsPerPageStr:"
				+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		List retList = productSeqflowService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductSeqflowListItext5PDFView view = new ProductSeqflowListItext5PDFView(rectangle.rotate());
		
		ProductSeqflowListItext5PDFView view = new ProductSeqflowListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productSeqflowList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductSeqflowCurrentListToExcel.ef")
	public ModelAndView exportProductSeqflowCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductSeqflow current page  rowsPerPageStr:"
				+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = productSeqflowService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productSeqflowList", page.getItems());
		md.setView(new ProductSeqflowListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductSeqflowCurrentListToPDF.ef")
	public ModelAndView exportProductSeqflowCurrentListToPDF(
			HttpServletRequest request) {
		Enumeration names= request.getHeaderNames();
		String userAgent= request.getHeader("user-agent");
		String osname="";
		if(userAgent.indexOf("Windows")>0){
			osname="windows";
		}
        if(userAgent.indexOf("Mac OS")>0){
    	  osname="ios";
		}
        System.out.println("request from os:"+osname);
		/*
		 * request header:user-agent,Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/39.0.2171.95 Safari/537.36

           request header:user-agent,Mozilla/5.0 (iPad; U; CPU OS 4_3_5 like Mac OS X; zh-cn) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8L1 Safari/6533.18.5
		 */
		/*while(names.hasMoreElements()){
			String ename= (String)(names.nextElement());
			System.out.println("request header:"+ename+","+request.getHeader(ename));
		}*/
		
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out
				.println(" exportproductSeqflowCurrentListToPDF.ef    rowsPerPageStr:"
						+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = productSeqflowService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductSeqflowListItext5PDFView view = new ProductSeqflowListItext5PDFView(rectangle.rotate());
		
		ProductSeqflowListItext5PDFView view = new ProductSeqflowListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productSeqflowList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductSeqflowList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductSeqflowList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductSeqflowList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductSeqflow Controller ajaxUploadProductSeqflowList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductSeqflowListByFile(files[i]);
				 if(uploadReturnCode==SystemErrorCode.OK){
					 err.addUploadOKFile(files[i].getOriginalFilename());
				 }else{
					 err.addUploadFailedFile(files[i].getOriginalFilename());
					 err.addUploadFailedErr(uploadReturnCode);
				 }
			 }
			 if(err.getFailedUploadList().size()>0){
				 err.setCode(SystemErrorCode.UPLOAD_FAILED);
			 }else{
				 err.setCode(SystemErrorCode.OK);	 
			 }
		   return err;

	}
	
	
	public int uploadProductSeqflowListByFile(MultipartFile file) {
		logger.info("uploadproductSeqflowListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductSeqflowController ajaxUpload ProductSeqflow List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				////
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				Sheet  sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadproductSeqflowListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductSeqflow productSeqflow = new ProductSeqflow();
						productSeqflow.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productSeqflow.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productSeqflow.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productSeqflow.setEmail(getCellFormatValue(row.getCell(3)));
						productSeqflow.setUpdateDatetime(new Date());
						productSeqflow.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productSeqflow.getCode())
								&& ! StringUtils.isBlank(productSeqflow.getNameCn())
								&& ! StringUtils.isBlank(productSeqflow.getNameEn())) {

							System.out.println("productSeqflow:" + productSeqflow.toString());
							productSeqflowService.addProductSeqflow(productSeqflow);
						}
					}
				}
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			Class exceptionClass=e.getClass();
			System.out.println("upload exception class:"+exceptionClass.getSimpleName());
			return SystemErrorCode.UPLOAD_FILETYPE_FAILED;
		}

		return SystemErrorCode.OK;

	}
	public String trimCode(String source){
		String des[]= StringUtils.split(source,".");
		return des[0];
	}

	
   @RequestMapping(value = "/productSeqflowEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductSeqflow(HttpServletRequest request) {
		System.out.println("ProductSeqflow controller :productSeqflowEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/swprocess/productSeqflowEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductSeqflow productSeqflow = new ProductSeqflow();
			mv.addObject("productSeqflow",productSeqflow);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductSeqflow productSeqflow = productSeqflowService.getById(id);
		  mv.addObject("productSeqflow",productSeqflow);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/productSeqflowCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditProductSeqflowCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/swprocess/productSeqflowEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		ProductSeqflow productSeqflow = productSeqflowService.getById(id);
		productSeqflow.setId(0);
		mv.addObject("productSeqflow",productSeqflow);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveProductSeqflowDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductSeqflowDetail(@Valid   ProductSeqflow productSeqflow,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductSeqflow  to update :="+productSeqflow.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productSeqflow."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	     User user= (User)(request.getSession().getAttribute("user"));
    	     productSeqflow.setUpdateBy(user.getUserCode());
    	     Result validateResult=productSeqflowService.validateUpdate(productSeqflow);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productSeqflow.getId()<=0){
             
        	  productSeqflow.setCreateBy(user.getUserCode());
        	  
              Result result=productSeqflowService.addProductSeqflow(productSeqflow);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductSeqflow productSeqflowEdit= (ProductSeqflow)( productSeqflowService.getById(productSeqflow.getId()));
			String createByOrginal= productSeqflowEdit.getCreateBy();
			Date   creteDatetimeOrginal= productSeqflowEdit.getCreateDatetime();
			if(productSeqflowEdit.getVersion()!=productSeqflow.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productSeqflowEdit.setId(productSeqflow.getId());
       	          productSeqflowEdit.setNameCn(productSeqflow.getNameCn());
       	          productSeqflowEdit.setNameEn(productSeqflow.getNameEn());
       	          productSeqflowEdit.setOperatorName(productSeqflow.getOperatorName());
       	          productSeqflowEdit.setCreateBy(productSeqflow.getCreateBy());
       	          productSeqflowEdit.setUpdateBy(productSeqflow.getUpdateBy());
       	          productSeqflowEdit.setCreateDatetime(productSeqflow.getCreateDatetime());
       	          productSeqflowEdit.setUpdateDatetime(productSeqflow.getUpdateDatetime());
       	          productSeqflowEdit.setVersion(productSeqflow.getVersion());
       	          productSeqflowEdit.setSeqCode(productSeqflow.getSeqCode());
       	          productSeqflowEdit.setFlowIndex(productSeqflow.getFlowIndex());
       	          productSeqflowEdit.setProductId(productSeqflow.getProductId());
       	          productSeqflowEdit.setSeqMacAddr(productSeqflow.getSeqMacAddr());
       	          productSeqflowEdit.setWkMacAddr(productSeqflow.getWkMacAddr());
       	          productSeqflowEdit.setWkNamecn(productSeqflow.getWkNamecn());
       	          productSeqflowEdit.setEnterTime(productSeqflow.getEnterTime());
       	          productSeqflowEdit.setExitTime(productSeqflow.getExitTime());
       	          productSeqflowEdit.setPlanExitTime(productSeqflow.getPlanExitTime());
       	          productSeqflowEdit.setPlanEnterTime(productSeqflow.getPlanEnterTime());
       	          productSeqflowEdit.setOperatorId(productSeqflow.getOperatorId());
       	          productSeqflowEdit.setCode(productSeqflow.getCode());
			
			//productSeqflowEdit.setCode(productSeqflow.getCode());
			//productSeqflowEdit.setNameCn(productSeqflow.getNameCn());
			//productSeqflowEdit.setNameEn(productSeqflow.getNameEn());
			
			productSeqflowEdit.increaseVersion();
			productSeqflowEdit.setUpdateDatetime(new Date());
			productSeqflowEdit.setUpdateBy(user.getUserCode());
			
			productSeqflowEdit.setCreateBy(createByOrginal);
			productSeqflowEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productSeqflowService.updateProductSeqflow( productSeqflowEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
