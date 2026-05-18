package com.proiot.torque.controller;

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
import com.proiot.torque.domain.NiujuRecord;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.torque.service.NiujuRecordService;
import com.proiot.torque.service.impl.NiujuRecordServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.torque.view.NiujuRecordListExcelView;
import com.proiot.torque.view.NiujuRecordListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/torque")
public class NiujuRecordController extends BaseController {
	@Autowired
	private NiujuRecordServiceImpl niujuRecordService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("NiujuRecordController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end NiujuRecordController will destory");
	}

	@RequestMapping(value = "/niujuRecordList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("torque/niujuRecordList");
	    return mv;
		//return "torque/niujuRecordList";
	}

	@RequestMapping(value = "/ajaxSearchNiujuRecordList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchNiujuRecordList(
			HttpServletRequest request) {
		logger.info("NiujuRecord Controller ajaxSearch NiujuRecord List----");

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

		PaginationSupport page = niujuRecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateNiujuRecord.ef")
	@ResponseBody
	public String ajaxUpdateNiujuRecord(HttpServletRequest request) {
		System.out.println("NiujuRecord Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			NiujuRecord niujuRecord = (NiujuRecord) (niujuRecordService
					.getById(id));

			niujuRecord.setCode(code);
			niujuRecord.setNameCn(nameCn);
			niujuRecord.setNameEn(nameEn);
			

			niujuRecord.increaseVersion();
			niujuRecord.setUpdateDatetime(new Date());
			niujuRecordService.updateNiujuRecord(niujuRecord);
			logger.debug("updateniujuRecord nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ niujuRecord.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			NiujuRecord niujuRecord = new NiujuRecord();
			niujuRecord.setCode(code);
			niujuRecord.setNameCn(nameCn);
			niujuRecord.setNameEn(nameEn);
			niujuRecord.setVersion(1);
			niujuRecord.setUpdateDatetime(new Date());
			niujuRecord.setCreateDatetime(new Date());
			niujuRecordService.addNiujuRecord(niujuRecord);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteNiujuRecordes.ef")
	@ResponseBody
	public String ajaxDeleteNiujuRecordes(HttpServletRequest request) {
		System.out
				.println("NiujuRecord controller :ajaxDelete NiujuRecordes.ef ");
		String niujuRecordIdStr = request.getParameter("niujuRecordId");
		String[] niujuRecordIdStrs = StringUtils.split(niujuRecordIdStr, ",");
		for (int i = 0; i < niujuRecordIdStrs.length; i++) {
			System.out
					.println("niujuRecord controller :start delete rows  data niujuRecord:"
							+ niujuRecordIdStrs[i]);
			int niujuRecordId = Integer.valueOf(niujuRecordIdStrs[i])
					.intValue();
			//niujuRecordService.deleteNiujuRecord(niujuRecordId);
			
			
			Result result=niujuRecordService.deleteNiujuRecord(niujuRecordId);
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

	@RequestMapping(value = "/exportNiujuRecordListToExcel.ef")
	public ModelAndView exportNiujuRecordListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportNiujuRecordListToExcel  rowsPerPageStr:"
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

		List retList = niujuRecordService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		NiujuRecordListExcelView view = new NiujuRecordListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("niujuRecordList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportNiujuRecordListToPDF.ef")
	public ModelAndView exportNiujuRecordListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportNiujuRecordListToPDF   rowsPerPageStr:"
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

		List retList = niujuRecordService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :NiujuRecordListItext5PDFView view = new NiujuRecordListItext5PDFView(rectangle.rotate());
		
		NiujuRecordListItext5PDFView view = new NiujuRecordListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("niujuRecordList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportNiujuRecordCurrentListToExcel.ef")
	public ModelAndView exportNiujuRecordCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportniujuRecord current page  rowsPerPageStr:"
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

		PaginationSupport page = niujuRecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("niujuRecordList", page.getItems());
		md.setView(new NiujuRecordListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportNiujuRecordCurrentListToPDF.ef")
	public ModelAndView exportNiujuRecordCurrentListToPDF(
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
				.println(" exportniujuRecordCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = niujuRecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//NiujuRecordListItext5PDFView view = new NiujuRecordListItext5PDFView(rectangle.rotate());
		
		NiujuRecordListItext5PDFView view = new NiujuRecordListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("niujuRecordList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadNiujuRecordList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadNiujuRecordList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadNiujuRecordList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("NiujuRecord Controller ajaxUploadNiujuRecordList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadNiujuRecordListByFile(files[i]);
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
	
	
	public int uploadNiujuRecordListByFile(MultipartFile file) {
		logger.info("uploadniujuRecordListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("NiujuRecordController ajaxUpload NiujuRecord List.ef- is not empty ,file name:"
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
					logger.debug("uploadniujuRecordListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						NiujuRecord niujuRecord = new NiujuRecord();
						niujuRecord.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						niujuRecord.setNameEn(getCellFormatValue(row
								.getCell(1)));
						niujuRecord.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//niujuRecord.setEmail(getCellFormatValue(row.getCell(3)));
						niujuRecord.setUpdateDatetime(new Date());
						niujuRecord.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(niujuRecord.getCode())
								&& ! StringUtils.isBlank(niujuRecord.getNameCn())
								&& ! StringUtils.isBlank(niujuRecord.getNameEn())) {

							System.out.println("niujuRecord:" + niujuRecord.toString());
							niujuRecordService.addNiujuRecord(niujuRecord);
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

	
    
   @RequestMapping(value = "/niujuRecordEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditNiujuRecord(HttpServletRequest request) {
		System.out.println("NiujuRecord controller :niujuRecordEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/torque/niujuRecordEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			NiujuRecord niujuRecord = new NiujuRecord();
			mv.addObject("niujuRecord",niujuRecord);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  NiujuRecord niujuRecord = niujuRecordService.getById(id);
		  mv.addObject("niujuRecord",niujuRecord);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/niujuRecordCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditNiujuRecordCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/torque/niujuRecordEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		NiujuRecord niujuRecord = niujuRecordService.getById(id);
		niujuRecord.setId(0);
		mv.addObject("niujuRecord",niujuRecord);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveNiujuRecordDetail.ef")
    @ResponseBody 
    public String   ajaxSaveNiujuRecordDetail(@Valid   NiujuRecord niujuRecord,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update NiujuRecord  to update :="+niujuRecord.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "niujuRecord."+fieldError.getField()+"."+fieldError.getCode();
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
    	     niujuRecord.setUpdateBy(user.getUserCode());
    	     Result validateResult=niujuRecordService.validateUpdate(niujuRecord);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( niujuRecord.getId()<=0){
             
        	  niujuRecord.setCreateBy(user.getUserCode());
        	  
              Result result=niujuRecordService.addNiujuRecord(niujuRecord);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			NiujuRecord niujuRecordEdit= (NiujuRecord)( niujuRecordService.getById(niujuRecord.getId()));
			String createByOrginal= niujuRecordEdit.getCreateBy();
			Date   creteDatetimeOrginal= niujuRecordEdit.getCreateDatetime();
			if(niujuRecordEdit.getVersion()!=niujuRecord.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          niujuRecordEdit.setId(niujuRecord.getId());
       	          niujuRecordEdit.setCode(niujuRecord.getCode());
       	          niujuRecordEdit.setNameCn(niujuRecord.getNameCn());
       	          niujuRecordEdit.setNameEn(niujuRecord.getNameEn());
       	          niujuRecordEdit.setCreateBy(niujuRecord.getCreateBy());
       	          niujuRecordEdit.setUpdateBy(niujuRecord.getUpdateBy());
       	          niujuRecordEdit.setCreateDatetime(niujuRecord.getCreateDatetime());
       	          niujuRecordEdit.setUpdateDatetime(niujuRecord.getUpdateDatetime());
       	          niujuRecordEdit.setVersion(niujuRecord.getVersion());
       	          niujuRecordEdit.setSn(niujuRecord.getSn());
       	          niujuRecordEdit.setSeqcode(niujuRecord.getSeqcode());
       	          niujuRecordEdit.setTorque(niujuRecord.getTorque());
       	          niujuRecordEdit.setAngle(niujuRecord.getAngle());
       	          niujuRecordEdit.setTighteningStatus(niujuRecord.getTighteningStatus());
			
			//niujuRecordEdit.setCode(niujuRecord.getCode());
			//niujuRecordEdit.setNameCn(niujuRecord.getNameCn());
			//niujuRecordEdit.setNameEn(niujuRecord.getNameEn());
			
			niujuRecordEdit.increaseVersion();
			niujuRecordEdit.setUpdateDatetime(new Date());
			niujuRecordEdit.setUpdateBy(user.getUserCode());
			
			niujuRecordEdit.setCreateBy(createByOrginal);
			niujuRecordEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= niujuRecordService.updateNiujuRecord( niujuRecordEdit);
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
