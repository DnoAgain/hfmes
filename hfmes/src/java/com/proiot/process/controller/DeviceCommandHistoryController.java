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
import com.proiot.process.domain.DeviceCommandHistory;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.DeviceCommandHistoryService;
import com.proiot.process.service.impl.DeviceCommandHistoryServiceImpl;
import com.proiot.process.view.DeviceCommandHistoryListExcelView;
import com.proiot.process.view.DeviceCommandHistoryListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class DeviceCommandHistoryController extends BaseController {
	@Autowired
	private DeviceCommandHistoryServiceImpl deviceCommandHistoryService;

	@PostConstruct
	public void register() {
		logger.debug("DeviceCommandHistoryController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end DeviceCommandHistoryController will destory");
	}

	@RequestMapping(value = "/deviceCommandHistoryList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/deviceCommandHistoryList");
	    return mv;
		//return "process/deviceCommandHistoryList";
	}

	@RequestMapping(value = "/ajaxSearchDeviceCommandHistoryList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchDeviceCommandHistoryList(
			HttpServletRequest request) {
		logger.info("DeviceCommandHistory Controller ajaxSearch DeviceCommandHistory List----");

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

		PaginationSupport page = deviceCommandHistoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateDeviceCommandHistory.ef")
	@ResponseBody
	public String ajaxUpdateDeviceCommandHistory(HttpServletRequest request) {
		System.out.println("DeviceCommandHistory Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			DeviceCommandHistory deviceCommandHistory = (DeviceCommandHistory) (deviceCommandHistoryService
					.getById(id));

			deviceCommandHistory.setCode(code);
			deviceCommandHistory.setNameCn(nameCn);
			deviceCommandHistory.setNameEn(nameEn);
			

			deviceCommandHistory.increaseVersion();
			deviceCommandHistory.setUpdateDatetime(new Date());
			deviceCommandHistoryService.updateDeviceCommandHistory(deviceCommandHistory);
			logger.debug("updatedeviceCommandHistory nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ deviceCommandHistory.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			DeviceCommandHistory deviceCommandHistory = new DeviceCommandHistory();
			deviceCommandHistory.setCode(code);
			deviceCommandHistory.setNameCn(nameCn);
			deviceCommandHistory.setNameEn(nameEn);
			deviceCommandHistory.setVersion(1);
			deviceCommandHistory.setUpdateDatetime(new Date());
			deviceCommandHistory.setCreateDatetime(new Date());
			deviceCommandHistoryService.addDeviceCommandHistory(deviceCommandHistory);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteDeviceCommandHistoryes.ef")
	@ResponseBody
	public String ajaxDeleteDeviceCommandHistoryes(HttpServletRequest request) {
		System.out
				.println("DeviceCommandHistory controller :ajaxDelete DeviceCommandHistoryes.ef ");
		String deviceCommandHistoryIdStr = request.getParameter("deviceCommandHistoryId");
		String[] deviceCommandHistoryIdStrs = StringUtils.split(deviceCommandHistoryIdStr, ",");
		for (int i = 0; i < deviceCommandHistoryIdStrs.length; i++) {
			System.out
					.println("deviceCommandHistory controller :start delete rows  data deviceCommandHistory:"
							+ deviceCommandHistoryIdStrs[i]);
			int deviceCommandHistoryId = Integer.valueOf(deviceCommandHistoryIdStrs[i])
					.intValue();
			deviceCommandHistoryService.deleteDeviceCommandHistory(deviceCommandHistoryId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportDeviceCommandHistoryListToExcel.ef")
	public ModelAndView exportDeviceCommandHistoryListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportDeviceCommandHistoryListToExcel  rowsPerPageStr:"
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

		List retList = deviceCommandHistoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		DeviceCommandHistoryListExcelView view = new DeviceCommandHistoryListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("deviceCommandHistoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportDeviceCommandHistoryListToPDF.ef")
	public ModelAndView exportDeviceCommandHistoryListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportDeviceCommandHistoryListToPDF   rowsPerPageStr:"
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

		List retList = deviceCommandHistoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :DeviceCommandHistoryListItext5PDFView view = new DeviceCommandHistoryListItext5PDFView(rectangle.rotate());
		
		DeviceCommandHistoryListItext5PDFView view = new DeviceCommandHistoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("deviceCommandHistoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportDeviceCommandHistoryCurrentListToExcel.ef")
	public ModelAndView exportDeviceCommandHistoryCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportdeviceCommandHistory current page  rowsPerPageStr:"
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

		PaginationSupport page = deviceCommandHistoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("deviceCommandHistoryList", page.getItems());
		md.setView(new DeviceCommandHistoryListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportDeviceCommandHistoryCurrentListToPDF.ef")
	public ModelAndView exportDeviceCommandHistoryCurrentListToPDF(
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
				.println(" exportdeviceCommandHistoryCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = deviceCommandHistoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//DeviceCommandHistoryListItext5PDFView view = new DeviceCommandHistoryListItext5PDFView(rectangle.rotate());
		
		DeviceCommandHistoryListItext5PDFView view = new DeviceCommandHistoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("deviceCommandHistoryList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadDeviceCommandHistoryList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadDeviceCommandHistoryList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadDeviceCommandHistoryList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("DeviceCommandHistory Controller ajaxUploadDeviceCommandHistoryList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadDeviceCommandHistoryListByFile(files[i]);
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
	
	
	public int uploadDeviceCommandHistoryListByFile(MultipartFile file) {
		logger.info("uploaddeviceCommandHistoryListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("DeviceCommandHistoryController ajaxUpload DeviceCommandHistory List.ef- is not empty ,file name:"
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
					logger.debug("uploaddeviceCommandHistoryListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						DeviceCommandHistory deviceCommandHistory = new DeviceCommandHistory();
						deviceCommandHistory.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						deviceCommandHistory.setNameEn(getCellFormatValue(row
								.getCell(1)));
						deviceCommandHistory.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//deviceCommandHistory.setEmail(getCellFormatValue(row.getCell(3)));
						deviceCommandHistory.setUpdateDatetime(new Date());
						deviceCommandHistory.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(deviceCommandHistory.getCode())
								&& ! StringUtils.isBlank(deviceCommandHistory.getNameCn())
								&& ! StringUtils.isBlank(deviceCommandHistory.getNameEn())) {

							System.out.println("deviceCommandHistory:" + deviceCommandHistory.toString());
							deviceCommandHistoryService.addDeviceCommandHistory(deviceCommandHistory);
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

	
    
   @RequestMapping(value = "/deviceCommandHistoryEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditDeviceCommandHistory(HttpServletRequest request) {
		System.out.println("DeviceCommandHistory controller :deviceCommandHistoryEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/process/deviceCommandHistoryEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			DeviceCommandHistory deviceCommandHistory = new DeviceCommandHistory();
			mv.addObject("deviceCommandHistory",deviceCommandHistory);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  DeviceCommandHistory deviceCommandHistory = deviceCommandHistoryService.getById(id);
		  mv.addObject("deviceCommandHistory",deviceCommandHistory);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveDeviceCommandHistoryDetail.ef")
    @ResponseBody 
    public String   ajaxSaveDeviceCommandHistoryDetail(@Valid   DeviceCommandHistory deviceCommandHistory,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update DeviceCommandHistory  to update :="+deviceCommandHistory.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "deviceCommandHistory."+fieldError.getField()+"."+fieldError.getCode();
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
    	     deviceCommandHistory.setUpdateBy(user.getUserCode());
        if( deviceCommandHistory.getId()<=0){
             
        	  deviceCommandHistory.setCreateBy(user.getUserCode());
        	  
              Result result=deviceCommandHistoryService.addDeviceCommandHistory(deviceCommandHistory);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			DeviceCommandHistory deviceCommandHistoryEdit= (DeviceCommandHistory)( deviceCommandHistoryService.getById(deviceCommandHistory.getId()));
			String createByOrginal= deviceCommandHistoryEdit.getCreateBy();
			Date   creteDatetimeOrginal= deviceCommandHistoryEdit.getCreateDatetime();
			if(deviceCommandHistoryEdit.getVersion()!=deviceCommandHistory.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          deviceCommandHistoryEdit.setCode(deviceCommandHistory.getCode());
       	          deviceCommandHistoryEdit.setNameCn(deviceCommandHistory.getNameCn());
       	          deviceCommandHistoryEdit.setNameEn(deviceCommandHistory.getNameEn());
       	          deviceCommandHistoryEdit.setCreateBy(deviceCommandHistory.getCreateBy());
       	          deviceCommandHistoryEdit.setUpdateBy(deviceCommandHistory.getUpdateBy());
       	          deviceCommandHistoryEdit.setCreateDatetime(deviceCommandHistory.getCreateDatetime());
       	          deviceCommandHistoryEdit.setUpdateDatetime(deviceCommandHistory.getUpdateDatetime());
       	          deviceCommandHistoryEdit.setVersion(deviceCommandHistory.getVersion());
       	          deviceCommandHistoryEdit.setDeviceCode(deviceCommandHistory.getDeviceCode());
       	          deviceCommandHistoryEdit.setId(deviceCommandHistory.getId());
       	          deviceCommandHistoryEdit.setOccurDatetime(deviceCommandHistory.getOccurDatetime());
       	          deviceCommandHistoryEdit.setParameterCode(deviceCommandHistory.getParameterCode());
       	          deviceCommandHistoryEdit.setDigitalValue(deviceCommandHistory.getDigitalValue());
			
			//deviceCommandHistoryEdit.setCode(deviceCommandHistory.getCode());
			//deviceCommandHistoryEdit.setNameCn(deviceCommandHistory.getNameCn());
			//deviceCommandHistoryEdit.setNameEn(deviceCommandHistory.getNameEn());
			
			deviceCommandHistoryEdit.increaseVersion();
			deviceCommandHistoryEdit.setUpdateDatetime(new Date());
			deviceCommandHistoryEdit.setUpdateBy(user.getUserCode());
			
			deviceCommandHistoryEdit.setCreateBy(createByOrginal);
			deviceCommandHistoryEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= deviceCommandHistoryService.updateDeviceCommandHistory( deviceCommandHistoryEdit);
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
