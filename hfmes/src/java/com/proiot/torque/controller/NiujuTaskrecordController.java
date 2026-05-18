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
import com.proiot.torque.domain.NiujuTaskrecord;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.torque.service.NiujuTaskrecordService;
import com.proiot.torque.service.impl.NiujuTaskrecordServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.torque.view.NiujuTaskrecordListExcelView;
import com.proiot.torque.view.NiujuTaskrecordListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/torque")
public class NiujuTaskrecordController extends BaseController {
	@Autowired
	private NiujuTaskrecordServiceImpl niujuTaskrecordService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("NiujuTaskrecordController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end NiujuTaskrecordController will destory");
	}

	@RequestMapping(value = "/niujuTaskrecordList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("torque/niujuTaskrecordList");
	    return mv;
		//return "torque/niujuTaskrecordList";
	}

	@RequestMapping(value = "/ajaxSearchNiujuTaskrecordList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchNiujuTaskrecordList(
			HttpServletRequest request) {
		logger.info("NiujuTaskrecord Controller ajaxSearch NiujuTaskrecord List----");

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

		PaginationSupport page = niujuTaskrecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateNiujuTaskrecord.ef")
	@ResponseBody
	public String ajaxUpdateNiujuTaskrecord(HttpServletRequest request) {
		System.out.println("NiujuTaskrecord Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			NiujuTaskrecord niujuTaskrecord = (NiujuTaskrecord) (niujuTaskrecordService
					.getById(id));

			niujuTaskrecord.setCode(code);
			niujuTaskrecord.setNameCn(nameCn);
			niujuTaskrecord.setNameEn(nameEn);
			

			niujuTaskrecord.increaseVersion();
			niujuTaskrecord.setUpdateDatetime(new Date());
			niujuTaskrecordService.updateNiujuTaskrecord(niujuTaskrecord);
			logger.debug("updateniujuTaskrecord nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ niujuTaskrecord.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			NiujuTaskrecord niujuTaskrecord = new NiujuTaskrecord();
			niujuTaskrecord.setCode(code);
			niujuTaskrecord.setNameCn(nameCn);
			niujuTaskrecord.setNameEn(nameEn);
			niujuTaskrecord.setVersion(1);
			niujuTaskrecord.setUpdateDatetime(new Date());
			niujuTaskrecord.setCreateDatetime(new Date());
			niujuTaskrecordService.addNiujuTaskrecord(niujuTaskrecord);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteNiujuTaskrecordes.ef")
	@ResponseBody
	public String ajaxDeleteNiujuTaskrecordes(HttpServletRequest request) {
		System.out
				.println("NiujuTaskrecord controller :ajaxDelete NiujuTaskrecordes.ef ");
		String niujuTaskrecordIdStr = request.getParameter("niujuTaskrecordId");
		String[] niujuTaskrecordIdStrs = StringUtils.split(niujuTaskrecordIdStr, ",");
		for (int i = 0; i < niujuTaskrecordIdStrs.length; i++) {
			System.out
					.println("niujuTaskrecord controller :start delete rows  data niujuTaskrecord:"
							+ niujuTaskrecordIdStrs[i]);
			int niujuTaskrecordId = Integer.valueOf(niujuTaskrecordIdStrs[i])
					.intValue();
			//niujuTaskrecordService.deleteNiujuTaskrecord(niujuTaskrecordId);
			
			
			Result result=niujuTaskrecordService.deleteNiujuTaskrecord(niujuTaskrecordId);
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

	@RequestMapping(value = "/exportNiujuTaskrecordListToExcel.ef")
	public ModelAndView exportNiujuTaskrecordListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportNiujuTaskrecordListToExcel  rowsPerPageStr:"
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

		List retList = niujuTaskrecordService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		NiujuTaskrecordListExcelView view = new NiujuTaskrecordListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("niujuTaskrecordList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportNiujuTaskrecordListToPDF.ef")
	public ModelAndView exportNiujuTaskrecordListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportNiujuTaskrecordListToPDF   rowsPerPageStr:"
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

		List retList = niujuTaskrecordService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :NiujuTaskrecordListItext5PDFView view = new NiujuTaskrecordListItext5PDFView(rectangle.rotate());
		
		NiujuTaskrecordListItext5PDFView view = new NiujuTaskrecordListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("niujuTaskrecordList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportNiujuTaskrecordCurrentListToExcel.ef")
	public ModelAndView exportNiujuTaskrecordCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportniujuTaskrecord current page  rowsPerPageStr:"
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

		PaginationSupport page = niujuTaskrecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("niujuTaskrecordList", page.getItems());
		md.setView(new NiujuTaskrecordListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportNiujuTaskrecordCurrentListToPDF.ef")
	public ModelAndView exportNiujuTaskrecordCurrentListToPDF(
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
				.println(" exportniujuTaskrecordCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = niujuTaskrecordService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//NiujuTaskrecordListItext5PDFView view = new NiujuTaskrecordListItext5PDFView(rectangle.rotate());
		
		NiujuTaskrecordListItext5PDFView view = new NiujuTaskrecordListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("niujuTaskrecordList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadNiujuTaskrecordList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadNiujuTaskrecordList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadNiujuTaskrecordList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("NiujuTaskrecord Controller ajaxUploadNiujuTaskrecordList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadNiujuTaskrecordListByFile(files[i]);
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
	
	
	public int uploadNiujuTaskrecordListByFile(MultipartFile file) {
		logger.info("uploadniujuTaskrecordListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("NiujuTaskrecordController ajaxUpload NiujuTaskrecord List.ef- is not empty ,file name:"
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
					logger.debug("uploadniujuTaskrecordListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						NiujuTaskrecord niujuTaskrecord = new NiujuTaskrecord();
						niujuTaskrecord.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						niujuTaskrecord.setNameEn(getCellFormatValue(row
								.getCell(1)));
						niujuTaskrecord.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//niujuTaskrecord.setEmail(getCellFormatValue(row.getCell(3)));
						niujuTaskrecord.setUpdateDatetime(new Date());
						niujuTaskrecord.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(niujuTaskrecord.getCode())
								&& ! StringUtils.isBlank(niujuTaskrecord.getNameCn())
								&& ! StringUtils.isBlank(niujuTaskrecord.getNameEn())) {

							System.out.println("niujuTaskrecord:" + niujuTaskrecord.toString());
							niujuTaskrecordService.addNiujuTaskrecord(niujuTaskrecord);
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

	
    
   @RequestMapping(value = "/niujuTaskrecordEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditNiujuTaskrecord(HttpServletRequest request) {
		System.out.println("NiujuTaskrecord controller :niujuTaskrecordEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/torque/niujuTaskrecordEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			NiujuTaskrecord niujuTaskrecord = new NiujuTaskrecord();
			mv.addObject("niujuTaskrecord",niujuTaskrecord);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  NiujuTaskrecord niujuTaskrecord = niujuTaskrecordService.getById(id);
		  mv.addObject("niujuTaskrecord",niujuTaskrecord);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/niujuTaskrecordCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditNiujuTaskrecordCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/torque/niujuTaskrecordEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		NiujuTaskrecord niujuTaskrecord = niujuTaskrecordService.getById(id);
		niujuTaskrecord.setId(0);
		mv.addObject("niujuTaskrecord",niujuTaskrecord);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveNiujuTaskrecordDetail.ef")
    @ResponseBody 
    public String   ajaxSaveNiujuTaskrecordDetail(@Valid   NiujuTaskrecord niujuTaskrecord,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update NiujuTaskrecord  to update :="+niujuTaskrecord.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "niujuTaskrecord."+fieldError.getField()+"."+fieldError.getCode();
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
    	     niujuTaskrecord.setUpdateBy(user.getUserCode());
    	     Result validateResult=niujuTaskrecordService.validateUpdate(niujuTaskrecord);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( niujuTaskrecord.getId()<=0){
             
        	  niujuTaskrecord.setCreateBy(user.getUserCode());
        	  
              Result result=niujuTaskrecordService.addNiujuTaskrecord(niujuTaskrecord);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			NiujuTaskrecord niujuTaskrecordEdit= (NiujuTaskrecord)( niujuTaskrecordService.getById(niujuTaskrecord.getId()));
			String createByOrginal= niujuTaskrecordEdit.getCreateBy();
			Date   creteDatetimeOrginal= niujuTaskrecordEdit.getCreateDatetime();
			if(niujuTaskrecordEdit.getVersion()!=niujuTaskrecord.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          niujuTaskrecordEdit.setId(niujuTaskrecord.getId());
       	          niujuTaskrecordEdit.setCode(niujuTaskrecord.getCode());
       	          niujuTaskrecordEdit.setNameCn(niujuTaskrecord.getNameCn());
       	          niujuTaskrecordEdit.setNameEn(niujuTaskrecord.getNameEn());
       	          niujuTaskrecordEdit.setCreateBy(niujuTaskrecord.getCreateBy());
       	          niujuTaskrecordEdit.setUpdateBy(niujuTaskrecord.getUpdateBy());
       	          niujuTaskrecordEdit.setCreateDatetime(niujuTaskrecord.getCreateDatetime());
       	          niujuTaskrecordEdit.setUpdateDatetime(niujuTaskrecord.getUpdateDatetime());
       	          niujuTaskrecordEdit.setVersion(niujuTaskrecord.getVersion());
       	          niujuTaskrecordEdit.setWbs(niujuTaskrecord.getWbs());
       	          niujuTaskrecordEdit.setSeqcode(niujuTaskrecord.getSeqcode());
       	          niujuTaskrecordEdit.setNiujutask(niujuTaskrecord.getNiujutask());
       	          niujuTaskrecordEdit.setGuncode(niujuTaskrecord.getGuncode());
			
			//niujuTaskrecordEdit.setCode(niujuTaskrecord.getCode());
			//niujuTaskrecordEdit.setNameCn(niujuTaskrecord.getNameCn());
			//niujuTaskrecordEdit.setNameEn(niujuTaskrecord.getNameEn());
			
			niujuTaskrecordEdit.increaseVersion();
			niujuTaskrecordEdit.setUpdateDatetime(new Date());
			niujuTaskrecordEdit.setUpdateBy(user.getUserCode());
			
			niujuTaskrecordEdit.setCreateBy(createByOrginal);
			niujuTaskrecordEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= niujuTaskrecordService.updateNiujuTaskrecord( niujuTaskrecordEdit);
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
