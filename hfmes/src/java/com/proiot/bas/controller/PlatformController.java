package com.proiot.bas.controller;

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
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.Platform;
import com.proiot.bas.domain.Productline;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.bas.service.PlatformService;
import com.proiot.bas.service.impl.PlatformServiceImpl;
import com.proiot.bas.service.impl.ProductlineServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.view.PlatformListExcelView;
import com.proiot.bas.view.PlatformListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/bas")
public class PlatformController extends BaseController {
	@Autowired
	private PlatformServiceImpl platformService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	@Autowired
	private FactoryServiceImpl factoryService;
	
	@Autowired
	private ProductlineServiceImpl  productlineService;

	@PostConstruct
	public void register() {
		logger.debug("PlatformController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end PlatformController will destory");
	}

	@RequestMapping(value = "/platformList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("bas/platformList");
	    return mv;
		//return "bas/platformList";
	}

	@RequestMapping(value = "/ajaxSearchPlatformList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchPlatformList(
			HttpServletRequest request) {
		logger.info("Platform Controller ajaxSearch Platform List----");

		
		String code = request.getParameter("code");
		String platformType=request.getParameter("platformType");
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

		PaginationSupport page = platformService.findLikeCombindToPage(
				code, platformType,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	

	

	@RequestMapping(value = "/exportPlatformListToExcel.ef")
	public ModelAndView exportPlatformListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportPlatformListToExcel  rowsPerPageStr:"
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

		List retList = platformService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		PlatformListExcelView view = new PlatformListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("platformList", retList);
		md.setView(view);
		return md;
	}

	

	
   @RequestMapping(value = "/platformEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditPlatform(HttpServletRequest request) {
		System.out.println("Platform controller :platformEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/bas/platformEdit");
		String idStr=  request.getParameter("id"); 
		List<Factory> factoryList=factoryService.getAllFactoryListForAddWorkstation();
		mv.addObject("factoryList",factoryList);
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Platform platform = new Platform();
			platform.setPlatformLength(4000);
			platform.setPlatformWidth(800);
			mv.addObject("platform",platform);
			List<Productline> productlineList= productlineService.getProductlinesByFactory(factoryList.get(0).getCode());
			mv.addObject("productlineList",productlineList);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Platform platform = platformService.getById(id);
		  List productlineList= productlineService.getProductlinesByFactory(platform.getFactoryCode());
		  mv.addObject("platform",platform);
		}
		mv.addObject("platformTypeList",basDictDataService.getDataListByTypeCode("PLATFORM_TYPE"));
		
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSavePlatformDetail.ef")
    @ResponseBody 
    public String   ajaxSavePlatformDetail(@Valid   Platform platform,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Platform  to update :="+platform.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "platform."+fieldError.getField()+"."+fieldError.getCode();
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
    	     platform.setUpdateBy(user.getUserCode());
    	     Result validateResult=platformService.validateUpdate(platform);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( platform.getId()<=0){
             
        	  platform.setCreateBy(user.getUserCode());
        	  
              Result result=platformService.addPlatform(platform);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Platform platformEdit= (Platform)( platformService.getById(platform.getId()));
			String createByOrginal= platformEdit.getCreateBy();
			Date   creteDatetimeOrginal= platformEdit.getCreateDatetime();
			if(platformEdit.getVersion()!=platform.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          platformEdit.setId(platform.getId());
       	          platformEdit.setNameCn(platform.getNameCn());
       	          platformEdit.setNameEn(platform.getNameEn());
       	          platformEdit.setCreateBy(platform.getCreateBy());
       	          platformEdit.setUpdateBy(platform.getUpdateBy());
       	          platformEdit.setCreateDatetime(platform.getCreateDatetime());
       	          platformEdit.setUpdateDatetime(platform.getUpdateDatetime());
       	          platformEdit.setCode(platform.getCode());
       	          platformEdit.setVersion(platform.getVersion());
       	          platformEdit.setIsActive(platform.getIsActive());
       	          platformEdit.setProductlineCode(platform.getProductlineCode());
       	          platformEdit.setFactoryCode(platform.getFactoryCode());
       	          platformEdit.setPlatformLength(platform.getPlatformLength());
       	          platformEdit.setPlatformType(platform.getPlatformType());
       	          platformEdit.setPlatformWidth(platform.getPlatformWidth());
       	          platformEdit.setSerialNum(platform.getSerialNum());
			
			//platformEdit.setCode(platform.getCode());
			//platformEdit.setNameCn(platform.getNameCn());
			//platformEdit.setNameEn(platform.getNameEn());
			
			platformEdit.increaseVersion();
			platformEdit.setUpdateDatetime(new Date());
			platformEdit.setUpdateBy(user.getUserCode());
			
			platformEdit.setCreateBy(createByOrginal);
			platformEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= platformService.updatePlatform( platformEdit);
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
