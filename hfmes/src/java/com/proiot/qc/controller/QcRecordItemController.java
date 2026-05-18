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
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.domain.QcRecordItem;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qc.service.QcRecordItemService;
import com.proiot.qc.service.impl.QcRecordItemServiceImpl;
import com.proiot.qc.service.impl.QcRecordServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qc.view.QcRecordItemListExcelView;
import com.proiot.qc.view.QcRecordItemListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class QcRecordItemController extends BaseController {
	@Autowired
	private QcRecordItemServiceImpl qcRecordItemService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("QcRecordItemController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QcRecordItemController will destory");
	}

	@RequestMapping(value = "/qcRecordItemList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/qcRecordItemList");
	    return mv;
		//return "qc/qcRecordItemList";
	}

	@RequestMapping(value = "/ajaxSearchQcRecordItemList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQcRecordItemList(
			HttpServletRequest request) {
		logger.info("QcRecordItem Controller ajaxSearch QcRecordItem List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String pid=request.getParameter("pid");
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
		
		PaginationSupport page = qcRecordItemService.findLikeCombindToPage2(pid,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.err.println("Items=" + retList);
		// return retList;
		return page;

	}
	
	@Autowired
	QcRecordServiceImpl qcRecordService;
	@RequestMapping(value = "/getDetailPage.ef")
	@ResponseBody 
	public ModelAndView getDetailPage(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("qc/qcRecordDetail");
	    String pid= request.getParameter("pid");
	    QcRecord qcrecord= qcRecordService.getById(Integer.valueOf(pid));
	    mv.addObject("pid",pid);
	    mv.addObject("sn", qcrecord.getProductId());
	    mv.addObject("testType",getTestType(qcrecord.getStationCode()));
	    return mv;
		//return "qc/qcRecordItemList";
	}
	public String getTestType(String stationCode) {
		if(stationCode.equalsIgnoreCase("11")  || stationCode.equalsIgnoreCase("12") || stationCode.equalsIgnoreCase("13") || stationCode.equalsIgnoreCase("14")){
	          return "DQS磨合测试";
    }
	      if(stationCode.equalsIgnoreCase("15") || stationCode.equalsIgnoreCase("65")){
	    	       return "DQS机械特性测试";
	      }
	      if(stationCode.equalsIgnoreCase("111") ){
	          return "DQC断路器磨合测试";
    }
	      if(stationCode.equalsIgnoreCase("35") || stationCode.equalsIgnoreCase("85") || stationCode.equalsIgnoreCase("34") || stationCode.equalsIgnoreCase("84")){
 	       return "DQC机械特性测试";
      }
	      if(stationCode.equalsIgnoreCase("41") || stationCode.equalsIgnoreCase("42")){
	    	     return "氦检";
	      }
	      if(stationCode.equalsIgnoreCase("40") || stationCode.equalsIgnoreCase("90")){
	    	     return "耐压测试";
	      }
	      return "";
	}

	@RequestMapping(value = "/ajaxUpdateQcRecordItem.ef")
	@ResponseBody
	public String ajaxUpdateQcRecordItem(HttpServletRequest request) {
		System.out.println("QcRecordItem Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			QcRecordItem qcRecordItem = (QcRecordItem) (qcRecordItemService
					.getById(id));

			qcRecordItem.setCode(code);
			qcRecordItem.setNameCn(nameCn);
			qcRecordItem.setNameEn(nameEn);
			

			qcRecordItem.increaseVersion();
			qcRecordItem.setUpdateDatetime(new Date());
			qcRecordItemService.updateQcRecordItem(qcRecordItem);
			logger.debug("updateqcRecordItem nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qcRecordItem.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			QcRecordItem qcRecordItem = new QcRecordItem();
			qcRecordItem.setCode(code);
			qcRecordItem.setNameCn(nameCn);
			qcRecordItem.setNameEn(nameEn);
			qcRecordItem.setVersion(1);
			qcRecordItem.setUpdateDatetime(new Date());
			qcRecordItem.setCreateDatetime(new Date());
			qcRecordItemService.addQcRecordItem(qcRecordItem);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteQcRecordItemes.ef")
	@ResponseBody
	public String ajaxDeleteQcRecordItemes(HttpServletRequest request) {
		System.out
				.println("QcRecordItem controller :ajaxDelete QcRecordItemes.ef ");
		String qcRecordItemIdStr = request.getParameter("qcRecordItemId");
		String[] qcRecordItemIdStrs = StringUtils.split(qcRecordItemIdStr, ",");
		for (int i = 0; i < qcRecordItemIdStrs.length; i++) {
			System.out
					.println("qcRecordItem controller :start delete rows  data qcRecordItem:"
							+ qcRecordItemIdStrs[i]);
			int qcRecordItemId = Integer.valueOf(qcRecordItemIdStrs[i])
					.intValue();
			//qcRecordItemService.deleteQcRecordItem(qcRecordItemId);
			
			
			Result result=qcRecordItemService.deleteQcRecordItem(qcRecordItemId);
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

	@RequestMapping(value = "/exportQcRecordItemListToExcel.ef")
	public ModelAndView exportQcRecordItemListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQcRecordItemListToExcel  rowsPerPageStr:"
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

		List retList = qcRecordItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QcRecordItemListExcelView view = new QcRecordItemListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qcRecordItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcRecordItemListToPDF.ef")
	public ModelAndView exportQcRecordItemListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQcRecordItemListToPDF   rowsPerPageStr:"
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

		List retList = qcRecordItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QcRecordItemListItext5PDFView view = new QcRecordItemListItext5PDFView(rectangle.rotate());
		
		QcRecordItemListItext5PDFView view = new QcRecordItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcRecordItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcRecordItemCurrentListToExcel.ef")
	public ModelAndView exportQcRecordItemCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportqcRecordItem current page  rowsPerPageStr:"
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

		PaginationSupport page = qcRecordItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qcRecordItemList", page.getItems());
		md.setView(new QcRecordItemListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQcRecordItemCurrentListToPDF.ef")
	public ModelAndView exportQcRecordItemCurrentListToPDF(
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
				.println(" exportqcRecordItemCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = qcRecordItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QcRecordItemListItext5PDFView view = new QcRecordItemListItext5PDFView(rectangle.rotate());
		
		QcRecordItemListItext5PDFView view = new QcRecordItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcRecordItemList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQcRecordItemList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQcRecordItemList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQcRecordItemList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("QcRecordItem Controller ajaxUploadQcRecordItemList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQcRecordItemListByFile(files[i]);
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
	
	
	public int uploadQcRecordItemListByFile(MultipartFile file) {
		logger.info("uploadqcRecordItemListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QcRecordItemController ajaxUpload QcRecordItem List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				////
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
					logger.debug("uploadqcRecordItemListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						QcRecordItem qcRecordItem = new QcRecordItem();
						qcRecordItem.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qcRecordItem.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qcRecordItem.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qcRecordItem.setEmail(getCellFormatValue(row.getCell(3)));
						qcRecordItem.setUpdateDatetime(new Date());
						qcRecordItem.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qcRecordItem.getCode())
								&& ! StringUtils.isBlank(qcRecordItem.getNameCn())
								&& ! StringUtils.isBlank(qcRecordItem.getNameEn())) {

							System.out.println("qcRecordItem:" + qcRecordItem.toString());
							qcRecordItemService.addQcRecordItem(qcRecordItem);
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

	
    
   @RequestMapping(value = "/qcRecordItemEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQcRecordItem(HttpServletRequest request) {
		System.out.println("QcRecordItem controller :qcRecordItemEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/qcRecordItemEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QcRecordItem qcRecordItem = new QcRecordItem();
			mv.addObject("qcRecordItem",qcRecordItem);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QcRecordItem qcRecordItem = qcRecordItemService.getById(id);
		  mv.addObject("qcRecordItem",qcRecordItem);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/qcRecordItemCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditQcRecordItemCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qc/qcRecordItemEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		QcRecordItem qcRecordItem = qcRecordItemService.getById(id);
		qcRecordItem.setId(0);
		mv.addObject("qcRecordItem",qcRecordItem);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveQcRecordItemDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQcRecordItemDetail(@Valid   QcRecordItem qcRecordItem,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update QcRecordItem  to update :="+qcRecordItem.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qcRecordItem."+fieldError.getField()+"."+fieldError.getCode();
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
    	     qcRecordItem.setUpdateBy(user.getUserCode());
    	     Result validateResult=qcRecordItemService.validateUpdate(qcRecordItem);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qcRecordItem.getId()<=0){
             
        	  qcRecordItem.setCreateBy(user.getUserCode());
        	  
              Result result=qcRecordItemService.addQcRecordItem(qcRecordItem);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			QcRecordItem qcRecordItemEdit= (QcRecordItem)( qcRecordItemService.getById(qcRecordItem.getId()));
			String createByOrginal= qcRecordItemEdit.getCreateBy();
			Date   creteDatetimeOrginal= qcRecordItemEdit.getCreateDatetime();
			if(qcRecordItemEdit.getVersion()!=qcRecordItem.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qcRecordItemEdit.setId(qcRecordItem.getId());
       	          qcRecordItemEdit.setCode(qcRecordItem.getCode());
       	          qcRecordItemEdit.setNameEn(qcRecordItem.getNameEn());
       	          qcRecordItemEdit.setNameCn(qcRecordItem.getNameCn());
       	          qcRecordItemEdit.setVersion(qcRecordItem.getVersion());
       	          qcRecordItemEdit.setCreateDatetime(qcRecordItem.getCreateDatetime());
       	          qcRecordItemEdit.setUpdateDatetime(qcRecordItem.getUpdateDatetime());
       	          qcRecordItemEdit.setCreateBy(qcRecordItem.getCreateBy());
       	          qcRecordItemEdit.setUpdateBy(qcRecordItem.getUpdateBy());
       	          qcRecordItemEdit.setRecordId(qcRecordItem.getRecordId());
       	          qcRecordItemEdit.setRecordName(qcRecordItem.getRecordName());
       	          qcRecordItemEdit.setRecordValue(qcRecordItem.getRecordValue());
			
			//qcRecordItemEdit.setCode(qcRecordItem.getCode());
			//qcRecordItemEdit.setNameCn(qcRecordItem.getNameCn());
			//qcRecordItemEdit.setNameEn(qcRecordItem.getNameEn());
			
			qcRecordItemEdit.increaseVersion();
			qcRecordItemEdit.setUpdateDatetime(new Date());
			qcRecordItemEdit.setUpdateBy(user.getUserCode());
			
			qcRecordItemEdit.setCreateBy(createByOrginal);
			qcRecordItemEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qcRecordItemService.updateQcRecordItem( qcRecordItemEdit);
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
