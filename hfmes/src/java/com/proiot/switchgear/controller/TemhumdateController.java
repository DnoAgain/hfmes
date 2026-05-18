package com.proiot.switchgear.controller;

import java.io.File;
import java.io.IOException;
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
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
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
import rk.netDevice.sdk.p2.HeartbeatData;
import rk.netDevice.sdk.p2.IDataListener;
import rk.netDevice.sdk.p2.LoginData;
import rk.netDevice.sdk.p2.NodeData;
import rk.netDevice.sdk.p2.ParamData;
import rk.netDevice.sdk.p2.ParamIdsData;
import rk.netDevice.sdk.p2.ParamItem;
import rk.netDevice.sdk.p2.RSServer;
import rk.netDevice.sdk.p2.RealTimeData;
import rk.netDevice.sdk.p2.StoreData;
import rk.netDevice.sdk.p2.TelecontrolAck;
import rk.netDevice.sdk.p2.TimmingAck;
import rk.netDevice.sdk.p2.TransDataAck;
import rk.netDevice.sdk.p2.WriteParamAck;

import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.switchgear.domain.Temhumdate;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.switchgear.service.TemhumdateService;
import com.proiot.switchgear.service.impl.TemhumdateServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.switchgear.view.TemhumdateListExcelView;
import com.proiot.switchgear.view.TemhumdateListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/switchgear")
public class TemhumdateController extends BaseController {
	@Autowired
	private TemhumdateServiceImpl temhumdateService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("TemhumdateController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end TemhumdateController will destory");
	}

	@RequestMapping(value = "/temhumdateList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("switchgear/temhumdateList");
	    return mv;
		//return "switchgear/temhumdateList";
	}

	@RequestMapping(value = "/ajaxSearchTemhumdateList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchTemhumdateList(
			HttpServletRequest request) {
		logger.info("Temhumdate Controller ajaxSearch Temhumdate List----");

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

		PaginationSupport page = temhumdateService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateTemhumdate.ef")
	@ResponseBody
	public String ajaxUpdateTemhumdate(HttpServletRequest request) {
		System.out.println("Temhumdate Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Temhumdate temhumdate = (Temhumdate) (temhumdateService
					.getById(id));

			temhumdate.setCode(code);
			temhumdate.setNameCn(nameCn);
			temhumdate.setNameEn(nameEn);
			

			temhumdate.increaseVersion();
			temhumdate.setUpdateDatetime(new Date());
			temhumdateService.updateTemhumdate(temhumdate);
			logger.debug("updatetemhumdate nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ temhumdate.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Temhumdate temhumdate = new Temhumdate();
			temhumdate.setCode(code);
			temhumdate.setNameCn(nameCn);
			temhumdate.setNameEn(nameEn);
			temhumdate.setVersion(1);
			temhumdate.setUpdateDatetime(new Date());
			temhumdate.setCreateDatetime(new Date());
			temhumdateService.addTemhumdate(temhumdate);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteTemhumdatees.ef")
	@ResponseBody
	public String ajaxDeleteTemhumdatees(HttpServletRequest request) {
		System.out
				.println("Temhumdate controller :ajaxDelete Temhumdatees.ef ");
		String temhumdateIdStr = request.getParameter("temhumdateId");
		String[] temhumdateIdStrs = StringUtils.split(temhumdateIdStr, ",");
		for (int i = 0; i < temhumdateIdStrs.length; i++) {
			System.out
					.println("temhumdate controller :start delete rows  data temhumdate:"
							+ temhumdateIdStrs[i]);
			int temhumdateId = Integer.valueOf(temhumdateIdStrs[i])
					.intValue();
			//temhumdateService.deleteTemhumdate(temhumdateId);
			
			
			Result result=temhumdateService.deleteTemhumdate(temhumdateId);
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

	@RequestMapping(value = "/exportTemhumdateListToExcel.ef")
	public ModelAndView exportTemhumdateListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportTemhumdateListToExcel  rowsPerPageStr:"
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

		List retList = temhumdateService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		TemhumdateListExcelView view = new TemhumdateListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("temhumdateList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportTemhumdateListToPDF.ef")
	public ModelAndView exportTemhumdateListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportTemhumdateListToPDF   rowsPerPageStr:"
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

		List retList = temhumdateService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :TemhumdateListItext5PDFView view = new TemhumdateListItext5PDFView(rectangle.rotate());
		
		TemhumdateListItext5PDFView view = new TemhumdateListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("temhumdateList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportTemhumdateCurrentListToExcel.ef")
	public ModelAndView exportTemhumdateCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exporttemhumdate current page  rowsPerPageStr:"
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

		PaginationSupport page = temhumdateService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("temhumdateList", page.getItems());
		md.setView(new TemhumdateListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportTemhumdateCurrentListToPDF.ef")
	public ModelAndView exportTemhumdateCurrentListToPDF(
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
				.println(" exporttemhumdateCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = temhumdateService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//TemhumdateListItext5PDFView view = new TemhumdateListItext5PDFView(rectangle.rotate());
		
		TemhumdateListItext5PDFView view = new TemhumdateListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("temhumdateList", page.getItems());
		md.setView(view);
		return md;
	}
	
	

	/*
	 * public String ajaxUploadTemhumdateList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadTemhumdateList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadTemhumdateList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Temhumdate Controller ajaxUploadTemhumdateList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadTemhumdateListByFile(files[i]);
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
	
	
	public int uploadTemhumdateListByFile(MultipartFile file) {
		logger.info("uploadtemhumdateListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("TemhumdateController ajaxUpload Temhumdate List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				//POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				//HSSFWorkbook wb = new HSSFWorkbook(fs);
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
			  
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadtemhumdateListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Temhumdate temhumdate = new Temhumdate();
						temhumdate.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						temhumdate.setNameEn(getCellFormatValue(row
								.getCell(1)));
						temhumdate.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//temhumdate.setEmail(getCellFormatValue(row.getCell(3)));
						temhumdate.setUpdateDatetime(new Date());
						temhumdate.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(temhumdate.getCode())
								&& ! StringUtils.isBlank(temhumdate.getNameCn())
								&& ! StringUtils.isBlank(temhumdate.getNameEn())) {

							System.out.println("temhumdate:" + temhumdate.toString());
							temhumdateService.addTemhumdate(temhumdate);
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

	
    
   @RequestMapping(value = "/temhumdateEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditTemhumdate(HttpServletRequest request) {
		System.out.println("Temhumdate controller :temhumdateEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/switchgear/temhumdateEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Temhumdate temhumdate = new Temhumdate();
			mv.addObject("temhumdate",temhumdate);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Temhumdate temhumdate = temhumdateService.getById(id);
		  mv.addObject("temhumdate",temhumdate);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/temhumdateCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditTemhumdateCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/switchgear/temhumdateEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		Temhumdate temhumdate = temhumdateService.getById(id);
		temhumdate.setId(0);
		mv.addObject("temhumdate",temhumdate);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveTemhumdateDetail.ef")
    @ResponseBody 
    public String   ajaxSaveTemhumdateDetail(@Valid   Temhumdate temhumdate,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Temhumdate  to update :="+temhumdate.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "temhumdate."+fieldError.getField()+"."+fieldError.getCode();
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
    	     temhumdate.setUpdateBy(user.getUserCode());
    	     Result validateResult=temhumdateService.validateUpdate(temhumdate);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( temhumdate.getId()<=0){
             
        	  temhumdate.setCreateBy(user.getUserCode());
        	  
              Result result=temhumdateService.addTemhumdate(temhumdate);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Temhumdate temhumdateEdit= (Temhumdate)( temhumdateService.getById(temhumdate.getId()));
			String createByOrginal= temhumdateEdit.getCreateBy();
			Date   creteDatetimeOrginal= temhumdateEdit.getCreateDatetime();
			if(temhumdateEdit.getVersion()!=temhumdate.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          temhumdateEdit.setId(temhumdate.getId());
       	          temhumdateEdit.setCode(temhumdate.getCode());
       	          temhumdateEdit.setNameEn(temhumdate.getNameEn());
       	          temhumdateEdit.setNameCn(temhumdate.getNameCn());
       	          temhumdateEdit.setCreateBy(temhumdate.getCreateBy());
       	          temhumdateEdit.setUpdateBy(temhumdate.getUpdateBy());
       	          temhumdateEdit.setCreateDatetime(temhumdate.getCreateDatetime());
       	          temhumdateEdit.setUpdateDatetime(temhumdate.getUpdateDatetime());
       	          temhumdateEdit.setVersion(temhumdate.getVersion());
       	          temhumdateEdit.setTem(temhumdate.getTem());
       	          temhumdateEdit.setHum(temhumdate.getHum());
			
			//temhumdateEdit.setCode(temhumdate.getCode());
			//temhumdateEdit.setNameCn(temhumdate.getNameCn());
			//temhumdateEdit.setNameEn(temhumdate.getNameEn());
			
			temhumdateEdit.increaseVersion();
			temhumdateEdit.setUpdateDatetime(new Date());
			temhumdateEdit.setUpdateBy(user.getUserCode());
			
			temhumdateEdit.setCreateBy(createByOrginal);
			temhumdateEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= temhumdateService.updateTemhumdate( temhumdateEdit);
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
