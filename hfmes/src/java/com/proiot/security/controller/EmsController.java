package com.proiot.security.controller;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.security.domain.EMS;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.User;
import com.proiot.security.service.UserService;
import com.proiot.security.service.impl.EmsServiceImpl;
import com.proiot.security.service.impl.OrganizationServiceImpl;
import com.proiot.security.service.impl.UserServiceImpl;
import com.proiot.security.view.EmsListExcelView;
import com.proiot.security.view.EmsListItext5PDFView;
import com.proiot.security.view.OrganizationListExcelView;
import com.proiot.security.view.OrganizationListItext5PDFView;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/security")
public class EmsController extends BaseController {
	@Autowired
	private EmsServiceImpl emsService;

	@PostConstruct
	public void register() {
		logger.debug("EMSController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end emsController will destory");
	}

	@RequestMapping(value = "/emsList.ef")
	public String startPage() {
		return "security/emsList";
	}

	@RequestMapping(value = "/ajaxSearchEmsList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchEmsList(
			HttpServletRequest request) {
		logger.info("EMS Controller ajaxSearch EMS List----");

		String organziationNameEn = request.getParameter("organizationNameEn");
		String organziationNameCn = request.getParameter("organizationNameCn");
		String organizationCode = request.getParameter("organizationCode");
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

		PaginationSupport page = emsService.findLikeCombindToPage(
				organizationCode, organziationNameCn, organziationNameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateEms.ef")
	@ResponseBody
	public String ajaxUpdateEms(HttpServletRequest request) {
		System.out.println("Ems Controller : single ajaxUpdate.ef ");
		String organizationNameEn = request.getParameter("nameEn");
		String organizationNameCn = request.getParameter("nameCn");
		String organizationCode = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int organizationId = Integer.valueOf(request.getParameter("id"))
					.intValue();
			EMS organization = (EMS) (emsService
					.getById(organizationId));

			organization.setCode(organizationCode);
			organization.setNameCn(organizationNameCn);
			organization.setNameEn(organizationNameEn);
			organization.setEmail(email);

			organization.increaseVersion();
			organization.setUpdateDatetime(new Date());
			emsService.updateEms(organization);
			logger.debug("updateorganization organizationNameCn="
					+ organizationNameCn + ",organizationNameEn="
					+ organizationNameEn + ",version="
					+ organization.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			EMS organization = new EMS();

			organization.setCode(organizationCode);
			organization.setNameCn(organizationNameCn);
			organization.setNameEn(organizationNameEn);
			organization.setEmail(email);
			organization.setVersion(1);
			organization.setUpdateDatetime(new Date());
			organization.setCreateDatetime(new Date());
			emsService.addEms(organization);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteEmses.ef")
	@ResponseBody
	public String ajaxDeleteEmsed(HttpServletRequest request) {
		System.out
				.println("ems controller :ajaxDelete emses.ef ");
		String organizationIdStr = request.getParameter("organizationId");
		String[] organizationIdStrs = StringUtils.split(organizationIdStr, ",");
		for (int i = 0; i < organizationIdStrs.length; i++) {
			System.out
					.println("organization controller :start delete rows  data organization:"
							+ organizationIdStrs[i]);
			int organizationId = Integer.valueOf(organizationIdStrs[i])
					.intValue();
			emsService.deleteEms(organizationId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportEmsListToExcel.ef")
	public ModelAndView exportOrganizationListToExcel(HttpServletRequest request) {
		String organizationNameEn = request.getParameter("organizationNameEn");
		String organizationNameCn = request.getParameter("organizationNameCn");
		String organizationCode = request.getParameter("organizationCode");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportOrganizationListToExcel  rowsPerPageStr:"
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

		List retList = emsService
				.findAllData(organizationCode, organizationNameCn,
						organizationNameEn, orderProperty, orderAsc);

		// return retList;
		EmsListExcelView view = new EmsListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("emsList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportEmsListToPDF.ef")
	public ModelAndView exportOrganizationListToPDF(HttpServletRequest request) {
		String organizationNameEn = request.getParameter("organizationNameEn");
		String organizationNameCn = request.getParameter("organizationNameCn");
		String organizationCode = request.getParameter("organizationCode");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportEmsListToPDF   rowsPerPageStr:"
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

		List retList = emsService
				.findAllData(organizationCode, organizationNameCn,
						organizationNameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
		EmsListItext5PDFView view = new EmsListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("emsList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportEmsCurrentListToExcel.ef")
	public ModelAndView exportOrganizationCurrentListToExcel(
			HttpServletRequest request) {
		String organziationNameEn = request.getParameter("organizationNameEn");
		String organziationNameCn = request.getParameter("organizationNameCn");
		String organizationCode = request.getParameter("organizationCode");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportOrganization current page  rowsPerPageStr:"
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

		PaginationSupport page = emsService.findLikeCombindToPage(
				organizationCode, organziationNameCn, organziationNameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("emsList", page.getItems());
		md.setView(new EmsListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportEmsCurrentListToPDF.ef")
	public ModelAndView exportOrganizationCurrentListToPDF(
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
		
		String organziationNameEn = request.getParameter("organizationNameEn");
		String organziationNameCn = request.getParameter("organizationNameCn");
		String organizationCode = request.getParameter("organizationCode");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out
				.println(" exportOrganizationCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = emsService.findLikeCombindToPage(
				organizationCode, organziationNameCn, organziationNameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		EmsListItext5PDFView view = new EmsListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("emsList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadOrganizationList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadEmsList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadOrganizationList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Ems Controller ajaxUploadEmsList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadOrganizationListByFile(files[i]);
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
	
	
	public int uploadOrganizationListByFile(MultipartFile file) {
		logger.info("uploadOrganizationListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("EmsController ajaxUpload Ems List.ef- is not empty ,file name:"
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
					logger.debug("uploadOrganizationListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						EMS org = new EMS();
						org.setCode(getCellFormatValue(row
								.getCell(0)));
						org.setNameEn(getCellFormatValue(row
								.getCell(1)));
						org.setNameCn(getCellFormatValue(row
								.getCell(2)));
						org.setEmail(getCellFormatValue(row.getCell(3)));
						org.setUpdateDatetime(new Date());
						org.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(org.getCode())
								&& ! StringUtils.isBlank(org.getNameCn())
								&& ! StringUtils.isBlank(org.getNameEn())) {

							System.out.println("org:" + org.toString());
							emsService.addEms(org);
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

	
}
