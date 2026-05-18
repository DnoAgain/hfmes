package com.proiot.switchgear.controller;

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
import com.proiot.switchgear.domain.ProductBominstallationsituation;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.switchgear.service.ProductBominstallationsituationService;
import com.proiot.switchgear.service.impl.ProductBominstallationsituationServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.switchgear.view.ProductBominstallationsituationListExcelView;
import com.proiot.switchgear.view.ProductBominstallationsituationListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/switchgear")
public class ProductBominstallationsituationController extends BaseController {
	@Autowired
	private ProductBominstallationsituationServiceImpl productBominstallationsituationService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductBominstallationsituationController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductBominstallationsituationController will destory");
	}

	@RequestMapping(value = "/productBominstallationsituationList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("switchgear/productBominstallationsituationList");
	    return mv;
		//return "switchgear/productBominstallationsituationList";
	}

	@RequestMapping(value = "/ajaxSearchProductBominstallationsituationList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductBominstallationsituationList(
			HttpServletRequest request) {
		logger.info("ProductBominstallationsituation Controller ajaxSearch ProductBominstallationsituation List----");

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

		PaginationSupport page = productBominstallationsituationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductBominstallationsituation.ef")
	@ResponseBody
	public String ajaxUpdateProductBominstallationsituation(HttpServletRequest request) {
		System.out.println("ProductBominstallationsituation Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductBominstallationsituation productBominstallationsituation = (ProductBominstallationsituation) (productBominstallationsituationService
					.getById(id));

			productBominstallationsituation.setCode(code);
			productBominstallationsituation.setNameCn(nameCn);
			productBominstallationsituation.setNameEn(nameEn);
			

			productBominstallationsituation.increaseVersion();
			productBominstallationsituation.setUpdateDatetime(new Date());
			productBominstallationsituationService.updateProductBominstallationsituation(productBominstallationsituation);
			logger.debug("updateproductBominstallationsituation nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productBominstallationsituation.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductBominstallationsituation productBominstallationsituation = new ProductBominstallationsituation();
			productBominstallationsituation.setCode(code);
			productBominstallationsituation.setNameCn(nameCn);
			productBominstallationsituation.setNameEn(nameEn);
			productBominstallationsituation.setVersion(1);
			productBominstallationsituation.setUpdateDatetime(new Date());
			productBominstallationsituation.setCreateDatetime(new Date());
			productBominstallationsituationService.addProductBominstallationsituation(productBominstallationsituation);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductBominstallationsituationes.ef")
	@ResponseBody
	public String ajaxDeleteProductBominstallationsituationes(HttpServletRequest request) {
		System.out
				.println("ProductBominstallationsituation controller :ajaxDelete ProductBominstallationsituationes.ef ");
		String productBominstallationsituationIdStr = request.getParameter("productBominstallationsituationId");
		String[] productBominstallationsituationIdStrs = StringUtils.split(productBominstallationsituationIdStr, ",");
		for (int i = 0; i < productBominstallationsituationIdStrs.length; i++) {
			System.out
					.println("productBominstallationsituation controller :start delete rows  data productBominstallationsituation:"
							+ productBominstallationsituationIdStrs[i]);
			int productBominstallationsituationId = Integer.valueOf(productBominstallationsituationIdStrs[i])
					.intValue();
			//productBominstallationsituationService.deleteProductBominstallationsituation(productBominstallationsituationId);
			
			
			Result result=productBominstallationsituationService.deleteProductBominstallationsituation(productBominstallationsituationId);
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

	@RequestMapping(value = "/exportProductBominstallationsituationListToExcel.ef")
	public ModelAndView exportProductBominstallationsituationListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductBominstallationsituationListToExcel  rowsPerPageStr:"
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

		List retList = productBominstallationsituationService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductBominstallationsituationListExcelView view = new ProductBominstallationsituationListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productBominstallationsituationList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductBominstallationsituationListToPDF.ef")
	public ModelAndView exportProductBominstallationsituationListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductBominstallationsituationListToPDF   rowsPerPageStr:"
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

		List retList = productBominstallationsituationService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductBominstallationsituationListItext5PDFView view = new ProductBominstallationsituationListItext5PDFView(rectangle.rotate());
		
		ProductBominstallationsituationListItext5PDFView view = new ProductBominstallationsituationListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productBominstallationsituationList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductBominstallationsituationCurrentListToExcel.ef")
	public ModelAndView exportProductBominstallationsituationCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductBominstallationsituation current page  rowsPerPageStr:"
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

		PaginationSupport page = productBominstallationsituationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productBominstallationsituationList", page.getItems());
		md.setView(new ProductBominstallationsituationListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductBominstallationsituationCurrentListToPDF.ef")
	public ModelAndView exportProductBominstallationsituationCurrentListToPDF(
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
				.println(" exportproductBominstallationsituationCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productBominstallationsituationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductBominstallationsituationListItext5PDFView view = new ProductBominstallationsituationListItext5PDFView(rectangle.rotate());
		
		ProductBominstallationsituationListItext5PDFView view = new ProductBominstallationsituationListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productBominstallationsituationList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductBominstallationsituationList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductBominstallationsituationList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductBominstallationsituationList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductBominstallationsituation Controller ajaxUploadProductBominstallationsituationList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductBominstallationsituationListByFile(files[i]);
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
	
	
	public int uploadProductBominstallationsituationListByFile(MultipartFile file) {
		logger.info("uploadproductBominstallationsituationListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductBominstallationsituationController ajaxUpload ProductBominstallationsituation List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductBominstallationsituationListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductBominstallationsituation productBominstallationsituation = new ProductBominstallationsituation();
						productBominstallationsituation.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productBominstallationsituation.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productBominstallationsituation.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productBominstallationsituation.setEmail(getCellFormatValue(row.getCell(3)));
						productBominstallationsituation.setUpdateDatetime(new Date());
						productBominstallationsituation.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productBominstallationsituation.getCode())
								&& ! StringUtils.isBlank(productBominstallationsituation.getNameCn())
								&& ! StringUtils.isBlank(productBominstallationsituation.getNameEn())) {

							System.out.println("productBominstallationsituation:" + productBominstallationsituation.toString());
							productBominstallationsituationService.addProductBominstallationsituation(productBominstallationsituation);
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

	
    
   @RequestMapping(value = "/productBominstallationsituationEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductBominstallationsituation(HttpServletRequest request) {
		System.out.println("ProductBominstallationsituation controller :productBominstallationsituationEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/switchgear/productBominstallationsituationEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductBominstallationsituation productBominstallationsituation = new ProductBominstallationsituation();
			mv.addObject("productBominstallationsituation",productBominstallationsituation);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductBominstallationsituation productBominstallationsituation = productBominstallationsituationService.getById(id);
		  mv.addObject("productBominstallationsituation",productBominstallationsituation);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/productBominstallationsituationCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditProductBominstallationsituationCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/switchgear/productBominstallationsituationEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		ProductBominstallationsituation productBominstallationsituation = productBominstallationsituationService.getById(id);
		productBominstallationsituation.setId(0);
		mv.addObject("productBominstallationsituation",productBominstallationsituation);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveProductBominstallationsituationDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductBominstallationsituationDetail(@Valid   ProductBominstallationsituation productBominstallationsituation,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductBominstallationsituation  to update :="+productBominstallationsituation.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productBominstallationsituation."+fieldError.getField()+"."+fieldError.getCode();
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
    	     productBominstallationsituation.setUpdateBy(user.getUserCode());
    	     Result validateResult=productBominstallationsituationService.validateUpdate(productBominstallationsituation);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productBominstallationsituation.getId()<=0){
             
        	  productBominstallationsituation.setCreateBy(user.getUserCode());
        	  
              Result result=productBominstallationsituationService.addProductBominstallationsituation(productBominstallationsituation);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductBominstallationsituation productBominstallationsituationEdit= (ProductBominstallationsituation)( productBominstallationsituationService.getById(productBominstallationsituation.getId()));
			String createByOrginal= productBominstallationsituationEdit.getCreateBy();
			Date   creteDatetimeOrginal= productBominstallationsituationEdit.getCreateDatetime();
			if(productBominstallationsituationEdit.getVersion()!=productBominstallationsituation.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productBominstallationsituationEdit.setId(productBominstallationsituation.getId());
       	          productBominstallationsituationEdit.setCode(productBominstallationsituation.getCode());
       	          productBominstallationsituationEdit.setNameEn(productBominstallationsituation.getNameEn());
       	          productBominstallationsituationEdit.setNameCn(productBominstallationsituation.getNameCn());
       	          productBominstallationsituationEdit.setCreateBy(productBominstallationsituation.getCreateBy());
       	          productBominstallationsituationEdit.setUpdateBy(productBominstallationsituation.getUpdateBy());
       	          productBominstallationsituationEdit.setCreateDatetime(productBominstallationsituation.getCreateDatetime());
       	          productBominstallationsituationEdit.setUpdateDatetime(productBominstallationsituation.getUpdateDatetime());
       	          productBominstallationsituationEdit.setVersion(productBominstallationsituation.getVersion());
       	          productBominstallationsituationEdit.setInstallatecode(productBominstallationsituation.getInstallatecode());
       	          productBominstallationsituationEdit.setOline(productBominstallationsituation.getOline());
       	          productBominstallationsituationEdit.setKaiguan(productBominstallationsituation.getKaiguan());
       	          productBominstallationsituationEdit.setJigou(productBominstallationsituation.getJigou());
       	          productBominstallationsituationEdit.setTongpai(productBominstallationsituation.getTongpai());
			
			//productBominstallationsituationEdit.setCode(productBominstallationsituation.getCode());
			//productBominstallationsituationEdit.setNameCn(productBominstallationsituation.getNameCn());
			//productBominstallationsituationEdit.setNameEn(productBominstallationsituation.getNameEn());
			
			productBominstallationsituationEdit.increaseVersion();
			productBominstallationsituationEdit.setUpdateDatetime(new Date());
			productBominstallationsituationEdit.setUpdateBy(user.getUserCode());
			
			productBominstallationsituationEdit.setCreateBy(createByOrginal);
			productBominstallationsituationEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productBominstallationsituationService.updateProductBominstallationsituation( productBominstallationsituationEdit);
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
