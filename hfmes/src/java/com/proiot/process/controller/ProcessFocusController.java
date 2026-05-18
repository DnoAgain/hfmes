package com.proiot.process.controller;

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
import com.proiot.process.domain.ProcessLatest;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.process.service.ProcessLatestService;
import com.proiot.process.service.impl.ProcessLatestServiceImpl;
import com.proiot.process.view.ProcessLatestListExcelView;
import com.proiot.process.view.ProcessLatestListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class ProcessFocusController extends BaseController {
	@Autowired
	private ProcessLatestServiceImpl processLatestService;

	@PostConstruct
	public void register() {
		logger.debug("ProcessLatestController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProcessLatestController will destory");
	}

	@RequestMapping(value = "/ishoeFocus.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/ishoeFocus");
	    return mv;
		//return "process/processLatestList";
	}

	
	@RequestMapping(value = "/ishoeFocus.ad")
	@ResponseBody 
	public ModelAndView ishoefocus() {
	    ModelAndView mv = new ModelAndView("process/ishoeFocus");
	    return mv;
		//return "process/processLatestList";
	}
	
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
 
    
    @RequestMapping(value = "/getAllProductDataLatest.ef")
	@ResponseBody
	public String   getAllProductDataLatestAd(
			HttpServletRequest request) {
    	
    	String  agent = request.getHeader("User-Agent");
		System.out.println("ProcessRecord Controller getAllProductDataLatest----" +agent);
		
        
		List list= processLatestService.getAllProductDataLatest();
		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;
		//return list;

	}
	
	@RequestMapping(value = "/getAllStatusDataLatest.ef")
	@ResponseBody
	public String  getAllStatusDataLatest(
			HttpServletRequest request) {
		logger.info("ProcessRecord Controller getAllProductDataLatest----");
        
		List list= processLatestService.getAllStatusDataLatest();

		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;

	}
	
	@RequestMapping(value = "/getAllWarnDataLatest.ef")
	@ResponseBody
	public String  getAllWarnDataLatest(
			HttpServletRequest request) {
		logger.info("ProcessRecord Controller getAllProductDataLatest----");
        
		List list= processLatestService.getAllWarnDataLatest();

		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;

	}
	
	
	@RequestMapping(value = "/getAllFaultDataLatest.ef")
	@ResponseBody
	public String  getAllFaultDataLatest(
			HttpServletRequest request) {
		logger.info("ProcessRecord Controller getAllProductDataLatest----");
        
		List list= processLatestService.getAllFaultDataLatest();

		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;
	}
	
	@RequestMapping(value = "/getAllOvensLatest.ef")
	@ResponseBody
	public String  getAllOvensLatest(
			HttpServletRequest request) {
		logger.info("ProcessRecord Controller getAllOvensLatest----");
        
		List list= processLatestService.getAllOvensLatest();

		return com.alibaba.fastjson.JSON.toJSONString(list);
		//return list;

	}
	
   /****下发设备控制参数,不需要权限验证****/
	@RequestMapping(value = "/setOperationCommand.ef")
	@ResponseBody
	public String  setOperation(
			HttpServletRequest request) {
		logger.info("ProcessRecord Controller setCommand.ef----");
		String  deviceCode= request.getParameter("deviceCode");
		//***ILP_OPERATION_CODE **/
		String  parameterCode= request.getParameter("parameterCode");
		String  commandParameters= request.getParameter("commandParameters");
		
		System.out.println("setOperationCommand deviceCode="+deviceCode+",parameterCode="+parameterCode+",textValue="+commandParameters);
		//ProcessLatest operateCommand = new ProcessLatest();
		ProcessLatest operateCommand =  (ProcessLatest) (processLatestService
				.getByDeviceCodeAndParameterCode(deviceCode, "ILP_OPERATION_CODE"));
		if(operateCommand==null)return "";
		SimpleDateFormat myFmt2=new SimpleDateFormat("yyyyMMddHHmmss");
		String datestr= myFmt2.format(new Date());
		operateCommand.setCode(deviceCode+"_"+parameterCode+"_"+datestr);
		//operateCommand.setDeviceCode(deviceCode);
		//operateCommand.setParameterCode(parameterCode);
		operateCommand.setDigitalValue(1);/***new command ***/
		operateCommand.setTextValue(commandParameters);
		Result result= processLatestService.updateProcessLatest(operateCommand);
		return com.alibaba.fastjson.JSON.toJSONString(result);
		//return list;

	}
	
	
	
    
    
}
