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
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.Productline;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.bas.service.ProductlineSequenceService;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.bas.service.impl.ProductlineServiceImpl;
import com.proiot.bas.view.ProductlineSequenceListExcelView;
import com.proiot.bas.view.ProductlineSequenceListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.util.constants.AppConstanst;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/bas")
public class ProductlineSequenceController extends BaseController {
	@Autowired
	private ProductlineSequenceServiceImpl productlineSequenceService;
	@Autowired
	private ProductlineServiceImpl  productlineServiceImpl;
	
	@Autowired
	private FactoryServiceImpl factoryService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	@PostConstruct
	public void register() {
		logger.debug("ProductlineSequenceController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductlineSequenceController will destory");
	}

	@RequestMapping(value = "/productlineSequenceList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
		
	    ModelAndView mv = new ModelAndView("bas/productlineSequenceList");
	    
	    List<Factory> factoryList = factoryService.getAllFactoryList();
	    //List<Productline> productlineList=productlineServiceImpl.getProductlines();
	    //mv.addObject("productlines", productlineList);
	    mv.addObject("factoryList", factoryList);
	    return mv;
		//return "bas/productlineSequenceList";
	}
	
	

	@RequestMapping(value = "/ajaxSearchProductlineSequenceList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductlineSequenceList(
			HttpServletRequest request) {
		logger.info("ProductlineSequence Controller ajaxSearch ProductlineSequence List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String productlineCode= request.getParameter("productlineCode");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = productlineSequenceService.findLikeCombindToPage(productlineCode,
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductlineSequence.ef")
	@ResponseBody
	public String ajaxUpdateProductlineSequence(HttpServletRequest request) {
		System.out.println("ProductlineSequence Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductlineSequence productlineSequence = (ProductlineSequence) (productlineSequenceService
					.getById(id));

			productlineSequence.setCode(code);
			productlineSequence.setNameCn(nameCn);
			productlineSequence.setNameEn(nameEn);
			

			productlineSequence.increaseVersion();
			productlineSequence.setUpdateDatetime(new Date());
			productlineSequenceService.updateProductlineSequence(productlineSequence);
			logger.debug("updateproductlineSequence nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productlineSequence.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductlineSequence productlineSequence = new ProductlineSequence();
			productlineSequence.setCode(code);
			productlineSequence.setNameCn(nameCn);
			productlineSequence.setNameEn(nameEn);
			productlineSequence.setVersion(1);
			productlineSequence.setUpdateDatetime(new Date());
			productlineSequence.setCreateDatetime(new Date());
			productlineSequenceService.addProductlineSequence(productlineSequence);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductlineSequencees.ef")
	@ResponseBody
	public String ajaxDeleteProductlineSequencees(HttpServletRequest request) {
		System.out
				.println("ProductlineSequence controller :ajaxDelete ProductlineSequencees.ef ");
		String productlineSequenceIdStr = request.getParameter("productlineSequenceId");
		String[] productlineSequenceIdStrs = StringUtils.split(productlineSequenceIdStr, ",");
		for (int i = 0; i < productlineSequenceIdStrs.length; i++) {
			System.out
					.println("productlineSequence controller :start delete rows  data productlineSequence:"
							+ productlineSequenceIdStrs[i]);
			int productlineSequenceId = Integer.valueOf(productlineSequenceIdStrs[i])
					.intValue();
			Result result=productlineSequenceService.deleteProductlineSequence(productlineSequenceId);
			if(!result.getResultCode().equalsIgnoreCase(Result.Success)) {
				 result.setMessage(getLocalMessage(result.getResultCode()));
			     return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		//String successStr = "0";
		//return successStr;
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@RequestMapping(value = "/exportProductlineSequenceListToExcel.ef")
	public ModelAndView exportProductlineSequenceListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductlineSequenceListToExcel  rowsPerPageStr:"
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

		List retList = productlineSequenceService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductlineSequenceListExcelView view = new ProductlineSequenceListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productlineSequenceList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductlineSequenceListToPDF.ef")
	public ModelAndView exportProductlineSequenceListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductlineSequenceListToPDF   rowsPerPageStr:"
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

		List retList = productlineSequenceService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductlineSequenceListItext5PDFView view = new ProductlineSequenceListItext5PDFView(rectangle.rotate());
		
		ProductlineSequenceListItext5PDFView view = new ProductlineSequenceListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productlineSequenceList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductlineSequenceCurrentListToExcel.ef")
	public ModelAndView exportProductlineSequenceCurrentListToExcel(
			HttpServletRequest request) {
		String productlineCode= request.getParameter("productlineCode");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductlineSequence current page  rowsPerPageStr:"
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

		PaginationSupport page = productlineSequenceService.findLikeCombindToPage(productlineCode,
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productlineSequenceList", page.getItems());
		md.setView(new ProductlineSequenceListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductlineSequenceCurrentListToPDF.ef")
	public ModelAndView exportProductlineSequenceCurrentListToPDF(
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
        String productlineCode= request.getParameter("productlineCode");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out
				.println(" exportproductlineSequenceCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productlineSequenceService.findLikeCombindToPage(productlineCode,
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductlineSequenceListItext5PDFView view = new ProductlineSequenceListItext5PDFView(rectangle.rotate());
		
		ProductlineSequenceListItext5PDFView view = new ProductlineSequenceListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productlineSequenceList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductlineSequenceList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductlineSequenceList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductlineSequenceList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductlineSequence Controller ajaxUploadProductlineSequenceList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductlineSequenceListByFile(files[i]);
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
	
	
	public int uploadProductlineSequenceListByFile(MultipartFile file) {
		logger.info("uploadproductlineSequenceListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductlineSequenceController ajaxUpload ProductlineSequence List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductlineSequenceListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductlineSequence productlineSequence = new ProductlineSequence();
						productlineSequence.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productlineSequence.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productlineSequence.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productlineSequence.setEmail(getCellFormatValue(row.getCell(3)));
						productlineSequence.setUpdateDatetime(new Date());
						productlineSequence.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productlineSequence.getCode())
								&& ! StringUtils.isBlank(productlineSequence.getNameCn())
								&& ! StringUtils.isBlank(productlineSequence.getNameEn())) {

							System.out.println("productlineSequence:" + productlineSequence.toString());
							productlineSequenceService.addProductlineSequence(productlineSequence);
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

	
    
   @RequestMapping(value = "/productlineSequenceEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductlineSequence(HttpServletRequest request) {
		System.out.println("ProductlineSequence controller :productlineSequenceEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/bas/productlineSequenceEdit");
		String idStr=  request.getParameter("id");
		List<Productline> productlineLines= productlineServiceImpl.getProductlines();
	    HashMap pmap = new HashMap();
	    for(Productline p:productlineLines ){
	    	System.out.println("pcode="+p.getCode()+","+p.getNameCn());
	    	pmap.put(p.getCode(), p.getNameCn());
	    }
	    mv.addObject("productLines",pmap);
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductlineSequence productlineSequence = new ProductlineSequence();
			mv.addObject("productlineSequence",productlineSequence);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductlineSequence productlineSequence = productlineSequenceService.getById(id);
		  
		  mv.addObject("productlineSequence",productlineSequence);
		}
		
		List configLevels= basDictDataService.getDataListByTypeCode("SEQUENCE_CONFIG_LEVELS");
		mv.addObject("configLevels",configLevels);
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveProductlineSequenceDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductlineSequenceDetail(@Valid   ProductlineSequence productlineSequence,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductlineSequence  to update :="+productlineSequence.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productlineSequence."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	  Result validateResult=productlineSequenceService.validateUpdate(productlineSequence);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productlineSequence.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  productlineSequence.setCreateBy(user.getUserCode());
        	  productlineSequence.setUpdateBy(user.getUserCode());
              Result result=productlineSequenceService.addProductlineSequence(productlineSequence);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductlineSequence productlineSequenceEdit= (ProductlineSequence)( productlineSequenceService.getById(productlineSequence.getId()));
			if(productlineSequenceEdit.getVersion()!=productlineSequence.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productlineSequenceEdit.setId(productlineSequence.getId());
       	          productlineSequenceEdit.setNameCn(productlineSequence.getNameCn());
       	          productlineSequenceEdit.setNameEn(productlineSequence.getNameEn());
       	          productlineSequenceEdit.setCreateBy(productlineSequence.getCreateBy());
       	          productlineSequenceEdit.setUpdateBy(productlineSequence.getUpdateBy());
       	          productlineSequenceEdit.setCreateDatetime(productlineSequence.getCreateDatetime());
       	          productlineSequenceEdit.setUpdateDatetime(productlineSequence.getUpdateDatetime());
       	          productlineSequenceEdit.setCode(productlineSequence.getCode());
       	          productlineSequenceEdit.setLevel(productlineSequence.getLevel());
       	          productlineSequenceEdit.setVersion(productlineSequence.getVersion());
       	          productlineSequenceEdit.setMacAddr(productlineSequence.getMacAddr());
       	          productlineSequenceEdit.setProductlineCode(productlineSequence.getProductlineCode());
			
			//productlineSequenceEdit.setCode(productlineSequence.getCode());
			//productlineSequenceEdit.setNameCn(productlineSequence.getNameCn());
			//productlineSequenceEdit.setNameEn(productlineSequence.getNameEn());
			productlineSequenceEdit.increaseVersion();
			productlineSequenceEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    productlineSequenceEdit.setUpdateBy(user.getUserCode());
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
       	    
	        Result result= productlineSequenceService.updateProductlineSequence( productlineSequenceEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
    @RequestMapping(value = "/getproductlineSquenceListByLine.ef")
	@ResponseBody 
	public List getproductlineSquenceListByProductline(HttpServletRequest request) {
    	String productlineCode= request.getParameter("productlineCode");
    	return productlineSequenceService.getAllProductlinesequenceListByLineCode(productlineCode,AppConstanst.PRODUCTLINE_SEQ_LEVEL_THIRD);
	}
    
}
