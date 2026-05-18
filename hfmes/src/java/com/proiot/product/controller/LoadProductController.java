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
import com.proiot.product.domain.LoadProduct;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.service.LoadProductService;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.product.view.LoadProductListExcelView;
import com.proiot.product.view.LoadProductListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/product")
public class LoadProductController extends BaseController {
	@Autowired
	private LoadProductServiceImpl loadProductService;

	@PostConstruct
	public void register() {
		logger.debug("LoadProductController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end LoadProductController will destory");
	}

	@RequestMapping(value = "/loadProductList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("product/loadProductList");
	    return mv;
		//return "product/loadProductList";
	}

	@RequestMapping(value = "/ajaxSearchLoadProductList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchLoadProductList(
			HttpServletRequest request) {
		logger.info("LoadProduct Controller ajaxSearch LoadProduct List----");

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

		PaginationSupport page = loadProductService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	@RequestMapping(value = "/findLoadProductByPlat.ef")
	@ResponseBody
	public PaginationSupport getLoadProductRecordForDebug(
			HttpServletRequest request) {
		
		System.out.println("start getLoadProductRecordForDebug in controller");
		String platformCode= request.getParameter("platformCode");
		String serialCode= request.getParameter("serialCode");
		String readOrNot= request.getParameter("readOrNot");

		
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

		PaginationSupport page = loadProductService.getLoadProductRecordForDebugToPage(
				platformCode,serialCode, readOrNot,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateLoadProduct.ef")
	@ResponseBody
	public String ajaxUpdateLoadProduct(HttpServletRequest request) {
		System.out.println("LoadProduct Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			LoadProduct loadProduct = (LoadProduct) (loadProductService
					.getById(id));

			loadProduct.setProductType(code);

			loadProduct.increaseVersion();
			loadProduct.setUpdateDatetime(new Date());
			loadProductService.updateLoadProduct(loadProduct);
			logger.debug("updateloadProduct nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ loadProduct.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			LoadProduct loadProduct = new LoadProduct();
			loadProduct.setProductType(code);
			
			loadProduct.setVersion(1);
			loadProduct.setUpdateDatetime(new Date());
			loadProduct.setCreateDatetime(new Date());
			loadProductService.addLoadProduct(loadProduct);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteLoadProductes.ef")
	@ResponseBody
	public String ajaxDeleteLoadProductes(HttpServletRequest request) {
		System.out
				.println("LoadProduct controller :ajaxDelete LoadProductes.ef ");
		String loadProductIdStr = request.getParameter("loadProductId");
		String[] loadProductIdStrs = StringUtils.split(loadProductIdStr, ",");
		for (int i = 0; i < loadProductIdStrs.length; i++) {
			System.out
					.println("loadProduct controller :start delete rows  data loadProduct:"
							+ loadProductIdStrs[i]);
			int loadProductId = Integer.valueOf(loadProductIdStrs[i])
					.intValue();
			loadProductService.deleteLoadProduct(loadProductId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportLoadProductListToExcel.ef")
	public ModelAndView exportLoadProductListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportLoadProductListToExcel  rowsPerPageStr:"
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

		List retList = loadProductService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		LoadProductListExcelView view = new LoadProductListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("loadProductList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportLoadProductListToPDF.ef")
	public ModelAndView exportLoadProductListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportLoadProductListToPDF   rowsPerPageStr:"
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

		List retList = loadProductService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :LoadProductListItext5PDFView view = new LoadProductListItext5PDFView(rectangle.rotate());
		
		LoadProductListItext5PDFView view = new LoadProductListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("loadProductList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportLoadProductCurrentListToExcel.ef")
	public ModelAndView exportLoadProductCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportloadProduct current page  rowsPerPageStr:"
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

		PaginationSupport page = loadProductService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("loadProductList", page.getItems());
		md.setView(new LoadProductListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportLoadProductCurrentListToPDF.ef")
	public ModelAndView exportLoadProductCurrentListToPDF(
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
				.println(" exportloadProductCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = loadProductService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//LoadProductListItext5PDFView view = new LoadProductListItext5PDFView(rectangle.rotate());
		
		LoadProductListItext5PDFView view = new LoadProductListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("loadProductList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadLoadProductList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadLoadProductList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadLoadProductList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("LoadProduct Controller ajaxUploadLoadProductList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadLoadProductListByFile(files[i]);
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
	
	
	public int uploadLoadProductListByFile(MultipartFile file) {
		logger.info("uploadloadProductListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("LoadProductController ajaxUpload LoadProduct List.ef- is not empty ,file name:"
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
					logger.debug("uploadloadProductListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						LoadProduct loadProduct = new LoadProduct();
						loadProduct.setProductType(trimCode(getCellFormatValue(row
								.getCell(0))));
						
						//loadProduct.setEmail(getCellFormatValue(row.getCell(3)));
						loadProduct.setUpdateDatetime(new Date());
						loadProduct.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(loadProduct.getProductType())
								) {

							System.out.println("loadProduct:" + loadProduct.toString());
							loadProductService.addLoadProduct(loadProduct);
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

	
    
   @RequestMapping(value = "/loadProductEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditLoadProduct(HttpServletRequest request) {
		System.out.println("LoadProduct controller :loadProductEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/product/loadProductEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			LoadProduct loadProduct = new LoadProduct();
			mv.addObject("loadProduct",loadProduct);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  LoadProduct loadProduct = loadProductService.getById(id);
		  mv.addObject("loadProduct",loadProduct);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveLoadProductDetail.ef")
    @ResponseBody 
    public String   ajaxSaveLoadProductDetail(@Valid   LoadProduct loadProduct,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update LoadProduct  to update :="+loadProduct.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "loadProduct."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( loadProduct.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  loadProduct.setCreateBy(user.getUserCode());
        	  loadProduct.setUpdateBy(user.getUserCode());
              Result result=loadProductService.addLoadProduct(loadProduct);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			LoadProduct loadProductEdit= (LoadProduct)( loadProductService.getById(loadProduct.getId()));
			if(loadProductEdit.getVersion()!=loadProduct.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          loadProductEdit.setId(loadProduct.getId());
       	          loadProductEdit.setContainerCode(loadProduct.getContainerCode());
       	          loadProductEdit.setCreateBy(loadProduct.getCreateBy());
       	          loadProductEdit.setUpdateBy(loadProduct.getUpdateBy());
       	          loadProductEdit.setCreateDatetime(loadProduct.getCreateDatetime());
       	          loadProductEdit.setUpdateDatetime(loadProduct.getUpdateDatetime());
       	          loadProductEdit.setVersion(loadProduct.getVersion());
       	          loadProductEdit.setProductlineCode(loadProduct.getProductlineCode());
       	          loadProductEdit.setSerialCode(loadProduct.getSerialCode());
       	          loadProductEdit.setProductType(loadProduct.getProductType());
       	          loadProductEdit.setWorkstationFlow(loadProduct.getWorkstationFlow());
       	          loadProductEdit.setTurnonsafeVoltage(loadProduct.getTurnonSafeVoltage());
       	          loadProductEdit.setTurnoffSafeVoltage(loadProduct.getTurnoffSafeVoltage());
       	          loadProductEdit.setStorageVoltage(loadProduct.getStorageVoltage());
       	          loadProductEdit.setLock(loadProduct.getLock());
       	          loadProductEdit.setRead(loadProduct.getRead());
       	          loadProductEdit.setPhrasewithstandVoltage(loadProduct.getPhrasewithstandVoltage());
       	          loadProductEdit.setGroundwithstandVoltage(loadProduct.getGroundwithstandVoltage());
       	          loadProductEdit.setPhraseDistance(loadProduct.getPhraseDistance());
       	          loadProductEdit.setUpdownDistance(loadProduct.getUpdownDistance());
       	          loadProductEdit.setDownshellDistance(loadProduct.getDownshellDistance());
       	          loadProductEdit.setArmLength(loadProduct.getArmLength());
			
			//loadProductEdit.setCode(loadProduct.getCode());
			//loadProductEdit.setNameCn(loadProduct.getNameCn());
			//loadProductEdit.setNameEn(loadProduct.getNameEn());
			loadProductEdit.increaseVersion();
			loadProductEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    loadProductEdit.setUpdateBy(user.getUserCode());
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
	        Result result= loadProductService.updateLoadProduct( loadProductEdit);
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
