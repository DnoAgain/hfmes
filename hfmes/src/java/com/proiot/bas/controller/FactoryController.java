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
import javax.servlet.http.HttpServletResponse;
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

import com.alibaba.fastjson.JSON;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.bas.domain.Factory;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.bas.service.FactoryService;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.view.FactoryListExcelView;
import com.proiot.bas.view.FactoryListItext5PDFView;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/bas")
public class FactoryController extends BaseController {
	@Autowired
	private FactoryServiceImpl factoryService;

	@PostConstruct
	public void register() {
		logger.debug("FactoryController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end FactoryController will destory");
	}

	@RequestMapping(value = "/factoryList.ef")
	public String startPage() {
		return "bas/factoryList";
	}

	@RequestMapping(value = "/ajaxSearchFactoryList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchFactoryList(
			HttpServletRequest request) {
		logger.info("Factory Controller ajaxSearch Factory List----");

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

		PaginationSupport page = factoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List<Factory> retList = page.getItems();
		for( Factory fac :retList){
			System.out.println("ajaxSearchFactoryList.ef  id="+fac.getId()+",code="+fac.getCode()+",namecn="+fac.getNameEn());
		}
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateFactory.ef")
	@ResponseBody
	public String ajaxUpdateFactory(HttpServletRequest request) {
		System.out.println("Factory Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Factory factory = (Factory) (factoryService
					.getById(id));

			factory.setCode(code);
			factory.setNameCn(nameCn);
			factory.setNameEn(nameEn);
			

			factory.increaseVersion();
			factory.setUpdateDatetime(new Date());
			factoryService.updateFactory(factory);
			logger.debug("updatefactory nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ factory.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Factory factory = new Factory();

			factory.setCode(code);
			factory.setNameCn(nameCn);
			factory.setNameEn(nameEn);
			//factory.setEmail(email);
			factory.setVersion(1);
			factory.setUpdateDatetime(new Date());
			factory.setCreateDatetime(new Date());
			factoryService.addFactory(factory);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteFactoryes.ef")
	@ResponseBody
	public String ajaxDeleteFactoryes(HttpServletRequest request) {
		System.out
				.println("Factory controller :ajaxDelete Factoryes.ef ");
		String factoryIdStr = request.getParameter("factoryId");
		String[] factoryIdStrs = StringUtils.split(factoryIdStr, ",");
		for (int i = 0; i < factoryIdStrs.length; i++) {
			System.out
					.println("factory controller :start delete rows  data factory:"
							+ factoryIdStrs[i]);
			int factoryId = Integer.valueOf(factoryIdStrs[i])
					.intValue();
			Result result=factoryService.deleteFactory(factoryId);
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

	@RequestMapping(value = "/exportFactoryListToExcel.ef")
	public ModelAndView exportFactoryListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportFactoryListToExcel  rowsPerPageStr:"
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

		List retList = factoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		FactoryListExcelView view = new FactoryListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("factoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportFactoryListToPDF.ef")
	public ModelAndView exportFactoryListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportFactoryListToPDF   rowsPerPageStr:"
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

		List retList = factoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :FactoryListItext5PDFView view = new FactoryListItext5PDFView(rectangle.rotate());
		
		FactoryListItext5PDFView view = new FactoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("factoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportFactoryCurrentListToExcel.ef")
	public ModelAndView exportFactoryCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportfactory current page  rowsPerPageStr:"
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

		PaginationSupport page = factoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("factoryList", page.getItems());
		md.setView(new FactoryListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportFactoryCurrentListToPDF.ef")
	public ModelAndView exportFactoryCurrentListToPDF(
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
				.println(" exportfactoryCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = factoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//FactoryListItext5PDFView view = new FactoryListItext5PDFView(rectangle.rotate());
		
		FactoryListItext5PDFView view = new FactoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("factoryList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadFactoryList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadFactoryList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadFactoryList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Factory Controller ajaxUploadFactoryList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadFactoryListByFile(files[i]);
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
	
	
	public int uploadFactoryListByFile(MultipartFile file) {
		logger.info("uploadfactoryListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("FactoryController ajaxUpload Factory List.ef- is not empty ,file name:"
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
					logger.debug("uploadfactoryListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Factory factory = new Factory();
						factory.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						factory.setNameEn(getCellFormatValue(row
								.getCell(1)));
						factory.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//factory.setEmail(getCellFormatValue(row.getCell(3)));
						factory.setUpdateDatetime(new Date());
						factory.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(factory.getCode())
								&& ! StringUtils.isBlank(factory.getNameCn())
								&& ! StringUtils.isBlank(factory.getNameEn())) {

							System.out.println("factory:" + factory.toString());
							factoryService.addFactory(factory);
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

	
    
   @RequestMapping(value = "/factoryEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditFactory(HttpServletRequest request) {
		System.out.println("Factory controller :factoryEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/bas/factoryEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Factory factory = new Factory();
			mv.addObject("factory",factory);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Factory factory = factoryService.getById(id);
		  mv.addObject("factory",factory);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveFactoryDetail.ef")
    @ResponseBody 
    public String   ajaxSaveFactoryDetail(@Valid   Factory factory,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Factory  to update :="+factory.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "factory."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	   Result validateResult=factoryService.validateUpdate(factory);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
    	    System.out.println("isDefault="+factory.getIsDefault());
        if( factory.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  factory.setCreateBy(user.getUserCode());
        	  factory.setUpdateBy(user.getUserCode());
              Result result=factoryService.addFactory(factory);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Factory factoryEdit= (Factory)( factoryService.getById(factory.getId()));
			if(factoryEdit.getVersion()!=factory.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			factoryEdit.setCode(factory.getCode());
			factoryEdit.setNameCn(factory.getNameCn());
			factoryEdit.setNameEn(factory.getNameEn());
			factoryEdit.setAddress(factory.getAddress());
			factoryEdit.setIsDefault(factory.getIsDefault());
			factoryEdit.increaseVersion();
			factoryEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    factoryEdit.setUpdateBy(user.getUserCode());
	        Result result= factoryService.updateFactory( factoryEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
    @RequestMapping("/getFactoryAutoList.ef")
	@ResponseBody
	public String getAutoList1(HttpServletRequest request,
			HttpServletResponse response) {

		String nameCnPrefix = request.getParameter("nameCnPrefix");
		List<Factory> facList = factoryService
				.getFactoryListByNamecnPrefix(nameCnPrefix);
		StringBuffer bf = new StringBuffer();
		bf.append("[");
		for (int i = 0; i < facList.size(); i++) {
			Factory fac = (Factory) (facList.get(i));
			if (i > 0)
				bf.append(",");
			bf.append(fac.getNameEn());
		}
		bf.append("]");
		/*
		 * try{ response.getWriter().write(bf.toString());
		 * response.getWriter().flush(); }catch(Exception e){
		 * e.printStackTrace(); }
		 */

		// return bf.toString();

		return JSON.toJSONString(facList);
		
	}
    
}
