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
import javax.servlet.http.HttpServletResponse;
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

import com.alibaba.fastjson.JSON;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.bas.domain.Productline;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.bas.service.ProductlineService;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.service.impl.ProductlineServiceImpl;
import com.proiot.bas.view.ProductlineListExcelView;
import com.proiot.bas.view.ProductlineListItext5PDFView;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;
import com.proiot.bas.domain.Factory;

@Controller
@RequestMapping(value = "/bas")
public class ProductlineController extends BaseController {
	@Autowired
	private ProductlineServiceImpl productlineService;
	
	@Autowired
	private FactoryServiceImpl factoryService;

	@PostConstruct
	public void register() {
		logger.debug("ProductlineController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductlineController will destory");
	}
    
	 
	 
	 
	@RequestMapping(value = "/productlineList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
		ModelAndView mv = new ModelAndView("bas/productlineList");
		List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		mv.addObject("factoryList",factoryList);
		return mv;
	}

	@RequestMapping(value = "/ajaxSearchProductlineList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductlineList(
			HttpServletRequest request) {
		logger.info("Productline Controller ajaxSearch Productline List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String factoryCode=request.getParameter("factoryCode");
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

		PaginationSupport page = productlineService.getListCombindToPageByLocalSQL(
				code, nameCn, nameEn, factoryCode,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductline.ef")
	@ResponseBody
	public String ajaxUpdateProductline(HttpServletRequest request) {
		System.out.println("Productline Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Productline productline = (Productline) (productlineService
					.getById(id));

			productline.setCode(code);
			productline.setNameCn(nameCn);
			productline.setNameEn(nameEn);
			

			productline.increaseVersion();
			productline.setUpdateDatetime(new Date());
			productlineService.updateProductline(productline);
			logger.debug("updateproductline nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productline.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Productline productline = new Productline();

			productline.setCode(code);
			productline.setNameCn(nameCn);
			productline.setNameEn(nameEn);
			//productline.setEmail(email);
			productline.setVersion(1);
			productline.setUpdateDatetime(new Date());
			productline.setCreateDatetime(new Date());
			productlineService.addProductline(productline);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductlinees.ef")
	@ResponseBody
	public String ajaxDeleteProductlinees(HttpServletRequest request) {
		System.out
				.println("Productline controller :ajaxDelete Productlinees.ef ");
		String productlineIdStr = request.getParameter("productlineId");
		String[] productlineIdStrs = StringUtils.split(productlineIdStr, ",");
		for (int i = 0; i < productlineIdStrs.length; i++) {
			System.out
					.println("productline controller :start delete rows  data productline:"
							+ productlineIdStrs[i]);
			int productlineId = Integer.valueOf(productlineIdStrs[i])
					.intValue();
			Result result=productlineService.deleteProductline(productlineId);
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

	@RequestMapping(value = "/exportProductlineListToExcel.ef")
	public ModelAndView exportProductlineListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductlineListToExcel  rowsPerPageStr:"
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

		List retList = productlineService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductlineListExcelView view = new ProductlineListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productlineList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductlineListToPDF.ef")
	public ModelAndView exportProductlineListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductlineListToPDF   rowsPerPageStr:"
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

		List retList = productlineService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductlineListItext5PDFView view = new ProductlineListItext5PDFView(rectangle.rotate());
		
		ProductlineListItext5PDFView view = new ProductlineListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productlineList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductlineCurrentListToExcel.ef")
	public ModelAndView exportProductlineCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductline current page  rowsPerPageStr:"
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

		PaginationSupport page = productlineService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productlineList", page.getItems());
		md.setView(new ProductlineListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductlineCurrentListToPDF.ef")
	public ModelAndView exportProductlineCurrentListToPDF(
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
				.println(" exportproductlineCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productlineService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductlineListItext5PDFView view = new ProductlineListItext5PDFView(rectangle.rotate());
		
		ProductlineListItext5PDFView view = new ProductlineListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productlineList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductlineList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductlineList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductlineList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Productline Controller ajaxUploadProductlineList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductlineListByFile(files[i]);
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
	
	
	public int uploadProductlineListByFile(MultipartFile file) {
		logger.info("uploadproductlineListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductlineController ajaxUpload Productline List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductlineListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Productline productline = new Productline();
						productline.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productline.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productline.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productline.setEmail(getCellFormatValue(row.getCell(3)));
						productline.setUpdateDatetime(new Date());
						productline.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productline.getCode())
								&& ! StringUtils.isBlank(productline.getNameCn())
								&& ! StringUtils.isBlank(productline.getNameEn())) {

							System.out.println("productline:" + productline.toString());
							productlineService.addProductline(productline);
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

	
    
   @RequestMapping(value = "/productlineEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductline(HttpServletRequest request) {
		System.out.println("Productline controller :productlineEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/bas/productlineEdit");
		String idStr=  request.getParameter("id"); 
		
		
		List<Factory> factoryList=factoryService.getAllFactoryList();
		mv.addObject("factoryList",factoryList);
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Productline productline = new Productline();
			mv.addObject("productline",productline);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Productline productline = productlineService.getById(id);
		  mv.addObject("productline",productline);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveProductlineDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductlineDetail(@Valid   Productline productline,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Productline  to update :="+productline.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productline."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	    Result validateResult=productlineService.validateUpdate(productline);
  	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
  	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
  	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
  	    }
        if( productline.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  productline.setCreateBy(user.getUserCode());
        	  productline.setUpdateBy(user.getUserCode());
              Result result=productlineService.addProductline(productline);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Productline productlineEdit= (Productline)( productlineService.getById(productline.getId()));
			if(productlineEdit.getVersion()!=productline.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			productlineEdit.setCode(productline.getCode());
			productlineEdit.setNameCn(productline.getNameCn());
			productlineEdit.setNameEn(productline.getNameEn());
			//System.out.println("ajaxSaveProductlineDetail.ef update factory code="+productline.getFactoryCode());
			productlineEdit.setFactoryCode(productline.getFactoryCode());
			productlineEdit.increaseVersion();
			productlineEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    productlineEdit.setUpdateBy(user.getUserCode());
	        Result result= productlineService.updateProductline( productlineEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    @RequestMapping(value = "/getproductlineByFactory.ef")
   	@ResponseBody 
   	public List ajaxSearchProductlineSequenceList(HttpServletRequest request) {
    	String factoryCode= request.getParameter("factoryCode");
       	
       	return productlineService.getProductlinesByFactory(factoryCode);
   	}
    
    @RequestMapping("/getProductLineOrgAutoList.ef")
	@ResponseBody
	public String getAutoList1(HttpServletRequest request,
			HttpServletResponse response) {

		String nameCnPrefix = request.getParameter("nameCnPrefix");		
		List<Productline> plList = productlineService
				.getplListByNamecnPrefix(nameCnPrefix);
		StringBuffer bf = new StringBuffer();
		bf.append("[");
		for (int i = 0; i < plList.size(); i++) {
			Productline org = (Productline) (plList.get(i));
			if (i > 0)
				bf.append(",");
			bf.append(org.getNameEn());
		}
		bf.append("]");

		return JSON.toJSONString(plList);
		
	}
    
}
