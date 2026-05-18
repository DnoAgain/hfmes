package com.proiot.product.controller;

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
import com.proiot.product.domain.BreakerProductPartsconfig;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.service.BreakerProductPartsconfigService;
import com.proiot.product.service.impl.BreakerProductPartsconfigServiceImpl;
import com.proiot.product.view.BreakerProductPartsconfigListExcelView;
import com.proiot.product.view.BreakerProductPartsconfigListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/product")
public class BreakerProductPartsconfigController extends BaseController {
	@Autowired
	private BreakerProductPartsconfigServiceImpl breakerProductPartsconfigService;

	@PostConstruct
	public void register() {
		logger.debug("BreakerProductPartsconfigController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end BreakerProductPartsconfigController will destory");
	}

	@RequestMapping(value = "/breakerProductPartsconfigList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("product/breakerProductPartsconfigList");
	    return mv;
		//return "product/breakerProductPartsconfigList";
	}

	@RequestMapping(value = "/ajaxSearchBreakerProductPartsconfigList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchBreakerProductPartsconfigList(
			HttpServletRequest request) {
		logger.info("BreakerProductPartsconfig Controller ajaxSearch BreakerProductPartsconfig List----");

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

		PaginationSupport page = breakerProductPartsconfigService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateBreakerProductPartsconfig.ef")
	@ResponseBody
	public String ajaxUpdateBreakerProductPartsconfig(HttpServletRequest request) {
		System.out.println("BreakerProductPartsconfig Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			BreakerProductPartsconfig breakerProductPartsconfig = (BreakerProductPartsconfig) (breakerProductPartsconfigService
					.getById(id));

			breakerProductPartsconfig.setCode(code);
			breakerProductPartsconfig.setNameCn(nameCn);
			breakerProductPartsconfig.setNameEn(nameEn);
			

			breakerProductPartsconfig.increaseVersion();
			breakerProductPartsconfig.setUpdateDatetime(new Date());
			breakerProductPartsconfigService.updateBreakerProductPartsconfig(breakerProductPartsconfig);
			logger.debug("updatebreakerProductPartsconfig nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ breakerProductPartsconfig.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			BreakerProductPartsconfig breakerProductPartsconfig = new BreakerProductPartsconfig();
			breakerProductPartsconfig.setCode(code);
			breakerProductPartsconfig.setNameCn(nameCn);
			breakerProductPartsconfig.setNameEn(nameEn);
			breakerProductPartsconfig.setVersion(1);
			breakerProductPartsconfig.setUpdateDatetime(new Date());
			breakerProductPartsconfig.setCreateDatetime(new Date());
			breakerProductPartsconfigService.addBreakerProductPartsconfig(breakerProductPartsconfig);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteBreakerProductPartsconfiges.ef")
	@ResponseBody
	public String ajaxDeleteBreakerProductPartsconfiges(HttpServletRequest request) {
		System.out
				.println("BreakerProductPartsconfig controller :ajaxDelete BreakerProductPartsconfiges.ef ");
		String breakerProductPartsconfigIdStr = request.getParameter("breakerProductPartsconfigId");
		String[] breakerProductPartsconfigIdStrs = StringUtils.split(breakerProductPartsconfigIdStr, ",");
		for (int i = 0; i < breakerProductPartsconfigIdStrs.length; i++) {
			System.out
					.println("breakerProductPartsconfig controller :start delete rows  data breakerProductPartsconfig:"
							+ breakerProductPartsconfigIdStrs[i]);
			int breakerProductPartsconfigId = Integer.valueOf(breakerProductPartsconfigIdStrs[i])
					.intValue();
			breakerProductPartsconfigService.deleteBreakerProductPartsconfig(breakerProductPartsconfigId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportBreakerProductPartsconfigListToExcel.ef")
	public ModelAndView exportBreakerProductPartsconfigListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportBreakerProductPartsconfigListToExcel  rowsPerPageStr:"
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

		List retList = breakerProductPartsconfigService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		BreakerProductPartsconfigListExcelView view = new BreakerProductPartsconfigListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("breakerProductPartsconfigList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportBreakerProductPartsconfigListToPDF.ef")
	public ModelAndView exportBreakerProductPartsconfigListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportBreakerProductPartsconfigListToPDF   rowsPerPageStr:"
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

		List retList = breakerProductPartsconfigService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :BreakerProductPartsconfigListItext5PDFView view = new BreakerProductPartsconfigListItext5PDFView(rectangle.rotate());
		
		BreakerProductPartsconfigListItext5PDFView view = new BreakerProductPartsconfigListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("breakerProductPartsconfigList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportBreakerProductPartsconfigCurrentListToExcel.ef")
	public ModelAndView exportBreakerProductPartsconfigCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportbreakerProductPartsconfig current page  rowsPerPageStr:"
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

		PaginationSupport page = breakerProductPartsconfigService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("breakerProductPartsconfigList", page.getItems());
		md.setView(new BreakerProductPartsconfigListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportBreakerProductPartsconfigCurrentListToPDF.ef")
	public ModelAndView exportBreakerProductPartsconfigCurrentListToPDF(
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
				.println(" exportbreakerProductPartsconfigCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = breakerProductPartsconfigService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//BreakerProductPartsconfigListItext5PDFView view = new BreakerProductPartsconfigListItext5PDFView(rectangle.rotate());
		
		BreakerProductPartsconfigListItext5PDFView view = new BreakerProductPartsconfigListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("breakerProductPartsconfigList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadBreakerProductPartsconfigList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadBreakerProductPartsconfigList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadBreakerProductPartsconfigList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("BreakerProductPartsconfig Controller ajaxUploadBreakerProductPartsconfigList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadBreakerProductPartsconfigListByFile(files[i]);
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
	
	
	public int uploadBreakerProductPartsconfigListByFile(MultipartFile file) {
		logger.info("uploadbreakerProductPartsconfigListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("BreakerProductPartsconfigController ajaxUpload BreakerProductPartsconfig List.ef- is not empty ,file name:"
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
					logger.debug("uploadbreakerProductPartsconfigListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						BreakerProductPartsconfig breakerProductPartsconfig = new BreakerProductPartsconfig();
						breakerProductPartsconfig.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						breakerProductPartsconfig.setNameEn(getCellFormatValue(row
								.getCell(1)));
						breakerProductPartsconfig.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//breakerProductPartsconfig.setEmail(getCellFormatValue(row.getCell(3)));
						breakerProductPartsconfig.setUpdateDatetime(new Date());
						breakerProductPartsconfig.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(breakerProductPartsconfig.getCode())
								&& ! StringUtils.isBlank(breakerProductPartsconfig.getNameCn())
								&& ! StringUtils.isBlank(breakerProductPartsconfig.getNameEn())) {

							System.out.println("breakerProductPartsconfig:" + breakerProductPartsconfig.toString());
							breakerProductPartsconfigService.addBreakerProductPartsconfig(breakerProductPartsconfig);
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

	
    
   @RequestMapping(value = "/breakerProductPartsconfigEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditBreakerProductPartsconfig(HttpServletRequest request) {
		System.out.println("BreakerProductPartsconfig controller :breakerProductPartsconfigEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/product/breakerProductPartsconfigEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			BreakerProductPartsconfig breakerProductPartsconfig = new BreakerProductPartsconfig();
			mv.addObject("breakerProductPartsconfig",breakerProductPartsconfig);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  BreakerProductPartsconfig breakerProductPartsconfig = breakerProductPartsconfigService.getById(id);
		  mv.addObject("breakerProductPartsconfig",breakerProductPartsconfig);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveBreakerProductPartsconfigDetail.ef")
    @ResponseBody 
    public String   ajaxSaveBreakerProductPartsconfigDetail(@Valid   BreakerProductPartsconfig breakerProductPartsconfig,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update BreakerProductPartsconfig  to update :="+breakerProductPartsconfig.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "breakerProductPartsconfig."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( breakerProductPartsconfig.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  breakerProductPartsconfig.setCreateBy(user.getUserCode());
        	  breakerProductPartsconfig.setUpdateBy(user.getUserCode());
              Result result=breakerProductPartsconfigService.addBreakerProductPartsconfig(breakerProductPartsconfig);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			BreakerProductPartsconfig breakerProductPartsconfigEdit= (BreakerProductPartsconfig)( breakerProductPartsconfigService.getById(breakerProductPartsconfig.getId()));
			if(breakerProductPartsconfigEdit.getVersion()!=breakerProductPartsconfig.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          breakerProductPartsconfigEdit.setId(breakerProductPartsconfig.getId());
       	          breakerProductPartsconfigEdit.setCode(breakerProductPartsconfig.getCode());
       	          breakerProductPartsconfigEdit.setNameCn(breakerProductPartsconfig.getNameCn());
       	          breakerProductPartsconfigEdit.setNameEn(breakerProductPartsconfig.getNameEn());
       	          breakerProductPartsconfigEdit.setCreateBy(breakerProductPartsconfig.getCreateBy());
       	          breakerProductPartsconfigEdit.setUpdateBy(breakerProductPartsconfig.getUpdateBy());
       	          breakerProductPartsconfigEdit.setCreateDatetime(breakerProductPartsconfig.getCreateDatetime());
       	          breakerProductPartsconfigEdit.setUpdateDatetime(breakerProductPartsconfig.getUpdateDatetime());
       	          breakerProductPartsconfigEdit.setVersion(breakerProductPartsconfig.getVersion());
       	          breakerProductPartsconfigEdit.setDevicepartCode(breakerProductPartsconfig.getDevicepartCode());
       	          breakerProductPartsconfigEdit.setQty(breakerProductPartsconfig.getQty());
       	          breakerProductPartsconfigEdit.setUnit(breakerProductPartsconfig.getUnit());
			
			//breakerProductPartsconfigEdit.setCode(breakerProductPartsconfig.getCode());
			//breakerProductPartsconfigEdit.setNameCn(breakerProductPartsconfig.getNameCn());
			//breakerProductPartsconfigEdit.setNameEn(breakerProductPartsconfig.getNameEn());
			breakerProductPartsconfigEdit.increaseVersion();
			breakerProductPartsconfigEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    breakerProductPartsconfigEdit.setUpdateBy(user.getUserCode());
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
	        Result result= breakerProductPartsconfigService.updateBreakerProductPartsconfig( breakerProductPartsconfigEdit);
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
