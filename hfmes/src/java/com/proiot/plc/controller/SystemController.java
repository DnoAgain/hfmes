package com.proiot.plc.controller;

import java.io.File;
import java.io.IOException;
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
import com.proiot.plc.domain.PlcAskplatform;
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.domain.Plctask;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.service.PlcAskplatformService;
import com.proiot.plc.service.impl.PlcAskplatformServiceImpl;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.plc.view.PlcAskplatformListExcelView;
import com.proiot.plc.view.PlcAskplatformListItext5PDFView;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.rgv.domain.Movetask;
import com.proiot.rgv.service.impl.MovetaskServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/plc")
public class SystemController extends BaseController {
	@Autowired
	private PlcAskplatformServiceImpl plcAskplatformService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("PlcAskplatformController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end PlcAskplatformController will destory");
	}

	

	@RequestMapping(value = "/confirmBackup.ef")
	@ResponseBody
	public String confirmBackup(HttpServletRequest request) {
		try {
			System.out.println("run d:/pcs/autoBackup.bat ");
			Process proc= Runtime.getRuntime().exec("d:/pcs/autoBackup.bat");
			try {
				 StreamGobbler errorGobbler = new StreamGobbler(proc.getErrorStream(), "Error");           
                 StreamGobbler outputGobbler = new StreamGobbler(proc.getInputStream(), "Output");
                 errorGobbler.start();
                 outputGobbler.start();
				proc.waitFor();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}


       
       
    
    
    
}
