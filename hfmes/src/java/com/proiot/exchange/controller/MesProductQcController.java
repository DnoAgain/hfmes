package com.proiot.exchange.controller;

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
import com.proiot.exchange.domain.MesProductQc;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.exchange.service.MesProductQcService;
import com.proiot.exchange.service.impl.MesProductQcServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.exchange.view.MesProductQcListExcelView;
import com.proiot.exchange.view.MesProductQcListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;


@Controller
@RequestMapping(value = "/exchange")
public class MesProductQcController extends BaseController {
	@Autowired
	private MesProductQcServiceImpl mesProductQcService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	//@Autowired
	//private SpringFromERP springERPClient;	
	@PostConstruct
	public void register() {
		logger.debug("MesProductQcController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end MesProductQcController will destory");
	}
	
	@RequestMapping(value = "/sendMesProductQc.ef")
	@ResponseBody 
	public String sendMesProductQc() {
		/*ProductCabinetQc qcdetail =productCabinetQcService.findByCode("000060478781/3003/001");
	    springERPClient.sendProductCabinetQcToMES("1", qcdetail,"QC01","10001");
	   */ return "";
	}

	@RequestMapping(value = "/mesProductQcList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("exchange/mesProductQcList");
	    return mv;
		//return "exchange/mesProductQcList";
	}

