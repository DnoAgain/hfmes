package com.proiot.switchgear.controller;

import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.StringTokenizer;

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
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.domain.Sroute;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.print.GenSnPrint;
import com.proiot.print.PrintZPL;
import com.proiot.print.TPPPrintService;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.switchgear.service.ProductPlanSwitchgearService;
import com.proiot.switchgear.service.impl.ProductBomServiceImpl;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.switchgear.service.impl.SrouteServiceImpl;
import com.proiot.bas.domain.BasDictType;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.switchgear.view.ProductPlanSwitchgearListExcelView;
import com.proiot.switchgear.view.ProductPlanSwitchgearListItext5PDFView;
import com.proiot.swprocess.domain.ProductSeqflow;
import com.proiot.swprocess.service.impl.ProductSeqflowServiceImpl;
import com.proiot.swprocess.view.ProductSeqflowExcelView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/switch")
public class ProductPlanSwitchgearController extends BaseController {
	@Autowired
	private ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductPlanSwitchgearController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductPlanSwitchgearController will destory");
	}

	@RequestMapping(value = "/productPlanSwitchgearList.ef")
	@ResponseBody
	public ModelAndView startPage() {
		ModelAndView mv = new ModelAndView("sw/productPlanSwitchgearList");
		return mv;
		// return "switch/productPlanSwitchgearList";
	}

	@RequestMapping(value = "/switchgearListExport.ef")
	@ResponseBody
	public ModelAndView exportHistory() {
		ModelAndView mv = new ModelAndView("sw/exportHistory");
		return mv;
		// return "switch/productPlanSwitchgearList";
	}

	@RequestMapping(value = "/ajaxSearchProductPlanSwitchgearList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductPlanSwitchgearList(HttpServletRequest request) {
		logger.info("ProductPlanSwitchgear Controller ajaxSearch ProductPlanSwitchgear List----");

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

		PaginationSupport page = productPlanSwitchgearService.findLikeCombindToPage(code, nameCn, nameEn, startIndex,
				rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxSearchProductPlanSwitchgearList2.ef")
	@ResponseBody
	public PaginationSupport findSwitchPage(HttpServletRequest request) {

		String wbs = request.getParameter("wbs");
		String category = request.getParameter("category");
		String combineType = request.getParameter("combineType");
		String status = request.getParameter("status");
		String code = request.getParameter("code");
		String startDate = request.getParameter("startDate");
		String endDate = request.getParameter("endDate");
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
		if (StringUtils.isNotBlank(wbs)) {
			wbs = wbs.toUpperCase();
			System.out.print("search wbs1=" + wbs);

		}
		if (StringUtils.isNotBlank(code)) {
			code = code.toUpperCase();

		}

		PaginationSupport page = productPlanSwitchgearService.findSwitchPage(code, wbs, category, combineType, status,
				startDate, endDate, startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@Autowired
	ProductPlanServiceImpl productPlanService;

	@RequestMapping(value = "/getProductPlanDetailByWbs.ef")
	@ResponseBody
	public ModelAndView getProductPlanDetailByWbs(HttpServletRequest request) {
		// System.out.println("getProductPlanDetailByWbs in control");
		ModelAndView mv = new ModelAndView("sw/productPlanSwDetailList");
		String planCode = request.getParameter("planCode");
		ProductPlan productplan = productPlanService.findByCode(planCode);
		int status = productplan.getStatus();

		mv.addObject("status", status);
		mv.addObject("planCode", planCode);
		// System.out.println("switch getProductPlanDetailBycode planCode="+planCode);
		return mv;
	}

	@RequestMapping(value = "/getProductBreakerDetailByWbs.ef")
	@ResponseBody
	public ModelAndView getProductPlanBreakerByWbs(HttpServletRequest request) {
		// System.out.println("getProductPlanDetailByWbs in control");
		ModelAndView mv = new ModelAndView("sw/productPlanBreakerDetailList");
		String planCode = request.getParameter("planCode");
		ProductPlan productplan = productPlanService.findByCode(planCode);
		int status = productplan.getStatus();

		mv.addObject("status", status);
		mv.addObject("planCode", planCode);
		// System.out.println("switch getProductPlanDetailBycode planCode="+planCode);
		return mv;
	}

	@RequestMapping(value = "/ajaxUpdateProductPlanSwitchgear.ef")
	@ResponseBody
	public String ajaxUpdateProductPlanSwitchgear(HttpServletRequest request) {
		System.out.println("ProductPlanSwitchgear Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id")).intValue();
			ProductPlanSwitchgear productPlanSwitchgear = (ProductPlanSwitchgear) (productPlanSwitchgearService
					.getById(id));

			productPlanSwitchgear.setCode(code);
			productPlanSwitchgear.setNameCn(nameCn);
			productPlanSwitchgear.setNameEn(nameEn);

			productPlanSwitchgear.increaseVersion();
			productPlanSwitchgear.setUpdateDatetime(new Date());
			productPlanSwitchgearService.updateProductPlanSwitchgear(productPlanSwitchgear);
			logger.debug("updateproductPlanSwitchgear nameCn=" + nameCn + ",nameEn=" + nameEn + ",version="
					+ productPlanSwitchgear.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductPlanSwitchgear productPlanSwitchgear = new ProductPlanSwitchgear();
			productPlanSwitchgear.setCode(code);
			productPlanSwitchgear.setNameCn(nameCn);
			productPlanSwitchgear.setNameEn(nameEn);
			productPlanSwitchgear.setVersion(1);
			productPlanSwitchgear.setUpdateDatetime(new Date());
			productPlanSwitchgear.setCreateDatetime(new Date());
			productPlanSwitchgearService.addProductPlanSwitchgear(productPlanSwitchgear);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductPlanSwitchgeares.ef")
	@ResponseBody
	public String ajaxDeleteProductPlanSwitchgeares(HttpServletRequest request) {
		System.out.println("ProductPlanSwitchgear controller :ajaxDelete ProductPlanSwitchgeares.ef ");
		String productPlanSwitchgearIdStr = request.getParameter("productPlanSwitchgearId");
		String[] productPlanSwitchgearIdStrs = StringUtils.split(productPlanSwitchgearIdStr, ",");
		for (int i = 0; i < productPlanSwitchgearIdStrs.length; i++) {
			System.out.println("productPlanSwitchgear controller :start delete rows  data productPlanSwitchgear:"
					+ productPlanSwitchgearIdStrs[i]);
			int productPlanSwitchgearId = Integer.valueOf(productPlanSwitchgearIdStrs[i]).intValue();
			// productPlanSwitchgearService.deleteProductPlanSwitchgear(productPlanSwitchgearId);

			Result result = productPlanSwitchgearService.deleteProductPlanSwitchgear(productPlanSwitchgearId);
			if (!result.getResultCode().equalsIgnoreCase(Result.Success)) {
				result.setMessage(getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@RequestMapping(value = "/exportProductPlanSwitchgearListToExcel.ef")
	public ModelAndView exportProductPlanSwitchgearListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductPlanSwitchgearListToExcel  rowsPerPageStr:" + rowsPerPageStr);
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

		List retList = productPlanSwitchgearService.findAllData(code, nameCn, nameEn, orderProperty, orderAsc);

		// return retList;
		ProductPlanSwitchgearListExcelView view = new ProductPlanSwitchgearListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanSwitchgearList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportSwitchgearHistoryToExcel.ef")
	public ModelAndView exportSwitchgearHistoryToExcel(HttpServletRequest request) {
		String wbs = request.getParameter("wbs");
		String status = request.getParameter("status");
		String code = request.getParameter("code");
		String actualdate1 = request.getParameter("actualdate1");
		String actualdate2 = request.getParameter("actualdate2");

		System.out.println(" exportSwitchgearHistoryToExcel  ");

		List<ProductSeqflow> retList = productSeqflowService.getHistoryList(wbs, code, status, actualdate1,
				actualdate2);

		// return retList;
		int productId = 0;
		String wbsbuf = "";
		int count = 0;
		for (ProductSeqflow item : retList) {
			// System.out.println(productId +","+item.getProductId());
			if (productId == item.getProductId()) {
				item.setWbs(wbsbuf);
			} else {
				productId = item.getProductId();
				count = count + 1;
				wbsbuf = productPlanSwitchgearService.getById(item.getProductId()).getWbs();
				item.setWbs(wbsbuf);
			}
		}
		// System.out.println("get wbsbuf count="+count);
		ProductSeqflowExcelView view = new ProductSeqflowExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productSeqflowList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductPlanSwitchgearListToPDF.ef")
	public ModelAndView exportProductPlanSwitchgearListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductPlanSwitchgearListToPDF   rowsPerPageStr:" + rowsPerPageStr);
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

		List retList = productPlanSwitchgearService.findAllData(code, nameCn, nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;

		// you can do :ProductPlanSwitchgearListItext5PDFView view = new
		// ProductPlanSwitchgearListItext5PDFView(rectangle.rotate());

		ProductPlanSwitchgearListItext5PDFView view = new ProductPlanSwitchgearListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanSwitchgearList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductPlanSwitchgearCurrentListToExcel.ef")
	public ModelAndView exportProductPlanSwitchgearCurrentListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductPlanSwitchgear current page  rowsPerPageStr:" + rowsPerPageStr);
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

		PaginationSupport page = productPlanSwitchgearService.findLikeCombindToPage(code, nameCn, nameEn, startIndex,
				rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount() + ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productPlanSwitchgearList", page.getItems());
		md.setView(new ProductPlanSwitchgearListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductPlanSwitchgearCurrentListToPDF.ef")
	public ModelAndView exportProductPlanSwitchgearCurrentListToPDF(HttpServletRequest request) {
		Enumeration names = request.getHeaderNames();
		String userAgent = request.getHeader("user-agent");
		String osname = "";
		if (userAgent.indexOf("Windows") > 0) {
			osname = "windows";
		}
		if (userAgent.indexOf("Mac OS") > 0) {
			osname = "ios";
		}
		System.out.println("request from os:" + osname);
		/*
		 * request header:user-agent,Mozilla/5.0 (Windows NT 6.1; WOW64)
		 * AppleWebKit/537.36 (KHTML, like Gecko) Chrome/39.0.2171.95 Safari/537.36
		 * 
		 * request header:user-agent,Mozilla/5.0 (iPad; U; CPU OS 4_3_5 like Mac OS X;
		 * zh-cn) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8L1
		 * Safari/6533.18.5
		 */
		/*
		 * while(names.hasMoreElements()){ String ename= (String)(names.nextElement());
		 * System.out.println("request header:"+ename+","+request.getHeader(ename)); }
		 */

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductPlanSwitchgearCurrentListToPDF.ef    rowsPerPageStr:" + rowsPerPageStr);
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

		PaginationSupport page = productPlanSwitchgearService.findLikeCombindToPage(code, nameCn, nameEn, startIndex,
				rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount() + ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列
		// ProductPlanSwitchgearListItext5PDFView view = new
		// ProductPlanSwitchgearListItext5PDFView(rectangle.rotate());

		ProductPlanSwitchgearListItext5PDFView view = new ProductPlanSwitchgearListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanSwitchgearList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductPlanSwitchgearList(@RequestParam("name")
	 * String fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/**** 支持多文件同时上传 ***/
	@RequestMapping(value = "/ajaxUploadProductPlanSwitchgearList.ef")
	@ResponseBody
	public FileUploadError ajaxUploadProductPlanSwitchgearList(@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductPlanSwitchgear Controller ajaxUploadProductPlanSwitchgearList.ef----");
		FileUploadError err = new FileUploadError();
		for (int i = 0; i < files.length; i++) {
			int uploadReturnCode = uploadProductPlanSwitchgearListByFile(files[i]);
			if (uploadReturnCode == SystemErrorCode.OK) {
				err.addUploadOKFile(files[i].getOriginalFilename());
			} else {
				err.addUploadFailedFile(files[i].getOriginalFilename());
				err.addUploadFailedErr(uploadReturnCode);
			}
		}
		if (err.getFailedUploadList().size() > 0) {
			err.setCode(SystemErrorCode.UPLOAD_FAILED);
		} else {
			err.setCode(SystemErrorCode.OK);
		}
		return err;

	}

	public int uploadProductPlanSwitchgearListByFile(MultipartFile file) {
		logger.info("uploadproductPlanSwitchgearListByFile.ef----");
		try {

			if (!file.isEmpty()) {
				logger.info(
						"ProductPlanSwitchgearController ajaxUpload ProductPlanSwitchgear List.ef- is not empty ,file name:"
								+ file.getName() + "," + file.getContentType() + ",original:"
								+ file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				////
				XSSFWorkbook wb = new XSSFWorkbook(file.getInputStream());
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell(i));
					logger.debug("uploadproductPlanSwitchgearListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						ProductPlanSwitchgear productPlanSwitchgear = new ProductPlanSwitchgear();
						productPlanSwitchgear.setCode(trimCode(getCellFormatValue(row.getCell(0))));
						productPlanSwitchgear.setNameEn(getCellFormatValue(row.getCell(1)));
						productPlanSwitchgear.setNameCn(getCellFormatValue(row.getCell(2)));
						// productPlanSwitchgear.setEmail(getCellFormatValue(row.getCell(3)));
						productPlanSwitchgear.setUpdateDatetime(new Date());
						productPlanSwitchgear.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(productPlanSwitchgear.getCode())
								&& !StringUtils.isBlank(productPlanSwitchgear.getNameCn())
								&& !StringUtils.isBlank(productPlanSwitchgear.getNameEn())) {

							System.out.println("productPlanSwitchgear:" + productPlanSwitchgear.toString());
							productPlanSwitchgearService.addProductPlanSwitchgear(productPlanSwitchgear);
						}
					}
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
			Class exceptionClass = e.getClass();
			System.out.println("upload exception class:" + exceptionClass.getSimpleName());
			return SystemErrorCode.UPLOAD_FILETYPE_FAILED;
		}

		return SystemErrorCode.OK;

	}

	public String trimCode(String source) {
		String des[] = StringUtils.split(source, ".");
		return des[0];
	}

	@RequestMapping(value = "/productPlanSwitchgearEdit.ef")
	@ResponseBody
	public ModelAndView ajaxEditProductPlanSwitchgear(HttpServletRequest request) {
		System.out.println("ProductPlanSwitchgear controller :productPlanSwitchgearEdit.ef ");

		ModelAndView mv = new ModelAndView("/sw/productPlanSwitchgearEdit");
		String idStr = request.getParameter("id");

		String wbsNo = request.getParameter("wbsNo");
		if (StringUtils.isBlank(wbsNo))
			wbsNo = "";
		if (StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)) {
			ProductPlanSwitchgear productPlanSwitchgear = new ProductPlanSwitchgear();
			productPlanSwitchgear.setWbs(wbsNo);

			mv.addObject("productPlanSwitchgear", productPlanSwitchgear);
		} else {
			int id = Integer.valueOf(idStr).intValue();
			ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService.getById(id);
			mv.addObject("productPlanSwitchgear", productPlanSwitchgear);
		}

		return mv;
	}

	@RequestMapping(value = "/productPlanSwitchgearCopy.ef")
	@ResponseBody
	public ModelAndView ajaxEditProductPlanSwitchgearCopy(HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("/sw/productPlanSwitchgearEdit");
		String idStr = request.getParameter("id");
		int id = Integer.valueOf(idStr).intValue();
		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService.getById(id);
		productPlanSwitchgear.setId(0);
		mv.addObject("productPlanSwitchgear", productPlanSwitchgear);

		return mv;
	}

	@Autowired
	SrouteServiceImpl srouteService;

	@RequestMapping(value = "/ajaxSaveProductPlanSwitchgearDetail.ef")
	@ResponseBody
	public String ajaxSaveProductPlanSwitchgearDetail(ProductPlanSwitchgear productPlanSwitchgear,
			BindingResult bindingResult, HttpServletRequest request) {
		logger.debug("update ProductPlanSwitchgear  to update :=" + productPlanSwitchgear.toString());
		if (bindingResult.hasErrors()) {
			Result result = new Result();
			result.setResultCode("ValidationError");
			result.setMessage(getLocalMessage("ValidationError"));
			List<FieldError> errList = bindingResult.getFieldErrors();
			ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
			for (FieldError fieldError : errList) {
				String errCode = "productPlanSwitchgear." + fieldError.getField() + "." + fieldError.getCode();
				BaseError basErr = new BaseError();
				basErr.setFieldName(fieldError.getField());
				basErr.setCodeName(fieldError.getCode());
				basErr.setDescription(getLocalMessage(errCode));
				baseErrList.add(basErr);
			}
			result.setBaseErrors(baseErrList);

			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		ProductPlan plan = productPlanService.findByCode(productPlanSwitchgear.getWbs());
		if (plan == null) {
			Result result = new Result();
			result.setResultCode("NoPlanCreated");
			result.setMessage(getLocalMessage("NoPlanCreated"));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		productPlanSwitchgear.setPlanStartDatetime(plan.getPlanStartTime());
		productPlanSwitchgear.setPlanEndDatetime(plan.getPlanEndTime());
		User user = (User) (request.getSession().getAttribute("user"));
		productPlanSwitchgear.setUpdateBy(user.getUserCode());
		Result validateResult = productPlanSwitchgearService.validateUpdate(productPlanSwitchgear);
		if (!validateResult.getResultCode().equalsIgnoreCase(Result.Success)) {
			validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(validateResult);
		}
		// Sroute sroute=
		// srouteService.getBySerialTypeId(productPlanSwitchgear.getSerialType());
		Sroute sroute = srouteService.getByCategory(productPlanSwitchgear.getCategory(),
				productPlanSwitchgear.getRatedVoltage());
		if (sroute != null) {
			sroute = srouteService.getByCategory(productPlanSwitchgear.getCategory());
		}
		if (productPlanSwitchgear.getId() <= 0) {
			productPlanSwitchgear.setSerialCode(productPlanSwitchgear.getCode());
			productPlanSwitchgear.setCreateBy(user.getUserCode());
			Result result = productPlanSwitchgearService.addProductPlanSwitchgear(productPlanSwitchgear);

			if (sroute != null) {
				/** no need add route **/
				// addProductFlowed(productPlanSwitchgear.getId(), productPlanSwitchgear,sroute,
				// user);
			}

			productPlanService.updatePlanQty(productPlanSwitchgear.getWbs());
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		} else {
			ProductPlanSwitchgear productPlanSwitchgearEdit = (ProductPlanSwitchgear) (productPlanSwitchgearService
					.getById(productPlanSwitchgear.getId()));
			String createByOrginal = productPlanSwitchgearEdit.getCreateBy();
			Date creteDatetimeOrginal = productPlanSwitchgearEdit.getCreateDatetime();
			if (productPlanSwitchgearEdit.getVersion() != productPlanSwitchgear.getVersion()) {
				Result result = new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
			productPlanSwitchgear.setSerialCode(productPlanSwitchgear.getCode());
			productPlanSwitchgearEdit.setId(productPlanSwitchgear.getId());
			productPlanSwitchgearEdit.setCode(productPlanSwitchgear.getCode());
			productPlanSwitchgearEdit.setNameCn(productPlanSwitchgear.getNameCn());
			productPlanSwitchgearEdit.setNameEn(productPlanSwitchgear.getNameEn());
			productPlanSwitchgearEdit.setCreateBy(productPlanSwitchgear.getCreateBy());
			productPlanSwitchgearEdit.setUpdateBy(productPlanSwitchgear.getUpdateBy());
			productPlanSwitchgearEdit.setCreateDatetime(productPlanSwitchgear.getCreateDatetime());
			productPlanSwitchgearEdit.setUpdateDatetime(productPlanSwitchgear.getUpdateDatetime());
			productPlanSwitchgearEdit.setVersion(productPlanSwitchgear.getVersion());
			productPlanSwitchgearEdit.setQty(productPlanSwitchgear.getQty());
			productPlanSwitchgearEdit.setWbs(productPlanSwitchgear.getWbs());
			productPlanSwitchgearEdit.setSwitchNo(productPlanSwitchgear.getSwitchNo());
			productPlanSwitchgearEdit.setOrderNo(productPlanSwitchgear.getOrderNo());
			productPlanSwitchgearEdit.setCompleteQty(productPlanSwitchgear.getCompleteQty());
			productPlanSwitchgearEdit.setWorkingQty(productPlanSwitchgear.getWorkingQty());
			productPlanSwitchgearEdit.setCustomerNameCn(productPlanSwitchgear.getCustomerNameCn());
			productPlanSwitchgearEdit.setHeight(productPlanSwitchgear.getHeight());
			productPlanSwitchgearEdit.setDepth(productPlanSwitchgear.getDepth());
			productPlanSwitchgearEdit.setWeight(productPlanSwitchgear.getWeight());
			productPlanSwitchgearEdit.setWidth(productPlanSwitchgear.getWidth());
			productPlanSwitchgearEdit.setSerialType(productPlanSwitchgear.getSerialType());
			productPlanSwitchgearEdit.setRatedVoltage(productPlanSwitchgear.getRatedVoltage());
			productPlanSwitchgearEdit.setRatedCurrent(productPlanSwitchgear.getRatedCurrent());
			productPlanSwitchgearEdit.setRateFrquency(productPlanSwitchgear.getRateFrquency());
			productPlanSwitchgearEdit
					.setRatedShortcircuitBreakingCurrent(productPlanSwitchgear.getRatedShortcircuitBreakingCurrent());
			productPlanSwitchgearEdit.setRatedShortcircuitMakingPeakCurrent(
					productPlanSwitchgear.getRatedShortcircuitMakingPeakCurrent());
			productPlanSwitchgearEdit
					.setRatedPeakWithstandPeakCurrent(productPlanSwitchgear.getRatedPeakWithstandPeakCurrent());
			productPlanSwitchgearEdit
					.setRatedShorttimeWithstandCurrent(productPlanSwitchgear.getRatedShorttimeWithstandCurrent());
			productPlanSwitchgearEdit.setRatedShortDuration(productPlanSwitchgear.getRatedShortDuration());
			productPlanSwitchgearEdit.setRatedLightningImpulseWithstandPhaseVoltage(
					productPlanSwitchgear.getRatedLightningImpulseWithstandPhaseVoltage());
			productPlanSwitchgearEdit.setRatedLightningImpulseWithstandAcrossVoltage(
					productPlanSwitchgear.getRatedLightningImpulseWithstandAcrossVoltage());
			productPlanSwitchgearEdit.setRatedPowerfrequencyWithstandPhaseVoltage(
					productPlanSwitchgear.getRatedPowerfrequencyWithstandPhaseVoltage());
			productPlanSwitchgearEdit.setRatedPowerfrequencyWithstandAcrossVoltage(
					productPlanSwitchgear.getRatedPowerfrequencyWithstandAcrossVoltage());
			productPlanSwitchgearEdit.setRatedPowerfrequencyWithstandVoltage(
					productPlanSwitchgear.getRatedPowerfrequencyWithstandVoltage());
			productPlanSwitchgearEdit.setRatedVoltageAuxiliary(productPlanSwitchgear.getRatedVoltageAuxiliary());
			productPlanSwitchgearEdit.setRemark1(productPlanSwitchgear.getRemark1());
			productPlanSwitchgearEdit.setRemark2(productPlanSwitchgear.getRemark2());
			productPlanSwitchgearEdit.setSeq(productPlanSwitchgear.getSeq());

			productPlanSwitchgearEdit.setCategory(productPlanSwitchgear.getCategory());
			productPlanSwitchgearEdit.setCombineType(productPlanSwitchgear.getCombineType());
			productPlanSwitchgearEdit.setSolutionCode(productPlanSwitchgear.getSolutionCode());
			productPlanSwitchgearEdit.setGasboxNum(productPlanSwitchgear.getGasboxNum());

			productPlanSwitchgearEdit.setPlanStartDatetime(productPlanSwitchgear.getPlanStartDatetime());
			productPlanSwitchgearEdit.setPlanEndDatetime(productPlanSwitchgear.getPlanEndDatetime());
			productPlanSwitchgearEdit.setSerialCode(productPlanSwitchgear.getSerialCode());
			// productPlanSwitchgearEdit.setCode(productPlanSwitchgear.getCode());
			// productPlanSwitchgearEdit.setNameCn(productPlanSwitchgear.getNameCn());
			// productPlanSwitchgearEdit.setNameEn(productPlanSwitchgear.getNameEn());

			productPlanSwitchgearEdit.increaseVersion();
			productPlanSwitchgearEdit.setUpdateDatetime(new Date());
			productPlanSwitchgearEdit.setUpdateBy(user.getUserCode());

			productPlanSwitchgearEdit.setCreateBy(createByOrginal);
			productPlanSwitchgearEdit.setCreateDatetime(creteDatetimeOrginal);

			Result result = productPlanSwitchgearService.updateProductPlanSwitchgear(productPlanSwitchgearEdit);
			productSeqflowService.deleteProductSeqflowByProductId(productPlanSwitchgearEdit.getId());
			// addProductFlowed(productPlanSwitchgear.getId(), productPlanSwitchgear,sroute,
			// user);

			productPlanService.updatePlanQty(productPlanSwitchgear.getWbs());
			result.setMessage(result.getResultCode());
			checkBreakers(productPlanSwitchgear);
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	}

	/*** check add add breakers, add by clark ,20220718 **/
	@Autowired
	ProductPlanBreakerServiceImpl productPlanBreakerService;

	private void checkBreakers(ProductPlanSwitchgear productPlanSwitchgear) {
		String combineType = productPlanSwitchgear.getCombineType();
		if (combineType.indexOf("V") < 0)
			return;
		String snpre = productPlanSwitchgear.getCode().substring(0, 14);

		int m = 0;
		for (int j = 0; j < combineType.length(); j++) {
			char c = combineType.charAt(j);
			/*** V ascii=86 **/
			if (c == 86) {

				m = m + 1;
				String sn = snpre + "V0" + m;
				if (productPlanBreakerService.findByCode(sn) != null)
					continue;
				ProductPlanBreaker breaker = new ProductPlanBreaker();
				breaker.setCode(snpre + "V0" + m);
				breaker.setWbs(productPlanSwitchgear.getWbs());
				breaker.setCustomerNameCn(productPlanSwitchgear.getCustomerNameCn());
				productPlanBreakerService.addProductPlanBreaker(breaker);
			}
		}

	}

	/****** 查看改计划单下的所有明细上的数量不应为零 **/
	@RequestMapping(value = "/checkPlanDetailZeroUnderPlancode.ef")
	@ResponseBody
	public String checkPlanDetailZeroUnderPlancode(HttpServletRequest request) {
		String planCode = request.getParameter("planCode");
		System.out.println("checkPlanDetailZeroUnderPlancode.ef orderCode=" + planCode);
		List<ProductPlanSwitchgear> productPlanDetaillist = productPlanSwitchgearService.findByWbs(planCode);
		System.out.println("searchProductPlanDetailList productPlanDetaillist=" + productPlanDetaillist);
		String result = "1";
		if (productPlanDetaillist.size() == 0) {
			result = "0";
		}

		for (ProductPlanSwitchgear ppd : productPlanDetaillist) {
			/*** 计划数量不能为零 **/
			if (ppd.getQty() == 0) {
				result = "0";
			}

		}
		return result;
	}

	@Autowired
	ProductSeqflowServiceImpl productSeqflowService;
	@Autowired
	ProductlineSequenceServiceImpl productlineSequenceService;
	@Autowired
	ProductlineWorkstationServiceImpl productlineWorkstationService;

	private void addProductFlowed(int switchgearId, ProductPlanSwitchgear item, Sroute route, User user) {
		String methodpre = "getWkip";
		String methodName = "";
		Class routeClass = route.getClass();
		Calendar cal = Calendar.getInstance();
		try {
			/*** from start location ***/
			for (int i = 2; i <= 20; i++) {
				methodName = methodpre + i;
				Method method = routeClass.getMethod(methodName, null);
				Integer retObj = (Integer) method.invoke(route, null);
				int seqMacAddr = retObj.intValue();
				if (seqMacAddr <= 0)
					continue;
				ProductlineSequence seq = productlineSequenceService.getByMacAddr(seqMacAddr);
				if (seq == null)
					continue;
				ProductSeqflow ps = new ProductSeqflow();
				ps.setCode(item.getCode());
				ps.setProductId(item.getId());
				ps.setSeqMacAddr(seqMacAddr);
				ps.setSeqCode(seq.getCode());
				ps.setNameCn(seq.getNameCn());
				// ps.setFlowIndex(i);
				ps.setFlowIndex(i * 100);
				// ps.setPlanEnterTime(cal.getTime());
				/*
				 * if(i==2) { ps.setExitTime(cal.getTime()); ps.setOperatorId(user.getUserId());
				 * ps.setOpertorName(user.getUserNameCN()); ps.setEnterTime(cal.getTime());
				 * ps.setWkMacAddr(1); ProductlineWorkstation wk=
				 * productlineWorkstationService.getbyMacAddr(wkmacAddr);
				 * ps.setWkNamecn(wk.getNameCn()); }
				 */
				// cal.add(Calendar.MINUTE, 30);
				// ps.setPlanExitTime(cal.getTime());
				// cal.add(Calendar.MINUTE, 2);

				ps.setCreateBy(user.getUserCode());
				ps.setUpdateBy(user.getUserCode());
				productSeqflowService.addProductSeqflow(ps);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Autowired
	BasDictTypeServiceImpl basDictTypeService;

	@Autowired
	TPPPrintService printBarService;

	@RequestMapping(value = "/ajaxPrintbarCodesTPL.ef")
	@ResponseBody
	public String ajaxPrintbarCodesTPL(HttpServletRequest request) {
		System.out.println("ProductPlanSwitchgear controller :ajaxPrintbarCodes.ef ");
		String ids = request.getParameter("productids");
		if (StringUtils.isBlank(ids)) {
			Result result = new Result();
			result.setResultCode(Result.NoDataFound);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		System.out.println(ids.toString());
		StringTokenizer es = new StringTokenizer(ids, ",");
		String printerName = "tsc222";
		BasDictType basdata = basDictTypeService.findByCode("BARCODEPRINTERNAME");

		if (basdata != null) {
			printerName = basdata.getSingleValue();
		}

		while (es.hasMoreElements()) {
			String idstr = (String) es.nextElement();
			System.out.println(idstr);
			ProductPlanSwitchgear item = productPlanSwitchgearService.getById(Integer.valueOf(idstr));
			String sd = item.getCategory() + "-" + item.getRatedVoltage();
			if (sd.lastIndexOf(".0") > 0)
				sd = sd.substring(0, sd.length() - 2);
			printBarService.printAirboxBarcode(printerName, item.getWbs(), sd, item.getCombineType(), item.getCode());
		}

		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	/** zebra print **/
	@RequestMapping(value = "/ajaxPrintbarCodes.ef")
	@ResponseBody
	public String ajaxPrintbarCodesZebra(HttpServletRequest request) {
		System.out.println("ProductPlanSwitchgear controller :ajaxPrintbarCodes.ef ");
		String ids = request.getParameter("productids");
		if (StringUtils.isBlank(ids)) {
			Result result = new Result();
			result.setResultCode(Result.NoDataFound);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		System.out.println(ids.toString());
		StringTokenizer es = new StringTokenizer(ids, ",");

		BasDictType basdata = basDictTypeService.findByCode("BAR_PRINTER");

		GenSnPrint genSnPrintFileSevice = new GenSnPrint();
		String osname = System.getProperty("os.name");
		osname = osname.toUpperCase();
		String templatefile = "";
		if (osname.indexOf("MAC") >= 0) {
			templatefile = basDictTypeService.findByCode("QC_BAR_TEMPLATE_MAC").getSingleValue();
		} else {
			templatefile = basDictTypeService.findByCode("QC_BAR_TEMPLATE").getSingleValue();
		}
		String printerIP = basDictTypeService.findByCode("QC_BAR_PRINTER").getSingleValue();
		PrintZPL printService = new PrintZPL();
		while (es.hasMoreElements()) {
			String idstr = (String) es.nextElement();
			System.out.println(idstr);
			try {
				ProductPlanSwitchgear item = productPlanSwitchgearService.getById(Integer.valueOf(idstr));
				String printfile = genSnPrintFileSevice.getBarAirboxPrint(templatefile, item);
				printService.printZPLPrint(printerIP, printfile);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@Autowired
	ProductBomServiceImpl productBomService;

	@RequestMapping(value = "/ajaxPrintBom.ef")
	@ResponseBody
	public String ajaxPrintBomZebra(HttpServletRequest request) {
		System.out.println("ProductPlanSwitchgear controller :ajaxPrintBom.ef ");
		String ids = request.getParameter("productBomIds");
		if (StringUtils.isBlank(ids)) {
			Result result = new Result();
			result.setResultCode(Result.NoDataFound);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		System.out.println(ids.toString());
		StringTokenizer es = new StringTokenizer(ids, ",");
		BasDictType basdata = basDictTypeService.findByCode("BAR_PRINTER");

		GenSnPrint genSnPrintFileSevice = new GenSnPrint();
		String osname = System.getProperty("os.name");
		osname = osname.toUpperCase();
		String templatefile = "";
		if (osname.indexOf("MAC") >= 0) {
			templatefile = basDictTypeService.findByCode("QC_BAR_TEMPLATE_MAC").getSingleValue();
		} else {
			templatefile = basDictTypeService.findByCode("QC_BOMBAR_TEMPLATE").getSingleValue();
		}
		String printerIP = basDictTypeService.findByCode("QC_BAR_PRINTER").getSingleValue();
		PrintZPL printService = new PrintZPL();
		while (es.hasMoreElements()) {
			String idstr = (String) es.nextElement();
			System.out.println(idstr);
			try {
				ProductBom bom = productBomService.getById(Integer.valueOf(idstr));
				String printfile = genSnPrintFileSevice.getBomPrint(templatefile, bom);
				printService.printZPLPrint(printerIP, printfile);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	public String getLocalMessage(String messageCode) {
		Locale myLocale = Locale.SIMPLIFIED_CHINESE;
		ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message", myLocale);
		return bundle.getString(messageCode);
	}

}
