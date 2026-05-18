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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.util.StatusPrinter;

import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.exchange.domain.MesProductStep;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.exchange.service.MesProductStepService;
import com.proiot.exchange.service.impl.MesProductStepServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.exchange.view.MesProductStepListExcelView;
import com.proiot.exchange.view.MesProductStepListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/exchange")
public class MesProductStepController extends BaseController {
	@Autowired
	private MesProductStepServiceImpl mesProductStepService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("MesProductStepController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end MesProductStepController will destory");
	}
	
	/*****only for test ***//*
	@Autowired
	 private SpringFromERP springERPClient;	
	@RequestMapping(value = "/sendMesProductStep.ef")
	@ResponseBody 
	public String sendMesProductStep() {
		
		List<MesProductStep> list=mesProductStepService.getBySN("000060402237/3003/001");
		for(MesProductStep step:list) {
		  springERPClient.sendMesProductStep("1", step);
		}
	    return "";
	}
*/
	@RequestMapping(value = "/mesProductStepList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("exchange/mesProductStepList");
	    return mv;
		//return "exchange/mesProductStepList";
	}

	@RequestMapping(value = "/ajaxSearchMesProductStepList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchMesProductStepList(
			HttpServletRequest request) {
		logger.info("MesProductStep Controller ajaxSearch MesProductStep List----");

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

		PaginationSupport page = mesProductStepService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateMesProductStep.ef")
	@ResponseBody
	public String ajaxUpdateMesProductStep(HttpServletRequest request) {
		System.out.println("MesProductStep Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			MesProductStep mesProductStep = (MesProductStep) (mesProductStepService
					.getById(id));

			mesProductStep.setCode(code);
			
			

			mesProductStep.increaseVersion();
			mesProductStep.setUpdateDatetime(new Date());
			mesProductStepService.updateMesProductStep(mesProductStep);
			logger.debug("updatemesProductStep nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ mesProductStep.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			MesProductStep mesProductStep = new MesProductStep();
			mesProductStep.setCode(code);
			
			mesProductStep.setVersion(1);
			mesProductStep.setUpdateDatetime(new Date());
			mesProductStep.setCreateDatetime(new Date());
			mesProductStepService.addMesProductStep(mesProductStep);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteMesProductStepes.ef")
	@ResponseBody
	public String ajaxDeleteMesProductStepes(HttpServletRequest request) {
		System.out
				.println("MesProductStep controller :ajaxDelete MesProductStepes.ef ");
		String mesProductStepIdStr = request.getParameter("mesProductStepId");
		String[] mesProductStepIdStrs = StringUtils.split(mesProductStepIdStr, ",");
		for (int i = 0; i < mesProductStepIdStrs.length; i++) {
			System.out
					.println("mesProductStep controller :start delete rows  data mesProductStep:"
							+ mesProductStepIdStrs[i]);
			int mesProductStepId = Integer.valueOf(mesProductStepIdStrs[i])
					.intValue();
			//mesProductStepService.deleteMesProductStep(mesProductStepId);
			
			
			Result result=mesProductStepService.deleteMesProductStep(mesProductStepId);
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

	@RequestMapping(value = "/exportMesProductStepListToExcel.ef")
	public ModelAndView exportMesProductStepListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMesProductStepListToExcel  rowsPerPageStr:"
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

		List retList = mesProductStepService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		MesProductStepListExcelView view = new MesProductStepListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("mesProductStepList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMesProductStepListToPDF.ef")
	public ModelAndView exportMesProductStepListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMesProductStepListToPDF   rowsPerPageStr:"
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

		List retList = mesProductStepService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :MesProductStepListItext5PDFView view = new MesProductStepListItext5PDFView(rectangle.rotate());
		
		MesProductStepListItext5PDFView view = new MesProductStepListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("mesProductStepList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMesProductStepCurrentListToExcel.ef")
	public ModelAndView exportMesProductStepCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportmesProductStep current page  rowsPerPageStr:"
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

		PaginationSupport page = mesProductStepService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("mesProductStepList", page.getItems());
		md.setView(new MesProductStepListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportMesProductStepCurrentListToPDF.ef")
	public ModelAndView exportMesProductStepCurrentListToPDF(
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
				.println(" exportmesProductStepCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = mesProductStepService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//MesProductStepListItext5PDFView view = new MesProductStepListItext5PDFView(rectangle.rotate());
		
		MesProductStepListItext5PDFView view = new MesProductStepListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("mesProductStepList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadMesProductStepList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadMesProductStepList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadMesProductStepList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("MesProductStep Controller ajaxUploadMesProductStepList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadMesProductStepListByFile(files[i]);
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
	
	
	public int uploadMesProductStepListByFile(MultipartFile file) {
		logger.info("uploadmesProductStepListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("MesProductStepController ajaxUpload MesProductStep List.ef- is not empty ,file name:"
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
					logger.debug("uploadmesProductStepListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						MesProductStep mesProductStep = new MesProductStep();
						mesProductStep.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						
						//mesProductStep.setEmail(getCellFormatValue(row.getCell(3)));
						mesProductStep.setUpdateDatetime(new Date());
						mesProductStep.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(mesProductStep.getCode())
								) {

							System.out.println("mesProductStep:" + mesProductStep.toString());
							mesProductStepService.addMesProductStep(mesProductStep);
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

	
	
	@RequestMapping(value = "/mesProductStepCopy.ef")
    @ResponseBody 
    public ModelAndView   ajaxCopyMesProductStep(HttpServletRequest request) {
		System.out.println("MesProductStep controller :mesProductStepEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/exchange/mesProductStepEdit");
		String idStr=  request.getParameter("id"); 
		
		
		  int id = Integer.valueOf( idStr).intValue();
		  MesProductStep mesProductStep = mesProductStepService.getById(id);
		  mesProductStep.setId(0);
		  mv.addObject("mesProductStep",mesProductStep);
		
	
		return mv;
    }
    
   @RequestMapping(value = "/mesProductStepEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditMesProductStep(HttpServletRequest request) {
		System.out.println("MesProductStep controller :mesProductStepEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/exchange/mesProductStepEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			MesProductStep mesProductStep = new MesProductStep();
			mv.addObject("mesProductStep",mesProductStep);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  MesProductStep mesProductStep = mesProductStepService.getById(id);
		  mv.addObject("mesProductStep",mesProductStep);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveMesProductStepDetail.ef")
    @ResponseBody 
    public String   ajaxSaveMesProductStepDetail(@Valid   MesProductStep mesProductStep,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update MesProductStep  to update :="+mesProductStep.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "mesProductStep."+fieldError.getField()+"."+fieldError.getCode();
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
    	     mesProductStep.setUpdateBy(user.getUserCode());
    	     Result validateResult=mesProductStepService.validateUpdate(mesProductStep);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( mesProductStep.getId()<=0){
             
        	  mesProductStep.setCreateBy(user.getUserCode());
        	  
              Result result=mesProductStepService.addMesProductStep(mesProductStep);
              result.setMessage(getLocalMessage(result.getResultCode()));  
              result.setRetObject(mesProductStep); 
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			MesProductStep mesProductStepEdit= (MesProductStep)( mesProductStepService.getById(mesProductStep.getId()));
			String createByOrginal= mesProductStepEdit.getCreateBy();
			Date   creteDatetimeOrginal= mesProductStepEdit.getCreateDatetime();
			if(mesProductStepEdit.getVersion()!=mesProductStep.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          mesProductStepEdit.setId(mesProductStep.getId());
       	          mesProductStepEdit.setCode(mesProductStep.getCode());
       	          mesProductStepEdit.setWorkStation(mesProductStep.getWorkStation());
       	          mesProductStepEdit.setEnterDatetime(mesProductStep.getEnterDatetime());
       	          mesProductStepEdit.setExitDatetime(mesProductStep.getExitDatetime());
       	          mesProductStepEdit.setCreateBy(mesProductStep.getCreateBy());
       	          mesProductStepEdit.setUpdateBy(mesProductStep.getUpdateBy());
       	          mesProductStepEdit.setCreateDatetime(mesProductStep.getCreateDatetime());
       	          mesProductStepEdit.setUpdateDatetime(mesProductStep.getUpdateDatetime());
       	          mesProductStepEdit.setVersion(mesProductStep.getVersion());
       	          mesProductStepEdit.setUploadStatus(mesProductStep.getUploadStatus());
			
			//mesProductStepEdit.setCode(mesProductStep.getCode());
			//mesProductStepEdit.setNameCn(mesProductStep.getNameCn());
			//mesProductStepEdit.setNameEn(mesProductStep.getNameEn());
			
			mesProductStepEdit.increaseVersion();
			mesProductStepEdit.setUpdateDatetime(new Date());
			mesProductStepEdit.setUpdateBy(user.getUserCode());
			
			mesProductStepEdit.setCreateBy(createByOrginal);
			mesProductStepEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= mesProductStepService.updateMesProductStep( mesProductStepEdit);
	        result.setRetObject(mesProductStepEdit);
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
