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
import com.proiot.qc.domain.BreakerWithstandvoltageTest;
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
import com.proiot.qc.service.BreakerWithstandvoltageTestService;
import com.proiot.qc.service.impl.BreakerWithstandvoltageTestServiceImpl;
import com.proiot.qc.service.impl.ProductTestHeadServiceImpl;
import com.proiot.qc.view.BreakerWithstandvoltageTestListExcelView;
import com.proiot.qc.view.BreakerWithstandvoltageTestListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class BreakerWithstandvoltageTestController extends BaseController {
	@Autowired
	private BreakerWithstandvoltageTestServiceImpl breakerWithstandvoltageTestService;
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	@Autowired
	private ProductTestHeadServiceImpl testHeaderService;
	
	@PostConstruct
	public void register() {
		logger.debug("BreakerWithstandvoltageTestController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end BreakerWithstandvoltageTestController will destory");
	}

	@RequestMapping(value = "/breakerWithstandvoltageTestList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/breakerWithstandvoltageTestList");
	    List<ProductlineWorkstation> workstationcodeList=productlineWorkstationService.getWorkstationsForWithstandVoltage();
	    mv.addObject("workstationcodeList", workstationcodeList);
	    return mv;
		//return "qc/breakerWithstandvoltageTestList";
	}
	
	@RequestMapping(value = "/breakerWithstandvoltageTestListForoutput.ef")
	@ResponseBody 
	public ModelAndView breakerWithstandvoltageTestListForoutput(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("qc/breakerWithstandvoltageTestListForoutput");
	    String code=request.getParameter("code");
	    mv.addObject("code", code);
	    return mv;
	}

	@RequestMapping(value = "/ajaxSearchBreakerWithstandvoltageTestList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchBreakerWithstandvoltageTestList(
			HttpServletRequest request) {
		logger.info("BreakerWithstandvoltageTest Controller ajaxSearch BreakerWithstandvoltageTest List----");

		
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		String result=request.getParameter("result");
		String orderCode=request.getParameter("orderCode");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = breakerWithstandvoltageTestService.findLikeCombindToPage2
				(code, result,orderCode, startIndex, rowsPerPage, orderProperty, orderAsc);
				
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateBreakerWithstandvoltageTest.ef")
	@ResponseBody
	public String ajaxUpdateBreakerWithstandvoltageTest(HttpServletRequest request) {
		System.out.println("BreakerWithstandvoltageTest Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			BreakerWithstandvoltageTest breakerWithstandvoltageTest = (BreakerWithstandvoltageTest) (breakerWithstandvoltageTestService
					.getById(id));

			breakerWithstandvoltageTest.setCode(code);
			breakerWithstandvoltageTest.setNameCn(nameCn);
			breakerWithstandvoltageTest.setNameEn(nameEn);
			

			breakerWithstandvoltageTest.increaseVersion();
			breakerWithstandvoltageTest.setUpdateDatetime(new Date());
			breakerWithstandvoltageTestService.updateBreakerWithstandvoltageTest(breakerWithstandvoltageTest);
			logger.debug("updatebreakerWithstandvoltageTest nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ breakerWithstandvoltageTest.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			BreakerWithstandvoltageTest breakerWithstandvoltageTest = new BreakerWithstandvoltageTest();
			breakerWithstandvoltageTest.setCode(code);
			breakerWithstandvoltageTest.setNameCn(nameCn);
			breakerWithstandvoltageTest.setNameEn(nameEn);
			breakerWithstandvoltageTest.setVersion(1);
			breakerWithstandvoltageTest.setUpdateDatetime(new Date());
			breakerWithstandvoltageTest.setCreateDatetime(new Date());
			breakerWithstandvoltageTestService.addBreakerWithstandvoltageTest(breakerWithstandvoltageTest);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteBreakerWithstandvoltageTestes.ef")
	@ResponseBody
	public String ajaxDeleteBreakerWithstandvoltageTestes(HttpServletRequest request) {
		System.out
				.println("BreakerWithstandvoltageTest controller :ajaxDelete BreakerWithstandvoltageTestes.ef ");
		String breakerWithstandvoltageTestIdStr = request.getParameter("breakerWithstandvoltageTestId");
		String[] breakerWithstandvoltageTestIdStrs = StringUtils.split(breakerWithstandvoltageTestIdStr, ",");
		for (int i = 0; i < breakerWithstandvoltageTestIdStrs.length; i++) {
			System.out
					.println("breakerWithstandvoltageTest controller :start delete rows  data breakerWithstandvoltageTest:"
							+ breakerWithstandvoltageTestIdStrs[i]);
			int breakerWithstandvoltageTestId = Integer.valueOf(breakerWithstandvoltageTestIdStrs[i])
					.intValue();
			breakerWithstandvoltageTestService.deleteBreakerWithstandvoltageTest(breakerWithstandvoltageTestId);
			
			ProductTestHead tHead=testHeaderService.getByRecordId(breakerWithstandvoltageTestId, 2);
			testHeaderService.deleteProductTestHead(tHead);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportBreakerWithstandvoltageTestListToExcel.ef")
	public ModelAndView exportBreakerWithstandvoltageTestListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportBreakerWithstandvoltageTestListToExcel  rowsPerPageStr:"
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

		List retList = breakerWithstandvoltageTestService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		BreakerWithstandvoltageTestListExcelView view = new BreakerWithstandvoltageTestListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("breakerWithstandvoltageTestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportBreakerWithstandvoltageTestListToPDF.ef")
	public ModelAndView exportBreakerWithstandvoltageTestListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportBreakerWithstandvoltageTestListToPDF   rowsPerPageStr:"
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

		List retList = breakerWithstandvoltageTestService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :BreakerWithstandvoltageTestListItext5PDFView view = new BreakerWithstandvoltageTestListItext5PDFView(rectangle.rotate());
		
		BreakerWithstandvoltageTestListItext5PDFView view = new BreakerWithstandvoltageTestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("breakerWithstandvoltageTestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportBreakerWithstandvoltageTestCurrentListToExcel.ef")
	public ModelAndView exportBreakerWithstandvoltageTestCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportbreakerWithstandvoltageTest current page  rowsPerPageStr:"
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

		PaginationSupport page = breakerWithstandvoltageTestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("breakerWithstandvoltageTestList", page.getItems());
		md.setView(new BreakerWithstandvoltageTestListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportBreakerWithstandvoltageTestCurrentListToPDF.ef")
	public ModelAndView exportBreakerWithstandvoltageTestCurrentListToPDF(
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
				.println(" exportbreakerWithstandvoltageTestCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = breakerWithstandvoltageTestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//BreakerWithstandvoltageTestListItext5PDFView view = new BreakerWithstandvoltageTestListItext5PDFView(rectangle.rotate());
		
		BreakerWithstandvoltageTestListItext5PDFView view = new BreakerWithstandvoltageTestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("breakerWithstandvoltageTestList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadBreakerWithstandvoltageTestList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadBreakerWithstandvoltageTestList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadBreakerWithstandvoltageTestList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("BreakerWithstandvoltageTest Controller ajaxUploadBreakerWithstandvoltageTestList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadBreakerWithstandvoltageTestListByFile(files[i]);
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
	
	
	public int uploadBreakerWithstandvoltageTestListByFile(MultipartFile file) {
		logger.info("uploadbreakerWithstandvoltageTestListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("BreakerWithstandvoltageTestController ajaxUpload BreakerWithstandvoltageTest List.ef- is not empty ,file name:"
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
					logger.debug("uploadbreakerWithstandvoltageTestListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						BreakerWithstandvoltageTest breakerWithstandvoltageTest = new BreakerWithstandvoltageTest();
						breakerWithstandvoltageTest.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						breakerWithstandvoltageTest.setNameEn(getCellFormatValue(row
								.getCell(1)));
						breakerWithstandvoltageTest.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//breakerWithstandvoltageTest.setEmail(getCellFormatValue(row.getCell(3)));
						breakerWithstandvoltageTest.setUpdateDatetime(new Date());
						breakerWithstandvoltageTest.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(breakerWithstandvoltageTest.getCode())
								&& ! StringUtils.isBlank(breakerWithstandvoltageTest.getNameCn())
								&& ! StringUtils.isBlank(breakerWithstandvoltageTest.getNameEn())) {

							System.out.println("breakerWithstandvoltageTest:" + breakerWithstandvoltageTest.toString());
							breakerWithstandvoltageTestService.addBreakerWithstandvoltageTest(breakerWithstandvoltageTest);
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

	
    
   @RequestMapping(value = "/breakerWithstandvoltageTestEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditBreakerWithstandvoltageTest(HttpServletRequest request) {
		System.out.println("BreakerWithstandvoltageTest controller :breakerWithstandvoltageTestEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/breakerWithstandvoltageTestEdit");
		String idStr=  request.getParameter("id"); 
		List<ProductlineWorkstation> workstationcodeList=productlineWorkstationService.getWorkstationsForWithstandVoltage();
		mv.addObject("workstationcodeList", workstationcodeList);
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			BreakerWithstandvoltageTest breakerWithstandvoltageTest = new BreakerWithstandvoltageTest();
			mv.addObject("breakerWithstandvoltageTest",breakerWithstandvoltageTest);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  BreakerWithstandvoltageTest breakerWithstandvoltageTest = breakerWithstandvoltageTestService.getById(id);
		  mv.addObject("breakerWithstandvoltageTest",breakerWithstandvoltageTest);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveBreakerWithstandvoltageTestDetail.ef")
    @ResponseBody 
    public String   ajaxSaveBreakerWithstandvoltageTestDetail(@Valid   BreakerWithstandvoltageTest breakerWithstandvoltageTest,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update BreakerWithstandvoltageTest  to update :="+breakerWithstandvoltageTest.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "breakerWithstandvoltageTest."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( breakerWithstandvoltageTest.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  breakerWithstandvoltageTest.setCreateBy(user.getUserCode());
        	  breakerWithstandvoltageTest.setUpdateBy(user.getUserCode());
              Result result=breakerWithstandvoltageTestService.addBreakerWithstandvoltageTest(breakerWithstandvoltageTest);
              result.setMessage(getLocalMessage(result.getResultCode()));   
              
              if(result.getResultCode().equalsIgnoreCase(Result.Success)){
              
              ProductTestHead tHead= new ProductTestHead();
              tHead.setTestType(2);
              tHead.setCode(breakerWithstandvoltageTest.getCode());
              tHead.setRecordId(breakerWithstandvoltageTest.getId());
              tHead.setNameCn(breakerWithstandvoltageTest.getNameCn());
              tHead.setNameEn(breakerWithstandvoltageTest.getNameEn());
              tHead.setStartTime(breakerWithstandvoltageTest.getStartTime());
              tHead.setEndTime(breakerWithstandvoltageTest.getEndTime());
              tHead.setResult(breakerWithstandvoltageTest.getResult());
              
              tHead.setCreateBy(breakerWithstandvoltageTest.getCreateBy());
              tHead.setUpdateBy(breakerWithstandvoltageTest.getUpdateBy());
              tHead.setCreateDatetime(breakerWithstandvoltageTest.getCreateDatetime());
              tHead.setUpdateDatetime(breakerWithstandvoltageTest.getUpdateDatetime());
              tHead.setWorkstationCode(breakerWithstandvoltageTest.getWorkstationCode());
              testHeaderService.addProductTestHead(tHead);
              }
              
              
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			BreakerWithstandvoltageTest breakerWithstandvoltageTestEdit= (BreakerWithstandvoltageTest)( breakerWithstandvoltageTestService.getById(breakerWithstandvoltageTest.getId()));
			if(breakerWithstandvoltageTestEdit.getVersion()!=breakerWithstandvoltageTest.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          breakerWithstandvoltageTestEdit.setId(breakerWithstandvoltageTest.getId());
       	          breakerWithstandvoltageTestEdit.setCode(breakerWithstandvoltageTest.getCode());
       	          breakerWithstandvoltageTestEdit.setNameCn(breakerWithstandvoltageTest.getNameCn());
       	          breakerWithstandvoltageTestEdit.setNameEn(breakerWithstandvoltageTest.getNameEn());
       	          breakerWithstandvoltageTestEdit.setCreateBy(breakerWithstandvoltageTest.getCreateBy());
       	          breakerWithstandvoltageTestEdit.setUpdateBy(breakerWithstandvoltageTest.getUpdateBy());
       	          breakerWithstandvoltageTestEdit.setCreateDatetime(breakerWithstandvoltageTest.getCreateDatetime());
       	          breakerWithstandvoltageTestEdit.setUpdateDatetime(breakerWithstandvoltageTest.getUpdateDatetime());
       	          breakerWithstandvoltageTestEdit.setVersion(breakerWithstandvoltageTest.getVersion());
       	          breakerWithstandvoltageTestEdit.setStartTime(breakerWithstandvoltageTest.getStartTime());
       	          breakerWithstandvoltageTestEdit.setEndTime(breakerWithstandvoltageTest.getEndTime());
       	          breakerWithstandvoltageTestEdit.setResult(breakerWithstandvoltageTest.getResult());
       	          breakerWithstandvoltageTestEdit.setWorkstationCode(breakerWithstandvoltageTest.getWorkstationCode());
       	          breakerWithstandvoltageTestEdit.setGroundTestResult(breakerWithstandvoltageTest.getGroundTestResult());
       	          breakerWithstandvoltageTestEdit.setOpenTestResult(breakerWithstandvoltageTest.getOpenTestResult());
			
			//breakerWithstandvoltageTestEdit.setCode(breakerWithstandvoltageTest.getCode());
			//breakerWithstandvoltageTestEdit.setNameCn(breakerWithstandvoltageTest.getNameCn());
			//breakerWithstandvoltageTestEdit.setNameEn(breakerWithstandvoltageTest.getNameEn());
			breakerWithstandvoltageTestEdit.increaseVersion();
			breakerWithstandvoltageTestEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    breakerWithstandvoltageTestEdit.setUpdateBy(user.getUserCode());
       	    
	        Result result= breakerWithstandvoltageTestService.updateBreakerWithstandvoltageTest( breakerWithstandvoltageTestEdit);
	        
	        
	        ProductTestHead tHead=testHeaderService.getByRecordId(breakerWithstandvoltageTestEdit.getId(), 2);
	        if(tHead==null){
	        	result.setMessage(getLocalMessage(result.getResultCode()));
	        	return com.alibaba.fastjson.JSON.toJSONString(result);  
	        }
	        tHead.setNameCn(breakerWithstandvoltageTestEdit.getNameCn());
            tHead.setNameEn(breakerWithstandvoltageTestEdit.getNameEn());
            tHead.setStartTime(breakerWithstandvoltageTestEdit.getStartTime());
            tHead.setEndTime(breakerWithstandvoltageTestEdit.getEndTime());
            tHead.setResult(breakerWithstandvoltageTestEdit.getResult());
            tHead.setCreateBy(breakerWithstandvoltageTestEdit.getCreateBy());
            tHead.setUpdateBy(breakerWithstandvoltageTestEdit.getUpdateBy());
            tHead.setCreateDatetime(breakerWithstandvoltageTestEdit.getCreateDatetime());
            tHead.setUpdateDatetime(breakerWithstandvoltageTestEdit.getUpdateDatetime());
            tHead.setWorkstationCode(breakerWithstandvoltageTestEdit.getWorkstationCode());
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
