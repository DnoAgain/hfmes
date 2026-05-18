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
import com.proiot.qa.domain.QaCategory;
import com.proiot.qa.domain.QaRecordItem;
import com.proiot.qa.domain.QaTemplateItem;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.qa.service.QaRecordItemService;
import com.proiot.qa.service.impl.QaCategoryServiceImpl;
import com.proiot.qa.service.impl.QaRecordItemServiceImpl;
import com.proiot.qa.service.impl.QaTemplateItemServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qa.view.QaRecordItemListExcelView;
import com.proiot.qa.view.QaRecordItemListItext5PDFView;
import com.proiot.qc.domain.QcItem;
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.domain.QcRecordItem;
import com.proiot.qc.service.impl.QcItemServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.security.service.impl.UserServiceImpl;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qa")
public class QaRecordItemController extends BaseController {
	@Autowired
	private QaRecordItemServiceImpl qaRecordItemService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("QaRecordItemController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QaRecordItemController will destory");
	}
	
	@Autowired
	QaCategoryServiceImpl qaCategoryService;
	@RequestMapping(value = "/qaRecordItems.ef")
	@ResponseBody 
	public ModelAndView startRecordItem(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("qa/qaRecordItemAction");
	    String s=request.getParameter("categoryid");
	    int categoryId=Integer.valueOf(s);
	    User user= (User)(request.getSession().getAttribute("user"));
	   QaCategory category= qaCategoryService.getById(categoryId);
	   if(category.getCheckerStaffno()==null) {
		   category.setCheckerStaffno(user.getUserCode());
		   category.setChecker(user.getUserNameCN());
	   }
	    List<QaRecordItem> list= qaRecordItemService.getItemsByCategoryId(categoryId);
	    for(QaRecordItem item:list) {
	    	    if(item.getQcpassed()==0) {
	    	    	   item.setQcpassed(1);
	    	    }
	    }
	    mv.addObject("items",list);
	    mv.addObject("category",category);
	    
	    return mv;
		//return "qa/qaRecordItemList";
	}
	
	@RequestMapping(value = "/qaRecordItemList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qa/qaRecordItemList");
	    return mv;
		//return "qa/qaRecordItemList";
	}

	@RequestMapping(value = "/ajaxSearchQaRecordItemList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQaRecordItemList(
			HttpServletRequest request) {
		logger.info("QaRecordItem Controller ajaxSearch QaRecordItem List----");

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

		PaginationSupport page = qaRecordItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateQaRecordItem.ef")
	@ResponseBody
	public String ajaxUpdateQaRecordItem(HttpServletRequest request) {
		System.out.println("QaRecordItem Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			QaRecordItem qaRecordItem = (QaRecordItem) (qaRecordItemService
					.getById(id));

			qaRecordItem.setCode(code);
			qaRecordItem.setNameCn(nameCn);
			qaRecordItem.setNameEn(nameEn);
			

			qaRecordItem.increaseVersion();
			qaRecordItem.setUpdateDatetime(new Date());
			qaRecordItemService.updateQaRecordItem(qaRecordItem);
			logger.debug("updateqaRecordItem nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qaRecordItem.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			QaRecordItem qaRecordItem = new QaRecordItem();
			qaRecordItem.setCode(code);
			qaRecordItem.setNameCn(nameCn);
			qaRecordItem.setNameEn(nameEn);
			qaRecordItem.setVersion(1);
			qaRecordItem.setUpdateDatetime(new Date());
			qaRecordItem.setCreateDatetime(new Date());
			qaRecordItemService.addQaRecordItem(qaRecordItem);

		}

		String successStr = "0";
		return successStr;

	}
	
	@Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@RequestMapping(value = "/qaRegister.ef")
	@ResponseBody
	public ModelAndView ajaxQaRecord(HttpServletRequest request) {
		logger.debug("QA controller ");

		String sn = request.getParameter("sn");
         ProductPlanSwitchgear item=productPlanSwitchgearService.findByCode(sn);
		
		
		ModelAndView mv = new ModelAndView("/qc/qaRegister");
		List list= qaRecordItemService.findAllData(sn, "", "", "seqCode", "ASC");
		
		if (list.size()== 0) {
			list= initQaRecordItem(item.getProductCode());
			mv.addObject("qaList",list);

		} else {
			
			mv.addObject("qcList",list);
		}
        
        mv.addObject("sw",item);
		mv.addObject("action", "edit");
		mv.addObject("qcCategory", "all");
		

		return mv;
	}
	
	@Autowired
	QaTemplateItemServiceImpl qaTemplateItemService ;
    private ArrayList<QaRecordItem> initQaRecordItem(String productCode) {
		List list=qaTemplateItemService.getAllActiveList(productCode);
		ArrayList<QaRecordItem> retList=new ArrayList<QaRecordItem>();
		for(int i=0;i<list.size();i++) {
			QaTemplateItem  item =(QaTemplateItem)list.get(i);
			QaRecordItem qitem= new QaRecordItem();
			qitem.setRecordId(item.getCode());
			qitem.setRecordName(item.getNameCn());
			qitem.setRecordValue("1");
			retList.add(qitem);
		}
		return  retList;
	}

	@RequestMapping(value = "/ajaxDeleteQaRecordItemes.ef")
	@ResponseBody
	public String ajaxDeleteQaRecordItemes(HttpServletRequest request) {
		System.out
				.println("QaRecordItem controller :ajaxDelete QaRecordItemes.ef ");
		String qaRecordItemIdStr = request.getParameter("qaRecordItemId");
		String[] qaRecordItemIdStrs = StringUtils.split(qaRecordItemIdStr, ",");
		for (int i = 0; i < qaRecordItemIdStrs.length; i++) {
			System.out
					.println("qaRecordItem controller :start delete rows  data qaRecordItem:"
							+ qaRecordItemIdStrs[i]);
			int qaRecordItemId = Integer.valueOf(qaRecordItemIdStrs[i])
					.intValue();
			//qaRecordItemService.deleteQaRecordItem(qaRecordItemId);
			
			
			Result result=qaRecordItemService.deleteQaRecordItem(qaRecordItemId);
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

	@RequestMapping(value = "/exportQaRecordItemListToExcel.ef")
	public ModelAndView exportQaRecordItemListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQaRecordItemListToExcel  rowsPerPageStr:"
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

		List retList = qaRecordItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QaRecordItemListExcelView view = new QaRecordItemListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qaRecordItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQaRecordItemListToPDF.ef")
	public ModelAndView exportQaRecordItemListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQaRecordItemListToPDF   rowsPerPageStr:"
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

		List retList = qaRecordItemService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QaRecordItemListItext5PDFView view = new QaRecordItemListItext5PDFView(rectangle.rotate());
		
		QaRecordItemListItext5PDFView view = new QaRecordItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qaRecordItemList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQaRecordItemCurrentListToExcel.ef")
	public ModelAndView exportQaRecordItemCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportqaRecordItem current page  rowsPerPageStr:"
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

		PaginationSupport page = qaRecordItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qaRecordItemList", page.getItems());
		md.setView(new QaRecordItemListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQaRecordItemCurrentListToPDF.ef")
	public ModelAndView exportQaRecordItemCurrentListToPDF(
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
				.println(" exportqaRecordItemCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = qaRecordItemService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QaRecordItemListItext5PDFView view = new QaRecordItemListItext5PDFView(rectangle.rotate());
		
		QaRecordItemListItext5PDFView view = new QaRecordItemListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qaRecordItemList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQaRecordItemList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQaRecordItemList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQaRecordItemList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("QaRecordItem Controller ajaxUploadQaRecordItemList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQaRecordItemListByFile(files[i]);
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
	
	
	public int uploadQaRecordItemListByFile(MultipartFile file) {
		logger.info("uploadqaRecordItemListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QaRecordItemController ajaxUpload QaRecordItem List.ef- is not empty ,file name:"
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
					logger.debug("uploadqaRecordItemListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						QaRecordItem qaRecordItem = new QaRecordItem();
						qaRecordItem.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qaRecordItem.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qaRecordItem.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qaRecordItem.setEmail(getCellFormatValue(row.getCell(3)));
						qaRecordItem.setUpdateDatetime(new Date());
						qaRecordItem.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qaRecordItem.getCode())
								&& ! StringUtils.isBlank(qaRecordItem.getNameCn())
								&& ! StringUtils.isBlank(qaRecordItem.getNameEn())) {

							System.out.println("qaRecordItem:" + qaRecordItem.toString());
							qaRecordItemService.addQaRecordItem(qaRecordItem);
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

	
    
   @RequestMapping(value = "/qaRecordItemEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQaRecordItem(HttpServletRequest request) {
		System.out.println("QaRecordItem controller :qaRecordItemEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qa/qaRecordItemEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QaRecordItem qaRecordItem = new QaRecordItem();
			mv.addObject("qaRecordItem",qaRecordItem);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QaRecordItem qaRecordItem = qaRecordItemService.getById(id);
		  mv.addObject("qaRecordItem",qaRecordItem);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/qaRecordItemCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditQaRecordItemCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qa/qaRecordItemEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		QaRecordItem qaRecordItem = qaRecordItemService.getById(id);
		qaRecordItem.setId(0);
		mv.addObject("qaRecordItem",qaRecordItem);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveQaRecordItemDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQaRecordItemDetail(@Valid   QaRecordItem qaRecordItem,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update QaRecordItem  to update :="+qaRecordItem.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qaRecordItem."+fieldError.getField()+"."+fieldError.getCode();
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
    	     qaRecordItem.setUpdateBy(user.getUserCode());
    	     Result validateResult=qaRecordItemService.validateUpdate(qaRecordItem);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qaRecordItem.getId()<=0){
             
        	  qaRecordItem.setCreateBy(user.getUserCode());
        	  
              Result result=qaRecordItemService.addQaRecordItem(qaRecordItem);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			QaRecordItem qaRecordItemEdit= (QaRecordItem)( qaRecordItemService.getById(qaRecordItem.getId()));
			String createByOrginal= qaRecordItemEdit.getCreateBy();
			Date   creteDatetimeOrginal= qaRecordItemEdit.getCreateDatetime();
			if(qaRecordItemEdit.getVersion()!=qaRecordItem.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qaRecordItemEdit.setId(qaRecordItem.getId());
       	          qaRecordItemEdit.setCode(qaRecordItem.getCode());
       	          qaRecordItemEdit.setCategoryCode(qaRecordItem.getCategoryCode());
       	          qaRecordItemEdit.setSeq(qaRecordItem.getSeq());
       	          qaRecordItemEdit.setSeqCode(qaRecordItem.getSeqCode());
       	          qaRecordItemEdit.setNameEn(qaRecordItem.getNameEn());
       	          qaRecordItemEdit.setNameCn(qaRecordItem.getNameCn());
       	          qaRecordItemEdit.setVersion(qaRecordItem.getVersion());
       	          qaRecordItemEdit.setCreateDatetime(qaRecordItem.getCreateDatetime());
       	          qaRecordItemEdit.setUpdateDatetime(qaRecordItem.getUpdateDatetime());
       	          qaRecordItemEdit.setCreateBy(qaRecordItem.getCreateBy());
       	          qaRecordItemEdit.setUpdateBy(qaRecordItem.getUpdateBy());
       	          qaRecordItemEdit.setRecordId(qaRecordItem.getRecordId());
       	          qaRecordItemEdit.setRecordName(qaRecordItem.getRecordName());
       	          qaRecordItemEdit.setRecordValue(qaRecordItem.getRecordValue());
       	          qaRecordItemEdit.setQcpassed(qaRecordItem.getQcpassed());
       	          qaRecordItemEdit.setApprover(qaRecordItem.getApprover());
       	          qaRecordItemEdit.setApproveTime(qaRecordItem.getApproveTime());
			
			//qaRecordItemEdit.setCode(qaRecordItem.getCode());
			//qaRecordItemEdit.setNameCn(qaRecordItem.getNameCn());
			//qaRecordItemEdit.setNameEn(qaRecordItem.getNameEn());
			
			qaRecordItemEdit.increaseVersion();
			qaRecordItemEdit.setUpdateDatetime(new Date());
			qaRecordItemEdit.setUpdateBy(user.getUserCode());
			
			qaRecordItemEdit.setCreateBy(createByOrginal);
			qaRecordItemEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qaRecordItemService.updateQaRecordItem( qaRecordItemEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    
    @Autowired
    UserServiceImpl userService;
    
    @RequestMapping(value = "/ajaxSaveQaRecordItems.ef")
    @ResponseBody 
    public String   ajaxSaveQaRecordItems(HttpServletRequest request) {
    	        String checkerStaffno=request.getParameter("checkerStaffno");
    	        String categoryIdStr= request.getParameter("qaCategoryid");
    	        String ids[]=request.getParameterValues("ids");
    	        String idvs[]=request.getParameterValues("idvs");
       	    int categoryId=Integer.valueOf(categoryIdStr).intValue();
       	    QaCategory category=qaCategoryService.getById(categoryId);
       	    category.setCheckerStaffno(checkerStaffno);
       	    User checker=userService.findUserByUserCode(checkerStaffno);
       	    category.setChecker(checker.getUserNameCN());
       	    
       	    int  qapassed=1;
       	    if(ids!=null) {
       	    for(int i=0;i<ids.length;i++) {
       	    	   
       	    	   //System.out.println("id"+i+":"+ids[i]+","+ids[i]);
       	    	   int itemId= Integer.valueOf(ids[i].substring(5));
       	    	   QaRecordItem item=qaRecordItemService.getById(itemId);
       	    	   if(item!=null) {
       	    		   int v=1;
       	    		   if(item.getInputType()==0) {
       	    			  v=Integer.valueOf(idvs[i]);
       	    		      item.setQcpassed(v);
       	    		   }else {
       	    			 v=1;  
       	    			 item.setQcpassed(1);
       	    			 item.setTextvalue(idvs[i]);
       	    		   }
       	    		   item.setCheckerStaffno(checkerStaffno);
       	    		   item.setChecker(checker.getUserNameCN());
       	    		   item.setCheckTime(new Date());
       	    		   qaRecordItemService.updateQaRecordItem(item);
       	    		   if(v==2) {
       	    			qapassed=2;
       	    		   }
       	    	   }
       	    }
       	    }
       	   category.setCheckTime(new Date());
       	   category.setPassed(qapassed); 
       	 qaCategoryService.updateQaCategory(category);
       	    
       	    
	        Result result= new Result(Result.Success);
	        result.setMessage(result.getResultCode());
	        result.setRetObject(category);
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	     
    }
    
    
    @RequestMapping(value = "/ajaxApproveQaRecordItems.ef")
    @ResponseBody 
    public String   ajaxApproveQaRecordItems(HttpServletRequest request) {
    	        String approverStaffno=request.getParameter("approverStaffno");
    	        String categoryIdStr= request.getParameter("qaCategoryid");
    	        String ids[]=request.getParameterValues("ids");
    	        String idvs[]=request.getParameterValues("idvs");
       	    int categoryId=Integer.valueOf(categoryIdStr).intValue();
       	    QaCategory category=qaCategoryService.getById(categoryId);
       	    category.setApproverStaffno(approverStaffno);
       	    User approver=userService.findUserByUserCode(approverStaffno);
       	    category.setApprover(approver.getUserNameCN());
       	    int  qapassed=1;
       	    if(ids!=null) {
       	    for(int i=0;i<ids.length;i++) {
       	    	   
       	    	   //System.out.println("id"+i+":"+ids[i]+","+ids[i]);
       	    	   int itemId= Integer.valueOf(ids[i].substring(5));
       	    	   QaRecordItem item=qaRecordItemService.getById(itemId);
       	    	   if(item!=null) {
       	    		  
       	    		   item.setApproverStaffno(approverStaffno);
       	    		   item.setApprover(approver.getUserNameCN());
       	    		   item.setApproveTime(new Date());
       	    		   qaRecordItemService.updateQaRecordItem(item);
       	    		   
       	    	   }
       	    }
       	    }
       	   category.setApproveTime(new Date());
       	   category.setPassed(qapassed); 
       	 qaCategoryService.updateQaCategory(category);
       	    
       	    
	        Result result= new Result(Result.Success);
	        result.setMessage(result.getResultCode());
	       
	        result.setRetObject(category);
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	     
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
