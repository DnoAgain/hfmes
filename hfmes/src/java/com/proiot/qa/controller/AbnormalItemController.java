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
import com.proiot.qa.domain.AbnormalItem;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qa.service.AbnormalItemService;
import com.proiot.qa.service.impl.AbnormalItemServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qa.view.AbnormalItemListExcelView;
import com.proiot.qa.view.AbnormalItemListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qa")
public class AbnormalItemController extends BaseController {
	@Autowired
	private AbnormalItemServiceImpl abnormalItemService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("AbnormalItemController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end AbnormalItemController will destory");
	}

	@RequestMapping(value = "/abnormalItemList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qa/abnormalItemList");
	    return mv;
		//return "qa/abnormalItemList";
	}

	@RequestMapping(value = "/ajaxSearchAbnormalItemList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchAbnormalItemList(
			HttpServletRequest request) {
		logger.info("AbnormalItem Controller ajaxSearch AbnormalItem List----");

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

		PaginationSupport page = abnormalItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	@RequestMapping(value = "/ajaxSearchAbnormalItemList2.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchAbnormalItemList2(
			HttpServletRequest request) {
		logger.info("AbnormalItem Controller ajaxSearch AbnormalItem List----");

		String category = request.getParameter("categroy");
		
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

		PaginationSupport page = abnormalItemService.findLikeCombindToPage(
				code, category,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateAbnormalItem.ef")
	@ResponseBody
	public String ajaxUpdateAbnormalItem(HttpServletRequest request) {
		System.out.println("AbnormalItem Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			AbnormalItem abnormalItem = (AbnormalItem) (abnormalItemService
					.getById(id));

			abnormalItem.setCode(code);
			abnormalItem.setNameCn(nameCn);
			abnormalItem.setNameEn(nameEn);
			

			abnormalItem.increaseVersion();
			abnormalItem.setUpdateDatetime(new Date());
			abnormalItemService.updateAbnormalItem(abnormalItem);
			logger.debug("updateabnormalItem nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ abnormalItem.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			AbnormalItem abnormalItem = new AbnormalItem();
			abnormalItem.setCode(code);
			abnormalItem.setNameCn(nameCn);
			abnormalItem.setNameEn(nameEn);
			abnormalItem.setVersion(1);
			abnormalItem.setUpdateDatetime(new Date());
			abnormalItem.setCreateDatetime(new Date());
			abnormalItemService.addAbnormalItem(abnormalItem);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteAbnormalItemes.ef")
	@ResponseBody
	public String ajaxDeleteAbnormalItemes(HttpServletRequest request) {
		System.out
				.println("AbnormalItem controller :ajaxDelete AbnormalItemes.ef ");
		String abnormalItemIdStr = request.getParameter("abnormalItemId");
		String[] abnormalItemIdStrs = StringUtils.split(abnormalItemIdStr, ",");
		for (int i = 0; i < abnormalItemIdStrs.length; i++) {
			System.out
					.println("abnormalItem controller :start delete rows  data abnormalItem:"
							+ abnormalItemIdStrs[i]);
			int abnormalItemId = Integer.valueOf(abnormalItemIdStrs[i])
					.intValue();
			//abnormalItemService.deleteAbnormalItem(abnormalItemId);
			
			
			Result result=abnormalItemService.deleteAbnormalItem(abnormalItemId);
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

	@RequestMapping(value = "/exportAbnormalItemListToExcel.ef")
	public ModelAndView exportAbnormalItemListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportAbnormalItemListToExcel  rowsPerPageStr:"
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

		List retList = abnormalItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		AbnormalItemListExcelView view = new AbnormalItemListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("abnormalItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportAbnormalItemListToPDF.ef")
	public ModelAndView exportAbnormalItemListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportAbnormalItemListToPDF   rowsPerPageStr:"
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

		List retList = abnormalItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :AbnormalItemListItext5PDFView view = new AbnormalItemListItext5PDFView(rectangle.rotate());
		
		AbnormalItemListItext5PDFView view = new AbnormalItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("abnormalItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportAbnormalItemCurrentListToExcel.ef")
	public ModelAndView exportAbnormalItemCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportabnormalItem current page  rowsPerPageStr:"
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

		PaginationSupport page = abnormalItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("abnormalItemList", page.getItems());
		md.setView(new AbnormalItemListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportAbnormalItemCurrentListToPDF.ef")
	public ModelAndView exportAbnormalItemCurrentListToPDF(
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
				.println(" exportabnormalItemCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = abnormalItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//AbnormalItemListItext5PDFView view = new AbnormalItemListItext5PDFView(rectangle.rotate());
		
		AbnormalItemListItext5PDFView view = new AbnormalItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("abnormalItemList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadAbnormalItemList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadAbnormalItemList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadAbnormalItemList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("AbnormalItem Controller ajaxUploadAbnormalItemList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadAbnormalItemListByFile(files[i]);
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
	
	
	public int uploadAbnormalItemListByFile(MultipartFile file) {
		logger.info("uploadabnormalItemListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("AbnormalItemController ajaxUpload AbnormalItem List.ef- is not empty ,file name:"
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
					logger.debug("uploadabnormalItemListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						AbnormalItem abnormalItem = new AbnormalItem();
						abnormalItem.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						abnormalItem.setNameEn(getCellFormatValue(row
								.getCell(1)));
						abnormalItem.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//abnormalItem.setEmail(getCellFormatValue(row.getCell(3)));
						abnormalItem.setUpdateDatetime(new Date());
						abnormalItem.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(abnormalItem.getCode())
								&& ! StringUtils.isBlank(abnormalItem.getNameCn())
								&& ! StringUtils.isBlank(abnormalItem.getNameEn())) {

							System.out.println("abnormalItem:" + abnormalItem.toString());
							abnormalItemService.addAbnormalItem(abnormalItem);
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

	
    
   @RequestMapping(value = "/abnormalItemEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditAbnormalItem(HttpServletRequest request) {
		System.out.println("AbnormalItem controller :abnormalItemEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qa/abnormalItemEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			AbnormalItem abnormalItem = new AbnormalItem();
			mv.addObject("abnormalItem",abnormalItem);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  AbnormalItem abnormalItem = abnormalItemService.getById(id);
		  mv.addObject("abnormalItem",abnormalItem);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/abnormalItemCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditAbnormalItemCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qa/abnormalItemEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		AbnormalItem abnormalItem = abnormalItemService.getById(id);
		abnormalItem.setId(0);
		mv.addObject("abnormalItem",abnormalItem);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveAbnormalItemDetail.ef")
    @ResponseBody 
    public String   ajaxSaveAbnormalItemDetail(@Valid   AbnormalItem abnormalItem,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update AbnormalItem  to update :="+abnormalItem.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "abnormalItem."+fieldError.getField()+"."+fieldError.getCode();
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
    	     abnormalItem.setUpdateBy(user.getUserCode());
    	     Result validateResult=abnormalItemService.validateUpdate(abnormalItem);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( abnormalItem.getId()<=0){
             
        	  abnormalItem.setCreateBy(user.getUserCode());
        	  
              Result result=abnormalItemService.addAbnormalItem(abnormalItem);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			AbnormalItem abnormalItemEdit= (AbnormalItem)( abnormalItemService.getById(abnormalItem.getId()));
			String createByOrginal= abnormalItemEdit.getCreateBy();
			Date   creteDatetimeOrginal= abnormalItemEdit.getCreateDatetime();
			if(abnormalItemEdit.getVersion()!=abnormalItem.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          abnormalItemEdit.setId(abnormalItem.getId());
       	          abnormalItemEdit.setCode(abnormalItem.getCode());
       	          abnormalItemEdit.setNameCn(abnormalItem.getNameCn());
       	          abnormalItemEdit.setNameEn(abnormalItem.getNameEn());
       	          abnormalItemEdit.setCategory(abnormalItem.getCategory());
       	          abnormalItemEdit.setDisplayIndex(abnormalItem.getDisplayIndex());
       	          abnormalItemEdit.setCreateBy(abnormalItem.getCreateBy());
       	          abnormalItemEdit.setUpdateBy(abnormalItem.getUpdateBy());
       	          abnormalItemEdit.setCreateDatetime(abnormalItem.getCreateDatetime());
       	          abnormalItemEdit.setUpdateDatetime(abnormalItem.getUpdateDatetime());
       	          abnormalItemEdit.setVersion(abnormalItem.getVersion());
			
			//abnormalItemEdit.setCode(abnormalItem.getCode());
			//abnormalItemEdit.setNameCn(abnormalItem.getNameCn());
			//abnormalItemEdit.setNameEn(abnormalItem.getNameEn());
			
			abnormalItemEdit.increaseVersion();
			abnormalItemEdit.setUpdateDatetime(new Date());
			abnormalItemEdit.setUpdateBy(user.getUserCode());
			
			abnormalItemEdit.setCreateBy(createByOrginal);
			abnormalItemEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= abnormalItemService.updateAbnormalItem( abnormalItemEdit);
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
