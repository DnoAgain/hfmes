package com.proiot.bas.controller;

import java.io.File;
import java.text.DecimalFormat;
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

import org.apache.poi.xssf.usermodel.XSSFSheet;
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
import com.proiot.bas.domain.AlarmCode;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.bas.service.AlarmCodeService;
import com.proiot.bas.service.impl.AlarmCodeServiceImpl;
import com.proiot.bas.view.AlarmCodeListExcelView;
import com.proiot.bas.view.AlarmCodeListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/bas")
public class AlarmCodeController extends BaseController {
	@Autowired
	private AlarmCodeServiceImpl alarmCodeService;

	@PostConstruct
	public void register() {
		logger.debug("AlarmCodeController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end AlarmCodeController will destory");
	}

	@RequestMapping(value = "/alarmCodeList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("bas/alarmCodeList");
	    return mv;
		//return "bas/alarmCodeList";
	}

	@RequestMapping(value = "/ajaxSearchAlarmCodeList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchAlarmCodeList(
			HttpServletRequest request) {
		logger.info("AlarmCode Controller ajaxSearch AlarmCode List----");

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

		PaginationSupport page = alarmCodeService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateAlarmCode.ef")
	@ResponseBody
	public String ajaxUpdateAlarmCode(HttpServletRequest request) {
		System.out.println("AlarmCode Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			AlarmCode alarmCode = (AlarmCode) (alarmCodeService
					.getById(id));

			alarmCode.setCode(code);
			alarmCode.setNameCn(nameCn);
			alarmCode.setNameEn(nameEn);
			

			alarmCode.increaseVersion();
			alarmCode.setUpdateDatetime(new Date());
			alarmCodeService.updateAlarmCode(alarmCode);
			logger.debug("updatealarmCode nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ alarmCode.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			AlarmCode alarmCode = new AlarmCode();
			alarmCode.setCode(code);
			alarmCode.setNameCn(nameCn);
			alarmCode.setNameEn(nameEn);
			alarmCode.setVersion(1);
			alarmCode.setUpdateDatetime(new Date());
			alarmCode.setCreateDatetime(new Date());
			alarmCodeService.addAlarmCode(alarmCode);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteAlarmCodees.ef")
	@ResponseBody
	public String ajaxDeleteAlarmCodees(HttpServletRequest request) {
		System.out
				.println("AlarmCode controller :ajaxDelete AlarmCodees.ef ");
		String alarmCodeIdStr = request.getParameter("alarmCodeId");
		String[] alarmCodeIdStrs = StringUtils.split(alarmCodeIdStr, ",");
		for (int i = 0; i < alarmCodeIdStrs.length; i++) {
			System.out
					.println("alarmCode controller :start delete rows  data alarmCode:"
							+ alarmCodeIdStrs[i]);
			int alarmCodeId = Integer.valueOf(alarmCodeIdStrs[i])
					.intValue();
			//alarmCodeService.deleteAlarmCode(alarmCodeId);
			
			
			Result result=alarmCodeService.deleteAlarmCode(alarmCodeId);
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

	@RequestMapping(value = "/exportAlarmCodeListToExcel.ef")
	public ModelAndView exportAlarmCodeListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportAlarmCodeListToExcel  rowsPerPageStr:"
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

		List retList = alarmCodeService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		AlarmCodeListExcelView view = new AlarmCodeListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("alarmCodeList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportAlarmCodeListToPDF.ef")
	public ModelAndView exportAlarmCodeListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportAlarmCodeListToPDF   rowsPerPageStr:"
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

		List retList = alarmCodeService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :AlarmCodeListItext5PDFView view = new AlarmCodeListItext5PDFView(rectangle.rotate());
		
		AlarmCodeListItext5PDFView view = new AlarmCodeListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("alarmCodeList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportAlarmCodeCurrentListToExcel.ef")
	public ModelAndView exportAlarmCodeCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportalarmCode current page  rowsPerPageStr:"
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

		PaginationSupport page = alarmCodeService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("alarmCodeList", page.getItems());
		md.setView(new AlarmCodeListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportAlarmCodeCurrentListToPDF.ef")
	public ModelAndView exportAlarmCodeCurrentListToPDF(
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
				.println(" exportalarmCodeCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = alarmCodeService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//AlarmCodeListItext5PDFView view = new AlarmCodeListItext5PDFView(rectangle.rotate());
		
		AlarmCodeListItext5PDFView view = new AlarmCodeListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("alarmCodeList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadAlarmCodeList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadAlarmCodeList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadAlarmCodeList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("AlarmCode Controller ajaxUploadAlarmCodeList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadAlarmCodeListByFile(files[i]);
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
	
	
	public int uploadAlarmCodeListByFile(MultipartFile file) {
		logger.info("uploadalarmCodeListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("AlarmCodeController ajaxUpload AlarmCode List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());;
				XSSFSheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				
				
				
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadalarmCodeListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 2; i <= 225; i++) {
						row = sheet.getRow(i);
						AlarmCode alarmCode = new AlarmCode();
//						String str=getCellFormatValue(row
//								.getCell(0));
//						float s= Float.valueOf(str);
//						int id=(int)s;
//						alarmCode.setId(id);
						String cellValue = getCellFormatValue(row.getCell(0));
						if (cellValue.endsWith(".0")) {
						    cellValue = cellValue.substring(0, cellValue.length() - 2);
						}
						alarmCode.setCode(cellValue);
						alarmCode.setNameCn(getCellFormatValue(row
								.getCell(1)));
						alarmCode.setAlarmReason(getCellFormatValue(row
								.getCell(3)));
//						alarmCode.setAlarmSolution(getCellFormatValue(row
//								.getCell(4)));
						alarmCode.setUpdateDatetime(new Date());
						alarmCode.setCreateDatetime(new Date());

							System.out.println("alarmCode:" + alarmCode.toString());
							alarmCodeService.addAlarmCode(alarmCode);
						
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

	
    
   @RequestMapping(value = "/alarmCodeEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditAlarmCode(HttpServletRequest request) {
		System.out.println("AlarmCode controller :alarmCodeEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/bas/alarmCodeEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			AlarmCode alarmCode = new AlarmCode();
			mv.addObject("alarmCode",alarmCode);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  AlarmCode alarmCode = alarmCodeService.getById(id);
		  mv.addObject("alarmCode",alarmCode);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveAlarmCodeDetail.ef")
    @ResponseBody 
    public String   ajaxSaveAlarmCodeDetail(@Valid   AlarmCode alarmCode,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update AlarmCode  to update :="+alarmCode.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "alarmCode."+fieldError.getField()+"."+fieldError.getCode();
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
    	     alarmCode.setUpdateBy(user.getUserCode());
    	     Result validateResult=alarmCodeService.validateUpdate(alarmCode);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( alarmCode.getId()<=0){
             
        	  alarmCode.setCreateBy(user.getUserCode());
        	  
              Result result=alarmCodeService.addAlarmCode(alarmCode);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			AlarmCode alarmCodeEdit= (AlarmCode)( alarmCodeService.getById(alarmCode.getId()));
			String createByOrginal= alarmCodeEdit.getCreateBy();
			Date   creteDatetimeOrginal= alarmCodeEdit.getCreateDatetime();
			if(alarmCodeEdit.getVersion()!=alarmCode.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          alarmCodeEdit.setId(alarmCode.getId());
       	          alarmCodeEdit.setCode(alarmCode.getCode());
       	          alarmCodeEdit.setNameCn(alarmCode.getNameCn());
       	          alarmCodeEdit.setNameEn(alarmCode.getNameEn());
       	          alarmCodeEdit.setCreateBy(alarmCode.getCreateBy());
       	          alarmCodeEdit.setUpdateBy(alarmCode.getUpdateBy());
       	          alarmCodeEdit.setCreateDatetime(alarmCode.getCreateDatetime());
       	          alarmCodeEdit.setUpdateDatetime(alarmCode.getUpdateDatetime());
       	          alarmCodeEdit.setVersion(alarmCode.getVersion());
       	          alarmCodeEdit.setLevel(alarmCode.getLevel());
       	          alarmCodeEdit.setFactoryCode(alarmCode.getFactoryCode());
       	          alarmCodeEdit.setProductlineCode(alarmCode.getProductlineCode());
       	          alarmCodeEdit.setWorkstationCode(alarmCode.getWorkstationCode());
			
			//alarmCodeEdit.setCode(alarmCode.getCode());
			//alarmCodeEdit.setNameCn(alarmCode.getNameCn());
			//alarmCodeEdit.setNameEn(alarmCode.getNameEn());
			
			alarmCodeEdit.increaseVersion();
			alarmCodeEdit.setUpdateDatetime(new Date());
			alarmCodeEdit.setUpdateBy(user.getUserCode());
			
			alarmCodeEdit.setCreateBy(createByOrginal);
			alarmCodeEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= alarmCodeService.updateAlarmCode( alarmCodeEdit);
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
