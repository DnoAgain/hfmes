package com.proiot.switchgear.controller;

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
import com.proiot.switchgear.domain.Sroute;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.switchgear.service.SrouteService;
import com.proiot.switchgear.service.impl.SrouteServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.switchgear.view.SrouteListExcelView;
import com.proiot.switchgear.view.SrouteListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/switch")
public class SrouteController extends BaseController {
	@Autowired
	private SrouteServiceImpl srouteService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("SrouteController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end SrouteController will destory");
	}

	@RequestMapping(value = "/srouteList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("sw/srouteList");
	    return mv;
		//return "switch/srouteList";
	}

	@RequestMapping(value = "/ajaxSearchSrouteList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchSrouteList(
			HttpServletRequest request) {
		logger.info("Sroute Controller ajaxSearch Sroute List----");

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

		PaginationSupport page = srouteService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateSroute.ef")
	@ResponseBody
	public String ajaxUpdateSroute(HttpServletRequest request) {
		System.out.println("Sroute Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Sroute sroute = (Sroute) (srouteService
					.getById(id));

			sroute.setCode(code);
			sroute.setNameCn(nameCn);
			sroute.setNameEn(nameEn);
			

			sroute.increaseVersion();
			sroute.setUpdateDatetime(new Date());
			srouteService.updateSroute(sroute);
			logger.debug("updatesroute nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ sroute.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Sroute sroute = new Sroute();
			sroute.setCode(code);
			sroute.setNameCn(nameCn);
			sroute.setNameEn(nameEn);
			sroute.setVersion(1);
			sroute.setUpdateDatetime(new Date());
			sroute.setCreateDatetime(new Date());
			srouteService.addSroute(sroute);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteSroutees.ef")
	@ResponseBody
	public String ajaxDeleteSroutees(HttpServletRequest request) {
		System.out
				.println("Sroute controller :ajaxDelete Sroutees.ef ");
		String srouteIdStr = request.getParameter("srouteId");
		String[] srouteIdStrs = StringUtils.split(srouteIdStr, ",");
		for (int i = 0; i < srouteIdStrs.length; i++) {
			System.out
					.println("sroute controller :start delete rows  data sroute:"
							+ srouteIdStrs[i]);
			int srouteId = Integer.valueOf(srouteIdStrs[i])
					.intValue();
			//srouteService.deleteSroute(srouteId);
			
			
			Result result=srouteService.deleteSroute(srouteId);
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

	@RequestMapping(value = "/exportSrouteListToExcel.ef")
	public ModelAndView exportSrouteListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportSrouteListToExcel  rowsPerPageStr:"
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

		List retList = srouteService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		SrouteListExcelView view = new SrouteListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("srouteList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportSrouteListToPDF.ef")
	public ModelAndView exportSrouteListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportSrouteListToPDF   rowsPerPageStr:"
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

		List retList = srouteService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :SrouteListItext5PDFView view = new SrouteListItext5PDFView(rectangle.rotate());
		
		SrouteListItext5PDFView view = new SrouteListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("srouteList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportSrouteCurrentListToExcel.ef")
	public ModelAndView exportSrouteCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportsroute current page  rowsPerPageStr:"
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

		PaginationSupport page = srouteService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("srouteList", page.getItems());
		md.setView(new SrouteListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportSrouteCurrentListToPDF.ef")
	public ModelAndView exportSrouteCurrentListToPDF(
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
				.println(" exportsrouteCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = srouteService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//SrouteListItext5PDFView view = new SrouteListItext5PDFView(rectangle.rotate());
		
		SrouteListItext5PDFView view = new SrouteListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("srouteList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadSrouteList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadSrouteList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadSrouteList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Sroute Controller ajaxUploadSrouteList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadSrouteListByFile(files[i]);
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
	
	
	public int uploadSrouteListByFile(MultipartFile file) {
		logger.info("uploadsrouteListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("SrouteController ajaxUpload Sroute List.ef- is not empty ,file name:"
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
					logger.debug("uploadsrouteListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Sroute sroute = new Sroute();
						sroute.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						sroute.setNameEn(getCellFormatValue(row
								.getCell(1)));
						sroute.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//sroute.setEmail(getCellFormatValue(row.getCell(3)));
						sroute.setUpdateDatetime(new Date());
						sroute.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(sroute.getCode())
								&& ! StringUtils.isBlank(sroute.getNameCn())
								&& ! StringUtils.isBlank(sroute.getNameEn())) {

							System.out.println("sroute:" + sroute.toString());
							srouteService.addSroute(sroute);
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

	
    
   @RequestMapping(value = "/srouteEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditSroute(HttpServletRequest request) {
		System.out.println("Sroute controller :srouteEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/sw/srouteEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Sroute sroute = new Sroute();
			mv.addObject("sroute",sroute);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Sroute sroute = srouteService.getById(id);
		  mv.addObject("sroute",sroute);
		}
		List switchTypeList=basDictDataService.getDataListByTypeCode("SWITCH_TYPE");
		mv.addObject("SwitchTypeList",switchTypeList);
		List seqlist=productlineSequenceService.getAllProductlinesequenceListByLineCode("Y001",(short)1);
		mv.addObject("seqList",seqlist);
		return mv;
    }
  @Autowired
  ProductlineSequenceServiceImpl productlineSequenceService;
   @RequestMapping(value = "/srouteCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditSrouteCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/sw/srouteEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		Sroute sroute = srouteService.getById(id);
		sroute.setId(0);
		mv.addObject("sroute",sroute);
		List switchTypeList=basDictDataService.getDataListByTypeCode("SWITCH_TYPE");
		mv.addObject("SwitchTypeList",switchTypeList);
		List seqlist=productlineSequenceService.getAllProductlinesequenceListByLineCode("Y001",(short)1);
		mv.addObject("seqList",seqlist);
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveSrouteDetail.ef")
    @ResponseBody 
    public String   ajaxSaveSrouteDetail(@Valid   Sroute sroute,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Sroute  to update :="+sroute.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "sroute."+fieldError.getField()+"."+fieldError.getCode();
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
    	     sroute.setUpdateBy(user.getUserCode());
    	     Result validateResult=srouteService.validateUpdate(sroute);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( sroute.getId()<=0){
             
        	  sroute.setCreateBy(user.getUserCode());
        	  
              Result result=srouteService.addSroute(sroute);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Sroute srouteEdit= (Sroute)( srouteService.getById(sroute.getId()));
			String createByOrginal= srouteEdit.getCreateBy();
			Date   creteDatetimeOrginal= srouteEdit.getCreateDatetime();
			if(srouteEdit.getVersion()!=sroute.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          srouteEdit.setId(sroute.getId());
       	          srouteEdit.setNameCn(sroute.getNameCn());
       	          srouteEdit.setNameEn(sroute.getNameEn());
       	          srouteEdit.setCreateBy(sroute.getCreateBy());
       	          srouteEdit.setUpdateBy(sroute.getUpdateBy());
       	          srouteEdit.setCreateDatetime(sroute.getCreateDatetime());
       	          srouteEdit.setUpdateDatetime(sroute.getUpdateDatetime());
       	          srouteEdit.setCode(sroute.getCode());
       	          srouteEdit.setVersion(sroute.getVersion());
       	          srouteEdit.setIsActive(sroute.getIsActive());
       	          srouteEdit.setCategory(sroute.getCategory());
       	          srouteEdit.setRatedVoltage(sroute.getRatedVoltage());
       	          srouteEdit.setProductlineCode(sroute.getProductlineCode());
       	          srouteEdit.setFactoryCode(sroute.getFactoryCode());
       	          srouteEdit.setWkip1(sroute.getWkip1());
       	          srouteEdit.setWkip2(sroute.getWkip2());
       	          srouteEdit.setWkip3(sroute.getWkip3());
       	          srouteEdit.setWkip4(sroute.getWkip4());
       	          srouteEdit.setWkip5(sroute.getWkip5());
       	          srouteEdit.setWkip6(sroute.getWkip6());
       	          srouteEdit.setWkip7(sroute.getWkip7());
       	          srouteEdit.setWkip8(sroute.getWkip8());
       	          srouteEdit.setWkip9(sroute.getWkip9());
       	          srouteEdit.setWkip10(sroute.getWkip10());
       	          srouteEdit.setWkip11(sroute.getWkip11());
       	          srouteEdit.setWkip12(sroute.getWkip12());
       	          srouteEdit.setWkip13(sroute.getWkip13());
       	          srouteEdit.setWkip14(sroute.getWkip14());
       	          srouteEdit.setWkip15(sroute.getWkip15());
       	          srouteEdit.setWkip16(sroute.getWkip16());
       	          srouteEdit.setWkip17(sroute.getWkip17());
       	          srouteEdit.setWkip18(sroute.getWkip18());
       	          srouteEdit.setWkip19(sroute.getWkip19());
       	          srouteEdit.setWkip20(sroute.getWkip20());
       	          srouteEdit.setWkip21(sroute.getWkip21());
       	          srouteEdit.setWkip22(sroute.getWkip22());
       	          srouteEdit.setWkip23(sroute.getWkip23());
       	          srouteEdit.setWkip24(sroute.getWkip24());
       	          srouteEdit.setWkip25(sroute.getWkip25());
       	          srouteEdit.setWkip26(sroute.getWkip26());
       	          srouteEdit.setWkip27(sroute.getWkip27());
       	          srouteEdit.setWkip28(sroute.getWkip28());
       	          srouteEdit.setWkip29(sroute.getWkip29());
       	          srouteEdit.setWkip30(sroute.getWkip30());
       	          srouteEdit.setWkip31(sroute.getWkip31());
       	          srouteEdit.setWkip32(sroute.getWkip32());
       	          srouteEdit.setWkip33(sroute.getWkip33());
       	          srouteEdit.setWkip34(sroute.getWkip34());
       	          srouteEdit.setWkip35(sroute.getWkip35());
       	          srouteEdit.setWkip36(sroute.getWkip36());
       	          srouteEdit.setWkip37(sroute.getWkip37());
       	          srouteEdit.setWkip38(sroute.getWkip38());
       	          srouteEdit.setWkip39(sroute.getWkip39());
       	          srouteEdit.setWkip40(sroute.getWkip40());
       	          srouteEdit.setWkip41(sroute.getWkip41());
       	          srouteEdit.setWkip42(sroute.getWkip42());
       	          srouteEdit.setWkip43(sroute.getWkip43());
       	          srouteEdit.setWkip44(sroute.getWkip44());
       	          srouteEdit.setWkip45(sroute.getWkip45());
       	          srouteEdit.setWkip46(sroute.getWkip46());
       	          srouteEdit.setWkip47(sroute.getWkip47());
       	          srouteEdit.setWkip48(sroute.getWkip48());
       	          srouteEdit.setWkip49(sroute.getWkip49());
       	          srouteEdit.setWkip50(sroute.getWkip50());
       	          srouteEdit.setRouteNum(sroute.getRouteNum());
       	          srouteEdit.setSerialType(sroute.getSerialType());
       	          
       	          srouteEdit.setWkip1St(sroute.getWkip1St());
       	          srouteEdit.setWkip2St(sroute.getWkip2St());
       	          srouteEdit.setWkip3St(sroute.getWkip3St());
       	          srouteEdit.setWkip4St(sroute.getWkip4St());
       	          srouteEdit.setWkip5St(sroute.getWkip5St());
       	          srouteEdit.setWkip6St(sroute.getWkip6St());
       	          srouteEdit.setWkip7St(sroute.getWkip7St());
       	          srouteEdit.setWkip8St(sroute.getWkip8St());
       	          srouteEdit.setWkip9St(sroute.getWkip9St());
       	          srouteEdit.setWkip10St(sroute.getWkip10St());
       	          srouteEdit.setWkip11St(sroute.getWkip11St());
       	          srouteEdit.setWkip12St(sroute.getWkip12St());
       	          srouteEdit.setWkip13St(sroute.getWkip13St());
       	          srouteEdit.setWkip14St(sroute.getWkip14St());
			
			//srouteEdit.setCode(sroute.getCode());
			//srouteEdit.setNameCn(sroute.getNameCn());
			//srouteEdit.setNameEn(sroute.getNameEn());
			
			srouteEdit.increaseVersion();
			srouteEdit.setUpdateDatetime(new Date());
			srouteEdit.setUpdateBy(user.getUserCode());
			
			srouteEdit.setCreateBy(createByOrginal);
			srouteEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= srouteService.updateSroute( srouteEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    /****
     *update sroute a  set wkip10_st=
(select cast (array_agg(mac_addr) as varchar) from (select mac_addr from productline_workstation b
 where b.productline_seqmac =a.wkip_10 order by mac_addr) as a )
     * @param messageCode
     * @return
     */
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
