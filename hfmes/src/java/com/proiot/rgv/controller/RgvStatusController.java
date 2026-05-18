package com.proiot.rgv.controller;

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
import com.proiot.rgv.domain.RgvDemoUtil;
import com.proiot.rgv.domain.RgvStatus;
import com.proiot.rgv.domain.RgvStatusDemo;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.rgv.service.RgvStatusService;
import com.proiot.rgv.service.impl.RgvStatusServiceImpl;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.rgv.view.RgvStatusListExcelView;
import com.proiot.rgv.view.RgvStatusListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/rgv")
public class RgvStatusController extends BaseController {
	@Autowired
	private RgvStatusServiceImpl rgvStatusService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("RgvStatusController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end RgvStatusController will destory");
	}

	@RequestMapping(value = "/rgvStatusList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("rgv/rgvStatusList");
	    return mv;
		//return "rgv/rgvStatusList";
	}

	@RequestMapping(value = "/ajaxSearchRgvStatusList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchRgvStatusList(
			HttpServletRequest request) {
		logger.info("RgvStatus Controller ajaxSearch RgvStatus List----");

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

		PaginationSupport page = rgvStatusService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	
	@RequestMapping(value = "/rgvOverview.ef")
	@ResponseBody 
	public ModelAndView rgvOverview() {
	    ModelAndView mv = new ModelAndView("rgv/rgvoverview");
	    List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
		mv.addObject("workstations",getDisplayList(wks));
	    return mv;
		//return "rgv/rgvStatusList";
	}
	
	
	private Object getDisplayList(List<ProductlineWorkstation> wks) {
		ProductlineWorkstation empty= new ProductlineWorkstation();
		empty.setMacAddr(-1);
		List<ProductlineWorkstation> wklist=new ArrayList<ProductlineWorkstation>();
		wklist.add(wks.get(0));
		wklist.add(wks.get(1));
		wklist.add(wks.get(2));
		wklist.add(wks.get(3));
		wklist.add(wks.get(4));
		wklist.add(empty);
		wklist.add(wks.get(6));
		wklist.add(wks.get(7));
		wklist.add(wks.get(8));
		wklist.add(wks.get(9));
		wklist.add(wks.get(10));
		wklist.add(wks.get(11));
		wklist.add(wks.get(12));
		wklist.add(empty);
		wklist.add(wks.get(22));
		
		wklist.add(empty);
		wklist.add(empty);
		wklist.add(wks.get(15));
		wklist.add(wks.get(16));
		wklist.add(wks.get(17));
		wklist.add(wks.get(5));
		wklist.add(wks.get(18));
		wklist.add(empty);
		wklist.add(wks.get(19));
		wklist.add(empty);
		wklist.add(wks.get(20));
		wklist.add(empty);
		wklist.add(wks.get(21));
		wklist.add(wks.get(13));
		wklist.add(wks.get(14));
		
		return wklist;
	}
	
	@RequestMapping(value = "/ajaxGetRGVStatus.ef")
	@ResponseBody
	public String ajaxGetRGVStatus(
			HttpServletRequest request) {
		
		RgvStatus rgvStatus=rgvStatusService.getById(1);
		RgvStatusDemo demo= RgvDemoUtil.getStatusDemo(rgvStatus);
		return com.alibaba.fastjson.JSON.toJSONString(demo);

	}
	@RequestMapping(value = "/ajaxUpdateRgvStatus.ef")
	@ResponseBody
	public String ajaxUpdateRgvStatus(HttpServletRequest request) {
		System.out.println("RgvStatus Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			RgvStatus rgvStatus = (RgvStatus) (rgvStatusService
					.getById(id));

			rgvStatus.setCode(code);
			rgvStatus.setNameCn(nameCn);
			rgvStatus.setNameEn(nameEn);
			

			rgvStatus.increaseVersion();
			rgvStatus.setUpdateDatetime(new Date());
			rgvStatusService.updateRgvStatus(rgvStatus);
			logger.debug("updatergvStatus nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ rgvStatus.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			RgvStatus rgvStatus = new RgvStatus();
			rgvStatus.setCode(code);
			rgvStatus.setNameCn(nameCn);
			rgvStatus.setNameEn(nameEn);
			rgvStatus.setVersion(1);
			rgvStatus.setUpdateDatetime(new Date());
			rgvStatus.setCreateDatetime(new Date());
			rgvStatusService.addRgvStatus(rgvStatus);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteRgvStatuses.ef")
	@ResponseBody
	public String ajaxDeleteRgvStatuses(HttpServletRequest request) {
		System.out
				.println("RgvStatus controller :ajaxDelete RgvStatuses.ef ");
		String rgvStatusIdStr = request.getParameter("rgvStatusId");
		String[] rgvStatusIdStrs = StringUtils.split(rgvStatusIdStr, ",");
		for (int i = 0; i < rgvStatusIdStrs.length; i++) {
			System.out
					.println("rgvStatus controller :start delete rows  data rgvStatus:"
							+ rgvStatusIdStrs[i]);
			int rgvStatusId = Integer.valueOf(rgvStatusIdStrs[i])
					.intValue();
			//rgvStatusService.deleteRgvStatus(rgvStatusId);
			
			
			Result result=rgvStatusService.deleteRgvStatus(rgvStatusId);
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

	@RequestMapping(value = "/exportRgvStatusListToExcel.ef")
	public ModelAndView exportRgvStatusListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportRgvStatusListToExcel  rowsPerPageStr:"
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

		List retList = rgvStatusService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		RgvStatusListExcelView view = new RgvStatusListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("rgvStatusList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportRgvStatusListToPDF.ef")
	public ModelAndView exportRgvStatusListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportRgvStatusListToPDF   rowsPerPageStr:"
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

		List retList = rgvStatusService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :RgvStatusListItext5PDFView view = new RgvStatusListItext5PDFView(rectangle.rotate());
		
		RgvStatusListItext5PDFView view = new RgvStatusListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("rgvStatusList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportRgvStatusCurrentListToExcel.ef")
	public ModelAndView exportRgvStatusCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportrgvStatus current page  rowsPerPageStr:"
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

		PaginationSupport page = rgvStatusService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("rgvStatusList", page.getItems());
		md.setView(new RgvStatusListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportRgvStatusCurrentListToPDF.ef")
	public ModelAndView exportRgvStatusCurrentListToPDF(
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
				.println(" exportrgvStatusCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = rgvStatusService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//RgvStatusListItext5PDFView view = new RgvStatusListItext5PDFView(rectangle.rotate());
		
		RgvStatusListItext5PDFView view = new RgvStatusListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("rgvStatusList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadRgvStatusList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadRgvStatusList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadRgvStatusList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("RgvStatus Controller ajaxUploadRgvStatusList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadRgvStatusListByFile(files[i]);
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
	
	
	public int uploadRgvStatusListByFile(MultipartFile file) {
		logger.info("uploadrgvStatusListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("RgvStatusController ajaxUpload RgvStatus List.ef- is not empty ,file name:"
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
					logger.debug("uploadrgvStatusListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						RgvStatus rgvStatus = new RgvStatus();
						rgvStatus.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						rgvStatus.setNameEn(getCellFormatValue(row
								.getCell(1)));
						rgvStatus.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//rgvStatus.setEmail(getCellFormatValue(row.getCell(3)));
						rgvStatus.setUpdateDatetime(new Date());
						rgvStatus.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(rgvStatus.getCode())
								&& ! StringUtils.isBlank(rgvStatus.getNameCn())
								&& ! StringUtils.isBlank(rgvStatus.getNameEn())) {

							System.out.println("rgvStatus:" + rgvStatus.toString());
							rgvStatusService.addRgvStatus(rgvStatus);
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

	
    
   @RequestMapping(value = "/rgvStatusEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditRgvStatus(HttpServletRequest request) {
		System.out.println("RgvStatus controller :rgvStatusEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/rgv/rgvStatusEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			RgvStatus rgvStatus = new RgvStatus();
			mv.addObject("rgvStatus",rgvStatus);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  RgvStatus rgvStatus = rgvStatusService.getById(id);
		  mv.addObject("rgvStatus",rgvStatus);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/rgvStatusCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditRgvStatusCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/rgv/rgvStatusEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		RgvStatus rgvStatus = rgvStatusService.getById(id);
		rgvStatus.setId(0);
		mv.addObject("rgvStatus",rgvStatus);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveRgvStatusDetail.ef")
    @ResponseBody 
    public String   ajaxSaveRgvStatusDetail(@Valid   RgvStatus rgvStatus,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update RgvStatus  to update :="+rgvStatus.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "rgvStatus."+fieldError.getField()+"."+fieldError.getCode();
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
    	     rgvStatus.setUpdateBy(user.getUserCode());
    	    /* Result validateResult=rgvStatusService.validateUpdate(rgvStatus);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }*/
        if( rgvStatus.getId()<=0){
             
        	  rgvStatus.setCreateBy(user.getUserCode());
        	  
              Result result=rgvStatusService.addRgvStatus(rgvStatus);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			RgvStatus rgvStatusEdit= (RgvStatus)( rgvStatusService.getById(rgvStatus.getId()));
			String createByOrginal= rgvStatusEdit.getCreateBy();
			Date   creteDatetimeOrginal= rgvStatusEdit.getCreateDatetime();
			if(rgvStatusEdit.getVersion()!=rgvStatus.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          rgvStatusEdit.setDest0(rgvStatus.getDest0());
       	          rgvStatusEdit.setDest1(rgvStatus.getDest1());
       	          rgvStatusEdit.setDest2(rgvStatus.getDest2());
       	          rgvStatusEdit.setDest3(rgvStatus.getDest3());
       	          rgvStatusEdit.setDest4(rgvStatus.getDest4());
       	          rgvStatusEdit.setDest5(rgvStatus.getDest5());
       	          rgvStatusEdit.setDest6(rgvStatus.getDest6());
       	          rgvStatusEdit.setDest7(rgvStatus.getDest7());
       	          rgvStatusEdit.setDest8(rgvStatus.getDest8());
       	          rgvStatusEdit.setDest9(rgvStatus.getDest9());
       	          rgvStatusEdit.setDest10(rgvStatus.getDest10());
       	          rgvStatusEdit.setDest11(rgvStatus.getDest11());
       	          rgvStatusEdit.setDest12(rgvStatus.getDest12());
       	          rgvStatusEdit.setDest13(rgvStatus.getDest13());
       	          rgvStatusEdit.setDest14(rgvStatus.getDest14());
       	          rgvStatusEdit.setDest15(rgvStatus.getDest15());
       	          rgvStatusEdit.setDest16(rgvStatus.getDest16());
       	          rgvStatusEdit.setDest17(rgvStatus.getDest17());
       	          rgvStatusEdit.setDest18(rgvStatus.getDest18());
       	          rgvStatusEdit.setDest19(rgvStatus.getDest19());
       	          rgvStatusEdit.setDest20(rgvStatus.getDest20());
       	          rgvStatusEdit.setDest21(rgvStatus.getDest21());
       	          rgvStatusEdit.setDest22(rgvStatus.getDest22());
       	          rgvStatusEdit.setDest23(rgvStatus.getDest23());
       	          rgvStatusEdit.setOnline0(rgvStatus.getOnline0());
       	          rgvStatusEdit.setOnline1(rgvStatus.getOnline1());
       	          rgvStatusEdit.setOnline2(rgvStatus.getOnline2());
       	          rgvStatusEdit.setOnline3(rgvStatus.getOnline3());
       	          rgvStatusEdit.setOnline4(rgvStatus.getOnline4());
       	          rgvStatusEdit.setOnline5(rgvStatus.getOnline5());
       	          rgvStatusEdit.setOnline6(rgvStatus.getOnline6());
       	          rgvStatusEdit.setOnline7(rgvStatus.getOnline7());
       	          rgvStatusEdit.setOnline8(rgvStatus.getOnline8());
       	          rgvStatusEdit.setOnline9(rgvStatus.getOnline9());
       	          rgvStatusEdit.setOnline10(rgvStatus.getOnline10());
       	          rgvStatusEdit.setOnline11(rgvStatus.getOnline11());
       	          rgvStatusEdit.setOnline12(rgvStatus.getOnline12());
       	          rgvStatusEdit.setOnline13(rgvStatus.getOnline13());
       	          rgvStatusEdit.setOnline14(rgvStatus.getOnline14());
       	          rgvStatusEdit.setOnline15(rgvStatus.getOnline15());
       	          rgvStatusEdit.setOnline16(rgvStatus.getOnline16());
       	          rgvStatusEdit.setOnline17(rgvStatus.getOnline17());
       	          rgvStatusEdit.setOnline18(rgvStatus.getOnline18());
       	          rgvStatusEdit.setOnline19(rgvStatus.getOnline19());
       	          rgvStatusEdit.setOnline20(rgvStatus.getOnline20());
       	          rgvStatusEdit.setOnline21(rgvStatus.getOnline21());
       	          rgvStatusEdit.setOnline22(rgvStatus.getOnline22());
       	          rgvStatusEdit.setOnline23(rgvStatus.getOnline23());
       	          rgvStatusEdit.setComplete0(rgvStatus.getComplete0());
       	          rgvStatusEdit.setComplete1(rgvStatus.getComplete1());
       	          rgvStatusEdit.setComplete2(rgvStatus.getComplete2());
       	          rgvStatusEdit.setComplete3(rgvStatus.getComplete3());
       	          rgvStatusEdit.setComplete4(rgvStatus.getComplete4());
       	          rgvStatusEdit.setComplete5(rgvStatus.getComplete5());
       	          rgvStatusEdit.setComplete6(rgvStatus.getComplete6());
       	          rgvStatusEdit.setComplete7(rgvStatus.getComplete7());
       	          rgvStatusEdit.setComplete8(rgvStatus.getComplete8());
       	          rgvStatusEdit.setComplete9(rgvStatus.getComplete9());
       	          rgvStatusEdit.setComplete10(rgvStatus.getComplete10());
       	          rgvStatusEdit.setComplete11(rgvStatus.getComplete11());
       	          rgvStatusEdit.setComplete12(rgvStatus.getComplete12());
       	          rgvStatusEdit.setComplete13(rgvStatus.getComplete13());
       	          rgvStatusEdit.setComplete14(rgvStatus.getComplete14());
       	          rgvStatusEdit.setComplete15(rgvStatus.getComplete15());
       	          rgvStatusEdit.setComplete16(rgvStatus.getComplete16());
       	          rgvStatusEdit.setComplete17(rgvStatus.getComplete17());
       	          rgvStatusEdit.setComplete18(rgvStatus.getComplete18());
       	          rgvStatusEdit.setComplete19(rgvStatus.getComplete19());
       	          rgvStatusEdit.setComplete20(rgvStatus.getComplete20());
       	          rgvStatusEdit.setComplete21(rgvStatus.getComplete21());
       	          rgvStatusEdit.setComplete22(rgvStatus.getComplete22());
       	          rgvStatusEdit.setComplete23(rgvStatus.getComplete23());
       	          rgvStatusEdit.setEnterenable0(rgvStatus.getEnterenable0());
       	          rgvStatusEdit.setEnterenable1(rgvStatus.getEnterenable1());
       	          rgvStatusEdit.setEnterenable2(rgvStatus.getEnterenable2());
       	          rgvStatusEdit.setEnterenable3(rgvStatus.getEnterenable3());
       	          rgvStatusEdit.setEnterenable4(rgvStatus.getEnterenable4());
       	          rgvStatusEdit.setEnterenable5(rgvStatus.getEnterenable5());
       	          rgvStatusEdit.setEnterenable6(rgvStatus.getEnterenable6());
       	          rgvStatusEdit.setEnterenable7(rgvStatus.getEnterenable7());
       	          rgvStatusEdit.setEnterenable8(rgvStatus.getEnterenable8());
       	          rgvStatusEdit.setEnterenable9(rgvStatus.getEnterenable9());
       	          rgvStatusEdit.setEnterenable10(rgvStatus.getEnterenable10());
       	          rgvStatusEdit.setEnterenable11(rgvStatus.getEnterenable11());
       	          rgvStatusEdit.setEnterenable12(rgvStatus.getEnterenable12());
       	          rgvStatusEdit.setEnterenable13(rgvStatus.getEnterenable13());
       	          rgvStatusEdit.setEnterenable14(rgvStatus.getEnterenable14());
       	          rgvStatusEdit.setEnterenable15(rgvStatus.getEnterenable15());
       	          rgvStatusEdit.setEnterenable16(rgvStatus.getEnterenable16());
       	          rgvStatusEdit.setEnterenable17(rgvStatus.getEnterenable17());
       	          rgvStatusEdit.setEnterenable18(rgvStatus.getEnterenable18());
       	          rgvStatusEdit.setEnterenable19(rgvStatus.getEnterenable19());
       	          rgvStatusEdit.setEnterenable20(rgvStatus.getEnterenable20());
       	          rgvStatusEdit.setEnterenable21(rgvStatus.getEnterenable21());
       	          rgvStatusEdit.setEnterenable22(rgvStatus.getEnterenable22());
       	          rgvStatusEdit.setEnterenable23(rgvStatus.getEnterenable23());
       	          rgvStatusEdit.setExitenable0(rgvStatus.getExitenable0());
       	          rgvStatusEdit.setExitenable1(rgvStatus.getExitenable1());
       	          rgvStatusEdit.setExitenable2(rgvStatus.getExitenable2());
       	          rgvStatusEdit.setExitenable3(rgvStatus.getExitenable3());
       	          rgvStatusEdit.setExitenable4(rgvStatus.getExitenable4());
       	          rgvStatusEdit.setExitenable5(rgvStatus.getExitenable5());
       	          rgvStatusEdit.setExitenable6(rgvStatus.getExitenable6());
       	          rgvStatusEdit.setExitenable7(rgvStatus.getExitenable7());
       	          rgvStatusEdit.setExitenable8(rgvStatus.getExitenable8());
       	          rgvStatusEdit.setExitenable9(rgvStatus.getExitenable9());
       	          rgvStatusEdit.setExitenable10(rgvStatus.getExitenable10());
       	          rgvStatusEdit.setExitenable11(rgvStatus.getExitenable11());
       	          rgvStatusEdit.setExitenable12(rgvStatus.getExitenable12());
       	          rgvStatusEdit.setExitenable13(rgvStatus.getExitenable13());
       	          rgvStatusEdit.setExitenable14(rgvStatus.getExitenable14());
       	          rgvStatusEdit.setExitenable15(rgvStatus.getExitenable15());
       	          rgvStatusEdit.setExitenable16(rgvStatus.getExitenable16());
       	          rgvStatusEdit.setExitenable17(rgvStatus.getExitenable17());
       	          rgvStatusEdit.setExitenable18(rgvStatus.getExitenable18());
       	          rgvStatusEdit.setExitenable19(rgvStatus.getExitenable19());
       	          rgvStatusEdit.setExitenable20(rgvStatus.getExitenable20());
       	          rgvStatusEdit.setExitenable21(rgvStatus.getExitenable21());
       	          rgvStatusEdit.setExitenable22(rgvStatus.getExitenable22());
       	          rgvStatusEdit.setExitenable23(rgvStatus.getExitenable23());
       	          rgvStatusEdit.setExitongoing0(rgvStatus.getExitongoing0());
       	          rgvStatusEdit.setExitongoing1(rgvStatus.getExitongoing1());
       	          rgvStatusEdit.setExitongoing2(rgvStatus.getExitongoing2());
       	          rgvStatusEdit.setExitongoing3(rgvStatus.getExitongoing3());
       	          rgvStatusEdit.setExitongoing4(rgvStatus.getExitongoing4());
       	          rgvStatusEdit.setExitongoing5(rgvStatus.getExitongoing5());
       	          rgvStatusEdit.setExitongoing6(rgvStatus.getExitongoing6());
       	          rgvStatusEdit.setExitongoing7(rgvStatus.getExitongoing7());
       	          rgvStatusEdit.setExitongoing8(rgvStatus.getExitongoing8());
       	          rgvStatusEdit.setExitongoing9(rgvStatus.getExitongoing9());
       	          rgvStatusEdit.setExitongoing10(rgvStatus.getExitongoing10());
       	          rgvStatusEdit.setExitongoing11(rgvStatus.getExitongoing11());
       	          rgvStatusEdit.setExitongoing12(rgvStatus.getExitongoing12());
       	          rgvStatusEdit.setExitongoing13(rgvStatus.getExitongoing13());
       	          rgvStatusEdit.setExitongoing14(rgvStatus.getExitongoing14());
       	          rgvStatusEdit.setExitongoing15(rgvStatus.getExitongoing15());
       	          rgvStatusEdit.setExitongoing16(rgvStatus.getExitongoing16());
       	          rgvStatusEdit.setExitongoing17(rgvStatus.getExitongoing17());
       	          rgvStatusEdit.setExitongoing18(rgvStatus.getExitongoing18());
       	          rgvStatusEdit.setExitongoing19(rgvStatus.getExitongoing19());
       	          rgvStatusEdit.setExitongoing20(rgvStatus.getExitongoing20());
       	          rgvStatusEdit.setExitongoing21(rgvStatus.getExitongoing21());
       	          rgvStatusEdit.setExitongoing22(rgvStatus.getExitongoing22());
       	          rgvStatusEdit.setExitongoing23(rgvStatus.getExitongoing23());
       	          rgvStatusEdit.setWorkstationoverload0(rgvStatus.getWorkstationoverload0());
       	          rgvStatusEdit.setWorkstationoverload1(rgvStatus.getWorkstationoverload1());
       	          rgvStatusEdit.setWorkstationoverload2(rgvStatus.getWorkstationoverload2());
       	          rgvStatusEdit.setWorkstationoverload3(rgvStatus.getWorkstationoverload3());
       	          rgvStatusEdit.setWorkstationoverload4(rgvStatus.getWorkstationoverload4());
       	          rgvStatusEdit.setWorkstationoverload5(rgvStatus.getWorkstationoverload5());
       	          rgvStatusEdit.setWorkstationoverload6(rgvStatus.getWorkstationoverload6());
       	          rgvStatusEdit.setWorkstationoverload7(rgvStatus.getWorkstationoverload7());
       	          rgvStatusEdit.setWorkstationoverload8(rgvStatus.getWorkstationoverload8());
       	          rgvStatusEdit.setWorkstationoverload9(rgvStatus.getWorkstationoverload9());
       	          rgvStatusEdit.setWorkstationoverload10(rgvStatus.getWorkstationoverload10());
       	          rgvStatusEdit.setWorkstationoverload11(rgvStatus.getWorkstationoverload11());
       	          rgvStatusEdit.setWorkstationoverload12(rgvStatus.getWorkstationoverload12());
       	          rgvStatusEdit.setWorkstationoverload13(rgvStatus.getWorkstationoverload13());
       	          rgvStatusEdit.setWorkstationoverload14(rgvStatus.getWorkstationoverload14());
       	          rgvStatusEdit.setWorkstationoverload15(rgvStatus.getWorkstationoverload15());
       	          rgvStatusEdit.setWorkstationoverload16(rgvStatus.getWorkstationoverload16());
       	          rgvStatusEdit.setWorkstationoverload17(rgvStatus.getWorkstationoverload17());
       	          rgvStatusEdit.setWorkstationoverload18(rgvStatus.getWorkstationoverload18());
       	          rgvStatusEdit.setWorkstationoverload19(rgvStatus.getWorkstationoverload19());
       	          rgvStatusEdit.setWorkstationoverload20(rgvStatus.getWorkstationoverload20());
       	          rgvStatusEdit.setWorkstationoverload21(rgvStatus.getWorkstationoverload21());
       	          rgvStatusEdit.setWorkstationoverload22(rgvStatus.getWorkstationoverload22());
       	          rgvStatusEdit.setWorkstationoverload23(rgvStatus.getWorkstationoverload23());
       	          rgvStatusEdit.setRailwarning0(rgvStatus.getRailwarning0());
       	          rgvStatusEdit.setRailwarning1(rgvStatus.getRailwarning1());
       	          rgvStatusEdit.setRailwarning2(rgvStatus.getRailwarning2());
       	          rgvStatusEdit.setRailwarning3(rgvStatus.getRailwarning3());
       	          rgvStatusEdit.setRailwarning4(rgvStatus.getRailwarning4());
       	          rgvStatusEdit.setRailwarning5(rgvStatus.getRailwarning5());
       	          rgvStatusEdit.setRailwarning6(rgvStatus.getRailwarning6());
       	          rgvStatusEdit.setRailwarning7(rgvStatus.getRailwarning7());
       	          rgvStatusEdit.setRailwarning8(rgvStatus.getRailwarning8());
       	          rgvStatusEdit.setRailwarning9(rgvStatus.getRailwarning9());
       	          rgvStatusEdit.setRailwarning10(rgvStatus.getRailwarning10());
       	          rgvStatusEdit.setRailwarning11(rgvStatus.getRailwarning11());
       	          rgvStatusEdit.setRailwarning12(rgvStatus.getRailwarning12());
       	          rgvStatusEdit.setRailwarning13(rgvStatus.getRailwarning13());
       	          rgvStatusEdit.setRailwarning14(rgvStatus.getRailwarning14());
       	          rgvStatusEdit.setRailwarning15(rgvStatus.getRailwarning15());
       	          rgvStatusEdit.setRailwarning16(rgvStatus.getRailwarning16());
       	          rgvStatusEdit.setRailwarning17(rgvStatus.getRailwarning17());
       	          rgvStatusEdit.setRailwarning18(rgvStatus.getRailwarning18());
       	          rgvStatusEdit.setRailwarning19(rgvStatus.getRailwarning19());
       	          rgvStatusEdit.setRailwarning20(rgvStatus.getRailwarning20());
       	          rgvStatusEdit.setRailwarning21(rgvStatus.getRailwarning21());
       	          rgvStatusEdit.setRailwarning22(rgvStatus.getRailwarning22());
       	          rgvStatusEdit.setRailwarning23(rgvStatus.getRailwarning23());
       	          rgvStatusEdit.setUrgentstop0(rgvStatus.getUrgentstop0());
       	          rgvStatusEdit.setUrgentstop1(rgvStatus.getUrgentstop1());
       	          rgvStatusEdit.setUrgentstop2(rgvStatus.getUrgentstop2());
       	          rgvStatusEdit.setUrgentstop3(rgvStatus.getUrgentstop3());
       	          rgvStatusEdit.setUrgentstop4(rgvStatus.getUrgentstop4());
       	          rgvStatusEdit.setUrgentstop5(rgvStatus.getUrgentstop5());
       	          rgvStatusEdit.setUrgentstop6(rgvStatus.getUrgentstop6());
       	          rgvStatusEdit.setUrgentstop7(rgvStatus.getUrgentstop7());
       	          rgvStatusEdit.setUrgentstop8(rgvStatus.getUrgentstop8());
       	          rgvStatusEdit.setUrgentstop9(rgvStatus.getUrgentstop9());
       	          rgvStatusEdit.setUrgentstop10(rgvStatus.getUrgentstop10());
       	          rgvStatusEdit.setUrgentstop11(rgvStatus.getUrgentstop11());
       	          rgvStatusEdit.setUrgentstop12(rgvStatus.getUrgentstop12());
       	          rgvStatusEdit.setUrgentstop13(rgvStatus.getUrgentstop13());
       	          rgvStatusEdit.setUrgentstop14(rgvStatus.getUrgentstop14());
       	          rgvStatusEdit.setUrgentstop15(rgvStatus.getUrgentstop15());
       	          rgvStatusEdit.setUrgentstop16(rgvStatus.getUrgentstop16());
       	          rgvStatusEdit.setUrgentstop17(rgvStatus.getUrgentstop17());
       	          rgvStatusEdit.setUrgentstop18(rgvStatus.getUrgentstop18());
       	          rgvStatusEdit.setUrgentstop19(rgvStatus.getUrgentstop19());
       	          rgvStatusEdit.setUrgentstop20(rgvStatus.getUrgentstop20());
       	          rgvStatusEdit.setUrgentstop21(rgvStatus.getUrgentstop21());
       	          rgvStatusEdit.setUrgentstop22(rgvStatus.getUrgentstop22());
       	          rgvStatusEdit.setUrgentstop23(rgvStatus.getUrgentstop23());
       	          rgvStatusEdit.setIostatus0(rgvStatus.getIostatus0());
       	          rgvStatusEdit.setIostatus1(rgvStatus.getIostatus1());
       	          rgvStatusEdit.setIostatus2(rgvStatus.getIostatus2());
       	          rgvStatusEdit.setIostatus3(rgvStatus.getIostatus3());
       	          rgvStatusEdit.setIostatus4(rgvStatus.getIostatus4());
       	          rgvStatusEdit.setIostatus5(rgvStatus.getIostatus5());
       	          rgvStatusEdit.setIostatus6(rgvStatus.getIostatus6());
       	          rgvStatusEdit.setIostatus7(rgvStatus.getIostatus7());
       	          rgvStatusEdit.setIostatus8(rgvStatus.getIostatus8());
       	          rgvStatusEdit.setIostatus9(rgvStatus.getIostatus9());
       	          rgvStatusEdit.setIostatus10(rgvStatus.getIostatus10());
       	          rgvStatusEdit.setIostatus11(rgvStatus.getIostatus11());
       	          rgvStatusEdit.setIostatus12(rgvStatus.getIostatus12());
       	          rgvStatusEdit.setIostatus13(rgvStatus.getIostatus13());
       	          rgvStatusEdit.setIostatus14(rgvStatus.getIostatus14());
       	          rgvStatusEdit.setRgventerexitoverload(rgvStatus.getRgventerexitoverload());
       	          rgvStatusEdit.setRgvmoveoverload(rgvStatus.getRgvmoveoverload());
       	          rgvStatusEdit.setRgvrailwarn(rgvStatus.getRgvrailwarn());
       	          rgvStatusEdit.setRgvservomoterwarn(rgvStatus.getRgvservomoterwarn());
       	          rgvStatusEdit.setRgvprezonewarn(rgvStatus.getRgvprezonewarn());
       	          rgvStatusEdit.setRgvbackzonewarn(rgvStatus.getRgvbackzonewarn());
       	          rgvStatusEdit.setRgvlightcovered(rgvStatus.getRgvlightcovered());
       	          rgvStatusEdit.setRgvfull(rgvStatus.getRgvfull());
       	          rgvStatusEdit.setRgvruning(rgvStatus.getRgvruning());
       	          rgvStatusEdit.setRgvcurrentpos(rgvStatus.getRgvcurrentpos());
       	          rgvStatusEdit.setRgvdestpos(rgvStatus.getRgvdestpos());
       	          rgvStatusEdit.setPlcsystemrunning(rgvStatus.getPlcsystemrunning());
       	          rgvStatusEdit.setPlcbysoftware(rgvStatus.getPlcbysoftware());
       	          rgvStatusEdit.setPlconautocontroll(rgvStatus.getPlconautocontroll());
       	          rgvStatusEdit.setCombinateurgent(rgvStatus.getCombinateurgent());
       	          rgvStatusEdit.setOilpumpoverload(rgvStatus.getOilpumpoverload());
       	          rgvStatusEdit.setConnectpoweroverload(rgvStatus.getConnectpoweroverload());
       	          rgvStatusEdit.setLiftpoweroverload(rgvStatus.getLiftpoweroverload());
       	          rgvStatusEdit.setPhrasefailed(rgvStatus.getPhrasefailed());
       	          rgvStatusEdit.setMaintaindooropen(rgvStatus.getMaintaindooropen());
       	          rgvStatusEdit.setCreateDatetime(rgvStatus.getCreateDatetime());
       	          rgvStatusEdit.setUpdateDatetime(rgvStatus.getUpdateDatetime());
       	          rgvStatusEdit.setVersion(rgvStatus.getVersion());
       	          rgvStatusEdit.setCode(rgvStatus.getCode());
       	          rgvStatusEdit.setNameCn(rgvStatus.getNameCn());
       	          rgvStatusEdit.setNameEn(rgvStatus.getNameEn());
       	          rgvStatusEdit.setCreateBy(rgvStatus.getCreateBy());
       	          rgvStatusEdit.setUpdateBy(rgvStatus.getUpdateBy());
       	          
       	          
       	       rgvStatusEdit.setEntering0(rgvStatus.getEntering0());
    	          rgvStatusEdit.setEntering1(rgvStatus.getEntering1());
    	          rgvStatusEdit.setEntering2(rgvStatus.getEntering2());
    	          rgvStatusEdit.setEntering3(rgvStatus.getEntering3());
    	          rgvStatusEdit.setEntering4(rgvStatus.getEntering4());
    	          rgvStatusEdit.setEntering5(rgvStatus.getEntering5());
    	          rgvStatusEdit.setEntering6(rgvStatus.getEntering6());
    	          rgvStatusEdit.setEntering7(rgvStatus.getEntering7());
    	          rgvStatusEdit.setEntering8(rgvStatus.getEntering8());
    	          rgvStatusEdit.setEntering9(rgvStatus.getEntering9());
    	          rgvStatusEdit.setEntering10(rgvStatus.getEntering10());
    	          rgvStatusEdit.setEntering11(rgvStatus.getEntering11());
    	          rgvStatusEdit.setEntering12(rgvStatus.getEntering12());
    	          rgvStatusEdit.setEntering13(rgvStatus.getEntering13());
    	          rgvStatusEdit.setEntering14(rgvStatus.getEntering14());
    	          rgvStatusEdit.setEntering15(rgvStatus.getEntering15());
    	          rgvStatusEdit.setEntering16(rgvStatus.getEntering16());
    	          rgvStatusEdit.setEntering17(rgvStatus.getEntering17());
    	          rgvStatusEdit.setEntering18(rgvStatus.getEntering18());
    	          rgvStatusEdit.setEntering19(rgvStatus.getEntering19());
    	          rgvStatusEdit.setEntering20(rgvStatus.getEntering20());
    	          rgvStatusEdit.setEntering21(rgvStatus.getEntering21());
    	          rgvStatusEdit.setEntering22(rgvStatus.getEntering22());
    	          rgvStatusEdit.setEntering23(rgvStatus.getEntering23());
			  
    	          rgvStatusEdit.setSt0Outing(rgvStatus.getSt0Outing());
			//rgvStatusEdit.setCode(rgvStatus.getCode());
			//rgvStatusEdit.setNameCn(rgvStatus.getNameCn());
			//rgvStatusEdit.setNameEn(rgvStatus.getNameEn());
			
			rgvStatusEdit.increaseVersion();
			rgvStatusEdit.setUpdateDatetime(new Date());
			rgvStatusEdit.setUpdateBy(user.getUserCode());
			
			rgvStatusEdit.setCreateBy(createByOrginal);
			rgvStatusEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= rgvStatusService.updateRgvStatus( rgvStatusEdit);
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
