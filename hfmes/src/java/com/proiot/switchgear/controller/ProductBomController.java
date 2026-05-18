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
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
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
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.ProductBominstall;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.domain.SwitchgearBom;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.product.domain.LoadProduct;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.switchgear.service.ProductBomService;
import com.proiot.switchgear.service.impl.ProductBomServiceImpl;
import com.proiot.switchgear.service.impl.ProductBominstallServiceImpl;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.switchgear.service.impl.SwitchgearBomServiceImpl;
import com.proiot.bas.domain.BasDictData;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.switchgear.view.ProductBomListExcelView;
import com.proiot.switchgear.view.ProductBomListItext5PDFView;
import com.proiot.swprocess.domain.ProductSeqflow;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/switch")
public class ProductBomController extends BaseController {
	@Autowired
	private ProductBomServiceImpl productBomService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductBomController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductBomController will destory");
	}

	@RequestMapping(value = "/productBomList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("switch/productBomList");
	    return mv;
		//return "switch/productBomList";
	}

	@RequestMapping(value = "/ajaxSearchProductBomList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductBomList(
			HttpServletRequest request) {
		logger.info("ProductBom Controller ajaxSearch ProductBom List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String seq = request.getParameter("Seq");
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

		PaginationSupport page = productBomService.findLikeCombindToPage(
				code, nameCn, seq,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateProductBom.ef")
	@ResponseBody
	public String ajaxUpdateProductBom(HttpServletRequest request) {
		System.out.println("ProductBom Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			ProductBom productBom = (ProductBom) (productBomService
					.getById(id));

			productBom.setCode(code);
			productBom.setNameCn(nameCn);
			productBom.setNameEn(nameEn);
			

			productBom.increaseVersion();
			productBom.setUpdateDatetime(new Date());
			productBomService.updateProductBom(productBom);
			logger.debug("updateproductBom nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ productBom.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductBom productBom = new ProductBom();
			productBom.setCode(code);
			productBom.setNameCn(nameCn);
			productBom.setNameEn(nameEn);
			productBom.setVersion(1);
			productBom.setUpdateDatetime(new Date());
			productBom.setCreateDatetime(new Date());
			productBomService.addProductBom(productBom);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductBomes.ef")
	@ResponseBody
	public String ajaxDeleteProductBomes(HttpServletRequest request) {
		System.out
				.println("ProductBom controller :ajaxDelete ProductBomes.ef ");
		String productBomIdStr = request.getParameter("productBomId");
		String[] productBomIdStrs = StringUtils.split(productBomIdStr, ",");
		for (int i = 0; i < productBomIdStrs.length; i++) {
			System.out
					.println("productBom controller :start delete rows  data productBom:"
							+ productBomIdStrs[i]);
			int productBomId = Integer.valueOf(productBomIdStrs[i])
					.intValue();
			//productBomService.deleteProductBom(productBomId);
			
			
			Result result=productBomService.deleteProductBom(productBomId);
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

	@RequestMapping(value = "/exportProductBomListToExcel.ef")
	public ModelAndView exportProductBomListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductBomListToExcel  rowsPerPageStr:"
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

		List retList = productBomService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		ProductBomListExcelView view = new ProductBomListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productBomList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductBomListToPDF.ef")
	public ModelAndView exportProductBomListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductBomListToPDF   rowsPerPageStr:"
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

		List retList = productBomService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :ProductBomListItext5PDFView view = new ProductBomListItext5PDFView(rectangle.rotate());
		
		ProductBomListItext5PDFView view = new ProductBomListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productBomList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductBomCurrentListToExcel.ef")
	public ModelAndView exportProductBomCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductBom current page  rowsPerPageStr:"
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

		PaginationSupport page = productBomService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productBomList", page.getItems());
		md.setView(new ProductBomListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductBomCurrentListToPDF.ef")
	public ModelAndView exportProductBomCurrentListToPDF(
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
				.println(" exportproductBomCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = productBomService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//ProductBomListItext5PDFView view = new ProductBomListItext5PDFView(rectangle.rotate());
		
		ProductBomListItext5PDFView view = new ProductBomListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productBomList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductBomList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadProductBomList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadProductBomList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductBom Controller ajaxUploadProductBomList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadProductBomListByFile(files[i]);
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
	
	
	public int uploadProductBomListByFile(MultipartFile file) {
		logger.info("uploadproductBomListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("ProductBomController ajaxUpload ProductBom List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				//
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadproductBomListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductBom productBom = new ProductBom();
						productBom.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						productBom.setNameEn(getCellFormatValue(row
								.getCell(1)));
						productBom.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//productBom.setEmail(getCellFormatValue(row.getCell(3)));
						productBom.setUpdateDatetime(new Date());
						productBom.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productBom.getCode())
								&& ! StringUtils.isBlank(productBom.getNameCn())
								&& ! StringUtils.isBlank(productBom.getNameEn())) {

							System.out.println("productBom:" + productBom.toString());
							productBomService.addProductBom(productBom);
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

	
    
   @RequestMapping(value = "/productBomEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditProductBom(HttpServletRequest request) {
		System.out.println("ProductBom controller :productBomEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/switch/productBomEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			ProductBom productBom = new ProductBom();
			mv.addObject("productBom",productBom);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ProductBom productBom = productBomService.getById(id);
		  mv.addObject("productBom",productBom);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/productBomCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditProductBomCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/switch/productBomEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		ProductBom productBom = productBomService.getById(id);
		productBom.setId(0);
		mv.addObject("productBom",productBom);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveProductBomDetail.ef")
    @ResponseBody 
    public String   ajaxSaveProductBomDetail(@Valid   ProductBom productBom,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ProductBom  to update :="+productBom.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "productBom."+fieldError.getField()+"."+fieldError.getCode();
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
    	     productBom.setUpdateBy(user.getUserCode());
    	     Result validateResult=productBomService.validateUpdate(productBom);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( productBom.getId()<=0){
             
        	  productBom.setCreateBy(user.getUserCode());
        	  
              Result result=productBomService.addProductBom(productBom);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			ProductBom productBomEdit= (ProductBom)( productBomService.getById(productBom.getId()));
			String createByOrginal= productBomEdit.getCreateBy();
			Date   creteDatetimeOrginal= productBomEdit.getCreateDatetime();
			if(productBomEdit.getVersion()!=productBom.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          productBomEdit.setId(productBom.getId());
       	          productBomEdit.setCode(productBom.getCode());
       	          productBomEdit.setNameCn(productBom.getNameCn());
       	          productBomEdit.setNameEn(productBom.getNameEn());
       	          productBomEdit.setCreateBy(productBom.getCreateBy());
       	          productBomEdit.setUpdateBy(productBom.getUpdateBy());
       	          productBomEdit.setCreateDatetime(productBom.getCreateDatetime());
       	          productBomEdit.setUpdateDatetime(productBom.getUpdateDatetime());
       	          productBomEdit.setVersion(productBom.getVersion());
       	          productBomEdit.setProductSn(productBom.getProductSn());
       	          productBomEdit.setMaterialNo(productBom.getMaterialNo());
       	          productBomEdit.setMaterialDescription(productBom.getMaterialDescription());
       	          productBomEdit.setRequiredQty(productBom.getRequiredQty());
       	          productBomEdit.setBomUnit(productBom.getBomUnit());
       	          productBomEdit.setKeyed(productBom.getKeyed());
       	          productBomEdit.setControlled(productBom.getControlled());
       	          productBomEdit.setInshort(productBom.getInshort());
       	          productBomEdit.setProcessCode(productBom.getProcessCode());
       	          productBomEdit.setPickMacaddr(productBom.getPickMacaddr());
       	          productBomEdit.setSerialSns(productBom.getSerialSns());
       	          productBomEdit.setWo(productBom.getWo());
			
			//productBomEdit.setCode(productBom.getCode());
			//productBomEdit.setNameCn(productBom.getNameCn());
			//productBomEdit.setNameEn(productBom.getNameEn());
			
			productBomEdit.increaseVersion();
			productBomEdit.setUpdateDatetime(new Date());
			productBomEdit.setUpdateBy(user.getUserCode());
			
			productBomEdit.setCreateBy(createByOrginal);
			productBomEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= productBomService.updateProductBom( productBomEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    @Autowired
    SwitchgearBomServiceImpl switchgearBomService;
    @Autowired
    ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
    @Autowired
    ProductlineSequenceServiceImpl productlineSequenceService;
    @RequestMapping(value = "/bomTrace.ef")
	@ResponseBody 
	public ModelAndView bomTrace(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("swprocess/bomTrace");
	    String sn=request.getParameter("sn");    
	    String wkMacaddr=request.getParameter("wkMacaddr");
		String seqCode="";
		if(StringUtils.isNotBlank(wkMacaddr)) {
			ProductlineWorkstation wk= productlineWorkstationService.getbyMacAddr(Integer.valueOf(wkMacaddr));
		    seqCode=wk.getProductlineseqCode();
		}
		
		
	    
	    mv.addObject("sn",sn);
	    System.out.println("sn:"+sn);
	    List<ProductPlanSwitchgear> list1= productPlanSwitchgearService.findByWbs(sn);
	    ProductPlanSwitchgear sw = list1.get(0);
	    String wbs = sw.getWbs();
	    System.out.println("wbs is" + wbs);
	    String processcode = "";
	    List<BasDictData> processlist = basDictDataService.getDataListByTypeCode("PROCESSCODE",seqCode);
	    if(processlist.size()>0) {
	    	BasDictData pitem=processlist.get(0);
	    	System.out.println("pcs工序:"+seqCode+",bom工序"+pitem.getNameCn());
	    	processcode = pitem.getNameCn();
	    }
	    
	    List<ProductBom> list= productBomService.getBomListBySn(wbs,processcode);	    
	    String categoryCode=sw.getCode().substring(9,11);
	    
	    List<BasDictData> dlist= basDictDataService.getDataListByTypeCode("AIR_CATEGORY", categoryCode);
	    if(dlist.size()>0) {
	    	BasDictData ditem=dlist.get(0);
	    	System.out.println(ditem.getNameCn());
	    	sw.setSerialTypeName(ditem.getNameCn());
	    }
	   
	    
	    List<ProductlineSequence> plist=productlineSequenceService.getAllProductlinesequenceList();
	   
	    mv.addObject("product",sw);
       
        mv.addObject("bomlist",list);
	    return mv;
		
	}
    

    @RequestMapping(value = "/bominstall.ef")
  	@ResponseBody 
  	public ModelAndView bominstall(HttpServletRequest request) {
  	    ModelAndView mv = new ModelAndView("switch/bominstall"); 
  	    String sn = request.getParameter("sn");
  	    String wbs = request.getParameter("wbs");
	  	if (sn != null && sn.length() > 0) {
	  	    sn = sn.substring(0, sn.length() - 1);
	  	}
  	    String wkMacaddr=request.getParameter("wkMacaddr");
  		String seqCode="";
 
  		
  		String[] snArray = sn.split(","); // 根据逗号分割字符串  
  		List<ProductBom> list = new ArrayList<>();
  		
  		int index = snArray.length-1;
  		
  		String wbs1 = snArray[index];
  		
  		String[] splitwbs = wbs1.split("-");
  		
  		String wbscode = splitwbs[0];
  		
  		for (int i =0;i<snArray.length-1;i++) {
  			System.out.println("bom:"+snArray[i]);
  			
  			ProductBom sub = productBomService.getBomListBymaterial(snArray[i],wbscode); // 调用服务方法获取列表
  			
  		    list.add(sub); // 将子列表添加到总列表
  		}
  		
  	    mv.addObject("sn",sn);
  	    System.out.println("sn:"+sn);
  	        
        mv.addObject("bomlist",list);
  	    return mv;
  		
  	}
    
    
    @Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchService;
    @Autowired
    ProductlineWorkstationServiceImpl productlineWorkstationService;
    

	@Autowired
	private ProductBominstallServiceImpl productBominstallService;
    
    @RequestMapping(value = "/getProductBomPageBySN.ef")
	@ResponseBody
	public PaginationSupport getBomPageByPlanCabinetSerialcode(
			HttpServletRequest request) {
		logger.info("getProductBomPageBySN.ef List----");
		String serialCode=request.getParameter("serialCode");
		logger.debug("serialCode="+ serialCode);
		ProductPlanSwitchgear switchgearBOM = productPlanSwitchService.findByCode(serialCode);
	
		ProductBominstall bominstall =  productBominstallService.findByCode(serialCode);
		   
		 
		
		String wkMacaddr=request.getParameter("wkMacaddr");
		
	
				
		  if(bominstall!=null) {
				if(wkMacaddr==null||wkMacaddr.equalsIgnoreCase("")||wkMacaddr.equalsIgnoreCase("21")) {
					if(bominstall.getOline()==1) {
						return null;
					   }
				}
			  
			   if(wkMacaddr.equalsIgnoreCase("22")||wkMacaddr.equalsIgnoreCase("23")) {
				   if(bominstall.getKaiguan()==1) {
					   Result result2 = new Result(Result.Failed);
						result2.setMessage("该气箱已经安装完成开关安装物料");
						return null;
				   }
			   }
			   if(wkMacaddr.equalsIgnoreCase("24")||wkMacaddr.equalsIgnoreCase("25")) {
				   if(bominstall.getJigou()==1) {
					   Result result2 = new Result(Result.Failed);
						result2.setMessage("该气箱已经安装完成机构安装物料");
						return null;
				   }
			   }
			   if(wkMacaddr.equalsIgnoreCase("26")||wkMacaddr.equalsIgnoreCase("27")) {
				   System.out.println("铜排安装");
				   if(bominstall.getTongpai()==1) {
					   Result result2 = new Result(Result.Failed);
						result2.setMessage("该气箱已经安装完成铜排安装物料");
						System.out.println("铜排已经安装完成本次无需安装");
						return null;
				   }
			   }
		   }
		
		String seqCode="";
		if(StringUtils.isNotBlank(wkMacaddr)) {
			ProductlineWorkstation wk= productlineWorkstationService.getbyMacAddr(Integer.valueOf(wkMacaddr));
		    seqCode=wk.getProductlineseqCode();
		}
		
		
		
		
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 200;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}
		if(StringUtils.isBlank(orderProperty)) {
			orderProperty="controlled";
		}
		if(StringUtils.isBlank(orderAsc)) {
			orderAsc="DESC";
		}
        /*** removed it when process seq is need ,2022/01/12 ,clark **/
//		seqCode=null;
		
		//2024 pan material choose
		  String processcode = "";
		  System.out.println("pcs工序:"+seqCode);
		    List<BasDictData> processlist = basDictDataService.getDataListByTypeCode("PROCESSCODE",seqCode);
		    if(processlist.size()>0) {
		    	BasDictData pitem=processlist.get(0);
		    	System.out.println("pcs工序:"+seqCode+",bom工序"+pitem.getNameCn());
		    	processcode = pitem.getNameCn();
		    }
		
		
        PaginationSupport page = productBomService.findBomCombindToPageForWorker(
        		switchgearBOM.getWbs(),processcode,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		//List retList = page.getItems();
		// return retList;
		return page;
	}
    
    @Autowired
    LoadProductServiceImpl loadProductService;
    @Autowired
    PlcStatusServiceImpl plcStatusService;
    
    @RequestMapping(value = "/getProductBomPageByIPAddr.ef")
	@ResponseBody
	public PaginationSupport getProductBomPageByIPAddr(
			HttpServletRequest request) {
		logger.info("getProductBomPageByIPAddr----");
		
		
		String clientIP = request.getRemoteAddr();
		int wkMacaddr=0;
		String seqCode="";
		ProductlineWorkstation wk=productlineWorkstationService.getbyIPAddress(clientIP);
		if(wk!=null) {
			wkMacaddr=wk.getMacAddr();
			seqCode=wk.getProductlineseqCode();
		}
		
		String serialCode="";
		
		PlcStatus plcStatus=plcStatusService.getByMacAddr(Integer.valueOf(wkMacaddr));
		if(plcStatus!=null) {
			if(plcStatus.getPlatformCode()>0) {
				LoadProduct lp= loadProductService.getByPlatform(plcStatus.getPlatformCode());
				if(lp!=null){
					serialCode=lp.getSerialCode();
				}
			}
		}
		
		
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 200;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}
		if(StringUtils.isBlank(orderProperty)) {
			orderProperty="controlled";
		}
		if(StringUtils.isBlank(orderAsc)) {
			orderAsc="DESC";
		}
        ProductPlanSwitchgear product= productPlanSwitchService.findByCode(serialCode);
        int productId=-1;
        if(product!=null) {
           	productId= product.getId();
        }
		/*PaginationSupport page = cabinetBomService.findBomCombindToPage(
				Integer.valueOf(planCabinetId).intValue(),
				startIndex, rowsPerPage, orderProperty, orderAsc);*/
        
        PaginationSupport page = productBomService.findBomCombindToPageForWorker(
        		serialCode,seqCode,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		//List retList = page.getItems();
		// return retList;
		return page;

	}
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
