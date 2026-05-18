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
import com.proiot.plc.domain.PlineStatus;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.service.PlineStatusService;
import com.proiot.plc.service.impl.PlineStatusServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.plc.view.PlineStatusListExcelView;
import com.proiot.plc.view.PlineStatusListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/plc")
public class PlineStatusController extends BaseController {
	@Autowired
	private PlineStatusServiceImpl plineStatusService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("PlineStatusController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end PlineStatusController will destory");
	}

	@RequestMapping(value = "/plineStatusList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("plc/plineStatusList");
	    return mv;
		//return "plc/plineStatusList";
	}

	@RequestMapping(value = "/ajaxSearchPlineStatusList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchPlineStatusList(
			HttpServletRequest request) {
		logger.info("PlineStatus Controller ajaxSearch PlineStatus List----");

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

		PaginationSupport page = plineStatusService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdatePlineStatus.ef")
	@ResponseBody
	public String ajaxUpdatePlineStatus(HttpServletRequest request) {
		System.out.println("PlineStatus Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			PlineStatus plineStatus = (PlineStatus) (plineStatusService
					.getById(id));

			plineStatus.setCode(code);
			plineStatus.setNameCn(nameCn);
			plineStatus.setNameEn(nameEn);
			

			plineStatus.increaseVersion();
			plineStatus.setUpdateDatetime(new Date());
			plineStatusService.updatePlineStatus(plineStatus);
			logger.debug("updateplineStatus nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ plineStatus.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			PlineStatus plineStatus = new PlineStatus();
			plineStatus.setCode(code);
			plineStatus.setNameCn(nameCn);
			plineStatus.setNameEn(nameEn);
			plineStatus.setVersion(1);
			plineStatus.setUpdateDatetime(new Date());
			plineStatus.setCreateDatetime(new Date());
			plineStatusService.addPlineStatus(plineStatus);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeletePlineStatuses.ef")
	@ResponseBody
	public String ajaxDeletePlineStatuses(HttpServletRequest request) {
		System.out
				.println("PlineStatus controller :ajaxDelete PlineStatuses.ef ");
		String plineStatusIdStr = request.getParameter("plineStatusId");
		String[] plineStatusIdStrs = StringUtils.split(plineStatusIdStr, ",");
		for (int i = 0; i < plineStatusIdStrs.length; i++) {
			System.out
					.println("plineStatus controller :start delete rows  data plineStatus:"
							+ plineStatusIdStrs[i]);
			int plineStatusId = Integer.valueOf(plineStatusIdStrs[i])
					.intValue();
			//plineStatusService.deletePlineStatus(plineStatusId);
			
			
			Result result=plineStatusService.deletePlineStatus(plineStatusId);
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

	@RequestMapping(value = "/exportPlineStatusListToExcel.ef")
	public ModelAndView exportPlineStatusListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportPlineStatusListToExcel  rowsPerPageStr:"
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

		List retList = plineStatusService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		PlineStatusListExcelView view = new PlineStatusListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("plineStatusList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportPlineStatusListToPDF.ef")
	public ModelAndView exportPlineStatusListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportPlineStatusListToPDF   rowsPerPageStr:"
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

		List retList = plineStatusService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :PlineStatusListItext5PDFView view = new PlineStatusListItext5PDFView(rectangle.rotate());
		
		PlineStatusListItext5PDFView view = new PlineStatusListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("plineStatusList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportPlineStatusCurrentListToExcel.ef")
	public ModelAndView exportPlineStatusCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportplineStatus current page  rowsPerPageStr:"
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

		PaginationSupport page = plineStatusService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("plineStatusList", page.getItems());
		md.setView(new PlineStatusListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportPlineStatusCurrentListToPDF.ef")
	public ModelAndView exportPlineStatusCurrentListToPDF(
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
				.println(" exportplineStatusCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = plineStatusService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//PlineStatusListItext5PDFView view = new PlineStatusListItext5PDFView(rectangle.rotate());
		
		PlineStatusListItext5PDFView view = new PlineStatusListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("plineStatusList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadPlineStatusList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadPlineStatusList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadPlineStatusList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("PlineStatus Controller ajaxUploadPlineStatusList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadPlineStatusListByFile(files[i]);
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
	
	
	public int uploadPlineStatusListByFile(MultipartFile file) {
		logger.info("uploadplineStatusListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("PlineStatusController ajaxUpload PlineStatus List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());

				Sheet sheet  = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadplineStatusListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						PlineStatus plineStatus = new PlineStatus();
						plineStatus.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						plineStatus.setNameEn(getCellFormatValue(row
								.getCell(1)));
						plineStatus.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//plineStatus.setEmail(getCellFormatValue(row.getCell(3)));
						plineStatus.setUpdateDatetime(new Date());
						plineStatus.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(plineStatus.getCode())
								&& ! StringUtils.isBlank(plineStatus.getNameCn())
								&& ! StringUtils.isBlank(plineStatus.getNameEn())) {

							System.out.println("plineStatus:" + plineStatus.toString());
							plineStatusService.addPlineStatus(plineStatus);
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

	
    
   @RequestMapping(value = "/plineStatusEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditPlineStatus(HttpServletRequest request) {
		System.out.println("PlineStatus controller :plineStatusEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/plc/plineStatusEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			PlineStatus plineStatus = new PlineStatus();
			mv.addObject("plineStatus",plineStatus);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  PlineStatus plineStatus = plineStatusService.getById(id);
		  mv.addObject("plineStatus",plineStatus);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/plineStatusCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditPlineStatusCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/plc/plineStatusEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		PlineStatus plineStatus = plineStatusService.getById(id);
		plineStatus.setId(0);
		mv.addObject("plineStatus",plineStatus);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSavePlineStatusDetail.ef")
    @ResponseBody 
    public String   ajaxSavePlineStatusDetail(@Valid   PlineStatus plineStatus,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update PlineStatus  to update :="+plineStatus.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "plineStatus."+fieldError.getField()+"."+fieldError.getCode();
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
    	     plineStatus.setUpdateBy(user.getUserCode());
    	     Result validateResult=plineStatusService.validateUpdate(plineStatus);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( plineStatus.getId()<=0){
             
        	  plineStatus.setCreateBy(user.getUserCode());
        	  
              Result result=plineStatusService.addPlineStatus(plineStatus);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			PlineStatus plineStatusEdit= (PlineStatus)( plineStatusService.getById(plineStatus.getId()));
			String createByOrginal= plineStatusEdit.getCreateBy();
			Date   creteDatetimeOrginal= plineStatusEdit.getCreateDatetime();
			if(plineStatusEdit.getVersion()!=plineStatus.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          plineStatusEdit.setId(plineStatus.getId());
       	          plineStatusEdit.setCode(plineStatus.getCode());
       	          plineStatusEdit.setNameCn(plineStatus.getNameCn());
       	          plineStatusEdit.setNameEn(plineStatus.getNameEn());
       	          plineStatusEdit.setCreateBy(plineStatus.getCreateBy());
       	          plineStatusEdit.setUpdateBy(plineStatus.getUpdateBy());
       	          plineStatusEdit.setCreateDatetime(plineStatus.getCreateDatetime());
       	          plineStatusEdit.setUpdateDatetime(plineStatus.getUpdateDatetime());
       	          plineStatusEdit.setVersion(plineStatus.getVersion());
       	          plineStatusEdit.setAgv1Currentpos(plineStatus.getAgv1Currentpos());
       	          plineStatusEdit.setAgv1Target(plineStatus.getAgv1Target());
       	          plineStatusEdit.setAgv1Tasknum(plineStatus.getAgv1Tasknum());
       	          plineStatusEdit.setAgv1From(plineStatus.getAgv1From());
       	          plineStatusEdit.setAgv1To(plineStatus.getAgv1To());
       	          plineStatusEdit.setAgv1Platform(plineStatus.getAgv1Platform());
       	          plineStatusEdit.setAgv2Currentpos(plineStatus.getAgv2Currentpos());
       	          plineStatusEdit.setAgv2Target(plineStatus.getAgv2Target());
       	          plineStatusEdit.setAgv2Tasknum(plineStatus.getAgv2Tasknum());
       	          plineStatusEdit.setAgv2From(plineStatus.getAgv2From());
       	          plineStatusEdit.setAgv2To(plineStatus.getAgv2To());
       	          plineStatusEdit.setAgv2Platform(plineStatus.getAgv2Platform());
       	          plineStatusEdit.setPlatformLongNum(plineStatus.getPlatformLongNum());
       	          plineStatusEdit.setPlatformShortNum(plineStatus.getPlatformShortNum());
			
			//plineStatusEdit.setCode(plineStatus.getCode());
			//plineStatusEdit.setNameCn(plineStatus.getNameCn());
			//plineStatusEdit.setNameEn(plineStatus.getNameEn());
			
			plineStatusEdit.increaseVersion();
			plineStatusEdit.setUpdateDatetime(new Date());
			plineStatusEdit.setUpdateBy(user.getUserCode());
			
			plineStatusEdit.setCreateBy(createByOrginal);
			plineStatusEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= plineStatusService.updatePlineStatus( plineStatusEdit);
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
