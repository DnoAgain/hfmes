package com.proiot.bas.controller;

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
import com.proiot.bas.domain.Supplier;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.bas.service.SupplierService;
import com.proiot.bas.service.impl.SupplierServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.view.SupplierListExcelView;
import com.proiot.bas.view.SupplierListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/bas")
public class SupplierController extends BaseController {
	@Autowired
	private SupplierServiceImpl supplierService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("SupplierController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end SupplierController will destory");
	}

	@RequestMapping(value = "/supplierList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("bas/supplierList");
	    return mv;
		//return "bas/supplierList";
	}

	@RequestMapping(value = "/ajaxSearchSupplierList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchSupplierList(
			HttpServletRequest request) {
		logger.info("Supplier Controller ajaxSearch Supplier List----");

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

		PaginationSupport page = supplierService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateSupplier.ef")
	@ResponseBody
	public String ajaxUpdateSupplier(HttpServletRequest request) {
		System.out.println("Supplier Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Supplier supplier = (Supplier) (supplierService
					.getById(id));

			supplier.setCode(code);
			supplier.setNameCn(nameCn);
			supplier.setNameEn(nameEn);
			

			supplier.increaseVersion();
			supplier.setUpdateDatetime(new Date());
			supplierService.updateSupplier(supplier);
			logger.debug("updatesupplier nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ supplier.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Supplier supplier = new Supplier();
			supplier.setCode(code);
			supplier.setNameCn(nameCn);
			supplier.setNameEn(nameEn);
			supplier.setVersion(1);
			supplier.setUpdateDatetime(new Date());
			supplier.setCreateDatetime(new Date());
			supplierService.addSupplier(supplier);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteSupplieres.ef")
	@ResponseBody
	public String ajaxDeleteSupplieres(HttpServletRequest request) {
		System.out
				.println("Supplier controller :ajaxDelete Supplieres.ef ");
		String supplierIdStr = request.getParameter("supplierId");
		String[] supplierIdStrs = StringUtils.split(supplierIdStr, ",");
		for (int i = 0; i < supplierIdStrs.length; i++) {
			System.out
					.println("supplier controller :start delete rows  data supplier:"
							+ supplierIdStrs[i]);
			int supplierId = Integer.valueOf(supplierIdStrs[i])
					.intValue();
			//supplierService.deleteSupplier(supplierId);
			
			
			Result result=supplierService.deleteSupplier(supplierId);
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

	@RequestMapping(value = "/exportSupplierListToExcel.ef")
	public ModelAndView exportSupplierListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportSupplierListToExcel  rowsPerPageStr:"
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

		List retList = supplierService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		SupplierListExcelView view = new SupplierListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("supplierList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportSupplierListToPDF.ef")
	public ModelAndView exportSupplierListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportSupplierListToPDF   rowsPerPageStr:"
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

		List retList = supplierService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :SupplierListItext5PDFView view = new SupplierListItext5PDFView(rectangle.rotate());
		
		SupplierListItext5PDFView view = new SupplierListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("supplierList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportSupplierCurrentListToExcel.ef")
	public ModelAndView exportSupplierCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportsupplier current page  rowsPerPageStr:"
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

		PaginationSupport page = supplierService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("supplierList", page.getItems());
		md.setView(new SupplierListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportSupplierCurrentListToPDF.ef")
	public ModelAndView exportSupplierCurrentListToPDF(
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
				.println(" exportsupplierCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = supplierService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//SupplierListItext5PDFView view = new SupplierListItext5PDFView(rectangle.rotate());
		
		SupplierListItext5PDFView view = new SupplierListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("supplierList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadSupplierList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadSupplierList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadSupplierList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Supplier Controller ajaxUploadSupplierList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadSupplierListByFile(files[i]);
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
	
	
	public int uploadSupplierListByFile(MultipartFile file) {
		logger.info("uploadsupplierListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("SupplierController ajaxUpload Supplier List.ef- is not empty ,file name:"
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
					logger.debug("uploadsupplierListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Supplier supplier = new Supplier();
						supplier.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						supplier.setNameEn(getCellFormatValue(row
								.getCell(1)));
						supplier.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//supplier.setEmail(getCellFormatValue(row.getCell(3)));
						supplier.setUpdateDatetime(new Date());
						supplier.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(supplier.getCode())
								&& ! StringUtils.isBlank(supplier.getNameCn())
								&& ! StringUtils.isBlank(supplier.getNameEn())) {

							System.out.println("supplier:" + supplier.toString());
							supplierService.addSupplier(supplier);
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

	
    
   @RequestMapping(value = "/supplierEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditSupplier(HttpServletRequest request) {
		System.out.println("Supplier controller :supplierEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/bas/supplierEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Supplier supplier = new Supplier();
			mv.addObject("supplier",supplier);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Supplier supplier = supplierService.getById(id);
		  mv.addObject("supplier",supplier);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveSupplierDetail.ef")
    @ResponseBody 
    public String   ajaxSaveSupplierDetail(@Valid   Supplier supplier,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Supplier  to update :="+supplier.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "supplier."+fieldError.getField()+"."+fieldError.getCode();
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
    	     supplier.setUpdateBy(user.getUserCode());
    	     Result validateResult=supplierService.validateUpdate(supplier);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( supplier.getId()<=0){
             
        	  supplier.setCreateBy(user.getUserCode());
        	  
              Result result=supplierService.addSupplier(supplier);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Supplier supplierEdit= (Supplier)( supplierService.getById(supplier.getId()));
			String createByOrginal= supplierEdit.getCreateBy();
			Date   creteDatetimeOrginal= supplierEdit.getCreateDatetime();
			if(supplierEdit.getVersion()!=supplier.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          supplierEdit.setId(supplier.getId());
       	          supplierEdit.setCode(supplier.getCode());
       	          supplierEdit.setNameCn(supplier.getNameCn());
       	          supplierEdit.setNameEn(supplier.getNameEn());
       	          supplierEdit.setCreateBy(supplier.getCreateBy());
       	          supplierEdit.setUpdateBy(supplier.getUpdateBy());
       	          supplierEdit.setCreateDatetime(supplier.getCreateDatetime());
       	          supplierEdit.setUpdateDatetime(supplier.getUpdateDatetime());
       	          supplierEdit.setVersion(supplier.getVersion());
       	          supplierEdit.setCountryCode(supplier.getCountryCode());
       	          supplierEdit.setProvinceCode(supplier.getProvinceCode());
       	          supplierEdit.setCityCode(supplier.getCityCode());
       	          supplierEdit.setAddress(supplier.getAddress());
       	          supplierEdit.setTelephone(supplier.getTelephone());
       	          supplierEdit.setPostCode(supplier.getPostCode());
       	          supplierEdit.setFax(supplier.getFax());
       	          supplierEdit.setEmail(supplier.getEmail());
			
			//supplierEdit.setCode(supplier.getCode());
			//supplierEdit.setNameCn(supplier.getNameCn());
			//supplierEdit.setNameEn(supplier.getNameEn());
			
			supplierEdit.increaseVersion();
			supplierEdit.setUpdateDatetime(new Date());
			supplierEdit.setUpdateBy(user.getUserCode());
			
			supplierEdit.setCreateBy(createByOrginal);
			supplierEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= supplierService.updateSupplier( supplierEdit);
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
