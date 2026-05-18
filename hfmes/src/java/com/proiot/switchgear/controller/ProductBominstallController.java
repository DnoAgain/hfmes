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
import com.proiot.switchgear.domain.ProductBominstall;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.switchgear.service.ProductBominstallService;
import com.proiot.switchgear.service.impl.ProductBominstallServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.switchgear.view.ProductBominstallListExcelView;
import com.proiot.switchgear.view.ProductBominstallListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/switchgear")
public class ProductBominstallController extends BaseController {
	@Autowired
	private ProductBominstallServiceImpl productBominstallService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductBominstallController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductBominstallController will destory");
	}

	@RequestMapping(value = "/productBominstallList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("switchgear/productBominstallList");
	    return mv;
		//return "switchgear/productBominstallList";
	}

	@RequestMapping(value = "/ajaxSearchProductBominstallList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductBominstallList(
			HttpServletRequest request) {
		logger.info("ProductBominstall Controller ajaxSearch ProductBominstall List----");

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

		PaginationSupport page = productBominstallService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductBominstall.ef")
	@ResponseBody
	public String ajaxUpdateProductBominstall(HttpServletRequest request) {
		System.out.println("ProductBominstall Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductBominstall productBominstall = (ProductBominstall) (productBominstallService
					.getById(id));

			productBominstall.setCode(code);
			productBominstall.setNameCn(nameCn);
			productBominstall.setNameEn(nameEn);
			

			productBominstall.increaseVersion();
			productBominstall.setUpdateDatetime(new Date());
			productBominstallService.updateProductBominstall(productBominstall);
			logger.debug("updateproductBominstall nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productBominstall.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductBominstall productBominstall = new ProductBominstall();
			productBominstall.setCode(code);
			productBominstall.setNameCn(nameCn);
			productBominstall.setNameEn(nameEn);
			productBominstall.setVersion(1);
			productBominstall.setUpdateDatetime(new Date());
			productBominstall.setCreateDatetime(new Date());
			productBominstallService.addProductBominstall(productBominstall);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductBominstalles.ef")
	@ResponseBody
	public String ajaxDeleteProductBominstalles(HttpServletRequest request) {
		System.out
				.println("ProductBominstall controller :ajaxDelete ProductBominstalles.ef ");
		String productBominstallIdStr = request.getParameter("productBominstallId");
		String[] productBominstallIdStrs = StringUtils.split(productBominstallIdStr, ",");
		for (int i = 0; i < productBominstallIdStrs.length; i++) {
			System.out
					.println("productBominstall controller :start delete rows  data productBominstall:"
							+ productBominstallIdStrs[i]);
			int productBominstallId = Integer.valueOf(productBominstallIdStrs[i])
					.intValue();
			//productBominstallService.deleteProductBominstall(productBominstallId);
			
			
			Result result=productBominstallService.deleteProductBominstall(productBominstallId);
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

	@RequestMapping(value = "/exportProductBominstallListToExcel.ef")
	public ModelAndView exportProductBominstallListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductBominstallListToExcel  rowsPerPageStr:"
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

		List retList = productBominstallService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductBominstallListExcelView view = new ProductBominstallListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productBominstallList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductBominstallListToPDF.ef")
	public ModelAndView exportProductBominstallListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductBominstallListToPDF   rowsPerPageStr:"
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

		List retList = productBominstallService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductBominstallListItext5PDFView view = new ProductBominstallListItext5PDFView(rectangle.rotate());
		
		ProductBominstallListItext5PDFView view = new ProductBominstallListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productBominstallList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductBominstallCurrentListToExcel.ef")
	public ModelAndView exportProductBominstallCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductBominstall current page  rowsPerPageStr:"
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

		PaginationSupport page = productBominstallService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productBominstallList", page.getItems());
		md.setView(new ProductBominstallListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductBominstallCurrentListToPDF.ef")
	public ModelAndView exportProductBominstallCurrentListToPDF(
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
				.println(" exportproductBominstallCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productBominstallService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductBominstallListItext5PDFView view = new ProductBominstallListItext5PDFView(rectangle.rotate());
		
		ProductBominstallListItext5PDFView view = new ProductBominstallListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productBominstallList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductBominstallList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductBominstallList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductBominstallList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductBominstall Controller ajaxUploadProductBominstallList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductBominstallListByFile(files[i]);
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
	
	
	public int uploadProductBominstallListByFile(MultipartFile file) {
		logger.info("uploadproductBominstallListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductBominstallController ajaxUpload ProductBominstall List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductBominstallListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductBominstall productBominstall = new ProductBominstall();
						productBominstall.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productBominstall.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productBominstall.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productBominstall.setEmail(getCellFormatValue(row.getCell(3)));
						productBominstall.setUpdateDatetime(new Date());
						productBominstall.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productBominstall.getCode())
								&& ! StringUtils.isBlank(productBominstall.getNameCn())
								&& ! StringUtils.isBlank(productBominstall.getNameEn())) {

							System.out.println("productBominstall:" + productBominstall.toString());
							productBominstallService.addProductBominstall(productBominstall);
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

	
    
   @RequestMapping(value = "/productBominstallEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductBominstall(HttpServletRequest request) {
		System.out.println("ProductBominstall controller :productBominstallEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/switchgear/productBominstallEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductBominstall productBominstall = new ProductBominstall();
			mv.addObject("productBominstall",productBominstall);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductBominstall productBominstall = productBominstallService.getById(id);
		  mv.addObject("productBominstall",productBominstall);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/productBominstallCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditProductBominstallCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/switchgear/productBominstallEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		ProductBominstall productBominstall = productBominstallService.getById(id);
		productBominstall.setId(0);
		mv.addObject("productBominstall",productBominstall);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveProductBominstallDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductBominstallDetail(@Valid   ProductBominstall productBominstall,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductBominstall  to update :="+productBominstall.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productBominstall."+fieldError.getField()+"."+fieldError.getCode();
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
    	     productBominstall.setUpdateBy(user.getUserCode());
    	     Result validateResult=productBominstallService.validateUpdate(productBominstall);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productBominstall.getId()<=0){
             
        	  productBominstall.setCreateBy(user.getUserCode());
        	  
              Result result=productBominstallService.addProductBominstall(productBominstall);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductBominstall productBominstallEdit= (ProductBominstall)( productBominstallService.getById(productBominstall.getId()));
			String createByOrginal= productBominstallEdit.getCreateBy();
			Date   creteDatetimeOrginal= productBominstallEdit.getCreateDatetime();
			if(productBominstallEdit.getVersion()!=productBominstall.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productBominstallEdit.setId(productBominstall.getId());
       	          productBominstallEdit.setCode(productBominstall.getCode());
       	          productBominstallEdit.setNameEn(productBominstall.getNameEn());
       	          productBominstallEdit.setNameCn(productBominstall.getNameCn());
       	          productBominstallEdit.setCreateBy(productBominstall.getCreateBy());
       	          productBominstallEdit.setUpdateBy(productBominstall.getUpdateBy());
       	          productBominstallEdit.setCreateDatetime(productBominstall.getCreateDatetime());
       	          productBominstallEdit.setUpdateDatetime(productBominstall.getUpdateDatetime());
       	          productBominstallEdit.setVersion(productBominstall.getVersion());
       	          productBominstallEdit.setOlinecode(productBominstall.getOlinecode());
       	          productBominstallEdit.setKaiguancode(productBominstall.getKaiguancode());
       	          productBominstallEdit.setJigoucode(productBominstall.getJigoucode());
       	          productBominstallEdit.setTongpaicode(productBominstall.getTongpaicode());
       	          productBominstallEdit.setOline(productBominstall.getOline());
       	          productBominstallEdit.setKaiguan(productBominstall.getKaiguan());
       	          productBominstallEdit.setJigou(productBominstall.getJigou());
       	          productBominstallEdit.setTongpai(productBominstall.getTongpai());
			
			//productBominstallEdit.setCode(productBominstall.getCode());
			//productBominstallEdit.setNameCn(productBominstall.getNameCn());
			//productBominstallEdit.setNameEn(productBominstall.getNameEn());
			
			productBominstallEdit.increaseVersion();
			productBominstallEdit.setUpdateDatetime(new Date());
			productBominstallEdit.setUpdateBy(user.getUserCode());
			
			productBominstallEdit.setCreateBy(createByOrginal);
			productBominstallEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productBominstallService.updateProductBominstall( productBominstallEdit);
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
