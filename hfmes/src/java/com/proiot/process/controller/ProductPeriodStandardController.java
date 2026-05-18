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
import com.proiot.process.domain.ProductPeriodStandard;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.ProductPeriodStandardService;
import com.proiot.process.service.impl.ProductPeriodStandardServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.process.view.ProductPeriodStandardListExcelView;
import com.proiot.process.view.ProductPeriodStandardListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/productperiodstandard")
public class ProductPeriodStandardController extends BaseController {
	@Autowired
	private ProductPeriodStandardServiceImpl productPeriodStandardService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductPeriodStandardController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductPeriodStandardController will destory");
	}

	@RequestMapping(value = "/productPeriodStandardList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("productperiodstandard/productPeriodStandardList");
	    return mv;
		//return "productperiodstandard/productPeriodStandardList";
	}

	@RequestMapping(value = "/ajaxSearchProductPeriodStandardList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductPeriodStandardList(
			HttpServletRequest request) {
		logger.info("ProductPeriodStandard Controller ajaxSearch ProductPeriodStandard List----");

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

		PaginationSupport page = productPeriodStandardService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductPeriodStandard.ef")
	@ResponseBody
	public String ajaxUpdateProductPeriodStandard(HttpServletRequest request) {
		System.out.println("ProductPeriodStandard Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductPeriodStandard productPeriodStandard = (ProductPeriodStandard) (productPeriodStandardService
					.getById(id));

			productPeriodStandard.setCode(code);
			productPeriodStandard.setNameCn(nameCn);
			productPeriodStandard.setNameEn(nameEn);
			

			productPeriodStandard.increaseVersion();
			productPeriodStandard.setUpdateDatetime(new Date());
			productPeriodStandardService.updateProductPeriodStandard(productPeriodStandard);
			logger.debug("updateproductPeriodStandard nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productPeriodStandard.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductPeriodStandard productPeriodStandard = new ProductPeriodStandard();
			productPeriodStandard.setCode(code);
			productPeriodStandard.setNameCn(nameCn);
			productPeriodStandard.setNameEn(nameEn);
			productPeriodStandard.setVersion(1);
			productPeriodStandard.setUpdateDatetime(new Date());
			productPeriodStandard.setCreateDatetime(new Date());
			productPeriodStandardService.addProductPeriodStandard(productPeriodStandard);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductPeriodStandardes.ef")
	@ResponseBody
	public String ajaxDeleteProductPeriodStandardes(HttpServletRequest request) {
		System.out
				.println("ProductPeriodStandard controller :ajaxDelete ProductPeriodStandardes.ef ");
		String productPeriodStandardIdStr = request.getParameter("productPeriodStandardId");
		String[] productPeriodStandardIdStrs = StringUtils.split(productPeriodStandardIdStr, ",");
		for (int i = 0; i < productPeriodStandardIdStrs.length; i++) {
			System.out
					.println("productPeriodStandard controller :start delete rows  data productPeriodStandard:"
							+ productPeriodStandardIdStrs[i]);
			int productPeriodStandardId = Integer.valueOf(productPeriodStandardIdStrs[i])
					.intValue();
			//productPeriodStandardService.deleteProductPeriodStandard(productPeriodStandardId);
			
			
			Result result=productPeriodStandardService.deleteProductPeriodStandard(productPeriodStandardId);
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

	@RequestMapping(value = "/exportProductPeriodStandardListToExcel.ef")
	public ModelAndView exportProductPeriodStandardListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductPeriodStandardListToExcel  rowsPerPageStr:"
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

		List retList = productPeriodStandardService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductPeriodStandardListExcelView view = new ProductPeriodStandardListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productPeriodStandardList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductPeriodStandardListToPDF.ef")
	public ModelAndView exportProductPeriodStandardListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductPeriodStandardListToPDF   rowsPerPageStr:"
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

		List retList = productPeriodStandardService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductPeriodStandardListItext5PDFView view = new ProductPeriodStandardListItext5PDFView(rectangle.rotate());
		
		ProductPeriodStandardListItext5PDFView view = new ProductPeriodStandardListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productPeriodStandardList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductPeriodStandardCurrentListToExcel.ef")
	public ModelAndView exportProductPeriodStandardCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductPeriodStandard current page  rowsPerPageStr:"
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

		PaginationSupport page = productPeriodStandardService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productPeriodStandardList", page.getItems());
		md.setView(new ProductPeriodStandardListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductPeriodStandardCurrentListToPDF.ef")
	public ModelAndView exportProductPeriodStandardCurrentListToPDF(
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
				.println(" exportproductPeriodStandardCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productPeriodStandardService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductPeriodStandardListItext5PDFView view = new ProductPeriodStandardListItext5PDFView(rectangle.rotate());
		
		ProductPeriodStandardListItext5PDFView view = new ProductPeriodStandardListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productPeriodStandardList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductPeriodStandardList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductPeriodStandardList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductPeriodStandardList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductPeriodStandard Controller ajaxUploadProductPeriodStandardList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductPeriodStandardListByFile(files[i]);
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
	
	
	public int uploadProductPeriodStandardListByFile(MultipartFile file) {
		logger.info("uploadproductPeriodStandardListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductPeriodStandardController ajaxUpload ProductPeriodStandard List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductPeriodStandardListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductPeriodStandard productPeriodStandard = new ProductPeriodStandard();
						productPeriodStandard.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productPeriodStandard.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productPeriodStandard.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productPeriodStandard.setEmail(getCellFormatValue(row.getCell(3)));
						productPeriodStandard.setUpdateDatetime(new Date());
						productPeriodStandard.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productPeriodStandard.getCode())
								&& ! StringUtils.isBlank(productPeriodStandard.getNameCn())
								&& ! StringUtils.isBlank(productPeriodStandard.getNameEn())) {

							System.out.println("productPeriodStandard:" + productPeriodStandard.toString());
							productPeriodStandardService.addProductPeriodStandard(productPeriodStandard);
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

	
    
   @RequestMapping(value = "/productPeriodStandardEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductPeriodStandard(HttpServletRequest request) {
		System.out.println("ProductPeriodStandard controller :productPeriodStandardEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/productperiodstandard/productPeriodStandardEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductPeriodStandard productPeriodStandard = new ProductPeriodStandard();
			mv.addObject("productPeriodStandard",productPeriodStandard);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductPeriodStandard productPeriodStandard = productPeriodStandardService.getById(id);
		  mv.addObject("productPeriodStandard",productPeriodStandard);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/productPeriodStandardCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditProductPeriodStandardCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/productperiodstandard/productPeriodStandardEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		ProductPeriodStandard productPeriodStandard = productPeriodStandardService.getById(id);
		productPeriodStandard.setId(0);
		mv.addObject("productPeriodStandard",productPeriodStandard);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveProductPeriodStandardDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductPeriodStandardDetail(@Valid   ProductPeriodStandard productPeriodStandard,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductPeriodStandard  to update :="+productPeriodStandard.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productPeriodStandard."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage("errorperiodstander"));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	     User user= (User)(request.getSession().getAttribute("user"));
    	     productPeriodStandard.setUpdateBy(user.getUserCode());
    	     Result validateResult=productPeriodStandardService.validateUpdate(productPeriodStandard);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productPeriodStandard.getId()<=0){
             
        	  productPeriodStandard.setCreateBy(user.getUserCode());
        	  
              Result result=productPeriodStandardService.addProductPeriodStandard(productPeriodStandard);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductPeriodStandard productPeriodStandardEdit= (ProductPeriodStandard)( productPeriodStandardService.getById(productPeriodStandard.getId()));
			String createByOrginal= productPeriodStandardEdit.getCreateBy();
			Date   creteDatetimeOrginal= productPeriodStandardEdit.getCreateDatetime();
			if(productPeriodStandardEdit.getVersion()!=productPeriodStandard.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productPeriodStandardEdit.setId(productPeriodStandard.getId());
       	          productPeriodStandardEdit.setCode(productPeriodStandard.getCode());
       	          productPeriodStandardEdit.setNameCn(productPeriodStandard.getNameCn());
       	          productPeriodStandardEdit.setNameEn(productPeriodStandard.getNameEn());
       	          productPeriodStandardEdit.setCreateBy(productPeriodStandard.getCreateBy());
       	          productPeriodStandardEdit.setUpdateBy(productPeriodStandard.getUpdateBy());
       	          productPeriodStandardEdit.setCreateDatetime(productPeriodStandard.getCreateDatetime());
       	          productPeriodStandardEdit.setUpdateDatetime(productPeriodStandard.getUpdateDatetime());
       	          productPeriodStandardEdit.setVersion(productPeriodStandard.getVersion());
       	          productPeriodStandardEdit.setProductCode(productPeriodStandard.getProductCode());
       	          productPeriodStandardEdit.setProductSeqcode(productPeriodStandard.getProductSeqcode());
       	          productPeriodStandardEdit.setTimePeriod(productPeriodStandard.getTimePeriod());
			
			//productPeriodStandardEdit.setCode(productPeriodStandard.getCode());
			//productPeriodStandardEdit.setNameCn(productPeriodStandard.getNameCn());
			//productPeriodStandardEdit.setNameEn(productPeriodStandard.getNameEn());
			
			productPeriodStandardEdit.increaseVersion();
			productPeriodStandardEdit.setUpdateDatetime(new Date());
			productPeriodStandardEdit.setUpdateBy(user.getUserCode());
			
			productPeriodStandardEdit.setCreateBy(createByOrginal);
			productPeriodStandardEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productPeriodStandardService.updateProductPeriodStandard( productPeriodStandardEdit);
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
