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
import com.proiot.qa.service.QaTemplateCategoryService;
import com.proiot.qa.service.impl.QaTemplateCategoryServiceImpl;
import com.proiot.qa.service.impl.QaTemplateItemServiceImpl;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.service.ProductlineSequenceService;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.qa.view.QaTemplateCategoryListExcelView;
import com.proiot.qa.view.QaTemplateCategoryListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;
@Controller
@RequestMapping(value = "/qa")
public class QaTemplateCategoryController extends BaseController {
	@Autowired
	private QaTemplateCategoryServiceImpl qaTemplateCategoryService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("QaTemplateCategoryController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QaTemplateCategoryController will destory");
	}
   @Autowired
   ProductlineSequenceServiceImpl productlineSequenceService;
	@RequestMapping(value = "/qaTemplateCategoryList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qa/qaTemplateCategoryList");
	    List<ProductlineSequence>  zhlist= productlineSequenceService.getAllProductlinesequenceList();
	    
	    
	    String s2="";
		StringBuffer bf2=new StringBuffer();
		bf2.append(":;");
		for(int i=0;i<zhlist.size()-1;i++) {
			s2=zhlist.get(i).getCode();
			bf2.append(s2);
			bf2.append(":");
			bf2.append(s2+"-"+zhlist.get(i).getNameCn());
			bf2.append(";");
		}
		s2=zhlist.get(zhlist.size()-1).getCode();
		bf2.append(s2);
		bf2.append(":");
		bf2.append(s2+"-"+zhlist.get(zhlist.size()-1).getNameEn());
		
		mv.addObject("productseqlist",bf2.toString());
		
	    return mv;
		//return "qa/qaTemplateCategoryList";
	}
	
	


	@RequestMapping(value = "/ajaxSearchQaTemplateCategoryList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQaTemplateCategoryList(
			HttpServletRequest request) {
		logger.info("QaTemplateCategory Controller ajaxSearch QaTemplateCategory List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		//String orderProperty = request.getParameter("orderProperty");
		String orderProperty = "seq";
		//String orderAsc = request.getParameter("orderAsc");
		String orderAsc = "ASC";
		int startIndex = 0;
		int rowsPerPage = 100;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = qaTemplateCategoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateQaTemplateCategory.ef")
	@ResponseBody
	public String ajaxUpdateQaTemplateCategory(HttpServletRequest request) {
		System.out.println("QaTemplateCategory Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			QaTemplateCategory qaTemplateCategory = (QaTemplateCategory) (qaTemplateCategoryService
					.getById(id));

			qaTemplateCategory.setCode(code);
			qaTemplateCategory.setNameCn(nameCn);
			qaTemplateCategory.setNameEn(nameEn);
			

			qaTemplateCategory.increaseVersion();
			qaTemplateCategory.setUpdateDatetime(new Date());
			qaTemplateCategoryService.updateQaTemplateCategory(qaTemplateCategory);
			logger.debug("updateqaTemplateCategory nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qaTemplateCategory.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			QaTemplateCategory qaTemplateCategory = new QaTemplateCategory();
			qaTemplateCategory.setCode(code);
			qaTemplateCategory.setNameCn(nameCn);
			qaTemplateCategory.setNameEn(nameEn);
			qaTemplateCategory.setVersion(1);
			qaTemplateCategory.setUpdateDatetime(new Date());
			qaTemplateCategory.setCreateDatetime(new Date());
			qaTemplateCategoryService.addQaTemplateCategory(qaTemplateCategory);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteQaTemplateCategoryes.ef")
	@ResponseBody
	public String ajaxDeleteQaTemplateCategoryes(HttpServletRequest request) {
		System.out
				.println("QaTemplateCategory controller :ajaxDelete QaTemplateCategoryes.ef ");
		String qaTemplateCategoryIdStr = request.getParameter("qaTemplateCategoryId");
		String[] qaTemplateCategoryIdStrs = StringUtils.split(qaTemplateCategoryIdStr, ",");
		for (int i = 0; i < qaTemplateCategoryIdStrs.length; i++) {
			System.out
					.println("qaTemplateCategory controller :start delete rows  data qaTemplateCategory:"
							+ qaTemplateCategoryIdStrs[i]);
			int qaTemplateCategoryId = Integer.valueOf(qaTemplateCategoryIdStrs[i])
					.intValue();
			//qaTemplateCategoryService.deleteQaTemplateCategory(qaTemplateCategoryId);
			
			
			Result result=qaTemplateCategoryService.deleteQaTemplateCategory(qaTemplateCategoryId);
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

	@RequestMapping(value = "/exportQaTemplateCategoryListToExcel.ef")
	public ModelAndView exportQaTemplateCategoryListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQaTemplateCategoryListToExcel  rowsPerPageStr:"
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

		List retList = qaTemplateCategoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QaTemplateCategoryListExcelView view = new QaTemplateCategoryListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qaTemplateCategoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQaTemplateCategoryListToPDF.ef")
	public ModelAndView exportQaTemplateCategoryListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQaTemplateCategoryListToPDF   rowsPerPageStr:"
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

		List retList = qaTemplateCategoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QaTemplateCategoryListItext5PDFView view = new QaTemplateCategoryListItext5PDFView(rectangle.rotate());
		
		QaTemplateCategoryListItext5PDFView view = new QaTemplateCategoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qaTemplateCategoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQaTemplateCategoryCurrentListToExcel.ef")
	public ModelAndView exportQaTemplateCategoryCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportqaTemplateCategory current page  rowsPerPageStr:"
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

		PaginationSupport page = qaTemplateCategoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qaTemplateCategoryList", page.getItems());
		md.setView(new QaTemplateCategoryListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQaTemplateCategoryCurrentListToPDF.ef")
	public ModelAndView exportQaTemplateCategoryCurrentListToPDF(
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
				.println(" exportqaTemplateCategoryCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = qaTemplateCategoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QaTemplateCategoryListItext5PDFView view = new QaTemplateCategoryListItext5PDFView(rectangle.rotate());
		
		QaTemplateCategoryListItext5PDFView view = new QaTemplateCategoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qaTemplateCategoryList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQaTemplateCategoryList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQaTemplateCategoryList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQaTemplateCategoryList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("QaTemplateCategory Controller ajaxUploadQaTemplateCategoryList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQaTemplateCategoryListByFile(files[i]);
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
	
	
	public int uploadQaTemplateCategoryListByFile(MultipartFile file) {
		logger.info("uploadqaTemplateCategoryListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QaTemplateCategoryController ajaxUpload QaTemplateCategory List.ef- is not empty ,file name:"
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
					logger.debug("uploadqaTemplateCategoryListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						QaTemplateCategory qaTemplateCategory = new QaTemplateCategory();
						qaTemplateCategory.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qaTemplateCategory.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qaTemplateCategory.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qaTemplateCategory.setEmail(getCellFormatValue(row.getCell(3)));
						qaTemplateCategory.setUpdateDatetime(new Date());
						qaTemplateCategory.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qaTemplateCategory.getCode())
								&& ! StringUtils.isBlank(qaTemplateCategory.getNameCn())
								&& ! StringUtils.isBlank(qaTemplateCategory.getNameEn())) {

							System.out.println("qaTemplateCategory:" + qaTemplateCategory.toString());
							qaTemplateCategoryService.addQaTemplateCategory(qaTemplateCategory);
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

	
    
   @RequestMapping(value = "/qaTemplateCategoryEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQaTemplateCategory(HttpServletRequest request) {
		System.out.println("QaTemplateCategory controller :qaTemplateCategoryEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qa/qaTemplateCategoryEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QaTemplateCategory qaTemplateCategory = new QaTemplateCategory();
			mv.addObject("qaTemplateCategory",qaTemplateCategory);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QaTemplateCategory qaTemplateCategory = qaTemplateCategoryService.getById(id);
		  mv.addObject("qaTemplateCategory",qaTemplateCategory);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/qaTemplateCategoryCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditQaTemplateCategoryCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qa/qaTemplateCategoryEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		QaTemplateCategory qaTemplateCategory = qaTemplateCategoryService.getById(id);
		qaTemplateCategory.setId(0);
		mv.addObject("qaTemplateCategory",qaTemplateCategory);
		
	
		return mv;
   }
   
    @RequestMapping(value = "/ajaxSaveQaTemplateCategoryDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQaTemplateCategoryDetail(@Valid   QaTemplateCategory qaTemplateCategory,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update QaTemplateCategory  to update :="+qaTemplateCategory.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qaTemplateCategory."+fieldError.getField()+"."+fieldError.getCode();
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
    	     qaTemplateCategory.setUpdateBy(user.getUserCode());
    	     Result validateResult=qaTemplateCategoryService.validateUpdate(qaTemplateCategory);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qaTemplateCategory.getId()<=0){
             
        	  qaTemplateCategory.setCreateBy(user.getUserCode());
        	  
              Result result=qaTemplateCategoryService.addQaTemplateCategory(qaTemplateCategory);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			QaTemplateCategory qaTemplateCategoryEdit= (QaTemplateCategory)( qaTemplateCategoryService.getById(qaTemplateCategory.getId()));
			String createByOrginal= qaTemplateCategoryEdit.getCreateBy();
			Date   creteDatetimeOrginal= qaTemplateCategoryEdit.getCreateDatetime();
			if(qaTemplateCategoryEdit.getVersion()!=qaTemplateCategory.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qaTemplateCategoryEdit.setId(qaTemplateCategory.getId());
       	          qaTemplateCategoryEdit.setCode(qaTemplateCategory.getCode());
       	          qaTemplateCategoryEdit.setProductCode(qaTemplateCategory.getProductCode());
       	          qaTemplateCategoryEdit.setSeq(qaTemplateCategory.getSeq());
       	          qaTemplateCategoryEdit.setSeqCode(qaTemplateCategory.getSeqCode());
       	          qaTemplateCategoryEdit.setAutoinput(qaTemplateCategory.getAutoinput());
       	          qaTemplateCategoryEdit.setAutoinput(qaTemplateCategory.getAutoinput());
       	          qaTemplateCategoryEdit.setNameEn(qaTemplateCategory.getNameEn());
       	          qaTemplateCategoryEdit.setNameCn(qaTemplateCategory.getNameCn());
       	          qaTemplateCategoryEdit.setVersion(qaTemplateCategory.getVersion());
       	          qaTemplateCategoryEdit.setCreateDatetime(qaTemplateCategory.getCreateDatetime());
       	          qaTemplateCategoryEdit.setUpdateDatetime(qaTemplateCategory.getUpdateDatetime());
       	          qaTemplateCategoryEdit.setCreateBy(qaTemplateCategory.getCreateBy());
       	          qaTemplateCategoryEdit.setUpdateBy(qaTemplateCategory.getUpdateBy());
			
			//qaTemplateCategoryEdit.setCode(qaTemplateCategory.getCode());
			//qaTemplateCategoryEdit.setNameCn(qaTemplateCategory.getNameCn());
			//qaTemplateCategoryEdit.setNameEn(qaTemplateCategory.getNameEn());
			
			qaTemplateCategoryEdit.increaseVersion();
			qaTemplateCategoryEdit.setUpdateDatetime(new Date());
			qaTemplateCategoryEdit.setUpdateBy(user.getUserCode());
			
			qaTemplateCategoryEdit.setCreateBy(createByOrginal);
			qaTemplateCategoryEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qaTemplateCategoryService.updateQaTemplateCategory( qaTemplateCategoryEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
   
   @Autowired
   QaTemplateItemServiceImpl qaTemplateItemService;
   @RequestMapping(value = "/ajaxCopyTemplate.ef")
   @ResponseBody 
   public String   ajaxCopyTemplate(HttpServletRequest request) {
   	     String fromTemplate= request.getParameter("fromTemplate");
   	     
   	     String toTemplate=request.getParameter("toTemplate");
   	     List<QaTemplateCategory> catelist=  qaTemplateCategoryService.findAllData(fromTemplate, null, null, "seq", "ASC");
   	     for(QaTemplateCategory category:catelist) {
   	    	     QaTemplateCategory newcategory= new QaTemplateCategory();
   	    	     newcategory.setCode(toTemplate);
   	    	     newcategory.setSeq(category.getSeq());
   	    	     newcategory.setSeqCode(category.getSeqCode());
   	    	     newcategory.setAutoinput(category.getAutoinput());
   	    	     newcategory.setNameCn(category.getNameCn());
   	    	     newcategory.setNameEn(category.getNameEn());
   	    	     newcategory.setCreateBy("syscopy");
   	    	     newcategory.setUpdateBy("syscopy");
   	    	    qaTemplateCategoryService.addQaTemplateCategory(newcategory);
   	    	    List<QaTemplateItem> sublist= qaTemplateItemService.getListByCategory(category.getId());
   	    	    for(QaTemplateItem item: sublist) {
   	    	    	   QaTemplateItem newitem= new QaTemplateItem();
   	    	    	   newitem.setCategoryId(newcategory.getId());
   	    	    	   newitem.setSeq(item.getSeq());
   	    	    	   newitem.setSeqCode(item.getSeqCode());
   	    	    	   newitem.setNameCn(item.getNameCn());
   	    	    	   newitem.setNameEn(item.getNameEn());
   	    	    	   newitem.setInputType(item.getInputType());
   	    	    	   newitem.setCreateBy("syscopy");
   	    	    	   newitem.setUpdateBy("syscopy");
   	    	    	   qaTemplateItemService.addQaTemplateItem(newitem);
   	    	    }
   	     }
   	     
      	    
	        Result result= new Result(Result.Success);
	        result.setMessage(result.getResultCode());
       	   return com.alibaba.fastjson.JSON.toJSONString(result);   
	      
   }
   
   
	
	
	@RequestMapping(value = "/updateQaTemplateCategoryCell.ef")
	@ResponseBody
	public String updateQaTemplateCategoryCell(HttpServletRequest request) {
		String id = request.getParameter("id");
		User user = (User) (request.getSession().getAttribute("user"));
		QaTemplateCategory cell = qaTemplateCategoryService.getById(Integer.valueOf(id));
		String property = request.getParameter("property");
		System.out.println("updateQaTemplateCategoryCell.ef="+property + ","+request.getParameter(property));
		if (property.equalsIgnoreCase("productlineSeqcode")) {
			String v = request.getParameter(property);
			ProductlineSequence seqitem=productlineSequenceService.findByCode(v);
		    cell.setProductlineSeqcode(v);
		    cell.setProductlineSeqname(seqitem.getNameCn());
			 qaTemplateCategoryService.updateQaTemplateCategory(cell);
		}

		String successStr = "0";
		return successStr;

	}
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
