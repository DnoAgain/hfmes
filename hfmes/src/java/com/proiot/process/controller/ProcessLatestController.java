package com.proiot.process.controller;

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
import com.proiot.process.domain.ProcessLatest;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.ProcessLatestService;
import com.proiot.process.service.impl.ProcessLatestServiceImpl;
import com.proiot.process.view.ProcessLatestListExcelView;
import com.proiot.process.view.ProcessLatestListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class ProcessLatestController extends BaseController {
	@Autowired
	private ProcessLatestServiceImpl processLatestService;

	@PostConstruct
	public void register() {
		logger.debug("ProcessLatestController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProcessLatestController will destory");
	}

	@RequestMapping(value = "/processLatestList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/processLatestList");
	    return mv;
		//return "process/processLatestList";
	}

	@RequestMapping(value = "/ajaxSearchProcessLatestList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProcessLatestList(
			HttpServletRequest request) {
		logger.info("ProcessLatest Controller ajaxSearch ProcessLatest List----");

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

		PaginationSupport page = processLatestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProcessLatest.ef")
	@ResponseBody
	public String ajaxUpdateProcessLatest(HttpServletRequest request) {
		System.out.println("ProcessLatest Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProcessLatest processLatest = (ProcessLatest) (processLatestService
					.getById(id));

			processLatest.setCode(code);
			processLatest.setNameCn(nameCn);
			processLatest.setNameEn(nameEn);
			

			processLatest.increaseVersion();
			processLatest.setUpdateDatetime(new Date());
			processLatestService.updateProcessLatest(processLatest);
			logger.debug("updateprocessLatest nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ processLatest.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProcessLatest processLatest = new ProcessLatest();
			processLatest.setCode(code);
			processLatest.setNameCn(nameCn);
			processLatest.setNameEn(nameEn);
			processLatest.setVersion(1);
			processLatest.setUpdateDatetime(new Date());
			processLatest.setCreateDatetime(new Date());
			processLatestService.addProcessLatest(processLatest);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProcessLatestes.ef")
	@ResponseBody
	public String ajaxDeleteProcessLatestes(HttpServletRequest request) {
		System.out
				.println("ProcessLatest controller :ajaxDelete ProcessLatestes.ef ");
		String processLatestIdStr = request.getParameter("processLatestId");
		String[] processLatestIdStrs = StringUtils.split(processLatestIdStr, ",");
		for (int i = 0; i < processLatestIdStrs.length; i++) {
			System.out
					.println("processLatest controller :start delete rows  data processLatest:"
							+ processLatestIdStrs[i]);
			int processLatestId = Integer.valueOf(processLatestIdStrs[i])
					.intValue();
			processLatestService.deleteProcessLatest(processLatestId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportProcessLatestListToExcel.ef")
	public ModelAndView exportProcessLatestListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProcessLatestListToExcel  rowsPerPageStr:"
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

		List retList = processLatestService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProcessLatestListExcelView view = new ProcessLatestListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("processLatestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProcessLatestListToPDF.ef")
	public ModelAndView exportProcessLatestListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProcessLatestListToPDF   rowsPerPageStr:"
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

		List retList = processLatestService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProcessLatestListItext5PDFView view = new ProcessLatestListItext5PDFView(rectangle.rotate());
		
		ProcessLatestListItext5PDFView view = new ProcessLatestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("processLatestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProcessLatestCurrentListToExcel.ef")
	public ModelAndView exportProcessLatestCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportprocessLatest current page  rowsPerPageStr:"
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

		PaginationSupport page = processLatestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("processLatestList", page.getItems());
		md.setView(new ProcessLatestListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProcessLatestCurrentListToPDF.ef")
	public ModelAndView exportProcessLatestCurrentListToPDF(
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
				.println(" exportprocessLatestCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = processLatestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProcessLatestListItext5PDFView view = new ProcessLatestListItext5PDFView(rectangle.rotate());
		
		ProcessLatestListItext5PDFView view = new ProcessLatestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("processLatestList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProcessLatestList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProcessLatestList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProcessLatestList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProcessLatest Controller ajaxUploadProcessLatestList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProcessLatestListByFile(files[i]);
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
	
	
	public int uploadProcessLatestListByFile(MultipartFile file) {
		logger.info("uploadprocessLatestListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProcessLatestController ajaxUpload ProcessLatest List.ef- is not empty ,file name:"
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
					logger.debug("uploadprocessLatestListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProcessLatest processLatest = new ProcessLatest();
						processLatest.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						processLatest.setNameEn(getCellFormatValue(row
								.getCell(1)));
						processLatest.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//processLatest.setEmail(getCellFormatValue(row.getCell(3)));
						processLatest.setUpdateDatetime(new Date());
						processLatest.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(processLatest.getCode())
								&& ! StringUtils.isBlank(processLatest.getNameCn())
								&& ! StringUtils.isBlank(processLatest.getNameEn())) {

							System.out.println("processLatest:" + processLatest.toString());
							processLatestService.addProcessLatest(processLatest);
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

	
    
   @RequestMapping(value = "/processLatestEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProcessLatest(HttpServletRequest request) {
		System.out.println("ProcessLatest controller :processLatestEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/process/processLatestEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProcessLatest processLatest = new ProcessLatest();
			mv.addObject("processLatest",processLatest);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProcessLatest processLatest = processLatestService.getById(id);
		  mv.addObject("processLatest",processLatest);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveProcessLatestDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProcessLatestDetail(@Valid   ProcessLatest processLatest,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProcessLatest  to update :="+processLatest.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "processLatest."+fieldError.getField()+"."+fieldError.getCode();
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
    	     processLatest.setUpdateBy(user.getUserCode());
        if( processLatest.getId()<=0){
             
        	  processLatest.setCreateBy(user.getUserCode());
        	  
              Result result=processLatestService.addProcessLatest(processLatest);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProcessLatest processLatestEdit= (ProcessLatest)( processLatestService.getById(processLatest.getId()));
			String createByOrginal= processLatestEdit.getCreateBy();
			Date   creteDatetimeOrginal= processLatestEdit.getCreateDatetime();
			if(processLatestEdit.getVersion()!=processLatest.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          processLatestEdit.setCode(processLatest.getCode());
       	          processLatestEdit.setNameCn(processLatest.getNameCn());
       	          processLatestEdit.setNameEn(processLatest.getNameEn());
       	          processLatestEdit.setCreateBy(processLatest.getCreateBy());
       	          processLatestEdit.setUpdateBy(processLatest.getUpdateBy());
       	          processLatestEdit.setCreateDatetime(processLatest.getCreateDatetime());
       	          processLatestEdit.setUpdateDatetime(processLatest.getUpdateDatetime());
       	          processLatestEdit.setVersion(processLatest.getVersion());
       	          processLatestEdit.setDeviceCode(processLatest.getDeviceCode());
       	          processLatestEdit.setParameterCode(processLatest.getParameterCode());
       	          processLatestEdit.setDigitalValue(processLatest.getDigitalValue());
       	          processLatestEdit.setId(processLatest.getId());
       	          processLatestEdit.setTextValue(processLatest.getTextValue());
       	          processLatestEdit.setOccurDatetime(processLatest.getOccurDatetime());
       	          processLatestEdit.setValidated(processLatest.getValidated());
       	          processLatestEdit.setDatetimeValue(processLatest.getDatetimeValue());
			
			//processLatestEdit.setCode(processLatest.getCode());
			//processLatestEdit.setNameCn(processLatest.getNameCn());
			//processLatestEdit.setNameEn(processLatest.getNameEn());
			
			processLatestEdit.increaseVersion();
			processLatestEdit.setUpdateDatetime(new Date());
			processLatestEdit.setUpdateBy(user.getUserCode());
			
			processLatestEdit.setCreateBy(createByOrginal);
			processLatestEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= processLatestService.updateProcessLatest( processLatestEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
  /*  
    @RequestMapping(value = "/getAllProductDataLatest.ef")
	@ResponseBody
	public String  getAllProductDataLatest(
			HttpServletRequest request) {
    	
    	String  agent = request.getHeader("User-Agent");
		System.out.println("ProcessRecord Controller getAllProductDataLatest----" +agent);
		
        
		List list= processLatestService.getAllProductDataLatest();

		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;

	}
    */
    
    
    @RequestMapping(value = "/getAllProductDataLatest.ad")
	@ResponseBody
	public String   getAllProductDataLatestAd(
			HttpServletRequest request) {
    	
    	String  agent = request.getHeader("User-Agent");
		System.out.println("ProcessRecord Controller getAllProductDataLatest----" +agent);
		
        
		List list= processLatestService.getAllProductDataLatest();
		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;
		//return list;

	}
	
	@RequestMapping(value = "/getAllStatusDataLatest.ad")
	@ResponseBody
	public String  getAllStatusDataLatest(
			HttpServletRequest request) {
		logger.info("ProcessRecord Controller getAllProductDataLatest----");
        
		List list= processLatestService.getAllStatusDataLatest();

		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;

	}
	
	@RequestMapping(value = "/getAllWarnDataLatest.ad")
	@ResponseBody
	public String  getAllWarnDataLatest(
			HttpServletRequest request) {
		logger.info("ProcessRecord Controller getAllProductDataLatest----");
        
		List list= processLatestService.getAllWarnDataLatest();

		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;

	}
	
	
	@RequestMapping(value = "/getAllFaultDataLatest.ad")
	@ResponseBody
	public String  getAllFaultDataLatest(
			HttpServletRequest request) {
		logger.info("ProcessRecord Controller getAllProductDataLatest----");
        
		List list= processLatestService.getAllFaultDataLatest();

		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;
	}
	
	@RequestMapping(value = "/getAllOvensLatest.ad")
	@ResponseBody
	public String  getAllOvensLatest(
			HttpServletRequest request) {
		logger.info("ProcessRecord Controller getAllOvensLatest----");
        
		List list= processLatestService.getAllOvensLatest();

		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;

	}
	
   /****下发设备控制参数,不需要权限验证****/
	@RequestMapping(value = "/setOperationCommand.ad")
	@ResponseBody
	public String  setOperation(
			HttpServletRequest request) {
		logger.info("ProcessRecord Controller setCommand.ef----");
		String  deviceCode= request.getParameter("deviceCode");
		//***ILP_OPERATION_CODE **/
		String  parameterCode= request.getParameter("parameterCode");
		String  commandParameters= request.getParameter("commandParameters");
		
		System.out.println("setOperationCommand deviceCode="+deviceCode+",parameterCode="+parameterCode+",textValue="+commandParameters);
		//ProcessLatest operateCommand = new ProcessLatest();
		ProcessLatest operateCommand =  (ProcessLatest) (processLatestService
				.getByDeviceCodeAndParameterCode(deviceCode, "ILP_OPERATION_CODE"));
		if(operateCommand==null)return "";
		SimpleDateFormat myFmt2=new SimpleDateFormat("yyyyMMddHHmmss");
		String datestr= myFmt2.format(new Date());
		operateCommand.setCode(deviceCode+"_"+parameterCode+"_"+datestr);
		//operateCommand.setDeviceCode(deviceCode);
		//operateCommand.setParameterCode(parameterCode);
		operateCommand.setDigitalValue(1);/***new command ***/
		operateCommand.setTextValue(commandParameters);
		Result result= processLatestService.updateProcessLatest(operateCommand);
		return com.alibaba.fastjson.JSON.toJSONString(result);
		//return list;

	}
	
	
	
    
    
}
