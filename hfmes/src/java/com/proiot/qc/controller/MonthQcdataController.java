package com.proiot.qc.controller;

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

import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.qc.domain.MonthQcdata;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qc.service.MonthQcdataService;
import com.proiot.qc.service.impl.MonthQcdataServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qc.view.MonthQcdataListExcelView;
import com.proiot.qc.view.MonthQcdataListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class MonthQcdataController extends BaseController {
	@Autowired
	private MonthQcdataServiceImpl monthQcdataService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("MonthQcdataController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end MonthQcdataController will destory");
	}

	@RequestMapping(value = "/monthQcdataList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/monthQcdataList");
	    return mv;
		//return "qc/monthQcdataList";
	}

	@RequestMapping(value = "/ajaxSearchMonthQcdataList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchMonthQcdataList(
			HttpServletRequest request) {
		logger.info("MonthQcdata Controller ajaxSearch MonthQcdata List----");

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

		PaginationSupport page = monthQcdataService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateMonthQcdata.ef")
	@ResponseBody
	public String ajaxUpdateMonthQcdata(HttpServletRequest request) {
		System.out.println("MonthQcdata Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			MonthQcdata monthQcdata = (MonthQcdata) (monthQcdataService
					.getById(id));

			monthQcdata.setCode(code);
			monthQcdata.setNameCn(nameCn);
			monthQcdata.setNameEn(nameEn);
			

			monthQcdata.increaseVersion();
			monthQcdata.setUpdateDatetime(new Date());
			monthQcdataService.updateMonthQcdata(monthQcdata);
			logger.debug("updatemonthQcdata nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ monthQcdata.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			MonthQcdata monthQcdata = new MonthQcdata();
			monthQcdata.setCode(code);
			monthQcdata.setNameCn(nameCn);
			monthQcdata.setNameEn(nameEn);
			monthQcdata.setVersion(1);
			monthQcdata.setUpdateDatetime(new Date());
			monthQcdata.setCreateDatetime(new Date());
			monthQcdataService.addMonthQcdata(monthQcdata);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteMonthQcdataes.ef")
	@ResponseBody
	public String ajaxDeleteMonthQcdataes(HttpServletRequest request) {
		System.out
				.println("MonthQcdata controller :ajaxDelete MonthQcdataes.ef ");
		String monthQcdataIdStr = request.getParameter("monthQcdataId");
		String[] monthQcdataIdStrs = StringUtils.split(monthQcdataIdStr, ",");
		for (int i = 0; i < monthQcdataIdStrs.length; i++) {
			System.out
					.println("monthQcdata controller :start delete rows  data monthQcdata:"
							+ monthQcdataIdStrs[i]);
			int monthQcdataId = Integer.valueOf(monthQcdataIdStrs[i])
					.intValue();
			//monthQcdataService.deleteMonthQcdata(monthQcdataId);
			
			
			Result result=monthQcdataService.deleteMonthQcdata(monthQcdataId);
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

	@RequestMapping(value = "/exportMonthQcdataListToExcel.ef")
	public ModelAndView exportMonthQcdataListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMonthQcdataListToExcel  rowsPerPageStr:"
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

		List retList = monthQcdataService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		MonthQcdataListExcelView view = new MonthQcdataListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("monthQcdataList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMonthQcdataListToPDF.ef")
	public ModelAndView exportMonthQcdataListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMonthQcdataListToPDF   rowsPerPageStr:"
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

		List retList = monthQcdataService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :MonthQcdataListItext5PDFView view = new MonthQcdataListItext5PDFView(rectangle.rotate());
		
		MonthQcdataListItext5PDFView view = new MonthQcdataListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("monthQcdataList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMonthQcdataCurrentListToExcel.ef")
	public ModelAndView exportMonthQcdataCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportmonthQcdata current page  rowsPerPageStr:"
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

		PaginationSupport page = monthQcdataService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("monthQcdataList", page.getItems());
		md.setView(new MonthQcdataListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportMonthQcdataCurrentListToPDF.ef")
	public ModelAndView exportMonthQcdataCurrentListToPDF(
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
				.println(" exportmonthQcdataCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = monthQcdataService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//MonthQcdataListItext5PDFView view = new MonthQcdataListItext5PDFView(rectangle.rotate());
		
		MonthQcdataListItext5PDFView view = new MonthQcdataListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("monthQcdataList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadMonthQcdataList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadMonthQcdataList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadMonthQcdataList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("MonthQcdata Controller ajaxUploadMonthQcdataList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadMonthQcdataListByFile(files[i]);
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
	
	
	public int uploadMonthQcdataListByFile(MultipartFile file) {
		logger.info("uploadmonthQcdataListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("MonthQcdataController ajaxUpload MonthQcdata List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
			    Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadmonthQcdataListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						MonthQcdata monthQcdata = new MonthQcdata();
						monthQcdata.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						monthQcdata.setNameEn(getCellFormatValue(row
								.getCell(1)));
						monthQcdata.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//monthQcdata.setEmail(getCellFormatValue(row.getCell(3)));
						monthQcdata.setUpdateDatetime(new Date());
						monthQcdata.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(monthQcdata.getCode())
								&& ! StringUtils.isBlank(monthQcdata.getNameCn())
								&& ! StringUtils.isBlank(monthQcdata.getNameEn())) {

							System.out.println("monthQcdata:" + monthQcdata.toString());
							monthQcdataService.addMonthQcdata(monthQcdata);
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

	
    
   @RequestMapping(value = "/monthQcdataEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditMonthQcdata(HttpServletRequest request) {
		System.out.println("MonthQcdata controller :monthQcdataEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/monthQcdataEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			MonthQcdata monthQcdata = new MonthQcdata();
			mv.addObject("monthQcdata",monthQcdata);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  MonthQcdata monthQcdata = monthQcdataService.getById(id);
		  mv.addObject("monthQcdata",monthQcdata);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/monthQcdataCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditMonthQcdataCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qc/monthQcdataEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		MonthQcdata monthQcdata = monthQcdataService.getById(id);
		monthQcdata.setId(0);
		mv.addObject("monthQcdata",monthQcdata);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveMonthQcdataDetail.ef")
    @ResponseBody 
    public String   ajaxSaveMonthQcdataDetail(@Valid   MonthQcdata monthQcdata,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update MonthQcdata  to update :="+monthQcdata.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "monthQcdata."+fieldError.getField()+"."+fieldError.getCode();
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
    	     monthQcdata.setUpdateBy(user.getUserCode());
    	     Result validateResult=monthQcdataService.validateUpdate(monthQcdata);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( monthQcdata.getId()<=0){
             
        	  monthQcdata.setCreateBy(user.getUserCode());
        	  
              Result result=monthQcdataService.addMonthQcdata(monthQcdata);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			MonthQcdata monthQcdataEdit= (MonthQcdata)( monthQcdataService.getById(monthQcdata.getId()));
			String createByOrginal= monthQcdataEdit.getCreateBy();
			Date   creteDatetimeOrginal= monthQcdataEdit.getCreateDatetime();
			if(monthQcdataEdit.getVersion()!=monthQcdata.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          monthQcdataEdit.setId(monthQcdata.getId());
       	          monthQcdataEdit.setNameCn(monthQcdata.getNameCn());
       	          monthQcdataEdit.setNameEn(monthQcdata.getNameEn());
       	          monthQcdataEdit.setCreateBy(monthQcdata.getCreateBy());
       	          monthQcdataEdit.setUpdateBy(monthQcdata.getUpdateBy());
       	          monthQcdataEdit.setCreateDatetime(monthQcdata.getCreateDatetime());
       	          monthQcdataEdit.setUpdateDatetime(monthQcdata.getUpdateDatetime());
       	          monthQcdataEdit.setCode(monthQcdata.getCode());
       	          monthQcdataEdit.setVersion(monthQcdata.getVersion());
       	          monthQcdataEdit.setMoheNumNg(monthQcdata.getMoheNumNg());
       	          monthQcdataEdit.setMoheNumPassed(monthQcdata.getMoheNumPassed());
       	          monthQcdataEdit.setMoheFirstNgProduct(monthQcdata.getMoheFirstNgProduct());
       	          monthQcdataEdit.setMoheFirstPassedProduct(monthQcdata.getMoheFirstPassedProduct());
       	          monthQcdataEdit.setTxNumNg(monthQcdata.getTxNumNg());
       	          monthQcdataEdit.setTxNumPassed(monthQcdata.getTxNumPassed());
       	          monthQcdataEdit.setTxFirstNgProduct(monthQcdata.getTxFirstNgProduct());
       	          monthQcdataEdit.setTxFirstPassedProduct(monthQcdata.getTxFirstPassedProduct());
       	          monthQcdataEdit.setHiNumNg(monthQcdata.getHiNumNg());
       	          monthQcdataEdit.setHiNumPassed(monthQcdata.getHiNumPassed());
       	          monthQcdataEdit.setHiFirstNgProduct(monthQcdata.getHiFirstNgProduct());
       	          monthQcdataEdit.setHiFirstPassedProduct(monthQcdata.getHiFirstPassedProduct());
       	          monthQcdataEdit.setNyNumNg(monthQcdata.getNyNumNg());
       	          monthQcdataEdit.setNyNumPassed(monthQcdata.getNyNumPassed());
       	          monthQcdataEdit.setNyFirstNgProduct(monthQcdata.getNyFirstNgProduct());
       	          monthQcdataEdit.setNyFirstPassedProduct(monthQcdata.getNyFirstPassedProduct());
       	          monthQcdataEdit.setEndNumNg(monthQcdata.getEndNumNg());
       	          monthQcdataEdit.setEndNumPassed(monthQcdata.getEndNumPassed());
       	          monthQcdataEdit.setEndFirstNgProduct(monthQcdata.getEndFirstNgProduct());
       	          monthQcdataEdit.setEndFirstPassedProduct(monthQcdata.getEndFirstPassedProduct());
			
			//monthQcdataEdit.setCode(monthQcdata.getCode());
			//monthQcdataEdit.setNameCn(monthQcdata.getNameCn());
			//monthQcdataEdit.setNameEn(monthQcdata.getNameEn());
			
			monthQcdataEdit.increaseVersion();
			monthQcdataEdit.setUpdateDatetime(new Date());
			monthQcdataEdit.setUpdateBy(user.getUserCode());
			
			monthQcdataEdit.setCreateBy(createByOrginal);
			monthQcdataEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= monthQcdataService.updateMonthQcdata( monthQcdataEdit);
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
