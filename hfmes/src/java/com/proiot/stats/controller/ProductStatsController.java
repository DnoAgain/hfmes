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
import com.proiot.process.domain.ProductWorking;
import com.proiot.process.domain.ProductWorkingParts;
import com.proiot.process.service.impl.ProductWorkingPartsServiceImpl;
import com.proiot.process.service.impl.ProductWorkingServiceImpl;
import com.proiot.product.domain.LoadProduct;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.bas.domain.Breaker;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.service.impl.ProductlineServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.service.ProductPlanService;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.product.view.ProductPlanListExcelView;
import com.proiot.product.view.ProductPlanListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/stats")
public class ProductStatsController extends BaseController {
	@Autowired
	private ProductPlanServiceImpl productPlanService;
	
	@Autowired
	private FactoryServiceImpl factoryService;
	
	@Autowired
	private ProductlineServiceImpl productlineService;
	
	
	
	@Autowired
	private ProductPlanDetailOutputServiceImpl productPlanDetailOutputService;
	
	@Autowired
	private LoadProductServiceImpl  loadProductService;
	
	
	@Autowired
	private ProductWorkingServiceImpl productWorkingService;
	
	
	@Autowired
	ProductWorkingPartsServiceImpl productWorkingPartsServiceImpl;

	@PostConstruct
	public void register() {
		logger.debug("ProductPlanController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductPlanController will destory");
	}
   
	@RequestMapping(value = "/productStats.ef")
	@ResponseBody 
	public ModelAndView productStats() {
	    ModelAndView mv = new ModelAndView("stats/productStatsList");	 
	    List<Factory> factoryList = factoryService.getAllFactoryList();
	    mv.addObject("factoryList", factoryList);
	    return mv;
		//return "product/productPlanList";
	}
	
	
	@RequestMapping(value = "/dayProductReport.ef")
	@ResponseBody 
	public ModelAndView dayProudctReport() {
	    ModelAndView mv = new ModelAndView("stats/dayProductReportList");	 
	    List<Factory> factoryList = factoryService.getAllFactoryList();
	    mv.addObject("factoryList", factoryList);
	    return mv;
		//return "product/productPlanList";
	}
	
	@RequestMapping(value = "/searchTodayProductReport.ef")
	@ResponseBody
	public PaginationSupport searchTodayProductReport(HttpServletRequest request) {
		logger.info("searchTodayProductReport---"+request.getParameter("proudctDate"));
        String productDate= request.getParameter("productDate");
		
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");

		

		int startIndex = 0;
		int rowsPerPage = 100;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = productPlanDetailOutputService.getDayProductByLocalSQL(productDate, startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		//List retList = page.getItems();
		// return retList;
		return page;

	}
	
	@RequestMapping(value = "/startLocation.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("process/startLocation");	    
	    return mv;
		//return "product/productPlanList";
	}

	
	
	

	
	
	
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
   
    
    
}