package com.proiot.qc.controller;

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
import org.apache.poi.ss.usermodel.Workbook;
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
import com.proiot.qc.domain.QcDefectCode;
import com.proiot.qc.domain.QcMesItem;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.mes.util.QcApi;
import com.proiot.mes.util.QcDefectCodeItem;
import com.proiot.mes.util.QcRet;
import com.proiot.mes.util.QcStandard;
import com.proiot.mes.util.QcStandardItem;
import com.proiot.qc.service.QcDefectCodeService;
import com.proiot.qc.service.impl.QcDefectCodeServiceImpl;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qc.view.QcDefectCodeListExcelView;
import com.proiot.qc.view.QcDefectCodeListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class QcDefectCodeController extends BaseController {
	@Autowired
	private QcDefectCodeServiceImpl qcDefectCodeService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("QcDefectCodeController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QcDefectCodeController will destory");
	}

	
	@RequestMapping(value = "/getQcdefectFromQMS.ef")
	@ResponseBody
	
    public String   getQcdefectFromQMS(HttpServletRequest request) {
    	 
    	QcApi qcapi= new QcApi();
    String token=qcapi.getToken();
   
    QcRet qcRet=qcapi.getDefectCodes(token);
    	 if(qcRet.getCode()==200) {
    		      
    		      qcDefectCodeService.deleteAll();
    			 QcDefectCodeItem items[]=qcRet.getQcDefectItems();
    			 for(QcDefectCodeItem qcitem :items) {
    				 if( StringUtils.isBlank(qcitem.getDefectCode()) || StringUtils.isBlank(qcitem.getDefectName())) {
    					  continue;
    				 }
    				 QcDefectCode qcmesItem=new QcDefectCode ();
    				 
    				 qcmesItem.setCode(qcitem.getDefectCode());
    				 qcmesItem.setNameCn(qcitem.getDefectName());
    				 qcmesItem.setClassCode(qcitem.getClassCode());
    				 qcmesItem.setClassName(qcitem.getClassName());
    				 qcmesItem.setSubclassCode(qcitem.getSubClassCode());
    				 qcmesItem.setSubclassName(qcitem.getSubClassName());
    				 
    				 qcmesItem.setEnablemask(qcitem.getEnablemask());
    				 qcmesItem.setDeletemask(qcitem.getDeletemask());
    				 qcDefectCodeService.addQcDefectCode(qcmesItem);
    			 }
    			
    		 
    	 }
    	 
    	 Result result= new Result(Result.Success);
	 result.setMessage(getLocalErrorMessage(Result.Success));
     return com.alibaba.fastjson.JSON.toJSONString(result); 
         
        
  }
	
	
	@RequestMapping(value = "/qcDefectCodeList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qc/qcDefectCodeList");
	    return mv;
		//return "qc/qcDefectCodeList";
	}

	@RequestMapping(value = "/ajaxSearchQcDefectCodeList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQcDefectCodeList(
			HttpServletRequest request) {
		logger.info("QcDefectCode Controller ajaxSearch QcDefectCode List----");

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

		PaginationSupport page = qcDefectCodeService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateQcDefectCode.ef")
	@ResponseBody
	public String ajaxUpdateQcDefectCode(HttpServletRequest request) {
		System.out.println("QcDefectCode Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			QcDefectCode qcDefectCode = (QcDefectCode) (qcDefectCodeService
					.getById(id));

			qcDefectCode.setCode(code);
			qcDefectCode.setNameCn(nameCn);
			qcDefectCode.setNameEn(nameEn);
			

			qcDefectCode.increaseVersion();
			qcDefectCode.setUpdateDatetime(new Date());
			qcDefectCodeService.updateQcDefectCode(qcDefectCode);
			logger.debug("updateqcDefectCode nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qcDefectCode.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			QcDefectCode qcDefectCode = new QcDefectCode();
			qcDefectCode.setCode(code);
			qcDefectCode.setNameCn(nameCn);
			qcDefectCode.setNameEn(nameEn);
			qcDefectCode.setVersion(1);
			qcDefectCode.setUpdateDatetime(new Date());
			qcDefectCode.setCreateDatetime(new Date());
			qcDefectCodeService.addQcDefectCode(qcDefectCode);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteQcDefectCodees.ef")
	@ResponseBody
	public String ajaxDeleteQcDefectCodees(HttpServletRequest request) {
		System.out
				.println("QcDefectCode controller :ajaxDelete QcDefectCodees.ef ");
		String qcDefectCodeIdStr = request.getParameter("qcDefectCodeId");
		String[] qcDefectCodeIdStrs = StringUtils.split(qcDefectCodeIdStr, ",");
		for (int i = 0; i < qcDefectCodeIdStrs.length; i++) {
			System.out
					.println("qcDefectCode controller :start delete rows  data qcDefectCode:"
							+ qcDefectCodeIdStrs[i]);
			int qcDefectCodeId = Integer.valueOf(qcDefectCodeIdStrs[i])
					.intValue();
			//qcDefectCodeService.deleteQcDefectCode(qcDefectCodeId);
			
			
			Result result=qcDefectCodeService.deleteQcDefectCode(qcDefectCodeId);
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

	@RequestMapping(value = "/exportQcDefectCodeListToExcel.ef")
	public ModelAndView exportQcDefectCodeListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQcDefectCodeListToExcel  rowsPerPageStr:"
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

		List retList = qcDefectCodeService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QcDefectCodeListExcelView view = new QcDefectCodeListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qcDefectCodeList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcDefectCodeListToPDF.ef")
	public ModelAndView exportQcDefectCodeListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQcDefectCodeListToPDF   rowsPerPageStr:"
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

		List retList = qcDefectCodeService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QcDefectCodeListItext5PDFView view = new QcDefectCodeListItext5PDFView(rectangle.rotate());
		
		QcDefectCodeListItext5PDFView view = new QcDefectCodeListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcDefectCodeList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQcDefectCodeCurrentListToExcel.ef")
	public ModelAndView exportQcDefectCodeCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportqcDefectCode current page  rowsPerPageStr:"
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

		PaginationSupport page = qcDefectCodeService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qcDefectCodeList", page.getItems());
		md.setView(new QcDefectCodeListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQcDefectCodeCurrentListToPDF.ef")
	public ModelAndView exportQcDefectCodeCurrentListToPDF(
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
				.println(" exportqcDefectCodeCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = qcDefectCodeService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QcDefectCodeListItext5PDFView view = new QcDefectCodeListItext5PDFView(rectangle.rotate());
		
		QcDefectCodeListItext5PDFView view = new QcDefectCodeListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qcDefectCodeList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQcDefectCodeList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQcDefectCodeList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQcDefectCodeList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("QcDefectCode Controller ajaxUploadQcDefectCodeList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQcDefectCodeListByFile(files[i]);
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
	
	
	public int uploadQcDefectCodeListByFile(MultipartFile file) {
		logger.info("uploadqcDefectCodeListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QcDefectCodeController ajaxUpload QcDefectCode List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				//
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadqcDefectCodeListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						QcDefectCode qcDefectCode = new QcDefectCode();
						qcDefectCode.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qcDefectCode.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qcDefectCode.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qcDefectCode.setEmail(getCellFormatValue(row.getCell(3)));
						qcDefectCode.setUpdateDatetime(new Date());
						qcDefectCode.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qcDefectCode.getCode())
								&& ! StringUtils.isBlank(qcDefectCode.getNameCn())
								&& ! StringUtils.isBlank(qcDefectCode.getNameEn())) {

							System.out.println("qcDefectCode:" + qcDefectCode.toString());
							qcDefectCodeService.addQcDefectCode(qcDefectCode);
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

	
    
   @RequestMapping(value = "/qcDefectCodeEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQcDefectCode(HttpServletRequest request) {
		System.out.println("QcDefectCode controller :qcDefectCodeEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qc/qcDefectCodeEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QcDefectCode qcDefectCode = new QcDefectCode();
			mv.addObject("qcDefectCode",qcDefectCode);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QcDefectCode qcDefectCode = qcDefectCodeService.getById(id);
		  mv.addObject("qcDefectCode",qcDefectCode);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/qcDefectCodeCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditQcDefectCodeCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qc/qcDefectCodeEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		QcDefectCode qcDefectCode = qcDefectCodeService.getById(id);
		qcDefectCode.setId(0);
		mv.addObject("qcDefectCode",qcDefectCode);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveQcDefectCodeDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQcDefectCodeDetail(@Valid   QcDefectCode qcDefectCode,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update QcDefectCode  to update :="+qcDefectCode.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qcDefectCode."+fieldError.getField()+"."+fieldError.getCode();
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
    	     qcDefectCode.setUpdateBy(user.getUserCode());
    	     Result validateResult=qcDefectCodeService.validateUpdate(qcDefectCode);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qcDefectCode.getId()<=0){
             
        	  qcDefectCode.setCreateBy(user.getUserCode());
        	  
              Result result=qcDefectCodeService.addQcDefectCode(qcDefectCode);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			QcDefectCode qcDefectCodeEdit= (QcDefectCode)( qcDefectCodeService.getById(qcDefectCode.getId()));
			String createByOrginal= qcDefectCodeEdit.getCreateBy();
			Date   creteDatetimeOrginal= qcDefectCodeEdit.getCreateDatetime();
			if(qcDefectCodeEdit.getVersion()!=qcDefectCode.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qcDefectCodeEdit.setId(qcDefectCode.getId());
       	          qcDefectCodeEdit.setCode(qcDefectCode.getCode());
       	          qcDefectCodeEdit.setNameCn(qcDefectCode.getNameCn());
       	          qcDefectCodeEdit.setNameEn(qcDefectCode.getNameEn());
       	          qcDefectCodeEdit.setCreateBy(qcDefectCode.getCreateBy());
       	          qcDefectCodeEdit.setUpdateBy(qcDefectCode.getUpdateBy());
       	          qcDefectCodeEdit.setCreateDatetime(qcDefectCode.getCreateDatetime());
       	          qcDefectCodeEdit.setUpdateDatetime(qcDefectCode.getUpdateDatetime());
       	          qcDefectCodeEdit.setVersion(qcDefectCode.getVersion());
       	          qcDefectCodeEdit.setClassCode(qcDefectCode.getClassCode());
       	          qcDefectCodeEdit.setClassName(qcDefectCode.getClassName());
       	          qcDefectCodeEdit.setDefectType(qcDefectCode.getDefectType());
       	          qcDefectCodeEdit.setDeletemask(qcDefectCode.getDeletemask());
       	          qcDefectCodeEdit.setEnablemask(qcDefectCode.getEnablemask());
			
			//qcDefectCodeEdit.setCode(qcDefectCode.getCode());
			//qcDefectCodeEdit.setNameCn(qcDefectCode.getNameCn());
			//qcDefectCodeEdit.setNameEn(qcDefectCode.getNameEn());
			
			qcDefectCodeEdit.increaseVersion();
			qcDefectCodeEdit.setUpdateDatetime(new Date());
			qcDefectCodeEdit.setUpdateBy(user.getUserCode());
			
			qcDefectCodeEdit.setCreateBy(createByOrginal);
			qcDefectCodeEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qcDefectCodeService.updateQcDefectCode( qcDefectCodeEdit);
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
