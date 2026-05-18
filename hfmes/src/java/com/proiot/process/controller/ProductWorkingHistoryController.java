package com.proiot.process.controller;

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
import com.proiot.process.domain.ProductWorkingHistory;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.ProductWorkingHistoryService;
import com.proiot.process.service.impl.ProductWorkingHistoryServiceImpl;
import com.proiot.process.view.ProductWorkingHistoryListExcelView;
import com.proiot.process.view.ProductWorkingHistoryListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class ProductWorkingHistoryController extends BaseController {
	@Autowired
	private ProductWorkingHistoryServiceImpl productWorkingHistoryService;

	@PostConstruct
	public void register() {
		logger.debug("ProductWorkingHistoryController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductWorkingHistoryController will destory");
	}

	@RequestMapping(value = "/productWorkingHistoryList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/productWorkingHistoryList");
	    return mv;
		//return "process/productWorkingHistoryList";
	}

	@RequestMapping(value = "/ajaxSearchProductWorkingHistoryList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductWorkingHistoryList(
			HttpServletRequest request) {
		logger.info("ProductWorkingHistory Controller ajaxSearch ProductWorkingHistory List----");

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

		PaginationSupport page = productWorkingHistoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductWorkingHistory.ef")
	@ResponseBody
	public String ajaxUpdateProductWorkingHistory(HttpServletRequest request) {
		System.out.println("ProductWorkingHistory Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductWorkingHistory productWorkingHistory = (ProductWorkingHistory) (productWorkingHistoryService
					.getById(id));

			productWorkingHistory.setCode(code);
			productWorkingHistory.setNameCn(nameCn);
			productWorkingHistory.setNameEn(nameEn);
			

			productWorkingHistory.increaseVersion();
			productWorkingHistory.setUpdateDatetime(new Date());
			productWorkingHistoryService.updateProductWorkingHistory(productWorkingHistory);
			logger.debug("updateproductWorkingHistory nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productWorkingHistory.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductWorkingHistory productWorkingHistory = new ProductWorkingHistory();
			productWorkingHistory.setCode(code);
			productWorkingHistory.setNameCn(nameCn);
			productWorkingHistory.setNameEn(nameEn);
			productWorkingHistory.setVersion(1);
			productWorkingHistory.setUpdateDatetime(new Date());
			productWorkingHistory.setCreateDatetime(new Date());
			productWorkingHistoryService.addProductWorkingHistory(productWorkingHistory);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductWorkingHistoryes.ef")
	@ResponseBody
	public String ajaxDeleteProductWorkingHistoryes(HttpServletRequest request) {
		System.out
				.println("ProductWorkingHistory controller :ajaxDelete ProductWorkingHistoryes.ef ");
		String productWorkingHistoryIdStr = request.getParameter("productWorkingHistoryId");
		String[] productWorkingHistoryIdStrs = StringUtils.split(productWorkingHistoryIdStr, ",");
		for (int i = 0; i < productWorkingHistoryIdStrs.length; i++) {
			System.out
					.println("productWorkingHistory controller :start delete rows  data productWorkingHistory:"
							+ productWorkingHistoryIdStrs[i]);
			int productWorkingHistoryId = Integer.valueOf(productWorkingHistoryIdStrs[i])
					.intValue();
			productWorkingHistoryService.deleteProductWorkingHistory(productWorkingHistoryId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportProductWorkingHistoryListToExcel.ef")
	public ModelAndView exportProductWorkingHistoryListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductWorkingHistoryListToExcel  rowsPerPageStr:"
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

		List retList = productWorkingHistoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductWorkingHistoryListExcelView view = new ProductWorkingHistoryListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingHistoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductWorkingHistoryListToPDF.ef")
	public ModelAndView exportProductWorkingHistoryListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductWorkingHistoryListToPDF   rowsPerPageStr:"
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

		List retList = productWorkingHistoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductWorkingHistoryListItext5PDFView view = new ProductWorkingHistoryListItext5PDFView(rectangle.rotate());
		
		ProductWorkingHistoryListItext5PDFView view = new ProductWorkingHistoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingHistoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductWorkingHistoryCurrentListToExcel.ef")
	public ModelAndView exportProductWorkingHistoryCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductWorkingHistory current page  rowsPerPageStr:"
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

		PaginationSupport page = productWorkingHistoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingHistoryList", page.getItems());
		md.setView(new ProductWorkingHistoryListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductWorkingHistoryCurrentListToPDF.ef")
	public ModelAndView exportProductWorkingHistoryCurrentListToPDF(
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
				.println(" exportproductWorkingHistoryCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productWorkingHistoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductWorkingHistoryListItext5PDFView view = new ProductWorkingHistoryListItext5PDFView(rectangle.rotate());
		
		ProductWorkingHistoryListItext5PDFView view = new ProductWorkingHistoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingHistoryList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductWorkingHistoryList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductWorkingHistoryList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductWorkingHistoryList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductWorkingHistory Controller ajaxUploadProductWorkingHistoryList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductWorkingHistoryListByFile(files[i]);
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
	
	
	public int uploadProductWorkingHistoryListByFile(MultipartFile file) {
		logger.info("uploadproductWorkingHistoryListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductWorkingHistoryController ajaxUpload ProductWorkingHistory List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductWorkingHistoryListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductWorkingHistory productWorkingHistory = new ProductWorkingHistory();
						productWorkingHistory.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productWorkingHistory.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productWorkingHistory.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productWorkingHistory.setEmail(getCellFormatValue(row.getCell(3)));
						productWorkingHistory.setUpdateDatetime(new Date());
						productWorkingHistory.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productWorkingHistory.getCode())
								&& ! StringUtils.isBlank(productWorkingHistory.getNameCn())
								&& ! StringUtils.isBlank(productWorkingHistory.getNameEn())) {

							System.out.println("productWorkingHistory:" + productWorkingHistory.toString());
							productWorkingHistoryService.addProductWorkingHistory(productWorkingHistory);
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

	
    
   @RequestMapping(value = "/productWorkingHistoryEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductWorkingHistory(HttpServletRequest request) {
		System.out.println("ProductWorkingHistory controller :productWorkingHistoryEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/process/productWorkingHistoryEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductWorkingHistory productWorkingHistory = new ProductWorkingHistory();
			mv.addObject("productWorkingHistory",productWorkingHistory);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductWorkingHistory productWorkingHistory = productWorkingHistoryService.getById(id);
		  mv.addObject("productWorkingHistory",productWorkingHistory);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveProductWorkingHistoryDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductWorkingHistoryDetail(@Valid   ProductWorkingHistory productWorkingHistory,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductWorkingHistory  to update :="+productWorkingHistory.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productWorkingHistory."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( productWorkingHistory.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  productWorkingHistory.setCreateBy(user.getUserCode());
        	  productWorkingHistory.setUpdateBy(user.getUserCode());
              Result result=productWorkingHistoryService.addProductWorkingHistory(productWorkingHistory);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductWorkingHistory productWorkingHistoryEdit= (ProductWorkingHistory)( productWorkingHistoryService.getById(productWorkingHistory.getId()));
			if(productWorkingHistoryEdit.getVersion()!=productWorkingHistory.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productWorkingHistoryEdit.setCreateBy(productWorkingHistory.getCreateBy());
       	          productWorkingHistoryEdit.setUpdateBy(productWorkingHistory.getUpdateBy());
       	          productWorkingHistoryEdit.setCreateDatetime(productWorkingHistory.getCreateDatetime());
       	          productWorkingHistoryEdit.setUpdateDatetime(productWorkingHistory.getUpdateDatetime());
       	          productWorkingHistoryEdit.setVersion(productWorkingHistory.getVersion());
       	          productWorkingHistoryEdit.setBreakerPartCode(productWorkingHistory.getBreakerPartCode());
       	          productWorkingHistoryEdit.setCode(productWorkingHistory.getCode());
       	          productWorkingHistoryEdit.setPlanDetailId(productWorkingHistory.getPlanDetailId());
       	          productWorkingHistoryEdit.setBarcode(productWorkingHistory.getBarcode());
       	          productWorkingHistoryEdit.setCompleteQty(productWorkingHistory.getCompleteQty());
       	          productWorkingHistoryEdit.setOperationLocationCode(productWorkingHistory.getOperationLocationCode());
       	          productWorkingHistoryEdit.setId(productWorkingHistory.getId());
			
			//productWorkingHistoryEdit.setCode(productWorkingHistory.getCode());
			//productWorkingHistoryEdit.setNameCn(productWorkingHistory.getNameCn());
			//productWorkingHistoryEdit.setNameEn(productWorkingHistory.getNameEn());
			productWorkingHistoryEdit.increaseVersion();
			productWorkingHistoryEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    productWorkingHistoryEdit.setUpdateBy(user.getUserCode());
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
	        Result result= productWorkingHistoryService.updateProductWorkingHistory( productWorkingHistoryEdit);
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
