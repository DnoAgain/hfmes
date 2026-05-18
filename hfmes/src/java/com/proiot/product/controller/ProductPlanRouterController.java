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
import com.proiot.product.domain.FrontProduct;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.product.domain.ProductPlanRouter;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.service.ProductPlanRouterService;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.product.service.impl.ProductPlanRouterServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.product.view.ProductPlanRouterListExcelView;
import com.proiot.product.view.ProductPlanRouterListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/product")
public class ProductPlanRouterController extends BaseController {
	@Autowired
	private ProductPlanRouterServiceImpl productPlanRouterService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductPlanRouterController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductPlanRouterController will destory");
	}

	@RequestMapping(value = "/productPlanRouterList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("product/productPlanRouterList");
	    return mv;
		//return "product/productPlanRouterList";
	}
	
	@RequestMapping(value = "/routerProduct.ef")
	@ResponseBody 
	public ModelAndView startPage1() {
	    ModelAndView mv = new ModelAndView("swprocess/routerProduct");
	    return mv;
		//return "product/productPlanRouterList";
	}

	@RequestMapping(value = "/ajaxSearchProductPlanRouterList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductPlanRouterList(
			HttpServletRequest request) {
		logger.info("ProductPlanRouter Controller ajaxSearch ProductPlanRouter List----");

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

		PaginationSupport page = productPlanRouterService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductPlanRouter.ef")
	@ResponseBody
	public String ajaxUpdateProductPlanRouter(HttpServletRequest request) {
		System.out.println("ProductPlanRouter Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductPlanRouter productPlanRouter = (ProductPlanRouter) (productPlanRouterService
					.getById(id));

			productPlanRouter.setCode(code);
			productPlanRouter.setNameCn(nameCn);
			productPlanRouter.setNameEn(nameEn);
			

			productPlanRouter.increaseVersion();
			productPlanRouter.setUpdateDatetime(new Date());
			productPlanRouterService.updateProductPlanRouter(productPlanRouter);
			logger.debug("updateproductPlanRouter nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productPlanRouter.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductPlanRouter productPlanRouter = new ProductPlanRouter();
			productPlanRouter.setCode(code);
			productPlanRouter.setNameCn(nameCn);
			productPlanRouter.setNameEn(nameEn);
			productPlanRouter.setVersion(1);
			productPlanRouter.setUpdateDatetime(new Date());
			productPlanRouter.setCreateDatetime(new Date());
			productPlanRouterService.addProductPlanRouter(productPlanRouter);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductPlanRouteres.ef")
	@ResponseBody
	public String ajaxDeleteProductPlanRouteres(HttpServletRequest request) {
		System.out
				.println("ProductPlanRouter controller :ajaxDelete ProductPlanRouteres.ef ");
		String productPlanRouterIdStr = request.getParameter("productPlanRouterId");
		String[] productPlanRouterIdStrs = StringUtils.split(productPlanRouterIdStr, ",");
		for (int i = 0; i < productPlanRouterIdStrs.length; i++) {
			System.out
					.println("productPlanRouter controller :start delete rows  data productPlanRouter:"
							+ productPlanRouterIdStrs[i]);
			int productPlanRouterId = Integer.valueOf(productPlanRouterIdStrs[i])
					.intValue();
			//productPlanRouterService.deleteProductPlanRouter(productPlanRouterId);
			
			
			Result result=productPlanRouterService.deleteProductPlanRouter(productPlanRouterId);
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

	@RequestMapping(value = "/exportProductPlanRouterListToExcel.ef")
	public ModelAndView exportProductPlanRouterListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductPlanRouterListToExcel  rowsPerPageStr:"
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

		List retList = productPlanRouterService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductPlanRouterListExcelView view = new ProductPlanRouterListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanRouterList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductPlanRouterListToPDF.ef")
	public ModelAndView exportProductPlanRouterListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductPlanRouterListToPDF   rowsPerPageStr:"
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

		List retList = productPlanRouterService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductPlanRouterListItext5PDFView view = new ProductPlanRouterListItext5PDFView(rectangle.rotate());
		
		ProductPlanRouterListItext5PDFView view = new ProductPlanRouterListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanRouterList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductPlanRouterCurrentListToExcel.ef")
	public ModelAndView exportProductPlanRouterCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductPlanRouter current page  rowsPerPageStr:"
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

		PaginationSupport page = productPlanRouterService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productPlanRouterList", page.getItems());
		md.setView(new ProductPlanRouterListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductPlanRouterCurrentListToPDF.ef")
	public ModelAndView exportProductPlanRouterCurrentListToPDF(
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
				.println(" exportproductPlanRouterCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productPlanRouterService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductPlanRouterListItext5PDFView view = new ProductPlanRouterListItext5PDFView(rectangle.rotate());
		
		ProductPlanRouterListItext5PDFView view = new ProductPlanRouterListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanRouterList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductPlanRouterList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductPlanRouterList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductPlanRouterList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductPlanRouter Controller ajaxUploadProductPlanRouterList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductPlanRouterListByFile(files[i]);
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
	
	
	public int uploadProductPlanRouterListByFile(MultipartFile file) {
		logger.info("uploadproductPlanRouterListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductPlanRouterController ajaxUpload ProductPlanRouter List.ef- is not empty ,file name:"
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
					logger.debug("uploadproductPlanRouterListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductPlanRouter productPlanRouter = new ProductPlanRouter();
						productPlanRouter.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productPlanRouter.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productPlanRouter.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productPlanRouter.setEmail(getCellFormatValue(row.getCell(3)));
						productPlanRouter.setUpdateDatetime(new Date());
						productPlanRouter.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productPlanRouter.getCode())
								&& ! StringUtils.isBlank(productPlanRouter.getNameCn())
								&& ! StringUtils.isBlank(productPlanRouter.getNameEn())) {

							System.out.println("productPlanRouter:" + productPlanRouter.toString());
							productPlanRouterService.addProductPlanRouter(productPlanRouter);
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

	
    
   @RequestMapping(value = "/productPlanRouterEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductPlanRouter(HttpServletRequest request) {
		System.out.println("ProductPlanRouter controller :productPlanRouterEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/product/productPlanRouterEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductPlanRouter productPlanRouter = new ProductPlanRouter();
			mv.addObject("productPlanRouter",productPlanRouter);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductPlanRouter productPlanRouter = productPlanRouterService.getById(id);
		  mv.addObject("productPlanRouter",productPlanRouter);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/productPlanRouterCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditProductPlanRouterCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/product/productPlanRouterEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		ProductPlanRouter productPlanRouter = productPlanRouterService.getById(id);
		productPlanRouter.setId(0);
		mv.addObject("productPlanRouter",productPlanRouter);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveProductPlanRouterDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductPlanRouterDetail(@Valid   ProductPlanRouter productPlanRouter,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductPlanRouter  to update :="+productPlanRouter.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productPlanRouter."+fieldError.getField()+"."+fieldError.getCode();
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
    	     productPlanRouter.setUpdateBy(user.getUserCode());
    	     Result validateResult=productPlanRouterService.validateUpdate(productPlanRouter);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productPlanRouter.getId()<=0){
             
        	  productPlanRouter.setCreateBy(user.getUserCode());
        	  
              Result result=productPlanRouterService.addProductPlanRouter(productPlanRouter);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductPlanRouter productPlanRouterEdit= (ProductPlanRouter)( productPlanRouterService.getById(productPlanRouter.getId()));
			String createByOrginal= productPlanRouterEdit.getCreateBy();
			Date   creteDatetimeOrginal= productPlanRouterEdit.getCreateDatetime();
			if(productPlanRouterEdit.getVersion()!=productPlanRouter.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productPlanRouterEdit.setId(productPlanRouter.getId());
       	          productPlanRouterEdit.setCode(productPlanRouter.getCode());
       	          productPlanRouterEdit.setNameCn(productPlanRouter.getNameCn());
       	          productPlanRouterEdit.setNameEn(productPlanRouter.getNameEn());
       	          productPlanRouterEdit.setCreateBy(productPlanRouter.getCreateBy());
       	          productPlanRouterEdit.setUpdateBy(productPlanRouter.getUpdateBy());
       	          productPlanRouterEdit.setCreateDatetime(productPlanRouter.getCreateDatetime());
       	          productPlanRouterEdit.setUpdateDatetime(productPlanRouter.getUpdateDatetime());
       	          productPlanRouterEdit.setVersion(productPlanRouter.getVersion());
       	          productPlanRouterEdit.setQty(productPlanRouter.getQty());
       	          productPlanRouterEdit.setWbs(productPlanRouter.getWbs());
       	          productPlanRouterEdit.setRouterNo(productPlanRouter.getRouterNo());
       	          productPlanRouterEdit.setOrderNo(productPlanRouter.getOrderNo());
       	          productPlanRouterEdit.setCompleteQty(productPlanRouter.getCompleteQty());
       	          productPlanRouterEdit.setWorkingQty(productPlanRouter.getWorkingQty());
       	          productPlanRouterEdit.setCustomerNameCn(productPlanRouter.getCustomerNameCn());
       	          productPlanRouterEdit.setHeight(productPlanRouter.getHeight());
       	          productPlanRouterEdit.setDepth(productPlanRouter.getDepth());
       	          productPlanRouterEdit.setWeight(productPlanRouter.getWeight());
       	          productPlanRouterEdit.setWidth(productPlanRouter.getWidth());
       	          productPlanRouterEdit.setSerialType(productPlanRouter.getSerialType());
       	          productPlanRouterEdit.setRatedVoltage(productPlanRouter.getRatedVoltage());
       	          productPlanRouterEdit.setRatedCurrent(productPlanRouter.getRatedCurrent());
       	          productPlanRouterEdit.setRateFrquency(productPlanRouter.getRateFrquency());
       	          productPlanRouterEdit.setRatedShortcircuitBreakingCurrent(productPlanRouter.getRatedShortcircuitBreakingCurrent());
       	          productPlanRouterEdit.setRatedShortcircuitMakingPeakCurrent(productPlanRouter.getRatedShortcircuitMakingPeakCurrent());
       	          productPlanRouterEdit.setRatedPeakWithstandPeakCurrent(productPlanRouter.getRatedPeakWithstandPeakCurrent());
       	          productPlanRouterEdit.setRatedShorttimeWithstandCurrent(productPlanRouter.getRatedShorttimeWithstandCurrent());
       	          productPlanRouterEdit.setRatedShortDuration(productPlanRouter.getRatedShortDuration());
       	          productPlanRouterEdit.setRatedLightningImpulseWithstandPhaseVoltage(productPlanRouter.getRatedLightningImpulseWithstandPhaseVoltage());
       	          productPlanRouterEdit.setRatedLightningImpulseWithstandAcrossVoltage(productPlanRouter.getRatedLightningImpulseWithstandAcrossVoltage());
       	          productPlanRouterEdit.setRatedPowerfrequencyWithstandPhaseVoltage(productPlanRouter.getRatedPowerfrequencyWithstandPhaseVoltage());
       	          productPlanRouterEdit.setRatedPowerfrequencyWithstandAcrossVoltage(productPlanRouter.getRatedPowerfrequencyWithstandAcrossVoltage());
       	          productPlanRouterEdit.setRatedPowerfrequencyWithstandVoltage(productPlanRouter.getRatedPowerfrequencyWithstandVoltage());
       	          productPlanRouterEdit.setRatedVoltageAuxiliary(productPlanRouter.getRatedVoltageAuxiliary());
       	          productPlanRouterEdit.setRemark1(productPlanRouter.getRemark1());
       	          productPlanRouterEdit.setRemark2(productPlanRouter.getRemark2());
       	          productPlanRouterEdit.setSeq(productPlanRouter.getSeq());
       	          productPlanRouterEdit.setActualStartDatetime(productPlanRouter.getActualStartDatetime());
       	          productPlanRouterEdit.setActualEndDatetime(productPlanRouter.getActualEndDatetime());
       	          productPlanRouterEdit.setPlanStartDatetime(productPlanRouter.getPlanStartDatetime());
       	          productPlanRouterEdit.setPlanEndDatetime(productPlanRouter.getPlanEndDatetime());
       	          productPlanRouterEdit.setStatus(productPlanRouter.getStatus());
       	          productPlanRouterEdit.setWo(productPlanRouter.getWo());
       	          productPlanRouterEdit.setMo(productPlanRouter.getMo());
       	          productPlanRouterEdit.setSortNo(productPlanRouter.getSortNo());
       	          productPlanRouterEdit.setCategory(productPlanRouter.getCategory());
       	          productPlanRouterEdit.setGasboxNum(productPlanRouter.getGasboxNum());
       	          productPlanRouterEdit.setCombineType(productPlanRouter.getCombineType());
       	          productPlanRouterEdit.setProductCode(productPlanRouter.getProductCode());
       	          productPlanRouterEdit.setSwitchGearSns(productPlanRouter.getSwitchGearSns());
       	          productPlanRouterEdit.setSolutionCode(productPlanRouter.getSolutionCode());
       	          productPlanRouterEdit.setSerialCode(productPlanRouter.getSerialCode());
       	          productPlanRouterEdit.setQcPassed(productPlanRouter.getQcPassed());
       	          productPlanRouterEdit.setQcTimes(productPlanRouter.getQcTimes());
			
			//productPlanRouterEdit.setCode(productPlanRouter.getCode());
			//productPlanRouterEdit.setNameCn(productPlanRouter.getNameCn());
			//productPlanRouterEdit.setNameEn(productPlanRouter.getNameEn());
			
			productPlanRouterEdit.increaseVersion();
			productPlanRouterEdit.setUpdateDatetime(new Date());
			productPlanRouterEdit.setUpdateBy(user.getUserCode());
			
			productPlanRouterEdit.setCreateBy(createByOrginal);
			productPlanRouterEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productPlanRouterService.updateProductPlanRouter( productPlanRouterEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    
    @Autowired
	private ProductPlanDetailOutputServiceImpl productPlanDetailOutputService;
    @RequestMapping(value = "/getRouterProductSnForOnline.ef")
	@ResponseBody 
	public String getProductSnForOnline(HttpServletRequest request) {
	   
	    Result result=new Result();
	    String productRouterSn=request.getParameter("productRouterSn");
	    System.out.println("getsn para ="+productRouterSn);
	    if(StringUtils.isBlank(productRouterSn)) {
	    	    result.setResultCode(Result.Failed);
	    	    result.setMessage(getLocalErrorMessage(Result.Failed));
	    	    return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }
	    productRouterSn=productRouterSn.trim();
	    
	    ProductPlanRouter detail= productPlanRouterService.findByCode(productRouterSn);
	    System.err.println("detail=" + detail);
	    if(detail==null || StringUtils.isBlank(detail.getCode())) {
    	       result.setResultCode(Result.NoDataFound);
    	       result.setMessage(getLocalErrorMessage(Result.NoDataFound));
    	       return com.alibaba.fastjson.JSON.toJSONString(result);   
        }
	    System.out.println("productSn="+productRouterSn+",complete="+detail.getCompleteQty());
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
	     String sd=detail.getCategory()+"-"+detail.getRatedVoltage();
	     if(sd.lastIndexOf(".0")>0)sd=sd.substring(0,sd.length()-2);
	    // fobj.setProductSerial(detail.getCategory()+"-"+detail.getRatedVoltage());
	    fobj.setProductSerial(sd);
	    fobj.setSn(detail.getCode());
	    fobj.setPlanCode(planCode);
	    fobj.setCategory(detail.getCategory());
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
