package com.proiot.qc.controller;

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
import com.proiot.qc.domain.BreakerBreakinTest;
import com.proiot.qc.domain.BreakerCharactersTest;
import com.proiot.qc.domain.BreakerFinalTest;
import com.proiot.qc.domain.ProductTestHead;
import com.proiot.bas.domain.BasDictType;
import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.product.service.ProductPlanDetailOutputService;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.qc.service.ProductTestHeadService;
import com.proiot.qc.service.impl.BreakerBreakinTestServiceImpl;
import com.proiot.qc.service.impl.BreakerCharactersTestServiceImpl;
import com.proiot.qc.service.impl.BreakerFinalTestServiceImpl;
import com.proiot.qc.service.impl.BreakerWithstandvoltageTestServiceImpl;
import com.proiot.qc.service.impl.GYPuller;
import com.proiot.qc.service.impl.ProductTestHeadServiceImpl;
import com.proiot.qc.view.ProductTestHeadListExcelView;
import com.proiot.qc.view.ProductTestHeadListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class ProductTestHeadController extends BaseController {
	@Autowired
	private ProductTestHeadServiceImpl productTestHeadService;
	
	@Autowired
	private BreakerCharactersTestServiceImpl charactersTestService;
	
	@Autowired
	private BreakerFinalTestServiceImpl finalTestService;
	
	@Autowired
	private BreakerWithstandvoltageTestServiceImpl withstandvoltageTestService;
	
	@Autowired
	private BreakerBreakinTestServiceImpl breakinTestService;

	@Autowired
	private ProductPlanDetailOutputServiceImpl productPlanDetailOutputService;
	
	
	@Autowired
	private BasDictTypeServiceImpl basDictTypeService;
	
	@Autowired
	private GYPuller gyPullService;
	@PostConstruct
	public void register() {
		logger.debug("ProductTestHeadController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductTestHeadController will destory");
	}

	@RequestMapping(value = "/productTestHeadList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/productTestHeadList");
	    return mv;
		//return "qc/productTestHeadList";
	}

	@RequestMapping(value = "/ajaxSearchProductTestHeadList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductTestHeadList(
			HttpServletRequest request) {
		logger.info("ProductTestHead Controller ajaxSearch ProductTestHead List----");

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

		PaginationSupport page = productTestHeadService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductTestHead.ef")
	@ResponseBody
	public String ajaxUpdateProductTestHead(HttpServletRequest request) {
		System.out.println("ProductTestHead Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductTestHead productTestHead = (ProductTestHead) (productTestHeadService
					.getById(id));

			productTestHead.setCode(code);
			productTestHead.setNameCn(nameCn);
			productTestHead.setNameEn(nameEn);
			

			productTestHead.increaseVersion();
			productTestHead.setUpdateDatetime(new Date());
			productTestHeadService.updateProductTestHead(productTestHead);
			logger.debug("updateproductTestHead nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productTestHead.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductTestHead productTestHead = new ProductTestHead();
			productTestHead.setCode(code);
			productTestHead.setNameCn(nameCn);
			productTestHead.setNameEn(nameEn);
			productTestHead.setVersion(1);
			productTestHead.setUpdateDatetime(new Date());
			productTestHead.setCreateDatetime(new Date());
			productTestHeadService.addProductTestHead(productTestHead);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductTestHeades.ef")
	@ResponseBody
	public String ajaxDeleteProductTestHeades(HttpServletRequest request) {
		System.out
				.println("ProductTestHead controller :ajaxDelete ProductTestHeades.ef ");
		String productTestHeadIdStr = request.getParameter("productTestHeadId");
		String[] productTestHeadIdStrs = StringUtils.split(productTestHeadIdStr, ",");
		for (int i = 0; i < productTestHeadIdStrs.length; i++) {
			System.out
					.println("productTestHead controller :start delete rows  data productTestHead:"
							+ productTestHeadIdStrs[i]);
			int productTestHeadId = Integer.valueOf(productTestHeadIdStrs[i])
					.intValue();
			productTestHeadService.deleteProductTestHead(productTestHeadId);
		}
		String successStr = "0";
		return successStr;

	}
	
	
	
	
	
	
	
	
	
	 

	@RequestMapping(value = "/exportProductTestHeadListToExcel.ef")
	public ModelAndView exportProductTestHeadListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductTestHeadListToExcel  rowsPerPageStr:"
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

		List retList = productTestHeadService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductTestHeadListExcelView view = new ProductTestHeadListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productTestHeadList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductTestHeadListToPDF.ef")
	public ModelAndView exportProductTestHeadListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductTestHeadListToPDF   rowsPerPageStr:"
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

		List retList = productTestHeadService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductTestHeadListItext5PDFView view = new ProductTestHeadListItext5PDFView(rectangle.rotate());
		
		ProductTestHeadListItext5PDFView view = new ProductTestHeadListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productTestHeadList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductTestHeadCurrentListToExcel.ef")
	public ModelAndView exportProductTestHeadCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductTestHead current page  rowsPerPageStr:"
				+ rowsPerPageStr );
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

		PaginationSupport page = productTestHeadService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productTestHeadList", page.getItems());
		md.setView(new ProductTestHeadListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductTestHeadCurrentListToPDF.ef")
	public ModelAndView exportProductTestHeadCurrentListToPDF(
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
				.println(" exportproductTestHeadCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productTestHeadService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductTestHeadListItext5PDFView view = new ProductTestHeadListItext5PDFView(rectangle.rotate());
		
		ProductTestHeadListItext5PDFView view = new ProductTestHeadListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productTestHeadList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductTestHeadList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductTestHeadList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductTestHeadList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductTestHead Controller ajaxUploadProductTestHeadList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductTestHeadListByFile(files[i]);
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
	
	
	public int uploadProductTestHeadListByFile(MultipartFile file) {
		logger.info("uploadproductTestHeadListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductTestHeadController ajaxUpload ProductTestHead List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductTestHeadListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductTestHead productTestHead = new ProductTestHead();
						productTestHead.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productTestHead.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productTestHead.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productTestHead.setEmail(getCellFormatValue(row.getCell(3)));
						productTestHead.setUpdateDatetime(new Date());
						productTestHead.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productTestHead.getCode())
								&& ! StringUtils.isBlank(productTestHead.getNameCn())
								&& ! StringUtils.isBlank(productTestHead.getNameEn())) {

							System.out.println("productTestHead:" + productTestHead.toString());
							productTestHeadService.addProductTestHead(productTestHead);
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

	
    
   @RequestMapping(value = "/productTestHeadEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductTestHead(HttpServletRequest request) {
		System.out.println("ProductTestHead controller :productTestHeadEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/productTestHeadEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductTestHead productTestHead = new ProductTestHead();
			mv.addObject("productTestHead",productTestHead);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductTestHead productTestHead = productTestHeadService.getById(id);
		  mv.addObject("productTestHead",productTestHead);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveProductTestHeadDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductTestHeadDetail(@Valid   ProductTestHead productTestHead,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductTestHead  to update :="+productTestHead.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productTestHead."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( productTestHead.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  productTestHead.setCreateBy(user.getUserCode());
        	  productTestHead.setUpdateBy(user.getUserCode());
              Result result=productTestHeadService.addProductTestHead(productTestHead);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductTestHead productTestHeadEdit= (ProductTestHead)( productTestHeadService.getById(productTestHead.getId()));
			if(productTestHeadEdit.getVersion()!=productTestHead.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productTestHeadEdit.setCode(productTestHead.getCode());
       	          productTestHeadEdit.setNameCn(productTestHead.getNameCn());
       	          productTestHeadEdit.setNameEn(productTestHead.getNameEn());
       	          productTestHeadEdit.setCreateBy(productTestHead.getCreateBy());
       	          productTestHeadEdit.setUpdateBy(productTestHead.getUpdateBy());
       	          productTestHeadEdit.setCreateDatetime(productTestHead.getCreateDatetime());
       	          productTestHeadEdit.setUpdateDatetime(productTestHead.getUpdateDatetime());
       	          productTestHeadEdit.setVersion(productTestHead.getVersion());
       	          productTestHeadEdit.setTestType(productTestHead.getTestType());
       	          productTestHeadEdit.setStartTime(productTestHead.getStartTime());
       	          productTestHeadEdit.setEndTime(productTestHead.getEndTime());
       	          productTestHeadEdit.setResult(productTestHead.getResult());
       	          productTestHeadEdit.setId(productTestHead.getId());
       	          productTestHeadEdit.setWorkstationCode(productTestHead.getWorkstationCode());
       	          productTestHeadEdit.setRecordId(productTestHead.getRecordId());
			
			//productTestHeadEdit.setCode(productTestHead.getCode());
			//productTestHeadEdit.setNameCn(productTestHead.getNameCn());
			//productTestHeadEdit.setNameEn(productTestHead.getNameEn());
			productTestHeadEdit.increaseVersion();
			productTestHeadEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    productTestHeadEdit.setUpdateBy(user.getUserCode());
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
	        Result result= productTestHeadService.updateProductTestHead( productTestHeadEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    
    @RequestMapping(value = "/regGetQCData.ef")
    @ResponseBody 
    public ModelAndView   readyToDeleteInstall(HttpServletRequest request) {
    	 ModelAndView mv = new ModelAndView("qc/regGetQCData");	    
 	    return mv;
    }
    
    @RequestMapping(value = "/pullQCData.ef")
    @ResponseBody 
    public String   pullQCData(HttpServletRequest request) {
    	String planDeatilIdStr= request.getParameter("planDetailId");
    	String serialCode=request.getParameter("serialCode");
    	if(serialCode!=null){
    	    gyPullService.getTestResultByCode(serialCode);
    	}
    	
    	Result result= new Result();
    	result.setResultCode(Result.Success);
    	result.setMessage(getLocalMessage(result.getResultCode()));
    	return com.alibaba.fastjson.JSON.toJSONString(result);  
    }
    
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
