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
import com.proiot.qa.domain.QaTemplateCategory;
import com.proiot.qa.domain.QaTemplateItem;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qa.service.QaTemplateItemService;
import com.proiot.qa.service.impl.QaTemplateCategoryServiceImpl;
import com.proiot.qa.service.impl.QaTemplateItemServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qa.view.QaTemplateItemListExcelView;
import com.proiot.qa.view.QaTemplateItemListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qa")
public class QaTemplateItemController extends BaseController {
	@Autowired
	private QaTemplateItemServiceImpl qaTemplateItemService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("QaTemplateItemController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QaTemplateItemController will destory");
	}
    @Autowired
    QaTemplateCategoryServiceImpl qaTemplateCategoryService;
	@RequestMapping(value = "/qaTemplateItemUnderList.ef")
	@ResponseBody 
	public ModelAndView startPageUnderCategory(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("qa/qaTemplateItemUnderList");
	    String s=request.getParameter("categoryid");
	    if(StringUtils.isNotBlank(s)) {
	    	    int categoryId= Integer.valueOf(s);
	    	    QaTemplateCategory category= qaTemplateCategoryService.getById(categoryId);
	    	    if(category!=null) {
	    	    	      mv.addObject("category",category);
	    	    }
	    }
	    return mv;
		
	}
	
	
	@RequestMapping(value = "/findQaTemplateItemUnderList.ef")
	@ResponseBody
	public PaginationSupport findQaTemplateItemUnderList(
			HttpServletRequest request) {
		logger.info("QaTemplateItem Controller findQaTemplateItemUnderList.ef List----");
        String s= request.getParameter("categoryid");
        int categoryId=-1;
        if(StringUtils.isNotBlank(s)) {
        	     categoryId=Integer.valueOf(s);
        }
		
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty ="seq";
		String orderAsc = "ASC";
		int startIndex = 0;
		int rowsPerPage = 100;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = qaTemplateItemService.findLikeCombindToPageUnder(
				categoryId,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	@RequestMapping(value = "/qaTemplateItemList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qa/qaTemplateItemList");
	    return mv;
		//return "qa/qaTemplateItemList";
	}

	@RequestMapping(value = "/ajaxSearchQaTemplateItemList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQaTemplateItemList(
			HttpServletRequest request) {
		logger.info("QaTemplateItem Controller ajaxSearch QaTemplateItem List----");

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

		PaginationSupport page = qaTemplateItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateQaTemplateItem.ef")
	@ResponseBody
	public String ajaxUpdateQaTemplateItem(HttpServletRequest request) {
		System.out.println("QaTemplateItem Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			QaTemplateItem qaTemplateItem = (QaTemplateItem) (qaTemplateItemService
					.getById(id));

			qaTemplateItem.setCode(code);
			qaTemplateItem.setNameCn(nameCn);
			qaTemplateItem.setNameEn(nameEn);
			

			qaTemplateItem.increaseVersion();
			qaTemplateItem.setUpdateDatetime(new Date());
			qaTemplateItemService.updateQaTemplateItem(qaTemplateItem);
			logger.debug("updateqaTemplateItem nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qaTemplateItem.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			QaTemplateItem qaTemplateItem = new QaTemplateItem();
			qaTemplateItem.setCode(code);
			qaTemplateItem.setNameCn(nameCn);
			qaTemplateItem.setNameEn(nameEn);
			qaTemplateItem.setVersion(1);
			qaTemplateItem.setUpdateDatetime(new Date());
			qaTemplateItem.setCreateDatetime(new Date());
			qaTemplateItemService.addQaTemplateItem(qaTemplateItem);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteQaTemplateItemes.ef")
	@ResponseBody
	public String ajaxDeleteQaTemplateItemes(HttpServletRequest request) {
		System.out
				.println("QaTemplateItem controller :ajaxDelete QaTemplateItemes.ef ");
		String qaTemplateItemIdStr = request.getParameter("qaTemplateItemId");
		String[] qaTemplateItemIdStrs = StringUtils.split(qaTemplateItemIdStr, ",");
		for (int i = 0; i < qaTemplateItemIdStrs.length; i++) {
			System.out
					.println("qaTemplateItem controller :start delete rows  data qaTemplateItem:"
							+ qaTemplateItemIdStrs[i]);
			int qaTemplateItemId = Integer.valueOf(qaTemplateItemIdStrs[i])
					.intValue();
			//qaTemplateItemService.deleteQaTemplateItem(qaTemplateItemId);
			
			
			Result result=qaTemplateItemService.deleteQaTemplateItem(qaTemplateItemId);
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

	@RequestMapping(value = "/exportQaTemplateItemListToExcel.ef")
	public ModelAndView exportQaTemplateItemListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQaTemplateItemListToExcel  rowsPerPageStr:"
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

		List retList = qaTemplateItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QaTemplateItemListExcelView view = new QaTemplateItemListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qaTemplateItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQaTemplateItemListToPDF.ef")
	public ModelAndView exportQaTemplateItemListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQaTemplateItemListToPDF   rowsPerPageStr:"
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

		List retList = qaTemplateItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QaTemplateItemListItext5PDFView view = new QaTemplateItemListItext5PDFView(rectangle.rotate());
		
		QaTemplateItemListItext5PDFView view = new QaTemplateItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qaTemplateItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQaTemplateItemCurrentListToExcel.ef")
	public ModelAndView exportQaTemplateItemCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportqaTemplateItem current page  rowsPerPageStr:"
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

		PaginationSupport page = qaTemplateItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qaTemplateItemList", page.getItems());
		md.setView(new QaTemplateItemListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQaTemplateItemCurrentListToPDF.ef")
	public ModelAndView exportQaTemplateItemCurrentListToPDF(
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
				.println(" exportqaTemplateItemCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = qaTemplateItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QaTemplateItemListItext5PDFView view = new QaTemplateItemListItext5PDFView(rectangle.rotate());
		
		QaTemplateItemListItext5PDFView view = new QaTemplateItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qaTemplateItemList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQaTemplateItemList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQaTemplateItemList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQaTemplateItemList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("QaTemplateItem Controller ajaxUploadQaTemplateItemList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQaTemplateItemListByFile(files[i]);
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
	
	
	public int uploadQaTemplateItemListByFile(MultipartFile file) {
		logger.info("uploadqaTemplateItemListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QaTemplateItemController ajaxUpload QaTemplateItem List.ef- is not empty ,file name:"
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
					logger.debug("uploadqaTemplateItemListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						QaTemplateItem qaTemplateItem = new QaTemplateItem();
						qaTemplateItem.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qaTemplateItem.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qaTemplateItem.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qaTemplateItem.setEmail(getCellFormatValue(row.getCell(3)));
						qaTemplateItem.setUpdateDatetime(new Date());
						qaTemplateItem.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qaTemplateItem.getCode())
								&& ! StringUtils.isBlank(qaTemplateItem.getNameCn())
								&& ! StringUtils.isBlank(qaTemplateItem.getNameEn())) {

							System.out.println("qaTemplateItem:" + qaTemplateItem.toString());
							qaTemplateItemService.addQaTemplateItem(qaTemplateItem);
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

	
    
   @RequestMapping(value = "/qaTemplateItemEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQaTemplateItem(HttpServletRequest request) {
		System.out.println("QaTemplateItem controller :qaTemplateItemEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qa/qaTemplateItemEdit");
		String idStr=  request.getParameter("id"); 
		int categoryid=Integer.valueOf(request.getParameter("categoryid"));
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QaTemplateItem qaTemplateItem = new QaTemplateItem();
			qaTemplateItem.setCategoryId(categoryid);
			mv.addObject("qaTemplateItem",qaTemplateItem);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QaTemplateItem qaTemplateItem = qaTemplateItemService.getById(id);
		  
		  mv.addObject("qaTemplateItem",qaTemplateItem);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/qaTemplateItemCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditQaTemplateItemCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qa/qaTemplateItemEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		QaTemplateItem qaTemplateItem = qaTemplateItemService.getById(id);
		qaTemplateItem.setId(0);
		mv.addObject("qaTemplateItem",qaTemplateItem);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveQaTemplateItemDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQaTemplateItemDetail(@Valid   QaTemplateItem qaTemplateItem,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update QaTemplateItem  to update :="+qaTemplateItem.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qaTemplateItem."+fieldError.getField()+"."+fieldError.getCode();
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
    	     qaTemplateItem.setUpdateBy(user.getUserCode());
    	     Result validateResult=qaTemplateItemService.validateUpdate(qaTemplateItem);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qaTemplateItem.getId()<=0){
             
        	  qaTemplateItem.setCreateBy(user.getUserCode());
        	  
              Result result=qaTemplateItemService.addQaTemplateItem(qaTemplateItem);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			QaTemplateItem qaTemplateItemEdit= (QaTemplateItem)( qaTemplateItemService.getById(qaTemplateItem.getId()));
			String createByOrginal= qaTemplateItemEdit.getCreateBy();
			Date   creteDatetimeOrginal= qaTemplateItemEdit.getCreateDatetime();
			if(qaTemplateItemEdit.getVersion()!=qaTemplateItem.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qaTemplateItemEdit.setId(qaTemplateItem.getId());
       	          qaTemplateItemEdit.setCode(qaTemplateItem.getCode());
       	          qaTemplateItemEdit.setProductCode(qaTemplateItem.getProductCode());
       	          qaTemplateItemEdit.setCategoryCode(qaTemplateItem.getCategoryCode());
       	          qaTemplateItemEdit.setSeq(qaTemplateItem.getSeq());
       	          qaTemplateItemEdit.setSeqCode(qaTemplateItem.getSeqCode());
       	          qaTemplateItemEdit.setNameEn(qaTemplateItem.getNameEn());
       	          qaTemplateItemEdit.setNameCn(qaTemplateItem.getNameCn());
       	          qaTemplateItemEdit.setInputType(qaTemplateItem.getInputType());
       	          qaTemplateItemEdit.setVersion(qaTemplateItem.getVersion());
       	          qaTemplateItemEdit.setCreateDatetime(qaTemplateItem.getCreateDatetime());
       	          qaTemplateItemEdit.setUpdateDatetime(qaTemplateItem.getUpdateDatetime());
       	          qaTemplateItemEdit.setCreateBy(qaTemplateItem.getCreateBy());
       	          qaTemplateItemEdit.setUpdateBy(qaTemplateItem.getUpdateBy());
			
			//qaTemplateItemEdit.setCode(qaTemplateItem.getCode());
			//qaTemplateItemEdit.setNameCn(qaTemplateItem.getNameCn());
			//qaTemplateItemEdit.setNameEn(qaTemplateItem.getNameEn());
			
			qaTemplateItemEdit.increaseVersion();
			qaTemplateItemEdit.setUpdateDatetime(new Date());
			qaTemplateItemEdit.setUpdateBy(user.getUserCode());
			
			qaTemplateItemEdit.setCreateBy(createByOrginal);
			qaTemplateItemEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qaTemplateItemService.updateQaTemplateItem( qaTemplateItemEdit);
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
