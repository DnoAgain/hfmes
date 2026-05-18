package com.proiot.swprocess.controller;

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
import com.proiot.swprocess.domain.ProductSeqflow;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.domain.ProductPlanRouter;
import com.proiot.product.service.impl.ProductPlanRouterServiceImpl;
import com.proiot.swprocess.service.ProductSeqflowService;
import com.proiot.swprocess.service.impl.ProductSeqflowServiceImpl;
import com.proiot.bas.domain.BasDictData;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.swprocess.view.ProductSeqflowListExcelView;
import com.proiot.swprocess.view.ProductSeqflowListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/swprocess")
public class RouterSeqflowController extends BaseController {
	@Autowired
	private ProductSeqflowServiceImpl productSeqflowService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
    @Autowired
    public ProductPlanRouterServiceImpl routerService;
	
	@RequestMapping(value = "/getRouterSnForOnline.ef")
	@ResponseBody
	public  String getRouterForonline(HttpServletRequest request ) {
		  String sn=request.getParameter("productRouterSn");
		  if(StringUtils.isBlank(sn)) {
			  Result result= new Result(Result.NoDataFound);
		        result.setMessage(result.getResultCode());
	      	  return com.alibaba.fastjson.JSON.toJSONString(result);   
		  }
		  sn=sn.toUpperCase();
		  sn=sn.trim();
		  ProductPlanRouter item=routerService.findByCode(sn);
		  if(item==null) {
			  Result result= new Result(Result.NoDataFound);
		        result.setMessage(result.getResultCode());
	      	  return com.alibaba.fastjson.JSON.toJSONString(result);   
		  }
		  Result result= new Result(Result.Success);
	        result.setMessage(result.getResultCode());
	        result.setSimpleObject(item);
      	return com.alibaba.fastjson.JSON.toJSONString(result);   
	}
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
