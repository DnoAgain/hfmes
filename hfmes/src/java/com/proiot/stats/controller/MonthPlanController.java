package com.proiot.stats.controller;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Calendar;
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
import com.proiot.stats.domain.MonthPlan;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.stats.service.MonthPlanService;
import com.proiot.stats.service.impl.MonthPlanServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.stats.view.MonthPlanListExcelView;
import com.proiot.stats.view.MonthPlanListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/stats")
public class MonthPlanController extends BaseController {
	@Autowired
	private MonthPlanServiceImpl monthPlanService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	@Autowired
	private BasDictTypeServiceImpl basDictTypeService;
	@PostConstruct
	public void register() {
		logger.debug("MonthPlanController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end MonthPlanController will destory");
	}

	@RequestMapping(value = "/monthPlanList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("stats/monthPlanList");
	    return mv;
		//return "stats/monthPlanList";
	}

	@RequestMapping(value = "/ajaxSearchMonthPlanList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchMonthPlanList(
			HttpServletRequest request) {
		logger.info("MonthPlan Controller ajaxSearch MonthPlan List----");
       
		
		   
	    	
	    String fromYear= request.getParameter("fromYear");
		String fromMonth= request.getParameter("fromMonth");
		String toYear= request.getParameter("toYear");
		String toMonth= request.getParameter("toMonth");
		System.out.println("controller  fromMonth="+fromMonth+",toMonth="+toMonth+",fromYear="+fromYear+",toYear="+toYear);
		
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
		if(fromYear==null){
			fromYear="2016";
			toYear="2016";
			fromMonth="1";
			toMonth="12";
		}
		if(toYear==null){
			/***to add***/
		}
		String tempdate= basDictTypeService.findByCode("ACCOUNT_DATE").getSingleValue();
    	int accountDate=1;
    	if(tempdate!=null){
    		accountDate= Integer.valueOf(tempdate).intValue();
    	}
		PaginationSupport page = monthPlanService.findLikeCombindToPage(
				fromYear, fromMonth, toYear, toMonth,
				startIndex, rowsPerPage, orderProperty, orderAsc, accountDate);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	
	
	
	@RequestMapping(value = "/getCurrentMonthPlan.ef")
	@ResponseBody 
	public String  getCurrentMonthPlan(
			HttpServletRequest request) {
		logger.info("MonthPlanController  Controller getCurrentMonthPlan----");
		
		logger.info("MonthPlan Controller ajaxSearch MonthPlan List----");
		String tempdate= basDictTypeService.findByCode("ACCOUNT_DATE").getSingleValue();
    	int accountDate=1;
    	if(tempdate!=null){
    		accountDate= Integer.valueOf(tempdate).intValue();
    		System.out.println("templdate accountdate="+accountDate);
    	}
	    MonthPlan mp = monthPlanService.getCurrentMonthPlan(accountDate);
        return com.alibaba.fastjson.JSON.toJSONString(mp);   
	}
	

	@RequestMapping(value = "/ajaxUpdateMonthPlan.ef")
	@ResponseBody
	public String ajaxUpdateMonthPlan(HttpServletRequest request) {
		System.out.println("MonthPlan Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			MonthPlan monthPlan = (MonthPlan) (monthPlanService
					.getById(id));

			
			

			monthPlan.increaseVersion();
			monthPlan.setUpdateDatetime(new Date());
			monthPlanService.updateMonthPlan(monthPlan);
			
		}

		if (oper.equalsIgnoreCase("add")) {
			MonthPlan monthPlan = new MonthPlan();
			
			monthPlan.setVersion(1);
			monthPlan.setUpdateDatetime(new Date());
			monthPlan.setCreateDatetime(new Date());
			monthPlanService.addMonthPlan(monthPlan);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteMonthPlanes.ef")
	@ResponseBody
	public String ajaxDeleteMonthPlanes(HttpServletRequest request) {
		System.out
				.println("MonthPlan controller :ajaxDelete MonthPlanes.ef ");
		String monthPlanIdStr = request.getParameter("monthPlanId");
		String[] monthPlanIdStrs = StringUtils.split(monthPlanIdStr, ",");
		for (int i = 0; i < monthPlanIdStrs.length; i++) {
			System.out
					.println("monthPlan controller :start delete rows  data monthPlan:"
							+ monthPlanIdStrs[i]);
			int monthPlanId = Integer.valueOf(monthPlanIdStrs[i])
					.intValue();
			//monthPlanService.deleteMonthPlan(monthPlanId);
			
			
			Result result=monthPlanService.deleteMonthPlan(monthPlanId);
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

	@RequestMapping(value = "/exportMonthPlanListToExcel.ef")
	public ModelAndView exportMonthPlanListToExcel(HttpServletRequest request) {
		String fromYear= request.getParameter("fromYear");
		String fromMonth= request.getParameter("fromMonth");
		String toYear= request.getParameter("toYear");
		String toMonth= request.getParameter("toMonth");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMonthPlanListToExcel  rowsPerPageStr:"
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
		String tempdate= basDictTypeService.findByCode("ACCOUNT_DATE").getSingleValue();
    	int accountDate=1;
    	if(tempdate!=null){
    		accountDate= Integer.valueOf(tempdate).intValue();
    	}
		List retList = monthPlanService
				.findAllData(fromYear, fromMonth,
						toYear, toMonth,orderProperty, orderAsc, accountDate);

		// return retList;
		MonthPlanListExcelView view = new MonthPlanListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("monthPlanList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMonthPlanListToPDF.ef")
	public ModelAndView exportMonthPlanListToPDF(HttpServletRequest request) {
		String fromYear= request.getParameter("fromYear");
		String fromMonth= request.getParameter("fromMonth");
		String toYear= request.getParameter("toYear");
		String toMonth= request.getParameter("toMonth");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMonthPlanListToPDF   rowsPerPageStr:"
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
		String tempdate= basDictTypeService.findByCode("ACCOUNT_DATE").getSingleValue();
    	int accountDate=1;
    	if(tempdate!=null){
    		accountDate= Integer.valueOf(tempdate).intValue();
    	}

		List retList = monthPlanService
				.findAllData(fromYear, fromMonth,toYear, toMonth,
						 orderProperty, orderAsc, accountDate);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :MonthPlanListItext5PDFView view = new MonthPlanListItext5PDFView(rectangle.rotate());
		
		MonthPlanListItext5PDFView view = new MonthPlanListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("monthPlanList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMonthPlanCurrentListToExcel.ef")
	public ModelAndView exportMonthPlanCurrentListToExcel(
			HttpServletRequest request) {
		String fromYear= request.getParameter("fromYear");
		String fromMonth= request.getParameter("fromMonth");
		String toYear= request.getParameter("toYear");
		String toMonth= request.getParameter("toMonth");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportmonthPlan current page  rowsPerPageStr:"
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
		String tempdate= basDictTypeService.findByCode("ACCOUNT_DATE").getSingleValue();
    	int accountDate=1;
    	if(tempdate!=null){
    		accountDate= Integer.valueOf(tempdate).intValue();
    	}
		PaginationSupport page = monthPlanService.findLikeCombindToPage(
				fromYear, fromMonth, toYear, toMonth,
				startIndex, rowsPerPage, orderProperty, orderAsc, accountDate);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("monthPlanList", page.getItems());
		md.setView(new MonthPlanListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportMonthPlanCurrentListToPDF.ef")
	public ModelAndView exportMonthPlanCurrentListToPDF(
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
		
        String fromYear= request.getParameter("fromYear");
		String fromMonth= request.getParameter("fromMonth");
		String toYear= request.getParameter("toYear");
		String toMonth= request.getParameter("toMonth");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out
				.println(" exportmonthPlanCurrentListToPDF.ef    rowsPerPageStr:"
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
		String tempdate= basDictTypeService.findByCode("ACCOUNT_DATE").getSingleValue();
    	int accountDate=1;
    	if(tempdate!=null){
    		accountDate= Integer.valueOf(tempdate).intValue();
    	}
		PaginationSupport page = monthPlanService.findLikeCombindToPage(
				fromYear, fromMonth, toYear,toMonth,
				startIndex, rowsPerPage, orderProperty, orderAsc, accountDate);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//MonthPlanListItext5PDFView view = new MonthPlanListItext5PDFView(rectangle.rotate());
		
		MonthPlanListItext5PDFView view = new MonthPlanListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("monthPlanList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadMonthPlanList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadMonthPlanList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadMonthPlanList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("MonthPlan Controller ajaxUploadMonthPlanList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadMonthPlanListByFile(files[i]);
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
	
	
	public int uploadMonthPlanListByFile(MultipartFile file) {
		logger.info("uploadmonthPlanListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("MonthPlanController ajaxUpload MonthPlan List.ef- is not empty ,file name:"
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
					logger.debug("uploadmonthPlanListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						MonthPlan monthPlan = new MonthPlan();
						
						//monthPlan.setEmail(getCellFormatValue(row.getCell(3)));
						monthPlan.setUpdateDatetime(new Date());
						monthPlan.setCreateDatetime(new Date());
						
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

	
    
   @RequestMapping(value = "/monthPlanEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditMonthPlan(HttpServletRequest request) {
		System.out.println("MonthPlan controller :monthPlanEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/stats/monthPlanEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			MonthPlan monthPlan = new MonthPlan();
			Calendar c = Calendar.getInstance();
			
			monthPlan.setYear(c.get(Calendar.YEAR));
			monthPlan.setMonth(c.get(Calendar.MONTH)+1);
			
			mv.addObject("monthPlan",monthPlan);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  MonthPlan monthPlan = monthPlanService.getById(id);
		  mv.addObject("monthPlan",monthPlan);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveMonthPlanDetail.ef")
    @ResponseBody 
    public String   ajaxSaveMonthPlanDetail(@Valid   MonthPlan monthPlan,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update MonthPlan  to update :="+monthPlan.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "monthPlan."+fieldError.getField()+"."+fieldError.getCode();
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
    	     monthPlan.setUpdateBy(user.getUserCode());
    	     Result validateResult=monthPlanService.validateUpdate(monthPlan);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( monthPlan.getId()<=0){
             
        	  monthPlan.setCreateBy(user.getUserCode());
        	  
              Result result=monthPlanService.addMonthPlan(monthPlan);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			MonthPlan monthPlanEdit= (MonthPlan)( monthPlanService.getById(monthPlan.getId()));
			String createByOrginal= monthPlanEdit.getCreateBy();
			Date   creteDatetimeOrginal= monthPlanEdit.getCreateDatetime();
			if(monthPlanEdit.getVersion()!=monthPlan.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          monthPlanEdit.setId(monthPlan.getId());
       	          monthPlanEdit.setYear(monthPlan.getYear());
       	          monthPlanEdit.setMonth(monthPlan.getMonth());
       	          monthPlanEdit.setPlanQty(monthPlan.getPlanQty());
       	          monthPlanEdit.setActualQty(monthPlan.getActualQty());
       	          monthPlanEdit.setCreateBy(monthPlan.getCreateBy());
       	          monthPlanEdit.setCreateDatetime(monthPlan.getCreateDatetime());
       	          monthPlanEdit.setUpdateBy(monthPlan.getUpdateBy());
       	          monthPlanEdit.setUpdateDatetime(monthPlan.getUpdateDatetime());
       	          monthPlanEdit.setVersion(monthPlan.getVersion());
			
			//monthPlanEdit.setCode(monthPlan.getCode());
			//monthPlanEdit.setNameCn(monthPlan.getNameCn());
			//monthPlanEdit.setNameEn(monthPlan.getNameEn());
			
			monthPlanEdit.increaseVersion();
			monthPlanEdit.setUpdateDatetime(new Date());
			monthPlanEdit.setUpdateBy(user.getUserCode());
			
			monthPlanEdit.setCreateBy(createByOrginal);
			monthPlanEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= monthPlanService.updateMonthPlan( monthPlanEdit);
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
