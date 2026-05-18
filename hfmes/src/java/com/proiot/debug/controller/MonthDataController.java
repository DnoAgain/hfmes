package com.proiot.debug.controller;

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
import org.apache.poi.ss.usermodel.Workbook;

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
import com.proiot.demo.domain.MonthData;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.demo.service.MonthDataService;
import com.proiot.demo.service.impl.MonthDataServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.demo.view.MonthDataListExcelView;
import com.proiot.demo.view.MonthDataListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/demo")
public class MonthDataController extends BaseController {
	@Autowired
	private MonthDataServiceImpl monthDataService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("MonthDataController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end MonthDataController will destory");
	}

	@RequestMapping(value = "/monthDataList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("demo/monthDataList");
	    return mv;
		//return "demo/monthDataList";
	}

	@RequestMapping(value = "/ajaxSearchMonthDataList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchMonthDataList(
			HttpServletRequest request) {
		logger.info("MonthData Controller ajaxSearch MonthData List----");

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

		PaginationSupport page = monthDataService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateMonthData.ef")
	@ResponseBody
	public String ajaxUpdateMonthData(HttpServletRequest request) {
		System.out.println("MonthData Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			MonthData monthData = (MonthData) (monthDataService
					.getById(id));

			monthData.setCode(code);
			monthData.setNameCn(nameCn);
			monthData.setNameEn(nameEn);
			

			monthData.increaseVersion();
			monthData.setUpdateDatetime(new Date());
			monthDataService.updateMonthData(monthData);
			logger.debug("updatemonthData nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ monthData.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			MonthData monthData = new MonthData();
			monthData.setCode(code);
			monthData.setNameCn(nameCn);
			monthData.setNameEn(nameEn);
			monthData.setVersion(1);
			monthData.setUpdateDatetime(new Date());
			monthData.setCreateDatetime(new Date());
			monthDataService.addMonthData(monthData);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteMonthDataes.ef")
	@ResponseBody
	public String ajaxDeleteMonthDataes(HttpServletRequest request) {
		System.out
				.println("MonthData controller :ajaxDelete MonthDataes.ef ");
		String monthDataIdStr = request.getParameter("monthDataId");
		String[] monthDataIdStrs = StringUtils.split(monthDataIdStr, ",");
		for (int i = 0; i < monthDataIdStrs.length; i++) {
			System.out
					.println("monthData controller :start delete rows  data monthData:"
							+ monthDataIdStrs[i]);
			int monthDataId = Integer.valueOf(monthDataIdStrs[i])
					.intValue();
			//monthDataService.deleteMonthData(monthDataId);
			
			
			Result result=monthDataService.deleteMonthData(monthDataId);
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

	@RequestMapping(value = "/exportMonthDataListToExcel.ef")
	public ModelAndView exportMonthDataListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMonthDataListToExcel  rowsPerPageStr:"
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

		List retList = monthDataService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		MonthDataListExcelView view = new MonthDataListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("monthDataList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMonthDataListToPDF.ef")
	public ModelAndView exportMonthDataListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMonthDataListToPDF   rowsPerPageStr:"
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

		List retList = monthDataService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :MonthDataListItext5PDFView view = new MonthDataListItext5PDFView(rectangle.rotate());
		
		MonthDataListItext5PDFView view = new MonthDataListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("monthDataList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMonthDataCurrentListToExcel.ef")
	public ModelAndView exportMonthDataCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportmonthData current page  rowsPerPageStr:"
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

		PaginationSupport page = monthDataService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("monthDataList", page.getItems());
		md.setView(new MonthDataListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportMonthDataCurrentListToPDF.ef")
	public ModelAndView exportMonthDataCurrentListToPDF(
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
				.println(" exportmonthDataCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = monthDataService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//MonthDataListItext5PDFView view = new MonthDataListItext5PDFView(rectangle.rotate());
		
		MonthDataListItext5PDFView view = new MonthDataListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("monthDataList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadMonthDataList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadMonthDataList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadMonthDataList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("MonthData Controller ajaxUploadMonthDataList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadMonthDataListByFile(files[i]);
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
	
	
	public int uploadMonthDataListByFile(MultipartFile file) {
		logger.info("uploadmonthDataListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("MonthDataController ajaxUpload MonthData List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				////POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				//XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				//Sheet sheet = wb.getSheetAt(0);
				//Row row = sheet.getRow(0);
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadmonthDataListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						MonthData monthData = new MonthData();
						monthData.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						monthData.setNameEn(getCellFormatValue(row
								.getCell(1)));
						monthData.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//monthData.setEmail(getCellFormatValue(row.getCell(3)));
						monthData.setUpdateDatetime(new Date());
						monthData.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(monthData.getCode())
								&& ! StringUtils.isBlank(monthData.getNameCn())
								&& ! StringUtils.isBlank(monthData.getNameEn())) {

							System.out.println("monthData:" + monthData.toString());
							monthDataService.addMonthData(monthData);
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

	
    
   @RequestMapping(value = "/monthDataEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditMonthData(HttpServletRequest request) {
		System.out.println("MonthData controller :monthDataEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/demo/monthDataEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			MonthData monthData = new MonthData();
			mv.addObject("monthData",monthData);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  MonthData monthData = monthDataService.getById(id);
		  mv.addObject("monthData",monthData);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/monthDataCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditMonthDataCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/demo/monthDataEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		MonthData monthData = monthDataService.getById(id);
		monthData.setId(0);
		mv.addObject("monthData",monthData);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveMonthDataDetail.ef")
    @ResponseBody 
    public String   ajaxSaveMonthDataDetail(@Valid   MonthData monthData,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update MonthData  to update :="+monthData.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "monthData."+fieldError.getField()+"."+fieldError.getCode();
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
    	     monthData.setUpdateBy(user.getUserCode());
    	     Result validateResult=monthDataService.validateUpdate(monthData);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( monthData.getId()<=0){
             
        	  monthData.setCreateBy(user.getUserCode());
        	  
              Result result=monthDataService.addMonthData(monthData);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			MonthData monthDataEdit= (MonthData)( monthDataService.getById(monthData.getId()));
			String createByOrginal= monthDataEdit.getCreateBy();
			Date   creteDatetimeOrginal= monthDataEdit.getCreateDatetime();
			if(monthDataEdit.getVersion()!=monthData.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          monthDataEdit.setId(monthData.getId());
       	          monthDataEdit.setNameCn(monthData.getNameCn());
       	          monthDataEdit.setNameEn(monthData.getNameEn());
       	          monthDataEdit.setCreateBy(monthData.getCreateBy());
       	          monthDataEdit.setUpdateBy(monthData.getUpdateBy());
       	          monthDataEdit.setCreateDatetime(monthData.getCreateDatetime());
       	          monthDataEdit.setUpdateDatetime(monthData.getUpdateDatetime());
       	          monthDataEdit.setCode(monthData.getCode());
       	          monthDataEdit.setVersion(monthData.getVersion());
       	          monthDataEdit.setReportMonth(monthData.getReportMonth());
       	          monthDataEdit.setPlanQty(monthData.getPlanQty());
       	          monthDataEdit.setCompleteQty(monthData.getCompleteQty());
       	          monthDataEdit.setWorkingQty(monthData.getWorkingQty());
       	          monthDataEdit.setQcPassed(monthData.getQcPassed());
       	          monthDataEdit.setQcFailed(monthData.getQcFailed());
       	          monthDataEdit.setAverMohe(monthData.getAverMohe());
       	          monthDataEdit.setAverChubi(monthData.getAverChubi());
       	          monthDataEdit.setAverNaiya(monthData.getAverNaiya());
       	          monthDataEdit.setAverEndtest(monthData.getAverEndtest());
       	          monthDataEdit.setAverProduce(monthData.getAverProduce());
       	          monthDataEdit.setPlansTodo(monthData.getPlansTodo());
       	         
			
			//monthDataEdit.setCode(monthData.getCode());
			//monthDataEdit.setNameCn(monthData.getNameCn());
			//monthDataEdit.setNameEn(monthData.getNameEn());
			
			monthDataEdit.increaseVersion();
			monthDataEdit.setUpdateDatetime(new Date());
			monthDataEdit.setUpdateBy(user.getUserCode());
			
			monthDataEdit.setCreateBy(createByOrginal);
			monthDataEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= monthDataService.updateMonthData( monthDataEdit);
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
