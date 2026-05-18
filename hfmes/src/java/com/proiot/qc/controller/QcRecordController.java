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
import javax.servlet.http.HttpServletResponse;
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
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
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
import com.proiot.qc.domain.QcProductInfo;
import com.proiot.qc.domain.QcRecord;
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
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.product.service.impl.ProductParametersServiceImpl;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.qc.service.QcRecordService;
import com.proiot.qc.service.impl.QCSendService;
import com.proiot.qc.service.impl.QcRecordServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qc.view.QcRecordListExcelView;
import com.proiot.qc.view.QcRecordListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.productPlanRouterService;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class QcRecordController extends BaseController {
	@Autowired
	private QcRecordServiceImpl qcRecordService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	@Autowired
	private PlcStatusServiceImpl plcStatusService;
	@Autowired
	private LoadProductServiceImpl loadProductService;
	@Autowired
	private ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@Autowired
	private ProductPlanBreakerServiceImpl productPlanBreakerService;
	@Autowired
	ProductParametersServiceImpl productParametersService;

	@PostConstruct
	public void register() {
		logger.debug("QcRecordController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QcRecordController will destory");
	}

	@RequestMapping(value = "/qcRecordList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/qcRecordList");
	    return mv;
		//return "qc/qcRecordList";
	}

	@RequestMapping(value = "/getQcRecordList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQcRecordList(
			HttpServletRequest request) {
		logger.info("QcRecord Controller getQcRecordList.ef List----");

		String wbs = request.getParameter("wbs");
		String testType = request.getParameter("testType");
		String sn = request.getParameter("code");
		String startDate=request.getParameter("startDate");
		String endDate=request.getParameter("endDate");
		String result=request.getParameter("result");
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
		
		if(StringUtils.isNotBlank(wbs)) {
//			 wbs=wbs.toUpperCase();
//			 if(!wbs.startsWith("P"))wbs="P"+wbs;
		}
		if(StringUtils.isNotBlank(sn)) {
//			 sn=sn.toUpperCase();
//			 if(!sn.startsWith("P"))sn="P"+sn;
		}

		PaginationSupport page = qcRecordService.findLikeCombindToPage2(sn,
				 wbs, testType,startDate,endDate,result,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	
	@RequestMapping(value = "/qcReportList.ef")
	@ResponseBody 
	public ModelAndView qcreport() {
	    ModelAndView mv = new ModelAndView("qc/qcReportList");
	    return mv;
		
	}

	

	@RequestMapping(value = "/ajaxUpdateQcRecord.ef")
	@ResponseBody
	public String ajaxUpdateQcRecord(HttpServletRequest request) {
		System.out.println("QcRecord Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			QcRecord qcRecord = (QcRecord) (qcRecordService
					.getById(id));

			qcRecord.setCode(code);
			qcRecord.setNameCn(nameCn);
			qcRecord.setNameEn(nameEn);
			

			qcRecord.increaseVersion();
			qcRecord.setUpdateDatetime(new Date());
			qcRecordService.updateQcRecord(qcRecord);
			logger.debug("updateqcRecord nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qcRecord.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			QcRecord qcRecord = new QcRecord();
			qcRecord.setCode(code);
			qcRecord.setNameCn(nameCn);
			qcRecord.setNameEn(nameEn);
			qcRecord.setVersion(1);
			qcRecord.setUpdateDatetime(new Date());
			qcRecord.setCreateDatetime(new Date());
			qcRecordService.addQcRecord(qcRecord);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteQcRecordes.ef")
	@ResponseBody
	public String ajaxDeleteQcRecordes(HttpServletRequest request) {
		System.out
				.println("QcRecord controller :ajaxDelete QcRecordes.ef ");
		String qcRecordIdStr = request.getParameter("qcRecordId");
		String[] qcRecordIdStrs = StringUtils.split(qcRecordIdStr, ",");
		for (int i = 0; i < qcRecordIdStrs.length; i++) {
			System.out
					.println("qcRecord controller :start delete rows  data qcRecord:"
							+ qcRecordIdStrs[i]);
			int qcRecordId = Integer.valueOf(qcRecordIdStrs[i])
					.intValue();
			//qcRecordService.deleteQcRecord(qcRecordId);
			
			
			Result result=qcRecordService.deleteQcRecord(qcRecordId);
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

	@RequestMapping(value = "/exportQcRecordListToExcel.ef")
	public ModelAndView exportQcRecordListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQcRecordListToExcel  rowsPerPageStr:"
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

		List retList = qcRecordService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QcRecordListExcelView view = new QcRecordListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qcRecordList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcRecordListToPDF.ef")
	public ModelAndView exportQcRecordListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQcRecordListToPDF   rowsPerPageStr:"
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

		List retList = qcRecordService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QcRecordListItext5PDFView view = new QcRecordListItext5PDFView(rectangle.rotate());
		
		QcRecordListItext5PDFView view = new QcRecordListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcRecordList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcRecordCurrentListToExcel.ef")
	public ModelAndView exportQcRecordCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportqcRecord current page  rowsPerPageStr:"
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

		PaginationSupport page = qcRecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qcRecordList", page.getItems());
		md.setView(new QcRecordListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQcRecordCurrentListToPDF.ef")
	public ModelAndView exportQcRecordCurrentListToPDF(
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
				.println(" exportqcRecordCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = qcRecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QcRecordListItext5PDFView view = new QcRecordListItext5PDFView(rectangle.rotate());
		
		QcRecordListItext5PDFView view = new QcRecordListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcRecordList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQcRecordList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQcRecordList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQcRecordList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("QcRecord Controller ajaxUploadQcRecordList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQcRecordListByFile(files[i]);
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
	
	
	public int uploadQcRecordListByFile(MultipartFile file) {
		logger.info("uploadqcRecordListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QcRecordController ajaxUpload QcRecord List.ef- is not empty ,file name:"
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
				//Sheet sheet = wb.getSheetAt(0);
				//Row row = sheet.getRow(0);
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadqcRecordListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						QcRecord qcRecord = new QcRecord();
						qcRecord.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qcRecord.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qcRecord.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qcRecord.setEmail(getCellFormatValue(row.getCell(3)));
						qcRecord.setUpdateDatetime(new Date());
						qcRecord.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qcRecord.getCode())
								&& ! StringUtils.isBlank(qcRecord.getNameCn())
								&& ! StringUtils.isBlank(qcRecord.getNameEn())) {

							System.out.println("qcRecord:" + qcRecord.toString());
							qcRecordService.addQcRecord(qcRecord);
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

	
    
   @RequestMapping(value = "/qcRecordEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQcRecord(HttpServletRequest request) {
		System.out.println("QcRecord controller :qcRecordEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/qcRecordEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QcRecord qcRecord = new QcRecord();
			mv.addObject("qcRecord",qcRecord);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QcRecord qcRecord = qcRecordService.getById(id);
		  mv.addObject("qcRecord",qcRecord);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/qcRecordCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditQcRecordCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qc/qcRecordEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		QcRecord qcRecord = qcRecordService.getById(id);
		qcRecord.setId(0);
		mv.addObject("qcRecord",qcRecord);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveQcRecordDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQcRecordDetail(@Valid   QcRecord qcRecord,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update QcRecord  to update :="+qcRecord.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qcRecord."+fieldError.getField()+"."+fieldError.getCode();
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
    	     qcRecord.setUpdateBy(user.getUserCode());
    	     Result validateResult=qcRecordService.validateUpdate(qcRecord);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qcRecord.getId()<=0){
             
        	  qcRecord.setCreateBy(user.getUserCode());
        	  
              Result result=qcRecordService.addQcRecord(qcRecord);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			QcRecord qcRecordEdit= (QcRecord)( qcRecordService.getById(qcRecord.getId()));
			String createByOrginal= qcRecordEdit.getCreateBy();
			Date   creteDatetimeOrginal= qcRecordEdit.getCreateDatetime();
			if(qcRecordEdit.getVersion()!=qcRecord.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qcRecordEdit.setId(qcRecord.getId());
       	          qcRecordEdit.setCode(qcRecord.getCode());
       	          qcRecordEdit.setNameEn(qcRecord.getNameEn());
       	          qcRecordEdit.setNameCn(qcRecord.getNameCn());
       	          qcRecordEdit.setVersion(qcRecord.getVersion());
       	          qcRecordEdit.setCreateDatetime(qcRecord.getCreateDatetime());
       	          qcRecordEdit.setUpdateDatetime(qcRecord.getUpdateDatetime());
       	          qcRecordEdit.setCreateBy(qcRecord.getCreateBy());
       	          qcRecordEdit.setUpdateBy(qcRecord.getUpdateBy());
       	          qcRecordEdit.setStationCode(qcRecord.getStationCode());
       	          qcRecordEdit.setProductId(qcRecord.getProductId());
       	          qcRecordEdit.setProductType(qcRecord.getProductType());
       	          qcRecordEdit.setBeginTime(qcRecord.getBeginTime());
       	          qcRecordEdit.setEndTime(qcRecord.getEndTime());
       	          qcRecordEdit.setResult(qcRecord.getResult());
			
			//qcRecordEdit.setCode(qcRecord.getCode());
			//qcRecordEdit.setNameCn(qcRecord.getNameCn());
			//qcRecordEdit.setNameEn(qcRecord.getNameEn());
			
			qcRecordEdit.increaseVersion();
			qcRecordEdit.setUpdateDatetime(new Date());
			qcRecordEdit.setUpdateBy(user.getUserCode());
			
			qcRecordEdit.setCreateBy(createByOrginal);
			qcRecordEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qcRecordService.updateQcRecord( qcRecordEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    
    QCSendService qcService = new QCSendService();
    @RequestMapping(value="/sendparasToGuoyi.ad", method = RequestMethod.POST)
	@ResponseBody
	public String sendParasToGuoyiByProduct(@RequestBody Map<String, Object> requestBody, HttpServletResponse response) throws Exception{
		try {
			String wkaddr = (String) requestBody.get("wkaddr");
			System.out.println("mohe wk is" + wkaddr);
			PlcStatus plcMoheStatus = plcStatusService.getByMacAddr(Integer.parseInt(wkaddr));
			LoadProduct moheProduct = loadProductService.getByPlatform(plcMoheStatus.getPlatformCode());
			if (moheProduct == null) {
				System.out.println("no product");
				Result result = new Result(Result.Failed);
				result.setMessage("no product");
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
//			ProductPlanSwitchgear switchgear = productPlanSwitchgearService.findByCode(moheProduct.getSerialCode());
			QcProductInfo info = productParametersService.getQcProductInfoYiTest(moheProduct.getSerialCode());
			qcService.sendProductInfo(info, "xmhf");
		} catch (Exception e) {
			// TODO: handle exception
		}
		Result result = new Result(Result.Success);
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}
    
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
