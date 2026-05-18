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
import org.apache.poi.ss.usermodel.Cell;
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
import com.proiot.process.domain.ProductError;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.ProductErrorService;
import com.proiot.process.service.impl.ProductErrorServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.process.view.ProductErrorListExcelView;
import com.proiot.process.view.ProductErrorListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class ProductErrorController extends BaseController {
	@Autowired
	private ProductErrorServiceImpl productErrorService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductErrorController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductErrorController will destory");
	}

	@RequestMapping(value = "/productErrorList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/productErrorList");
	    return mv;
		//return "process/productErrorList";
	}

	@RequestMapping(value = "/ajaxSearchProductErrorList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductErrorList(
			HttpServletRequest request) {
		logger.info("ProductError Controller ajaxSearch ProductError List----");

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

		PaginationSupport page = productErrorService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductError.ef")
	@ResponseBody
	public String ajaxUpdateProductError(HttpServletRequest request) {
		System.out.println("ProductError Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductError productError = (ProductError) (productErrorService
					.getById(id));

			productError.setCode(code);
			productError.setNameCn(nameCn);
			productError.setNameEn(nameEn);
			

			productError.increaseVersion();
			productError.setUpdateDatetime(new Date());
			productErrorService.updateProductError(productError);
			logger.debug("updateproductError nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productError.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductError productError = new ProductError();
			productError.setCode(code);
			productError.setNameCn(nameCn);
			productError.setNameEn(nameEn);
			productError.setVersion(1);
			productError.setUpdateDatetime(new Date());
			productError.setCreateDatetime(new Date());
			productErrorService.addProductError(productError);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductErrores.ef")
	@ResponseBody
	public String ajaxDeleteProductErrores(HttpServletRequest request) {
		System.out
				.println("ProductError controller :ajaxDelete ProductErrores.ef ");
		String productErrorIdStr = request.getParameter("productErrorId");
		String[] productErrorIdStrs = StringUtils.split(productErrorIdStr, ",");
		for (int i = 0; i < productErrorIdStrs.length; i++) {
			System.out
					.println("productError controller :start delete rows  data productError:"
							+ productErrorIdStrs[i]);
			int productErrorId = Integer.valueOf(productErrorIdStrs[i])
					.intValue();
			//productErrorService.deleteProductError(productErrorId);
			
			
			Result result=productErrorService.deleteProductError(productErrorId);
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

	@RequestMapping(value = "/exportProductErrorListToExcel.ef")
	public ModelAndView exportProductErrorListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductErrorListToExcel  rowsPerPageStr:"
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

		List retList = productErrorService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductErrorListExcelView view = new ProductErrorListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productErrorList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductErrorListToPDF.ef")
	public ModelAndView exportProductErrorListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductErrorListToPDF   rowsPerPageStr:"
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

		List retList = productErrorService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductErrorListItext5PDFView view = new ProductErrorListItext5PDFView(rectangle.rotate());
		
		ProductErrorListItext5PDFView view = new ProductErrorListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productErrorList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductErrorCurrentListToExcel.ef")
	public ModelAndView exportProductErrorCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductError current page  rowsPerPageStr:"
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

		PaginationSupport page = productErrorService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productErrorList", page.getItems());
		md.setView(new ProductErrorListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductErrorCurrentListToPDF.ef")
	public ModelAndView exportProductErrorCurrentListToPDF(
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
				.println(" exportproductErrorCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productErrorService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductErrorListItext5PDFView view = new ProductErrorListItext5PDFView(rectangle.rotate());
		
		ProductErrorListItext5PDFView view = new ProductErrorListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productErrorList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductErrorList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductErrorList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductErrorList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductError Controller ajaxUploadProductErrorList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductErrorListByFile(files[i]);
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
	
	
	public int uploadProductErrorListByFile(MultipartFile file) {
		logger.info("uploadproductErrorListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductErrorController ajaxUpload ProductError List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				//POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				//HSSFWorkbook wb = new HSSFWorkbook(fs);
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
			  
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadproductErrorListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductError productError = new ProductError();
						productError.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productError.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productError.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productError.setEmail(getCellFormatValue(row.getCell(3)));
						productError.setUpdateDatetime(new Date());
						productError.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productError.getCode())
								&& ! StringUtils.isBlank(productError.getNameCn())
								&& ! StringUtils.isBlank(productError.getNameEn())) {

							System.out.println("productError:" + productError.toString());
							productErrorService.addProductError(productError);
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

	
    
   @RequestMapping(value = "/productErrorEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductError(HttpServletRequest request) {
		System.out.println("ProductError controller :productErrorEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/process/productErrorEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductError productError = new ProductError();
			mv.addObject("productError",productError);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductError productError = productErrorService.getById(id);
		  mv.addObject("productError",productError);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/productErrorCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditProductErrorCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/process/productErrorEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		ProductError productError = productErrorService.getById(id);
		productError.setId(0);
		mv.addObject("productError",productError);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveProductErrorDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductErrorDetail(@Valid   ProductError productError,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductError  to update :="+productError.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productError."+fieldError.getField()+"."+fieldError.getCode();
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
    	     productError.setUpdateBy(user.getUserCode());
    	     Result validateResult=productErrorService.validateUpdate(productError);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productError.getId()<=0){
             
        	  productError.setCreateBy(user.getUserCode());
        	  
              Result result=productErrorService.addProductError(productError);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductError productErrorEdit= (ProductError)( productErrorService.getById(productError.getId()));
			String createByOrginal= productErrorEdit.getCreateBy();
			Date   creteDatetimeOrginal= productErrorEdit.getCreateDatetime();
			if(productErrorEdit.getVersion()!=productError.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productErrorEdit.setId(productError.getId());
       	          productErrorEdit.setCode(productError.getCode());
       	          productErrorEdit.setNameEn(productError.getNameEn());
       	          productErrorEdit.setNameCn(productError.getNameCn());
       	          productErrorEdit.setCreateBy(productError.getCreateBy());
       	          productErrorEdit.setUpdateBy(productError.getUpdateBy());
       	          productErrorEdit.setCreateDatetime(productError.getCreateDatetime());
       	          productErrorEdit.setUpdateDatetime(productError.getUpdateDatetime());
       	          productErrorEdit.setVersion(productError.getVersion());
       	          productErrorEdit.setProductSn(productError.getProductSn());
       	          productErrorEdit.setErrorType(productError.getErrorType());
       	          productErrorEdit.setErrorUser(productError.getErrorUser());
			
			//productErrorEdit.setCode(productError.getCode());
			//productErrorEdit.setNameCn(productError.getNameCn());
			//productErrorEdit.setNameEn(productError.getNameEn());
			
			productErrorEdit.increaseVersion();
			productErrorEdit.setUpdateDatetime(new Date());
			productErrorEdit.setUpdateBy(user.getUserCode());
			
			productErrorEdit.setCreateBy(createByOrginal);
			productErrorEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productErrorService.updateProductError( productErrorEdit);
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
