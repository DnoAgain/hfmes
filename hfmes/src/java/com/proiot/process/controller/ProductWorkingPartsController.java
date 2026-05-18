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
import com.proiot.process.domain.ProductWorkingParts;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.ProductWorkingPartsService;
import com.proiot.process.service.impl.ProductWorkingPartsServiceImpl;
import com.proiot.process.view.ProductWorkingPartsListExcelView;
import com.proiot.process.view.ProductWorkingPartsListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class ProductWorkingPartsController extends BaseController {
	@Autowired
	private ProductWorkingPartsServiceImpl productWorkingPartsService;

	@PostConstruct
	public void register() {
		logger.debug("ProductWorkingPartsController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductWorkingPartsController will destory");
	}

	@RequestMapping(value = "/productWorkingPartsList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/productWorkingPartsList");
	    return mv;
		//return "process/productWorkingPartsList";
	}
	
	@RequestMapping(value = "/getProductWorkingPartsBycode.ef")
	@ResponseBody
	public ModelAndView getProductWorkingPartsBycode(HttpServletRequest request){
		ModelAndView mv=new ModelAndView("process/productWorkingPartsList");
		String code=request.getParameter("code");
		mv.addObject("code", code);
		System.out.println("clark getProductWorkingPartsBycode code="+code);
		return mv;
	}

	@RequestMapping(value = "/ajaxSearchProductWorkingPartsList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductWorkingPartsList(
			HttpServletRequest request) {
		logger.info("ProductWorkingParts Controller ajaxSearch ProductWorkingParts List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		
		System.out.println("clark ProductWorkingParts Controller ajaxSearch ProductWorkingParts List----"+code);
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

		PaginationSupport page = productWorkingPartsService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductWorkingParts.ef")
	@ResponseBody
	public String ajaxUpdateProductWorkingParts(HttpServletRequest request) {
		System.out.println("ProductWorkingParts Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductWorkingParts productWorkingParts = (ProductWorkingParts) (productWorkingPartsService
					.getById(id));

			productWorkingParts.setCode(code);
			productWorkingParts.setNameCn(nameCn);
			productWorkingParts.setNameEn(nameEn);
			

			productWorkingParts.increaseVersion();
			productWorkingParts.setUpdateDatetime(new Date());
			productWorkingPartsService.updateProductWorkingParts(productWorkingParts);
			logger.debug("updateproductWorkingParts nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productWorkingParts.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductWorkingParts productWorkingParts = new ProductWorkingParts();
			productWorkingParts.setCode(code);
			productWorkingParts.setNameCn(nameCn);
			productWorkingParts.setNameEn(nameEn);
			productWorkingParts.setVersion(1);
			productWorkingParts.setUpdateDatetime(new Date());
			productWorkingParts.setCreateDatetime(new Date());
			productWorkingPartsService.addProductWorkingParts(productWorkingParts);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductWorkingPartses.ef")
	@ResponseBody
	public String ajaxDeleteProductWorkingPartses(HttpServletRequest request) {
		System.out
				.println("ProductWorkingParts controller :ajaxDelete ProductWorkingPartses.ef ");
		String productWorkingPartsIdStr = request.getParameter("productWorkingPartsId");
		String[] productWorkingPartsIdStrs = StringUtils.split(productWorkingPartsIdStr, ",");
		for (int i = 0; i < productWorkingPartsIdStrs.length; i++) {
			System.out
					.println("productWorkingParts controller :start delete rows  data productWorkingParts:"
							+ productWorkingPartsIdStrs[i]);
			int productWorkingPartsId = Integer.valueOf(productWorkingPartsIdStrs[i])
					.intValue();
			productWorkingPartsService.deleteProductWorkingParts(productWorkingPartsId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportProductWorkingPartsListToExcel.ef")
	public ModelAndView exportProductWorkingPartsListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductWorkingPartsListToExcel  rowsPerPageStr:"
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

		List retList = productWorkingPartsService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductWorkingPartsListExcelView view = new ProductWorkingPartsListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingPartsList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductWorkingPartsListToPDF.ef")
	public ModelAndView exportProductWorkingPartsListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductWorkingPartsListToPDF   rowsPerPageStr:"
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

		List retList = productWorkingPartsService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductWorkingPartsListItext5PDFView view = new ProductWorkingPartsListItext5PDFView(rectangle.rotate());
		
		ProductWorkingPartsListItext5PDFView view = new ProductWorkingPartsListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingPartsList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductWorkingPartsCurrentListToExcel.ef")
	public ModelAndView exportProductWorkingPartsCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductWorkingParts current page  rowsPerPageStr:"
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

		PaginationSupport page = productWorkingPartsService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingPartsList", page.getItems());
		md.setView(new ProductWorkingPartsListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductWorkingPartsCurrentListToPDF.ef")
	public ModelAndView exportProductWorkingPartsCurrentListToPDF(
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
				.println(" exportproductWorkingPartsCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productWorkingPartsService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductWorkingPartsListItext5PDFView view = new ProductWorkingPartsListItext5PDFView(rectangle.rotate());
		
		ProductWorkingPartsListItext5PDFView view = new ProductWorkingPartsListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingPartsList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductWorkingPartsList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductWorkingPartsList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductWorkingPartsList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductWorkingParts Controller ajaxUploadProductWorkingPartsList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductWorkingPartsListByFile(files[i]);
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
	
	
	public int uploadProductWorkingPartsListByFile(MultipartFile file) {
		logger.info("uploadproductWorkingPartsListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductWorkingPartsController ajaxUpload ProductWorkingParts List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductWorkingPartsListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductWorkingParts productWorkingParts = new ProductWorkingParts();
						productWorkingParts.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productWorkingParts.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productWorkingParts.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productWorkingParts.setEmail(getCellFormatValue(row.getCell(3)));
						productWorkingParts.setUpdateDatetime(new Date());
						productWorkingParts.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productWorkingParts.getCode())
								&& ! StringUtils.isBlank(productWorkingParts.getNameCn())
								&& ! StringUtils.isBlank(productWorkingParts.getNameEn())) {

							System.out.println("productWorkingParts:" + productWorkingParts.toString());
							productWorkingPartsService.addProductWorkingParts(productWorkingParts);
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

	
    
   @RequestMapping(value = "/productWorkingPartsEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductWorkingParts(HttpServletRequest request) {
		System.out.println("ProductWorkingParts controller :productWorkingPartsEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/process/productWorkingPartsEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductWorkingParts productWorkingParts = new ProductWorkingParts();
			mv.addObject("productWorkingParts",productWorkingParts);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductWorkingParts productWorkingParts = productWorkingPartsService.getById(id);
		  mv.addObject("productWorkingParts",productWorkingParts);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveProductWorkingPartsDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductWorkingPartsDetail(@Valid   ProductWorkingParts productWorkingParts,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductWorkingParts  to update :="+productWorkingParts.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productWorkingParts."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( productWorkingParts.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  productWorkingParts.setCreateBy(user.getUserCode());
        	  productWorkingParts.setUpdateBy(user.getUserCode());
              Result result=productWorkingPartsService.addProductWorkingParts(productWorkingParts);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductWorkingParts productWorkingPartsEdit= (ProductWorkingParts)( productWorkingPartsService.getById(productWorkingParts.getId()));
			if(productWorkingPartsEdit.getVersion()!=productWorkingParts.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productWorkingPartsEdit.setNameCn(productWorkingParts.getNameCn());
       	          productWorkingPartsEdit.setNameEn(productWorkingParts.getNameEn());
       	          productWorkingPartsEdit.setCreateBy(productWorkingParts.getCreateBy());
       	          productWorkingPartsEdit.setUpdateBy(productWorkingParts.getUpdateBy());
       	          productWorkingPartsEdit.setCreateDatetime(productWorkingParts.getCreateDatetime());
       	          productWorkingPartsEdit.setUpdateDatetime(productWorkingParts.getUpdateDatetime());
       	          productWorkingPartsEdit.setVersion(productWorkingParts.getVersion());
       	          productWorkingPartsEdit.setBreakerPartCode(productWorkingParts.getBreakerPartCode());
       	          productWorkingPartsEdit.setPlanCode(productWorkingParts.getPlanCode());
       	          productWorkingPartsEdit.setCode(productWorkingParts.getCode());
       	          productWorkingPartsEdit.setPlanDetailId(productWorkingParts.getPlanDetailId());
       	          productWorkingPartsEdit.setOrderCode(productWorkingParts.getOrderCode());
       	          productWorkingPartsEdit.setBarcode(productWorkingParts.getBarcode());
       	          productWorkingPartsEdit.setNeedBarcodescan(productWorkingParts.getNeedBarcodescan());
       	          productWorkingPartsEdit.setQty(productWorkingParts.getQty());
       	          productWorkingPartsEdit.setCompleteQty(productWorkingParts.getCompleteQty());
       	          productWorkingPartsEdit.setLoadLocationCode(productWorkingParts.getLoadLocationCode());
			
			//productWorkingPartsEdit.setCode(productWorkingParts.getCode());
			//productWorkingPartsEdit.setNameCn(productWorkingParts.getNameCn());
			//productWorkingPartsEdit.setNameEn(productWorkingParts.getNameEn());
			productWorkingPartsEdit.increaseVersion();
			productWorkingPartsEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    productWorkingPartsEdit.setUpdateBy(user.getUserCode());
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
	        Result result= productWorkingPartsService.updateProductWorkingParts( productWorkingPartsEdit);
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
