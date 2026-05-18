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
import com.proiot.process.domain.DeviceCommandLatest;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.DeviceCommandLatestService;
import com.proiot.process.service.impl.DeviceCommandLatestServiceImpl;
import com.proiot.process.view.DeviceCommandLatestListExcelView;
import com.proiot.process.view.DeviceCommandLatestListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class DeviceCommandLatestController extends BaseController {
	@Autowired
	private DeviceCommandLatestServiceImpl deviceCommandLatestService;

	@PostConstruct
	public void register() {
		logger.debug("DeviceCommandLatestController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end DeviceCommandLatestController will destory");
	}

	@RequestMapping(value = "/deviceCommandLatestList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/deviceCommandLatestList");
	    return mv;
		//return "process/deviceCommandLatestList";
	}

	@RequestMapping(value = "/ajaxSearchDeviceCommandLatestList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchDeviceCommandLatestList(
			HttpServletRequest request) {
		logger.info("DeviceCommandLatest Controller ajaxSearch DeviceCommandLatest List----");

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

		PaginationSupport page = deviceCommandLatestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateDeviceCommandLatest.ef")
	@ResponseBody
	public String ajaxUpdateDeviceCommandLatest(HttpServletRequest request) {
		System.out.println("DeviceCommandLatest Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			DeviceCommandLatest deviceCommandLatest = (DeviceCommandLatest) (deviceCommandLatestService
					.getById(id));

			deviceCommandLatest.setCode(code);
			deviceCommandLatest.setNameCn(nameCn);
			deviceCommandLatest.setNameEn(nameEn);
			

			deviceCommandLatest.increaseVersion();
			deviceCommandLatest.setUpdateDatetime(new Date());
			deviceCommandLatestService.updateDeviceCommandLatest(deviceCommandLatest);
			logger.debug("updatedeviceCommandLatest nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ deviceCommandLatest.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			DeviceCommandLatest deviceCommandLatest = new DeviceCommandLatest();
			deviceCommandLatest.setCode(code);
			deviceCommandLatest.setNameCn(nameCn);
			deviceCommandLatest.setNameEn(nameEn);
			deviceCommandLatest.setVersion(1);
			deviceCommandLatest.setUpdateDatetime(new Date());
			deviceCommandLatest.setCreateDatetime(new Date());
			deviceCommandLatestService.addDeviceCommandLatest(deviceCommandLatest);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteDeviceCommandLatestes.ef")
	@ResponseBody
	public String ajaxDeleteDeviceCommandLatestes(HttpServletRequest request) {
		System.out
				.println("DeviceCommandLatest controller :ajaxDelete DeviceCommandLatestes.ef ");
		String deviceCommandLatestIdStr = request.getParameter("deviceCommandLatestId");
		String[] deviceCommandLatestIdStrs = StringUtils.split(deviceCommandLatestIdStr, ",");
		for (int i = 0; i < deviceCommandLatestIdStrs.length; i++) {
			System.out
					.println("deviceCommandLatest controller :start delete rows  data deviceCommandLatest:"
							+ deviceCommandLatestIdStrs[i]);
			int deviceCommandLatestId = Integer.valueOf(deviceCommandLatestIdStrs[i])
					.intValue();
			deviceCommandLatestService.deleteDeviceCommandLatest(deviceCommandLatestId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportDeviceCommandLatestListToExcel.ef")
	public ModelAndView exportDeviceCommandLatestListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportDeviceCommandLatestListToExcel  rowsPerPageStr:"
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

		List retList = deviceCommandLatestService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		DeviceCommandLatestListExcelView view = new DeviceCommandLatestListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("deviceCommandLatestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportDeviceCommandLatestListToPDF.ef")
	public ModelAndView exportDeviceCommandLatestListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportDeviceCommandLatestListToPDF   rowsPerPageStr:"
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

		List retList = deviceCommandLatestService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :DeviceCommandLatestListItext5PDFView view = new DeviceCommandLatestListItext5PDFView(rectangle.rotate());
		
		DeviceCommandLatestListItext5PDFView view = new DeviceCommandLatestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("deviceCommandLatestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportDeviceCommandLatestCurrentListToExcel.ef")
	public ModelAndView exportDeviceCommandLatestCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportdeviceCommandLatest current page  rowsPerPageStr:"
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

		PaginationSupport page = deviceCommandLatestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("deviceCommandLatestList", page.getItems());
		md.setView(new DeviceCommandLatestListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportDeviceCommandLatestCurrentListToPDF.ef")
	public ModelAndView exportDeviceCommandLatestCurrentListToPDF(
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
				.println(" exportdeviceCommandLatestCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = deviceCommandLatestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//DeviceCommandLatestListItext5PDFView view = new DeviceCommandLatestListItext5PDFView(rectangle.rotate());
		
		DeviceCommandLatestListItext5PDFView view = new DeviceCommandLatestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("deviceCommandLatestList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadDeviceCommandLatestList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadDeviceCommandLatestList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadDeviceCommandLatestList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("DeviceCommandLatest Controller ajaxUploadDeviceCommandLatestList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadDeviceCommandLatestListByFile(files[i]);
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
	
	
	public int uploadDeviceCommandLatestListByFile(MultipartFile file) {
		logger.info("uploaddeviceCommandLatestListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("DeviceCommandLatestController ajaxUpload DeviceCommandLatest List.ef- is not empty ,file name:"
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
					logger.debug("uploaddeviceCommandLatestListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						DeviceCommandLatest deviceCommandLatest = new DeviceCommandLatest();
						deviceCommandLatest.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						deviceCommandLatest.setNameEn(getCellFormatValue(row
								.getCell(1)));
						deviceCommandLatest.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//deviceCommandLatest.setEmail(getCellFormatValue(row.getCell(3)));
						deviceCommandLatest.setUpdateDatetime(new Date());
						deviceCommandLatest.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(deviceCommandLatest.getCode())
								&& ! StringUtils.isBlank(deviceCommandLatest.getNameCn())
								&& ! StringUtils.isBlank(deviceCommandLatest.getNameEn())) {

							System.out.println("deviceCommandLatest:" + deviceCommandLatest.toString());
							deviceCommandLatestService.addDeviceCommandLatest(deviceCommandLatest);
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

	
    
   @RequestMapping(value = "/deviceCommandLatestEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditDeviceCommandLatest(HttpServletRequest request) {
		System.out.println("DeviceCommandLatest controller :deviceCommandLatestEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/process/deviceCommandLatestEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			DeviceCommandLatest deviceCommandLatest = new DeviceCommandLatest();
			mv.addObject("deviceCommandLatest",deviceCommandLatest);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  DeviceCommandLatest deviceCommandLatest = deviceCommandLatestService.getById(id);
		  mv.addObject("deviceCommandLatest",deviceCommandLatest);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveDeviceCommandLatestDetail.ef")
    @ResponseBody 
    public String   ajaxSaveDeviceCommandLatestDetail(@Valid   DeviceCommandLatest deviceCommandLatest,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update DeviceCommandLatest  to update :="+deviceCommandLatest.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "deviceCommandLatest."+fieldError.getField()+"."+fieldError.getCode();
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
    	     deviceCommandLatest.setUpdateBy(user.getUserCode());
        if( deviceCommandLatest.getId()<=0){
             
        	  deviceCommandLatest.setCreateBy(user.getUserCode());
        	  
              Result result=deviceCommandLatestService.addDeviceCommandLatest(deviceCommandLatest);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			DeviceCommandLatest deviceCommandLatestEdit= (DeviceCommandLatest)( deviceCommandLatestService.getById(deviceCommandLatest.getId()));
			String createByOrginal= deviceCommandLatestEdit.getCreateBy();
			Date   creteDatetimeOrginal= deviceCommandLatestEdit.getCreateDatetime();
			if(deviceCommandLatestEdit.getVersion()!=deviceCommandLatest.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          deviceCommandLatestEdit.setCode(deviceCommandLatest.getCode());
       	          deviceCommandLatestEdit.setNameCn(deviceCommandLatest.getNameCn());
       	          deviceCommandLatestEdit.setNameEn(deviceCommandLatest.getNameEn());
       	          deviceCommandLatestEdit.setCreateBy(deviceCommandLatest.getCreateBy());
       	          deviceCommandLatestEdit.setUpdateBy(deviceCommandLatest.getUpdateBy());
       	          deviceCommandLatestEdit.setCreateDatetime(deviceCommandLatest.getCreateDatetime());
       	          deviceCommandLatestEdit.setUpdateDatetime(deviceCommandLatest.getUpdateDatetime());
       	          deviceCommandLatestEdit.setVersion(deviceCommandLatest.getVersion());
       	          deviceCommandLatestEdit.setDeviceCode(deviceCommandLatest.getDeviceCode());
       	          deviceCommandLatestEdit.setId(deviceCommandLatest.getId());
       	          deviceCommandLatestEdit.setOccurDatetime(deviceCommandLatest.getOccurDatetime());
       	          deviceCommandLatestEdit.setParameterCode(deviceCommandLatest.getParameterCode());
       	          deviceCommandLatestEdit.setDigitalValue(deviceCommandLatest.getDigitalValue());
			
			//deviceCommandLatestEdit.setCode(deviceCommandLatest.getCode());
			//deviceCommandLatestEdit.setNameCn(deviceCommandLatest.getNameCn());
			//deviceCommandLatestEdit.setNameEn(deviceCommandLatest.getNameEn());
			
			deviceCommandLatestEdit.increaseVersion();
			deviceCommandLatestEdit.setUpdateDatetime(new Date());
			deviceCommandLatestEdit.setUpdateBy(user.getUserCode());
			
			deviceCommandLatestEdit.setCreateBy(createByOrginal);
			deviceCommandLatestEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= deviceCommandLatestService.updateDeviceCommandLatest( deviceCommandLatestEdit);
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
