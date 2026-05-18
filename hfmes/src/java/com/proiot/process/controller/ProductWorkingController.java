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
import com.proiot.process.domain.ProductWorking;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.ProductWorkingService;
import com.proiot.process.service.impl.ProductWorkingServiceImpl;
import com.proiot.process.view.ProductWorkingListExcelView;
import com.proiot.process.view.ProductWorkingListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class ProductWorkingController extends BaseController {
	@Autowired
	private ProductWorkingServiceImpl productWorkingService;

	@PostConstruct
	public void register() {
		logger.debug("ProductWorkingController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductWorkingController will destory");
	}

	@RequestMapping(value = "/productWorkingList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/productWorkingList");
	    return mv;
		//return "process/productWorkingList";
	}

	@RequestMapping(value = "/ajaxSearchProductWorkingList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductWorkingList(
			HttpServletRequest request) {
		logger.info("ProductWorking Controller ajaxSearch ProductWorking List----");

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

		PaginationSupport page = productWorkingService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductWorking.ef")
	@ResponseBody
	public String ajaxUpdateProductWorking(HttpServletRequest request) {
		System.out.println("ProductWorking Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductWorking productWorking = (ProductWorking) (productWorkingService
					.getById(id));

			productWorking.setCode(code);
			productWorking.setNameCn(nameCn);
			productWorking.setNameEn(nameEn);
			

			productWorking.increaseVersion();
			productWorking.setUpdateDatetime(new Date());
			productWorkingService.updateProductWorking(productWorking);
			logger.debug("updateproductWorking nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productWorking.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductWorking productWorking = new ProductWorking();
			productWorking.setCode(code);
			productWorking.setNameCn(nameCn);
			productWorking.setNameEn(nameEn);
			productWorking.setVersion(1);
			productWorking.setUpdateDatetime(new Date());
			productWorking.setCreateDatetime(new Date());
			productWorkingService.addProductWorking(productWorking);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductWorkinges.ef")
	@ResponseBody
	public String ajaxDeleteProductWorkinges(HttpServletRequest request) {
		System.out
				.println("ProductWorking controller :ajaxDelete ProductWorkinges.ef ");
		String productWorkingIdStr = request.getParameter("productWorkingId");
		String[] productWorkingIdStrs = StringUtils.split(productWorkingIdStr, ",");
		for (int i = 0; i < productWorkingIdStrs.length; i++) {
			System.out
					.println("productWorking controller :start delete rows  data productWorking:"
							+ productWorkingIdStrs[i]);
			int productWorkingId = Integer.valueOf(productWorkingIdStrs[i])
					.intValue();
			productWorkingService.deleteProductWorking(productWorkingId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportProductWorkingListToExcel.ef")
	public ModelAndView exportProductWorkingListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductWorkingListToExcel  rowsPerPageStr:"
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

		List retList = productWorkingService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductWorkingListExcelView view = new ProductWorkingListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductWorkingListToPDF.ef")
	public ModelAndView exportProductWorkingListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductWorkingListToPDF   rowsPerPageStr:"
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

		List retList = productWorkingService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductWorkingListItext5PDFView view = new ProductWorkingListItext5PDFView(rectangle.rotate());
		
		ProductWorkingListItext5PDFView view = new ProductWorkingListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductWorkingCurrentListToExcel.ef")
	public ModelAndView exportProductWorkingCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductWorking current page  rowsPerPageStr:"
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

		PaginationSupport page = productWorkingService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingList", page.getItems());
		md.setView(new ProductWorkingListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductWorkingCurrentListToPDF.ef")
	public ModelAndView exportProductWorkingCurrentListToPDF(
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
				.println(" exportproductWorkingCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productWorkingService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductWorkingListItext5PDFView view = new ProductWorkingListItext5PDFView(rectangle.rotate());
		
		ProductWorkingListItext5PDFView view = new ProductWorkingListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productWorkingList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductWorkingList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductWorkingList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductWorkingList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductWorking Controller ajaxUploadProductWorkingList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductWorkingListByFile(files[i]);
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
	
	
	public int uploadProductWorkingListByFile(MultipartFile file) {
		logger.info("uploadproductWorkingListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductWorkingController ajaxUpload ProductWorking List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductWorkingListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductWorking productWorking = new ProductWorking();
						productWorking.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productWorking.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productWorking.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productWorking.setEmail(getCellFormatValue(row.getCell(3)));
						productWorking.setUpdateDatetime(new Date());
						productWorking.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productWorking.getCode())
								&& ! StringUtils.isBlank(productWorking.getNameCn())
								&& ! StringUtils.isBlank(productWorking.getNameEn())) {

							System.out.println("productWorking:" + productWorking.toString());
							productWorkingService.addProductWorking(productWorking);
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

	
    
   @RequestMapping(value = "/productWorkingEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductWorking(HttpServletRequest request) {
		System.out.println("ProductWorking controller :productWorkingEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/process/productWorkingEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductWorking productWorking = new ProductWorking();
			mv.addObject("productWorking",productWorking);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductWorking productWorking = productWorkingService.getById(id);
		  mv.addObject("productWorking",productWorking);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveProductWorkingDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductWorkingDetail(@Valid   ProductWorking productWorking,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductWorking  to update :="+productWorking.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productWorking."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( productWorking.getCode()!=null){
              User user= (User)(request.getSession().getAttribute("user"));
        	  productWorking.setCreateBy(user.getUserCode());
        	  productWorking.setUpdateBy(user.getUserCode());
              Result result=productWorkingService.addProductWorking(productWorking);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductWorking productWorkingEdit= (ProductWorking)( productWorkingService.findByCode(productWorking.getCode()));
			if(productWorkingEdit.getVersion()!=productWorking.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productWorkingEdit.setNameCn(productWorking.getNameCn());
       	          productWorkingEdit.setNameEn(productWorking.getNameEn());
       	          productWorkingEdit.setCreateBy(productWorking.getCreateBy());
       	          productWorkingEdit.setUpdateBy(productWorking.getUpdateBy());
       	          productWorkingEdit.setCreateDatetime(productWorking.getCreateDatetime());
       	          productWorkingEdit.setUpdateDatetime(productWorking.getUpdateDatetime());
       	          productWorkingEdit.setVersion(productWorking.getVersion());
       	          productWorkingEdit.setBreakerCode(productWorking.getBreakerCode());
       	          productWorkingEdit.setPlanCode(productWorking.getPlanCode());
       	          productWorkingEdit.setCode(productWorking.getCode());
       	          productWorkingEdit.setOrderCode(productWorking.getOrderCode());
       	          productWorkingEdit.setPlanDetailId(productWorking.getPlanDetailId());
			
			//productWorkingEdit.setCode(productWorking.getCode());
			//productWorkingEdit.setNameCn(productWorking.getNameCn());
			//productWorkingEdit.setNameEn(productWorking.getNameEn());
			productWorkingEdit.increaseVersion();
			productWorkingEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    productWorkingEdit.setUpdateBy(user.getUserCode());
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
	        Result result= productWorkingService.updateProductWorking( productWorkingEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    @RequestMapping(value = "/ajaxCheckWorkstationProductcode.ef")
    @ResponseBody 
    public String   ajaxCheckWorkstationProductcode(HttpServletRequest request) {
    	
    	String code=request.getParameter("code");
    	
    	String result= productWorkingService.checkcode(code);
    	System.out.println("ajaxCheckWorkstationProductcode result="+result);
    	return result;
    }
    
}
