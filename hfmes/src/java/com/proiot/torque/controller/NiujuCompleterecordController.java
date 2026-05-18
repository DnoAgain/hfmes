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
import com.proiot.torque.domain.NiujuCompleterecord;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.torque.service.NiujuCompleterecordService;
import com.proiot.torque.service.impl.NiujuCompleterecordServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.torque.view.NiujuCompleterecordListExcelView;
import com.proiot.torque.view.NiujuCompleterecordListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/torque")
public class NiujuCompleterecordController extends BaseController {
	@Autowired
	private NiujuCompleterecordServiceImpl niujuCompleterecordService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("NiujuCompleterecordController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end NiujuCompleterecordController will destory");
	}

	@RequestMapping(value = "/niujuCompleterecordList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("torque/niujuCompleterecordList");
	    return mv;
		//return "torque/niujuCompleterecordList";
	}

	@RequestMapping(value = "/ajaxSearchNiujuCompleterecordList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchNiujuCompleterecordList(
			HttpServletRequest request) {
		logger.info("NiujuCompleterecord Controller ajaxSearch NiujuCompleterecord List----");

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

		PaginationSupport page = niujuCompleterecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateNiujuCompleterecord.ef")
	@ResponseBody
	public String ajaxUpdateNiujuCompleterecord(HttpServletRequest request) {
		System.out.println("NiujuCompleterecord Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			NiujuCompleterecord niujuCompleterecord = (NiujuCompleterecord) (niujuCompleterecordService
					.getById(id));

			niujuCompleterecord.setCode(code);
			niujuCompleterecord.setNameCn(nameCn);
			niujuCompleterecord.setNameEn(nameEn);
			

			niujuCompleterecord.increaseVersion();
			niujuCompleterecord.setUpdateDatetime(new Date());
			niujuCompleterecordService.updateNiujuCompleterecord(niujuCompleterecord);
			logger.debug("updateniujuCompleterecord nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ niujuCompleterecord.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			NiujuCompleterecord niujuCompleterecord = new NiujuCompleterecord();
			niujuCompleterecord.setCode(code);
			niujuCompleterecord.setNameCn(nameCn);
			niujuCompleterecord.setNameEn(nameEn);
			niujuCompleterecord.setVersion(1);
			niujuCompleterecord.setUpdateDatetime(new Date());
			niujuCompleterecord.setCreateDatetime(new Date());
			niujuCompleterecordService.addNiujuCompleterecord(niujuCompleterecord);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteNiujuCompleterecordes.ef")
	@ResponseBody
	public String ajaxDeleteNiujuCompleterecordes(HttpServletRequest request) {
		System.out
				.println("NiujuCompleterecord controller :ajaxDelete NiujuCompleterecordes.ef ");
		String niujuCompleterecordIdStr = request.getParameter("niujuCompleterecordId");
		String[] niujuCompleterecordIdStrs = StringUtils.split(niujuCompleterecordIdStr, ",");
		for (int i = 0; i < niujuCompleterecordIdStrs.length; i++) {
			System.out
					.println("niujuCompleterecord controller :start delete rows  data niujuCompleterecord:"
							+ niujuCompleterecordIdStrs[i]);
			int niujuCompleterecordId = Integer.valueOf(niujuCompleterecordIdStrs[i])
					.intValue();
			//niujuCompleterecordService.deleteNiujuCompleterecord(niujuCompleterecordId);
			
			
			Result result=niujuCompleterecordService.deleteNiujuCompleterecord(niujuCompleterecordId);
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

	@RequestMapping(value = "/exportNiujuCompleterecordListToExcel.ef")
	public ModelAndView exportNiujuCompleterecordListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportNiujuCompleterecordListToExcel  rowsPerPageStr:"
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

		List retList = niujuCompleterecordService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		NiujuCompleterecordListExcelView view = new NiujuCompleterecordListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("niujuCompleterecordList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportNiujuCompleterecordListToPDF.ef")
	public ModelAndView exportNiujuCompleterecordListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportNiujuCompleterecordListToPDF   rowsPerPageStr:"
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

		List retList = niujuCompleterecordService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :NiujuCompleterecordListItext5PDFView view = new NiujuCompleterecordListItext5PDFView(rectangle.rotate());
		
		NiujuCompleterecordListItext5PDFView view = new NiujuCompleterecordListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("niujuCompleterecordList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportNiujuCompleterecordCurrentListToExcel.ef")
	public ModelAndView exportNiujuCompleterecordCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportniujuCompleterecord current page  rowsPerPageStr:"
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

		PaginationSupport page = niujuCompleterecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("niujuCompleterecordList", page.getItems());
		md.setView(new NiujuCompleterecordListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportNiujuCompleterecordCurrentListToPDF.ef")
	public ModelAndView exportNiujuCompleterecordCurrentListToPDF(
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
				.println(" exportniujuCompleterecordCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = niujuCompleterecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//NiujuCompleterecordListItext5PDFView view = new NiujuCompleterecordListItext5PDFView(rectangle.rotate());
		
		NiujuCompleterecordListItext5PDFView view = new NiujuCompleterecordListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("niujuCompleterecordList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadNiujuCompleterecordList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadNiujuCompleterecordList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadNiujuCompleterecordList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("NiujuCompleterecord Controller ajaxUploadNiujuCompleterecordList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadNiujuCompleterecordListByFile(files[i]);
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
	
	
	public int uploadNiujuCompleterecordListByFile(MultipartFile file) {
		logger.info("uploadniujuCompleterecordListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("NiujuCompleterecordController ajaxUpload NiujuCompleterecord List.ef- is not empty ,file name:"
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
					logger.debug("uploadniujuCompleterecordListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						NiujuCompleterecord niujuCompleterecord = new NiujuCompleterecord();
						niujuCompleterecord.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						niujuCompleterecord.setNameEn(getCellFormatValue(row
								.getCell(1)));
						niujuCompleterecord.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//niujuCompleterecord.setEmail(getCellFormatValue(row.getCell(3)));
						niujuCompleterecord.setUpdateDatetime(new Date());
						niujuCompleterecord.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(niujuCompleterecord.getCode())
								&& ! StringUtils.isBlank(niujuCompleterecord.getNameCn())
								&& ! StringUtils.isBlank(niujuCompleterecord.getNameEn())) {

							System.out.println("niujuCompleterecord:" + niujuCompleterecord.toString());
							niujuCompleterecordService.addNiujuCompleterecord(niujuCompleterecord);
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

	
    
   @RequestMapping(value = "/niujuCompleterecordEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditNiujuCompleterecord(HttpServletRequest request) {
		System.out.println("NiujuCompleterecord controller :niujuCompleterecordEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/torque/niujuCompleterecordEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			NiujuCompleterecord niujuCompleterecord = new NiujuCompleterecord();
			mv.addObject("niujuCompleterecord",niujuCompleterecord);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  NiujuCompleterecord niujuCompleterecord = niujuCompleterecordService.getById(id);
		  mv.addObject("niujuCompleterecord",niujuCompleterecord);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/niujuCompleterecordCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditNiujuCompleterecordCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/torque/niujuCompleterecordEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		NiujuCompleterecord niujuCompleterecord = niujuCompleterecordService.getById(id);
		niujuCompleterecord.setId(0);
		mv.addObject("niujuCompleterecord",niujuCompleterecord);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveNiujuCompleterecordDetail.ef")
    @ResponseBody 
    public String   ajaxSaveNiujuCompleterecordDetail(@Valid   NiujuCompleterecord niujuCompleterecord,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update NiujuCompleterecord  to update :="+niujuCompleterecord.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "niujuCompleterecord."+fieldError.getField()+"."+fieldError.getCode();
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
    	     niujuCompleterecord.setUpdateBy(user.getUserCode());
    	     Result validateResult=niujuCompleterecordService.validateUpdate(niujuCompleterecord);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( niujuCompleterecord.getId()<=0){
             
        	  niujuCompleterecord.setCreateBy(user.getUserCode());
        	  
              Result result=niujuCompleterecordService.addNiujuCompleterecord(niujuCompleterecord);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			NiujuCompleterecord niujuCompleterecordEdit= (NiujuCompleterecord)( niujuCompleterecordService.getById(niujuCompleterecord.getId()));
			String createByOrginal= niujuCompleterecordEdit.getCreateBy();
			Date   creteDatetimeOrginal= niujuCompleterecordEdit.getCreateDatetime();
			if(niujuCompleterecordEdit.getVersion()!=niujuCompleterecord.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          niujuCompleterecordEdit.setId(niujuCompleterecord.getId());
       	          niujuCompleterecordEdit.setCode(niujuCompleterecord.getCode());
       	          niujuCompleterecordEdit.setNameCn(niujuCompleterecord.getNameCn());
       	          niujuCompleterecordEdit.setNameEn(niujuCompleterecord.getNameEn());
       	          niujuCompleterecordEdit.setCreateBy(niujuCompleterecord.getCreateBy());
       	          niujuCompleterecordEdit.setUpdateBy(niujuCompleterecord.getUpdateBy());
       	          niujuCompleterecordEdit.setCreateDatetime(niujuCompleterecord.getCreateDatetime());
       	          niujuCompleterecordEdit.setUpdateDatetime(niujuCompleterecord.getUpdateDatetime());
       	          niujuCompleterecordEdit.setVersion(niujuCompleterecord.getVersion());
       	          niujuCompleterecordEdit.setSn(niujuCompleterecord.getSn());
       	          niujuCompleterecordEdit.setSeqcode(niujuCompleterecord.getSeqcode());
       	          niujuCompleterecordEdit.setNiujutask(niujuCompleterecord.getNiujutask());
       	          niujuCompleterecordEdit.setTaskComplete(niujuCompleterecord.getTaskComplete());
       	          niujuCompleterecordEdit.setTaskUser(niujuCompleterecord.getTaskUser());
			
			//niujuCompleterecordEdit.setCode(niujuCompleterecord.getCode());
			//niujuCompleterecordEdit.setNameCn(niujuCompleterecord.getNameCn());
			//niujuCompleterecordEdit.setNameEn(niujuCompleterecord.getNameEn());
			
			niujuCompleterecordEdit.increaseVersion();
			niujuCompleterecordEdit.setUpdateDatetime(new Date());
			niujuCompleterecordEdit.setUpdateBy(user.getUserCode());
			
			niujuCompleterecordEdit.setCreateBy(createByOrginal);
			niujuCompleterecordEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= niujuCompleterecordService.updateNiujuCompleterecord( niujuCompleterecordEdit);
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
