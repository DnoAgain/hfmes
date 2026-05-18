package com.proiot.bas.controller;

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
import com.proiot.bas.domain.FactoryZone;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.bas.service.FactoryZoneService;
import com.proiot.bas.service.impl.FactoryZoneServiceImpl;
import com.proiot.bas.view.FactoryZoneListExcelView;
import com.proiot.bas.view.FactoryZoneListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/bas")
public class FactoryZoneController extends BaseController {
	@Autowired
	private FactoryZoneServiceImpl factoryZoneService;

	@PostConstruct
	public void register() {
		logger.debug("FactoryZoneController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end FactoryZoneController will destory");
	}

	@RequestMapping(value = "/factoryZoneList.ef")
	public String startPage() {
		return "bas/factoryZoneList";
	}

	@RequestMapping(value = "/ajaxSearchFactoryZoneList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchFactoryZoneList(
			HttpServletRequest request) {
		logger.info("FactoryZone Controller ajaxSearch FactoryZone List----");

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

		PaginationSupport page = factoryZoneService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateFactoryZone.ef")
	@ResponseBody
	public String ajaxUpdateFactoryZone(HttpServletRequest request) {
		System.out.println("FactoryZone Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			FactoryZone factoryZone = (FactoryZone) (factoryZoneService
					.getById(id));

			factoryZone.setCode(code);
			factoryZone.setNameCn(nameCn);
			factoryZone.setNameEn(nameEn);
			

			factoryZone.increaseVersion();
			factoryZone.setUpdateDatetime(new Date());
			factoryZoneService.updateFactoryZone(factoryZone);
			logger.debug("updatefactoryZone nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ factoryZone.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			FactoryZone factoryZone = new FactoryZone();

			factoryZone.setCode(code);
			factoryZone.setNameCn(nameCn);
			factoryZone.setNameEn(nameEn);
			//factoryZone.setEmail(email);
			factoryZone.setVersion(1);
			factoryZone.setUpdateDatetime(new Date());
			factoryZone.setCreateDatetime(new Date());
			factoryZoneService.addFactoryZone(factoryZone);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteFactoryZonees.ef")
	@ResponseBody
	public String ajaxDeleteFactoryZonees(HttpServletRequest request) {
		System.out
				.println("FactoryZone controller :ajaxDelete FactoryZonees.ef ");
		String factoryZoneIdStr = request.getParameter("factoryZoneId");
		String[] factoryZoneIdStrs = StringUtils.split(factoryZoneIdStr, ",");
		for (int i = 0; i < factoryZoneIdStrs.length; i++) {
			System.out
					.println("factoryZone controller :start delete rows  data factoryZone:"
							+ factoryZoneIdStrs[i]);
			int factoryZoneId = Integer.valueOf(factoryZoneIdStrs[i])
					.intValue();
			factoryZoneService.deleteFactoryZone(factoryZoneId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportFactoryZoneListToExcel.ef")
	public ModelAndView exportFactoryZoneListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportFactoryZoneListToExcel  rowsPerPageStr:"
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

		List retList = factoryZoneService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		FactoryZoneListExcelView view = new FactoryZoneListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("factoryZoneList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportFactoryZoneListToPDF.ef")
	public ModelAndView exportFactoryZoneListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportFactoryZoneListToPDF   rowsPerPageStr:"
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

		List retList = factoryZoneService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :FactoryZoneListItext5PDFView view = new FactoryZoneListItext5PDFView(rectangle.rotate());
		
		FactoryZoneListItext5PDFView view = new FactoryZoneListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("factoryZoneList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportFactoryZoneCurrentListToExcel.ef")
	public ModelAndView exportFactoryZoneCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportfactoryZone current page  rowsPerPageStr:"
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

		PaginationSupport page = factoryZoneService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("factoryZoneList", page.getItems());
		md.setView(new FactoryZoneListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportFactoryZoneCurrentListToPDF.ef")
	public ModelAndView exportFactoryZoneCurrentListToPDF(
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
				.println(" exportfactoryZoneCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = factoryZoneService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//FactoryZoneListItext5PDFView view = new FactoryZoneListItext5PDFView(rectangle.rotate());
		
		FactoryZoneListItext5PDFView view = new FactoryZoneListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("factoryZoneList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadFactoryZoneList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadFactoryZoneList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadFactoryZoneList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("FactoryZone Controller ajaxUploadFactoryZoneList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadFactoryZoneListByFile(files[i]);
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
	
	
	public int uploadFactoryZoneListByFile(MultipartFile file) {
		logger.info("uploadfactoryZoneListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("FactoryZoneController ajaxUpload FactoryZone List.ef- is not empty ,file name:"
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
					logger.debug("uploadfactoryZoneListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						FactoryZone factoryZone = new FactoryZone();
						factoryZone.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						factoryZone.setNameEn(getCellFormatValue(row
								.getCell(1)));
						factoryZone.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//factoryZone.setEmail(getCellFormatValue(row.getCell(3)));
						factoryZone.setUpdateDatetime(new Date());
						factoryZone.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(factoryZone.getCode())
								&& ! StringUtils.isBlank(factoryZone.getNameCn())
								&& ! StringUtils.isBlank(factoryZone.getNameEn())) {

							System.out.println("factoryZone:" + factoryZone.toString());
							factoryZoneService.addFactoryZone(factoryZone);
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

	
    
   @RequestMapping(value = "/factoryZoneEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditFactoryZone(HttpServletRequest request) {
		System.out.println("FactoryZone controller :factoryZoneEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/bas/factoryZoneEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			FactoryZone factoryZone = new FactoryZone();
			mv.addObject("factoryZone",factoryZone);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  FactoryZone factoryZone = factoryZoneService.getById(id);
		  mv.addObject("factoryZone",factoryZone);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveFactoryZoneDetail.ef")
    @ResponseBody 
    public String   ajaxSaveFactoryZoneDetail(@Valid   FactoryZone factoryZone,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update FactoryZone  to update :="+factoryZone.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "factoryZone."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( factoryZone.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  factoryZone.setCreateBy(user.getUserCode());
        	  factoryZone.setUpdateBy(user.getUserCode());
              Result result=factoryZoneService.addFactoryZone(factoryZone);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			FactoryZone factoryZoneEdit= (FactoryZone)( factoryZoneService.getById(factoryZone.getId()));
			if(factoryZoneEdit.getVersion()!=factoryZone.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			factoryZoneEdit.setCode(factoryZone.getCode());
			factoryZoneEdit.setNameCn(factoryZone.getNameCn());
			factoryZoneEdit.setNameEn(factoryZone.getNameEn());
			factoryZoneEdit.increaseVersion();
			factoryZoneEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    factoryZoneEdit.setUpdateBy(user.getUserCode());
	        Result result= factoryZoneService.updateFactoryZone( factoryZoneEdit);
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
