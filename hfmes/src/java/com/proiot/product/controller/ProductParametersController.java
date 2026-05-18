package com.proiot.product.controller;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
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
import org.apache.poi.ss.usermodel.Workbook;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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
import com.proiot.product.domain.FrontProduct;
import com.proiot.product.domain.ProductParameters;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.service.ProductParametersService;
import com.proiot.product.service.impl.ProductParametersServiceImpl;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.product.view.ProductParametersListExcelView;
import com.proiot.product.view.ProductParametersListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.productPlanRouterService;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.torque.domain.NiujuTaskrecord;
import com.proiot.torque.service.impl.NiujuTaskrecordServiceImpl;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/product")
public class ProductParametersController extends BaseController {
	@Autowired
	private ProductParametersServiceImpl productParametersService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductParametersController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductParametersController will destory");
	}
	
	
	
	@RequestMapping(value = "/getFeatureByMaterialNo.ef")
	@ResponseBody 
	public ModelAndView getFeatureByMaterialNo(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("product/productParametersList");
	    String materialNo=request.getParameter("materialNo");
	    mv.addObject("materialNo",materialNo);
	    return mv;
		//return "product/productParametersList";
	}
	
	@RequestMapping(value = "/getFeatureByProductSn2.ef")
	@ResponseBody 
	public ModelAndView getFeatureByPlan2(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("product/productParametersList");
	    String productSn=request.getParameter("productSn");
	    mv.addObject("productSn",productSn);
	    return mv;
		//return "product/productParametersList";
	}

	@RequestMapping(value = "/productParametersList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("product/productParametersList");
	    return mv;
		//return "product/productParametersList";
	}

	

	@RequestMapping(value = "/ajaxUpdateProductParameters.ef")
	@ResponseBody
	public String ajaxUpdateProductParameters(HttpServletRequest request) {
		System.out.println("ProductParameters Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductParameters productParameters = (ProductParameters) (productParametersService
					.getById(id));

			productParameters.setCode(code);
			productParameters.setNameCn(nameCn);
			productParameters.setNameEn(nameEn);
			

			productParameters.increaseVersion();
			productParameters.setUpdateDatetime(new Date());
			productParametersService.updateProductParameters(productParameters);
			logger.debug("updateproductParameters nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productParameters.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductParameters productParameters = new ProductParameters();
			productParameters.setCode(code);
			productParameters.setNameCn(nameCn);
			productParameters.setNameEn(nameEn);
			productParameters.setVersion(1);
			productParameters.setUpdateDatetime(new Date());
			productParameters.setCreateDatetime(new Date());
			productParametersService.addProductParameters(productParameters);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductParameterses.ef")
	@ResponseBody
	public String ajaxDeleteProductParameterses(HttpServletRequest request) {
		System.out
				.println("ProductParameters controller :ajaxDelete ProductParameterses.ef ");
		String productParametersIdStr = request.getParameter("productParametersId");
		String[] productParametersIdStrs = StringUtils.split(productParametersIdStr, ",");
		for (int i = 0; i < productParametersIdStrs.length; i++) {
			System.out
					.println("productParameters controller :start delete rows  data productParameters:"
							+ productParametersIdStrs[i]);
			int productParametersId = Integer.valueOf(productParametersIdStrs[i])
					.intValue();
			//productParametersService.deleteProductParameters(productParametersId);
			
			
			Result result=productParametersService.deleteProductParameters(productParametersId);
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

	@RequestMapping(value = "/exportProductParametersListToExcel.ef")
	public ModelAndView exportProductParametersListToExcel(HttpServletRequest request) {
		String productCode = request.getParameter("productCode");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductParametersListToExcel  rowsPerPageStr:"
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

		List retList = productParametersService
				.findAllData(productCode,code, nameCn,
						 orderProperty, orderAsc);

		// return retList;
		ProductParametersListExcelView view = new ProductParametersListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productParametersList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductParametersListToPDF.ef")
	public ModelAndView exportProductParametersListToPDF(HttpServletRequest request) {
		String productCode = request.getParameter("productCode");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductParametersListToPDF   rowsPerPageStr:"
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

		List retList = productParametersService
				.findAllData(productCode,code, nameCn,
						 orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductParametersListItext5PDFView view = new ProductParametersListItext5PDFView(rectangle.rotate());
		
		ProductParametersListItext5PDFView view = new ProductParametersListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productParametersList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductParametersCurrentListToExcel.ef")
	public ModelAndView exportProductParametersCurrentListToExcel(
			HttpServletRequest request) {
		String productCode = request.getParameter("productCode");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductParameters current page  rowsPerPageStr:"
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

		PaginationSupport page = productParametersService.findLikeCombindToPage(
				productCode,code, nameCn, 
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productParametersList", page.getItems());
		md.setView(new ProductParametersListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductParametersCurrentListToPDF.ef")
	public ModelAndView exportProductParametersCurrentListToPDF(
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
		
        String productCode = request.getParameter("productCode");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out
				.println(" exportproductParametersCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productParametersService.findLikeCombindToPage(
				productCode,code, nameCn, 
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductParametersListItext5PDFView view = new ProductParametersListItext5PDFView(rectangle.rotate());
		
		ProductParametersListItext5PDFView view = new ProductParametersListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productParametersList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductParametersList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductParametersList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductParametersList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductParameters Controller ajaxUploadProductParametersList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductParametersListByFile(files[i]);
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
	
	
	public int uploadProductParametersListByFile(MultipartFile file) {
		logger.info("uploadproductParametersListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductParametersController ajaxUpload ProductParameters List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				////
				//XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadproductParametersListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductParameters productParameters = new ProductParameters();
						
						productParameters.setProductCode(getCellFormatValue(row
								.getCell(0)).trim());
						
						productParameters.setCode(trimCode(getCellFormatValue(row
								.getCell(1))));
						
						productParameters.setNameCn(getCellFormatValue(row
								.getCell(2)));
						productParameters.setCreateBy("mupload");
						productParameters.setUpdateBy("mupload");
						productParameters.setVersion(0);
						productParameters.setUpdateDatetime(new Date());
						productParameters.setCreateDatetime(new Date());
						productParameters.setNameCn(getNameCnFromCode(productParameters.getCode()));
						productParameters.setNameEn(getCellFormatValue(row.getCell(2)));
						productParameters.setTextValue(getValueFromCode(productParameters.getCode(),
								getCellFormatValue(row.getCell(2))));
						if (!StringUtils.isBlank(productParameters.getCode())
								&& ! StringUtils.isBlank(productParameters.getProductCode())
								&& ! StringUtils.isBlank(productParameters.getNameCn())) {
                             
							System.out.println("productParameters:" + productParameters.toString());
							productParametersService.addProductParameters(productParameters);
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
	private String getNameCnFromCode(String code) {
		System.out.println("TZ code="+code);
		Hashtable<String,String> nameCns=new Hashtable<String,String>();
		nameCns.put("ZRM033","大类");
		nameCns.put("ZRM034","中类");
		nameCns.put("ZRM035","小类");
		nameCns.put("ZRM001","主规格");
		nameCns.put("ZRM062","短路开断电流");
		nameCns.put("ZRM063","分闸电压");
		nameCns.put("ZRM064","合闸电压");
		nameCns.put("ZRM065","储能电压");
		nameCns.put("ZRM004","安装方式");
		nameCns.put("ZRM066","接地触头型式");
		nameCns.put("ZRM067","相距规格");
		nameCns.put("ZRM068","极距规格");
		nameCns.put("ZRM069", "闭线圈电压");
		nameCns.put("ZRM070","过流线圈电流");
		nameCns.put("ZRM071","防跳继电");
		nameCns.put("ZRM072","插座附件");
		nameCns.put("ZRM073","联锁装置");
		nameCns.put("ZRM074","航空插座");
		nameCns.put("ZRM075","主轴加长规格");
		nameCns.put("ZRM018","钥匙锁");
		nameCns.put("ZRM076","真空泡种类");
		return nameCns.get(code);
		
	}
	
	private String getValueFromCode(String code, String desc) {
		if(code.equalsIgnoreCase("ZRM033")) {
			 if(desc.equalsIgnoreCase("10601")) {
				 return "RMVS1系列中压真空断路器";
			 }
			 if(desc.equalsIgnoreCase("10602")) {
				 return "RMV1系列中压真空断路器";
			 }
			 return "";
		}
		if(code.equalsIgnoreCase("ZRM034")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM035")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM001")) {
			int i=desc.indexOf("/");
			if(i>=0) return desc.substring(i+1);
			else return "1600";
		}
		
		
        if(code.equalsIgnoreCase("ZRM062")) {
         	int i=desc.indexOf("-");
        	  if(i>=0) {
        		  String sub=desc.substring(i+1);
        		  int j=sub.indexOf("G");
        		  if(j>0) {
        			  sub=sub.substring(0,j);
        		  }
        		  return  sub;
        	  }
        	   else return "31.5";
		}
		
		if(code.equalsIgnoreCase("ZRM063")) {
			int i=desc.indexOf(" ");
			if(i>=0) return desc.substring(i+1);
     	   else return " ";
		}
		if(code.equalsIgnoreCase("ZRM064")) {
			int i=desc.indexOf(" ");
			if(i>=0) return desc.substring(i+1);
     	   else return " ";
			
		}
		if(code.equalsIgnoreCase("ZRM065")) {
			int i=desc.indexOf(" ");
			if(i>=0) return desc.substring(i+1);
     	   else return " ";
		}
		if(code.equalsIgnoreCase("ZRM004")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM066")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM067")) {
			int i=desc.indexOf(" ");
			if(i>=0) {
				String sub=desc.substring(i+1);
				int j= sub.indexOf("mm");
				if(j>0)sub=sub.substring(0,j);
				return sub;
			}
     	   else return " ";
		}
		if(code.equalsIgnoreCase("ZRM068")){
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM069")){
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM070")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM071")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM072")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM073")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM074")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM075")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM018")) {
			return desc;
		}
		if(code.equalsIgnoreCase("ZRM076")) {
			int i=desc.indexOf(" ");
			if(i>=0) return desc.substring(i+1);
     	   else return " ";
		}
		return "";
		
	}

	public String trimCode(String source){
		String des[]= StringUtils.split(source,".");
		return des[0];
	}

	
    
   @RequestMapping(value = "/productParametersEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductParameters(HttpServletRequest request) {
		System.out.println("ProductParameters controller :productParametersEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/product/productParametersEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductParameters productParameters = new ProductParameters();
			mv.addObject("productParameters",productParameters);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductParameters productParameters = productParametersService.getById(id);
		  mv.addObject("productParameters",productParameters);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/productParametersCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditProductParametersCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/product/productParametersEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		ProductParameters productParameters = productParametersService.getById(id);
		productParameters.setId(0);
		mv.addObject("productParameters",productParameters);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveProductParametersDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductParametersDetail(@Valid   ProductParameters productParameters,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductParameters  to update :="+productParameters.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productParameters."+fieldError.getField()+"."+fieldError.getCode();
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
    	     productParameters.setUpdateBy(user.getUserCode());
    	     Result validateResult=productParametersService.validateUpdate(productParameters);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productParameters.getId()<=0){
             
        	  productParameters.setCreateBy(user.getUserCode());
        	  
              Result result=productParametersService.addProductParameters(productParameters);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductParameters productParametersEdit= (ProductParameters)( productParametersService.getById(productParameters.getId()));
			String createByOrginal= productParametersEdit.getCreateBy();
			Date   creteDatetimeOrginal= productParametersEdit.getCreateDatetime();
			if(productParametersEdit.getVersion()!=productParameters.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productParametersEdit.setId(productParameters.getId());
       	          productParametersEdit.setCode(productParameters.getCode());
       	          productParametersEdit.setCreateBy(productParameters.getCreateBy());
       	          productParametersEdit.setUpdateBy(productParameters.getUpdateBy());
       	          productParametersEdit.setCreateDatetime(productParameters.getCreateDatetime());
       	          productParametersEdit.setUpdateDatetime(productParameters.getUpdateDatetime());
       	          productParametersEdit.setVersion(productParameters.getVersion());
       	          productParametersEdit.setNameCn(productParameters.getNameCn());
       	          productParametersEdit.setNameEn(productParameters.getNameEn());
       	          productParametersEdit.setProductCode(productParameters.getProductCode());
       	          productParametersEdit.setParameterType(productParameters.getParameterType());
       	          productParametersEdit.setNumberValue(productParameters.getNumberValue());
       	          productParametersEdit.setTextValue(productParameters.getTextValue());
       	          productParametersEdit.setValueOperator(productParameters.getValueOperator());
       	          productParametersEdit.setUnitCn(productParameters.getUnitCn());
       	          productParametersEdit.setUnitEn(productParameters.getUnitEn());
			
			//productParametersEdit.setCode(productParameters.getCode());
			//productParametersEdit.setNameCn(productParameters.getNameCn());
			//productParametersEdit.setNameEn(productParameters.getNameEn());
			
			productParametersEdit.increaseVersion();
			productParametersEdit.setUpdateDatetime(new Date());
			productParametersEdit.setUpdateBy(user.getUserCode());
			
			productParametersEdit.setCreateBy(createByOrginal);
			productParametersEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productParametersService.updateProductParameters( productParametersEdit);
	       
	        result.setMessage(result.getResultCode());
          	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    
    
    @Autowired
    ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
    @Autowired
    ProductPlanDetailOutputServiceImpl productPlanDetailOutputService;
    
    @RequestMapping(value = "/getFeatureByProductSn.ef")
	@ResponseBody 
	public String getFeatureByProductSn(HttpServletRequest request) {
	   
	    Result result=new Result();
	    String productSn=request.getParameter("productSn");
	    System.out.println("getsn para ="+productSn);
	    if(StringUtils.isBlank(productSn)) {
	    	    result.setResultCode(Result.Failed);
	    	    result.setMessage(getLocalErrorMessage(Result.Failed));
	    	    return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }
	    productSn=productSn.trim();
	    
	    ProductPlanSwitchgear detail= productPlanSwitchgearService.findByCode(productSn);
	    if(detail==null || StringUtils.isBlank(detail.getCode())) {
    	       result.setResultCode(Result.NoDataFound);
    	       result.setMessage(getLocalErrorMessage(Result.NoDataFound));
    	       return com.alibaba.fastjson.JSON.toJSONString(result);   
        }
	    String productCode="";
	    String planCode=detail.getWbs();
	     FrontProduct fobj=new FrontProduct(); fobj.setProductSerial(detail.getCategory()+"-"+detail.getRatedVoltage());
	    fobj.setSn(detail.getCode());
	    fobj.setPlanCode(planCode);
	    fobj.setCategory(detail.getCategory());
	    fobj.setRatedVoltage(detail.getRatedVoltage());
	    fobj.setGasboxNum(detail.getGasboxNum());
	    fobj.setCombineType(detail.getCombineType());
	    System.out.println("fobj plan code="+fobj.getPlanCode());
	    ProductPlanDetailOutput dout= productPlanDetailOutputService.findByCode(detail.getCode());
	    if(dout!=null) {
	    	    fobj.setPlatformId(dout.getPlatformCode());
	    	    fobj.setAsn("");
	    	    fobj.setBsn("");
	    	    fobj.setCsn("");
	    }
	    
	  
	    result.setSimpleObject(fobj);
	    
	    result.setResultCode(Result.Success);
	    return com.alibaba.fastjson.JSON.toJSONString(result);   
	}
    
    @Autowired
	private NiujuTaskrecordServiceImpl niujuTaskrecordService;
    
    @RequestMapping(value = "/getProductSnForOnline.ef")
	@ResponseBody 
	public String getProductSnForOnline(HttpServletRequest request) {
	   
	    Result result=new Result();
	    String productSn=request.getParameter("productSn");
	    System.out.println("getsn para ="+productSn);
	    if(StringUtils.isBlank(productSn)) {
	    	    result.setResultCode(Result.Failed);
	    	    result.setMessage(getLocalErrorMessage(Result.Failed));
	    	    return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }
	    productSn=productSn.trim();
	    
	    ProductPlanSwitchgear detail= productPlanSwitchgearService.findByCode(productSn);
	    System.err.println("detail=" + detail);
	    if(detail==null || StringUtils.isBlank(detail.getCode())) {
    	       result.setResultCode(Result.NoDataFound);
    	       result.setMessage(getLocalErrorMessage(Result.NoDataFound));
    	       return com.alibaba.fastjson.JSON.toJSONString(result);   
        }
	    System.out.println("productSn="+productSn+",complete="+detail.getCompleteQty());
	    /***don't open it because the product has been report by manually and don't start actually,
	     *    2022/1/14 clark 
	     */
	   /* if(detail.getCompleteQty()==1) {
	    	   result.setResultCode("ProductAlreadyOffline");
  	       result.setMessage(getLocalErrorMessage("ProductAlreadyOffline"));
  	       return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }*/
	    String productCode="";
	    String planCode=detail.getWbs();
	     FrontProduct fobj=new FrontProduct(); 
	     if(detail.getCategory().equalsIgnoreCase("HWG"))fobj.setCategory("C-GIS");
		 if(detail.getCategory().equalsIgnoreCase("GIS"))fobj.setCategory("环网柜");
	   
	     String sd=fobj.getCategory()+"-"+detail.getRatedVoltage();
	     if(sd.lastIndexOf(".0")>0)sd=sd.substring(0,sd.length()-2);
	    // fobj.setProductSerial(detail.getCategory()+"-"+detail.getRatedVoltage());
	    fobj.setProductSerial(sd);
	    fobj.setSn(detail.getCode());
	    fobj.setPlanCode(planCode);
	   
	    //fobj.setCategory(detail.getCategory());
	    fobj.setRatedVoltage(detail.getRatedVoltage());
	    fobj.setGasboxNum(detail.getGasboxNum());
	    fobj.setCombineType(detail.getCombineType());
	    fobj.setCustomerNameCn(detail.getCustomerNameCn());
	    System.out.println("fobj plan code="+fobj.getPlanCode());
	    ProductPlanDetailOutput dout= productPlanDetailOutputService.findByCode(detail.getCode());
	    if(dout!=null) {
	    	    fobj.setPlatformId(dout.getPlatformCode());
	    	    fobj.setAsn("");
	    	    fobj.setBsn("");
	    	    fobj.setCsn("");
	    	    fobj.setDsn("");
	    	    fobj.setEsn("");
	    	    fobj.setFsn("");
	    }
	    
	    System.err.println("wbs is =" + planCode);
	    
	    if( basDictTypeService.findByCode("OPENNIUJU").getSingleValue().equalsIgnoreCase("Y")) {
	    	  System.err.println("wbs is =" + planCode);
	    System.err.println("wbs is =" + planCode);
    	NiujuTaskrecord niujuTaskrecord = niujuTaskrecordService.getNiujuTaskrecord(planCode,"21");
    	if(niujuTaskrecord==null) {
    		System.err.println("找不到扭矩任务记录");
    	}else {
    		String task = niujuTaskrecord.getNiujutask();
        	if (task.isEmpty()||task.equalsIgnoreCase("")||task==null) {
        		 System.err.println("该工位未配置扭矩任务，无扭矩任务下发");
        	}else {
        	sendniujutask(task);
			}
        	
    	}
	    }
			
		
	    
	    
	    
	    result.setSimpleObject(fobj);
	    
	    result.setResultCode(Result.Success);
	    return com.alibaba.fastjson.JSON.toJSONString(result);   
	}
    
    
    
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
