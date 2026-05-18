package com.proiot.stats.controller;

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
import com.proiot.process.domain.ProductWorkingHistory;
import com.proiot.process.domain.ProductWorkingParts;
import com.proiot.process.service.impl.ProductTimerecordServiceImpl;
import com.proiot.process.service.impl.ProductWorkingHistoryServiceImpl;
import com.proiot.process.service.impl.ProductWorkingPartsServiceImpl;
import com.proiot.process.service.impl.ProductWorkingServiceImpl;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.service.ProductPlanDetailOutputService;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.product.view.ProductPlanDetailOutputListExcelView;
import com.proiot.product.view.ProductPlanDetailOutputListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/stats")
public class WorkstationStatsController extends BaseController {
	@Autowired
	private ProductPlanDetailOutputServiceImpl productPlanDetailOutputService;
	
	@Autowired
	private ProductWorkingServiceImpl productWorkingService;
	
	@Autowired
	private ProductWorkingPartsServiceImpl productWorkingPartsServiceImpl;
	
	
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	
	@Autowired
	private ProductWorkingHistoryServiceImpl productWorkingHistoryService;
	
	@Autowired
	private ProductTimerecordServiceImpl productTimerecordService;
	
	@Autowired
	private FactoryServiceImpl factoryService;
	
	@PostConstruct
	public void register() {
		logger.debug("ProductPlanDetailOutputController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductPlanDetailOutputController will destory");
	}
	
	
	

	@RequestMapping(value = "/workstationStats.ef")
	@ResponseBody 
	public ModelAndView startPage() {
		
	    ModelAndView mv = new ModelAndView("stats/workstationStatsList");
	    List<Factory> factoryList = factoryService.getAllFactoryList();
	    mv.addObject("factoryList", factoryList);
	    
	    return mv;
	}
	
	@RequestMapping(value = "/ajaxSearchWorkstationStats.ef")
	@ResponseBody 
	public PaginationSupport ajaxSearchWorkstationStats(HttpServletRequest request) {
		
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String workstationCode=request.getParameter("workstationCode");
		String startDate=request.getParameter("startDate");
		String endDate=request.getParameter("endDate");
		String productlineCode=request.getParameter("productlineCode");
		
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}
		PaginationSupport page = productTimerecordService.findLikeCombindToPageForWorkstationStats(startIndex, rowsPerPage,
				workstationCode,startDate,endDate,productlineCode);
	    return page;
	}
	
	
    
	
	
	
	

	

	

    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    

	
    
}
