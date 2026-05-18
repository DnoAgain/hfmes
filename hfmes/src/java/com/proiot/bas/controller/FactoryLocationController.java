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
import com.proiot.bas.domain.FactoryLocation;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.bas.service.FactoryLocationService;
import com.proiot.bas.service.impl.FactoryLocationServiceImpl;
import com.proiot.bas.view.FactoryLocationListExcelView;
import com.proiot.bas.view.FactoryLocationListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/bas")
public class FactoryLocationController extends BaseController {
	@Autowired
	private FactoryLocationServiceImpl factoryLocationService;

	@PostConstruct
	public void register() {
		logger.debug("FactoryLocationController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end FactoryLocationController will destory");
	}

	@RequestMapping(value = "/factoryLocationList.ef")
	public String startPage() {
		return "bas/factoryLocationList";
	}

	@RequestMapping(value = "/ajaxSearchFactoryLocationList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchFactoryLocationList(
			HttpServletRequest request) {
		logger.info("FactoryLocation Controller ajaxSearch FactoryLocation List----");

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

		PaginationSupport page = factoryLocationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateFactoryLocation.ef")
	@ResponseBody
	public String ajaxUpdateFactoryLocation(HttpServletRequest request) {
		System.out.println("FactoryLocation Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			FactoryLocation factoryLocation = (FactoryLocation) (factoryLocationService
					.getById(id));

			factoryLocation.setCode(code);
			factoryLocation.setNameCn(nameCn);
			factoryLocation.setNameEn(nameEn);
			

			factoryLocation.increaseVersion();
			factoryLocation.setUpdateDatetime(new Date());
			factoryLocationService.updateFactoryLocation(factoryLocation);
			logger.debug("updatefactoryLocation nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ factoryLocation.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			FactoryLocation factoryLocation = new FactoryLocation();

			factoryLocation.setCode(code);
			factoryLocation.setNameCn(nameCn);
			factoryLocation.setNameEn(nameEn);
			//factoryLocation.setEmail(email);
			factoryLocation.setVersion(1);
			factoryLocation.setUpdateDatetime(new Date());
			factoryLocation.setCreateDatetime(new Date());
			factoryLocationService.addFactoryLocation(factoryLocation);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteFactoryLocationes.ef")
	@ResponseBody
	public String ajaxDeleteFactoryLocationes(HttpServletRequest request) {
		System.out
				.println("FactoryLocation controller :ajaxDelete FactoryLocationes.ef ");
		String factoryLocationIdStr = request.getParameter("factoryLocationId");
		String[] factoryLocationIdStrs = StringUtils.split(factoryLocationIdStr, ",");
		for (int i = 0; i < factoryLocationIdStrs.length; i++) {
			System.out
					.println("factoryLocation controller :start delete rows  data factoryLocation:"
							+ factoryLocationIdStrs[i]);
			int factoryLocationId = Integer.valueOf(factoryLocationIdStrs[i])
					.intValue();
			factoryLocationService.deleteFactoryLocation(factoryLocationId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportFactoryLocationListToExcel.ef")
	public ModelAndView exportFactoryLocationListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportFactoryLocationListToExcel  rowsPerPageStr:"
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

		List retList = factoryLocationService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		FactoryLocationListExcelView view = new FactoryLocationListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("factoryLocationList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportFactoryLocationListToPDF.ef")
	public ModelAndView exportFactoryLocationListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportFactoryLocationListToPDF   rowsPerPageStr:"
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

		List retList = factoryLocationService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :FactoryLocationListItext5PDFView view = new FactoryLocationListItext5PDFView(rectangle.rotate());
		
		FactoryLocationListItext5PDFView view = new FactoryLocationListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("factoryLocationList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportFactoryLocationCurrentListToExcel.ef")
	public ModelAndView exportFactoryLocationCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportfactoryLocation current page  rowsPerPageStr:"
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

		PaginationSupport page = factoryLocationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("factoryLocationList", page.getItems());
		md.setView(new FactoryLocationListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportFactoryLocationCurrentListToPDF.ef")
	public ModelAndView exportFactoryLocationCurrentListToPDF(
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
				.println(" exportfactoryLocationCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = factoryLocationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//FactoryLocationListItext5PDFView view = new FactoryLocationListItext5PDFView(rectangle.rotate());
		
		FactoryLocationListItext5PDFView view = new FactoryLocationListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("factoryLocationList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadFactoryLocationList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadFactoryLocationList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadFactoryLocationList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("FactoryLocation Controller ajaxUploadFactoryLocationList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadFactoryLocationListByFile(files[i]);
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
	
	
	public int uploadFactoryLocationListByFile(MultipartFile file) {
		logger.info("uploadfactoryLocationListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("FactoryLocationController ajaxUpload FactoryLocation List.ef- is not empty ,file name:"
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
					logger.debug("uploadfactoryLocationListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						FactoryLocation factoryLocation = new FactoryLocation();
						factoryLocation.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						factoryLocation.setNameEn(getCellFormatValue(row
								.getCell(1)));
						factoryLocation.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//factoryLocation.setEmail(getCellFormatValue(row.getCell(3)));
						factoryLocation.setUpdateDatetime(new Date());
						factoryLocation.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(factoryLocation.getCode())
								&& ! StringUtils.isBlank(factoryLocation.getNameCn())
								&& ! StringUtils.isBlank(factoryLocation.getNameEn())) {

							System.out.println("factoryLocation:" + factoryLocation.toString());
							factoryLocationService.addFactoryLocation(factoryLocation);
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

	
    
   @RequestMapping(value = "/factoryLocationEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditFactoryLocation(HttpServletRequest request) {
		System.out.println("FactoryLocation controller :factoryLocationEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/bas/factoryLocationEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			FactoryLocation factoryLocation = new FactoryLocation();
			mv.addObject("factoryLocation",factoryLocation);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  FactoryLocation factoryLocation = factoryLocationService.getById(id);
		  mv.addObject("factoryLocation",factoryLocation);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveFactoryLocationDetail.ef")
    @ResponseBody 
    public String   ajaxSaveFactoryLocationDetail(@Valid   FactoryLocation factoryLocation,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update FactoryLocation  to update :="+factoryLocation.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "factoryLocation."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( factoryLocation.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  factoryLocation.setCreateBy(user.getUserCode());
        	  factoryLocation.setUpdateBy(user.getUserCode());
              Result result=factoryLocationService.addFactoryLocation(factoryLocation);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			FactoryLocation factoryLocationEdit= (FactoryLocation)( factoryLocationService.getById(factoryLocation.getId()));
			if(factoryLocationEdit.getVersion()!=factoryLocation.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			factoryLocationEdit.setCode(factoryLocation.getCode());
			factoryLocationEdit.setNameCn(factoryLocation.getNameCn());
			factoryLocationEdit.setNameEn(factoryLocation.getNameEn());
			factoryLocationEdit.increaseVersion();
			factoryLocationEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    factoryLocationEdit.setUpdateBy(user.getUserCode());
	        Result result= factoryLocationService.updateFactoryLocation( factoryLocationEdit);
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