	@RequestMapping(value = "/ajaxSearchMesProductQcList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchMesProductQcList(
			HttpServletRequest request) {
		logger.info("MesProductQc Controller ajaxSearch MesProductQc List----");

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

		PaginationSupport page = mesProductQcService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateMesProductQc.ef")
	@ResponseBody
	public String ajaxUpdateMesProductQc(HttpServletRequest request) {
		System.out.println("MesProductQc Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			MesProductQc mesProductQc = (MesProductQc) (mesProductQcService
					.getById(id));

			mesProductQc.setCode(code);
			
			

			mesProductQc.increaseVersion();
			mesProductQc.setUpdateDatetime(new Date());
			mesProductQcService.updateMesProductQc(mesProductQc);
			logger.debug("updatemesProductQc nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ mesProductQc.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			MesProductQc mesProductQc = new MesProductQc();
			mesProductQc.setCode(code);
			
			mesProductQc.setVersion(1);
			mesProductQc.setUpdateDatetime(new Date());
			mesProductQc.setCreateDatetime(new Date());
			mesProductQcService.addMesProductQc(mesProductQc);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteMesProductQces.ef")
	@ResponseBody
	public String ajaxDeleteMesProductQces(HttpServletRequest request) {
		System.out
				.println("MesProductQc controller :ajaxDelete MesProductQces.ef ");
		String mesProductQcIdStr = request.getParameter("mesProductQcId");
		String[] mesProductQcIdStrs = StringUtils.split(mesProductQcIdStr, ",");
		for (int i = 0; i < mesProductQcIdStrs.length; i++) {
			System.out
					.println("mesProductQc controller :start delete rows  data mesProductQc:"
							+ mesProductQcIdStrs[i]);
			int mesProductQcId = Integer.valueOf(mesProductQcIdStrs[i])
					.intValue();
			//mesProductQcService.deleteMesProductQc(mesProductQcId);
			
			
			Result result=mesProductQcService.deleteMesProductQc(mesProductQcId);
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

	@RequestMapping(value = "/exportMesProductQcListToExcel.ef")
	public ModelAndView exportMesProductQcListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMesProductQcListToExcel  rowsPerPageStr:"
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

		List retList = mesProductQcService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		MesProductQcListExcelView view = new MesProductQcListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("mesProductQcList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMesProductQcListToPDF.ef")
	public ModelAndView exportMesProductQcListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMesProductQcListToPDF   rowsPerPageStr:"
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

		List retList = mesProductQcService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :MesProductQcListItext5PDFView view = new MesProductQcListItext5PDFView(rectangle.rotate());
		
		MesProductQcListItext5PDFView view = new MesProductQcListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("mesProductQcList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMesProductQcCurrentListToExcel.ef")
	public ModelAndView exportMesProductQcCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportmesProductQc current page  rowsPerPageStr:"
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

		PaginationSupport page = mesProductQcService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("mesProductQcList", page.getItems());
		md.setView(new MesProductQcListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportMesProductQcCurrentListToPDF.ef")
	public ModelAndView exportMesProductQcCurrentListToPDF(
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
				.println(" exportmesProductQcCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = mesProductQcService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//MesProductQcListItext5PDFView view = new MesProductQcListItext5PDFView(rectangle.rotate());
		
		MesProductQcListItext5PDFView view = new MesProductQcListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("mesProductQcList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadMesProductQcList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadMesProductQcList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadMesProductQcList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("MesProductQc Controller ajaxUploadMesProductQcList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadMesProductQcListByFile(files[i]);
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
	
	
	public int uploadMesProductQcListByFile(MultipartFile file) {
		logger.info("uploadmesProductQcListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("MesProductQcController ajaxUpload MesProductQc List.ef- is not empty ,file name:"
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
					logger.debug("uploadmesProductQcListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						MesProductQc mesProductQc = new MesProductQc();
						mesProductQc.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						
						//mesProductQc.setEmail(getCellFormatValue(row.getCell(3)));
						mesProductQc.setUpdateDatetime(new Date());
						mesProductQc.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(mesProductQc.getCode())
								) {

							System.out.println("mesProductQc:" + mesProductQc.toString());
							mesProductQcService.addMesProductQc(mesProductQc);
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

	
	
	@RequestMapping(value = "/mesProductQcCopy.ef")
    @ResponseBody 
    public ModelAndView   ajaxCopyMesProductQc(HttpServletRequest request) {
		System.out.println("MesProductQc controller :mesProductQcEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/exchange/mesProductQcEdit");
		String idStr=  request.getParameter("id"); 
		
		
		  int id = Integer.valueOf( idStr).intValue();
		  MesProductQc mesProductQc = mesProductQcService.getById(id);
		  mesProductQc.setId(0);
		  mv.addObject("mesProductQc",mesProductQc);
		
	
		return mv;
    }
    
   @RequestMapping(value = "/mesProductQcEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditMesProductQc(HttpServletRequest request) {
		System.out.println("MesProductQc controller :mesProductQcEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/exchange/mesProductQcEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			MesProductQc mesProductQc = new MesProductQc();
			mv.addObject("mesProductQc",mesProductQc);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  MesProductQc mesProductQc = mesProductQcService.getById(id);
		  mv.addObject("mesProductQc",mesProductQc);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveMesProductQcDetail.ef")
    @ResponseBody 
    public String   ajaxSaveMesProductQcDetail(@Valid   MesProductQc mesProductQc,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update MesProductQc  to update :="+mesProductQc.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "mesProductQc."+fieldError.getField()+"."+fieldError.getCode();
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
    	     mesProductQc.setUpdateBy(user.getUserCode());
    	     Result validateResult=mesProductQcService.validateUpdate(mesProductQc);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( mesProductQc.getId()<=0){
             
        	  mesProductQc.setCreateBy(user.getUserCode());
        	  
              Result result=mesProductQcService.addMesProductQc(mesProductQc);
              result.setMessage(getLocalMessage(result.getResultCode()));  
              result.setRetObject(mesProductQc); 
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			MesProductQc mesProductQcEdit= (MesProductQc)( mesProductQcService.getById(mesProductQc.getId()));
			String createByOrginal= mesProductQcEdit.getCreateBy();
			Date   creteDatetimeOrginal= mesProductQcEdit.getCreateDatetime();
			if(mesProductQcEdit.getVersion()!=mesProductQc.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          mesProductQcEdit.setId(mesProductQc.getId());
       	          mesProductQcEdit.setCode(mesProductQc.getCode());
       	          mesProductQcEdit.setCreateBy(mesProductQc.getCreateBy());
       	          mesProductQcEdit.setUpdateBy(mesProductQc.getUpdateBy());
       	          mesProductQcEdit.setCreateDatetime(mesProductQc.getCreateDatetime());
       	          mesProductQcEdit.setUpdateDatetime(mesProductQc.getUpdateDatetime());
       	          mesProductQcEdit.setVersion(mesProductQc.getVersion());
       	          mesProductQcEdit.setUploadStatus(mesProductQc.getUploadStatus());
			
			//mesProductQcEdit.setCode(mesProductQc.getCode());
			//mesProductQcEdit.setNameCn(mesProductQc.getNameCn());
			//mesProductQcEdit.setNameEn(mesProductQc.getNameEn());
			
			mesProductQcEdit.increaseVersion();
			mesProductQcEdit.setUpdateDatetime(new Date());
			mesProductQcEdit.setUpdateBy(user.getUserCode());
			
			mesProductQcEdit.setCreateBy(createByOrginal);
			mesProductQcEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= mesProductQcService.updateMesProductQc( mesProductQcEdit);
	        result.setRetObject(mesProductQcEdit);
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
