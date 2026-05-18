package com.proiot.plc.controller;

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
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.domain.PlineStatus;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.service.PlcStatusService;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.plc.service.impl.PlineStatusServiceImpl;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.plc.view.PlcStatusListExcelView;
import com.proiot.plc.view.PlcStatusListItext5PDFView;
import com.proiot.product.domain.LoadProduct;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductBominstall;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductBominstallServiceImpl;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.torque.domain.NiujuTaskrecord;
import com.proiot.torque.service.impl.NiujuTaskrecordServiceImpl;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/plc")
public class PlcStatusController extends BaseController {
	@Autowired
	private PlcStatusServiceImpl plcStatusService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("PlcStatusController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end PlcStatusController will destory");
	}

	@RequestMapping(value = "/plcStatusList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("plc/plcStatusList");
	    return mv;
		//return "plc/plcStatusList";
	}

	@RequestMapping(value = "/ajaxSearchPlcStatusList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchPlcStatusList(
			HttpServletRequest request) {
		logger.info("PlcStatus Controller ajaxSearch PlcStatus List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 100;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = plcStatusService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdatePlcStatus.ef")
	@ResponseBody
	public String ajaxUpdatePlcStatus(HttpServletRequest request) {
		System.out.println("PlcStatus Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			PlcStatus plcStatus = (PlcStatus) (plcStatusService
					.getById(id));

			plcStatus.setCode(code);
			
			

			plcStatus.increaseVersion();
			plcStatus.setUpdateDatetime(new Date());
			plcStatusService.updatePlcStatus(plcStatus);
			logger.debug("updateplcStatus nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ plcStatus.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			PlcStatus plcStatus = new PlcStatus();
			plcStatus.setCode(code);
			
			plcStatus.setVersion(1);
			plcStatus.setUpdateDatetime(new Date());
			plcStatus.setCreateDatetime(new Date());
			plcStatusService.addPlcStatus(plcStatus);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeletePlcStatuses.ef")
	@ResponseBody
	public String ajaxDeletePlcStatuses(HttpServletRequest request) {
		System.out
				.println("PlcStatus controller :ajaxDelete PlcStatuses.ef ");
		String plcStatusIdStr = request.getParameter("plcStatusId");
		String[] plcStatusIdStrs = StringUtils.split(plcStatusIdStr, ",");
		for (int i = 0; i < plcStatusIdStrs.length; i++) {
			System.out
					.println("plcStatus controller :start delete rows  data plcStatus:"
							+ plcStatusIdStrs[i]);
			int plcStatusId = Integer.valueOf(plcStatusIdStrs[i])
					.intValue();
			//plcStatusService.deletePlcStatus(plcStatusId);
			
			
			Result result=plcStatusService.deletePlcStatus(plcStatusId);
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

	@RequestMapping(value = "/exportPlcStatusListToExcel.ef")
	public ModelAndView exportPlcStatusListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportPlcStatusListToExcel  rowsPerPageStr:"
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

		List retList = plcStatusService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		PlcStatusListExcelView view = new PlcStatusListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("plcStatusList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportPlcStatusListToPDF.ef")
	public ModelAndView exportPlcStatusListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportPlcStatusListToPDF   rowsPerPageStr:"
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

		List retList = plcStatusService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :PlcStatusListItext5PDFView view = new PlcStatusListItext5PDFView(rectangle.rotate());
		
		PlcStatusListItext5PDFView view = new PlcStatusListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("plcStatusList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportPlcStatusCurrentListToExcel.ef")
	public ModelAndView exportPlcStatusCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportplcStatus current page  rowsPerPageStr:"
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

		PaginationSupport page = plcStatusService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("plcStatusList", page.getItems());
		md.setView(new PlcStatusListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportPlcStatusCurrentListToPDF.ef")
	public ModelAndView exportPlcStatusCurrentListToPDF(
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
				.println(" exportplcStatusCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = plcStatusService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//PlcStatusListItext5PDFView view = new PlcStatusListItext5PDFView(rectangle.rotate());
		
		PlcStatusListItext5PDFView view = new PlcStatusListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("plcStatusList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadPlcStatusList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadPlcStatusList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadPlcStatusList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("PlcStatus Controller ajaxUploadPlcStatusList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadPlcStatusListByFile(files[i]);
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
	
	
	public int uploadPlcStatusListByFile(MultipartFile file) {
		logger.info("uploadplcStatusListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("PlcStatusController ajaxUpload PlcStatus List.ef- is not empty ,file name:"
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
					logger.debug("uploadplcStatusListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						PlcStatus plcStatus = new PlcStatus();
						plcStatus.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						
						//plcStatus.setEmail(getCellFormatValue(row.getCell(3)));
						plcStatus.setUpdateDatetime(new Date());
						plcStatus.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(plcStatus.getCode())
								) {

							System.out.println("plcStatus:" + plcStatus.toString());
							plcStatusService.addPlcStatus(plcStatus);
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

	
    
   @RequestMapping(value = "/plcStatusEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditPlcStatus(HttpServletRequest request) {
		System.out.println("PlcStatus controller :plcStatusEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/plc/plcStatusEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			PlcStatus plcStatus = new PlcStatus();
			mv.addObject("plcStatus",plcStatus);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  PlcStatus plcStatus = plcStatusService.getById(id);
		  mv.addObject("plcStatus",plcStatus);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/plcStatusCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditPlcStatusCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/plc/plcStatusEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		PlcStatus plcStatus = plcStatusService.getById(id);
		plcStatus.setId(0);
		mv.addObject("plcStatus",plcStatus);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSavePlcStatusDetail.ef")
    @ResponseBody 
    public String   ajaxSavePlcStatusDetail(@Valid   PlcStatus plcStatus,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update PlcStatus  to update :="+plcStatus.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "plcStatus."+fieldError.getField()+"."+fieldError.getCode();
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
    	     plcStatus.setUpdateBy(user.getUserCode());
    	     Result validateResult=plcStatusService.validateUpdate(plcStatus);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( plcStatus.getId()<=0){
             
        	  plcStatus.setCreateBy(user.getUserCode());
        	  
              Result result=plcStatusService.addPlcStatus(plcStatus);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			PlcStatus plcStatusEdit= (PlcStatus)( plcStatusService.getById(plcStatus.getId()));
			String createByOrginal= plcStatusEdit.getCreateBy();
			Date   creteDatetimeOrginal= plcStatusEdit.getCreateDatetime();
			if(plcStatusEdit.getVersion()!=plcStatus.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          plcStatusEdit.setMacAddr(plcStatus.getMacAddr());
       	          plcStatusEdit.setPlatformCode(plcStatus.getPlatformCode());
       	          plcStatusEdit.setTargetAddr(plcStatus.getTargetAddr());
       	          plcStatusEdit.setFullIndication(plcStatus.getFullIndication());
       	          plcStatusEdit.setWorkReady(plcStatus.getWorkReady());
       	          plcStatusEdit.setWorkComplete(plcStatus.getWorkComplete());
       	          plcStatusEdit.setEnterable(plcStatus.getEnterable());
       	          plcStatusEdit.setEntering(plcStatus.getEntering());
       	          plcStatusEdit.setExitable(plcStatus.getExitable());
       	          plcStatusEdit.setExiting(plcStatus.getExiting());
       	          plcStatusEdit.setInt1(plcStatus.getInt1());
       	          plcStatusEdit.setInt2(plcStatus.getInt2());
       	          plcStatusEdit.setMesControl(plcStatus.getMesControl());
       	          plcStatusEdit.setPlcStart(plcStatus.getPlcStart());
       	          plcStatusEdit.setPlcAskStop(plcStatus.getPlcAskStop());
       	          plcStatusEdit.setCreateDatetime(plcStatus.getCreateDatetime());
       	          plcStatusEdit.setUpdateDatetime(plcStatus.getUpdateDatetime());
       	          plcStatusEdit.setVersion(plcStatus.getVersion());
       	          plcStatusEdit.setBoolean2(plcStatus.getBoolean2());
       	          plcStatusEdit.setBoolean1(plcStatus.getBoolean1());
       	          plcStatusEdit.setId(plcStatus.getId());
			
			//plcStatusEdit.setCode(plcStatus.getCode());
			//plcStatusEdit.setNameCn(plcStatus.getNameCn());
			//plcStatusEdit.setNameEn(plcStatus.getNameEn());
			
			plcStatusEdit.increaseVersion();
			plcStatusEdit.setUpdateDatetime(new Date());
			plcStatusEdit.setUpdateBy(user.getUserCode());
			
			plcStatusEdit.setCreateBy(createByOrginal);
			plcStatusEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= plcStatusService.updatePlcStatus( plcStatusEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    @Autowired
    ProductPlanBreakerServiceImpl productPlanBreakerService;
    @Autowired
    ProductlineSequenceServiceImpl productlineSequenceService;
    @Autowired
    LoadProductServiceImpl loadProductService;
    @Autowired
    ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
    @Autowired
    PlineStatusServiceImpl plineStatusService;
    
	@Autowired
	private ProductBominstallServiceImpl productBominstallService;
	@Autowired
	private NiujuTaskrecordServiceImpl niujuTaskrecordService;
	
    
    @RequestMapping(value = "/getPlatformbyMac.ef")
    @ResponseBody 
    public String    getPlcstatusBymacaddr(HttpServletRequest request) {
	
		String  macaddr=  request.getParameter("wkmacAddr"); 
		System.out.println("PlcStatus controller :getPlcstatusBymacaddr "+macaddr);
		
		PlcStatus status=plcStatusService.getByMacAddr(Integer.valueOf(macaddr));
		String productCategory="DQS";
		Result result =new Result();
		
		ArrayList<String> breakersns= new ArrayList<String>();
		 String customer="";
		if(status==null) {
			result.setResultCode(Result.NoDataFound);
			 result.setMessage(getLocalMessage(Result.NoDataFound));
		}else {
			System.out.println("status get platform="+status.getPlatformCode());
			if(status.getPlatformCode()>0) {
			   List<LoadProduct> list= loadProductService.getListByPlatform(status.getPlatformCode());
			   System.out.println("List<LoadProduct> list="+list.size());
			   String sns[]= new String[3];
			   String productInfos[]=new String[3];
			   sns[0]="";
			   sns[1]="";
			   sns[2]="";
			   productInfos[0]="";
			   productInfos[1]="";
			   productInfos[2]="";
			   String sn="";
			   if(list.size()>0) {
				   
				   for(int i=0;i<list.size();i++) {
					   sns[i]=list.get(i).getSerialCode();
					   sn=sns[i];
					   if(StringUtils.isBlank(sn))continue;
					   ProductPlanSwitchgear item= productPlanSwitchgearService.findByCode(sn);
					   
					   ProductBominstall bominstall =  productBominstallService.findByCode(sn);

					   
					   customer= item.getCustomerNameCn();
					   if(item!=null) {
						   productInfos[i]=sn+"/"+item.getCombineType();
					       status.setCategory(item.getCategory()+"-"+item.getRatedVoltage());
					       if(item.getCategory().equalsIgnoreCase("DQC")) {
								productCategory="DQC";
							}
					       List<ProductPlanBreaker> breakers= productPlanBreakerService.getByparentCode(sn);
					       for(ProductPlanBreaker breaker:breakers) {
					    	       breakersns.add(breaker.getCode());
					       }
					   }
					   
				   }
				  // List<ProductlineSequence> seqs= productlineSequenceService.getAllProductSequences(productCategory);
				   //status.setSeqs(seqs);
				   status.setProductSns(sns);
				   if(breakersns==null) {
					   breakersns=new ArrayList<String>();
					   breakersns.add("");
					   breakersns.add("");
					   breakersns.add("");
					   breakersns.add("");
				   }
				   if(breakersns.size()<4) {
					   for(int j=breakersns.size()+1;j<=4;j++)breakersns.add("");
				   }
				   status.setBreakersns(breakersns);
				   status.setProductInfos(productInfos);
				   status.setCustomer(customer);
			   }else {
				   
			   }
			   
			   String[] wbss = sns[0].split("-");
			   String wbs = wbss[0];

			   System.err.println("test is =" + basDictTypeService.findByCode("OPENNIUJU").getSingleValue());
			   
			   if(basDictTypeService.findByCode("OPENNIUJU").getSingleValue().equalsIgnoreCase("Y")) {
				   
			    System.err.println("wbs is =" + wbs);
		    	NiujuTaskrecord niujuTaskrecord = niujuTaskrecordService.getNiujuTaskrecord(wbs,macaddr);
		    	if(niujuTaskrecord==null) {
		    		System.err.println("找不到扭矩任务记录");
		    	}else {
		    		String task = niujuTaskrecord.getNiujutask();
		        	if (task.isEmpty()||task.equalsIgnoreCase("")||task==null) {
		        		 System.err.println("该工位未配置扭矩任务，无扭矩任务下发");
		        	}else {
		        	//sendniujutask(task);
					}
		        	
		    	}
			   
			}
			}
			
			PlineStatus plineStatus= plineStatusService.findByCode("XMHF");
			status.setLongPlatformInDuiduo(plineStatus.getPlatformLongNum());
			status.setShortPlatformInDuiduo(plineStatus.getPlatformShortNum());
			
			result.setRetObject(status);
			result.setResultCode(Result.Success);
			result.setMessage(Result.Success);
		}
	 	return com.alibaba.fastjson.JSON.toJSONString(result);   
	 	
		
    }
    
    
}
