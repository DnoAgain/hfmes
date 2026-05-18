package com.proiot.product.controller;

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
import java.util.StringTokenizer;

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
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.print.GenSnPrint;
import com.proiot.print.PrintZPL;
import com.proiot.print.TPPPrintService;
import com.proiot.product.service.ProductPlanBreakerService;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.bas.domain.BasDictType;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.product.view.ProductPlanBreakerListExcelView;
import com.proiot.product.view.ProductPlanBreakerListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/product")
public class ProductPlanBreakerController extends BaseController {
	@Autowired
	private ProductPlanBreakerServiceImpl productPlanBreakerService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductPlanBreakerController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductPlanBreakerController will destory");
	}

	@RequestMapping(value = "/productPlanBreakerList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("product/productPlanBreakerList");
	    return mv;
		//return "product/productPlanBreakerList";
	}

	@RequestMapping(value = "/ajaxSearchProductPlanBreakerList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductPlanBreakerList(
			HttpServletRequest request) {
		logger.info("ProductPlanBreaker Controller ajaxSearch ProductPlanBreaker List----");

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

		PaginationSupport page = productPlanBreakerService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	@RequestMapping(value = "/ajaxSearchProductBreakerList2.ef")
	@ResponseBody
	public PaginationSupport findSwitchPage(
			HttpServletRequest request) {
		
		String wbs = request.getParameter("wbs");
		
		String status = request.getParameter("status");
		String code = request.getParameter("code");
		String sn=request.getParameter("sn");
		String startDate= request.getParameter("startDate");
		String endDate= request.getParameter("endDate");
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
		if(StringUtils.isNotBlank(wbs)) {
			 wbs=wbs.toUpperCase();
			
		}
		if(StringUtils.isNotBlank(code)) {
			 code=code.toUpperCase();
			
		}

		PaginationSupport page = productPlanBreakerService.findBreakerPage(
				code,sn, wbs, status,startDate,endDate,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductPlanBreaker.ef")
	@ResponseBody
	public String ajaxUpdateProductPlanBreaker(HttpServletRequest request) {
		System.out.println("ProductPlanBreaker Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductPlanBreaker productPlanBreaker = (ProductPlanBreaker) (productPlanBreakerService
					.getById(id));

			productPlanBreaker.setCode(code);
			productPlanBreaker.setNameCn(nameCn);
			productPlanBreaker.setNameEn(nameEn);
			

			productPlanBreaker.increaseVersion();
			productPlanBreaker.setUpdateDatetime(new Date());
			productPlanBreakerService.updateProductPlanBreaker(productPlanBreaker);
			logger.debug("updateproductPlanBreaker nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productPlanBreaker.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductPlanBreaker productPlanBreaker = new ProductPlanBreaker();
			productPlanBreaker.setCode(code);
			productPlanBreaker.setNameCn(nameCn);
			productPlanBreaker.setNameEn(nameEn);
			productPlanBreaker.setVersion(1);
			productPlanBreaker.setUpdateDatetime(new Date());
			productPlanBreaker.setCreateDatetime(new Date());
			productPlanBreakerService.addProductPlanBreaker(productPlanBreaker);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductPlanBreakeres.ef")
	@ResponseBody
	public String ajaxDeleteProductPlanBreakeres(HttpServletRequest request) {
		System.out
				.println("ProductPlanBreaker controller :ajaxDelete ProductPlanBreakeres.ef ");
		String productPlanBreakerIdStr = request.getParameter("productPlanBreakerId");
		String[] productPlanBreakerIdStrs = StringUtils.split(productPlanBreakerIdStr, ",");
		for (int i = 0; i < productPlanBreakerIdStrs.length; i++) {
			System.out
					.println("productPlanBreaker controller :start delete rows  data productPlanBreaker:"
							+ productPlanBreakerIdStrs[i]);
			int productPlanBreakerId = Integer.valueOf(productPlanBreakerIdStrs[i])
					.intValue();
			//productPlanBreakerService.deleteProductPlanBreaker(productPlanBreakerId);
			
			
			Result result=productPlanBreakerService.deleteProductPlanBreaker(productPlanBreakerId);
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

	@RequestMapping(value = "/exportProductPlanBreakerListToExcel.ef")
	public ModelAndView exportProductPlanBreakerListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductPlanBreakerListToExcel  rowsPerPageStr:"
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

		List retList = productPlanBreakerService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductPlanBreakerListExcelView view = new ProductPlanBreakerListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanBreakerList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductPlanBreakerListToPDF.ef")
	public ModelAndView exportProductPlanBreakerListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductPlanBreakerListToPDF   rowsPerPageStr:"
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

		List retList = productPlanBreakerService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductPlanBreakerListItext5PDFView view = new ProductPlanBreakerListItext5PDFView(rectangle.rotate());
		
		ProductPlanBreakerListItext5PDFView view = new ProductPlanBreakerListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanBreakerList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductPlanBreakerCurrentListToExcel.ef")
	public ModelAndView exportProductPlanBreakerCurrentListToExcel(
		HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductPlanBreaker current page  rowsPerPageStr:"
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

		PaginationSupport page = productPlanBreakerService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productPlanBreakerList", page.getItems());
		md.setView(new ProductPlanBreakerListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductPlanBreakerCurrentListToPDF.ef")
	public ModelAndView exportProductPlanBreakerCurrentListToPDF(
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
				.println(" exportproductPlanBreakerCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productPlanBreakerService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductPlanBreakerListItext5PDFView view = new ProductPlanBreakerListItext5PDFView(rectangle.rotate());
		
		ProductPlanBreakerListItext5PDFView view = new ProductPlanBreakerListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanBreakerList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductPlanBreakerList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductPlanBreakerList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductPlanBreakerList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductPlanBreaker Controller ajaxUploadProductPlanBreakerList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductPlanBreakerListByFile(files[i]);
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
	
	
	public int uploadProductPlanBreakerListByFile(MultipartFile file) {
		logger.info("uploadproductPlanBreakerListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductPlanBreakerController ajaxUpload ProductPlanBreaker List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductPlanBreakerListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductPlanBreaker productPlanBreaker = new ProductPlanBreaker();
						productPlanBreaker.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productPlanBreaker.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productPlanBreaker.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productPlanBreaker.setEmail(getCellFormatValue(row.getCell(3)));
						productPlanBreaker.setUpdateDatetime(new Date());
						productPlanBreaker.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productPlanBreaker.getCode())
								&& ! StringUtils.isBlank(productPlanBreaker.getNameCn())
								&& ! StringUtils.isBlank(productPlanBreaker.getNameEn())) {

							System.out.println("productPlanBreaker:" + productPlanBreaker.toString());
							productPlanBreakerService.addProductPlanBreaker(productPlanBreaker);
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

	
    
   @RequestMapping(value = "/productPlanBreakerEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductPlanBreaker(HttpServletRequest request) {
		System.out.println("ProductPlanBreaker controller :productPlanBreakerEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/product/productPlanBreakerEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductPlanBreaker productPlanBreaker = new ProductPlanBreaker();
			mv.addObject("productPlanBreaker",productPlanBreaker);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductPlanBreaker productPlanBreaker = productPlanBreakerService.getById(id);
		  mv.addObject("productPlanBreaker",productPlanBreaker);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/productPlanBreakerCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditProductPlanBreakerCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/product/productPlanBreakerEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		ProductPlanBreaker productPlanBreaker = productPlanBreakerService.getById(id);
		productPlanBreaker.setId(0);
		mv.addObject("productPlanBreaker",productPlanBreaker);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveProductPlanBreakerDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductPlanBreakerDetail(   ProductPlanBreaker productPlanBreaker,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductPlanBreaker  to update :="+productPlanBreaker.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productPlanBreaker."+fieldError.getField()+"."+fieldError.getCode();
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
    	     productPlanBreaker.setUpdateBy(user.getUserCode());
    	     Result validateResult=productPlanBreakerService.validateUpdate(productPlanBreaker);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productPlanBreaker.getId()<=0){
             
        	  productPlanBreaker.setCreateBy(user.getUserCode());
        	  
              Result result=productPlanBreakerService.addProductPlanBreaker(productPlanBreaker);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductPlanBreaker productPlanBreakerEdit= (ProductPlanBreaker)( productPlanBreakerService.getById(productPlanBreaker.getId()));
			String createByOrginal= productPlanBreakerEdit.getCreateBy();
			Date   creteDatetimeOrginal= productPlanBreakerEdit.getCreateDatetime();
			if(productPlanBreakerEdit.getVersion()!=productPlanBreaker.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productPlanBreakerEdit.setId(productPlanBreaker.getId());
       	          productPlanBreakerEdit.setCode(productPlanBreaker.getCode());
       	          productPlanBreakerEdit.setCreateBy(productPlanBreaker.getCreateBy());
       	          productPlanBreakerEdit.setUpdateBy(productPlanBreaker.getUpdateBy());
       	          productPlanBreakerEdit.setCreateDatetime(productPlanBreaker.getCreateDatetime());
       	          productPlanBreakerEdit.setUpdateDatetime(productPlanBreaker.getUpdateDatetime());
       	          productPlanBreakerEdit.setVersion(productPlanBreaker.getVersion());
       	          productPlanBreakerEdit.setQty(1);
       	          productPlanBreakerEdit.setWbs(productPlanBreaker.getWbs());
       	          productPlanBreakerEdit.setAsn(productPlanBreaker.getAsn());
       	          productPlanBreakerEdit.setBsn(productPlanBreaker.getBsn());
       	          productPlanBreakerEdit.setCsn(productPlanBreaker.getCsn());
       	          productPlanBreakerEdit.setJasn(productPlanBreaker.getJasn());
       	          productPlanBreakerEdit.setJbsn(productPlanBreaker.getJbsn());
       	          productPlanBreakerEdit.setJcsn(productPlanBreaker.getJcsn());
       	          
       	         productPlanBreakerEdit.setLijua1(productPlanBreaker.getLijua1());
       	         productPlanBreakerEdit.setLijua2(productPlanBreaker.getLijua2());
       	         
       	      productPlanBreakerEdit.setLijub1(productPlanBreaker.getLijub1());
    	         productPlanBreakerEdit.setLijub2(productPlanBreaker.getLijub2());
    	         
    	         productPlanBreakerEdit.setLijuc1(productPlanBreaker.getLijuc1());
       	         productPlanBreakerEdit.setLijuc2(productPlanBreaker.getLijuc2());
			//productPlanBreakerEdit.setCode(productPlanBreaker.getCode());
			//productPlanBreakerEdit.setNameCn(productPlanBreaker.getNameCn());
			//productPlanBreakerEdit.setNameEn(productPlanBreaker.getNameEn());
			
			productPlanBreakerEdit.increaseVersion();
			productPlanBreakerEdit.setUpdateDatetime(new Date());
			productPlanBreakerEdit.setUpdateBy(user.getUserCode());
			
			productPlanBreakerEdit.setCreateBy(createByOrginal);
			productPlanBreakerEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productPlanBreakerService.updateProductPlanBreaker( productPlanBreakerEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    @Autowired
	BasDictTypeServiceImpl basDictTypeService;
	
	@Autowired
	TPPPrintService printBarService;
    @RequestMapping(value = "/printBreakerbarCodesTSC.ef")
	@ResponseBody
	public String ajaxPrintbarCodesTSC(HttpServletRequest request) {
		System.out
				.println("ProductPlanBreaker controller :printBreakerbarCodes.ef ");
		String ids= request.getParameter("productids");
		if(StringUtils.isBlank(ids)) {
			Result result = new Result();
			result.setResultCode(Result.NoDataFound);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		System.out.println(ids.toString());
		StringTokenizer es =new StringTokenizer (ids,",");
		String printerName="tsc222";
		BasDictType basdata=basDictTypeService.findByCode("BARCODEPRINTERNAME");
		
	  if(basdata!=null) {
			printerName=basdata.getSingleValue();
		}
			
		while(es.hasMoreElements()) {
			String idstr=(String) es.nextElement();
			System.out.println(idstr);
			ProductPlanBreaker item= productPlanBreakerService.getById(Integer.valueOf(idstr));
			
			printBarService.printBreakerCode(printerName,item.getWbs(),item.getCode());
		}
		
		
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
    
    
    /**zebra print **/
	@RequestMapping(value = "/printBreakerbarCodes.ef")
	@ResponseBody
	public String ajaxPrintbarCodesZebra(HttpServletRequest request) {
		System.out
		.println("ProductPlanBreaker controller :printBreakerbarCodes.ef ");
        String ids= request.getParameter("productids");
		if(StringUtils.isBlank(ids)) {
			Result result = new Result();
			result.setResultCode(Result.NoDataFound);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		System.out.println(ids.toString());
		StringTokenizer es =new StringTokenizer (ids,",");
		String printerName="tsc222";
		BasDictType basdata=basDictTypeService.findByCode("BAR_PRINTER");
		
	  if(basdata!=null) {
			printerName=basdata.getSingleValue();
		}
	  GenSnPrint genSnPrintFileSevice = new GenSnPrint();
		String osname=System.getProperty("os.name");
		osname=osname.toUpperCase();
		String templatefile="";
		if(osname.indexOf("MAC")>=0) {
			templatefile = basDictTypeService.findByCode("QC_BAR_BREAKER_TEMPLATE_MAC").getSingleValue();
		}else {
		   templatefile = basDictTypeService.findByCode("QC_BAR_BREAKER_TEMPLATE").getSingleValue();
		}
		String printerIP = basDictTypeService.findByCode("QC_BAR_PRINTER").getSingleValue();
	  PrintZPL printService = new PrintZPL();	
		while(es.hasMoreElements()) {
			String idstr=(String) es.nextElement();
			System.out.println(idstr);
			try {
			ProductPlanBreaker item= productPlanBreakerService.getById(Integer.valueOf(idstr));
			String printfile = genSnPrintFileSevice.getBarBreakerPrint(templatefile, item);
			printService.printZPLPrint(printerIP, printfile);
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		
		
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
