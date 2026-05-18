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
import java.util.Vector;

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
import com.proiot.process.domain.ProductTimerecord;
import com.proiot.process.domain.WorkstationProduct;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.Productline;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.bas.service.impl.ProductlineServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.ProductTimerecordService;
import com.proiot.process.service.impl.ProductTimerecordServiceImpl;
import com.proiot.process.service.impl.WorkstationProductServiceImpl;
import com.proiot.process.view.ProductTimerecordListExcelView;
import com.proiot.process.view.ProductTimerecordListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class ProductTimerecordController extends BaseController {
	@Autowired
	private ProductTimerecordServiceImpl productTimerecordService;
	
	@Autowired
	private FactoryServiceImpl factoryService;

	@Autowired
	private ProductlineServiceImpl productlineService;
	
	@Autowired
	private WorkstationProductServiceImpl workstationProductService;
	
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	
	
	
	@PostConstruct
	public void register() {
		logger.debug("ProductTimerecordController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductTimerecordController will destory");
	}
	
	@RequestMapping(value = "/productTimerecordList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/productTimerecordList");
	    return mv;
		//return "process/productTimerecordList";
	}

	@RequestMapping(value = "/ajaxSearchProductTimerecordList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductTimerecordList(
			HttpServletRequest request) {
		logger.info("ProductTimerecord Controller ajaxSearch ProductTimerecord List----");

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
		
		if (StringUtils.isBlank(orderProperty)) {
			orderProperty = "arriveDatetime";
			orderAsc="asc";
		}
		
	

		PaginationSupport page = productTimerecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductTimerecord.ef")
	@ResponseBody
	public String ajaxUpdateProductTimerecord(HttpServletRequest request) {
		System.out.println("ProductTimerecord Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductTimerecord productTimerecord = (ProductTimerecord) (productTimerecordService
					.getById(id));

			productTimerecord.setCode(code);
			
			

			productTimerecord.increaseVersion();
			productTimerecord.setUpdateDatetime(new Date());
			productTimerecordService.updateProductTimerecord(productTimerecord);
			logger.debug("updateproductTimerecord nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productTimerecord.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductTimerecord productTimerecord = new ProductTimerecord();
			productTimerecord.setCode(code);
			productTimerecord.setVersion(1);
			productTimerecord.setUpdateDatetime(new Date());
			productTimerecord.setCreateDatetime(new Date());
			productTimerecordService.addProductTimerecord(productTimerecord);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductTimerecordes.ef")
	@ResponseBody
	public String ajaxDeleteProductTimerecordes(HttpServletRequest request) {
		System.out
				.println("ProductTimerecord controller :ajaxDelete ProductTimerecordes.ef ");
		String productTimerecordIdStr = request.getParameter("productTimerecordId");
		String[] productTimerecordIdStrs = StringUtils.split(productTimerecordIdStr, ",");
		for (int i = 0; i < productTimerecordIdStrs.length; i++) {
			System.out
					.println("productTimerecord controller :start delete rows  data productTimerecord:"
							+ productTimerecordIdStrs[i]);
			int productTimerecordId = Integer.valueOf(productTimerecordIdStrs[i])
					.intValue();
			ProductTimerecord ptr=productTimerecordService.getById(productTimerecordId);
			List list=workstationProductService.searchWorkstationProduct(ptr.getCode(), ptr.getWorkstationCode());
			System.out.println("ajaxDeleteProductTimerecordes list="+list.size());
			if(list.size()>0){
				WorkstationProduct wsp=workstationProductService.findByCode(ptr.getCode());
				workstationProductService.deleteWorkstationProduct(wsp.getId());
			}
			productTimerecordService.deleteProductTimerecord(productTimerecordId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportProductTimerecordListToExcel.ef")
	public ModelAndView exportProductTimerecordListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductTimerecordListToExcel  rowsPerPageStr:"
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

		List retList = productTimerecordService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductTimerecordListExcelView view = new ProductTimerecordListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productTimerecordList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductTimerecordListToPDF.ef")
	public ModelAndView exportProductTimerecordListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductTimerecordListToPDF   rowsPerPageStr:"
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

		List retList = productTimerecordService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductTimerecordListItext5PDFView view = new ProductTimerecordListItext5PDFView(rectangle.rotate());
		
		ProductTimerecordListItext5PDFView view = new ProductTimerecordListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productTimerecordList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductTimerecordCurrentListToExcel.ef")
	public ModelAndView exportProductTimerecordCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductTimerecord current page  rowsPerPageStr:"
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

		PaginationSupport page = productTimerecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productTimerecordList", page.getItems());
		md.setView(new ProductTimerecordListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductTimerecordCurrentListToPDF.ef")
	public ModelAndView exportProductTimerecordCurrentListToPDF(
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
				.println(" exportproductTimerecordCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productTimerecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductTimerecordListItext5PDFView view = new ProductTimerecordListItext5PDFView(rectangle.rotate());
		
		ProductTimerecordListItext5PDFView view = new ProductTimerecordListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productTimerecordList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductTimerecordList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductTimerecordList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductTimerecordList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductTimerecord Controller ajaxUploadProductTimerecordList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductTimerecordListByFile(files[i]);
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
	
	
	public int uploadProductTimerecordListByFile(MultipartFile file) {
		logger.info("uploadproductTimerecordListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductTimerecordController ajaxUpload ProductTimerecord List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductTimerecordListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductTimerecord productTimerecord = new ProductTimerecord();
						productTimerecord.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						
						//productTimerecord.setEmail(getCellFormatValue(row.getCell(3)));
						productTimerecord.setUpdateDatetime(new Date());
						productTimerecord.setCreateDatetime(new Date());
						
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

	
    
   @RequestMapping(value = "/productTimerecordEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductTimerecord(HttpServletRequest request) {		
		ModelAndView mv = new ModelAndView("/process/productTimerecordEdit");
		String idStr=  request.getParameter("id"); 
		
		List<Factory> factoryList=factoryService.getAllFactoryList();
		mv.addObject("factoryList",factoryList);
		List<ProductlineWorkstation> productlineWorkstationList=productlineWorkstationService.getAllProductLineWorkstation();
		mv.addObject("productlineWorkstationList",productlineWorkstationList);
		System.out.println("ajaxEditProductTimerecord productlineWorkstationList="+productlineWorkstationList);
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductTimerecord productTimerecord = new ProductTimerecord();
			mv.addObject("productTimerecord",productTimerecord);
			
			List<Productline> productlineList= productlineService.getProductlinesByFactory(factoryList.get(0).getCode());
			mv.addObject("productlineList",productlineList);
			
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductTimerecord productTimerecord = productTimerecordService.getById(id);
		  mv.addObject("productTimerecord",productTimerecord);
		  List productlineList= productlineService.getProductlinesByFactory(productTimerecord.getFactoryCode());
		  mv.addObject("productlineList",productlineList);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveProductTimerecordDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductTimerecordDetail(@Valid   ProductTimerecord productTimerecord,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductTimerecord  to update :="+productTimerecord.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productTimerecord."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	 
      List<ProductTimerecord> ptrList=productTimerecordService.findByCode(productTimerecord.getCode());
   	  for(ProductTimerecord ptr:ptrList){
   		 if(!(isSameDay( ptr.getArriveDatetime(),productTimerecord.getArriveDatetime())
   		  &&isSameDay( ptr.getExitDatetime(),productTimerecord.getExitDatetime())
   		  &&isSameDay( productTimerecord.getArriveDatetime(),productTimerecord.getExitDatetime()))){
   			 Result result2 = new Result();
   			result2.setResultCode("productTimerecord.dateConflict");
   			 result2.setMessage(getLocalMessage(result2.getResultCode()));   
   			 return com.alibaba.fastjson.JSON.toJSONString(result2); 
   		 }
   	  }
   	ProductlineWorkstation workstation= productlineWorkstationService.findByCode(productTimerecord.getWorkstationCode());
   	  
        if( productTimerecord.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  productTimerecord.setCreateBy(user.getUserCode());
        	  productTimerecord.setUpdateBy(user.getUserCode());
        	  
              Result result=productTimerecordService.addProductTimerecord(productTimerecord);
              result.setMessage(getLocalMessage(result.getResultCode())); 
              Date nowTime=new Date();
              //判断保存成功 以及 当前时间在时间段里
              if(result.getResultCode().equals("success")&&
            		  productTimerecord.getArriveDatetime().before(nowTime)&&productTimerecord.getExitDatetime().after(nowTime)){
            	  System.out.println("ajaxSaveProductTimerecordDetail success&&in nowtime");
            	  WorkstationProduct wp=workstationProductService.findByWorkstaioncode(productTimerecord.getWorkstationCode());
            	  
            	  if(wp==null){
            		  WorkstationProduct workstationProduct=new WorkstationProduct();
                	  workstationProduct.setCode(productTimerecord.getCode());
                	  workstationProduct.setArriveDatetime(productTimerecord.getArriveDatetime());
                	  workstationProduct.setFactoryCode(productTimerecord.getFactoryCode());
                	  //workstationProduct.setWorkstationCode(productTimerecord.getWorkstationCode());
                	  workstationProduct.setWorkstation(workstation);
                	  workstationProduct.setProductlineCode(productTimerecord.getProductlineCode());
                	  workstationProduct.setCreateBy(user.getUserCode());
                	  workstationProduct.setUpdateBy(user.getUserCode()); 
                	  System.out.println("ajaxSaveProductTimerecordDetail workstationProduct="+workstationProduct);
                	  workstationProductService.addWorkstationProduct(workstationProduct);
            	  }else{
            		  wp.setCode(productTimerecord.getCode());
            		  wp.setArriveDatetime(productTimerecord.getArriveDatetime());
            		  wp.setFactoryCode(productTimerecord.getFactoryCode());
            		  wp.setWorkstation(workstation);
            		  wp.setProductlineCode(productTimerecord.getProductlineCode());
            		  wp.setCreateBy(user.getUserCode());
            		  wp.setUpdateBy(user.getUserCode()); 
                	  System.out.println("ajaxSaveProductTimerecordDetail wp="+wp);
                	  workstationProductService.updateWorkstationProduct(wp);
            	  }
            	 
              }
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductTimerecord productTimerecordEdit= (ProductTimerecord)( productTimerecordService.getById(productTimerecord.getId()));
			if(productTimerecordEdit.getVersion()!=productTimerecord.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productTimerecordEdit.setId(productTimerecord.getId());
       	          productTimerecordEdit.setCode(productTimerecord.getCode());
       	          productTimerecordEdit.setCreateBy(productTimerecord.getCreateBy());
       	          productTimerecordEdit.setUpdateBy(productTimerecord.getUpdateBy());
       	          productTimerecordEdit.setCreateDatetime(productTimerecord.getCreateDatetime());
       	          productTimerecordEdit.setUpdateDatetime(productTimerecord.getUpdateDatetime());
       	          productTimerecordEdit.setVersion(productTimerecord.getVersion());
       	          productTimerecordEdit.setWorkstationCode(productTimerecord.getWorkstationCode());
       	          productTimerecordEdit.setArriveDatetime(productTimerecord.getArriveDatetime());
       	          productTimerecordEdit.setExitDatetime(productTimerecord.getExitDatetime());
       	          productTimerecordEdit.setRemark(productTimerecord.getRemark());
       	          productTimerecordEdit.setFactoryCode(productTimerecord.getFactoryCode());
       	          productTimerecordEdit.setProductlineCode(productTimerecord.getProductlineCode());
			
			//productTimerecordEdit.setCode(productTimerecord.getCode());
			//productTimerecordEdit.setNameCn(productTimerecord.getNameCn());
			//productTimerecordEdit.setNameEn(productTimerecord.getNameEn());
			productTimerecordEdit.increaseVersion();
			productTimerecordEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    productTimerecordEdit.setUpdateBy(user.getUserCode());
       	    
       	    
	        Result result= productTimerecordService.updateProductTimerecord( productTimerecordEdit);
	        result.setMessage(getLocalMessage(result.getResultCode()));
	        
	        
	        Date nowTime=new Date();
            //判断保存成功 以及 当前时间在时间段里
            if(result.getResultCode().equals("success")&&
          		  productTimerecord.getArriveDatetime().before(nowTime)&&productTimerecord.getExitDatetime().after(nowTime)){
          	  System.out.println("ajaxSaveProductTimerecordDetail success&&in nowtime");
          	  WorkstationProduct wp=workstationProductService.findByWorkstaioncode(productTimerecord.getWorkstationCode());
          	  if(wp==null){
          		  WorkstationProduct workstationProduct=new WorkstationProduct();
              	  workstationProduct.setCode(productTimerecord.getCode());
              	  workstationProduct.setArriveDatetime(productTimerecord.getArriveDatetime());
              	  workstationProduct.setFactoryCode(productTimerecord.getFactoryCode());
              	  //workstationProduct.setWorkstationCode(productTimerecord.getWorkstationCode());
              	workstationProduct.setWorkstation(workstation);
              	  workstationProduct.setProductlineCode(productTimerecord.getProductlineCode());
              	  workstationProduct.setCreateBy(user.getUserCode());
              	  workstationProduct.setUpdateBy(user.getUserCode()); 
              	  System.out.println("ajaxSaveProductTimerecordDetail workstationProduct="+workstationProduct);
              	  workstationProductService.addWorkstationProduct(workstationProduct);
          	  }else{
          		  wp.setCode(productTimerecord.getCode());
          		  wp.setArriveDatetime(productTimerecord.getArriveDatetime());
          		  wp.setFactoryCode(productTimerecord.getFactoryCode());
//          		  wp.setWorkstationCode(productTimerecord.getWorkstationCode());
          		  wp.setWorkstation(workstation);
          		  wp.setProductlineCode(productTimerecord.getProductlineCode());
          		  wp.setCreateBy(user.getUserCode());
          		  wp.setUpdateBy(user.getUserCode()); 
              	  System.out.println("ajaxSaveProductTimerecordDetail wp="+wp);
              	  workstationProductService.updateWorkstationProduct(wp);
          	  }
          	 
            }
            
            
            
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    @RequestMapping(value = "/getAllProducttimerecord.ef")
    @ResponseBody 
    public String  getAllProducttimerecord(HttpServletRequest request) {
    	
    	List<ProductTimerecord> productTimerecordList=productTimerecordService.findAllProducttimerecord();
    	System.out.println("getAllProducttimerecord productTimerecordList="+productTimerecordList);
    	Vector<Temp> tempVector=new Vector<Temp>();
    	for(ProductTimerecord ptr:productTimerecordList){
    		Temp temp=new Temp();
    		temp.setCode(ptr.getCode());
    		temp.setWorkstationCode(ptr.getWorkstationCode());
    		tempVector.add(temp);
    	}
    	System.out.println("getAllProducttimerecord tempVector="+tempVector);
    	return com.alibaba.fastjson.JSON.toJSONString(tempVector);
    }
    
    class Temp{
    	private String code;
    	private String workstationCode;
		public String getCode() {
			return code;
		}
		public void setCode(String code) {
			this.code = code;
		}
		public String getWorkstationCode() {
			return workstationCode;
		}
		public void setWorkstationCode(String workstationCode) {
			this.workstationCode = workstationCode;
		}
    }
    
    public boolean isSameDay(Date day1, Date day2) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String ds1 = sdf.format(day1);
        String ds2 = sdf.format(day2);
        if (ds1.equals(ds2)) {
            return true;
        } else {
            return false;
        }
    }
    
}
