package com.proiot.process.controller;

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
import com.proiot.process.domain.Vstation;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.VstationService;
import com.proiot.process.service.impl.VstationServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.process.view.VstationListExcelView;
import com.proiot.process.view.VstationListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class VstationController extends BaseController {
	@Autowired
	private VstationServiceImpl vstationService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("VstationController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end VstationController will destory");
	}

	@RequestMapping(value = "/vstationList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/vstationList");
	    return mv;
		//return "process/vstationList";
	}

	@RequestMapping(value = "/ajaxSearchVstationList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchVstationList(
			HttpServletRequest request) {
		logger.info("Vstation Controller ajaxSearch Vstation List----");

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

		PaginationSupport page = vstationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateVstation.ef")
	@ResponseBody
	public String ajaxUpdateVstation(HttpServletRequest request) {
		System.out.println("Vstation Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Vstation vstation = (Vstation) (vstationService
					.getById(id));

			vstation.setCode(code);
			vstation.setNameCn(nameCn);
			vstation.setNameEn(nameEn);
			

			vstation.increaseVersion();
			vstation.setUpdateDatetime(new Date());
			vstationService.updateVstation(vstation);
			logger.debug("updatevstation nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ vstation.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Vstation vstation = new Vstation();
			vstation.setCode(code);
			vstation.setNameCn(nameCn);
			vstation.setNameEn(nameEn);
			vstation.setVersion(1);
			vstation.setUpdateDatetime(new Date());
			vstation.setCreateDatetime(new Date());
			vstationService.addVstation(vstation);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteVstationes.ef")
	@ResponseBody
	public String ajaxDeleteVstationes(HttpServletRequest request) {
		System.out
				.println("Vstation controller :ajaxDelete Vstationes.ef ");
		String vstationIdStr = request.getParameter("vstationId");
		String[] vstationIdStrs = StringUtils.split(vstationIdStr, ",");
		for (int i = 0; i < vstationIdStrs.length; i++) {
			System.out
					.println("vstation controller :start delete rows  data vstation:"
							+ vstationIdStrs[i]);
			int vstationId = Integer.valueOf(vstationIdStrs[i])
					.intValue();
			//vstationService.deleteVstation(vstationId);
			
			
			Result result=vstationService.deleteVstation(vstationId);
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

	@RequestMapping(value = "/exportVstationListToExcel.ef")
	public ModelAndView exportVstationListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportVstationListToExcel  rowsPerPageStr:"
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

		List retList = vstationService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		VstationListExcelView view = new VstationListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("vstationList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportVstationListToPDF.ef")
	public ModelAndView exportVstationListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportVstationListToPDF   rowsPerPageStr:"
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

		List retList = vstationService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :VstationListItext5PDFView view = new VstationListItext5PDFView(rectangle.rotate());
		
		VstationListItext5PDFView view = new VstationListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("vstationList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportVstationCurrentListToExcel.ef")
	public ModelAndView exportVstationCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportvstation current page  rowsPerPageStr:"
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

		PaginationSupport page = vstationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("vstationList", page.getItems());
		md.setView(new VstationListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportVstationCurrentListToPDF.ef")
	public ModelAndView exportVstationCurrentListToPDF(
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
				.println(" exportvstationCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = vstationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//VstationListItext5PDFView view = new VstationListItext5PDFView(rectangle.rotate());
		
		VstationListItext5PDFView view = new VstationListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("vstationList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadVstationList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadVstationList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadVstationList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Vstation Controller ajaxUploadVstationList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadVstationListByFile(files[i]);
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
	
	
	public int uploadVstationListByFile(MultipartFile file) {
		logger.info("uploadvstationListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("VstationController ajaxUpload Vstation List.ef- is not empty ,file name:"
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
					logger.debug("uploadvstationListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Vstation vstation = new Vstation();
						vstation.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						vstation.setNameEn(getCellFormatValue(row
								.getCell(1)));
						vstation.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//vstation.setEmail(getCellFormatValue(row.getCell(3)));
						vstation.setUpdateDatetime(new Date());
						vstation.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(vstation.getCode())
								&& ! StringUtils.isBlank(vstation.getNameCn())
								&& ! StringUtils.isBlank(vstation.getNameEn())) {

							System.out.println("vstation:" + vstation.toString());
							vstationService.addVstation(vstation);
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

	
    
   @RequestMapping(value = "/vstationEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditVstation(HttpServletRequest request) {
		System.out.println("Vstation controller :vstationEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/process/vstationEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Vstation vstation = new Vstation();
			mv.addObject("vstation",vstation);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Vstation vstation = vstationService.getById(id);
		  mv.addObject("vstation",vstation);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/vstationCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditVstationCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/process/vstationEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		Vstation vstation = vstationService.getById(id);
		vstation.setId(0);
		mv.addObject("vstation",vstation);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveVstationDetail.ef")
    @ResponseBody 
    public String   ajaxSaveVstationDetail(@Valid   Vstation vstation,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Vstation  to update :="+vstation.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "vstation."+fieldError.getField()+"."+fieldError.getCode();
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
    	     vstation.setUpdateBy(user.getUserCode());
    	     Result validateResult=vstationService.validateUpdate(vstation);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( vstation.getId()<=0){
             
        	  vstation.setCreateBy(user.getUserCode());
        	  
              Result result=vstationService.addVstation(vstation);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Vstation vstationEdit= (Vstation)( vstationService.getById(vstation.getId()));
			String createByOrginal= vstationEdit.getCreateBy();
			Date   creteDatetimeOrginal= vstationEdit.getCreateDatetime();
			if(vstationEdit.getVersion()!=vstation.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          vstationEdit.setMacAddr(vstation.getMacAddr());
       	          vstationEdit.setPlatformCode(vstation.getPlatformCode());
       	          vstationEdit.setTargetAddr(vstation.getTargetAddr());
       	          vstationEdit.setFullIndication(vstation.getFullIndication());
       	          vstationEdit.setWorkReady(vstation.getWorkReady());
       	          vstationEdit.setWorkComplete(vstation.getWorkComplete());
       	          vstationEdit.setEnterable(vstation.getEnterable());
       	          vstationEdit.setEntering(vstation.getEntering());
       	          vstationEdit.setExitable(vstation.getExitable());
       	          vstationEdit.setExiting(vstation.getExiting());
       	          vstationEdit.setInt1(vstation.getInt1());
       	          vstationEdit.setInt2(vstation.getInt2());
       	          vstationEdit.setCreateDatetime(vstation.getCreateDatetime());
       	          vstationEdit.setUpdateDatetime(vstation.getUpdateDatetime());
       	          vstationEdit.setVersion(vstation.getVersion());
       	          vstationEdit.setBoolean2(vstation.getBoolean2());
       	          vstationEdit.setBoolean1(vstation.getBoolean1());
       	          vstationEdit.setId(vstation.getId());
       	          vstationEdit.setCode(vstation.getCode());
       	          vstationEdit.setCreateBy(vstation.getCreateBy());
       	          vstationEdit.setUpdateBy(vstation.getUpdateBy());
       	          vstationEdit.setWkNamecn(vstation.getWkNamecn());
       	          vstationEdit.setMesCode(vstation.getMesCode());
       	          vstationEdit.setAskdata(vstation.getAskdata());
       	          vstationEdit.setAskremove(vstation.getAskremove());
       	          vstationEdit.setProductSn(vstation.getProductSn());
       	          vstationEdit.setEnterTime(vstation.getEnterTime());
       	          vstationEdit.setStaffCode(vstation.getStaffCode());
       	          vstationEdit.setStaffName(vstation.getStaffName());
       	          vstationEdit.setQcStatus(vstation.getQcStatus());
       	          vstationEdit.setAskhelp(vstation.getAskhelp());
       	          vstationEdit.setAskleak(vstation.getAskleak());
       	          vstationEdit.setNameCn(vstation.getNameCn());
       	          vstationEdit.setNameEn(vstation.getNameEn());
			
			//vstationEdit.setCode(vstation.getCode());
			//vstationEdit.setNameCn(vstation.getNameCn());
			//vstationEdit.setNameEn(vstation.getNameEn());
			
			vstationEdit.increaseVersion();
			vstationEdit.setUpdateDatetime(new Date());
			vstationEdit.setUpdateBy(user.getUserCode());
			
			vstationEdit.setCreateBy(createByOrginal);
			vstationEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= vstationService.updateVstation( vstationEdit);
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
