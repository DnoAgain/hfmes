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
import com.proiot.qc.domain.Qcdevice;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qc.service.QcdeviceService;
import com.proiot.qc.service.impl.QcdeviceServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qc.view.QcdeviceListExcelView;
import com.proiot.qc.view.QcdeviceListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class QcdeviceController extends BaseController {
	@Autowired
	private QcdeviceServiceImpl qcdeviceService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("QcdeviceController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QcdeviceController will destory");
	}

	@RequestMapping(value = "/qcdeviceList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/qcdeviceList");
	    return mv;
		//return "qc/qcdeviceList";
	}

	@RequestMapping(value = "/ajaxSearchQcdeviceList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQcdeviceList(
			HttpServletRequest request) {
		logger.info("Qcdevice Controller ajaxSearch Qcdevice List----");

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

		PaginationSupport page = qcdeviceService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateQcdevice.ef")
	@ResponseBody
	public String ajaxUpdateQcdevice(HttpServletRequest request) {
		System.out.println("Qcdevice Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Qcdevice qcdevice = (Qcdevice) (qcdeviceService
					.getById(id));

			qcdevice.setCode(code);
			qcdevice.setNameCn(nameCn);
			qcdevice.setNameEn(nameEn);
			

			qcdevice.increaseVersion();
			qcdevice.setUpdateDatetime(new Date());
			qcdeviceService.updateQcdevice(qcdevice);
			logger.debug("updateqcdevice nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qcdevice.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Qcdevice qcdevice = new Qcdevice();
			qcdevice.setCode(code);
			qcdevice.setNameCn(nameCn);
			qcdevice.setNameEn(nameEn);
			qcdevice.setVersion(1);
			qcdevice.setUpdateDatetime(new Date());
			qcdevice.setCreateDatetime(new Date());
			qcdeviceService.addQcdevice(qcdevice);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteQcdevicees.ef")
	@ResponseBody
	public String ajaxDeleteQcdevicees(HttpServletRequest request) {
		System.out
				.println("Qcdevice controller :ajaxDelete Qcdevicees.ef ");
		String qcdeviceIdStr = request.getParameter("qcdeviceId");
		String[] qcdeviceIdStrs = StringUtils.split(qcdeviceIdStr, ",");
		for (int i = 0; i < qcdeviceIdStrs.length; i++) {
			System.out
					.println("qcdevice controller :start delete rows  data qcdevice:"
							+ qcdeviceIdStrs[i]);
			int qcdeviceId = Integer.valueOf(qcdeviceIdStrs[i])
					.intValue();
			//qcdeviceService.deleteQcdevice(qcdeviceId);
			
			
			Result result=qcdeviceService.deleteQcdevice(qcdeviceId);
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

	@RequestMapping(value = "/exportQcdeviceListToExcel.ef")
	public ModelAndView exportQcdeviceListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQcdeviceListToExcel  rowsPerPageStr:"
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

		List retList = qcdeviceService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QcdeviceListExcelView view = new QcdeviceListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qcdeviceList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcdeviceListToPDF.ef")
	public ModelAndView exportQcdeviceListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQcdeviceListToPDF   rowsPerPageStr:"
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

		List retList = qcdeviceService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QcdeviceListItext5PDFView view = new QcdeviceListItext5PDFView(rectangle.rotate());
		
		QcdeviceListItext5PDFView view = new QcdeviceListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcdeviceList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcdeviceCurrentListToExcel.ef")
	public ModelAndView exportQcdeviceCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportqcdevice current page  rowsPerPageStr:"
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

		PaginationSupport page = qcdeviceService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qcdeviceList", page.getItems());
		md.setView(new QcdeviceListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQcdeviceCurrentListToPDF.ef")
	public ModelAndView exportQcdeviceCurrentListToPDF(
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
				.println(" exportqcdeviceCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = qcdeviceService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QcdeviceListItext5PDFView view = new QcdeviceListItext5PDFView(rectangle.rotate());
		
		QcdeviceListItext5PDFView view = new QcdeviceListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcdeviceList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQcdeviceList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQcdeviceList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQcdeviceList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Qcdevice Controller ajaxUploadQcdeviceList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQcdeviceListByFile(files[i]);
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
	
	
	public int uploadQcdeviceListByFile(MultipartFile file) {
		logger.info("uploadqcdeviceListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QcdeviceController ajaxUpload Qcdevice List.ef- is not empty ,file name:"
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
					logger.debug("uploadqcdeviceListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Qcdevice qcdevice = new Qcdevice();
						qcdevice.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qcdevice.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qcdevice.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qcdevice.setEmail(getCellFormatValue(row.getCell(3)));
						qcdevice.setUpdateDatetime(new Date());
						qcdevice.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qcdevice.getCode())
								&& ! StringUtils.isBlank(qcdevice.getNameCn())
								&& ! StringUtils.isBlank(qcdevice.getNameEn())) {

							System.out.println("qcdevice:" + qcdevice.toString());
							qcdeviceService.addQcdevice(qcdevice);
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

	
    
   @RequestMapping(value = "/qcdeviceEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQcdevice(HttpServletRequest request) {
		System.out.println("Qcdevice controller :qcdeviceEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/qcdeviceEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Qcdevice qcdevice = new Qcdevice();
			mv.addObject("qcdevice",qcdevice);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Qcdevice qcdevice = qcdeviceService.getById(id);
		  mv.addObject("qcdevice",qcdevice);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/qcdeviceCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditQcdeviceCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qc/qcdeviceEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		Qcdevice qcdevice = qcdeviceService.getById(id);
		qcdevice.setId(0);
		mv.addObject("qcdevice",qcdevice);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveQcdeviceDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQcdeviceDetail(@Valid   Qcdevice qcdevice,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Qcdevice  to update :="+qcdevice.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qcdevice."+fieldError.getField()+"."+fieldError.getCode();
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
    	     qcdevice.setUpdateBy(user.getUserCode());
    	     Result validateResult=qcdeviceService.validateUpdate(qcdevice);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qcdevice.getId()<=0){
             
        	  qcdevice.setCreateBy(user.getUserCode());
        	  
              Result result=qcdeviceService.addQcdevice(qcdevice);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Qcdevice qcdeviceEdit= (Qcdevice)( qcdeviceService.getById(qcdevice.getId()));
			String createByOrginal= qcdeviceEdit.getCreateBy();
			Date   creteDatetimeOrginal= qcdeviceEdit.getCreateDatetime();
			if(qcdeviceEdit.getVersion()!=qcdevice.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qcdeviceEdit.setId(qcdevice.getId());
       	          qcdeviceEdit.setCode(qcdevice.getCode());
       	          qcdeviceEdit.setNameEn(qcdevice.getNameEn());
       	          qcdeviceEdit.setNameCn(qcdevice.getNameCn());
       	          qcdeviceEdit.setVersion(qcdevice.getVersion());
       	          qcdeviceEdit.setCreateDatetime(qcdevice.getCreateDatetime());
       	          qcdeviceEdit.setUpdateDatetime(qcdevice.getUpdateDatetime());
       	          qcdeviceEdit.setCreateBy(qcdevice.getCreateBy());
       	          qcdeviceEdit.setUpdateBy(qcdevice.getUpdateBy());
       	          qcdeviceEdit.setStatus(qcdevice.getStatus());
       	          qcdeviceEdit.setFaultId(qcdevice.getFaultId());
       	          qcdeviceEdit.setMacAddr(qcdevice.getMacAddr());
       	          qcdeviceEdit.setProductId(qcdevice.getProductId());
			
			//qcdeviceEdit.setCode(qcdevice.getCode());
			//qcdeviceEdit.setNameCn(qcdevice.getNameCn());
			//qcdeviceEdit.setNameEn(qcdevice.getNameEn());
			
			qcdeviceEdit.increaseVersion();
			qcdeviceEdit.setUpdateDatetime(new Date());
			qcdeviceEdit.setUpdateBy(user.getUserCode());
			
			qcdeviceEdit.setCreateBy(createByOrginal);
			qcdeviceEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qcdeviceService.updateQcdevice( qcdeviceEdit);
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
