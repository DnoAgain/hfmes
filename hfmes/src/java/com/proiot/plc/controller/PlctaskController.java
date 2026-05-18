package com.proiot.plc.controller;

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
import com.proiot.plc.domain.PlcAskplatform;
import com.proiot.plc.domain.Plctask;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.service.PlctaskService;
import com.proiot.plc.service.impl.PlctaskServiceImpl;
import com.proiot.bas.domain.Platform;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.PlatformServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.plc.view.PlctaskListExcelView;
import com.proiot.plc.view.PlctaskListItext5PDFView;
import com.proiot.rgv.domain.Movetask;
import com.proiot.rgv.service.impl.MovetaskServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/plc")
public class PlctaskController extends BaseController {
	@Autowired
	private PlctaskServiceImpl plctaskService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("PlctaskController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end PlctaskController will destory");
	}

	@RequestMapping(value = "/plctaskList.ef")
	@ResponseBody
	public ModelAndView startPage() {
		ModelAndView mv = new ModelAndView("plc/plctaskList");
		return mv;
		// return "plc/plctaskList";
	}

	@RequestMapping(value = "/ajaxSearchPlctaskList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchPlctaskList(HttpServletRequest request) {
		logger.info("Plctask Controller ajaxSearch Plctask List----");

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

		PaginationSupport page = plctaskService.findLikeCombindToPage(code, nameCn, nameEn, startIndex, rowsPerPage,
				orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxSearchPlctaskList2.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchPlctaskList2(HttpServletRequest request) {
		logger.info("Plctask Controller ajaxSearch Plctask List----");

		String bytePosStr = request.getParameter("bytepos");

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

		PaginationSupport page = plctaskService.searchCombindToPage(bytePosStr, startIndex, rowsPerPage, orderProperty,
				orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdatePlctask.ef")
	@ResponseBody
	public String ajaxUpdatePlctask(HttpServletRequest request) {
		System.out.println("Plctask Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id")).intValue();
			Plctask plctask = (Plctask) (plctaskService.getById(id));

			plctask.setCode(code);
			plctask.setNameCn(nameCn);
			plctask.setNameEn(nameEn);

			plctask.increaseVersion();
			plctask.setUpdateDatetime(new Date());
			plctaskService.updatePlctask(plctask);
			logger.debug("updateplctask nameCn=" + nameCn + ",nameEn=" + nameEn + ",version=" + plctask.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Plctask plctask = new Plctask();
			plctask.setCode(code);
			plctask.setNameCn(nameCn);
			plctask.setNameEn(nameEn);
			plctask.setVersion(1);
			plctask.setUpdateDatetime(new Date());
			plctask.setCreateDatetime(new Date());
			plctaskService.addPlctask(plctask);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeletePlctaskes.ef")
	@ResponseBody
	public String ajaxDeletePlctaskes(HttpServletRequest request) {
		System.out.println("Plctask controller :ajaxDelete Plctaskes.ef ");
		String plctaskIdStr = request.getParameter("plctaskId");
		String[] plctaskIdStrs = StringUtils.split(plctaskIdStr, ",");
		for (int i = 0; i < plctaskIdStrs.length; i++) {
			System.out.println("plctask controller :start delete rows  data plctask:" + plctaskIdStrs[i]);
			int plctaskId = Integer.valueOf(plctaskIdStrs[i]).intValue();
			// plctaskService.deletePlctask(plctaskId);

			Result result = plctaskService.deletePlctask(plctaskId);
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

	public String trimCode(String source) {
		String des[] = StringUtils.split(source, ".");
		return des[0];
	}

	@RequestMapping(value = "/plctaskEdit.ef")
	@ResponseBody
	public ModelAndView ajaxEditPlctask(HttpServletRequest request) {
		System.out.println("Plctask controller :plctaskEdit.ef ");

		ModelAndView mv = new ModelAndView("/plc/plctaskEdit");
		String idStr = request.getParameter("id");

		if (StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)) {
			Plctask plctask = new Plctask();
			mv.addObject("plctask", plctask);
		} else {
			int id = Integer.valueOf(idStr).intValue();
			Plctask plctask = plctaskService.getById(id);
			mv.addObject("plctask", plctask);
		}

		return mv;
	}

	@RequestMapping(value = "/plctaskCopy.ef")
	@ResponseBody
	public ModelAndView ajaxEditPlctaskCopy(HttpServletRequest request) {

		ModelAndView mv = new ModelAndView("/plc/plctaskEdit");
		String idStr = request.getParameter("id");
		int id = Integer.valueOf(idStr).intValue();
		Plctask plctask = plctaskService.getById(id);
		plctask.setId(0);
		mv.addObject("plctask", plctask);

		return mv;
	}

	@RequestMapping(value = "/ajaxSavePlctaskDetail.ef")
	@ResponseBody
	public String ajaxSavePlctaskDetail(@Valid Plctask plctask, BindingResult bindingResult,
			HttpServletRequest request) {
		logger.debug("update Plctask  to update :=" + plctask.toString());
		if (bindingResult.hasErrors()) {
			Result result = new Result();
			result.setResultCode("ValidationError");
			result.setMessage(getLocalMessage("ValidationError"));
			List<FieldError> errList = bindingResult.getFieldErrors();
			ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
			for (FieldError fieldError : errList) {
				String errCode = "plctask." + fieldError.getField() + "." + fieldError.getCode();
				BaseError basErr = new BaseError();
				basErr.setFieldName(fieldError.getField());
				basErr.setCodeName(fieldError.getCode());
				basErr.setDescription(getLocalMessage(errCode));
				baseErrList.add(basErr);
			}
			result.setBaseErrors(baseErrList);

			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		User user = (User) (request.getSession().getAttribute("user"));
		plctask.setUpdateBy(user.getUserCode());
		Result validateResult = plctaskService.validateUpdate(plctask);
		if (!validateResult.getResultCode().equalsIgnoreCase(Result.Success)) {
			validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(validateResult);
		}
		if (plctask.getId() <= 0) {

			plctask.setCreateBy(user.getUserCode());

			Result result = plctaskService.addPlctask(plctask);
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		} else {
			Plctask plctaskEdit = (Plctask) (plctaskService.getById(plctask.getId()));
			String createByOrginal = plctaskEdit.getCreateBy();
			Date creteDatetimeOrginal = plctaskEdit.getCreateDatetime();
			if (plctaskEdit.getVersion() != plctask.getVersion()) {
				Result result = new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}

			plctaskEdit.setId(plctask.getId());
			plctaskEdit.setBytepos(plctask.getBytepos());
			plctaskEdit.setBytevalue(plctask.getBytevalue());
			plctaskEdit.setCode(plctask.getCode());
			plctaskEdit.setNameEn(plctask.getNameEn());
			plctaskEdit.setNameCn(plctask.getNameCn());
			plctaskEdit.setCreateBy(plctask.getCreateBy());
			plctaskEdit.setUpdateBy(plctask.getUpdateBy());
			plctaskEdit.setCreateDatetime(plctask.getCreateDatetime());
			plctaskEdit.setUpdateDatetime(plctask.getUpdateDatetime());
			plctaskEdit.setVersion(plctask.getVersion());
			plctaskEdit.setPriority(plctask.getPriority());
			plctaskEdit.setStartTime(plctask.getStartTime());
			plctaskEdit.setEndTime(plctask.getEndTime());

			// plctaskEdit.setCode(plctask.getCode());
			// plctaskEdit.setNameCn(plctask.getNameCn());
			// plctaskEdit.setNameEn(plctask.getNameEn());

			plctaskEdit.increaseVersion();
			plctaskEdit.setUpdateDatetime(new Date());
			plctaskEdit.setUpdateBy(user.getUserCode());

			plctaskEdit.setCreateBy(createByOrginal);
			plctaskEdit.setCreateDatetime(creteDatetimeOrginal);
			Result result = plctaskService.updatePlctask(plctaskEdit);
			result.setMessage(result.getResultCode());
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	}

	@Autowired
	MovetaskServiceImpl movetaskService;

	@RequestMapping(value = "/sendStationManualCommand.ef")
	@ResponseBody
	public String sendStationManualCommand(HttpServletRequest request) {
		logger.debug("sendStationManualCommand=");

		String macAddr = request.getParameter("wkmacAddr");
		String commandData = request.getParameter("commandData");
		int stationAddr = 0;
		if (StringUtils.isNotBlank(macAddr) && StringUtils.isNumeric(macAddr)) {
			stationAddr = Integer.valueOf(macAddr).intValue();
			if (stationAddr == 0) {
				stationAddr = 1; /** st0 equals st1 **/
			}
		}
		int ds = getCommandValue(commandData, stationAddr);

		if (stationAddr >= 0 && stationAddr < 25 && ds >= 0) {

			Plctask plctask = new Plctask();
			plctask.setBytepos(stationAddr + 89); /** the 89 is defined in plc data address **/
			plctask.setBytevalue(ds);
			if (commandData.equalsIgnoreCase("RGVREQUEST")) {
				plctask.setBytepos(114);
			}

			plctaskService.addPlctask(plctask);
			if (commandData.equalsIgnoreCase("STATIONRESET")) {
				/** clear the target of source station **/
				plctask = new Plctask();
				plctask.setBytepos((stationAddr - 1) * 2);
				plctask.setBytevalue(0);
				plctaskService.addPlctask(plctask);
				Movetask mt = movetaskService.findMovetaskNewSource(stationAddr);
				if (mt != null)
					movetaskService.deleteMovetask(mt.getId());
			}
			Result result = new Result(Result.Success);
			result.setMessage(result.getResultCode());
			return com.alibaba.fastjson.JSON.toJSONString(result);
		} else {
			Result result = new Result(Result.Failed);
			result.setMessage(result.getResultCode());
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	}

	private int getCommandValue(String commandData, int macAddr) {
		if (commandData.equalsIgnoreCase("STATIONCLEAR")) {
			return 0;
		}
		if (commandData.equalsIgnoreCase("MOVEIN")) {
			return 1;
		}
		if (commandData.equalsIgnoreCase("MOVEOUT")) {
			return 2;
		}
		if (commandData.equalsIgnoreCase("STATIONRESET")) {
			return 4;
		}

		if (commandData.equalsIgnoreCase("ONLINEMOTOR")) {
			return 8;
		}
		if (commandData.equalsIgnoreCase("OFFLINEMOTOR")) {
			return 16;
		}
		if (commandData.equalsIgnoreCase("AIRLIFTUP")) {
			return 32;
		}
		if (commandData.equalsIgnoreCase("AIRLIFTDOWN")) {
			return 64;
		}

		if (commandData.equalsIgnoreCase("ZUGELIFTUP")) {
			return 8;
		}
		if (commandData.equalsIgnoreCase("ZUGELIFTDOWN")) {
			return 16;
		}
		if (commandData.equalsIgnoreCase("ST1ONLINEMOTOR")) {
			return 32;
		}

		if (commandData.equalsIgnoreCase("ST1OFFLINEMOTOR")) {
			return 64;
		}

		if (commandData.equalsIgnoreCase("RGVREQUEST")) {
			return macAddr;
		}

		return -1;
	}

	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;

	@RequestMapping(value = "/updateResetStation.ef")
	@ResponseBody
	public String updateResetStation(HttpServletRequest request) {
		User currentUser = (User) (request.getSession().getAttribute("user"));
		String wkaddrstr = request.getParameter("wkmacAddr");
		if (StringUtils.isBlank(wkaddrstr)) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		if (!StringUtils.isNumeric(wkaddrstr)) {
			Result result = new Result();
			result.setResultCode("NeedNumeric");
			result.setMessage(getLocalMessage("NeedNumeric"));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		ProductlineWorkstation wkfrom = productlineWorkstationService.getbyMacAddr(Integer.valueOf(wkaddrstr));
		if (wkfrom == null) {
			Result result = new Result();
			result.setResultCode(Result.NoDataFound);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		int askMacaddr = Integer.valueOf(wkaddrstr);
		Plctask task = new Plctask();
		task.setBytepos(126);
		task.setBytevalue(askMacaddr);
		task.setStatus(0);
		plctaskService.addPlctask(task);

		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@RequestMapping(value = "/updateResetRgv.ef")
	@ResponseBody
	public String updateResetRgv(HttpServletRequest request) {
		User currentUser = (User) (request.getSession().getAttribute("user"));
		String agvStr = request.getParameter("agvNum");

		if (StringUtils.isBlank(agvStr)) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		if (!StringUtils.isNumeric(agvStr)) {
			Result result = new Result();
			result.setResultCode("NeedNumeric");
			result.setMessage(getLocalMessage("NeedNumeric"));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		int agvNum = Integer.valueOf(agvStr);

		Plctask task = new Plctask();
		task.setBytepos(136);
		task.setBytevalue(2);
		task.setStatus(0);
		plctaskService.addPlctask(task);

		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@RequestMapping(value = "/updateClearRGVTask.ef")
	@ResponseBody
	public String updateClearStation(HttpServletRequest request) {
		User currentUser = (User) (request.getSession().getAttribute("user"));
		String agvStr = request.getParameter("agvNum");

		if (StringUtils.isBlank(agvStr)) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		if (!StringUtils.isNumeric(agvStr)) {
			Result result = new Result();
			result.setResultCode("NeedNumeric");
			result.setMessage(getLocalMessage("NeedNumeric"));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		int agvNum = Integer.valueOf(agvStr);
		if (agvNum == 1) {

			Plctask task = new Plctask();
			task.setBytepos(130);
			task.setBytevalue(0);
			task.setStatus(0);
			plctaskService.addPlctask(task);

		}
		if (agvNum == 2) {
			Plctask task = new Plctask();
			task.setBytepos(447);
			task.setBytevalue(1);
			task.setStatus(0);
			plctaskService.addPlctask(task);

			plctaskService.addPlctask(task);
		}

		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@Autowired
	PlatformServiceImpl platformService;

	@RequestMapping(value = "/addBindStation.ef")
	@ResponseBody
	public String addBindStation(HttpServletRequest request) {
		String wkaddrstr = request.getParameter("wkaddr");
		String platfromstr = request.getParameter("platform");
		int wkaddr = Integer.valueOf(wkaddrstr);
		int platform = Integer.valueOf(platfromstr);
		System.out.println("bind wk=" + wkaddr + "," + platform);
		Plctask task1 = new Plctask();
		task1.setBytepos(wkaddr * 4-2);
		task1.setBytevalue(platform / 256);
		plctaskService.addPlctask(task1);
		Plctask task2 = new Plctask();
		task2.setBytepos(wkaddr * 4-1);
		task2.setBytevalue(platform % 256);
		plctaskService.addPlctask(task2);
		/*
		 * Plctask task3=new Plctask(); task3.setBytepos(wkaddr*6+5); Platform
		 * item=platformService.findByCode(platfromstr); if(item!=null) {
		 * if(item.getPlatformType()==0) {
		 *//*** hua qiao **/
		/*
		 * task3.setBytevalue(101); } if(item.getPlatformType()==2) {
		 *//** pingban **//*
							 * task3.setBytevalue(102); } }else { task3.setBytevalue(0); } if(platform>200)
							 * {
							 * 
							 * }else { task3.setBytevalue(102); }
							 * 
							 * plctaskService.addPlctask(task3);
							 */

		Result result = new Result(Result.Success);
		result.setMessage(result.getResultCode());
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	public String getLocalMessage(String messageCode) {
		Locale myLocale = Locale.SIMPLIFIED_CHINESE;
		ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message", myLocale);
		return bundle.getString(messageCode);
	}

}
