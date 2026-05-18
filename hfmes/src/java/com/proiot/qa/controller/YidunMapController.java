package com.proiot.qa.controller;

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
import com.proiot.qa.domain.YidunMap;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qa.service.YidunMapService;
import com.proiot.qa.service.impl.YidunMapServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qa.view.YidunMapListExcelView;
import com.proiot.qa.view.YidunMapListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qa")
public class YidunMapController extends BaseController {
	@Autowired
	private YidunMapServiceImpl yidunMapService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("YidunMapController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end YidunMapController will destory");
	}

	@RequestMapping(value = "/yidunMapList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qa/yidunMapList");
	    return mv;
		//return "qa/yidunMapList";
	}

	@RequestMapping(value = "/ajaxSearchYidunMapList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchYidunMapList(
			HttpServletRequest request) {
		logger.info("YidunMap Controller ajaxSearch YidunMap List----");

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

		PaginationSupport page = yidunMapService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateYidunMap.ef")
	@ResponseBody
	public String ajaxUpdateYidunMap(HttpServletRequest request) {
		System.out.println("YidunMap Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			YidunMap yidunMap = (YidunMap) (yidunMapService
					.getById(id));

			yidunMap.setCode(code);
			yidunMap.setNameCn(nameCn);
			yidunMap.setNameEn(nameEn);
			

			yidunMap.increaseVersion();
			yidunMap.setUpdateDatetime(new Date());
			yidunMapService.updateYidunMap(yidunMap);
			logger.debug("updateyidunMap nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ yidunMap.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			YidunMap yidunMap = new YidunMap();
			yidunMap.setCode(code);
			yidunMap.setNameCn(nameCn);
			yidunMap.setNameEn(nameEn);
			yidunMap.setVersion(1);
			yidunMap.setUpdateDatetime(new Date());
			yidunMap.setCreateDatetime(new Date());
			yidunMapService.addYidunMap(yidunMap);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteYidunMapes.ef")
	@ResponseBody
	public String ajaxDeleteYidunMapes(HttpServletRequest request) {
		System.out
				.println("YidunMap controller :ajaxDelete YidunMapes.ef ");
		String yidunMapIdStr = request.getParameter("yidunMapId");
		String[] yidunMapIdStrs = StringUtils.split(yidunMapIdStr, ",");
		for (int i = 0; i < yidunMapIdStrs.length; i++) {
			System.out
					.println("yidunMap controller :start delete rows  data yidunMap:"
							+ yidunMapIdStrs[i]);
			int yidunMapId = Integer.valueOf(yidunMapIdStrs[i])
					.intValue();
			//yidunMapService.deleteYidunMap(yidunMapId);
			
			
			Result result=yidunMapService.deleteYidunMap(yidunMapId);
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

	@RequestMapping(value = "/exportYidunMapListToExcel.ef")
	public ModelAndView exportYidunMapListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportYidunMapListToExcel  rowsPerPageStr:"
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

		List retList = yidunMapService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		YidunMapListExcelView view = new YidunMapListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("yidunMapList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportYidunMapListToPDF.ef")
	public ModelAndView exportYidunMapListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportYidunMapListToPDF   rowsPerPageStr:"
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

		List retList = yidunMapService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :YidunMapListItext5PDFView view = new YidunMapListItext5PDFView(rectangle.rotate());
		
		YidunMapListItext5PDFView view = new YidunMapListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("yidunMapList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportYidunMapCurrentListToExcel.ef")
	public ModelAndView exportYidunMapCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportyidunMap current page  rowsPerPageStr:"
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

		PaginationSupport page = yidunMapService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("yidunMapList", page.getItems());
		md.setView(new YidunMapListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportYidunMapCurrentListToPDF.ef")
	public ModelAndView exportYidunMapCurrentListToPDF(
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
				.println(" exportyidunMapCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = yidunMapService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//YidunMapListItext5PDFView view = new YidunMapListItext5PDFView(rectangle.rotate());
		
		YidunMapListItext5PDFView view = new YidunMapListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("yidunMapList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadYidunMapList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadYidunMapList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadYidunMapList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("YidunMap Controller ajaxUploadYidunMapList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadYidunMapListByFile(files[i]);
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
	
	
	public int uploadYidunMapListByFile(MultipartFile file) {
		logger.info("uploadyidunMapListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("YidunMapController ajaxUpload YidunMap List.ef- is not empty ,file name:"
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
					logger.debug("uploadyidunMapListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						YidunMap yidunMap = new YidunMap();
						yidunMap.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						yidunMap.setNameEn(getCellFormatValue(row
								.getCell(1)));
						yidunMap.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//yidunMap.setEmail(getCellFormatValue(row.getCell(3)));
						yidunMap.setUpdateDatetime(new Date());
						yidunMap.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(yidunMap.getCode())
								&& ! StringUtils.isBlank(yidunMap.getNameCn())
								&& ! StringUtils.isBlank(yidunMap.getNameEn())) {

							System.out.println("yidunMap:" + yidunMap.toString());
							yidunMapService.addYidunMap(yidunMap);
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

	
    
   @RequestMapping(value = "/yidunMapEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditYidunMap(HttpServletRequest request) {
		System.out.println("YidunMap controller :yidunMapEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qa/yidunMapEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			YidunMap yidunMap = new YidunMap();
			mv.addObject("yidunMap",yidunMap);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  YidunMap yidunMap = yidunMapService.getById(id);
		  mv.addObject("yidunMap",yidunMap);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/yidunMapCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditYidunMapCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qa/yidunMapEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		YidunMap yidunMap = yidunMapService.getById(id);
		yidunMap.setId(0);
		mv.addObject("yidunMap",yidunMap);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveYidunMapDetail.ef")
    @ResponseBody 
    public String   ajaxSaveYidunMapDetail(@Valid   YidunMap yidunMap,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update YidunMap  to update :="+yidunMap.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "yidunMap."+fieldError.getField()+"."+fieldError.getCode();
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
    	     yidunMap.setUpdateBy(user.getUserCode());
    	     Result validateResult=yidunMapService.validateUpdate(yidunMap);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( yidunMap.getId()<=0){
             
        	  yidunMap.setCreateBy(user.getUserCode());
        	  
              Result result=yidunMapService.addYidunMap(yidunMap);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			YidunMap yidunMapEdit= (YidunMap)( yidunMapService.getById(yidunMap.getId()));
			String createByOrginal= yidunMapEdit.getCreateBy();
			Date   creteDatetimeOrginal= yidunMapEdit.getCreateDatetime();
			if(yidunMapEdit.getVersion()!=yidunMap.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          yidunMapEdit.setId(yidunMap.getId());
       	          yidunMapEdit.setCode(yidunMap.getCode());
       	          yidunMapEdit.setNameCn(yidunMap.getNameCn());
       	          yidunMapEdit.setNameEn(yidunMap.getNameEn());
       	          yidunMapEdit.setCreateBy(yidunMap.getCreateBy());
       	          yidunMapEdit.setUpdateBy(yidunMap.getUpdateBy());
       	          yidunMapEdit.setCreateDatetime(yidunMap.getCreateDatetime());
       	          yidunMapEdit.setUpdateDatetime(yidunMap.getUpdateDatetime());
       	          yidunMapEdit.setVersion(yidunMap.getVersion());
       	          yidunMapEdit.setPartName(yidunMap.getPartName());
       	          yidunMapEdit.setVcb(yidunMap.getVcb());
       	          yidunMapEdit.setPs3(yidunMap.getPs3());
       	          yidunMapEdit.setNeizhui(yidunMap.getNeizhui());
       	          yidunMapEdit.setVtgeli(yidunMap.getVtgeli());
			
			//yidunMapEdit.setCode(yidunMap.getCode());
			//yidunMapEdit.setNameCn(yidunMap.getNameCn());
			//yidunMapEdit.setNameEn(yidunMap.getNameEn());
			
			yidunMapEdit.increaseVersion();
			yidunMapEdit.setUpdateDatetime(new Date());
			yidunMapEdit.setUpdateBy(user.getUserCode());
			
			yidunMapEdit.setCreateBy(createByOrginal);
			yidunMapEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= yidunMapService.updateYidunMap( yidunMapEdit);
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
