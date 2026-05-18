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
import com.proiot.bas.domain.Breaker;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.Productline;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.domain.Vstation;
import com.proiot.process.service.impl.VstationServiceImpl;
import com.proiot.bas.service.ProductlineWorkstationService;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.bas.service.impl.ProductlineServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.bas.view.ProductlineWorkstationListExcelView;
import com.proiot.bas.view.ProductlineWorkstationListItext5PDFView;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.User;
import com.proiot.util.constants.AppConstanst;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/bas")
public class ProductlineWorkstationController extends BaseController {
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	@Autowired
	private ProductlineServiceImpl  productlineService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	
	@Autowired
	private FactoryServiceImpl factoryService;
	
	@Autowired
	private ProductlineSequenceServiceImpl productlineSequenceService;

	
	@PostConstruct
	public void register() {
		logger.debug("ProductlineWorkstationController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductlineWorkstationController will destory");
	}

	@RequestMapping(value = "/productlineWorkstationList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("bas/productlineWorkstationList");
	   
	    
	    List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		mv.addObject("factoryList",factoryList);
		
		List<ProductlineSequence> seqList=productlineSequenceService.getAllProductlinesequenceListByLineCode("Y001", AppConstanst.PRODUCTLINE_SEQ_LEVEL_FIRST);
		mv.addObject("seqList",seqList) ; 
	    return mv;
		//return "bas/productlineWorkstationList";
	}
	
	@RequestMapping(value = "/getProductLineWorkstationList.ef")
	@ResponseBody
	public String getProductLineWorkstationList(HttpServletRequest request) {
		String nameCnPrefix = request.getParameter("nameCnPrefix");
		System.out.println("getProductLineWorkstationList nameCnPrefix"+nameCnPrefix);
		List<ProductlineWorkstation> productlineWorkstationList = productlineWorkstationService
				.getProductLineWorkstationListByNamecnPrefix(nameCnPrefix);
		StringBuffer bf = new StringBuffer();
		bf.append("[");
		for (int i = 0; i < productlineWorkstationList.size(); i++) {
			ProductlineWorkstation br = (ProductlineWorkstation) (productlineWorkstationList.get(i));
			System.out.println("org code=" + br.getNameCn() + ","
					+ br.getCode());
			if (i > 0)
				bf.append(",");
			bf.append(br.getNameEn());
		}
		bf.append("]");

		return JSON.toJSONString(productlineWorkstationList);
		
			
	}
	
	
	

