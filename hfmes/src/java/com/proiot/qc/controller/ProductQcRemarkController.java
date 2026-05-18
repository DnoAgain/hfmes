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
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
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
import com.proiot.qc.domain.ProductQcRemark;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qc.service.ProductQcRemarkService;
import com.proiot.qc.service.impl.ProductQcRemarkServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qc.view.ProductQcRemarkListExcelView;
import com.proiot.qc.view.ProductQcRemarkListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class ProductQcRemarkController extends BaseController {
	@Autowired
	private ProductQcRemarkServiceImpl productQcRemarkService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductQcRemarkController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductQcRemarkController will destory");
	}

	@RequestMapping(value = "/productQcRemarkList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/productQcRemarkList");
	    return mv;
		//return "qc/productQcRemarkList";
	}

	@RequestMapping(value = "/ajaxSearchProductQcRemarkList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductQcRemarkList(
			HttpServletRequest request) {
		logger.info("ProductQcRemark Controller ajaxSearch ProductQcRemark List----");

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

		PaginationSupport page = productQcRemarkService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductQcRemark.ef")
	@ResponseBody
	public String ajaxUpdateProductQcRemark(HttpServletRequest request) {
		System.out.println("ProductQcRemark Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductQcRemark productQcRemark = (ProductQcRemark) (productQcRemarkService
					.getById(id));

			productQcRemark.setCode(code);
			productQcRemark.setNameCn(nameCn);
			productQcRemark.setNameEn(nameEn);
			

			productQcRemark.increaseVersion();
			productQcRemark.setUpdateDatetime(new Date());
			productQcRemarkService.updateProductQcRemark(productQcRemark);
			logger.debug("updateproductQcRemark nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productQcRemark.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductQcRemark productQcRemark = new ProductQcRemark();
			productQcRemark.setCode(code);
			productQcRemark.setNameCn(nameCn);
			productQcRemark.setNameEn(nameEn);
			productQcRemark.setVersion(1);
			productQcRemark.setUpdateDatetime(new Date());
			productQcRemark.setCreateDatetime(new Date());
			productQcRemarkService.addProductQcRemark(productQcRemark);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductQcRemarkes.ef")
	@ResponseBody
	public String ajaxDeleteProductQcRemarkes(HttpServletRequest request) {
		System.out
				.println("ProductQcRemark controller :ajaxDelete ProductQcRemarkes.ef ");
		String productQcRemarkIdStr = request.getParameter("productQcRemarkId");
		String[] productQcRemarkIdStrs = StringUtils.split(productQcRemarkIdStr, ",");
		for (int i = 0; i < productQcRemarkIdStrs.length; i++) {
			System.out
					.println("productQcRemark controller :start delete rows  data productQcRemark:"
							+ productQcRemarkIdStrs[i]);
			int productQcRemarkId = Integer.valueOf(productQcRemarkIdStrs[i])
					.intValue();
			//productQcRemarkService.deleteProductQcRemark(productQcRemarkId);
			
			
			Result result=productQcRemarkService.deleteProductQcRemark(productQcRemarkId);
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

	@RequestMapping(value = "/exportProductQcRemarkListToExcel.ef")
	public ModelAndView exportProductQcRemarkListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductQcRemarkListToExcel  rowsPerPageStr:"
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

		List retList = productQcRemarkService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductQcRemarkListExcelView view = new ProductQcRemarkListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productQcRemarkList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductQcRemarkListToPDF.ef")
	public ModelAndView exportProductQcRemarkListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductQcRemarkListToPDF   rowsPerPageStr:"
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

		List retList = productQcRemarkService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductQcRemarkListItext5PDFView view = new ProductQcRemarkListItext5PDFView(rectangle.rotate());
		
		ProductQcRemarkListItext5PDFView view = new ProductQcRemarkListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productQcRemarkList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductQcRemarkCurrentListToExcel.ef")
	public ModelAndView exportProductQcRemarkCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductQcRemark current page  rowsPerPageStr:"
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

		PaginationSupport page = productQcRemarkService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productQcRemarkList", page.getItems());
		md.setView(new ProductQcRemarkListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductQcRemarkCurrentListToPDF.ef")
	public ModelAndView exportProductQcRemarkCurrentListToPDF(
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
				.println(" exportproductQcRemarkCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productQcRemarkService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductQcRemarkListItext5PDFView view = new ProductQcRemarkListItext5PDFView(rectangle.rotate());
		
		ProductQcRemarkListItext5PDFView view = new ProductQcRemarkListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productQcRemarkList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductQcRemarkList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductQcRemarkList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductQcRemarkList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductQcRemark Controller ajaxUploadProductQcRemarkList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductQcRemarkListByFile(files[i]);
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
	
	
	public int uploadProductQcRemarkListByFile(MultipartFile file) {
		logger.info("uploadproductQcRemarkListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductQcRemarkController ajaxUpload ProductQcRemark List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				HSSFWorkbook wb = new HSSFWorkbook(fs);
				HSSFSheet sheet = wb.getSheetAt(0);
				HSSFRow row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadproductQcRemarkListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductQcRemark productQcRemark = new ProductQcRemark();
						productQcRemark.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productQcRemark.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productQcRemark.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productQcRemark.setEmail(getCellFormatValue(row.getCell(3)));
						productQcRemark.setUpdateDatetime(new Date());
						productQcRemark.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productQcRemark.getCode())
								&& ! StringUtils.isBlank(productQcRemark.getNameCn())
								&& ! StringUtils.isBlank(productQcRemark.getNameEn())) {

							System.out.println("productQcRemark:" + productQcRemark.toString());
							productQcRemarkService.addProductQcRemark(productQcRemark);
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

	
	
	@RequestMapping(value = "/productQcRemarkCopy.ef")
    @ResponseBody 
    public ModelAndView   ajaxCopyProductQcRemark(HttpServletRequest request) {
		System.out.println("ProductQcRemark controller :productQcRemarkEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/productQcRemarkEdit");
		String idStr=  request.getParameter("id"); 
		
		
		  int id = Integer.valueOf( idStr).intValue();
		  ProductQcRemark productQcRemark = productQcRemarkService.getById(id);
		  productQcRemark.setId(0);
		  mv.addObject("productQcRemark",productQcRemark);
		
	
		return mv;
    }
    
   @RequestMapping(value = "/productQcRemarkEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductQcRemark(HttpServletRequest request) {
		System.out.println("ProductQcRemark controller :productQcRemarkEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/productQcRemarkEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductQcRemark productQcRemark = new ProductQcRemark();
			mv.addObject("productQcRemark",productQcRemark);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductQcRemark productQcRemark = productQcRemarkService.getById(id);
		  mv.addObject("productQcRemark",productQcRemark);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveProductQcRemarkDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductQcRemarkDetail(@Valid   ProductQcRemark productQcRemark,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductQcRemark  to update :="+productQcRemark.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productQcRemark."+fieldError.getField()+"."+fieldError.getCode();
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
    	     productQcRemark.setUpdateBy(user.getUserCode());
    	     Result validateResult=productQcRemarkService.validateUpdate(productQcRemark);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productQcRemark.getId()<=0){
             
        	  productQcRemark.setCreateBy(user.getUserCode());
        	  
              Result result=productQcRemarkService.addProductQcRemark(productQcRemark);
              result.setMessage(getLocalMessage(result.getResultCode()));  
              result.setRetObject(productQcRemark); 
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductQcRemark productQcRemarkEdit= (ProductQcRemark)( productQcRemarkService.getById(productQcRemark.getId()));
			String createByOrginal= productQcRemarkEdit.getCreateBy();
			Date   creteDatetimeOrginal= productQcRemarkEdit.getCreateDatetime();
			if(productQcRemarkEdit.getVersion()!=productQcRemark.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productQcRemarkEdit.setId(productQcRemark.getId());
       	          productQcRemarkEdit.setCode(productQcRemark.getCode());
       	          productQcRemarkEdit.setWbs(productQcRemark.getWbs());
       	          productQcRemarkEdit.setProductPlanCabinetId(productQcRemark.getProductPlanCabinetId());
       	          productQcRemarkEdit.setPlanId(productQcRemark.getPlanId());
       	          productQcRemarkEdit.setProductPlanCabinetOutputId(productQcRemark.getProductPlanCabinetOutputId());
       	          productQcRemarkEdit.setCreateBy(productQcRemark.getCreateBy());
       	          productQcRemarkEdit.setCreateDatetime(productQcRemark.getCreateDatetime());
       	          productQcRemarkEdit.setUpdateDatetime(productQcRemark.getUpdateDatetime());
       	          productQcRemarkEdit.setUpdateBy(productQcRemark.getUpdateBy());
       	          productQcRemarkEdit.setVersion(productQcRemark.getVersion());
       	          productQcRemarkEdit.setNameCn(productQcRemark.getNameCn());
       	          productQcRemarkEdit.setNameEn(productQcRemark.getNameEn());
       	          productQcRemarkEdit.setQ01001(productQcRemark.getQ01001());
       	          productQcRemarkEdit.setQ01002(productQcRemark.getQ01002());
       	          productQcRemarkEdit.setQ01003(productQcRemark.getQ01003());
       	          productQcRemarkEdit.setQ01004(productQcRemark.getQ01004());
       	          productQcRemarkEdit.setQ01005(productQcRemark.getQ01005());
       	          productQcRemarkEdit.setQ01006(productQcRemark.getQ01006());
       	          productQcRemarkEdit.setQ01007(productQcRemark.getQ01007());
       	          productQcRemarkEdit.setQ01008(productQcRemark.getQ01008());
       	          productQcRemarkEdit.setQ01009(productQcRemark.getQ01009());
       	          productQcRemarkEdit.setQ01010(productQcRemark.getQ01010());
       	          productQcRemarkEdit.setQ01011(productQcRemark.getQ01011());
       	          productQcRemarkEdit.setQ01012(productQcRemark.getQ01012());
       	          productQcRemarkEdit.setQ01013(productQcRemark.getQ01013());
       	          productQcRemarkEdit.setQ01014(productQcRemark.getQ01014());
       	          productQcRemarkEdit.setQ01015(productQcRemark.getQ01015());
       	          productQcRemarkEdit.setQ01016(productQcRemark.getQ01016());
       	          productQcRemarkEdit.setQ04001(productQcRemark.getQ04001());
       	          productQcRemarkEdit.setQ04002(productQcRemark.getQ04002());
       	          productQcRemarkEdit.setQ04003(productQcRemark.getQ04003());
       	          productQcRemarkEdit.setQ04004(productQcRemark.getQ04004());
       	          productQcRemarkEdit.setQ04005(productQcRemark.getQ04005());
       	          productQcRemarkEdit.setQ04006(productQcRemark.getQ04006());
       	          productQcRemarkEdit.setQ04007(productQcRemark.getQ04007());
       	          productQcRemarkEdit.setQ04008(productQcRemark.getQ04008());
       	          productQcRemarkEdit.setQ03001(productQcRemark.getQ03001());
       	          productQcRemarkEdit.setQ03002(productQcRemark.getQ03002());
       	          productQcRemarkEdit.setQ03003(productQcRemark.getQ03003());
       	          productQcRemarkEdit.setQ03004(productQcRemark.getQ03004());
       	          productQcRemarkEdit.setQ03005(productQcRemark.getQ03005());
       	          productQcRemarkEdit.setQ03006(productQcRemark.getQ03006());
       	          productQcRemarkEdit.setQ03007(productQcRemark.getQ03007());
       	          productQcRemarkEdit.setQ02001(productQcRemark.getQ02001());
       	          productQcRemarkEdit.setQ02002(productQcRemark.getQ02002());
       	          productQcRemarkEdit.setQ02003(productQcRemark.getQ02003());
       	          productQcRemarkEdit.setQ02004(productQcRemark.getQ02004());
       	          productQcRemarkEdit.setQ02005(productQcRemark.getQ02005());
       	          productQcRemarkEdit.setQ02006(productQcRemark.getQ02006());
       	          productQcRemarkEdit.setQ02007(productQcRemark.getQ02007());
       	          productQcRemarkEdit.setQ02008(productQcRemark.getQ02008());
       	          productQcRemarkEdit.setQ02009(productQcRemark.getQ02009());
       	          productQcRemarkEdit.setQ02010(productQcRemark.getQ02010());
       	          productQcRemarkEdit.setQ04009(productQcRemark.getQ04009());
			
			//productQcRemarkEdit.setCode(productQcRemark.getCode());
			//productQcRemarkEdit.setNameCn(productQcRemark.getNameCn());
			//productQcRemarkEdit.setNameEn(productQcRemark.getNameEn());
			
			productQcRemarkEdit.increaseVersion();
			productQcRemarkEdit.setUpdateDatetime(new Date());
			productQcRemarkEdit.setUpdateBy(user.getUserCode());
			
			productQcRemarkEdit.setCreateBy(createByOrginal);
			productQcRemarkEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productQcRemarkService.updateProductQcRemark( productQcRemarkEdit);
	        result.setRetObject(productQcRemarkEdit);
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
