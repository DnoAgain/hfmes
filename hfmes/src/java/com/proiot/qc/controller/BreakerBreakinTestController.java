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
import com.proiot.qc.domain.BreakerBreakinTest;
import com.proiot.qc.domain.ProductTestHead;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qc.service.BreakerBreakinTestService;
import com.proiot.qc.service.impl.BreakerBreakinTestServiceImpl;
import com.proiot.qc.service.impl.ProductTestHeadServiceImpl;
import com.proiot.qc.view.BreakerBreakinTestListExcelView;
import com.proiot.qc.view.BreakerBreakinTestListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class BreakerBreakinTestController extends BaseController {
	@Autowired
	private BreakerBreakinTestServiceImpl breakerBreakinTestService;

	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	@Autowired
	private ProductTestHeadServiceImpl testHeaderService;
	
	@PostConstruct
	public void register() {
		logger.debug("BreakerBreakinTestController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end BreakerBreakinTestController will destory");
	}

	@RequestMapping(value = "/breakerBreakinTestList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/breakerBreakinTestList");
	    List<ProductlineWorkstation> workstationcodeList=productlineWorkstationService.getWorkstationsForMohe();
	    mv.addObject("workstationcodeList", workstationcodeList);
	    return mv;
		//return "qc/breakerBreakinTestList";
	}
	
	@RequestMapping(value = "/breakerBreakinTestListForoutput.ef")
	@ResponseBody 
	public ModelAndView breakerBreakinTestListForoutput(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("qc/breakerBreakinTestListForoutput");
	    String code=request.getParameter("code");
	    mv.addObject("code", code);
	    return mv;
	}

	@RequestMapping(value = "/ajaxSearchBreakerBreakinTestList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchBreakerBreakinTestList(
			HttpServletRequest request) {
		logger.info("BreakerBreakinTest Controller ajaxSearch BreakerBreakinTest List----");

		
		String code = request.getParameter("code");
		String orderCode=request.getParameter("orderCode");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		String result=request.getParameter("result");
		System.out.println("ajaxSearchBreakerBreakinTestList result="+result+",ordercode="+orderCode
				+",startIndexStr="+startIndexStr+",rowsPerPageStr="+rowsPerPageStr+",orderProperty="+orderProperty
				+",orderAsc="+orderAsc);
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = breakerBreakinTestService.findLikeCombindToPage2(
				code, result, orderCode,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateBreakerBreakinTest.ef")
	@ResponseBody
	public String ajaxUpdateBreakerBreakinTest(HttpServletRequest request) {
		System.out.println("BreakerBreakinTest Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			BreakerBreakinTest breakerBreakinTest = (BreakerBreakinTest) (breakerBreakinTestService
					.getById(id));

			breakerBreakinTest.setCode(code);
			breakerBreakinTest.setNameCn(nameCn);
			breakerBreakinTest.setNameEn(nameEn);
			

			breakerBreakinTest.increaseVersion();
			breakerBreakinTest.setUpdateDatetime(new Date());
			breakerBreakinTestService.updateBreakerBreakinTest(breakerBreakinTest);
			logger.debug("updatebreakerBreakinTest nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ breakerBreakinTest.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			BreakerBreakinTest breakerBreakinTest = new BreakerBreakinTest();
			breakerBreakinTest.setCode(code);
			breakerBreakinTest.setNameCn(nameCn);
			breakerBreakinTest.setNameEn(nameEn);
			breakerBreakinTest.setVersion(1);
			breakerBreakinTest.setUpdateDatetime(new Date());
			breakerBreakinTest.setCreateDatetime(new Date());
			breakerBreakinTestService.addBreakerBreakinTest(breakerBreakinTest);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteBreakerBreakinTestes.ef")
	@ResponseBody
	public String ajaxDeleteBreakerBreakinTestes(HttpServletRequest request) {
		System.out
				.println("BreakerBreakinTest controller :ajaxDelete BreakerBreakinTestes.ef ");
		String breakerBreakinTestIdStr = request.getParameter("breakerBreakinTestId");
		String[] breakerBreakinTestIdStrs = StringUtils.split(breakerBreakinTestIdStr, ",");
		for (int i = 0; i < breakerBreakinTestIdStrs.length; i++) {
			System.out
					.println("breakerBreakinTest controller :start delete rows  data breakerBreakinTest:"
							+ breakerBreakinTestIdStrs[i]);
			int breakerBreakinTestId = Integer.valueOf(breakerBreakinTestIdStrs[i])
					.intValue();
			breakerBreakinTestService.deleteBreakerBreakinTest(breakerBreakinTestId);
			
			ProductTestHead tHead=testHeaderService.getByRecordId(breakerBreakinTestId, 1);
			testHeaderService.deleteProductTestHead(tHead);
			
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportBreakerBreakinTestListToExcel.ef")
	public ModelAndView exportBreakerBreakinTestListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportBreakerBreakinTestListToExcel  rowsPerPageStr:"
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

		List retList = breakerBreakinTestService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		BreakerBreakinTestListExcelView view = new BreakerBreakinTestListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("breakerBreakinTestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportBreakerBreakinTestListToPDF.ef")
	public ModelAndView exportBreakerBreakinTestListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportBreakerBreakinTestListToPDF   rowsPerPageStr:"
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

		List retList = breakerBreakinTestService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :BreakerBreakinTestListItext5PDFView view = new BreakerBreakinTestListItext5PDFView(rectangle.rotate());
		
		BreakerBreakinTestListItext5PDFView view = new BreakerBreakinTestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("breakerBreakinTestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportBreakerBreakinTestCurrentListToExcel.ef")
	public ModelAndView exportBreakerBreakinTestCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportbreakerBreakinTest current page  rowsPerPageStr:"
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

		PaginationSupport page = breakerBreakinTestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("breakerBreakinTestList", page.getItems());
		md.setView(new BreakerBreakinTestListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportBreakerBreakinTestCurrentListToPDF.ef")
	public ModelAndView exportBreakerBreakinTestCurrentListToPDF(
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
				.println(" exportbreakerBreakinTestCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = breakerBreakinTestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//BreakerBreakinTestListItext5PDFView view = new BreakerBreakinTestListItext5PDFView(rectangle.rotate());
		
		BreakerBreakinTestListItext5PDFView view = new BreakerBreakinTestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("breakerBreakinTestList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadBreakerBreakinTestList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadBreakerBreakinTestList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadBreakerBreakinTestList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("BreakerBreakinTest Controller ajaxUploadBreakerBreakinTestList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadBreakerBreakinTestListByFile(files[i]);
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
	
	
	public int uploadBreakerBreakinTestListByFile(MultipartFile file) {
		logger.info("uploadbreakerBreakinTestListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("BreakerBreakinTestController ajaxUpload BreakerBreakinTest List.ef- is not empty ,file name:"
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
					logger.debug("uploadbreakerBreakinTestListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						BreakerBreakinTest breakerBreakinTest = new BreakerBreakinTest();
						breakerBreakinTest.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						breakerBreakinTest.setNameEn(getCellFormatValue(row
								.getCell(1)));
						breakerBreakinTest.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//breakerBreakinTest.setEmail(getCellFormatValue(row.getCell(3)));
						breakerBreakinTest.setUpdateDatetime(new Date());
						breakerBreakinTest.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(breakerBreakinTest.getCode())
								&& ! StringUtils.isBlank(breakerBreakinTest.getNameCn())
								&& ! StringUtils.isBlank(breakerBreakinTest.getNameEn())) {

							System.out.println("breakerBreakinTest:" + breakerBreakinTest.toString());
							breakerBreakinTestService.addBreakerBreakinTest(breakerBreakinTest);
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

	
    
   @RequestMapping(value = "/breakerBreakinTestEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditBreakerBreakinTest(HttpServletRequest request) {
		System.out.println("BreakerBreakinTest controller :breakerBreakinTestEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/breakerBreakinTestEdit");
		String idStr=  request.getParameter("id");
		String page=request.getParameter("page");
		mv.addObject("pageEdit", page);
		List<ProductlineWorkstation> workstationcodeList=productlineWorkstationService.getWorkstationsForMohe();
	    mv.addObject("workstationcodeList", workstationcodeList);
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			BreakerBreakinTest breakerBreakinTest = new BreakerBreakinTest();
			mv.addObject("breakerBreakinTest",breakerBreakinTest);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  BreakerBreakinTest breakerBreakinTest = breakerBreakinTestService.getById(id);
		  mv.addObject("breakerBreakinTest",breakerBreakinTest);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveBreakerBreakinTestDetail.ef")
    @ResponseBody 
    public String   ajaxSaveBreakerBreakinTestDetail(@Valid   BreakerBreakinTest breakerBreakinTest,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update BreakerBreakinTest  to update :="+breakerBreakinTest.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "breakerBreakinTest."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( breakerBreakinTest.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  breakerBreakinTest.setCreateBy(user.getUserCode());
        	  breakerBreakinTest.setUpdateBy(user.getUserCode());
              Result result=breakerBreakinTestService.addBreakerBreakinTest(breakerBreakinTest);
              result.setMessage(getLocalMessage(result.getResultCode()));   
              if(result.getResultCode().equalsIgnoreCase(Result.Success)){
	              ProductTestHead tHead= new ProductTestHead();
	              tHead.setTestType(1);
	              tHead.setCode(breakerBreakinTest.getCode());
	              tHead.setRecordId(breakerBreakinTest.getId());
	              tHead.setNameCn(breakerBreakinTest.getNameCn());
	              tHead.setNameEn(breakerBreakinTest.getNameEn());
	              tHead.setStartTime(breakerBreakinTest.getStartTime());
	              tHead.setEndTime(breakerBreakinTest.getEndTime());
	              tHead.setResult(breakerBreakinTest.getResult());
	              tHead.setCreateBy(breakerBreakinTest.getCreateBy());
	              tHead.setUpdateBy(breakerBreakinTest.getUpdateBy());
	              tHead.setCreateDatetime(breakerBreakinTest.getCreateDatetime());
	              tHead.setUpdateDatetime(breakerBreakinTest.getUpdateDatetime());
	              tHead.setWorkstationCode(breakerBreakinTest.getWorkstationCode());
	              testHeaderService.addProductTestHead(tHead);
              }
              
              
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			BreakerBreakinTest breakerBreakinTestEdit= (BreakerBreakinTest)( breakerBreakinTestService.getById(breakerBreakinTest.getId()));
			if(breakerBreakinTestEdit.getVersion()!=breakerBreakinTest.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          breakerBreakinTestEdit.setId(breakerBreakinTest.getId());
       	          breakerBreakinTestEdit.setCode(breakerBreakinTest.getCode());
       	          breakerBreakinTestEdit.setNameCn(breakerBreakinTest.getNameCn());
       	          breakerBreakinTestEdit.setNameEn(breakerBreakinTest.getNameEn());
       	          breakerBreakinTestEdit.setCreateBy(breakerBreakinTest.getCreateBy());
       	          breakerBreakinTestEdit.setUpdateBy(breakerBreakinTest.getUpdateBy());
       	          breakerBreakinTestEdit.setCreateDatetime(breakerBreakinTest.getCreateDatetime());
       	          breakerBreakinTestEdit.setUpdateDatetime(breakerBreakinTest.getUpdateDatetime());
       	          breakerBreakinTestEdit.setVersion(breakerBreakinTest.getVersion());
       	          breakerBreakinTestEdit.setBreakerTypeCode(breakerBreakinTest.getBreakerTypeCode());
       	          breakerBreakinTestEdit.setStartTime(breakerBreakinTest.getStartTime());
       	          breakerBreakinTestEdit.setEndTime(breakerBreakinTest.getEndTime());
       	          breakerBreakinTestEdit.setResult(breakerBreakinTest.getResult());
       	          breakerBreakinTestEdit.setCountOfRatedvoltage(breakerBreakinTest.getCountOfRatedvoltage());
       	          breakerBreakinTestEdit.setCountOfLowvoltate(breakerBreakinTest.getCountOfLowvoltate());
       	          breakerBreakinTestEdit.setCountOfHightvoltage(breakerBreakinTest.getCountOfHightvoltage());
       	          breakerBreakinTestEdit.setWorkstationCode(breakerBreakinTest.getWorkstationCode());
       	          breakerBreakinTestEdit.setReCloseCount(breakerBreakinTest.getReCloseCount());
			//breakerBreakinTestEdit.setCode(breakerBreakinTest.getCode());
			//breakerBreakinTestEdit.setNameCn(breakerBreakinTest.getNameCn());
			//breakerBreakinTestEdit.setNameEn(breakerBreakinTest.getNameEn());
			breakerBreakinTestEdit.increaseVersion();
			breakerBreakinTestEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    breakerBreakinTestEdit.setUpdateBy(user.getUserCode());
 
       	    
	        Result result= breakerBreakinTestService.updateBreakerBreakinTest( breakerBreakinTestEdit);
	        
	        ProductTestHead tHead=testHeaderService.getByRecordId(breakerBreakinTestEdit.getId(), 1);
	        if(tHead==null){
	        	result.setMessage(getLocalMessage(result.getResultCode()));
	        	return com.alibaba.fastjson.JSON.toJSONString(result);
	        }
	        tHead.setNameCn(breakerBreakinTestEdit.getNameCn());
            tHead.setNameEn(breakerBreakinTestEdit.getNameEn());
            tHead.setStartTime(breakerBreakinTestEdit.getStartTime());
            tHead.setEndTime(breakerBreakinTestEdit.getEndTime());
            tHead.setResult(breakerBreakinTestEdit.getResult());
            tHead.setCreateBy(breakerBreakinTestEdit.getCreateBy());
            tHead.setUpdateBy(breakerBreakinTestEdit.getUpdateBy());
            tHead.setCreateDatetime(breakerBreakinTestEdit.getCreateDatetime());
            tHead.setUpdateDatetime(breakerBreakinTestEdit.getUpdateDatetime());
            tHead.setWorkstationCode(breakerBreakinTestEdit.getWorkstationCode());
	        testHeaderService.updateProductTestHead(tHead);
	        result.setMessage(getLocalMessage(result.getResultCode()));
	        
	        
	     
            
            
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
