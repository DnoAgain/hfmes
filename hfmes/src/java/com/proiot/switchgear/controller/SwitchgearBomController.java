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
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.domain.SwitchgearBom;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.switchgear.service.SwitchgearBomService;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.switchgear.service.impl.SwitchgearBomServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.switchgear.view.SwitchgearBomListExcelView;
import com.proiot.switchgear.view.SwitchgearBomListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/switch")
public class SwitchgearBomController extends BaseController {
	@Autowired
	private SwitchgearBomServiceImpl switchgearBomService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("SwitchgearBomController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end SwitchgearBomController will destory");
	}

	@RequestMapping(value = "/switchgearBomList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("sw/switchgearBomList");
	    return mv;
		//return "switch/switchgearBomList";
	}

	@RequestMapping(value = "/ajaxSearchSwitchgearBomList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchSwitchgearBomList(
			HttpServletRequest request) {
		logger.info("SwitchgearBom Controller ajaxSearch SwitchgearBom List----");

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

		PaginationSupport page = switchgearBomService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateSwitchgearBom.ef")
	@ResponseBody
	public String ajaxUpdateSwitchgearBom(HttpServletRequest request) {
		System.out.println("SwitchgearBom Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			SwitchgearBom switchgearBom = (SwitchgearBom) (switchgearBomService
					.getById(id));

			switchgearBom.setCode(code);
			switchgearBom.setNameCn(nameCn);
			switchgearBom.setNameEn(nameEn);
			

			switchgearBom.increaseVersion();
			switchgearBom.setUpdateDatetime(new Date());
			switchgearBomService.updateSwitchgearBom(switchgearBom);
			logger.debug("updateswitchgearBom nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ switchgearBom.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			SwitchgearBom switchgearBom = new SwitchgearBom();
			switchgearBom.setCode(code);
			switchgearBom.setNameCn(nameCn);
			switchgearBom.setNameEn(nameEn);
			switchgearBom.setVersion(1);
			switchgearBom.setUpdateDatetime(new Date());
			switchgearBom.setCreateDatetime(new Date());
			switchgearBomService.addSwitchgearBom(switchgearBom);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteSwitchgearBomes.ef")
	@ResponseBody
	public String ajaxDeleteSwitchgearBomes(HttpServletRequest request) {
		System.out
				.println("SwitchgearBom controller :ajaxDelete SwitchgearBomes.ef ");
		String switchgearBomIdStr = request.getParameter("switchgearBomId");
		String[] switchgearBomIdStrs = StringUtils.split(switchgearBomIdStr, ",");
		for (int i = 0; i < switchgearBomIdStrs.length; i++) {
			System.out
					.println("switchgearBom controller :start delete rows  data switchgearBom:"
							+ switchgearBomIdStrs[i]);
			int switchgearBomId = Integer.valueOf(switchgearBomIdStrs[i])
					.intValue();
			//switchgearBomService.deleteSwitchgearBom(switchgearBomId);
			
			
			Result result=switchgearBomService.deleteSwitchgearBom(switchgearBomId);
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

	@RequestMapping(value = "/exportSwitchgearBomListToExcel.ef")
	public ModelAndView exportSwitchgearBomListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportSwitchgearBomListToExcel  rowsPerPageStr:"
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

		List retList = switchgearBomService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		SwitchgearBomListExcelView view = new SwitchgearBomListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("switchgearBomList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportSwitchgearBomListToPDF.ef")
	public ModelAndView exportSwitchgearBomListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportSwitchgearBomListToPDF   rowsPerPageStr:"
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

		List retList = switchgearBomService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :SwitchgearBomListItext5PDFView view = new SwitchgearBomListItext5PDFView(rectangle.rotate());
		
		SwitchgearBomListItext5PDFView view = new SwitchgearBomListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("switchgearBomList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportSwitchgearBomCurrentListToExcel.ef")
	public ModelAndView exportSwitchgearBomCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportswitchgearBom current page  rowsPerPageStr:"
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

		PaginationSupport page = switchgearBomService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("switchgearBomList", page.getItems());
		md.setView(new SwitchgearBomListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportSwitchgearBomCurrentListToPDF.ef")
	public ModelAndView exportSwitchgearBomCurrentListToPDF(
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
				.println(" exportswitchgearBomCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = switchgearBomService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//SwitchgearBomListItext5PDFView view = new SwitchgearBomListItext5PDFView(rectangle.rotate());
		
		SwitchgearBomListItext5PDFView view = new SwitchgearBomListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("switchgearBomList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadSwitchgearBomList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadSwitchgearBomList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadSwitchgearBomList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("SwitchgearBom Controller ajaxUploadSwitchgearBomList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadSwitchgearBomListByFile(files[i]);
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
	
	
	public int uploadSwitchgearBomListByFile(MultipartFile file) {
		logger.info("uploadswitchgearBomListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("SwitchgearBomController ajaxUpload SwitchgearBom List.ef- is not empty ,file name:"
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
					logger.debug("uploadswitchgearBomListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						SwitchgearBom switchgearBom = new SwitchgearBom();
						switchgearBom.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						switchgearBom.setNameEn(getCellFormatValue(row
								.getCell(1)));
						switchgearBom.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//switchgearBom.setEmail(getCellFormatValue(row.getCell(3)));
						switchgearBom.setUpdateDatetime(new Date());
						switchgearBom.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(switchgearBom.getCode())
								&& ! StringUtils.isBlank(switchgearBom.getNameCn())
								&& ! StringUtils.isBlank(switchgearBom.getNameEn())) {

							System.out.println("switchgearBom:" + switchgearBom.toString());
							switchgearBomService.addSwitchgearBom(switchgearBom);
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

	
    
   @RequestMapping(value = "/switchgearBomEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditSwitchgearBom(HttpServletRequest request) {
		System.out.println("SwitchgearBom controller :switchgearBomEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/sw/switchgearBomEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			SwitchgearBom switchgearBom = new SwitchgearBom();
			mv.addObject("switchgearBom",switchgearBom);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  SwitchgearBom switchgearBom = switchgearBomService.getById(id);
		  mv.addObject("switchgearBom",switchgearBom);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/switchgearBomCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditSwitchgearBomCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/sw/switchgearBomEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		SwitchgearBom switchgearBom = switchgearBomService.getById(id);
		switchgearBom.setId(0);
		mv.addObject("switchgearBom",switchgearBom);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveSwitchgearBomDetail.ef")
    @ResponseBody 
    public String   ajaxSaveSwitchgearBomDetail(@Valid   SwitchgearBom switchgearBom,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update SwitchgearBom  to update :="+switchgearBom.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "switchgearBom."+fieldError.getField()+"."+fieldError.getCode();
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
    	     switchgearBom.setUpdateBy(user.getUserCode());
    	     Result validateResult=switchgearBomService.validateUpdate(switchgearBom);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( switchgearBom.getId()<=0){
             
        	  switchgearBom.setCreateBy(user.getUserCode());
        	  
              Result result=switchgearBomService.addSwitchgearBom(switchgearBom);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			SwitchgearBom switchgearBomEdit= (SwitchgearBom)( switchgearBomService.getById(switchgearBom.getId()));
			String createByOrginal= switchgearBomEdit.getCreateBy();
			Date   creteDatetimeOrginal= switchgearBomEdit.getCreateDatetime();
			if(switchgearBomEdit.getVersion()!=switchgearBom.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          switchgearBomEdit.setId(switchgearBom.getId());
       	          switchgearBomEdit.setCode(switchgearBom.getCode());
       	          switchgearBomEdit.setNameCn(switchgearBom.getNameCn());
       	          switchgearBomEdit.setNameEn(switchgearBom.getNameEn());
       	          switchgearBomEdit.setCreateBy(switchgearBom.getCreateBy());
       	          switchgearBomEdit.setUpdateBy(switchgearBom.getUpdateBy());
       	          switchgearBomEdit.setCreateDatetime(switchgearBom.getCreateDatetime());
       	          switchgearBomEdit.setUpdateDatetime(switchgearBom.getUpdateDatetime());
       	          switchgearBomEdit.setVersion(switchgearBom.getVersion());
       	          switchgearBomEdit.setCabinetSerial(switchgearBom.getCabinetSerial());
       	          switchgearBomEdit.setCabinetId(switchgearBom.getCabinetId());
       	          switchgearBomEdit.setWbs(switchgearBom.getWbs());
       	          switchgearBomEdit.setRootMaterialNo(switchgearBom.getRootMaterialNo());
       	          switchgearBomEdit.setRootMaterialName(switchgearBom.getRootMaterialName());
       	          switchgearBomEdit.setCount(switchgearBom.getCount());
       	          switchgearBomEdit.setRootSchematicNo(switchgearBom.getRootSchematicNo());
       	          switchgearBomEdit.setMaterialCoding(switchgearBom.getMaterialCoding());
       	          switchgearBomEdit.setMaterialName(switchgearBom.getMaterialName());
       	          switchgearBomEdit.setConsumQuato(switchgearBom.getConsumQuato());
       	          switchgearBomEdit.setDrawerCabNo(switchgearBom.getDrawerCabNo());
       	          switchgearBomEdit.setMaterialModel(switchgearBom.getMaterialModel());
       	          switchgearBomEdit.setBlueprint(switchgearBom.getBlueprint());
       	          switchgearBomEdit.setRemarks(switchgearBom.getRemarks());
       	          switchgearBomEdit.setProductId(switchgearBom.getProductId());
       	          switchgearBomEdit.setMaterialUnit(switchgearBom.getMaterialUnit());
       	          switchgearBomEdit.setInshort(switchgearBom.getInshort());
       	          switchgearBomEdit.setSeqIndex(switchgearBom.getSeqIndex());
       	          switchgearBomEdit.setBomLevel(switchgearBom.getBomLevel());
			
			//switchgearBomEdit.setCode(switchgearBom.getCode());
			//switchgearBomEdit.setNameCn(switchgearBom.getNameCn());
			//switchgearBomEdit.setNameEn(switchgearBom.getNameEn());
			
			switchgearBomEdit.increaseVersion();
			switchgearBomEdit.setUpdateDatetime(new Date());
			switchgearBomEdit.setUpdateBy(user.getUserCode());
			
			switchgearBomEdit.setCreateBy(createByOrginal);
			switchgearBomEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= switchgearBomService.updateSwitchgearBom( switchgearBomEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    @Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchService;
    @RequestMapping(value = "/getBomPageBySerialcode.ef")
	@ResponseBody
	public PaginationSupport getBomPageByPlanCabinetSerialcode(
			HttpServletRequest request) {
		logger.info("switchBom Controller ajaxSearch CabinetBom List----");
		String serialCode=request.getParameter("serialCode");
		logger.debug("serialCode="+ serialCode);
		
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 200;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}
		if(!StringUtils.isBlank(orderProperty)) {
			orderProperty="code";
		}
		if(!StringUtils.isBlank(orderAsc)) {
			orderAsc="ASC";
		}
        ProductPlanSwitchgear product= productPlanSwitchService.findByCode(serialCode);
        int productId=-1;
        if(product!=null) {
           	productId= product.getId();
        }
		/*PaginationSupport page = cabinetBomService.findBomCombindToPage(
				Integer.valueOf(planCabinetId).intValue(),
				startIndex, rowsPerPage, orderProperty, orderAsc);*/
        
        PaginationSupport page = switchgearBomService.findBomCombindToPageForWorker(
				Integer.valueOf(productId).intValue(),
				startIndex, rowsPerPage, orderProperty, orderAsc);
		logger.debug("total records:" + page.getTotalCount());
		//List retList = page.getItems();
		// return retList;
		return page;

	}
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
