package com.proiot.debug.controller;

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
import org.apache.poi.ss.usermodel.Workbook;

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
import com.proiot.demo.domain.DayData;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.demo.service.DayDataService;
import com.proiot.demo.service.impl.DayDataServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.demo.view.DayDataListExcelView;
import com.proiot.demo.view.DayDataListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/demo")
public class DayDataController extends BaseController {
	@Autowired
	private DayDataServiceImpl dayDataService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("DayDataController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end DayDataController will destory");
	}

	@RequestMapping(value = "/dayDataList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("demo/dayDataList");
	    return mv;
		//return "demo/dayDataList";
	}

	@RequestMapping(value = "/ajaxSearchDayDataList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchDayDataList(
			HttpServletRequest request) {
		logger.info("DayData Controller ajaxSearch DayData List----");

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

		PaginationSupport page = dayDataService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateDayData.ef")
	@ResponseBody
	public String ajaxUpdateDayData(HttpServletRequest request) {
		System.out.println("DayData Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			DayData dayData = (DayData) (dayDataService
					.getById(id));

			dayData.setCode(code);
			dayData.setNameCn(nameCn);
			dayData.setNameEn(nameEn);
			

			dayData.increaseVersion();
			dayData.setUpdateDatetime(new Date());
			dayDataService.updateDayData(dayData);
			logger.debug("updatedayData nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ dayData.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			DayData dayData = new DayData();
			dayData.setCode(code);
			dayData.setNameCn(nameCn);
			dayData.setNameEn(nameEn);
			dayData.setVersion(1);
			dayData.setUpdateDatetime(new Date());
			dayData.setCreateDatetime(new Date());
			dayDataService.addDayData(dayData);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteDayDataes.ef")
	@ResponseBody
	public String ajaxDeleteDayDataes(HttpServletRequest request) {
		System.out
				.println("DayData controller :ajaxDelete DayDataes.ef ");
		String dayDataIdStr = request.getParameter("dayDataId");
		String[] dayDataIdStrs = StringUtils.split(dayDataIdStr, ",");
		for (int i = 0; i < dayDataIdStrs.length; i++) {
			System.out
					.println("dayData controller :start delete rows  data dayData:"
							+ dayDataIdStrs[i]);
			int dayDataId = Integer.valueOf(dayDataIdStrs[i])
					.intValue();
			//dayDataService.deleteDayData(dayDataId);
			
			
			Result result=dayDataService.deleteDayData(dayDataId);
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

	@RequestMapping(value = "/exportDayDataListToExcel.ef")
	public ModelAndView exportDayDataListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportDayDataListToExcel  rowsPerPageStr:"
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

		List retList = dayDataService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		DayDataListExcelView view = new DayDataListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("dayDataList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportDayDataListToPDF.ef")
	public ModelAndView exportDayDataListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportDayDataListToPDF   rowsPerPageStr:"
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

		List retList = dayDataService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :DayDataListItext5PDFView view = new DayDataListItext5PDFView(rectangle.rotate());
		
		DayDataListItext5PDFView view = new DayDataListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("dayDataList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportDayDataCurrentListToExcel.ef")
	public ModelAndView exportDayDataCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportdayData current page  rowsPerPageStr:"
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

		PaginationSupport page = dayDataService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("dayDataList", page.getItems());
		md.setView(new DayDataListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportDayDataCurrentListToPDF.ef")
	public ModelAndView exportDayDataCurrentListToPDF(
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
				.println(" exportdayDataCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = dayDataService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//DayDataListItext5PDFView view = new DayDataListItext5PDFView(rectangle.rotate());
		
		DayDataListItext5PDFView view = new DayDataListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("dayDataList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadDayDataList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadDayDataList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadDayDataList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("DayData Controller ajaxUploadDayDataList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadDayDataListByFile(files[i]);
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
	
	
	public int uploadDayDataListByFile(MultipartFile file) {
		logger.info("uploaddayDataListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("DayDataController ajaxUpload DayData List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				////POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				//XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				//Sheet sheet = wb.getSheetAt(0);
				//Row row = sheet.getRow(0);
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploaddayDataListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						DayData dayData = new DayData();
						dayData.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						dayData.setNameEn(getCellFormatValue(row
								.getCell(1)));
						dayData.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//dayData.setEmail(getCellFormatValue(row.getCell(3)));
						dayData.setUpdateDatetime(new Date());
						dayData.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(dayData.getCode())
								&& ! StringUtils.isBlank(dayData.getNameCn())
								&& ! StringUtils.isBlank(dayData.getNameEn())) {

							System.out.println("dayData:" + dayData.toString());
							dayDataService.addDayData(dayData);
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

	
    
   @RequestMapping(value = "/dayDataEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditDayData(HttpServletRequest request) {
		System.out.println("DayData controller :dayDataEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/demo/dayDataEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			DayData dayData = new DayData();
			mv.addObject("dayData",dayData);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  DayData dayData = dayDataService.getById(id);
		  mv.addObject("dayData",dayData);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/dayDataCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditDayDataCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/demo/dayDataEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		DayData dayData = dayDataService.getById(id);
		dayData.setId(0);
		mv.addObject("dayData",dayData);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveDayDataDetail.ef")
    @ResponseBody 
    public String   ajaxSaveDayDataDetail(@Valid   DayData dayData,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update DayData  to update :="+dayData.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "dayData."+fieldError.getField()+"."+fieldError.getCode();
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
    	     dayData.setUpdateBy(user.getUserCode());
    	     Result validateResult=dayDataService.validateUpdate(dayData);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( dayData.getId()<=0){
             
        	  dayData.setCreateBy(user.getUserCode());
        	  
              Result result=dayDataService.addDayData(dayData);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			DayData dayDataEdit= (DayData)( dayDataService.getById(dayData.getId()));
			String createByOrginal= dayDataEdit.getCreateBy();
			Date   creteDatetimeOrginal= dayDataEdit.getCreateDatetime();
			if(dayDataEdit.getVersion()!=dayData.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          dayDataEdit.setId(dayData.getId());
       	          dayDataEdit.setNameCn(dayData.getNameCn());
       	          dayDataEdit.setNameEn(dayData.getNameEn());
       	          dayDataEdit.setCreateBy(dayData.getCreateBy());
       	          dayDataEdit.setUpdateBy(dayData.getUpdateBy());
       	          dayDataEdit.setCreateDatetime(dayData.getCreateDatetime());
       	          dayDataEdit.setUpdateDatetime(dayData.getUpdateDatetime());
       	          dayDataEdit.setCode(dayData.getCode());
       	          dayDataEdit.setVersion(dayData.getVersion());
       	          
       	          dayDataEdit.setReportDate(dayData.getReportDate());
//       	          dayDataEdit.setPlanQty(dayData.getPlanQty());
//       	          dayDataEdit.setCompleteQty(dayData.getCompleteQty());
//       	          dayDataEdit.setWorkingQty(dayData.getWorkingQty());
       	          dayDataEdit.setOnlineCount(dayData.getOnlineCount());
       	          dayDataEdit.setOfflineCount(dayData.getOfflineCount());
       	          dayDataEdit.setWorkingCount(dayData.getWorkingCount());
       	          dayDataEdit.setPlatformCount(dayData.getPlatformCount());
       	          dayDataEdit.setQcPassed(dayData.getQcPassed());
       	          dayDataEdit.setAverMohe(dayData.getAverMohe());
       	          dayDataEdit.setAverChubi(dayData.getAverChubi());
       	          dayDataEdit.setAverNaiya(dayData.getAverNaiya());
       	          dayDataEdit.setAverEndtest(dayData.getAverEndtest());
       	          dayDataEdit.setAverProduce(dayData.getAverProduce());
       	          dayDataEdit.setAverTexing(dayData.getAverTexing());
       	          dayDataEdit.setAverHijian(dayData.getAverHijian());
       	          dayDataEdit.setPlansTodo(dayData.getPlansTodo());
			
			//dayDataEdit.setCode(dayData.getCode());
			//dayDataEdit.setNameCn(dayData.getNameCn());
			//dayDataEdit.setNameEn(dayData.getNameEn());
			
			dayDataEdit.increaseVersion();
			dayDataEdit.setUpdateDatetime(new Date());
			dayDataEdit.setUpdateBy(user.getUserCode());
			
			dayDataEdit.setCreateBy(createByOrginal);
			dayDataEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= dayDataService.updateDayData( dayDataEdit);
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
