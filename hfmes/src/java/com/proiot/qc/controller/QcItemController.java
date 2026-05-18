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
import com.proiot.product.domain.ProductPlan;
import com.proiot.qc.service.QcCategoryService;
import com.proiot.qc.service.QcItemService;
import com.proiot.qc.service.impl.QcCategoryServiceImpl;
import com.proiot.qc.service.impl.QcItemServiceImpl;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qc.view.QcItemListExcelView;
import com.proiot.qc.view.QcItemListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class QcItemController extends BaseController {
	@Autowired
	private QcItemServiceImpl qcItemService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
    @Autowired
    private QcCategoryServiceImpl qcCategoryService;
	@PostConstruct
	public void register() {
		logger.debug("QcItemController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QcItemController will destory");
	}

	@RequestMapping(value = "/qcItemList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/qcItemList");
	    List<QcCategory> categoryList=qcCategoryService.getList();
		mv.addObject("categoryListFind",categoryList);
		List list=basDictDataService.getDataListByTypeCode("AIR_CATEGORY");
	    mv.addObject("products",list);
	    return mv;
		//return "qc/qcItemList";
	}

	@RequestMapping(value = "/ajaxSearchQcItemList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQcItemList(
			HttpServletRequest request) {
		logger.info("QcItem Controller ajaxSearch QcItem List----");

		
		String categoryId= request.getParameter("categoryId");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 50;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}
        if(StringUtils.isBlank(orderProperty)) {
        	   orderProperty="code";
        	   orderAsc="ASC";
        }
		PaginationSupport page = qcItemService.findLikeCombindToPage(
				code, nameCn, categoryId,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	@RequestMapping(value = "/searchQcItemListCategory.ef")
	@ResponseBody
	public PaginationSupport searchQcItemListCategory(
			HttpServletRequest request) {
		logger.info("QcItem Controller searchQcItemListCategory.ef List----");

		
		String categoryId= request.getParameter("categoryId");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 200;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}
       
        	   orderProperty="seqIndex";
        	   orderAsc="ASC";
        
		PaginationSupport page = qcItemService.findLikeCombindToPage(
				categoryId,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateQcItem.ef")
	@ResponseBody
	public String ajaxUpdateQcItem(HttpServletRequest request) {
		logger.debug("QcItem Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			QcItem qcItem = (QcItem) (qcItemService
					.getById(id));

			qcItem.setCode(code);
			qcItem.setNameCn(nameCn);
			qcItem.setNameEn(nameEn);
			

			qcItem.increaseVersion();
			qcItem.setUpdateDatetime(new Date());
			qcItemService.updateQcItem(qcItem);
			logger.debug("updateqcItem nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qcItem.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			QcItem qcItem = new QcItem();
			qcItem.setCode(code);
			qcItem.setNameCn(nameCn);
			qcItem.setNameEn(nameEn);
			qcItem.setVersion(1);
			qcItem.setUpdateDatetime(new Date());
			qcItem.setCreateDatetime(new Date());
			qcItemService.addQcItem(qcItem);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteQcItemes.ef")
	@ResponseBody
	public String ajaxDeleteQcItemes(HttpServletRequest request) {
		System.out
				.println("QcItem controller :ajaxDelete QcItemes.ef ");
		String qcItemIdStr = request.getParameter("qcItemId");
		String[] qcItemIdStrs = StringUtils.split(qcItemIdStr, ",");
		for (int i = 0; i < qcItemIdStrs.length; i++) {
			System.out
					.println("qcItem controller :start delete rows  data qcItem:"
							+ qcItemIdStrs[i]);
			int qcItemId = Integer.valueOf(qcItemIdStrs[i])
					.intValue();
			//qcItemService.deleteQcItem(qcItemId);
			
			
			Result result=qcItemService.deleteQcItem(qcItemId);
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

	@RequestMapping(value = "/exportQcItemListToExcel.ef")
	public ModelAndView exportQcItemListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		logger.debug(" exportQcItemListToExcel  rowsPerPageStr:"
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

		List retList = qcItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QcItemListExcelView view = new QcItemListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qcItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcItemListToPDF.ef")
	public ModelAndView exportQcItemListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		logger.debug(" exportQcItemListToPDF   rowsPerPageStr:"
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

		List retList = qcItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QcItemListItext5PDFView view = new QcItemListItext5PDFView(rectangle.rotate());
		
		QcItemListItext5PDFView view = new QcItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcItemCurrentListToExcel.ef")
	public ModelAndView exportQcItemCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		logger.debug(" exportqcItem current page  rowsPerPageStr:"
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

		PaginationSupport page = qcItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		List retList = page.getItems();
		logger.debug("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qcItemList", page.getItems());
		md.setView(new QcItemListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQcItemCurrentListToPDF.ef")
	public ModelAndView exportQcItemCurrentListToPDF(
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
				.println(" exportqcItemCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = qcItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		List retList = page.getItems();
		logger.debug("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QcItemListItext5PDFView view = new QcItemListItext5PDFView(rectangle.rotate());
		
		QcItemListItext5PDFView view = new QcItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcItemList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQcItemList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQcItemList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQcItemList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("QcItem Controller ajaxUploadQcItemList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQcItemListByFile(files[i]);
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
	
	
	public int uploadQcItemListByFile(MultipartFile file) {
		logger.info("uploadqcItemListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QcItemController ajaxUpload QcItem List.ef- is not empty ,file name:"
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
					logger.debug("uploadqcItemListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						QcItem qcItem = new QcItem();
						qcItem.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qcItem.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qcItem.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qcItem.setEmail(getCellFormatValue(row.getCell(3)));
						qcItem.setUpdateDatetime(new Date());
						qcItem.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qcItem.getCode())
								&& ! StringUtils.isBlank(qcItem.getNameCn())
								&& ! StringUtils.isBlank(qcItem.getNameEn())) {

							logger.debug("qcItem:" + qcItem.toString());
							qcItemService.addQcItem(qcItem);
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

	
	
	
	@RequestMapping(value = "/qcItemEdit.ef")
	   @ResponseBody 
	   public ModelAndView   qcItemCopy(HttpServletRequest request) {
		    
		ModelAndView mv = new ModelAndView("/qc/qcItemEdit");
		List<QcCategory> categoryList=qcCategoryService.getList();
		mv.addObject("categoryList",categoryList);
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QcItem qcItem = new QcItem();
			mv.addObject("qcItem",qcItem);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QcItem qcItem = qcItemService.getById(id);
		  mv.addObject("qcItem",qcItem);
		}
			return mv;
	   }
	
	@RequestMapping(value = "/qcItemCategoryEdit.ef")
	   @ResponseBody 
	   public ModelAndView   qcItemCategoryEdit(HttpServletRequest request) {
		    
		ModelAndView mv = new ModelAndView("/qc/qcItemCategoryEdit");
		String categoryId= request.getParameter("categoryId");
		
		String idStr=  request.getParameter("id"); 
		
	
		
		
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QcItem qcItem = new QcItem();
			mv.addObject("qcItem",qcItem);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QcItem qcItem = qcItemService.getById(id);
		  mv.addObject("qcItem",qcItem);
		  categoryId= ""+qcItem.getCategoryId();
		}
		QcCategory category=qcCategoryService.getById(Integer.valueOf(categoryId));
		mv.addObject("category",category);
		
			return mv;
	   }
   @RequestMapping(value = "/qcItemCopy.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQcItem(HttpServletRequest request) {
		logger.debug("QcItem controller :qcItemEdit.ef ");
		
		
		ModelAndView mv = new ModelAndView("/qc/qcItemEdit");
		List<QcCategory> categoryList=qcCategoryService.getList();
		mv.addObject("categoryList",categoryList);
		String idStr=  request.getParameter("id"); 
		
		
		  int id = Integer.valueOf( idStr).intValue();
		  QcItem qcItem = qcItemService.getById(id);
		  qcItem.setId(0);
		  mv.addObject("qcItem",qcItem);
		
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveQcItemDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQcItemDetail(@Valid   QcItem qcItem,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update QcItem  to update :="+qcItem.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qcItem."+fieldError.getField()+"."+fieldError.getCode();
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
    	     qcItem.setUpdateBy(user.getUserCode());
    	     Result validateResult=qcItemService.validateUpdate(qcItem);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qcItem.getId()<=0){
             
        	  qcItem.setCreateBy(user.getUserCode());
        	  
              Result result=qcItemService.addQcItem(qcItem);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			QcItem qcItemEdit= (QcItem)( qcItemService.getById(qcItem.getId()));
			String createByOrginal= qcItemEdit.getCreateBy();
			Date   creteDatetimeOrginal= qcItemEdit.getCreateDatetime();
			if(qcItemEdit.getVersion()!=qcItem.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qcItemEdit.setId(qcItem.getId());
       	          qcItemEdit.setCode(qcItem.getCode());
       	          qcItemEdit.setNameCn(qcItem.getNameCn());
       	          qcItemEdit.setNameEn(qcItem.getNameEn());
       	          qcItemEdit.setCreateBy(qcItem.getCreateBy());
       	          qcItemEdit.setUpdateBy(qcItem.getUpdateBy());
       	          qcItemEdit.setCreateDatetime(qcItem.getCreateDatetime());
       	          qcItemEdit.setUpdateDatetime(qcItem.getUpdateDatetime());
       	          qcItemEdit.setVersion(qcItem.getVersion());
       	          qcItemEdit.setCategoryId(qcItem.getCategoryId());
       	          qcItemEdit.setActive(qcItem.getActive());
       	          qcItemEdit.setSeqIndex(qcItem.getSeqIndex());
       	          qcItemEdit.setStandard(qcItem.getStandard());
			
			//qcItemEdit.setCode(qcItem.getCode());
			//qcItemEdit.setNameCn(qcItem.getNameCn());
			//qcItemEdit.setNameEn(qcItem.getNameEn());
			
			qcItemEdit.increaseVersion();
			qcItemEdit.setUpdateDatetime(new Date());
			qcItemEdit.setUpdateBy(user.getUserCode());
			
			qcItemEdit.setCreateBy(createByOrginal);
			qcItemEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qcItemService.updateQcItem( qcItemEdit);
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
