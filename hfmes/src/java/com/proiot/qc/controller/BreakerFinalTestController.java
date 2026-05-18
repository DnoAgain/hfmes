package com.proiot.qc.controller;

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
import com.proiot.qc.domain.BreakerFinalTest;
import com.proiot.qc.domain.ProductTestHead;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.qc.service.BreakerFinalTestService;
import com.proiot.qc.service.impl.BreakerFinalTestServiceImpl;
import com.proiot.qc.service.impl.ProductTestHeadServiceImpl;
import com.proiot.qc.view.BreakerFinalTestListExcelView;
import com.proiot.qc.view.BreakerFinalTestListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc")
public class BreakerFinalTestController extends BaseController {
	@Autowired
	private BreakerFinalTestServiceImpl breakerFinalTestService;
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;

	@Autowired
	private ProductTestHeadServiceImpl testHeaderService;
    @Autowired
    private ProductPlanDetailOutputServiceImpl productPlanDetailOutputService;
	@PostConstruct
	public void register() {
		logger.debug("BreakerFinalTestController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end BreakerFinalTestController will destory");
	}

	@RequestMapping(value = "/breakerFinalTestList.ef")
	@ResponseBody
	public ModelAndView startPage() {
		ModelAndView mv = new ModelAndView("qc/breakerFinalTestList");
		List<ProductlineWorkstation> workstationcodeList = productlineWorkstationService.getWorkstationsForFinalTest();
		mv.addObject("workstationcodeList", workstationcodeList);
		return mv;
		// return "qc/breakerFinalTestList";
	}

	@RequestMapping(value = "/breakerFinalTestListForoutput.ef")
	@ResponseBody
	public ModelAndView breakerFinalTestListForoutput(HttpServletRequest request) {
		ModelAndView mv = new ModelAndView("qc/breakerFinalTestListForoutput");
		String code = request.getParameter("code");
		mv.addObject("code", code);
		return mv;
	}

