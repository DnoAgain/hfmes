package com.proiot.exchange.controller;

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
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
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
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.util.StatusPrinter;

import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.exchange.domain.MesProductStart;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.exchange.service.MesProductStartService;
import com.proiot.exchange.service.impl.MesProductStartServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.exchange.view.MesProductStartListExcelView;
import com.proiot.exchange.view.MesProductStartListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/exchange")
public class MesProductStartController extends BaseController {
	@Autowired
	private MesProductStartServiceImpl mesProductStartService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	/*@Autowired
	 private SpringFromERP springERPClient;	*/

	@PostConstruct
	public void register() {
		logger.debug("MesProductStartController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end MesProductStartController will destory");
	}
	/*****only for test ***/
	@RequestMapping(value = "/sendMesProductStart.ef")
	@ResponseBody 
	public String sendMesProductStart() {
		//springERPClient.sendMesProductStart("1", "000060402237/3003/001");
	    return "";
	}

	@RequestMapping(value = "/mesProductStartList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("exchange/mesProductStartList");
	    return mv;
		//return "exchange/mesProductStartList";
	}

	@RequestMapping(value = "/ajaxSearchMesProductStartList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchMesProductStartList(
			HttpServletRequest request) {
		logger.info("MesProductStart Controller ajaxSearch MesProductStart List----");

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

		PaginationSupport page = mesProductStartService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateMesProductStart.ef")
	@ResponseBody
	public String ajaxUpdateMesProductStart(HttpServletRequest request) {
		System.out.println("MesProductStart Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			MesProductStart mesProductStart = (MesProductStart) (mesProductStartService
					.getById(id));

			mesProductStart.setCode(code);
			
			

			mesProductStart.increaseVersion();
			mesProductStart.setUpdateDatetime(new Date());
			mesProductStartService.updateMesProductStart(mesProductStart);
			logger.debug("updatemesProductStart nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ mesProductStart.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			MesProductStart mesProductStart = new MesProductStart();
			mesProductStart.setCode(code);
			
			mesProductStart.setVersion(1);
			mesProductStart.setUpdateDatetime(new Date());
			mesProductStart.setCreateDatetime(new Date());
			mesProductStartService.addMesProductStart(mesProductStart);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteMesProductStartes.ef")
	@ResponseBody
	public String ajaxDeleteMesProductStartes(HttpServletRequest request) {
		System.out
				.println("MesProductStart controller :ajaxDelete MesProductStartes.ef ");
		String mesProductStartIdStr = request.getParameter("mesProductStartId");
		String[] mesProductStartIdStrs = StringUtils.split(mesProductStartIdStr, ",");
		for (int i = 0; i < mesProductStartIdStrs.length; i++) {
			System.out
					.println("mesProductStart controller :start delete rows  data mesProductStart:"
							+ mesProductStartIdStrs[i]);
			int mesProductStartId = Integer.valueOf(mesProductStartIdStrs[i])
					.intValue();
			//mesProductStartService.deleteMesProductStart(mesProductStartId);
			
			
			Result result=mesProductStartService.deleteMesProductStart(mesProductStartId);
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

	@RequestMapping(value = "/exportMesProductStartListToExcel.ef")
	public ModelAndView exportMesProductStartListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMesProductStartListToExcel  rowsPerPageStr:"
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

		List retList = mesProductStartService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		MesProductStartListExcelView view = new MesProductStartListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("mesProductStartList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMesProductStartListToPDF.ef")
	public ModelAndView exportMesProductStartListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMesProductStartListToPDF   rowsPerPageStr:"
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

		List retList = mesProductStartService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :MesProductStartListItext5PDFView view = new MesProductStartListItext5PDFView(rectangle.rotate());
		
		MesProductStartListItext5PDFView view = new MesProductStartListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("mesProductStartList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMesProductStartCurrentListToExcel.ef")
	public ModelAndView exportMesProductStartCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportmesProductStart current page  rowsPerPageStr:"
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

		PaginationSupport page = mesProductStartService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("mesProductStartList", page.getItems());
		md.setView(new MesProductStartListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportMesProductStartCurrentListToPDF.ef")
	public ModelAndView exportMesProductStartCurrentListToPDF(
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
				.println(" exportmesProductStartCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = mesProductStartService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//MesProductStartListItext5PDFView view = new MesProductStartListItext5PDFView(rectangle.rotate());
		
		MesProductStartListItext5PDFView view = new MesProductStartListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("mesProductStartList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadMesProductStartList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadMesProductStartList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadMesProductStartList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("MesProductStart Controller ajaxUploadMesProductStartList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadMesProductStartListByFile(files[i]);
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
	
	
	public int uploadMesProductStartListByFile(MultipartFile file) {
		logger.info("uploadmesProductStartListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("MesProductStartController ajaxUpload MesProductStart List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				HSSFWorkbook wb = new HSSFWorkbook(fs);
				HSSFSheet sheet = wb.getSheetAt(0);
				HSSFRow row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadmesProductStartListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						MesProductStart mesProductStart = new MesProductStart();
						mesProductStart.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						
						//mesProductStart.setEmail(getCellFormatValue(row.getCell(3)));
						mesProductStart.setUpdateDatetime(new Date());
						mesProductStart.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(mesProductStart.getCode())
								) {

							System.out.println("mesProductStart:" + mesProductStart.toString());
							mesProductStartService.addMesProductStart(mesProductStart);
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

	
	
	@RequestMapping(value = "/mesProductStartCopy.ef")
    @ResponseBody 
    public ModelAndView   ajaxCopyMesProductStart(HttpServletRequest request) {
		System.out.println("MesProductStart controller :mesProductStartEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/exchange/mesProductStartEdit");
		String idStr=  request.getParameter("id"); 
		
		
		  int id = Integer.valueOf( idStr).intValue();
		  MesProductStart mesProductStart = mesProductStartService.getById(id);
		  mesProductStart.setId(0);
		  mv.addObject("mesProductStart",mesProductStart);
		
	
		return mv;
    }
    
   @RequestMapping(value = "/mesProductStartEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditMesProductStart(HttpServletRequest request) {
		System.out.println("MesProductStart controller :mesProductStartEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/exchange/mesProductStartEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			MesProductStart mesProductStart = new MesProductStart();
			mv.addObject("mesProductStart",mesProductStart);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  MesProductStart mesProductStart = mesProductStartService.getById(id);
		  mv.addObject("mesProductStart",mesProductStart);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveMesProductStartDetail.ef")
    @ResponseBody 
    public String   ajaxSaveMesProductStartDetail(@Valid   MesProductStart mesProductStart,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update MesProductStart  to update :="+mesProductStart.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "mesProductStart."+fieldError.getField()+"."+fieldError.getCode();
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
    	     mesProductStart.setUpdateBy(user.getUserCode());
    	     Result validateResult=mesProductStartService.validateUpdate(mesProductStart);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( mesProductStart.getId()<=0){
             
        	  mesProductStart.setCreateBy(user.getUserCode());
        	  
              Result result=mesProductStartService.addMesProductStart(mesProductStart);
              result.setMessage(getLocalMessage(result.getResultCode()));  
              result.setRetObject(mesProductStart); 
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			MesProductStart mesProductStartEdit= (MesProductStart)( mesProductStartService.getById(mesProductStart.getId()));
			String createByOrginal= mesProductStartEdit.getCreateBy();
			Date   creteDatetimeOrginal= mesProductStartEdit.getCreateDatetime();
			if(mesProductStartEdit.getVersion()!=mesProductStart.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          mesProductStartEdit.setId(mesProductStart.getId());
       	          mesProductStartEdit.setCode(mesProductStart.getCode());
       	          mesProductStartEdit.setSeqFlow(mesProductStart.getSeqFlow());
       	          mesProductStartEdit.setCreateBy(mesProductStart.getCreateBy());
       	          mesProductStartEdit.setUpdateBy(mesProductStart.getUpdateBy());
       	          mesProductStartEdit.setCreateDatetime(mesProductStart.getCreateDatetime());
       	          mesProductStartEdit.setUpdateDatetime(mesProductStart.getUpdateDatetime());
       	          mesProductStartEdit.setVersion(mesProductStart.getVersion());
       	          mesProductStartEdit.setUploadStatus(mesProductStart.getUploadStatus());
			
			//mesProductStartEdit.setCode(mesProductStart.getCode());
			//mesProductStartEdit.setNameCn(mesProductStart.getNameCn());
			//mesProductStartEdit.setNameEn(mesProductStart.getNameEn());
			
			mesProductStartEdit.increaseVersion();
			mesProductStartEdit.setUpdateDatetime(new Date());
			mesProductStartEdit.setUpdateBy(user.getUserCode());
			
			mesProductStartEdit.setCreateBy(createByOrginal);
			mesProductStartEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= mesProductStartService.updateMesProductStart( mesProductStartEdit);
	        result.setRetObject(mesProductStartEdit);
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