	@RequestMapping(value = "/ajaxSearchProductlineWorkstationList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductlineWorkstationList(
			HttpServletRequest request) {
		logger.info("ProductlineWorkstation Controller ajaxSearch ProductlineWorkstation List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		
		String productlineSeqCode=request.getParameter("productlineSeqCode");
		String productlineCode=request.getParameter("productlineCode");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}
		if (StringUtils.isBlank(orderProperty)) {
			orderProperty="macAddr";
			orderAsc= "asc";
		}
		
		if (!StringUtils.isBlank(productlineCode) && productlineCode.equalsIgnoreCase("请选择")){
			productlineCode="";
		}
		
		if (!StringUtils.isBlank(productlineSeqCode) && productlineSeqCode.equalsIgnoreCase("请选择")){
			productlineSeqCode="";
		}

		PaginationSupport page = productlineWorkstationService.findLikeCombindToPage(productlineCode,
				productlineSeqCode,
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductlineWorkstation.ef")
	@ResponseBody
	public String ajaxUpdateProductlineWorkstation(HttpServletRequest request) {
		System.out.println("ProductlineWorkstation Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductlineWorkstation productlineWorkstation = (ProductlineWorkstation) (productlineWorkstationService
					.getById(id));

			productlineWorkstation.setCode(code);
			productlineWorkstation.setNameCn(nameCn);
			productlineWorkstation.setNameEn(nameEn);
			

			productlineWorkstation.increaseVersion();
			productlineWorkstation.setUpdateDatetime(new Date());
			productlineWorkstationService.updateProductlineWorkstation(productlineWorkstation);
			logger.debug("updateproductlineWorkstation nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productlineWorkstation.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductlineWorkstation productlineWorkstation = new ProductlineWorkstation();
			productlineWorkstation.setCode(code);
			productlineWorkstation.setNameCn(nameCn);
			productlineWorkstation.setNameEn(nameEn);
			productlineWorkstation.setVersion(1);
			productlineWorkstation.setUpdateDatetime(new Date());
			productlineWorkstation.setCreateDatetime(new Date());
			productlineWorkstationService.addProductlineWorkstation(productlineWorkstation);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductlineWorkstationes.ef")
	@ResponseBody
	public String ajaxDeleteProductlineWorkstationes(HttpServletRequest request) {
		System.out
				.println("ProductlineWorkstation controller :ajaxDelete ProductlineWorkstationes.ef ");
		String productlineWorkstationIdStr = request.getParameter("productlineWorkstationId");
		String[] productlineWorkstationIdStrs = StringUtils.split(productlineWorkstationIdStr, ",");
		for (int i = 0; i < productlineWorkstationIdStrs.length; i++) {
			System.out
					.println("productlineWorkstation controller :start delete rows  data productlineWorkstation:"
							+ productlineWorkstationIdStrs[i]);
			int productlineWorkstationId = Integer.valueOf(productlineWorkstationIdStrs[i])
					.intValue();
			productlineWorkstationService.deleteProductlineWorkstation(productlineWorkstationId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportProductlineWorkstationListToExcel.ef")
	public ModelAndView exportProductlineWorkstationListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductlineWorkstationListToExcel  rowsPerPageStr:"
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

		List retList = productlineWorkstationService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductlineWorkstationListExcelView view = new ProductlineWorkstationListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productlineWorkstationList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductlineWorkstationListToPDF.ef")
	public ModelAndView exportProductlineWorkstationListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductlineWorkstationListToPDF   rowsPerPageStr:"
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

		List retList = productlineWorkstationService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductlineWorkstationListItext5PDFView view = new ProductlineWorkstationListItext5PDFView(rectangle.rotate());
		
		ProductlineWorkstationListItext5PDFView view = new ProductlineWorkstationListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productlineWorkstationList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductlineWorkstationCurrentListToExcel.ef")
	public ModelAndView exportProductlineWorkstationCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductlineWorkstation current page  rowsPerPageStr:"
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

		PaginationSupport page = productlineWorkstationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productlineWorkstationList", page.getItems());
		md.setView(new ProductlineWorkstationListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductlineWorkstationCurrentListToPDF.ef")
	public ModelAndView exportProductlineWorkstationCurrentListToPDF(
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
				.println(" exportproductlineWorkstationCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productlineWorkstationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductlineWorkstationListItext5PDFView view = new ProductlineWorkstationListItext5PDFView(rectangle.rotate());
		
		ProductlineWorkstationListItext5PDFView view = new ProductlineWorkstationListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productlineWorkstationList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductlineWorkstationList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductlineWorkstationList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductlineWorkstationList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductlineWorkstation Controller ajaxUploadProductlineWorkstationList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductlineWorkstationListByFile(files[i]);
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
	
	
	public int uploadProductlineWorkstationListByFile(MultipartFile file) {
		logger.info("uploadproductlineWorkstationListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductlineWorkstationController ajaxUpload ProductlineWorkstation List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductlineWorkstationListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductlineWorkstation productlineWorkstation = new ProductlineWorkstation();
						productlineWorkstation.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productlineWorkstation.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productlineWorkstation.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productlineWorkstation.setEmail(getCellFormatValue(row.getCell(3)));
						productlineWorkstation.setUpdateDatetime(new Date());
						productlineWorkstation.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productlineWorkstation.getCode())
								&& ! StringUtils.isBlank(productlineWorkstation.getNameCn())
								&& ! StringUtils.isBlank(productlineWorkstation.getNameEn())) {

							System.out.println("productlineWorkstation:" + productlineWorkstation.toString());
							productlineWorkstationService.addProductlineWorkstation(productlineWorkstation);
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

	
    
   @RequestMapping(value = "/productlineWorkstationEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductlineWorkstation(HttpServletRequest request) {
		
		ModelAndView mv = new ModelAndView("/bas/productlineWorkstationEdit");
		String idStr=  request.getParameter("id"); 
		List<Factory> factoryList=factoryService.getAllFactoryListForAddWorkstation();
		mv.addObject("factoryList",factoryList);
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductlineWorkstation productlineWorkstation = new ProductlineWorkstation();
			mv.addObject("productlineWorkstation",productlineWorkstation);
			List<Productline> productlineList= productlineService.getProductlinesByFactory(factoryList.get(0).getCode());
			mv.addObject("productlineList",productlineList);
			List productSeqlist= productlineSequenceService.getAllProductlinesequenceListByLineCode(productlineList.get(0).getCode(),AppConstanst.PRODUCTLINE_SEQ_LEVEL_THIRD);
			mv.addObject("productlineSeqList",productSeqlist);
			
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductlineWorkstation productlineWorkstation = productlineWorkstationService.getById(id);
		  mv.addObject("productlineWorkstation",productlineWorkstation);
		  List productlineList= productlineService.getProductlinesByFactory(productlineWorkstation.getFactoryCode());
		  System.out.println("ajaxEditProductlineWorkstation getProductlinesByFactory="+productlineWorkstation.getFactoryCode());
		  System.out.println("ajaxEditProductlineWorkstation productlineList="+productlineList);
		  mv.addObject("productlineList",productlineList);
		  List productSeqlist= productlineSequenceService.getAllProductlinesequenceListByLineCode(productlineWorkstation.getProductlineCode(),AppConstanst.PRODUCTLINE_SEQ_LEVEL_THIRD);
		  mv.addObject("productlineSeqList",productSeqlist);
		}
		
		mv.addObject("platformLengthList",basDictDataService.getDataListByTypeCode("PLATFORM_LENGTH"));
		
		
		/*List<Productline> productlineLines= productlineServiceImpl.getProductlines();
	    HashMap fmap = new HashMap();
	    for(Factory p:flist ){
	    	fmap.put(p.getCode(), p.getNameCn());
	    }
	    mv.addObject("factoryList",fmap);
	    */
	    
	   
	
		return mv;
    }
    @Autowired
    VstationServiceImpl vstationService;
    @RequestMapping(value = "/ajaxSaveProductlineWorkstationDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductlineWorkstationDetail(@Valid   ProductlineWorkstation productlineWorkstation,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductlineWorkstation  to update :="+productlineWorkstation.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productlineWorkstation."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	   Result validateResult=productlineWorkstationService.validateUpdate(productlineWorkstation);
 	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
 	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
 	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
 	    }
        if( productlineWorkstation.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  productlineWorkstation.setCreateBy(user.getUserCode());
        	  productlineWorkstation.setUpdateBy(user.getUserCode());
              Result result=productlineWorkstationService.addProductlineWorkstation(productlineWorkstation);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
        	    /*Result validateResult=productlineWorkstationService.validateUpdate(productlineWorkstation);
        	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
        	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
        	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
        	    }*/
			ProductlineWorkstation productlineWorkstationEdit= (ProductlineWorkstation)( productlineWorkstationService.getById(productlineWorkstation.getId()));
			if(productlineWorkstationEdit.getVersion()!=productlineWorkstation.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productlineWorkstationEdit.setId(productlineWorkstation.getId());
       	          productlineWorkstationEdit.setNameCn(productlineWorkstation.getNameCn());
       	          productlineWorkstationEdit.setNameEn(productlineWorkstation.getNameEn());
       	          productlineWorkstationEdit.setCreateBy(productlineWorkstation.getCreateBy());
       	          productlineWorkstationEdit.setUpdateBy(productlineWorkstation.getUpdateBy());
       	          productlineWorkstationEdit.setCreateDatetime(productlineWorkstation.getCreateDatetime());
       	          productlineWorkstationEdit.setUpdateDatetime(productlineWorkstation.getUpdateDatetime());
       	          productlineWorkstationEdit.setCode(productlineWorkstation.getCode());
       	          productlineWorkstationEdit.setProductlineseqCode(productlineWorkstation.getProductlineseqCode());
       	          productlineWorkstationEdit.setVersion(productlineWorkstation.getVersion());
       	          productlineWorkstationEdit.setIsActive(productlineWorkstation.getIsActive());
       	          productlineWorkstationEdit.setHaveComputer(productlineWorkstation.getHaveComputer());
       	          productlineWorkstationEdit.setMacAddr(productlineWorkstation.getMacAddr());
       	          productlineWorkstationEdit.setProductlineCode(productlineWorkstation.getProductlineCode());
       	          productlineWorkstationEdit.setFactoryCode(productlineWorkstation.getFactoryCode());
       	          productlineWorkstationEdit.setPlatformLength(productlineWorkstation.getPlatformLength());
       	       productlineWorkstationEdit.setIpAddr(productlineWorkstation.getIpAddr());
       	       productlineWorkstationEdit.setAbsPos(productlineWorkstation.getAbsPos());
       	       
       	       System.out.println("before save productlineWorkstation.getLoadonEnable():"+productlineWorkstation.getLoadonEnable()
       	          + ","+productlineWorkstation.getLoadoffEnable());
			
       	        productlineWorkstationEdit.setLoadonEnable(productlineWorkstation.getLoadonEnable());
    	       
       	        productlineWorkstationEdit.setLoadoffEnable(productlineWorkstation.getLoadoffEnable());
 	       
			
			productlineWorkstationEdit.increaseVersion();
			productlineWorkstationEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    productlineWorkstationEdit.setUpdateBy(user.getUserCode());
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
	        Result result= productlineWorkstationService.updateProductlineWorkstation( productlineWorkstationEdit);
	        result.setMessage(result.getResultCode());
	        Vstation vstation= vstationService.findByCode(productlineWorkstationEdit.getCode());
	        if(vstation!=null) {
	        	  vstation.setWkNamecn(productlineWorkstationEdit.getNameCn());
	        	  vstationService.updateVstation(vstation);
	        }
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    @RequestMapping("/getProductLineWorkstaionAutoList.ef")
	@ResponseBody
	public String getAutoList1(HttpServletRequest request,
			HttpServletResponse response) {
		String nameCnPrefix = request.getParameter("nameCnPrefix");		
		List<ProductlineWorkstation> plwList = productlineWorkstationService
				.getplwListByNamecnPrefix(nameCnPrefix);
		StringBuffer bf = new StringBuffer();
		bf.append("[");
		for (int i = 0; i < plwList.size(); i++) {
			ProductlineWorkstation plw = (ProductlineWorkstation) (plwList.get(i));
			if (i > 0)
				bf.append(",");
			bf.append(plw.getNameEn());
		}
		bf.append("]");
		return JSON.toJSONString(plwList);
		
	}
    
    
    @RequestMapping(value = "/getWorkstationsListByFactoryAndLine.ef")
   	@ResponseBody 
   	public List getWorkstationsListByFactoryAndLine(HttpServletRequest request) {
       	String productlineCode= request.getParameter("productlineCode");
       	String  factoryCode=  request.getParameter("factoryCode");
       	return productlineWorkstationService.getWorkstationsListByFactoryAndLine(factoryCode, productlineCode);
   	}
    
}
