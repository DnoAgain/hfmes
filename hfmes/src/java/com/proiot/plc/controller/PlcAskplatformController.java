package com.proiot.plc.controller;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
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
import com.proiot.plc.domain.PlcAskplatform;
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.domain.Plctask;
import com.proiot.plc.domain.PlineStatus;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.service.PlcAskplatformService;
import com.proiot.plc.service.impl.PlcAskplatformServiceImpl;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.plc.service.impl.PlineStatusServiceImpl;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.plc.view.PlcAskplatformListExcelView;
import com.proiot.plc.view.PlcAskplatformListItext5PDFView;
import com.proiot.product.domain.LoadProduct;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.rgv.domain.Movetask;
import com.proiot.rgv.service.impl.MovetaskServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/plc")
public class PlcAskplatformController extends BaseController {
	@Autowired
	private PlcAskplatformServiceImpl plcAskplatformService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("PlcAskplatformController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end PlcAskplatformController will destory");
	}

	@RequestMapping(value = "/plcAskplatformList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("plc/plcAskplatformList");
	    return mv;
		//return "plc/plcAskplatformList";
	}

	@RequestMapping(value = "/ajaxSearchPlcAskplatformList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchPlcAskplatformList(
			HttpServletRequest request) {
		logger.info("PlcAskplatform Controller ajaxSearch PlcAskplatform List----");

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

		PaginationSupport page = plcAskplatformService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	
	@RequestMapping(value = "/ajaxSearchPlcAskplatformList2.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchPlcAskplatformList2(
			HttpServletRequest request) {
		logger.info("PlcAskplatform Controller ajaxSearch PlcAskplatform2 List----");

		String askMacaddr= request.getParameter("askMacaddr");
		String platformType= request.getParameter("platformType");
		String status = request.getParameter("status");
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

		PaginationSupport page = plcAskplatformService.findLikeCombindToPage2(
				askMacaddr, platformType, status,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdatePlcAskplatform.ef")
	@ResponseBody
	public String ajaxUpdatePlcAskplatform(HttpServletRequest request) {
		System.out.println("PlcAskplatform Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			PlcAskplatform plcAskplatform = (PlcAskplatform) (plcAskplatformService
					.getById(id));

			
			

			plcAskplatform.increaseVersion();
			plcAskplatform.setUpdateDatetime(new Date());
			plcAskplatformService.updatePlcAskplatform(plcAskplatform);
			logger.debug("updateplcAskplatform nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ plcAskplatform.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			PlcAskplatform plcAskplatform = new PlcAskplatform();
			plcAskplatform.setVersion(1);
			plcAskplatform.setUpdateDatetime(new Date());
			plcAskplatform.setCreateDatetime(new Date());
			plcAskplatformService.addPlcAskplatform(plcAskplatform);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeletePlcAskplatformes.ef")
	@ResponseBody
	public String ajaxDeletePlcAskplatformes(HttpServletRequest request) {
		System.out
				.println("PlcAskplatform controller :ajaxDelete PlcAskplatformes.ef ");
		String plcAskplatformIdStr = request.getParameter("plcAskplatformId");
		String[] plcAskplatformIdStrs = StringUtils.split(plcAskplatformIdStr, ",");
		for (int i = 0; i < plcAskplatformIdStrs.length; i++) {
			System.out
					.println("plcAskplatform controller :start delete rows  data plcAskplatform:"
							+ plcAskplatformIdStrs[i]);
			int plcAskplatformId = Integer.valueOf(plcAskplatformIdStrs[i])
					.intValue();
			//plcAskplatformService.deletePlcAskplatform(plcAskplatformId);
			
			
			Result result=plcAskplatformService.deletePlcAskplatform(plcAskplatformId);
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

	@RequestMapping(value = "/exportPlcAskplatformListToExcel.ef")
	public ModelAndView exportPlcAskplatformListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportPlcAskplatformListToExcel  rowsPerPageStr:"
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

		List retList = plcAskplatformService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		PlcAskplatformListExcelView view = new PlcAskplatformListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("plcAskplatformList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportPlcAskplatformListToPDF.ef")
	public ModelAndView exportPlcAskplatformListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportPlcAskplatformListToPDF   rowsPerPageStr:"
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

		List retList = plcAskplatformService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :PlcAskplatformListItext5PDFView view = new PlcAskplatformListItext5PDFView(rectangle.rotate());
		
		PlcAskplatformListItext5PDFView view = new PlcAskplatformListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("plcAskplatformList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportPlcAskplatformCurrentListToExcel.ef")
	public ModelAndView exportPlcAskplatformCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportplcAskplatform current page  rowsPerPageStr:"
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

		PaginationSupport page = plcAskplatformService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("plcAskplatformList", page.getItems());
		md.setView(new PlcAskplatformListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportPlcAskplatformCurrentListToPDF.ef")
	public ModelAndView exportPlcAskplatformCurrentListToPDF(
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
				.println(" exportplcAskplatformCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = plcAskplatformService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//PlcAskplatformListItext5PDFView view = new PlcAskplatformListItext5PDFView(rectangle.rotate());
		
		PlcAskplatformListItext5PDFView view = new PlcAskplatformListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("plcAskplatformList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadPlcAskplatformList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadPlcAskplatformList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadPlcAskplatformList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("PlcAskplatform Controller ajaxUploadPlcAskplatformList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadPlcAskplatformListByFile(files[i]);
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
	
	
	public int uploadPlcAskplatformListByFile(MultipartFile file) {
		logger.info("uploadplcAskplatformListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("PlcAskplatformController ajaxUpload PlcAskplatform List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());

				Sheet sheet  = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadplcAskplatformListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						PlcAskplatform plcAskplatform = new PlcAskplatform();
						
						//plcAskplatform.setEmail(getCellFormatValue(row.getCell(3)));
						plcAskplatform.setUpdateDatetime(new Date());
						plcAskplatform.setCreateDatetime(new Date());
						
							System.out.println("plcAskplatform:" + plcAskplatform.toString());
							plcAskplatformService.addPlcAskplatform(plcAskplatform);
					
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

	
    
   @RequestMapping(value = "/plcAskplatformEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditPlcAskplatform(HttpServletRequest request) {
		System.out.println("PlcAskplatform controller :plcAskplatformEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/plc/plcAskplatformEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			PlcAskplatform plcAskplatform = new PlcAskplatform();
			mv.addObject("plcAskplatform",plcAskplatform);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  PlcAskplatform plcAskplatform = plcAskplatformService.getById(id);
		  mv.addObject("plcAskplatform",plcAskplatform);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/plcAskplatformCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditPlcAskplatformCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/plc/plcAskplatformEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		PlcAskplatform plcAskplatform = plcAskplatformService.getById(id);
		plcAskplatform.setId(0);
		mv.addObject("plcAskplatform",plcAskplatform);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSavePlcAskplatformDetail.ef")
    @ResponseBody 
    public String   ajaxSavePlcAskplatformDetail(@Valid   PlcAskplatform plcAskplatform,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update PlcAskplatform  to update :="+plcAskplatform.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "plcAskplatform."+fieldError.getField()+"."+fieldError.getCode();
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
    	     plcAskplatform.setUpdateBy(user.getUserCode());
    	     Result validateResult=plcAskplatformService.validateUpdate(plcAskplatform);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( plcAskplatform.getId()<=0){
             
        	  plcAskplatform.setCreateBy(user.getUserCode());
        	  
              Result result=plcAskplatformService.addPlcAskplatform(plcAskplatform);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			PlcAskplatform plcAskplatformEdit= (PlcAskplatform)( plcAskplatformService.getById(plcAskplatform.getId()));
			String createByOrginal= plcAskplatformEdit.getCreateBy();
			Date   creteDatetimeOrginal= plcAskplatformEdit.getCreateDatetime();
			if(plcAskplatformEdit.getVersion()!=plcAskplatform.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          plcAskplatformEdit.setId(plcAskplatform.getId());
       	          plcAskplatformEdit.setPlatformType(plcAskplatform.getPlatformType());
       	          plcAskplatformEdit.setAskMacaddr(plcAskplatform.getAskMacaddr());
       	          plcAskplatformEdit.setVersion(plcAskplatform.getVersion());
       	          plcAskplatformEdit.setStartTime(plcAskplatform.getStartTime());
       	          plcAskplatformEdit.setEndTime(plcAskplatform.getEndTime());
       	          plcAskplatformEdit.setStatus(plcAskplatform.getStatus());
			
			//plcAskplatformEdit.setCode(plcAskplatform.getCode());
			//plcAskplatformEdit.setNameCn(plcAskplatform.getNameCn());
			//plcAskplatformEdit.setNameEn(plcAskplatform.getNameEn());
			
			plcAskplatformEdit.increaseVersion();
			plcAskplatformEdit.setUpdateDatetime(new Date());
			plcAskplatformEdit.setUpdateBy(user.getUserCode());
			
			plcAskplatformEdit.setCreateBy(createByOrginal);
			plcAskplatformEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= plcAskplatformService.updatePlcAskplatform( plcAskplatformEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    @Autowired
    PlineStatusServiceImpl plineStatusService;
    @RequestMapping(value = "/getDQSPlatform.ef")
   	@ResponseBody
   	public String getDQSPlatform(HttpServletRequest request) {
       	User currentUser = (User) (request.getSession().getAttribute("user"));
       	String wkaddrstr = request.getParameter("wkmacAddr");
       	int askMacaddr=Integer.valueOf(wkaddrstr);
       	if(askMacaddr<=0) {
       		Result result=new Result("NoWorkstation");
       	    result.setMessage(getLocalMessage(result.getResultCode()));
   	       return com.alibaba.fastjson.JSON.toJSONString(result);  
       	}
       	if(askMacaddr>50) {
       		askMacaddr=askMacaddr-50;
       	}
       	PlcStatus plcstatus=plcStatusService.getByMacAddr(askMacaddr);
       	if(plcstatus!=null && plcstatus.getPlatformCode()>0) {
       		Result result=new Result("PlatformAlreadyIn");
       	    result.setMessage(getLocalMessage(result.getResultCode()));
   	       return com.alibaba.fastjson.JSON.toJSONString(result);   
       	}
       	PlcAskplatform  taskDoing= plcAskplatformService.getPlcAskplatformByMac(askMacaddr);
       	if(taskDoing!=null) {
       		Result result= new Result("PlatformAskedAlready");
       	    result.setMessage(getLocalMessage(result.getResultCode()));
      	    return com.alibaba.fastjson.JSON.toJSONString(result);   
       	}
       	String platformTypeStr= request.getParameter("platformType");
       	int platformType=Integer.valueOf(platformTypeStr);
       	PlineStatus pline= plineStatusService.findByCode("WZMJ");
       	if(platformType==1) {
       		if(pline.getPlatformShortNum()<=0) {
       		Result result=new Result("NoPlatformInDuiduo");
       		 result.setMessage(getLocalMessage(result.getResultCode()));
       	    return com.alibaba.fastjson.JSON.toJSONString(result);   
       		}
       	}
       	if(platformType==2) {
       		if(pline.getPlatformLongNum()<=0) {
       			Result result=new Result("NoPlatformInDuiduo");
          		 result.setMessage(getLocalMessage(result.getResultCode()));
          	    return com.alibaba.fastjson.JSON.toJSONString(result);   
       		}
       	}
       	if(platformType==2) {
       		if(askMacaddr==25 || askMacaddr==17 || askMacaddr==18 ||  askMacaddr==41) {
       			Result result= new Result("PlatformLongCanEnter");
           	    result.setMessage(getLocalMessage(result.getResultCode()));
          	    return com.alibaba.fastjson.JSON.toJSONString(result);   
       		}
       	}
       	PlcAskplatform task= new PlcAskplatform();
       	task.setAskMacaddr(askMacaddr);
       	task.setPlatformType(platformType);
       	task.setCreateBy("BYGetDQSPlatform.ef");
       	plcAskplatformService.addPlcAskplatform(task);
       	
       	ProductlineWorkstation wk= productlineWorkstationService.getbyMacAddr(askMacaddr);
       	wk.setAskingPlatform(true);
       	wk.setUpdateBy(currentUser.getUserCode());
       	wk.setUpdateDatetime(new Date());
        productlineWorkstationService.updateProductlineWorkstation(wk);
   		Result result = new Result();
   		result.setResultCode(Result.Success);
   		result.setMessage(getLocalMessage(Result.Success));
   		return com.alibaba.fastjson.JSON.toJSONString(result);

   	}
    @Autowired
    LoadProductServiceImpl loadProductService;
    @Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
    
       @Autowired
       MovetaskServiceImpl movetaskService;
       @Autowired
       PlcStatusServiceImpl  plcStatusService;
       @RequestMapping(value = "/addMoveTask.ef")
      	@ResponseBody
      	public String addMoveTask(HttpServletRequest request) {
          	User currentUser = (User) (request.getSession().getAttribute("user"));
          	//String wkaddrstr = request.getParameter("wkmacAddr");
          	//int askMacaddr=Integer.valueOf(wkaddrstr);
          	String movefrom= request.getParameter("movefrom");
          	String moveto= request.getParameter("moveto");
          	if(StringUtils.isBlank(movefrom)) {
          		Result result = new Result();
          		result.setResultCode(Result.Failed);
          		result.setMessage(getLocalMessage(Result.Failed));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
          	if(StringUtils.isBlank(moveto)) {
          		Result result = new Result();
          		result.setResultCode(Result.Failed);
          		result.setMessage(getLocalMessage(Result.Failed));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
          	if(!StringUtils.isNumeric(movefrom)) {
          		Result result = new Result();
          		result.setResultCode("NeedNumeric");
          		result.setMessage(getLocalMessage("NeedNumeric"));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
          	if(!StringUtils.isNumeric(moveto)) {
          		Result result = new Result();
          		result.setResultCode("StationNeedNumeric");
          		result.setMessage(getLocalMessage("StationNeedNumeric"));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
          	movefrom=movefrom.trim();
          	moveto=moveto.trim();
          	if(movefrom.equalsIgnoreCase(moveto)) {
          		Result result = new Result();
          		result.setResultCode("StationNeedNumericDiff");
          		result.setMessage(getLocalMessage("StationNeedNumericDiff"));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
          	
          	
          	
          	
          	int  fromaddr= Integer.valueOf(movefrom);
          	int  toaddr=Integer.valueOf(moveto);
          	
          	PlcStatus fromstatus= plcStatusService.getByMacAddr(fromaddr);
          
          	
          
          	ProductlineWorkstation wkfrom=productlineWorkstationService.getbyMacAddr(fromaddr);
          	if(wkfrom==null) {
          		Result result = new Result();
          		result.setResultCode("FromStationNotFound");
          		result.setMessage(getLocalMessage("FromStationNotFound"));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
          	ProductlineWorkstation wkto=productlineWorkstationService.getbyMacAddr(toaddr);
          	if(wkto==null) {
          		Result result = new Result();
          		result.setResultCode("ToStationNotFound");
          		result.setMessage(getLocalMessage("ToStationNotFound"));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
//          	if(fromaddr>=7 && fromaddr<=14) {
//          		int i=fromaddr+50;
//          		PlcStatus insiteStatus= plcStatusService.getByMacAddr(i);
//          		if(insiteStatus.getExitable()) {
//          			fromaddr=i;
//          		}
//          		
//          	}
          	fromstatus= plcStatusService.getByMacAddr(fromaddr);
          	if(fromstatus.getPlatformCode()==0) {
          		Result result = new Result();
          		result.setResultCode("Station.NotExitable");
          		result.setMessage(getLocalMessage("Station,NotExitable"));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
          	if(toaddr>=57 && toaddr<=64) {
          		int i= toaddr-50;
          		PlcStatus insiteStatus= plcStatusService.getByMacAddr(i);
          		if(insiteStatus.getEnterable())toaddr=i;
          	}
          	PlcStatus tostatus= plcStatusService.getByMacAddr(toaddr);
          	if(!tostatus.getEnterable()) {
          		Result result = new Result();
          		result.setResultCode("Station.NotEnterable");
          		result.setMessage(getLocalMessage("Station.NotEnterable"));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}

          	
          	Movetask mvfrom=movetaskService.findMovetaskSameSourcelastest(fromaddr);
          	if(mvfrom!=null) {
          		Result result = new Result();
          		result.setResultCode(Result.Failed);
          		result.setMessage(getLocalMessage("RFID.Move.SameSource"));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
          	
          	Movetask mvto=movetaskService.findMovetaskSameTargetlastest(toaddr);
          	if(mvto!=null) {
          		Result result = new Result();
          		result.setResultCode(Result.Failed);
          		result.setMessage(getLocalMessage("RFID.Move.SameTarget"));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
          	PlcAskplatform askplatform1 = plcAskplatformService.getPlcAskplatformByMac(toaddr);
          	if(askplatform1!=null) {
          		Result result = new Result();
          		result.setResultCode(Result.Failed);
          		result.setMessage(getLocalMessage("RFID.Move.AskplaformDoing"));
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
          	
            PlineStatus plineStatus=plineStatusService.getById(1);
          	//int agvNum=movetaskService.getRgvNum_NEW(fromaddr, toaddr);
          	int agvNum = 1;
          	//System.out.println("add move task agvNum....="+agvNum);
          	if(agvNum==0) {
          		Result result = new Result();
          		result.setResultCode(Result.Failed);
          		result.setMessage("分配不到合适的RGV");
          		return com.alibaba.fastjson.JSON.toJSONString(result);
          	}
         
          	String platformCodeStr = Integer.toString(fromstatus.getPlatformCode());
          	if ((toaddr==8 || toaddr==9) && platformCodeStr.length()==4) {
          		Result result = new Result();
          		result.setResultCode(Result.Failed);
          		result.setMessage("缓存架只能进短板");
          		return com.alibaba.fastjson.JSON.toJSONString(result);
			}
          	
          	Movetask mv= new Movetask();
          	mv.setNameCn("MANUAL");
          	mv.setAgvNum(agvNum);
          	mv.setFromCell(fromaddr);
          	mv.setToCell(toaddr);
          	mv.setPlatformCode(fromstatus.getPlatformCode());
          	mv.setPlctasknum(1001);/**manual move **/
          	mv.setCreateBy(currentUser.getUserCode());
          	movetaskService.addMovetask(mv);
          	
          	
      		Result result = new Result();
      		result.setResultCode(Result.Success);
      		result.setMessage(getLocalMessage(Result.Success));
      		return com.alibaba.fastjson.JSON.toJSONString(result);

      	}
       
   //    public int getRgvNum_NEW(int movefrom, int moveto) {    
    	   
//    	   int rgv=-1;
//    	   
//    	
//    	   
//
//    	   int fromCellIndex=getPos(fromCell);
//    	   int toCellIndex=getPos(toCell);
//    	   int rgv1Index=getPos(rgv1CurrentPos);
//    	   int rgv2Index=getPos(rgv2CurrentPos);
//    	   int leftMarginPos=13248;
//    	   int rightMarginPos=67428;
//
//    	   System.out.println("fromCellIndex="+fromCellIndex +",toCellIndex="+toCellIndex+",rg1Index="+rgv1Index +",rgv2Index="+rgv2Index);
//     	  if(fromCellIndex <= leftMarginPos&&toCellIndex >= rightMarginPos) {
//    		  System.err.println("need change car" );
//   		       return 0;
//    	   }
//     	  if(toCellIndex<=leftMarginPos || fromCellIndex<=leftMarginPos) {
//     		  return 1;
//     		  
//     	  }
//    	
//     	 if(toCellIndex>=rightMarginPos || fromCellIndex>=rightMarginPos) {
//    		  return 2;
//    		  
//    	  }
//    	   
//    	  if(fromCellIndex<=rgv1Index) {
//    		  if(toCellIndex<= rgv1Index) {
//    			  System.err.println("start rgv case 10 " );
//    			  return 1;
//    		  }
//              if(toCellIndex >=rgv1Index  &&  toCellIndex<=rgv2Index) {
//   			   System.err.println("start rgv case 11 " );
//       		   return 1;
//           	   }
//              if(toCellIndex >=rgv1Index  &&  toCellIndex>=rgv2Index  && toCellIndex<rightMarginPos) {
//      			   System.err.println("start rgv case 12" );
//          		   return 1;
//              	   }
//   		   }
//   	   
//   	   if(fromCellIndex>=rgv2Index) {
//              if(toCellIndex >=rgv2Index)  {
//   			   System.err.println("start rgv case 20");
//       		   return 2;
//           	   }
//   		      if(toCellIndex>rgv1Index && toCellIndex<=rgv2Index) {
//   			  System.err.println("start rgv case 21");
//   			  return 2;
//   		      }
//   		      if(toCellIndex <=rgv1Index  &&  toCellIndex<=rgv2Index  && toCellIndex>leftMarginPos) {
//			  System.err.println("start rgv case 22" );
//   		      return 2;
//       	   }
//   	      
//   	   }
//   	   
//   
//   	  
//   	 if(fromCellIndex>rgv1Index && fromCellIndex<rgv2Index  ) {
//   		System.err.println("start rgv 30");
//   		int dis1=Math.abs(fromCellIndex-rgv1Index);
//   		int dis2=Math.abs(rgv2Index-fromCellIndex);
//   		if(dis1<=dis2) { 
//   				System.err.println("start rgv 31");
//   	   			return  1;
//
//
//   		}else {
//   			
//   			System.err.println("start rgv 32");
//   			return 2;
//   		
//   	  }
   	 
   	   
   	   
   		   
   	   
//   	   return rgv;
 //     }
      
    	   

      
       
       public int getPos(int wkaddr) {
    	   Hashtable <Integer,Integer> table=new Hashtable<Integer,Integer>();
    	   table.put(1,	148);
    	   table.put(2,6695);
    	   table.put(3,13248);
    	   table.put(4,19802);
    	   table.put(5,26376);
    	   table.put(6,32934);
    	   table.put(7,39468);
    	   table.put(8,42231);
    	   table.put(9,44982);
    	   table.put(10,47739);
    	   table.put(11,51294);
    	   table.put(12,54561);
    	   table.put(13,57971);
    	   table.put(14,61392);
    	   table.put(15,67428);
    	   table.put(16,72917);
    	   table.put(17,76852);
    	   table.put(18,1381);
    	   table.put(19,7938);
    	   table.put(20,14541);
    	   table.put(21,21099);
    	   table.put(22,27664);
    	   table.put(23,34221);
    	   table.put(24,40793);
    	   table.put(25,44067);
    	   table.put(26,46829);
    	   table.put(27,49592);
    	   table.put(28,52343);
    	   table.put(29,55089);
    	   table.put(30,57694);
    	   table.put(31,61109);
    	   table.put(32,64887);
    	   table.put(33,68247);
    	   table.put(34,71608);
    	   table.put(35,76279);
    	   table.put(57,39468);
    	   table.put(58,42231);
    	   table.put(59,44982);
    	   table.put(60,47739);
    	   table.put(61,51294);
    	   table.put(62,54561);
    	   table.put(63,57971);
    	   table.put(64,61392);
          Integer v= table.get(wkaddr);
          if(v==null)return 0;
          return v.intValue();
          
       }
       public boolean  isInGroupAddrs(int addr ,int arr[]) {
    	       if(arr.length==0)return  false;
    	       for(int item:arr) {
    	    	     if(addr==item)return true;
    	       }
    	       return  false;
       }
       
       
       @RequestMapping(value = "/deleteMoveTask.ef")
     	@ResponseBody
     	public String deleteMoveTask(HttpServletRequest request) {
         	User currentUser = (User) (request.getSession().getAttribute("user"));
         	
         	String movefrom= request.getParameter("movefrom");
         	String moveto= request.getParameter("moveto");
         	if(StringUtils.isBlank(movefrom)) {
         		Result result = new Result();
         		result.setResultCode(Result.Failed);
         		result.setMessage(getLocalMessage(Result.Failed));
         		return com.alibaba.fastjson.JSON.toJSONString(result);
         	}
         	if(StringUtils.isBlank(moveto)) {
         		Result result = new Result();
         		result.setResultCode(Result.Failed);
         		result.setMessage(getLocalMessage(Result.Failed));
         		return com.alibaba.fastjson.JSON.toJSONString(result);
         	}
         	if(!StringUtils.isNumeric(movefrom)) {
         		Result result = new Result();
         		result.setResultCode("NeedNumeric");
         		result.setMessage(getLocalMessage("NeedNumeric"));
         		return com.alibaba.fastjson.JSON.toJSONString(result);
         	}
         	if(!StringUtils.isNumeric(moveto)) {
         		Result result = new Result();
         		result.setResultCode("StationNeedNumeric");
         		result.setMessage(getLocalMessage("StationNeedNumeric"));
         		return com.alibaba.fastjson.JSON.toJSONString(result);
         	}
         	movefrom=movefrom.trim();
         	moveto=moveto.trim();
         	if(movefrom.equalsIgnoreCase(moveto)) {
         		Result result = new Result();
         		result.setResultCode("StationNeedNumericDiff");
         		result.setMessage(getLocalMessage("StationNeedNumericDiff"));
         		return com.alibaba.fastjson.JSON.toJSONString(result);
         	}
         	
         	
         	int  fromaddr= Integer.valueOf(movefrom);
         	int  toaddr=Integer.valueOf(moveto);
         	Movetask mvtask=movetaskService.findByFromToLatest(fromaddr, toaddr);
         	if(mvtask!=null && mvtask.getStatus()==0) {
         		movetaskService.deleteMovetask(mvtask.getId());
         	}
         	
         	
         	
     		Result result = new Result();
     		result.setResultCode(Result.Success);
     		result.setMessage(getLocalMessage(Result.Success));
     		return com.alibaba.fastjson.JSON.toJSONString(result);

     	}
       
       
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
