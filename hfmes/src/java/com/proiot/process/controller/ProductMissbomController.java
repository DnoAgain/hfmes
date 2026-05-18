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
import com.proiot.process.domain.ProductMissbom;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.ProductMissbomService;
import com.proiot.process.service.impl.ProductMissbomServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.process.view.ProductMissbomListExcelView;
import com.proiot.process.view.ProductMissbomListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class ProductMissbomController extends BaseController {
	@Autowired
	private ProductMissbomServiceImpl productMissbomService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductMissbomController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductMissbomController will destory");
	}

	@RequestMapping(value = "/productMissbomList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/productMissbomList");
	    return mv;
		//return "process/productMissbomList";
	}

	@RequestMapping(value = "/ajaxSearchProductMissbomList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductMissbomList(
			HttpServletRequest request) {
		logger.info("ProductMissbom Controller ajaxSearch ProductMissbom List----");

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

		PaginationSupport page = productMissbomService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductMissbom.ef")
	@ResponseBody
	public String ajaxUpdateProductMissbom(HttpServletRequest request) {
		System.out.println("ProductMissbom Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductMissbom productMissbom = (ProductMissbom) (productMissbomService
					.getById(id));

			productMissbom.setCode(code);
			productMissbom.setNameCn(nameCn);
			productMissbom.setNameEn(nameEn);
			

			productMissbom.increaseVersion();
			productMissbom.setUpdateDatetime(new Date());
			productMissbomService.updateProductMissbom(productMissbom);
			logger.debug("updateproductMissbom nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productMissbom.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductMissbom productMissbom = new ProductMissbom();
			productMissbom.setCode(code);
			productMissbom.setNameCn(nameCn);
			productMissbom.setNameEn(nameEn);
			productMissbom.setVersion(1);
			productMissbom.setUpdateDatetime(new Date());
			productMissbom.setCreateDatetime(new Date());
			productMissbomService.addProductMissbom(productMissbom);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductMissbomes.ef")
	@ResponseBody
	public String ajaxDeleteProductMissbomes(HttpServletRequest request) {
		System.out
				.println("ProductMissbom controller :ajaxDelete ProductMissbomes.ef ");
		String productMissbomIdStr = request.getParameter("productMissbomId");
		String[] productMissbomIdStrs = StringUtils.split(productMissbomIdStr, ",");
		for (int i = 0; i < productMissbomIdStrs.length; i++) {
			System.out
					.println("productMissbom controller :start delete rows  data productMissbom:"
							+ productMissbomIdStrs[i]);
			int productMissbomId = Integer.valueOf(productMissbomIdStrs[i])
					.intValue();
			//productMissbomService.deleteProductMissbom(productMissbomId);
			
			
			Result result=productMissbomService.deleteProductMissbom(productMissbomId);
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

	@RequestMapping(value = "/exportProductMissbomListToExcel.ef")
	public ModelAndView exportProductMissbomListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductMissbomListToExcel  rowsPerPageStr:"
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

		List retList = productMissbomService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductMissbomListExcelView view = new ProductMissbomListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productMissbomList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductMissbomListToPDF.ef")
	public ModelAndView exportProductMissbomListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductMissbomListToPDF   rowsPerPageStr:"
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

		List retList = productMissbomService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductMissbomListItext5PDFView view = new ProductMissbomListItext5PDFView(rectangle.rotate());
		
		ProductMissbomListItext5PDFView view = new ProductMissbomListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productMissbomList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductMissbomCurrentListToExcel.ef")
	public ModelAndView exportProductMissbomCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductMissbom current page  rowsPerPageStr:"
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

		PaginationSupport page = productMissbomService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productMissbomList", page.getItems());
		md.setView(new ProductMissbomListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductMissbomCurrentListToPDF.ef")
	public ModelAndView exportProductMissbomCurrentListToPDF(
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
				.println(" exportproductMissbomCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productMissbomService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductMissbomListItext5PDFView view = new ProductMissbomListItext5PDFView(rectangle.rotate());
		
		ProductMissbomListItext5PDFView view = new ProductMissbomListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productMissbomList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductMissbomList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductMissbomList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductMissbomList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductMissbom Controller ajaxUploadProductMissbomList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductMissbomListByFile(files[i]);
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
	
	
	public int uploadProductMissbomListByFile(MultipartFile file) {
		logger.info("uploadproductMissbomListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductMissbomController ajaxUpload ProductMissbom List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductMissbomListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductMissbom productMissbom = new ProductMissbom();
						productMissbom.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productMissbom.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productMissbom.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productMissbom.setEmail(getCellFormatValue(row.getCell(3)));
						productMissbom.setUpdateDatetime(new Date());
						productMissbom.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productMissbom.getCode())
								&& ! StringUtils.isBlank(productMissbom.getNameCn())
								&& ! StringUtils.isBlank(productMissbom.getNameEn())) {

							System.out.println("productMissbom:" + productMissbom.toString());
							productMissbomService.addProductMissbom(productMissbom);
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

	
    
   @RequestMapping(value = "/productMissbomEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductMissbom(HttpServletRequest request) {
		System.out.println("ProductMissbom controller :productMissbomEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/process/productMissbomEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductMissbom productMissbom = new ProductMissbom();
			mv.addObject("productMissbom",productMissbom);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductMissbom productMissbom = productMissbomService.getById(id);
		  mv.addObject("productMissbom",productMissbom);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/productMissbomCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditProductMissbomCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/process/productMissbomEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		ProductMissbom productMissbom = productMissbomService.getById(id);
		productMissbom.setId(0);
		mv.addObject("productMissbom",productMissbom);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveProductMissbomDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductMissbomDetail(@Valid   ProductMissbom productMissbom,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductMissbom  to update :="+productMissbom.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productMissbom."+fieldError.getField()+"."+fieldError.getCode();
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
    	     productMissbom.setUpdateBy(user.getUserCode());
    	     Result validateResult=productMissbomService.validateUpdate(productMissbom);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productMissbom.getId()<=0){
             
        	  productMissbom.setCreateBy(user.getUserCode());
        	  
              Result result=productMissbomService.addProductMissbom(productMissbom);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductMissbom productMissbomEdit= (ProductMissbom)( productMissbomService.getById(productMissbom.getId()));
			String createByOrginal= productMissbomEdit.getCreateBy();
			Date   creteDatetimeOrginal= productMissbomEdit.getCreateDatetime();
			if(productMissbomEdit.getVersion()!=productMissbom.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productMissbomEdit.setId(productMissbom.getId());
       	          productMissbomEdit.setCode(productMissbom.getCode());
       	          productMissbomEdit.setNameCn(productMissbom.getNameCn());
       	          productMissbomEdit.setNameEn(productMissbom.getNameEn());
       	          productMissbomEdit.setCreateBy(productMissbom.getCreateBy());
       	          productMissbomEdit.setUpdateBy(productMissbom.getUpdateBy());
       	          productMissbomEdit.setCreateDatetime(productMissbom.getCreateDatetime());
       	          productMissbomEdit.setUpdateDatetime(productMissbom.getUpdateDatetime());
       	          productMissbomEdit.setVersion(productMissbom.getVersion());
       	          productMissbomEdit.setProductSeqcode(productMissbom.getProductSeqcode());
       	          productMissbomEdit.setMissbom(productMissbom.getMissbom());
       	          productMissbomEdit.setNeedbom(productMissbom.getNeedbom());
       	          productMissbomEdit.setRegistrant(productMissbom.getRegistrant());
			
			//productMissbomEdit.setCode(productMissbom.getCode());
			//productMissbomEdit.setNameCn(productMissbom.getNameCn());
			//productMissbomEdit.setNameEn(productMissbom.getNameEn());
			
			productMissbomEdit.increaseVersion();
			productMissbomEdit.setUpdateDatetime(new Date());
			productMissbomEdit.setUpdateBy(user.getUserCode());
			
			productMissbomEdit.setCreateBy(createByOrginal);
			productMissbomEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productMissbomService.updateProductMissbom( productMissbomEdit);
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
