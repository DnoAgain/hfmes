package com.proiot.work.controller;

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
import com.proiot.work.domain.MesIssue;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.work.service.MesIssueService;
import com.proiot.work.service.impl.MesIssueServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.work.view.MesIssueListExcelView;
import com.proiot.work.view.MesIssueListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/work")
public class MesIssueController extends BaseController {
	@Autowired
	private MesIssueServiceImpl mesIssueService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("MesIssueController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end MesIssueController will destory");
	}

	@RequestMapping(value = "/mesIssueList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("work/mesIssueList");
	    return mv;
		//return "work/mesIssueList";
	}

	@RequestMapping(value = "/ajaxSearchMesIssueList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchMesIssueList(
			HttpServletRequest request) {
		logger.info("MesIssue Controller ajaxSearch MesIssue List----");

		String wbs = request.getParameter("wbs");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		System.out.println("orderpropetry=" + orderProperty);
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 100;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = mesIssueService.findLikeCombindToPage(
				code, wbs, startIndex,rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateMesIssue.ef")
	@ResponseBody
	public String ajaxUpdateMesIssue(HttpServletRequest request) {
		System.out.println("MesIssue Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			MesIssue mesIssue = (MesIssue) (mesIssueService
					.getById(id));

			mesIssue.setCode(code);
			mesIssue.setNameCn(nameCn);
			mesIssue.setNameEn(nameEn);
			

			mesIssue.increaseVersion();
			mesIssue.setUpdateDatetime(new Date());
			mesIssueService.updateMesIssue(mesIssue);
			logger.debug("updatemesIssue nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ mesIssue.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			MesIssue mesIssue = new MesIssue();
			mesIssue.setCode(code);
			mesIssue.setNameCn(nameCn);
			mesIssue.setNameEn(nameEn);
			mesIssue.setVersion(1);
			mesIssue.setUpdateDatetime(new Date());
			mesIssue.setCreateDatetime(new Date());
			mesIssueService.addMesIssue(mesIssue);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteMesIssuees.ef")
	@ResponseBody
	public String ajaxDeleteMesIssuees(HttpServletRequest request) {
		System.out
				.println("MesIssue controller :ajaxDelete MesIssuees.ef ");
		String mesIssueIdStr = request.getParameter("mesIssueId");
		String[] mesIssueIdStrs = StringUtils.split(mesIssueIdStr, ",");
		for (int i = 0; i < mesIssueIdStrs.length; i++) {
			System.out
					.println("mesIssue controller :start delete rows  data mesIssue:"
							+ mesIssueIdStrs[i]);
			int mesIssueId = Integer.valueOf(mesIssueIdStrs[i])
					.intValue();
			//mesIssueService.deleteMesIssue(mesIssueId);
			
			
			Result result=mesIssueService.deleteMesIssue(mesIssueId);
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

	@RequestMapping(value = "/exportMesIssueListToExcel.ef")
	public ModelAndView exportMesIssueListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMesIssueListToExcel  rowsPerPageStr:"
				+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 100;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		List retList = mesIssueService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		MesIssueListExcelView view = new MesIssueListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("mesIssueList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMesIssueListToPDF.ef")
	public ModelAndView exportMesIssueListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMesIssueListToPDF   rowsPerPageStr:"
				+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 100;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		List retList = mesIssueService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :MesIssueListItext5PDFView view = new MesIssueListItext5PDFView(rectangle.rotate());
		
		MesIssueListItext5PDFView view = new MesIssueListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("mesIssueList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMesIssueCurrentListToExcel.ef")
	public ModelAndView exportMesIssueCurrentListToExcel(
			HttpServletRequest request) {
		String wbs = request.getParameter("wbs");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportmesIssue current page  rowsPerPageStr:"
				+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 100;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = mesIssueService.findLikeCombindToPage(
				code, wbs,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("mesIssueList", page.getItems());
		md.setView(new MesIssueListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportMesIssueCurrentListToPDF.ef")
	public ModelAndView exportMesIssueCurrentListToPDF(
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
		
        String wbs = request.getParameter("wbs");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out
				.println(" exportmesIssueCurrentListToPDF.ef    rowsPerPageStr:"
						+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 100;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = mesIssueService.findLikeCombindToPage(
				code, wbs,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//MesIssueListItext5PDFView view = new MesIssueListItext5PDFView(rectangle.rotate());
		
		MesIssueListItext5PDFView view = new MesIssueListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("mesIssueList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadMesIssueList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadMesIssueList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadMesIssueList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("MesIssue Controller ajaxUploadMesIssueList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadMesIssueListByFile(files[i]);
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
	
	
	public int uploadMesIssueListByFile(MultipartFile file) {
		logger.info("uploadmesIssueListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("MesIssueController ajaxUpload MesIssue List.ef- is not empty ,file name:"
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
					logger.debug("uploadmesIssueListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						MesIssue mesIssue = new MesIssue();
						mesIssue.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						mesIssue.setNameEn(getCellFormatValue(row
								.getCell(1)));
						mesIssue.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//mesIssue.setEmail(getCellFormatValue(row.getCell(3)));
						mesIssue.setUpdateDatetime(new Date());
						mesIssue.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(mesIssue.getCode())
								&& ! StringUtils.isBlank(mesIssue.getNameCn())
								&& ! StringUtils.isBlank(mesIssue.getNameEn())) {

							System.out.println("mesIssue:" + mesIssue.toString());
							mesIssueService.addMesIssue(mesIssue);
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

	
	
	@RequestMapping(value = "/mesIssueCopy.ef")
    @ResponseBody 
    public ModelAndView   ajaxCopyMesIssue(HttpServletRequest request) {
		System.out.println("MesIssue controller :mesIssueEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/work/mesIssueEdit");
		String idStr=  request.getParameter("id"); 
		
		
		  int id = Integer.valueOf( idStr).intValue();
		  MesIssue mesIssue = mesIssueService.getById(id);
		  mesIssue.setId(0);
		  mv.addObject("mesIssue",mesIssue);
		
	
		return mv;
    }
    
   @RequestMapping(value = "/mesIssueEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditMesIssue(HttpServletRequest request) {
		System.out.println("MesIssue controller :mesIssueEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/work/mesIssueEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			MesIssue mesIssue = new MesIssue();
			mv.addObject("mesIssue",mesIssue);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  MesIssue mesIssue = mesIssueService.getById(id);
		  mv.addObject("mesIssue",mesIssue);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveMesIssueDetail.ef")
    @ResponseBody 
    public String   ajaxSaveMesIssueDetail(@Valid   MesIssue mesIssue,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update MesIssue  to update :="+mesIssue.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "mesIssue."+fieldError.getField()+"."+fieldError.getCode();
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
    	     mesIssue.setUpdateBy(user.getUserCode());
    	     Result validateResult=mesIssueService.validateUpdate(mesIssue);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( mesIssue.getId()<=0){
             
        	  mesIssue.setCreateBy(user.getUserCode());
        	  
              Result result=mesIssueService.addMesIssue(mesIssue);
              result.setMessage(getLocalMessage(result.getResultCode()));  
              result.setRetObject(mesIssue); 
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			MesIssue mesIssueEdit= (MesIssue)( mesIssueService.getById(mesIssue.getId()));
			String createByOrginal= mesIssueEdit.getCreateBy();
			Date   creteDatetimeOrginal= mesIssueEdit.getCreateDatetime();
			if(mesIssueEdit.getVersion()!=mesIssue.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          mesIssueEdit.setId(mesIssue.getId());
       	          mesIssueEdit.setCode(mesIssue.getCode());
       	          mesIssueEdit.setNameCn(mesIssue.getNameCn());
       	          mesIssueEdit.setNameEn(mesIssue.getNameEn());
       	          mesIssueEdit.setSn(mesIssue.getSn());
       	          mesIssueEdit.setWbs(mesIssue.getWbs());
       	          mesIssueEdit.setIssueCode(mesIssue.getIssueCode());
       	          mesIssueEdit.setCreateBy(mesIssue.getCreateBy());
       	          mesIssueEdit.setUpdateBy(mesIssue.getUpdateBy());
       	          mesIssueEdit.setCreateDatetime(mesIssue.getCreateDatetime());
       	          mesIssueEdit.setUpdateDatetime(mesIssue.getUpdateDatetime());
       	          mesIssueEdit.setVersion(mesIssue.getVersion());
       	          mesIssueEdit.setCategory(mesIssue.getCategory());
			
			//mesIssueEdit.setCode(mesIssue.getCode());
			//mesIssueEdit.setNameCn(mesIssue.getNameCn());
			//mesIssueEdit.setNameEn(mesIssue.getNameEn());
			
			mesIssueEdit.increaseVersion();
			mesIssueEdit.setUpdateDatetime(new Date());
			mesIssueEdit.setUpdateBy(user.getUserCode());
			
			mesIssueEdit.setCreateBy(createByOrginal);
			mesIssueEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= mesIssueService.updateMesIssue( mesIssueEdit);
	        result.setRetObject(mesIssueEdit);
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
