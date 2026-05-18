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
import com.proiot.qc.domain.BreakerCharactersTest;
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
import com.proiot.qc.service.BreakerCharactersTestService;
import com.proiot.qc.service.impl.BreakerCharactersTestServiceImpl;
import com.proiot.qc.service.impl.ProductTestHeadServiceImpl;
import com.proiot.qc.view.BreakerCharactersTestListExcelView;
import com.proiot.qc.view.BreakerCharactersTestListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class BreakerCharactersTestController extends BaseController {
	@Autowired
	private BreakerCharactersTestServiceImpl breakerCharactersTestService;
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	@Autowired
	private ProductTestHeadServiceImpl testHeaderService;
	
	@PostConstruct
	public void register() {
		logger.debug("BreakerCharactersTestController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end BreakerCharactersTestController will destory");
	}

	@RequestMapping(value = "/breakerCharactersTestList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/breakerCharactersTestList");
	    List<ProductlineWorkstation> workstationcodeList=productlineWorkstationService.getWorkstationsForCharacterTest();
	    mv.addObject("workstationcodeList", workstationcodeList);
	    return mv;
		//return "qc/breakerCharactersTestList";
	}
	@RequestMapping(value = "/breakerCharactersTestListForoutput.ef")
	@ResponseBody 
	public ModelAndView breakerCharactersTestListForoutput(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("qc/breakerCharactersTestListForoutput");
	    String code=request.getParameter("code");
	    mv.addObject("code", code);
	    return mv;
		//return "qc/breakerCharactersTestList";
	}

	@RequestMapping(value = "/ajaxSearchBreakerCharactersTestList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchBreakerCharactersTestList(
			HttpServletRequest request) {
		logger.info("BreakerCharactersTest Controller ajaxSearch BreakerCharactersTest List----");

		String orderCode= request.getParameter("orderCode");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		String result=request.getParameter("result");
		
				
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = breakerCharactersTestService.findLikeCombindToPage2(
				code, result,orderCode,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;
	}

	@RequestMapping(value = "/ajaxUpdateBreakerCharactersTest.ef")
	@ResponseBody
	public String ajaxUpdateBreakerCharactersTest(HttpServletRequest request) {
		System.out.println("BreakerCharactersTest Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			BreakerCharactersTest breakerCharactersTest = (BreakerCharactersTest) (breakerCharactersTestService
					.getById(id));

			breakerCharactersTest.setCode(code);
			breakerCharactersTest.setNameCn(nameCn);
			breakerCharactersTest.setNameEn(nameEn);
			

			breakerCharactersTest.increaseVersion();
			breakerCharactersTest.setUpdateDatetime(new Date());
			breakerCharactersTestService.updateBreakerCharactersTest(breakerCharactersTest);
			logger.debug("updatebreakerCharactersTest nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ breakerCharactersTest.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			BreakerCharactersTest breakerCharactersTest = new BreakerCharactersTest();
			breakerCharactersTest.setCode(code);
			breakerCharactersTest.setNameCn(nameCn);
			breakerCharactersTest.setNameEn(nameEn);
			breakerCharactersTest.setVersion(1);
			breakerCharactersTest.setUpdateDatetime(new Date());
			breakerCharactersTest.setCreateDatetime(new Date());
			breakerCharactersTestService.addBreakerCharactersTest(breakerCharactersTest);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteBreakerCharactersTestes.ef")
	@ResponseBody
	public String ajaxDeleteBreakerCharactersTestes(HttpServletRequest request) {
		System.out
				.println("BreakerCharactersTest controller :ajaxDelete BreakerCharactersTestes.ef ");
		String breakerCharactersTestIdStr = request.getParameter("breakerCharactersTestId");
		String[] breakerCharactersTestIdStrs = StringUtils.split(breakerCharactersTestIdStr, ",");
		for (int i = 0; i < breakerCharactersTestIdStrs.length; i++) {
			System.out
					.println("breakerCharactersTest controller :start delete rows  data breakerCharactersTest:"
							+ breakerCharactersTestIdStrs[i]);
			int breakerCharactersTestId = Integer.valueOf(breakerCharactersTestIdStrs[i])
					.intValue();
			breakerCharactersTestService.deleteBreakerCharactersTest(breakerCharactersTestId);
			ProductTestHead tHead=testHeaderService.getByRecordId(breakerCharactersTestId, 3);
			testHeaderService.deleteProductTestHead(tHead);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportBreakerCharactersTestListToExcel.ef")
	public ModelAndView exportBreakerCharactersTestListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportBreakerCharactersTestListToExcel  rowsPerPageStr:"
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

		List retList = breakerCharactersTestService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		BreakerCharactersTestListExcelView view = new BreakerCharactersTestListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("breakerCharactersTestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportBreakerCharactersTestListToPDF.ef")
	public ModelAndView exportBreakerCharactersTestListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportBreakerCharactersTestListToPDF   rowsPerPageStr:"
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

		List retList = breakerCharactersTestService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :BreakerCharactersTestListItext5PDFView view = new BreakerCharactersTestListItext5PDFView(rectangle.rotate());
		
		BreakerCharactersTestListItext5PDFView view = new BreakerCharactersTestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("breakerCharactersTestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportBreakerCharactersTestCurrentListToExcel.ef")
	public ModelAndView exportBreakerCharactersTestCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportbreakerCharactersTest current page  rowsPerPageStr:"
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

		PaginationSupport page = breakerCharactersTestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("breakerCharactersTestList", page.getItems());
		md.setView(new BreakerCharactersTestListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportBreakerCharactersTestCurrentListToPDF.ef")
	public ModelAndView exportBreakerCharactersTestCurrentListToPDF(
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
				.println(" exportbreakerCharactersTestCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = breakerCharactersTestService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//BreakerCharactersTestListItext5PDFView view = new BreakerCharactersTestListItext5PDFView(rectangle.rotate());
		
		BreakerCharactersTestListItext5PDFView view = new BreakerCharactersTestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("breakerCharactersTestList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadBreakerCharactersTestList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadBreakerCharactersTestList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadBreakerCharactersTestList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("BreakerCharactersTest Controller ajaxUploadBreakerCharactersTestList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadBreakerCharactersTestListByFile(files[i]);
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
	
	
	public int uploadBreakerCharactersTestListByFile(MultipartFile file) {
		logger.info("uploadbreakerCharactersTestListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("BreakerCharactersTestController ajaxUpload BreakerCharactersTest List.ef- is not empty ,file name:"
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
					logger.debug("uploadbreakerCharactersTestListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						BreakerCharactersTest breakerCharactersTest = new BreakerCharactersTest();
						breakerCharactersTest.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						breakerCharactersTest.setNameEn(getCellFormatValue(row
								.getCell(1)));
						breakerCharactersTest.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//breakerCharactersTest.setEmail(getCellFormatValue(row.getCell(3)));
						breakerCharactersTest.setUpdateDatetime(new Date());
						breakerCharactersTest.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(breakerCharactersTest.getCode())
								&& ! StringUtils.isBlank(breakerCharactersTest.getNameCn())
								&& ! StringUtils.isBlank(breakerCharactersTest.getNameEn())) {

							System.out.println("breakerCharactersTest:" + breakerCharactersTest.toString());
							breakerCharactersTestService.addBreakerCharactersTest(breakerCharactersTest);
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

	
    
   @RequestMapping(value = "/breakerCharactersTestEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditBreakerCharactersTest(HttpServletRequest request) {
		System.out.println("BreakerCharactersTest controller :breakerCharactersTestEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/breakerCharactersTestEdit");
		String idStr=  request.getParameter("id"); 
		List<ProductlineWorkstation> workstationcodeList=productlineWorkstationService.getWorkstationsForCharacterTest();
	    mv.addObject("workstationcodeList", workstationcodeList);
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			BreakerCharactersTest breakerCharactersTest = new BreakerCharactersTest();
			mv.addObject("breakerCharactersTest",breakerCharactersTest);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  BreakerCharactersTest breakerCharactersTest = breakerCharactersTestService.getById(id);
		  mv.addObject("breakerCharactersTest",breakerCharactersTest);
		}
	
		return mv;
    }
   
   
    @RequestMapping(value = "/ajaxSaveBreakerCharactersTestDetail.ef")
    @ResponseBody 
    public String   ajaxSaveBreakerCharactersTestDetail(@Valid   BreakerCharactersTest breakerCharactersTest,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update BreakerCharactersTest  to update :="+breakerCharactersTest.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "breakerCharactersTest."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	
        if( breakerCharactersTest.getId()<=0){
              User user= (User)(request.getSession().getAttribute("user"));
        	  breakerCharactersTest.setCreateBy(user.getUserCode());
        	  breakerCharactersTest.setUpdateBy(user.getUserCode());
              Result result=breakerCharactersTestService.addBreakerCharactersTest(breakerCharactersTest);
              result.setMessage(getLocalMessage(result.getResultCode()));   
              
              if(result.getResultCode().equalsIgnoreCase(Result.Success)){
	              ProductTestHead tHead= new ProductTestHead();
	              tHead.setTestType(3);
	              tHead.setCode(breakerCharactersTest.getCode());
	              tHead.setRecordId(breakerCharactersTest.getId());
	              tHead.setNameCn(breakerCharactersTest.getNameCn());
	              tHead.setNameEn(breakerCharactersTest.getNameEn());
	              tHead.setStartTime(breakerCharactersTest.getStartTime());
	              tHead.setEndTime(breakerCharactersTest.getEndTime());
	              tHead.setResult(breakerCharactersTest.getResult());
	              tHead.setCreateBy(breakerCharactersTest.getCreateBy());
	              tHead.setUpdateBy(breakerCharactersTest.getUpdateBy());
	              tHead.setCreateDatetime(breakerCharactersTest.getCreateDatetime());
	              tHead.setUpdateDatetime(breakerCharactersTest.getUpdateDatetime());
	              tHead.setWorkstationCode(breakerCharactersTest.getWorkstationCode());
	              testHeaderService.addProductTestHead(tHead);
              }
              
              
              
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			BreakerCharactersTest breakerCharactersTestEdit= (BreakerCharactersTest)( breakerCharactersTestService.getById(breakerCharactersTest.getId()));
			if(breakerCharactersTestEdit.getVersion()!=breakerCharactersTest.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          breakerCharactersTestEdit.setId(breakerCharactersTest.getId());
       	          breakerCharactersTestEdit.setCode(breakerCharactersTest.getCode());
       	          breakerCharactersTestEdit.setNameCn(breakerCharactersTest.getNameCn());
       	          breakerCharactersTestEdit.setNameEn(breakerCharactersTest.getNameEn());
       	          breakerCharactersTestEdit.setCreateBy(breakerCharactersTest.getCreateBy());
       	          breakerCharactersTestEdit.setUpdateBy(breakerCharactersTest.getUpdateBy());
       	          breakerCharactersTestEdit.setCreateDatetime(breakerCharactersTest.getCreateDatetime());
       	          breakerCharactersTestEdit.setUpdateDatetime(breakerCharactersTest.getUpdateDatetime());
       	          breakerCharactersTestEdit.setVersion(breakerCharactersTest.getVersion());
       	          breakerCharactersTestEdit.setStartTime(breakerCharactersTest.getStartTime());
       	          breakerCharactersTestEdit.setEndTime(breakerCharactersTest.getEndTime());
       	          breakerCharactersTestEdit.setResult(breakerCharactersTest.getResult());
       	          breakerCharactersTestEdit.setProductTime(breakerCharactersTest.getProductTime());
       	          breakerCharactersTestEdit.setBreakerTypeCode(breakerCharactersTest.getBreakerTypeCode());
       	          breakerCharactersTestEdit.setLineName(breakerCharactersTest.getLineName());
       	          breakerCharactersTestEdit.setOperatorName(breakerCharactersTest.getOperatorName());
       	          breakerCharactersTestEdit.setNumVacuumroomA(breakerCharactersTest.getNumVacuumroomA());
       	          breakerCharactersTestEdit.setNumVacuumroomB(breakerCharactersTest.getNumVacuumroomB());
       	          breakerCharactersTestEdit.setNumVacuumroomC(breakerCharactersTest.getNumVacuumroomC());
       	          breakerCharactersTestEdit.setActionCurrent(breakerCharactersTest.getActionCurrent());
       	          breakerCharactersTestEdit.setActionTimeA(breakerCharactersTest.getActionTimeA());
       	          breakerCharactersTestEdit.setActionTimeB(breakerCharactersTest.getActionTimeB());
       	          breakerCharactersTestEdit.setActionTimeC(breakerCharactersTest.getActionTimeC());
       	          breakerCharactersTestEdit.setSpeedA(breakerCharactersTest.getSpeedA());
       	          breakerCharactersTestEdit.setSpeedB(breakerCharactersTest.getSpeedB());
       	          breakerCharactersTestEdit.setSpeedC(breakerCharactersTest.getSpeedC());
       	          breakerCharactersTestEdit.setDistanceA(breakerCharactersTest.getDistanceA());
       	          breakerCharactersTestEdit.setDistanceB(breakerCharactersTest.getDistanceB());
       	          breakerCharactersTestEdit.setDistanceC(breakerCharactersTest.getDistanceC());
       	          breakerCharactersTestEdit.setSuperDistanceA(breakerCharactersTest.getSuperDistanceA());
       	          breakerCharactersTestEdit.setSuperDistanceB(breakerCharactersTest.getSuperDistanceB());
       	          breakerCharactersTestEdit.setSuperDistanceC(breakerCharactersTest.getSuperDistanceC());
       	          breakerCharactersTestEdit.setClearanceA(breakerCharactersTest.getClearanceA());
       	          breakerCharactersTestEdit.setClearanceB(breakerCharactersTest.getClearanceB());
       	          breakerCharactersTestEdit.setClearanceC(breakerCharactersTest.getClearanceC());
       	          breakerCharactersTestEdit.setOvershootA(breakerCharactersTest.getOvershootA());
       	          breakerCharactersTestEdit.setOvershootB(breakerCharactersTest.getOvershootB());
       	          breakerCharactersTestEdit.setOvershootC(breakerCharactersTest.getOvershootC());
       	          breakerCharactersTestEdit.setRicochetA(breakerCharactersTest.getRicochetA());
       	          breakerCharactersTestEdit.setRicochetB(breakerCharactersTest.getRicochetB());
       	          breakerCharactersTestEdit.setRicochetC(breakerCharactersTest.getRicochetC());
       	          breakerCharactersTestEdit.setBoundA(breakerCharactersTest.getBoundA());
       	          breakerCharactersTestEdit.setBoundB(breakerCharactersTest.getBoundB());
       	          breakerCharactersTestEdit.setBoundC(breakerCharactersTest.getBoundC());
       	          breakerCharactersTestEdit.setCorrespondingPeriod(breakerCharactersTest.getCorrespondingPeriod());
       	          breakerCharactersTestEdit.setActionCurrent1(breakerCharactersTest.getActionCurrent1());
       	          breakerCharactersTestEdit.setActionTimeA1(breakerCharactersTest.getActionTimeA1());
       	          breakerCharactersTestEdit.setActionTimeB1(breakerCharactersTest.getActionTimeB1());
       	          breakerCharactersTestEdit.setActionTimeC1(breakerCharactersTest.getActionTimeC1());
       	          breakerCharactersTestEdit.setSpeedA1(breakerCharactersTest.getSpeedA1());
       	          breakerCharactersTestEdit.setSpeedB1(breakerCharactersTest.getSpeedB1());
       	          breakerCharactersTestEdit.setSpeedC1(breakerCharactersTest.getSpeedC1());
       	          breakerCharactersTestEdit.setDistanceA1(breakerCharactersTest.getDistanceA1());
       	          breakerCharactersTestEdit.setDistanceB1(breakerCharactersTest.getDistanceB1());
       	          breakerCharactersTestEdit.setDistanceC1(breakerCharactersTest.getDistanceC1());
       	          breakerCharactersTestEdit.setSuperDistanceA1(breakerCharactersTest.getSuperDistanceA1());
       	          breakerCharactersTestEdit.setSuperDistanceB1(breakerCharactersTest.getSuperDistanceB1());
       	          breakerCharactersTestEdit.setSuperDistanceC1(breakerCharactersTest.getSuperDistanceC1());
       	          breakerCharactersTestEdit.setClearanceA1(breakerCharactersTest.getClearanceA1());
       	          breakerCharactersTestEdit.setClearanceB1(breakerCharactersTest.getClearanceB1());
       	          breakerCharactersTestEdit.setClearanceC1(breakerCharactersTest.getClearanceC1());
       	          breakerCharactersTestEdit.setOvershootA1(breakerCharactersTest.getOvershootA1());
       	          breakerCharactersTestEdit.setOvershootB1(breakerCharactersTest.getOvershootB1());
       	          breakerCharactersTestEdit.setOvershootC1(breakerCharactersTest.getOvershootC1());
       	          breakerCharactersTestEdit.setRicochetA1(breakerCharactersTest.getRicochetA1());
       	          breakerCharactersTestEdit.setRicochetB1(breakerCharactersTest.getRicochetB1());
       	          breakerCharactersTestEdit.setRicochetC1(breakerCharactersTest.getRicochetC1());
       	          breakerCharactersTestEdit.setBoundA1(breakerCharactersTest.getBoundA1());
       	          breakerCharactersTestEdit.setBoundB1(breakerCharactersTest.getBoundB1());
       	          breakerCharactersTestEdit.setBoundC1(breakerCharactersTest.getBoundC1());
       	          breakerCharactersTestEdit.setCorrespondingPeriod1(breakerCharactersTest.getCorrespondingPeriod1());
       	          //图形文件不要存储
       	          //breakerCharactersTestEdit.setSwitchonImage(breakerCharactersTest.getSwitchonImage());
       	          //breakerCharactersTestEdit.setSwitchoffImage(breakerCharactersTest.getSwitchoffImage());
       	          breakerCharactersTestEdit.setCombindFormat(breakerCharactersTest.getCombindFormat());
       	          breakerCharactersTestEdit.setDivideFormat(breakerCharactersTest.getDivideFormat());
       	          breakerCharactersTestEdit.setWorkstationCode(breakerCharactersTest.getWorkstationCode());
			//breakerCharactersTestEdit.setCode(breakerCharactersTest.getCode());
			//breakerCharactersTestEdit.setNameCn(breakerCharactersTest.getNameCn());
			//breakerCharactersTestEdit.setNameEn(breakerCharactersTest.getNameEn());
			breakerCharactersTestEdit.increaseVersion();
			breakerCharactersTestEdit.setUpdateDatetime(new Date());
			User user= (User)(request.getSession().getAttribute("user"));
       	    breakerCharactersTestEdit.setUpdateBy(user.getUserCode());
       	    
	        Result result= breakerCharactersTestService.updateBreakerCharactersTest( breakerCharactersTestEdit);
	        
	        
	        ProductTestHead tHead=testHeaderService.getByRecordId(breakerCharactersTestEdit.getId(), 3);
	        if(tHead==null){
	        	result.setMessage(getLocalMessage(result.getResultCode()));
	        	return com.alibaba.fastjson.JSON.toJSONString(result);  
	        }
	        tHead.setNameCn(breakerCharactersTestEdit.getNameCn());
            tHead.setNameEn(breakerCharactersTestEdit.getNameEn());
            tHead.setStartTime(breakerCharactersTestEdit.getStartTime());
            tHead.setEndTime(breakerCharactersTestEdit.getEndTime());
            tHead.setResult(breakerCharactersTestEdit.getResult());
            tHead.setCreateBy(breakerCharactersTestEdit.getCreateBy());
            tHead.setUpdateBy(breakerCharactersTestEdit.getUpdateBy());
            tHead.setCreateDatetime(breakerCharactersTestEdit.getCreateDatetime());
            tHead.setUpdateDatetime(breakerCharactersTestEdit.getUpdateDatetime());
            tHead.setWorkstationCode(breakerCharactersTestEdit.getWorkstationCode());
	        testHeaderService.updateProductTestHead(tHead);
            
	        result.setMessage(getLocalMessage(result.getResultCode()));
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    
    
    
    @RequestMapping(value = "/breakerCharactersTestViewJpg.ef")
	@ResponseBody 
	public ModelAndView viewJpegFile(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("qc/switchonoffJpgView");
	    String productCode=request.getParameter("productCode");
	    mv.addObject("productCode", productCode);
	    String contextPath=request.getContextPath();
	    
	    System.out.println("contextPath="+contextPath);
	    String serverName= request.getServerName();
	    int  serverPort= request.getServerPort();
	    System.out.println("server :"+serverName+",port="+serverPort);
	    
	    String swonJpgUrl="http://"+serverName+":"+serverPort+"/qcjpg/"+productCode+"_on.jpg";
	    String swoffJpgUrl="http://"+serverName+":"+serverPort+"/qcjpg/"+productCode+"_off.jpg";
	    mv.addObject("swonJpgUrl",swonJpgUrl);
	    mv.addObject("swoffJpgUrl",swoffJpgUrl);
	    return mv;
		//return "qc/breakerCharactersTestList";
	}
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
