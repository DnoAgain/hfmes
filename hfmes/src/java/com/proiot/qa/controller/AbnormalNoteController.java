package com.proiot.qa.controller;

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
import org.apache.poi.ss.usermodel.Cell;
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
import com.proiot.qa.domain.AbnormalNote;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qa.service.AbnormalNoteService;
import com.proiot.qa.service.impl.AbnormalNoteServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qa.view.AbnormalNoteListExcelView;
import com.proiot.qa.view.AbnormalNoteListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qa")
public class AbnormalNoteController extends BaseController {
	@Autowired
	private AbnormalNoteServiceImpl abnormalNoteService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("AbnormalNoteController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end AbnormalNoteController will destory");
	}

	@RequestMapping(value = "/abnormalNoteList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qa/abnormalNoteList");
	    return mv;
		//return "qa/abnormalNoteList";
	}

	@RequestMapping(value = "/ajaxSearchAbnormalNoteList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchAbnormalNoteList(
			HttpServletRequest request) {
		logger.info("AbnormalNote Controller ajaxSearch AbnormalNote List----");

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

		PaginationSupport page = abnormalNoteService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateAbnormalNote.ef")
	@ResponseBody
	public String ajaxUpdateAbnormalNote(HttpServletRequest request) {
		System.out.println("AbnormalNote Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			AbnormalNote abnormalNote = (AbnormalNote) (abnormalNoteService
					.getById(id));

			abnormalNote.setCode(code);
			abnormalNote.setNameCn(nameCn);
			abnormalNote.setNameEn(nameEn);
			

			abnormalNote.increaseVersion();
			abnormalNote.setUpdateDatetime(new Date());
			abnormalNoteService.updateAbnormalNote(abnormalNote);
			logger.debug("updateabnormalNote nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ abnormalNote.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			AbnormalNote abnormalNote = new AbnormalNote();
			abnormalNote.setCode(code);
			abnormalNote.setNameCn(nameCn);
			abnormalNote.setNameEn(nameEn);
			abnormalNote.setVersion(1);
			abnormalNote.setUpdateDatetime(new Date());
			abnormalNote.setCreateDatetime(new Date());
			abnormalNoteService.addAbnormalNote(abnormalNote);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteAbnormalNotees.ef")
	@ResponseBody
	public String ajaxDeleteAbnormalNotees(HttpServletRequest request) {
		System.out
				.println("AbnormalNote controller :ajaxDelete AbnormalNotees.ef ");
		String abnormalNoteIdStr = request.getParameter("abnormalNoteId");
		String[] abnormalNoteIdStrs = StringUtils.split(abnormalNoteIdStr, ",");
		for (int i = 0; i < abnormalNoteIdStrs.length; i++) {
			System.out
					.println("abnormalNote controller :start delete rows  data abnormalNote:"
							+ abnormalNoteIdStrs[i]);
			int abnormalNoteId = Integer.valueOf(abnormalNoteIdStrs[i])
					.intValue();
			//abnormalNoteService.deleteAbnormalNote(abnormalNoteId);
			
			
			Result result=abnormalNoteService.deleteAbnormalNote(abnormalNoteId);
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

	@RequestMapping(value = "/exportAbnormalNoteListToExcel.ef")
	public ModelAndView exportAbnormalNoteListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportAbnormalNoteListToExcel  rowsPerPageStr:"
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

		List retList = abnormalNoteService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		AbnormalNoteListExcelView view = new AbnormalNoteListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("abnormalNoteList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportAbnormalNoteListToPDF.ef")
	public ModelAndView exportAbnormalNoteListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportAbnormalNoteListToPDF   rowsPerPageStr:"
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

		List retList = abnormalNoteService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :AbnormalNoteListItext5PDFView view = new AbnormalNoteListItext5PDFView(rectangle.rotate());
		
		AbnormalNoteListItext5PDFView view = new AbnormalNoteListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("abnormalNoteList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportAbnormalNoteCurrentListToExcel.ef")
	public ModelAndView exportAbnormalNoteCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportabnormalNote current page  rowsPerPageStr:"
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

		PaginationSupport page = abnormalNoteService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("abnormalNoteList", page.getItems());
		md.setView(new AbnormalNoteListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportAbnormalNoteCurrentListToPDF.ef")
	public ModelAndView exportAbnormalNoteCurrentListToPDF(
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
				.println(" exportabnormalNoteCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = abnormalNoteService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//AbnormalNoteListItext5PDFView view = new AbnormalNoteListItext5PDFView(rectangle.rotate());
		
		AbnormalNoteListItext5PDFView view = new AbnormalNoteListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("abnormalNoteList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadAbnormalNoteList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadAbnormalNoteList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadAbnormalNoteList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("AbnormalNote Controller ajaxUploadAbnormalNoteList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadAbnormalNoteListByFile(files[i]);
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
	
	
	public int uploadAbnormalNoteListByFile(MultipartFile file) {
		logger.info("uploadabnormalNoteListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("AbnormalNoteController ajaxUpload AbnormalNote List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				//POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				//HSSFWorkbook wb = new HSSFWorkbook(fs);
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
			  
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadabnormalNoteListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						AbnormalNote abnormalNote = new AbnormalNote();
						abnormalNote.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						abnormalNote.setNameEn(getCellFormatValue(row
								.getCell(1)));
						abnormalNote.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//abnormalNote.setEmail(getCellFormatValue(row.getCell(3)));
						abnormalNote.setUpdateDatetime(new Date());
						abnormalNote.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(abnormalNote.getCode())
								&& ! StringUtils.isBlank(abnormalNote.getNameCn())
								&& ! StringUtils.isBlank(abnormalNote.getNameEn())) {

							System.out.println("abnormalNote:" + abnormalNote.toString());
							abnormalNoteService.addAbnormalNote(abnormalNote);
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

	
    
   @RequestMapping(value = "/abnormalNoteEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditAbnormalNote(HttpServletRequest request) {
		System.out.println("AbnormalNote controller :abnormalNoteEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qa/abnormalNoteEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			AbnormalNote abnormalNote = new AbnormalNote();
			mv.addObject("abnormalNote",abnormalNote);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  AbnormalNote abnormalNote = abnormalNoteService.getById(id);
		  mv.addObject("abnormalNote",abnormalNote);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/abnormalNoteCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditAbnormalNoteCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qa/abnormalNoteEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		AbnormalNote abnormalNote = abnormalNoteService.getById(id);
		abnormalNote.setId(0);
		mv.addObject("abnormalNote",abnormalNote);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveAbnormalNoteDetail.ef")
    @ResponseBody 
    public String   ajaxSaveAbnormalNoteDetail(@Valid   AbnormalNote abnormalNote,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update AbnormalNote  to update :="+abnormalNote.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "abnormalNote."+fieldError.getField()+"."+fieldError.getCode();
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
    	     abnormalNote.setUpdateBy(user.getUserCode());
    	     Result validateResult=abnormalNoteService.validateUpdate(abnormalNote);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( abnormalNote.getId()<=0){
             
        	  abnormalNote.setCreateBy(user.getUserCode());
        	  
              Result result=abnormalNoteService.addAbnormalNote(abnormalNote);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			AbnormalNote abnormalNoteEdit= (AbnormalNote)( abnormalNoteService.getById(abnormalNote.getId()));
			String createByOrginal= abnormalNoteEdit.getCreateBy();
			Date   creteDatetimeOrginal= abnormalNoteEdit.getCreateDatetime();
			if(abnormalNoteEdit.getVersion()!=abnormalNote.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          abnormalNoteEdit.setId(abnormalNote.getId());
       	          abnormalNoteEdit.setCode(abnormalNote.getCode());
       	          abnormalNoteEdit.setNameCn(abnormalNote.getNameCn());
       	          abnormalNoteEdit.setNameEn(abnormalNote.getNameEn());
       	          abnormalNoteEdit.setCategory(abnormalNote.getCategory());
       	          abnormalNoteEdit.setDisplayIndex(abnormalNote.getDisplayIndex());
       	          abnormalNoteEdit.setCreateBy(abnormalNote.getCreateBy());
       	          abnormalNoteEdit.setUpdateBy(abnormalNote.getUpdateBy());
       	          abnormalNoteEdit.setCreateDatetime(abnormalNote.getCreateDatetime());
       	          abnormalNoteEdit.setUpdateDatetime(abnormalNote.getUpdateDatetime());
       	          abnormalNoteEdit.setWkAddr(abnormalNote.getWkAddr());
       	          abnormalNoteEdit.setSn(abnormalNote.getSn());
       	          abnormalNoteEdit.setBomcode(abnormalNote.getBomcode());
       	          abnormalNoteEdit.setReason(abnormalNote.getReason());
       	          abnormalNoteEdit.setVersion(abnormalNote.getVersion());
			
			//abnormalNoteEdit.setCode(abnormalNote.getCode());
			//abnormalNoteEdit.setNameCn(abnormalNote.getNameCn());
			//abnormalNoteEdit.setNameEn(abnormalNote.getNameEn());
			
			abnormalNoteEdit.increaseVersion();
			abnormalNoteEdit.setUpdateDatetime(new Date());
			abnormalNoteEdit.setUpdateBy(user.getUserCode());
			
			abnormalNoteEdit.setCreateBy(createByOrginal);
			abnormalNoteEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= abnormalNoteService.updateAbnormalNote( abnormalNoteEdit);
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
