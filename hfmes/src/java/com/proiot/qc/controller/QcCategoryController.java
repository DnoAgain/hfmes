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
import com.proiot.qc.domain.QcCategory;
import com.proiot.qc.domain.QcItem;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qc.service.QcCategoryService;
import com.proiot.qc.service.impl.QcCategoryServiceImpl;
import com.proiot.qc.service.impl.QcItemServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qc.view.QcCategoryListExcelView;
import com.proiot.qc.view.QcCategoryListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class QcCategoryController extends BaseController {
	@Autowired
	private QcCategoryServiceImpl qcCategoryService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("QcCategoryController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QcCategoryController will destory");
	}

	@RequestMapping(value = "/qcCategoryList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/qcCategoryList");
	    List list=basDictDataService.getDataListByTypeCode("AIR_CATEGORY");
	    mv.addObject("products",list);
	    return mv;
		//return "qc/qcCategoryList";
	}

	@RequestMapping(value = "/ajaxSearchQcCategoryList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQcCategoryList(
			HttpServletRequest request) {
		logger.info("QcCategory Controller ajaxSearch QcCategory List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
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

		PaginationSupport page = qcCategoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	
	@RequestMapping(value = "/ajaxSearchQcCategoryList1.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQcCategoryList1(
			HttpServletRequest request) {
		logger.info("QcCategory Controller ajaxSearch QcCategory List1----");

		String product = request.getParameter("product");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		if(StringUtils.isBlank(orderProperty)) {
			  orderProperty="seqIndex";
			  orderAsc="ASC";
		}
		
		int startIndex = 0;
		int rowsPerPage = 100;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = qcCategoryService.findLikeCombindToPage(
				code, product,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	@RequestMapping(value = "/ajaxUpdateQcCategory.ef")
	@ResponseBody
	public String ajaxUpdateQcCategory(HttpServletRequest request) {
		logger.debug("QcCategory Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			QcCategory qcCategory = (QcCategory) (qcCategoryService
					.getById(id));

			qcCategory.setCode(code);
			qcCategory.setNameCn(nameCn);
			qcCategory.setNameEn(nameEn);
			

			qcCategory.increaseVersion();
			qcCategory.setUpdateDatetime(new Date());
			qcCategoryService.updateQcCategory(qcCategory);
			logger.debug("updateqcCategory nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qcCategory.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			QcCategory qcCategory = new QcCategory();
			qcCategory.setCode(code);
			qcCategory.setNameCn(nameCn);
			qcCategory.setNameEn(nameEn);
			qcCategory.setVersion(1);
			qcCategory.setUpdateDatetime(new Date());
			qcCategory.setCreateDatetime(new Date());
			qcCategoryService.addQcCategory(qcCategory);

		}

		String successStr = "0";
		return successStr;

	}
	@Autowired
	QcItemServiceImpl qcItemService;
	
	@RequestMapping(value = "/ajaxCopyCategory.ef")
	@ResponseBody
	public String ajaxCopyCategory(HttpServletRequest request) {
		logger.debug("QcCategory Controller : ajaxCopyCategory.ef");
		String fromProduct = request.getParameter("fromProduct");
		String toProduct = request.getParameter("toProduct");
         List<QcCategory> list= qcCategoryService.findAllData(fromProduct+"-", null, null, "seqIndex", "ASC");
         for(QcCategory category:list) {
        	     int  fromCategoryId=category.getId();
        	    category.setId(0);
        	    category.setCreateDatetime(new Date());
        	    category.setUpdateDatetime(new Date());
        	    category.setCode(toProduct+"-"+category.getSeqIndex());
        	    qcCategoryService.addQcCategory(category);
        	   
        	    List<QcItem> itemList=qcItemService.findAllData(fromCategoryId,"seqIndex", "ASC");
        	    for(QcItem  item:itemList) {
        	    	      item.setId(0);
        	    	      item.setCategoryId(category.getId());
        	    	      item.setCreateDatetime(new Date());
        	    	      item.setUpdateDatetime(new Date());
        	    	      qcItemService.addQcItem(item);
        	    }
         }
         
         
		

         Result result = new Result();
 		result.setResultCode(Result.Success);
 		result.setMessage(getLocalMessage(Result.Success));
 		return com.alibaba.fastjson.JSON.toJSONString(result);

	}


	@RequestMapping(value = "/ajaxDeleteQcCategoryes.ef")
	@ResponseBody
	public String ajaxDeleteQcCategoryes(HttpServletRequest request) {
		System.out
				.println("QcCategory controller :ajaxDelete QcCategoryes.ef ");
		String qcCategoryIdStr = request.getParameter("qcCategoryId");
		String[] qcCategoryIdStrs = StringUtils.split(qcCategoryIdStr, ",");
		for (int i = 0; i < qcCategoryIdStrs.length; i++) {
			System.out
					.println("qcCategory controller :start delete rows  data qcCategory:"
							+ qcCategoryIdStrs[i]);
			int qcCategoryId = Integer.valueOf(qcCategoryIdStrs[i])
					.intValue();
			//qcCategoryService.deleteQcCategory(qcCategoryId);
			
			
			Result result=qcCategoryService.deleteQcCategory(qcCategoryId);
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

	@RequestMapping(value = "/exportQcCategoryListToExcel.ef")
	public ModelAndView exportQcCategoryListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		logger.debug(" exportQcCategoryListToExcel  rowsPerPageStr:"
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

		List retList = qcCategoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QcCategoryListExcelView view = new QcCategoryListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qcCategoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcCategoryListToPDF.ef")
	public ModelAndView exportQcCategoryListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		logger.debug(" exportQcCategoryListToPDF   rowsPerPageStr:"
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

		List retList = qcCategoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QcCategoryListItext5PDFView view = new QcCategoryListItext5PDFView(rectangle.rotate());
		
		QcCategoryListItext5PDFView view = new QcCategoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcCategoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcCategoryCurrentListToExcel.ef")
	public ModelAndView exportQcCategoryCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		logger.debug(" exportqcCategory current page  rowsPerPageStr:"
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

		PaginationSupport page = qcCategoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		List retList = page.getItems();
		logger.debug("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qcCategoryList", page.getItems());
		md.setView(new QcCategoryListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQcCategoryCurrentListToPDF.ef")
	public ModelAndView exportQcCategoryCurrentListToPDF(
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
        logger.debug("request from os:"+osname);
		/*
		 * request header:user-agent,Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/39.0.2171.95 Safari/537.36

           request header:user-agent,Mozilla/5.0 (iPad; U; CPU OS 4_3_5 like Mac OS X; zh-cn) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8L1 Safari/6533.18.5
		 */
		/*while(names.hasMoreElements()){
			String ename= (String)(names.nextElement());
			logger.debug("request header:"+ename+","+request.getHeader(ename));
		}*/
		
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out
				.println(" exportqcCategoryCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = qcCategoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		List retList = page.getItems();
		logger.debug("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QcCategoryListItext5PDFView view = new QcCategoryListItext5PDFView(rectangle.rotate());
		
		QcCategoryListItext5PDFView view = new QcCategoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcCategoryList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQcCategoryList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQcCategoryList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQcCategoryList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("QcCategory Controller ajaxUploadQcCategoryList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQcCategoryListByFile(files[i]);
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
	
	
	public int uploadQcCategoryListByFile(MultipartFile file) {
		logger.info("uploadqcCategoryListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QcCategoryController ajaxUpload QcCategory List.ef- is not empty ,file name:"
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
					logger.debug("uploadqcCategoryListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						QcCategory qcCategory = new QcCategory();
						qcCategory.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qcCategory.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qcCategory.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qcCategory.setEmail(getCellFormatValue(row.getCell(3)));
						qcCategory.setUpdateDatetime(new Date());
						qcCategory.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qcCategory.getCode())
								&& ! StringUtils.isBlank(qcCategory.getNameCn())
								&& ! StringUtils.isBlank(qcCategory.getNameEn())) {

							logger.debug("qcCategory:" + qcCategory.toString());
							qcCategoryService.addQcCategory(qcCategory);
						}
					}
				}
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			Class exceptionClass=e.getClass();
			logger.debug("upload exception class:"+exceptionClass.getSimpleName());
			return SystemErrorCode.UPLOAD_FILETYPE_FAILED;
		}

		return SystemErrorCode.OK;

	}
	public String trimCode(String source){
		String des[]= StringUtils.split(source,".");
		return des[0];
	}

	
    
   @RequestMapping(value = "/qcCategoryEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQcCategory(HttpServletRequest request) {
		logger.debug("QcCategory controller :qcCategoryEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/qcCategoryEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QcCategory qcCategory = new QcCategory();
			mv.addObject("qcCategory",qcCategory);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QcCategory qcCategory = qcCategoryService.getById(id);
		  mv.addObject("qcCategory",qcCategory);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveQcCategoryDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQcCategoryDetail(@Valid   QcCategory qcCategory,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update QcCategory  to update :="+qcCategory.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qcCategory."+fieldError.getField()+"."+fieldError.getCode();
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
    	     qcCategory.setUpdateBy(user.getUserCode());
    	     Result validateResult=qcCategoryService.validateUpdate(qcCategory);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qcCategory.getId()<=0){
             
        	  qcCategory.setCreateBy(user.getUserCode());
        	  
              Result result=qcCategoryService.addQcCategory(qcCategory);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			QcCategory qcCategoryEdit= (QcCategory)( qcCategoryService.getById(qcCategory.getId()));
			String createByOrginal= qcCategoryEdit.getCreateBy();
			Date   creteDatetimeOrginal= qcCategoryEdit.getCreateDatetime();
			if(qcCategoryEdit.getVersion()!=qcCategory.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qcCategoryEdit.setId(qcCategory.getId());
       	          qcCategoryEdit.setCode(qcCategory.getCode());
       	          qcCategoryEdit.setSeqIndex(qcCategory.getSeqIndex());
       	          qcCategoryEdit.setNameCn(qcCategory.getNameCn());
       	          qcCategoryEdit.setNameEn(qcCategory.getNameEn());
       	          qcCategoryEdit.setCreateBy(qcCategory.getCreateBy());
       	          qcCategoryEdit.setUpdateBy(qcCategory.getUpdateBy());
       	          qcCategoryEdit.setCreateDatetime(qcCategory.getCreateDatetime());
       	          qcCategoryEdit.setUpdateDatetime(qcCategory.getUpdateDatetime());
       	          qcCategoryEdit.setVersion(qcCategory.getVersion());
       	          qcCategoryEdit.setActive(qcCategory.getActive());
       	          qcCategoryEdit.setManualInput(qcCategory.getManualInput());
			
			//qcCategoryEdit.setCode(qcCategory.getCode());
			//qcCategoryEdit.setNameCn(qcCategory.getNameCn());
			//qcCategoryEdit.setNameEn(qcCategory.getNameEn());
			
			qcCategoryEdit.increaseVersion();
			qcCategoryEdit.setUpdateDatetime(new Date());
			qcCategoryEdit.setUpdateBy(user.getUserCode());
			
			qcCategoryEdit.setCreateBy(createByOrginal);
			qcCategoryEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qcCategoryService.updateQcCategory( qcCategoryEdit);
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
