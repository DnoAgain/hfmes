package com.proiot.security.controller;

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
import com.proiot.security.domain.LubricationSteps;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.security.service.LubricationStepsService;
import com.proiot.security.service.impl.LubricationStepsServiceImpl;
import com.proiot.security.view.LubricationStepsListExcelView;
import com.proiot.security.view.LubricationStepsListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/dev")
public class LubricationStepsController extends BaseController {
	@Autowired
	private LubricationStepsServiceImpl lubricationStepsService;

	@PostConstruct
	public void register() {
		logger.debug("LubricationStepsController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end LubricationStepsController will destory");
	}

	@RequestMapping(value = "/lubricationStepsList.ef")
	public String startPage() {
		return "dev/lubricationStepsList";
	}
	
	@RequestMapping(value = "/editLubricationSteps.ef")
    @ResponseBody 
    public ModelAndView   editLubricationSteps(HttpServletRequest request) {
		ModelAndView mv = new ModelAndView("/dev/lubricationStepsList");
		String cellvalue= request.getParameter("cellvalue");

		System.out.println("editLubricationSteps cellvalue="+cellvalue);
		mv.addObject("specCode",cellvalue);
		return mv; 
    }
	
	@RequestMapping(value = "/ajaxReflashLubricationStepsList.ef")
	@ResponseBody
	public PaginationSupport ajaxReflashLubricationStepsList(
			HttpServletRequest request) {
		logger.info("LubricationSteps Controller ajaxSearch LubricationSteps List----");
        
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		String specCode=request.getParameter("specCode");
		System.out.println("ajaxReflashLubricationStepsList.ef specCode="+specCode);
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = lubricationStepsService.findLikeCombindToPage2(
				code, specCode,nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	//得到润滑步骤
	@RequestMapping(value="/ajaxGetLubricationStep.ef")
	@ResponseBody
	public String ajaxGetLubricationStep(HttpServletRequest request){
		String cellvalue=request.getParameter("cellvalue");
		System.out.println("ajaxGetLubricationStep cellvalue="+cellvalue);

		@SuppressWarnings("unchecked")
		List<LubricationSteps> list=lubricationStepsService.findAllData2(cellvalue, "id", "ASC");
		System.out.println("ajaxGetLubricationStep list="+list);
		String str=com.alibaba.fastjson.JSON.toJSONString(list);
		System.out.println("ajaxGetLubricationStep list="+str);
		return str;		
	}
	
	//增加润滑步骤
	/*@RequestMapping(value="/ajaxAddLubricationStep.ef")
	@ResponseBody
	public String ajaxAddLubricationStep(HttpServletRequest request){
		String cellvalue=request.getParameter("cellvalue");
		String stepnum=request.getParameter("stepnum");
		String descri=request.getParameter("descri");
		System.out.println("ajaxAddLubricationStep cellvalue="+cellvalue+",stepnum="+stepnum+",descri="+descri);		
		LubricationSteps lubricationSteps=new LubricationSteps();
		lubricationSteps.setCode(cellvalue+"-"+stepnum);
		lubricationSteps.setSeqindex(Integer.parseInt(stepnum));
		lubricationSteps.setGuideline(descri);
		lubricationSteps.setLubricationSpec(cellvalue);
		lubricationSteps.setCreateDatetime(new Date());
		lubricationSteps.setUpdateDatetime(new Date());
		lubricationSteps.setVersion(1);
		User user= (User)(request.getSession().getAttribute("user"));
  	    lubricationSteps.setCreateBy(user.getUserCode());
  	    lubricationSteps.setUpdateBy(user.getUserCode());
  	    lubricationStepsService.addLubricationSteps(lubricationSteps);
		return null;
		
	}*/

	@RequestMapping(value = "/ajaxSearchLubricationStepsList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchLubricationStepsList(
			HttpServletRequest request) {
		logger.info("LubricationSteps Controller ajaxSearch LubricationSteps List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		String specCode=request.getParameter("specCode");
		System.out.println("ajaxSearchLubricationStepsList specCode="+specCode);
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = lubricationStepsService.findLikeCombindToPage2(
				code, specCode,nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateLubricationSteps.ef")
	@ResponseBody
	public String ajaxUpdateLubricationSteps(HttpServletRequest request) {
		System.out.println("LubricationSteps Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			LubricationSteps lubricationSteps = (LubricationSteps) (lubricationStepsService
					.getById(id));

			lubricationSteps.setCode(code);
			lubricationSteps.setNameCn(nameCn);
			lubricationSteps.setNameEn(nameEn);
			

			lubricationSteps.increaseVersion();
			lubricationSteps.setUpdateDatetime(new Date());
			lubricationStepsService.updateLubricationSteps(lubricationSteps);
			logger.debug("updatelubricationSteps nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ lubricationSteps.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			LubricationSteps lubricationSteps = new LubricationSteps();

			lubricationSteps.setCode(code);
			lubricationSteps.setNameCn(nameCn);
			lubricationSteps.setNameEn(nameEn);
			//lubricationSteps.setEmail(email);
			lubricationSteps.setVersion(1);
			lubricationSteps.setUpdateDatetime(new Date());
			lubricationSteps.setCreateDatetime(new Date());
			lubricationStepsService.addLubricationSteps(lubricationSteps);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteLubricationStepses.ef")
	@ResponseBody
	public String ajaxDeleteLubricationStepses(HttpServletRequest request) {
		System.out
				.println("LubricationSteps controller :ajaxDelete LubricationStepses.ef ");
		String lubricationStepsIdStr = request.getParameter("lubricationStepsId");
		String[] lubricationStepsIdStrs = StringUtils.split(lubricationStepsIdStr, ",");
		for (int i = 0; i < lubricationStepsIdStrs.length; i++) {
			System.out
					.println("lubricationSteps controller :start delete rows  data lubricationSteps:"
							+ lubricationStepsIdStrs[i]);
			int lubricationStepsId = Integer.valueOf(lubricationStepsIdStrs[i])
					.intValue();
			lubricationStepsService.deleteLubricationSteps(lubricationStepsId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportLubricationStepsListToExcel.ef")
	public ModelAndView exportLubricationStepsListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportLubricationStepsListToExcel  rowsPerPageStr:"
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

		List retList = lubricationStepsService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		LubricationStepsListExcelView view = new LubricationStepsListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("lubricationStepsList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportLubricationStepsListToPDF.ef")
	public ModelAndView exportLubricationStepsListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportLubricationStepsListToPDF   rowsPerPageStr:"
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

		List retList = lubricationStepsService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :LubricationStepsListItext5PDFView view = new LubricationStepsListItext5PDFView(rectangle.rotate());
		
		LubricationStepsListItext5PDFView view = new LubricationStepsListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("lubricationStepsList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportLubricationStepsCurrentListToExcel.ef")
	public ModelAndView exportLubricationStepsCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportlubricationSteps current page  rowsPerPageStr:"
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

		PaginationSupport page = lubricationStepsService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("lubricationStepsList", page.getItems());
		md.setView(new LubricationStepsListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportLubricationStepsCurrentListToPDF.ef")
	public ModelAndView exportLubricationStepsCurrentListToPDF(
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
				.println(" exportlubricationStepsCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = lubricationStepsService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//LubricationStepsListItext5PDFView view = new LubricationStepsListItext5PDFView(rectangle.rotate());
		
		LubricationStepsListItext5PDFView view = new LubricationStepsListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("lubricationStepsList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadLubricationStepsList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadLubricationStepsList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadLubricationStepsList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("LubricationSteps Controller ajaxUploadLubricationStepsList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadLubricationStepsListByFile(files[i]);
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
	
	
	public int uploadLubricationStepsListByFile(MultipartFile file) {
		logger.info("uploadlubricationStepsListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("LubricationStepsController ajaxUpload LubricationSteps List.ef- is not empty ,file name:"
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
					logger.debug("uploadlubricationStepsListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						LubricationSteps lubricationSteps = new LubricationSteps();
						lubricationSteps.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						lubricationSteps.setNameEn(getCellFormatValue(row
								.getCell(1)));
						lubricationSteps.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//lubricationSteps.setEmail(getCellFormatValue(row.getCell(3)));
						lubricationSteps.setUpdateDatetime(new Date());
						lubricationSteps.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(lubricationSteps.getCode())
								&& ! StringUtils.isBlank(lubricationSteps.getNameCn())
								&& ! StringUtils.isBlank(lubricationSteps.getNameEn())) {

							System.out.println("lubricationSteps:" + lubricationSteps.toString());
							lubricationStepsService.addLubricationSteps(lubricationSteps);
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

	
    
   @RequestMapping(value = "/lubricationStepsEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditLubricationSteps(HttpServletRequest request) {
		
		ModelAndView mv = new ModelAndView("/dev/lubricationStepsEdit");
		String idStr=  request.getParameter("id"); 
		String specCode=request.getParameter("specCode");
		System.out.println("lubricationStepsEdit.ef idStr="+idStr+",specCode="+specCode);
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			LubricationSteps lubricationSteps = new LubricationSteps();
			lubricationSteps.setLubricationSpec(specCode);
			mv.addObject("lubricationSteps",lubricationSteps);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  LubricationSteps lubricationSteps = lubricationStepsService.getById(id);
		  mv.addObject("lubricationSteps",lubricationSteps);
		  System.out.println("lubricationStepsEdit.ef lubricationSteps="+lubricationSteps);
		}
	  
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveLubricationStepsDetail.ef")
    @ResponseBody 
    public String   ajaxSaveLubricationStepsDetail(@Valid   LubricationSteps lubricationSteps,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update LubricationSteps  to update :="+lubricationSteps.toString());
    	 System.out.println("ajaxSaveLubricationStepsDetail bindingResult="+bindingResult+",bindingResult.hasErrors()="+bindingResult.hasErrors());
    	 System.out.println("ajaxSaveLubricationStepsDetail lubricationSteps="+lubricationSteps);
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "lubricationSteps."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 System.out.println("result ="+result);
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	System.out.println("ajaxSaveLubricationStepsDetail lubricationSteps.getId()="+lubricationSteps.getId());
        if( lubricationSteps.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  lubricationSteps.setCreateBy(user.getUserCode());
        	  lubricationSteps.setUpdateBy(user.getUserCode());
        	  String code=lubricationSteps.getLubricationSpec()+"-"+lubricationSteps.getSeqindex();
        	  lubricationSteps.setCode(code);
              Result result=lubricationStepsService.addLubricationSteps(lubricationSteps);
              System.out.println("ajaxSaveLubricationStepsDetail2 result.getResultCode()="+result.getResultCode());
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			LubricationSteps lubricationStepsEdit= (LubricationSteps)( lubricationStepsService.getById(lubricationSteps.getId()));
			if(lubricationStepsEdit.getVersion()!=lubricationSteps.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			lubricationStepsEdit.setCode(lubricationSteps.getCode());
			lubricationStepsEdit.setGuideline(lubricationSteps.getGuideline());
			lubricationStepsEdit.setSeqindex(lubricationSteps.getSeqindex());
			lubricationStepsEdit.increaseVersion();
			lubricationStepsEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    lubricationStepsEdit.setUpdateBy(user.getUserCode());
	        Result result= lubricationStepsService.updateLubricationSteps( lubricationStepsEdit);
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
