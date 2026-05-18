package com.proiot.torque.controller;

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
import org.apache.poi.ss.usermodel.Cell;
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
import com.itextpdf.text.pdf.PdfStructTreeController.returnType;
import com.proiot.torque.domain.Torquremessage;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.torque.service.TorquremessageService;
import com.proiot.torque.service.impl.TorqureConnectServiceImpl;
import com.proiot.torque.service.impl.TorquremessageServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.torque.view.TorquremessageListExcelView;
import com.proiot.torque.view.TorquremessageListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/torque")
public class TorquremessageController extends BaseController {
	@Autowired
	private TorquremessageServiceImpl torquremessageService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	@Autowired
	private TorqureConnectServiceImpl torqureConnectService;

	@PostConstruct
	public void register() {
		logger.debug("TorquremessageController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end TorquremessageController will destory");
	}

	@RequestMapping(value = "/torquremessageList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("torque/torquremessageList");
	    return mv;
		//return "torque/torquremessageList";
	}
	
	@RequestMapping(value = "/testTorque.ef")
	@ResponseBody 
	public ModelAndView testTorque() {
	    ModelAndView mv = new ModelAndView("torque/torqureTest");
	    return mv;
		//return "torque/torquremessageList";
	}
	
	
	
	@RequestMapping(value = "/connectToPFTest.ef")
	@ResponseBody
	public String connectToPFTest(
			HttpServletRequest request) {
		logger.info("Torquremessage Controller connectToPFTest----");

		String  iPString = request.getParameter("IP");
		String  port = request.getParameter("port");
		System.out.println("to pf ip is" + iPString + ",port is" + port);
		String fromPFData = torqureConnectService.connectToPF(iPString,Integer.parseInt(port));
		Torquremessage torqureLog = new Torquremessage();
		
        String[] parts = fromPFData.split(";");
        String formattedData = "";
        String hexData = "";
        String errorMessage = "";
        for (String part : parts) {
            if (part.startsWith("Formatted Data:")) {
                formattedData = part.substring("Formatted Data:".length()).trim();
            } else if (part.startsWith("Hexadecimal Data:")) {
                hexData = part.substring("Hexadecimal Data:".length()).trim();
            }else {
				errorMessage = part.trim();
			}
        }
        
        torqureLog.setCreateBy("TOPF");
        torqureLog.setCreateDatetime(new Date());
        torqureLog.setVersion(0);
        torqureLog.setAsciimessage(formattedData);
        torqureLog.setHexmessage(hexData);
        if (!errorMessage.isEmpty()) {
            torqureLog.setAsciimessage(errorMessage);
        }
        torquremessageService.addTorquremessage(torqureLog);
        
		Result result = new Result(Result.Success);
		result.setMessage(fromPFData);
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	@RequestMapping(value = "/sendMessageToPFTest.ef")
	@ResponseBody
	public String sendMessageToPFTest(
			HttpServletRequest request) {
		logger.info("Torquremessage Controller sendMessageToPFTest----");
		String  iPString = request.getParameter("IP");
		String  port = request.getParameter("port");
		String MIXString = request.getParameter("MIX");
		System.out.println("to pf MIX is" + MIXString);
		String versionString = request.getParameter("version");
		System.out.println("to pf version is" + versionString);
		String fromPFData = torqureConnectService.sendMessageToTorqure(MIXString, versionString,iPString,Integer.parseInt(port));
		Torquremessage torqureLog = new Torquremessage();
		
        String[] parts = fromPFData.split(";");
        String formattedData = "";
        String hexData = "";
        String errorMessage = "";
        for (String part : parts) {
            if (part.startsWith("Formatted Data:")) {
                formattedData = part.substring("Formatted Data:".length()).trim();
            } else if (part.startsWith("Hexadecimal Data:")) {
                hexData = part.substring("Hexadecimal Data:".length()).trim();
            }else {
				errorMessage = part.trim();
			}
        }
        
        torqureLog.setCreateBy("TOPF");
        torqureLog.setCreateDatetime(new Date());
        torqureLog.setVersion(0);
        torqureLog.setAsciimessage(formattedData);
        torqureLog.setHexmessage(hexData);
        if (!errorMessage.isEmpty()) {
            torqureLog.setAsciimessage(errorMessage);
        }
        torquremessageService.addTorquremessage(torqureLog);
		Result result = new Result(Result.Success);
		result.setMessage(fromPFData);
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	@RequestMapping(value = "/disconnectToPFTest.ef")
	@ResponseBody
	public String disconnectToPFTest(
			HttpServletRequest request) {
		logger.info("Torquremessage Controller disconnectToPFTest----");
		String  iPString = request.getParameter("IP");
		String  port = request.getParameter("port");
		
		String fromPFData = torqureConnectService.disconnectAndReleaseLock(iPString,Integer.parseInt(port));
		Result result = new Result(Result.Success);
		result.setMessage(fromPFData);
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	

	@RequestMapping(value = "/ajaxSearchTorquremessageList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchTorquremessageList(
			HttpServletRequest request) {
		logger.info("Torquremessage Controller ajaxSearch Torquremessage List----");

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

		PaginationSupport page = torquremessageService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateTorquremessage.ef")
	@ResponseBody
	public String ajaxUpdateTorquremessage(HttpServletRequest request) {
		System.out.println("Torquremessage Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Torquremessage torquremessage = (Torquremessage) (torquremessageService
					.getById(id));

			torquremessage.setCode(code);
			torquremessage.setNameCn(nameCn);
			torquremessage.setNameEn(nameEn);
			

			torquremessage.increaseVersion();
			torquremessage.setUpdateDatetime(new Date());
			torquremessageService.updateTorquremessage(torquremessage);
			logger.debug("updatetorquremessage nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ torquremessage.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Torquremessage torquremessage = new Torquremessage();
			torquremessage.setCode(code);
			torquremessage.setNameCn(nameCn);
			torquremessage.setNameEn(nameEn);
			torquremessage.setVersion(1);
			torquremessage.setUpdateDatetime(new Date());
			torquremessage.setCreateDatetime(new Date());
			torquremessageService.addTorquremessage(torquremessage);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteTorquremessagees.ef")
	@ResponseBody
	public String ajaxDeleteTorquremessagees(HttpServletRequest request) {
		System.out
				.println("Torquremessage controller :ajaxDelete Torquremessagees.ef ");
		String torquremessageIdStr = request.getParameter("torquremessageId");
		String[] torquremessageIdStrs = StringUtils.split(torquremessageIdStr, ",");
		for (int i = 0; i < torquremessageIdStrs.length; i++) {
			System.out
					.println("torquremessage controller :start delete rows  data torquremessage:"
							+ torquremessageIdStrs[i]);
			int torquremessageId = Integer.valueOf(torquremessageIdStrs[i])
					.intValue();
			//torquremessageService.deleteTorquremessage(torquremessageId);
			
			
			Result result=torquremessageService.deleteTorquremessage(torquremessageId);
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

	@RequestMapping(value = "/exportTorquremessageListToExcel.ef")
	public ModelAndView exportTorquremessageListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportTorquremessageListToExcel  rowsPerPageStr:"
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

		List retList = torquremessageService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		TorquremessageListExcelView view = new TorquremessageListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("torquremessageList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportTorquremessageListToPDF.ef")
	public ModelAndView exportTorquremessageListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportTorquremessageListToPDF   rowsPerPageStr:"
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

		List retList = torquremessageService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :TorquremessageListItext5PDFView view = new TorquremessageListItext5PDFView(rectangle.rotate());
		
		TorquremessageListItext5PDFView view = new TorquremessageListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("torquremessageList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportTorquremessageCurrentListToExcel.ef")
	public ModelAndView exportTorquremessageCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exporttorquremessage current page  rowsPerPageStr:"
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

		PaginationSupport page = torquremessageService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("torquremessageList", page.getItems());
		md.setView(new TorquremessageListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportTorquremessageCurrentListToPDF.ef")
	public ModelAndView exportTorquremessageCurrentListToPDF(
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
				.println(" exporttorquremessageCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = torquremessageService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//TorquremessageListItext5PDFView view = new TorquremessageListItext5PDFView(rectangle.rotate());
		
		TorquremessageListItext5PDFView view = new TorquremessageListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("torquremessageList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadTorquremessageList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadTorquremessageList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadTorquremessageList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Torquremessage Controller ajaxUploadTorquremessageList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadTorquremessageListByFile(files[i]);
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
	
	
	public int uploadTorquremessageListByFile(MultipartFile file) {
		logger.info("uploadtorquremessageListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("TorquremessageController ajaxUpload Torquremessage List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				//POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				//HSSFWorkbook wb = new HSSFWorkbook(fs);
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
			  
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadtorquremessageListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Torquremessage torquremessage = new Torquremessage();
						torquremessage.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						torquremessage.setNameEn(getCellFormatValue(row
								.getCell(1)));
						torquremessage.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//torquremessage.setEmail(getCellFormatValue(row.getCell(3)));
						torquremessage.setUpdateDatetime(new Date());
						torquremessage.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(torquremessage.getCode())
								&& ! StringUtils.isBlank(torquremessage.getNameCn())
								&& ! StringUtils.isBlank(torquremessage.getNameEn())) {

							System.out.println("torquremessage:" + torquremessage.toString());
							torquremessageService.addTorquremessage(torquremessage);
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

	
    
   @RequestMapping(value = "/torquremessageEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditTorquremessage(HttpServletRequest request) {
		System.out.println("Torquremessage controller :torquremessageEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/torque/torquremessageEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Torquremessage torquremessage = new Torquremessage();
			mv.addObject("torquremessage",torquremessage);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Torquremessage torquremessage = torquremessageService.getById(id);
		  mv.addObject("torquremessage",torquremessage);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/torquremessageCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditTorquremessageCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/torque/torquremessageEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		Torquremessage torquremessage = torquremessageService.getById(id);
		torquremessage.setId(0);
		mv.addObject("torquremessage",torquremessage);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveTorquremessageDetail.ef")
    @ResponseBody 
    public String   ajaxSaveTorquremessageDetail(@Valid   Torquremessage torquremessage,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Torquremessage  to update :="+torquremessage.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "torquremessage."+fieldError.getField()+"."+fieldError.getCode();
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
    	     torquremessage.setUpdateBy(user.getUserCode());
    	     Result validateResult=torquremessageService.validateUpdate(torquremessage);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( torquremessage.getId()<=0){
             
        	  torquremessage.setCreateBy(user.getUserCode());
        	  
              Result result=torquremessageService.addTorquremessage(torquremessage);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Torquremessage torquremessageEdit= (Torquremessage)( torquremessageService.getById(torquremessage.getId()));
			String createByOrginal= torquremessageEdit.getCreateBy();
			Date   creteDatetimeOrginal= torquremessageEdit.getCreateDatetime();
			if(torquremessageEdit.getVersion()!=torquremessage.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          torquremessageEdit.setId(torquremessage.getId());
       	          torquremessageEdit.setCode(torquremessage.getCode());
       	          torquremessageEdit.setNameCn(torquremessage.getNameCn());
       	          torquremessageEdit.setNameEn(torquremessage.getNameEn());
       	          torquremessageEdit.setCreateBy(torquremessage.getCreateBy());
       	          torquremessageEdit.setUpdateBy(torquremessage.getUpdateBy());
       	          torquremessageEdit.setCreateDatetime(torquremessage.getCreateDatetime());
       	          torquremessageEdit.setUpdateDatetime(torquremessage.getUpdateDatetime());
       	          torquremessageEdit.setVersion(torquremessage.getVersion());
       	          torquremessageEdit.setDevice(torquremessage.getDevice());
       	          torquremessageEdit.setMid(torquremessage.getMid());
       	          torquremessageEdit.setHexmessage(torquremessage.getHexmessage());
       	          torquremessageEdit.setAsciimessage(torquremessage.getAsciimessage());
       	          torquremessageEdit.setWkIp(torquremessage.getWkIp());
       	          torquremessageEdit.setStaffCode(torquremessage.getStaffCode());
			
			//torquremessageEdit.setCode(torquremessage.getCode());
			//torquremessageEdit.setNameCn(torquremessage.getNameCn());
			//torquremessageEdit.setNameEn(torquremessage.getNameEn());
			
			torquremessageEdit.increaseVersion();
			torquremessageEdit.setUpdateDatetime(new Date());
			torquremessageEdit.setUpdateBy(user.getUserCode());
			
			torquremessageEdit.setCreateBy(createByOrginal);
			torquremessageEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= torquremessageService.updateTorquremessage( torquremessageEdit);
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
