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
import com.proiot.qc.domain.QcMesItem;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qc.service.QcMesItemService;
import com.proiot.qc.service.impl.QcMesItemServiceImpl;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.qc.view.QcMesItemListExcelView;
import com.proiot.qc.view.QcMesItemListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class QcMesItemController extends BaseController {
	@Autowired
	private QcMesItemServiceImpl qcMesItemService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("QcMesItemController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QcMesItemController will destory");
	}

	@RequestMapping(value = "/qcMesItemList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/qcMesItemList");
	    return mv;
		//return "qc/qcMesItemList";
	}
	
	
	@RequestMapping(value = "/getQcMesItemPage.ef")
	@ResponseBody
	public PaginationSupport getQcMesItemPage(
			HttpServletRequest request) {
		logger.info("QcMesItem Controller ajaxSearch QcMesItem List----");
      
		String sn = request.getParameter("serialCode");
		String processCode = request.getParameter("processCode");
		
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
		
        if(!StringUtils.isBlank(orderProperty)) {
           	orderProperty="code";
        }
		PaginationSupport page = qcMesItemService.getQcMesItemPage(
				sn,processCode,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	@Autowired
	ProductlineWorkstationServiceImpl productlineWorkstationService;
	
	@RequestMapping(value = "/getQcMesItemsList.ef")
	@ResponseBody
	public String getQcMesItemList(
			HttpServletRequest request) {
		
		String sn = request.getParameter("sn");
		String wkaddr=request.getParameter("wkMacaddr");
		if(StringUtils.isBlank(sn) || StringUtils.isBlank("wkaddr")) {
			return "[{}]";
		}
		ProductlineWorkstation wk=productlineWorkstationService.getbyMacAddr(Integer.valueOf(wkaddr));
		String processCode = wk.getProductlineseqCode();
		System.out.println("QcMesItem Controller agetQcMesItemList---"+sn+","+processCode);
	      
		
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		
		
		
       
        orderProperty="sortCode";
        orderAsc="ASC";
		List list = qcMesItemService.getQcMesItemList(
				sn,processCode,
				orderProperty, orderAsc);
		//Result result= new Result(Result.Success);
		//result.setSimpleObject(result);
		
		//return com.alibaba.fastjson.JSON.toJSONString(result);
		System.out.println("ret qcitem list="+list.size());
		return com.alibaba.fastjson.JSON.toJSONString(list);

	}

	
	@RequestMapping(value = "/ajaxSearchQcMesItemList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQcMesItemList(
			HttpServletRequest request) {
		logger.info("QcMesItem Controller ajaxSearch QcMesItem List----");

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

		PaginationSupport page = qcMesItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateQcMesItem.ef")
	@ResponseBody
	public String ajaxUpdateQcMesItem(HttpServletRequest request) {
		System.out.println("QcMesItem Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			QcMesItem qcMesItem = (QcMesItem) (qcMesItemService
					.getById(id));

			qcMesItem.setCode(code);
			qcMesItem.setNameCn(nameCn);
			qcMesItem.setNameEn(nameEn);
			

			qcMesItem.increaseVersion();
			qcMesItem.setUpdateDatetime(new Date());
			qcMesItemService.updateQcMesItem(qcMesItem);
			logger.debug("updateqcMesItem nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qcMesItem.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			QcMesItem qcMesItem = new QcMesItem();
			qcMesItem.setCode(code);
			qcMesItem.setNameCn(nameCn);
			qcMesItem.setNameEn(nameEn);
			qcMesItem.setVersion(1);
			qcMesItem.setUpdateDatetime(new Date());
			qcMesItem.setCreateDatetime(new Date());
			qcMesItemService.addQcMesItem(qcMesItem);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteQcMesItemes.ef")
	@ResponseBody
	public String ajaxDeleteQcMesItemes(HttpServletRequest request) {
		System.out
				.println("QcMesItem controller :ajaxDelete QcMesItemes.ef ");
		String qcMesItemIdStr = request.getParameter("qcMesItemId");
		String[] qcMesItemIdStrs = StringUtils.split(qcMesItemIdStr, ",");
		for (int i = 0; i < qcMesItemIdStrs.length; i++) {
			System.out
					.println("qcMesItem controller :start delete rows  data qcMesItem:"
							+ qcMesItemIdStrs[i]);
			int qcMesItemId = Integer.valueOf(qcMesItemIdStrs[i])
					.intValue();
			//qcMesItemService.deleteQcMesItem(qcMesItemId);
			
			
			Result result=qcMesItemService.deleteQcMesItem(qcMesItemId);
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

	@RequestMapping(value = "/exportQcMesItemListToExcel.ef")
	public ModelAndView exportQcMesItemListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQcMesItemListToExcel  rowsPerPageStr:"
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

		List retList = qcMesItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QcMesItemListExcelView view = new QcMesItemListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qcMesItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcMesItemListToPDF.ef")
	public ModelAndView exportQcMesItemListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQcMesItemListToPDF   rowsPerPageStr:"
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

		List retList = qcMesItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QcMesItemListItext5PDFView view = new QcMesItemListItext5PDFView(rectangle.rotate());
		
		QcMesItemListItext5PDFView view = new QcMesItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcMesItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcMesItemCurrentListToExcel.ef")
	public ModelAndView exportQcMesItemCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportqcMesItem current page  rowsPerPageStr:"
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

		PaginationSupport page = qcMesItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qcMesItemList", page.getItems());
		md.setView(new QcMesItemListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQcMesItemCurrentListToPDF.ef")
	public ModelAndView exportQcMesItemCurrentListToPDF(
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
				.println(" exportqcMesItemCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = qcMesItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QcMesItemListItext5PDFView view = new QcMesItemListItext5PDFView(rectangle.rotate());
		
		QcMesItemListItext5PDFView view = new QcMesItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcMesItemList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQcMesItemList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQcMesItemList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQcMesItemList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("QcMesItem Controller ajaxUploadQcMesItemList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQcMesItemListByFile(files[i]);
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
	
	
	public int uploadQcMesItemListByFile(MultipartFile file) {
		logger.info("uploadqcMesItemListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QcMesItemController ajaxUpload QcMesItem List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				//
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadqcMesItemListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						QcMesItem qcMesItem = new QcMesItem();
						qcMesItem.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qcMesItem.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qcMesItem.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qcMesItem.setEmail(getCellFormatValue(row.getCell(3)));
						qcMesItem.setUpdateDatetime(new Date());
						qcMesItem.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qcMesItem.getCode())
								&& ! StringUtils.isBlank(qcMesItem.getNameCn())
								&& ! StringUtils.isBlank(qcMesItem.getNameEn())) {

							System.out.println("qcMesItem:" + qcMesItem.toString());
							qcMesItemService.addQcMesItem(qcMesItem);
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

	
    
   @RequestMapping(value = "/qcMesItemEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQcMesItem(HttpServletRequest request) {
		System.out.println("QcMesItem controller :qcMesItemEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/qcMesItemEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QcMesItem qcMesItem = new QcMesItem();
			mv.addObject("qcMesItem",qcMesItem);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QcMesItem qcMesItem = qcMesItemService.getById(id);
		  mv.addObject("qcMesItem",qcMesItem);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/qcMesItemCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditQcMesItemCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qc/qcMesItemEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		QcMesItem qcMesItem = qcMesItemService.getById(id);
		qcMesItem.setId(0);
		mv.addObject("qcMesItem",qcMesItem);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveQcMesItemDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQcMesItemDetail(@Valid   QcMesItem qcMesItem,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update QcMesItem  to update :="+qcMesItem.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qcMesItem."+fieldError.getField()+"."+fieldError.getCode();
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
    	     qcMesItem.setUpdateBy(user.getUserCode());
    	     Result validateResult=qcMesItemService.validateUpdate(qcMesItem);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qcMesItem.getId()<=0){
             
        	  qcMesItem.setCreateBy(user.getUserCode());
        	  
              Result result=qcMesItemService.addQcMesItem(qcMesItem);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			QcMesItem qcMesItemEdit= (QcMesItem)( qcMesItemService.getById(qcMesItem.getId()));
			String createByOrginal= qcMesItemEdit.getCreateBy();
			Date   creteDatetimeOrginal= qcMesItemEdit.getCreateDatetime();
			if(qcMesItemEdit.getVersion()!=qcMesItem.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qcMesItemEdit.setId(qcMesItem.getId());
       	          qcMesItemEdit.setCode(qcMesItem.getCode());
       	          qcMesItemEdit.setNameCn(qcMesItem.getNameCn());
       	          qcMesItemEdit.setNameEn(qcMesItem.getNameEn());
       	          qcMesItemEdit.setCreateBy(qcMesItem.getCreateBy());
       	          qcMesItemEdit.setUpdateBy(qcMesItem.getUpdateBy());
       	          qcMesItemEdit.setCreateDatetime(qcMesItem.getCreateDatetime());
       	          qcMesItemEdit.setUpdateDatetime(qcMesItem.getUpdateDatetime());
       	          qcMesItemEdit.setVersion(qcMesItem.getVersion());
       	          qcMesItemEdit.setSn(qcMesItem.getSn());
       	          qcMesItemEdit.setItemId(qcMesItem.getItemId());
       	          qcMesItemEdit.setItemName(qcMesItem.getItemName());
       	          qcMesItemEdit.setProcessCode(qcMesItem.getProcessCode());
       	          qcMesItemEdit.setGroupId(qcMesItem.getGroupId());
       	          qcMesItemEdit.setMaxvalue(qcMesItem.getMaxvalue());
       	          qcMesItemEdit.setMinvalue(qcMesItem.getMinvalue());
       	          qcMesItemEdit.setOperaterUserName(qcMesItem.getOperaterUserName());
       	          qcMesItemEdit.setQcMethod(qcMesItem.getQcMethod());
       	          qcMesItemEdit.setGroupName(qcMesItem.getGroupName());
			
			//qcMesItemEdit.setCode(qcMesItem.getCode());
			//qcMesItemEdit.setNameCn(qcMesItem.getNameCn());
			//qcMesItemEdit.setNameEn(qcMesItem.getNameEn());
			
			qcMesItemEdit.increaseVersion();
			qcMesItemEdit.setUpdateDatetime(new Date());
			qcMesItemEdit.setUpdateBy(user.getUserCode());
			
			qcMesItemEdit.setCreateBy(createByOrginal);
			qcMesItemEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qcMesItemService.updateQcMesItem( qcMesItemEdit);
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
