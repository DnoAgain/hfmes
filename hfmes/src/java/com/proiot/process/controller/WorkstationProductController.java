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
import com.proiot.process.controller.ProductTimerecordController.Temp;
import com.proiot.process.domain.ProductTimerecord;
import com.proiot.process.domain.WorkstationMonitor;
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
import com.proiot.process.service.WorkstationProductService;
import com.proiot.process.service.impl.WorkstationProductServiceImpl;
import com.proiot.process.view.WorkstationProductListExcelView;
import com.proiot.process.view.WorkstationProductListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.util.constants.AppConstanst;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class WorkstationProductController extends BaseController {
	@Autowired
	private WorkstationProductServiceImpl workstationProductService;
	@Autowired
	private ProductlineServiceImpl  productlineService;	
	@Autowired
	private ProductlineSequenceServiceImpl productlineSequenceService;
	
	@Autowired
	private FactoryServiceImpl factoryService;
	
	@Autowired
	private ProductlineWorkstationServiceImpl ProductlineWorkstationService;
	
	@PostConstruct
	public void register() {
		logger.debug("WorkstationProductController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end WorkstationProductController will destory");
	}

	@RequestMapping(value = "/workstationProductList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/workstationProductList");
	    List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		mv.addObject("factoryList",factoryList);
	    return mv;
		//return "process/workstationProductList";
	}

	@RequestMapping(value = "/ajaxSearchWorkstationProductList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchWorkstationProductList(
			HttpServletRequest request) {
		logger.info("WorkstationProduct Controller ajaxSearch WorkstationProduct List----");

		String nameCn=request.getParameter("nameCn");
		String nameEn=request.getParameter("nameEn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		String factoryCode=request.getParameter("factoryCode");
		String productlineCode=request.getParameter("productlineCode");
		System.out.println("ajaxSearchWorkstationProductList factoryCode="+factoryCode+",productlineCode="+productlineCode);
		int startIndex = 0;
		int rowsPerPage = 20;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = workstationProductService.findLikeCombindToPage(
				code, nameCn,nameEn,factoryCode, productlineCode,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateWorkstationProduct.ef")
	@ResponseBody
	public String ajaxUpdateWorkstationProduct(HttpServletRequest request) {
		System.out.println("WorkstationProduct Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			WorkstationProduct workstationProduct = (WorkstationProduct) (workstationProductService
					.getById(id));

			workstationProduct.setCode(code);
			
			

			workstationProduct.increaseVersion();
			workstationProduct.setUpdateDatetime(new Date());
			workstationProductService.updateWorkstationProduct(workstationProduct);
			logger.debug("updateworkstationProduct nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ workstationProduct.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			WorkstationProduct workstationProduct = new WorkstationProduct();
			workstationProduct.setCode(code);
			
			workstationProduct.setVersion(1);
			workstationProduct.setUpdateDatetime(new Date());
			workstationProduct.setCreateDatetime(new Date());
			workstationProductService.addWorkstationProduct(workstationProduct);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteWorkstationProductes.ef")
	@ResponseBody
	public String ajaxDeleteWorkstationProductes(HttpServletRequest request) {
		System.out
				.println("WorkstationProduct controller :ajaxDelete WorkstationProductes.ef ");
		String workstationProductIdStr = request.getParameter("workstationProductId");
		String[] workstationProductIdStrs = StringUtils.split(workstationProductIdStr, ",");
		for (int i = 0; i < workstationProductIdStrs.length; i++) {
			System.out
					.println("workstationProduct controller :start delete rows  data workstationProduct:"
							+ workstationProductIdStrs[i]);
			int workstationProductId = Integer.valueOf(workstationProductIdStrs[i])
					.intValue();
			workstationProductService.deleteWorkstationProduct(workstationProductId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportWorkstationProductListToExcel.ef")
	public ModelAndView exportWorkstationProductListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportWorkstationProductListToExcel  rowsPerPageStr:"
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

		List retList = workstationProductService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		WorkstationProductListExcelView view = new WorkstationProductListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("workstationProductList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportWorkstationProductListToPDF.ef")
	public ModelAndView exportWorkstationProductListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportWorkstationProductListToPDF   rowsPerPageStr:"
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

		List retList = workstationProductService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :WorkstationProductListItext5PDFView view = new WorkstationProductListItext5PDFView(rectangle.rotate());
		
		WorkstationProductListItext5PDFView view = new WorkstationProductListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("workstationProductList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportWorkstationProductCurrentListToExcel.ef")
	public ModelAndView exportWorkstationProductCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportworkstationProduct current page  rowsPerPageStr:"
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

		PaginationSupport page = workstationProductService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("workstationProductList", page.getItems());
		md.setView(new WorkstationProductListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportWorkstationProductCurrentListToPDF.ef")
	public ModelAndView exportWorkstationProductCurrentListToPDF(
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
				.println(" exportworkstationProductCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = workstationProductService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//WorkstationProductListItext5PDFView view = new WorkstationProductListItext5PDFView(rectangle.rotate());
		
		WorkstationProductListItext5PDFView view = new WorkstationProductListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("workstationProductList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadWorkstationProductList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadWorkstationProductList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadWorkstationProductList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("WorkstationProduct Controller ajaxUploadWorkstationProductList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadWorkstationProductListByFile(files[i]);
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
	
	
	public int uploadWorkstationProductListByFile(MultipartFile file) {
		logger.info("uploadworkstationProductListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("WorkstationProductController ajaxUpload WorkstationProduct List.ef- is not empty ,file name:"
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
					logger.debug("uploadworkstationProductListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						WorkstationProduct workstationProduct = new WorkstationProduct();
						workstationProduct.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
					
						//workstationProduct.setEmail(getCellFormatValue(row.getCell(3)));
						workstationProduct.setUpdateDatetime(new Date());
						workstationProduct.setCreateDatetime(new Date());
						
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

	
    
   @RequestMapping(value = "/workstationProductEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditWorkstationProduct(HttpServletRequest request) {

		
		ModelAndView mv = new ModelAndView("/process/workstationProductEdit");
		String idStr=  request.getParameter("id"); 
		List<Factory> factoryList=factoryService.getAllFactoryList();
		mv.addObject("factoryList",factoryList);
		
		List<ProductlineWorkstation> plwList=ProductlineWorkstationService.getAllProductLineWorkstation();
		mv.addObject("plwList",plwList);
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			WorkstationProduct workstationProduct = new WorkstationProduct();
			mv.addObject("workstationProduct",workstationProduct);
			List<Productline> productlineList= productlineService.getProductlinesByFactory(factoryList.get(0).getCode());
			mv.addObject("productlineList",productlineList);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  WorkstationProduct workstationProduct = workstationProductService.getById(id);
		  mv.addObject("workstationProduct",workstationProduct);
		 
		  List productlineList= productlineService.getProductlinesByFactory(workstationProduct.getFactoryCode());
		 
		  System.out.println("ajaxEditWorkstationProduct workstationProduct="+workstationProduct.getFactoryCode());
		  System.out.println("ajaxEditWorkstationProduct productlineList="+productlineList);
		  mv.addObject("productlineList",productlineList);
		  
		  List productSeqlist= productlineSequenceService.getAllProductlinesequenceListByLineCode(workstationProduct.getProductlineCode(),AppConstanst.PRODUCTLINE_SEQ_LEVEL_THIRD);
		  mv.addObject("productlineSeqList",productSeqlist);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveWorkstationProductDetail.ef")
    @ResponseBody 
    public String   ajaxSaveWorkstationProductDetail(@Valid   WorkstationProduct workstationProduct,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update WorkstationProduct  to update :="+workstationProduct.toString());
    	 System.out.println("ajaxSaveWorkstationProductDetail workstationProduct"+workstationProduct);
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "workstationProduct."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( workstationProduct.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  workstationProduct.setCreateBy(user.getUserCode());
        	  workstationProduct.setUpdateBy(user.getUserCode());        	  
              Result result=workstationProductService.addWorkstationProduct(workstationProduct);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			WorkstationProduct workstationProductEdit= (WorkstationProduct)( workstationProductService.getById(workstationProduct.getId()));
			if(workstationProductEdit.getVersion()!=workstationProduct.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          workstationProductEdit.setId(workstationProduct.getId());
       	          workstationProductEdit.setCode(workstationProduct.getCode());
       	          workstationProductEdit.setCreateBy(workstationProduct.getCreateBy());
       	          workstationProductEdit.setUpdateBy(workstationProduct.getUpdateBy());
       	          workstationProductEdit.setCreateDatetime(workstationProduct.getCreateDatetime());
       	          workstationProductEdit.setUpdateDatetime(workstationProduct.getUpdateDatetime());
       	          workstationProductEdit.setVersion(workstationProduct.getVersion());
       	          workstationProductEdit.setWorkstationCode(workstationProduct.getWorkstationCode());
       	          workstationProductEdit.setFactoryCode(workstationProduct.getFactoryCode());
       	          workstationProductEdit.setProductlineCode(workstationProduct.getProductlineCode());
       	          workstationProductEdit.setArriveDatetime(workstationProduct.getArriveDatetime());
			
			//workstationProductEdit.setCode(workstationProduct.getCode());
			//workstationProductEdit.setNameCn(workstationProduct.getNameCn());
			//workstationProductEdit.setNameEn(workstationProduct.getNameEn());
			workstationProductEdit.increaseVersion();
			workstationProductEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    workstationProductEdit.setUpdateBy(user.getUserCode());
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
	        Result result= workstationProductService.updateWorkstationProduct( workstationProductEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    @RequestMapping(value = "/getWorkstationProduct.ef")
    @ResponseBody 
    public String  getAllWorkstationProduct(HttpServletRequest request) {
    	
    	List<WorkstationProduct> workstationProductList=workstationProductService.findAllProducttimerecord();
    	//System.out.println("getAllWorkstationProduct workstationProductList="+workstationProductList);
    	Vector<Temp> tempVector=new Vector<Temp>();
    	for(WorkstationProduct wsp:workstationProductList){
    		Temp temp=new Temp();
    		temp.setCode(wsp.getCode());
    		if(wsp.getCode()==null){
    			//System.out.println("code is null="+wsp.getWorkstation().getCode());
    			temp.setCode("");
    		}
    		//System.out.println("wsp.getWorkstationCode()="+wsp.getWorkstation().getCode());
    		temp.setWorkstationCode(wsp.getWorkstation().getCode());
    		tempVector.add(temp);
    	}
    	//System.out.println("getWorkstationProduct tempVector="+com.alibaba.fastjson.JSON.toJSONString(tempVector));
    	return com.alibaba.fastjson.JSON.toJSONString(tempVector);
    }
    
    @RequestMapping(value = "/getWorkstationMonitor.ef")
    @ResponseBody 
    public String  getWorkstationMonitor(HttpServletRequest request) {
    	
    	List<WorkstationMonitor> workstationProductList=workstationProductService.getWorkstationMonitor();
    	//System.out.println("getAllWorkstationProduct workstationProductList="+workstationProductList);
    	Vector<Temp> tempVector=new Vector<Temp>();
    	for(WorkstationMonitor wsp:workstationProductList){
    		Temp temp=new Temp();
    		temp.setCode(wsp.getCode());
    		if(wsp.getCode()==null){
    			//System.out.println("code is null="+wsp.getWorkstation().getCode());
    			temp.setCode("");
    		}
    		//System.out.println("wsp.getWorkstationCode()="+wsp.getWorkstation().getCode());
    		temp.setWorkstationCode(wsp.getWkcode());
    		tempVector.add(temp);
    	}
    	//System.out.println("getWorkstationProduct tempVector="+com.alibaba.fastjson.JSON.toJSONString(tempVector));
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
    
}
