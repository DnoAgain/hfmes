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
import com.proiot.rgv.domain.Movetask;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.rgv.service.MovetaskService;
import com.proiot.rgv.service.impl.MovetaskServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.rgv.view.MovetaskListExcelView;
import com.proiot.rgv.view.MovetaskListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/rgv")
public class MovetaskController extends BaseController {
	@Autowired
	private MovetaskServiceImpl movetaskService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("MovetaskController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end MovetaskController will destory");
	}

	@RequestMapping(value = "/movetaskList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("rgv/movetaskList");
	    return mv;
		//return "rgv/movetaskList";
	}

	@RequestMapping(value = "/ajaxSearchMovetaskList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchMovetaskList(
			HttpServletRequest request) {
		logger.info("Movetask Controller ajaxSearch Movetask List----");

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

		PaginationSupport page = movetaskService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	
	@RequestMapping(value = "/ajaxSearchMovetaskList2.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchMovetaskList2(
			HttpServletRequest request) {
		logger.info("Movetask Controller ajaxSearchMovetaskList2.ef----");

		String fromCell = request.getParameter("fromCell");
		String toCell = request.getParameter("toCell");
		String sn = request.getParameter("sn");
		String status = request.getParameter("status");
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

		PaginationSupport page = movetaskService.searchMoveTaskToPage(
				fromCell, toCell, sn,status,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateMovetask.ef")
	@ResponseBody
	public String ajaxUpdateMovetask(HttpServletRequest request) {
		System.out.println("Movetask Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Movetask movetask = (Movetask) (movetaskService
					.getById(id));

			movetask.setCode(code);
			movetask.setNameCn(nameCn);
			movetask.setNameEn(nameEn);
			

			movetask.increaseVersion();
			movetask.setUpdateDatetime(new Date());
			movetaskService.updateMovetask(movetask);
			logger.debug("updatemovetask nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ movetask.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Movetask movetask = new Movetask();
			movetask.setCode(code);
			movetask.setNameCn(nameCn);
			movetask.setNameEn(nameEn);
			movetask.setVersion(1);
			movetask.setUpdateDatetime(new Date());
			movetask.setCreateDatetime(new Date());
			movetaskService.addMovetask(movetask);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteMovetaskes.ef")
	@ResponseBody
	public String ajaxDeleteMovetaskes(HttpServletRequest request) {
		System.out
				.println("Movetask controller :ajaxDelete Movetaskes.ef ");
		String movetaskIdStr = request.getParameter("movetaskId");
		String[] movetaskIdStrs = StringUtils.split(movetaskIdStr, ",");
		for (int i = 0; i < movetaskIdStrs.length; i++) {
			System.out
					.println("movetask controller :start delete rows  data movetask:"
							+ movetaskIdStrs[i]);
			int movetaskId = Integer.valueOf(movetaskIdStrs[i])
					.intValue();
			//movetaskService.deleteMovetask(movetaskId);
			
			
			Result result=movetaskService.deleteMovetask(movetaskId);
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

	@RequestMapping(value = "/exportMovetaskListToExcel.ef")
	public ModelAndView exportMovetaskListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMovetaskListToExcel  rowsPerPageStr:"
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

		List retList = movetaskService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		MovetaskListExcelView view = new MovetaskListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("movetaskList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMovetaskListToPDF.ef")
	public ModelAndView exportMovetaskListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportMovetaskListToPDF   rowsPerPageStr:"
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

		List retList = movetaskService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :MovetaskListItext5PDFView view = new MovetaskListItext5PDFView(rectangle.rotate());
		
		MovetaskListItext5PDFView view = new MovetaskListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("movetaskList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportMovetaskCurrentListToExcel.ef")
	public ModelAndView exportMovetaskCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportmovetask current page  rowsPerPageStr:"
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

		PaginationSupport page = movetaskService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("movetaskList", page.getItems());
		md.setView(new MovetaskListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportMovetaskCurrentListToPDF.ef")
	public ModelAndView exportMovetaskCurrentListToPDF(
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
				.println(" exportmovetaskCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = movetaskService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//MovetaskListItext5PDFView view = new MovetaskListItext5PDFView(rectangle.rotate());
		
		MovetaskListItext5PDFView view = new MovetaskListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("movetaskList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadMovetaskList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadMovetaskList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadMovetaskList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Movetask Controller ajaxUploadMovetaskList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadMovetaskListByFile(files[i]);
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
	
	
	public int uploadMovetaskListByFile(MultipartFile file) {
		logger.info("uploadmovetaskListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("MovetaskController ajaxUpload Movetask List.ef- is not empty ,file name:"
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
					logger.debug("uploadmovetaskListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Movetask movetask = new Movetask();
						movetask.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						movetask.setNameEn(getCellFormatValue(row
								.getCell(1)));
						movetask.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//movetask.setEmail(getCellFormatValue(row.getCell(3)));
						movetask.setUpdateDatetime(new Date());
						movetask.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(movetask.getCode())
								&& ! StringUtils.isBlank(movetask.getNameCn())
								&& ! StringUtils.isBlank(movetask.getNameEn())) {

							System.out.println("movetask:" + movetask.toString());
							movetaskService.addMovetask(movetask);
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

	
    
   @RequestMapping(value = "/movetaskEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditMovetask(HttpServletRequest request) {
		System.out.println("Movetask controller :movetaskEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/rgv/movetaskEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Movetask movetask = new Movetask();
			mv.addObject("movetask",movetask);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Movetask movetask = movetaskService.getById(id);
		  mv.addObject("movetask",movetask);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/movetaskCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditMovetaskCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/rgv/movetaskEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		Movetask movetask = movetaskService.getById(id);
		movetask.setId(0);
		mv.addObject("movetask",movetask);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveMovetaskDetail.ef")
    @ResponseBody 
    public String   ajaxSaveMovetaskDetail(Movetask movetask,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Movetask  to update :="+movetask.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "movetask."+fieldError.getField()+"."+fieldError.getCode();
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
    	     movetask.setUpdateBy(user.getUserCode());
    	     Result validateResult=movetaskService.validateUpdate(movetask);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( movetask.getId()<=0){
             
        	  movetask.setCreateBy(user.getUserCode());
        	  
              Result result=movetaskService.addMovetask(movetask);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Movetask movetaskEdit= (Movetask)( movetaskService.getById(movetask.getId()));
			String createByOrginal= movetaskEdit.getCreateBy();
			Date   creteDatetimeOrginal= movetaskEdit.getCreateDatetime();
			if(movetaskEdit.getVersion()!=movetask.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          movetaskEdit.setId(movetask.getId());
       	          movetaskEdit.setFromCell(movetask.getFromCell());
       	          movetaskEdit.setToCell(movetask.getToCell());
       	          movetaskEdit.setStatus(movetask.getStatus());
       	          movetaskEdit.setCode(movetask.getCode());
       	          movetaskEdit.setAgvNum(movetask.getAgvNum());
       	          movetaskEdit.setPriority(movetask.getPriority());
       	          movetaskEdit.setCreateBy(movetask.getCreateBy());
       	          movetaskEdit.setUpdateBy(movetask.getUpdateBy());
       	          movetaskEdit.setCreateDatetime(movetask.getCreateDatetime());
       	          movetaskEdit.setUpdateDatetime(movetask.getUpdateDatetime());
       	          movetaskEdit.setVersion(movetask.getVersion());
			
			//movetaskEdit.setCode(movetask.getCode());
			//movetaskEdit.setNameCn(movetask.getNameCn());
			//movetaskEdit.setNameEn(movetask.getNameEn());
			
			movetaskEdit.increaseVersion();
			movetaskEdit.setUpdateDatetime(new Date());
			movetaskEdit.setUpdateBy(user.getUserCode());
			
			movetaskEdit.setCreateBy(createByOrginal);
			movetaskEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= movetaskService.updateMovetask( movetaskEdit);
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
