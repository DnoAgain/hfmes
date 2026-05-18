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
import com.proiot.process.domain.WorkstationProduct;
import com.proiot.bas.domain.AlarmCode;
import com.proiot.bas.domain.AlarmError;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.Productline;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.AlarmCodeServiceImpl;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.bas.service.impl.ProductlineServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.domain.PlineStatus;
import com.proiot.plc.service.impl.PlineStatusServiceImpl;
import com.proiot.process.service.WorkstationProductService;
import com.proiot.process.service.impl.VstationServiceImpl;
import com.proiot.process.service.impl.WorkstationProductServiceImpl;
import com.proiot.process.view.WorkstationProductListExcelView;
import com.proiot.process.view.WorkstationProductListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class ProductlineOverviewController extends BaseController {
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	
	@Autowired
	private FactoryServiceImpl factoryService;
	@PostConstruct
	public void register() {
		logger.debug("ProductlineOverviewController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductlineOverviewController will destory");
	}

	@RequestMapping(value = "/productlineoverview1.ef")
	@ResponseBody 
	public ModelAndView startPage1() {
	    ModelAndView mv = new ModelAndView("process/poverview");
	    List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		mv.addObject("factoryList",factoryList);
		List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
		//List<ProductlineWorkstation> wks= getMockStations();
		mv.addObject("workstations",getDisplayList(wks));
	    return mv;
		//return "process/workstationProductList";
	}
	
	@Autowired
	VstationServiceImpl vstationService;
	@RequestMapping(value = "/productlineoverview.ef")
	@ResponseBody 
	public ModelAndView startPline() {
	    ModelAndView mv = new ModelAndView("pcs/pline");
	    List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		mv.addObject("factoryList",factoryList);
		List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
		vstationService.updateStationsStatus();
		mv.addObject("workstations",getDisplayList(wks));
	    return mv;
		
	}
	@Autowired
	PlineStatusServiceImpl plineStatusService;
	@RequestMapping(value = "/productlinecontrol.ef")
	@ResponseBody 
	public ModelAndView startPlineMove(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("pcs/plinecontrol");
	    List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		mv.addObject("factoryList",factoryList);
		List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
		vstationService.updateStationsStatus();
		mv.addObject("workstations",getDisplayList(wks));
		PlineStatus plineStatus= plineStatusService.getById(1);
		System.out.println("plineStatus agv1 current pos ="+plineStatus.getAgv1Currentpos());
		mv.addObject("plineStatus",plineStatus);
		ArrayList<AlarmError> errorlist= getErrors(plineStatus);
		mv.addObject("errors",errorlist);
		
		 String clientIP= request.getRemoteAddr();
		 ProductlineWorkstation wk= productlineWorkstationService.getWorkstationByComputerIP(clientIP);
		 if(wk!=null) {
			 mv.addObject("currentStationMac",wk.getMacAddr());
		 }
		 
	    return mv;
		
	}
	public ArrayList<AlarmError> getErrors(PlineStatus plineStatus){
		ArrayList<AlarmError>  list =new ArrayList<AlarmError> ();
		if(plineStatus.getErr1()>0) {
			 System.out.println("pline get err1>0="+plineStatus.getErr1());
			 list.add(getError(plineStatus.getErr1()));
		}
		if(plineStatus.getErr2()>0) {
			 list.add(getError(plineStatus.getErr2()));
		}
		if(plineStatus.getErr3()>0) {
			 list.add(getError(plineStatus.getErr3()));
		}
		if(plineStatus.getErr4()>0) {
			 list.add(getError(plineStatus.getErr4()));
		}
		if(plineStatus.getErr5()>0) {
			 list.add(getError(plineStatus.getErr5()));
		}
		return  list;
	}
	@Autowired
	AlarmCodeServiceImpl alarmCodeService;
	public AlarmError getError(int errid) {
		System.out.println("getError="+errid);
		 AlarmCode item= alarmCodeService.getById(errid);
		 if(item==null) {
			 return  null;
		 }
		 AlarmError error= new AlarmError();
		 error.setCode(item.getCode());
		 error.setDesc(item.getNameCn());
		 error.setReason(item.getAlarmReason());
		 error.setSolution(item.getAlarmSolution());
		 return error;
	}
	
	private List<ProductlineWorkstation> getMockStations() {
		ArrayList<ProductlineWorkstation> list=new ArrayList<ProductlineWorkstation>();
		return  list;
	}

	private Object getDisplayList(List<ProductlineWorkstation> wks) {
		ProductlineWorkstation empty= new ProductlineWorkstation();
		empty.setMacAddr(-1);
		List<ProductlineWorkstation> wklist=new ArrayList<ProductlineWorkstation>();
		wklist.add(wks.get(0));
		wklist.add(wks.get(1));
		wklist.add(wks.get(2));
		wklist.add(wks.get(3));
		wklist.add(wks.get(4));
		//wklist.add(empty);
		wklist.add(wks.get(5));
		
		wklist.add(wks.get(6));
		wklist.add(wks.get(7));
		wklist.add(wks.get(8));
		wklist.add(wks.get(9));
		wklist.add(wks.get(10));
		wklist.add(wks.get(11));
		wklist.add(wks.get(12));
		wklist.add(wks.get(13));
		//wklist.add(empty);
		//wklist.add(wks.get(22));
		wklist.add(wks.get(14));
		
//		wklist.add(empty);
//		wklist.add(empty);
		wklist.add(wks.get(15));
		wklist.add(wks.get(16));
//		wklist.add(wks.get(15));
//		wklist.add(wks.get(16));
//		wklist.add(wks.get(17));
//		wklist.add(empty);
//		wklist.add(empty);
//		wklist.add(empty);
		wklist.add(wks.get(17));
		wklist.add(wks.get(18));
		wklist.add(wks.get(19));
		
		wklist.add(wks.get(20));
		wklist.add(wks.get(21));
		//wklist.add(wks.get(18));
		
		wklist.add(wks.get(22));
		wklist.add(wks.get(23));
//		wklist.add(wks.get(24));
//		wklist.add(wks.get(25));
//		wklist.add(wks.get(26));
//		wklist.add(wks.get(27));
//		wklist.add(wks.get(28));
//		wklist.add(wks.get(29));
		
		
		
		return wklist;
	}
	

	
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