	@RequestMapping(value = "/ajaxSearchBreakerFinalTestList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchBreakerFinalTestList(HttpServletRequest request) {
		logger.info("BreakerFinalTest Controller ajaxSearch BreakerFinalTest List----");

		
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		String result = request.getParameter("result");
		String orderCode = request.getParameter("orderCode");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = breakerFinalTestService.findLikeCombindToPage2(code, result, orderCode,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateBreakerFinalTest.ef")
	@ResponseBody
	public String ajaxUpdateBreakerFinalTest(HttpServletRequest request) {
		System.out.println("BreakerFinalTest Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id")).intValue();
			BreakerFinalTest breakerFinalTest = (BreakerFinalTest) (breakerFinalTestService.getById(id));

			breakerFinalTest.setCode(code);
			breakerFinalTest.setNameCn(nameCn);
			breakerFinalTest.setNameEn(nameEn);

			breakerFinalTest.increaseVersion();
			breakerFinalTest.setUpdateDatetime(new Date());
			breakerFinalTestService.updateBreakerFinalTest(breakerFinalTest);
			logger.debug("updatebreakerFinalTest nameCn=" + nameCn + ",nameEn=" + nameEn + ",version="
					+ breakerFinalTest.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			BreakerFinalTest breakerFinalTest = new BreakerFinalTest();
			breakerFinalTest.setCode(code);
			breakerFinalTest.setNameCn(nameCn);
			breakerFinalTest.setNameEn(nameEn);
			breakerFinalTest.setVersion(1);
			breakerFinalTest.setUpdateDatetime(new Date());
			breakerFinalTest.setCreateDatetime(new Date());
			breakerFinalTestService.addBreakerFinalTest(breakerFinalTest);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteBreakerFinalTestes.ef")
	@ResponseBody
	public String ajaxDeleteBreakerFinalTestes(HttpServletRequest request) {
		System.out.println("BreakerFinalTest controller :ajaxDelete BreakerFinalTestes.ef ");
		String breakerFinalTestIdStr = request.getParameter("breakerFinalTestId");
		String[] breakerFinalTestIdStrs = StringUtils.split(breakerFinalTestIdStr, ",");
		for (int i = 0; i < breakerFinalTestIdStrs.length; i++) {
			System.out.println("breakerFinalTest controller :start delete rows  data breakerFinalTest:"
					+ breakerFinalTestIdStrs[i]);
			int breakerFinalTestId = Integer.valueOf(breakerFinalTestIdStrs[i]).intValue();
			breakerFinalTestService.deleteBreakerFinalTest(breakerFinalTestId);
			ProductTestHead tHead = testHeaderService.getByRecordId(breakerFinalTestId, 4);
			testHeaderService.deleteProductTestHead(tHead);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportBreakerFinalTestListToExcel.ef")
	public ModelAndView exportBreakerFinalTestListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportBreakerFinalTestListToExcel  rowsPerPageStr:" + rowsPerPageStr);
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

		List retList = breakerFinalTestService.findAllData(code, nameCn, nameEn, orderProperty, orderAsc);

		// return retList;
		BreakerFinalTestListExcelView view = new BreakerFinalTestListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("breakerFinalTestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportBreakerFinalTestListToPDF.ef")
	public ModelAndView exportBreakerFinalTestListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportBreakerFinalTestListToPDF   rowsPerPageStr:" + rowsPerPageStr);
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

		List retList = breakerFinalTestService.findAllData(code, nameCn, nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;

		// you can do :BreakerFinalTestListItext5PDFView view = new
		// BreakerFinalTestListItext5PDFView(rectangle.rotate());

		BreakerFinalTestListItext5PDFView view = new BreakerFinalTestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("breakerFinalTestList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportBreakerFinalTestCurrentListToExcel.ef")
	public ModelAndView exportBreakerFinalTestCurrentListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportbreakerFinalTest current page  rowsPerPageStr:" + rowsPerPageStr);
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

		PaginationSupport page = breakerFinalTestService.findLikeCombindToPage(code, nameCn, nameEn, startIndex,
				rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount() + ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("breakerFinalTestList", page.getItems());
		md.setView(new BreakerFinalTestListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportBreakerFinalTestCurrentListToPDF.ef")
	public ModelAndView exportBreakerFinalTestCurrentListToPDF(HttpServletRequest request) {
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
		 * AppleWebKit/537.36 (KHTML, like Gecko) Chrome/39.0.2171.95
		 * Safari/537.36
		 * 
		 * request header:user-agent,Mozilla/5.0 (iPad; U; CPU OS 4_3_5 like Mac
		 * OS X; zh-cn) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2
		 * Mobile/8L1 Safari/6533.18.5
		 */
		/*
		 * while(names.hasMoreElements()){ String ename=
		 * (String)(names.nextElement()); System.out.println("request header:"
		 * +ename+","+request.getHeader(ename)); }
		 */

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportbreakerFinalTestCurrentListToPDF.ef    rowsPerPageStr:" + rowsPerPageStr);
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

		PaginationSupport page = breakerFinalTestService.findLikeCombindToPage(code, nameCn, nameEn, startIndex,
				rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount() + ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列
		// BreakerFinalTestListItext5PDFView view = new
		// BreakerFinalTestListItext5PDFView(rectangle.rotate());

		BreakerFinalTestListItext5PDFView view = new BreakerFinalTestListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("breakerFinalTestList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadBreakerFinalTestList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/**** 支持多文件同时上传 ***/
	@RequestMapping(value = "/ajaxUploadBreakerFinalTestList.ef")
	@ResponseBody
	public FileUploadError ajaxUploadBreakerFinalTestList(@RequestParam("file") MultipartFile[] files) {
		logger.info("BreakerFinalTest Controller ajaxUploadBreakerFinalTestList.ef----");
		FileUploadError err = new FileUploadError();
		for (int i = 0; i < files.length; i++) {
			int uploadReturnCode = uploadBreakerFinalTestListByFile(files[i]);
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

	public int uploadBreakerFinalTestListByFile(MultipartFile file) {
		logger.info("uploadbreakerFinalTestListByFile.ef----");
		try {

			if (!file.isEmpty()) {
				logger.info("BreakerFinalTestController ajaxUpload BreakerFinalTest List.ef- is not empty ,file name:"
						+ file.getName() + "," + file.getContentType() + ",original:" + file.getOriginalFilename());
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

					title[i] = getCellFormatValue(row.getCell(i));
					logger.debug("uploadbreakerFinalTestListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						BreakerFinalTest breakerFinalTest = new BreakerFinalTest();
						breakerFinalTest.setCode(trimCode(getCellFormatValue(row.getCell(0))));
						breakerFinalTest.setNameEn(getCellFormatValue(row.getCell(1)));
						breakerFinalTest.setNameCn(getCellFormatValue(row.getCell(2)));
						// breakerFinalTest.setEmail(getCellFormatValue(row.getCell(3)));
						breakerFinalTest.setUpdateDatetime(new Date());
						breakerFinalTest.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(breakerFinalTest.getCode())
								&& !StringUtils.isBlank(breakerFinalTest.getNameCn())
								&& !StringUtils.isBlank(breakerFinalTest.getNameEn())) {

							System.out.println("breakerFinalTest:" + breakerFinalTest.toString());
							breakerFinalTestService.addBreakerFinalTest(breakerFinalTest);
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

	

	@RequestMapping(value = "/breakerFinalTestEdit.ef")
	@ResponseBody
	public ModelAndView ajaxEditBreakerFinalTest(HttpServletRequest request) {
		System.out.println("BreakerFinalTest controller :breakerFinalTestEdit.ef ");

		ModelAndView mv = new ModelAndView("/qc/breakerFinalTestEdit");
		String idStr = request.getParameter("id");
		List<ProductlineWorkstation> workstationcodeList = productlineWorkstationService.getWorkstationsForFinalTest();
		mv.addObject("workstationcodeList", workstationcodeList);

		if (StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)) {
			BreakerFinalTest breakerFinalTest = new BreakerFinalTest();
			mv.addObject("breakerFinalTest", breakerFinalTest);
		} else {
			int id = Integer.valueOf(idStr).intValue();
			BreakerFinalTest breakerFinalTest = breakerFinalTestService.getById(id);
			mv.addObject("breakerFinalTest", breakerFinalTest);
		}

		return mv;
	}

	@RequestMapping(value = "/ajaxSaveBreakerFinalTestDetail.ef")
	@ResponseBody
	public String ajaxSaveBreakerFinalTestDetail(@Valid BreakerFinalTest breakerFinalTest, BindingResult bindingResult,
			HttpServletRequest request) {
		logger.debug("update BreakerFinalTest  to update :=" + breakerFinalTest.toString());
		int productPassed=0;
		if (bindingResult.hasErrors()) {
			Result result = new Result();
			result.setResultCode("ValidationError");
			result.setMessage(getLocalMessage("ValidationError"));
			List<FieldError> errList = bindingResult.getFieldErrors();
			ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
			for (FieldError fieldError : errList) {
				String errCode = "breakerFinalTest." + fieldError.getField() + "." + fieldError.getCode();
				BaseError basErr = new BaseError();
				basErr.setFieldName(fieldError.getField());
				basErr.setCodeName(fieldError.getCode());
				basErr.setDescription(getLocalMessage(errCode));
				baseErrList.add(basErr);
			}
			result.setBaseErrors(baseErrList);

			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		if (breakerFinalTest.getId() <= 0) {
			User user = (User) (request.getSession().getAttribute("user"));
			breakerFinalTest.setCreateBy(user.getUserCode());
			breakerFinalTest.setUpdateBy(user.getUserCode());
			Result result = breakerFinalTestService.addBreakerFinalTest(breakerFinalTest);
			result.setMessage(getLocalMessage(result.getResultCode()));
			if (result.getResultCode().equalsIgnoreCase(Result.Success)) {

				ProductTestHead tHead = new ProductTestHead();
				tHead.setTestType(4);
				tHead.setCode(breakerFinalTest.getCode());
				tHead.setRecordId(breakerFinalTest.getId());
				tHead.setNameCn(breakerFinalTest.getNameCn());
				tHead.setNameEn(breakerFinalTest.getNameEn());
				tHead.setStartTime(breakerFinalTest.getStartTime());
				tHead.setEndTime(breakerFinalTest.getEndTime());
				if (breakerFinalTest.getLineResult() == 1 && breakerFinalTest.getSwitchonoffResult() == 1
						&& breakerFinalTest.getWithstandVoltageResult() == 1
						&& breakerFinalTest.getResistanceResult() == 1) {
					tHead.setResult(1);
					productPassed=1;
				} else {
					tHead.setResult(0);
					productPassed=0;
				}

				tHead.setCreateBy(breakerFinalTest.getCreateBy());
				tHead.setUpdateBy(breakerFinalTest.getUpdateBy());
				tHead.setCreateDatetime(breakerFinalTest.getCreateDatetime());
				tHead.setUpdateDatetime(breakerFinalTest.getUpdateDatetime());
				tHead.setWorkstationCode(breakerFinalTest.getWorkstationCode());
				testHeaderService.addProductTestHead(tHead);
			}
			ProductPlanDetailOutput  dout= productPlanDetailOutputService.findByCode(breakerFinalTest.getCode());
			System.out.println("final test productPassed="+productPassed);
			dout.setTested(productPassed);
			
			productPlanDetailOutputService.updateProductPlanDetailOutput(dout);
			return com.alibaba.fastjson.JSON.toJSONString(result);
		} else {
			BreakerFinalTest breakerFinalTestEdit = (BreakerFinalTest) (breakerFinalTestService
					.getById(breakerFinalTest.getId()));
			if (breakerFinalTestEdit.getVersion() != breakerFinalTest.getVersion()) {
				Result result = new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}

			breakerFinalTestEdit.setId(breakerFinalTest.getId());
			breakerFinalTestEdit.setCode(breakerFinalTest.getCode());
			breakerFinalTestEdit.setNameCn(breakerFinalTest.getNameCn());
			breakerFinalTestEdit.setNameEn(breakerFinalTest.getNameEn());
			breakerFinalTestEdit.setCreateBy(breakerFinalTest.getCreateBy());
			breakerFinalTestEdit.setUpdateBy(breakerFinalTest.getUpdateBy());
			breakerFinalTestEdit.setCreateDatetime(breakerFinalTest.getCreateDatetime());
			breakerFinalTestEdit.setUpdateDatetime(breakerFinalTest.getUpdateDatetime());
			breakerFinalTestEdit.setVersion(breakerFinalTest.getVersion());
			breakerFinalTestEdit.setStartTime(breakerFinalTest.getStartTime());
			breakerFinalTestEdit.setEndTime(breakerFinalTest.getEndTime());
			breakerFinalTestEdit.setWithstandVoltageResult(breakerFinalTest.getWithstandVoltageResult());
			breakerFinalTestEdit.setResistanceResult(breakerFinalTest.getResistanceResult());
			breakerFinalTestEdit.setSwitchonoffResult(breakerFinalTest.getSwitchonoffResult());
			breakerFinalTestEdit.setLineResult(breakerFinalTest.getLineResult());
			breakerFinalTestEdit.setResistanceA(breakerFinalTest.getResistanceA());
			breakerFinalTestEdit.setResistanceB(breakerFinalTest.getResistanceB());
			breakerFinalTestEdit.setResistanceC(breakerFinalTest.getResistanceC());
			breakerFinalTestEdit.setInspectorCode(breakerFinalTest.getInspectorCode());
			breakerFinalTestEdit.setWorkstationCode(breakerFinalTest.getWorkstationCode());

			// breakerFinalTestEdit.setCode(breakerFinalTest.getCode());
			// breakerFinalTestEdit.setNameCn(breakerFinalTest.getNameCn());
			// breakerFinalTestEdit.setNameEn(breakerFinalTest.getNameEn());
			breakerFinalTestEdit.increaseVersion();
			breakerFinalTestEdit.setUpdateDatetime(new Date());
			User user = (User) (request.getSession().getAttribute("user"));
			breakerFinalTestEdit.setUpdateBy(user.getUserCode());

			Result result = breakerFinalTestService.updateBreakerFinalTest(breakerFinalTestEdit);

			ProductTestHead tHead = testHeaderService.getByRecordId(breakerFinalTestEdit.getId(), 4);
			if(tHead==null){
				result.setMessage(getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
			tHead.setNameCn(breakerFinalTestEdit.getNameCn());
			tHead.setNameEn(breakerFinalTestEdit.getNameEn());
			tHead.setStartTime(breakerFinalTestEdit.getStartTime());
			tHead.setEndTime(breakerFinalTestEdit.getEndTime());
			if (breakerFinalTestEdit.getLineResult() == 1 && breakerFinalTestEdit.getSwitchonoffResult() == 1
					&& breakerFinalTestEdit.getWithstandVoltageResult() == 1
					&& breakerFinalTestEdit.getResistanceResult() == 1) {
				tHead.setResult(1);
				productPassed=1;
			} else {
				tHead.setResult(0);
				productPassed=0;
			}

			tHead.setCreateBy(breakerFinalTestEdit.getCreateBy());
			tHead.setUpdateBy(breakerFinalTestEdit.getUpdateBy());
			tHead.setCreateDatetime(breakerFinalTestEdit.getCreateDatetime());
			tHead.setUpdateDatetime(breakerFinalTestEdit.getUpdateDatetime());
			tHead.setWorkstationCode(breakerFinalTestEdit.getWorkstationCode());
			testHeaderService.updateProductTestHead(tHead);
			
			
    
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		
	}

	public String getLocalMessage(String messageCode) {
		Locale myLocale = Locale.SIMPLIFIED_CHINESE;
		ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message", myLocale);
		return bundle.getString(messageCode);
	}

}
