package com.proiot.security.controller;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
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
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.domain.ProductPlan;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.Role;
import com.proiot.security.domain.User;
import com.proiot.security.service.UserService;
import com.proiot.security.service.impl.OrganizationServiceImpl;
import com.proiot.security.service.impl.RoleServiceImpl;
import com.proiot.security.service.impl.SysRoleMenuServiceImpl;
import com.proiot.security.service.impl.UserServiceImpl;
import com.proiot.security.view.OrganizationListExcelView;
import com.proiot.security.view.OrganizationListItext5PDFView;
import com.proiot.security.view.RoleListExcelView;
import com.proiot.security.view.RoleListItext5PDFView;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/security")
public class RoleController  extends BaseController {
	
	
	@Autowired
	private RoleServiceImpl roleService;
	@Autowired
	SysRoleMenuServiceImpl sysRoleMenuService;

	@PostConstruct
	public void register() {
		logger.debug("RoleController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end RoleController will destory");
	}

	@RequestMapping(value = "/roleList.ef")
	public String startPage() {
		return "security/roleList";
	}

	@RequestMapping(value = "/ajaxSearchRoleList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchRoleList(
			HttpServletRequest request) {
		logger.info("RoleController ajaxSearchRoleList----");

		String roleNameEn = request.getParameter("roleNameEn");
		String roleNameCn = request.getParameter("roleNameCn");
		String roleCode = request.getParameter("roleCode");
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

		PaginationSupport page = roleService.findLikeCombindToPage(
				roleCode, roleNameCn, roleNameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	@RequestMapping(value = "/roleEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditRole(HttpServletRequest request) {
		ModelAndView mv = new ModelAndView("/security/roleEdit");
		String idStr=  request.getParameter("id"); 
		System.out.println(" ajaxEditRole idStr="+idStr);
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Role  role= new Role();
			mv.addObject("role",role);
			
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Role role = roleService.getRoleById(id);
		  mv.addObject("role",role);
		}
	
		return mv;
	}
	

	@RequestMapping(value = "/ajaxUpdateRole.ef")
	@ResponseBody
	public String ajaxUpdateRole(HttpServletRequest request) {
		System.out.println("User Controller : single ajaxUpdate.ef ");
		String roleNameEn = request.getParameter("roleNameEn");
		String roleNameCn = request.getParameter("roleNameCn");
		String roleCode = request.getParameter("roleCode");
		String oper = request.getParameter("oper");
		String roleIdStr= request.getParameter("roleId");
		if(roleIdStr!=null ){
			if(roleIdStr.equals("_empty")) roleIdStr=null;
		}
		/*** edit ***/
		roleCode= roleCode.toUpperCase();
		Result validateResult=roleService.validateUpdate(roleIdStr, roleCode, roleNameCn);
	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
	    	return com.alibaba.fastjson.JSON.toJSONString(validateResult);
	    }
	    int roleId = Integer.valueOf(roleIdStr).intValue();
		if (roleId>0) {
			
			Role role = (Role) (roleService
					.getRoleById(roleId));
			if(!roleCode.equalsIgnoreCase(role.getRoleCode())){
				String roleCodeOld= role.getRoleCode();
				sysRoleMenuService.updateRoleCode(roleCodeOld, roleCode);
			}

			role.setRoleCode(roleCode);
			role.setRoleNameCn(roleNameCn);
			role.setRoleNameEn(roleNameEn);
			

			role.increaseVersion();
			role.setUpdateDatetime(new Date());
			roleService.updateRole(role);
			logger.debug("update " + role.toString());
		}

		if (roleId==0) {
			Role role = new Role();

			role.setRoleCode(roleCode);
			role.setRoleNameCn(roleNameCn);
			role.setRoleNameEn(roleNameEn);
			role.setVersion(1);
			role.setUpdateDatetime(new Date());
			role.setCreateDatetime(new Date());
			roleService.addRole(role);

		}
		 Result result = new Result();
		 result.setResultCode(Result.Success);
		 result.setMessage(getLocalMessage(result.getResultCode()));
		 return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@RequestMapping(value = "/ajaxDeleteRoles.ef")
	@ResponseBody
	public String ajaxDeleteRoles(HttpServletRequest request) {
		
		String idStr = request.getParameter("roleId");
		System.out.println("role controller :ajaxDelete roles.ef " +idStr );
		String[] idStrs = StringUtils.split(idStr, ",");
		for (int i = 0; i < idStrs.length; i++) {
			System.out
					.println("role controller :start delete rows  data role:"
							+ idStrs[i]);
			int roleId = Integer.valueOf(idStrs[i])
					.intValue();
			roleService.deleteRole(roleId);
		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportRoleListToExcel.ef")
	public ModelAndView exportRoleListToExcel(HttpServletRequest request) {
		String roleNameEn = request.getParameter("roleNameEn");
		String roleNameCn = request.getParameter("roleNameCn");
		String roleCode = request.getParameter("roleCode");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" export role ListToExcel  rowsPerPageStr:"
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

		List retList = roleService
				.findAllData(roleCode, roleNameCn,
						roleNameEn, orderProperty, orderAsc);

		// return retList;
		RoleListExcelView view = new RoleListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("roleList", retList);
		System.out.println("export to excel retList:"+retList.size());
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportRoleListToPDF.ef")
	public ModelAndView exportOrganizationListToPDF(HttpServletRequest request) {
		String roleNameEn = request.getParameter("roleNameEn");
		String roleNameCn = request.getParameter("roleNameCn");
		String roleCode = request.getParameter("roleCode");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" export role PDF  rowsPerPageStr:"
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

		
		List retList = roleService
				.findAllData(roleCode, roleNameCn,
						roleNameEn, orderProperty, orderAsc);

		// return retList;
		RoleListItext5PDFView view = new RoleListItext5PDFView(PageSize.A4);
		ModelAndView md = new ModelAndView();
		md.addObject("roleList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportRoleCurrentListToExcel.ef")
	public ModelAndView exportRoleCurrentListToExcel(
			HttpServletRequest request) {
		String roleNameEn = request.getParameter("roleNameEn");
		String roleNameCn = request.getParameter("roleNameCn");
		String roleCode = request.getParameter("roleCode");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" export role ToExcel  rowsPerPageStr:"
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

		PaginationSupport page = roleService.findLikeCombindToPage(
				roleCode, roleNameCn, roleNameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("roleList", page.getItems());
		md.setView(new RoleListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportRoleCurrentListToPDF.ef")
	public ModelAndView exportRoleCurrentListToPDF(
			HttpServletRequest request) {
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
		 * (String)(names.nextElement());
		 * System.out.println("request header:"+ename
		 * +","+request.getHeader(ename)); }
		 */

		String roleNameEn = request.getParameter("roleNameEn");
		String roleNameCn = request.getParameter("roleNameCn");
		String roleCode = request.getParameter("roleCode");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" export role ToExcel  rowsPerPageStr:"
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

		PaginationSupport page = roleService.findLikeCombindToPage(
				roleCode, roleNameCn, roleNameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		RoleListItext5PDFView view = new RoleListItext5PDFView(PageSize.A4);
		ModelAndView md = new ModelAndView();
		md.addObject("roleList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadOrganizationList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/**** 支持多文件同时上传 ***/
	@RequestMapping(value = "/ajaxUploadRoleList.ef")
	@ResponseBody
	public FileUploadError ajaxUploadRoleList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Role Controller ajaxUploadRoleList.ef----");
		FileUploadError err = new FileUploadError();
		for (int i = 0; i < files.length; i++) {
			int uploadReturnCode = uploadRoleListByFile(files[i]);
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

	public int uploadRoleListByFile(MultipartFile file) {
		logger.info("uploadRoleListByFile.ef----");
		try {

			if (!file.isEmpty()) {
				logger.info("uploadRoleListByFile.ef- is not empty ,file name:"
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

					title[i] = getCellFormatValue(row.getCell(i));
					logger.debug("uploadRoleListByFile  title:"
							+ title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Role role = new Role();
						role.setRoleCode(getCellFormatValue(row
								.getCell(0)));
						role.setRoleNameEn(getCellFormatValue(row
								.getCell(1)));
						role.setRoleNameCn(getCellFormatValue(row
								.getCell(2)));
						
						role.setUpdateDatetime(new Date());
						role.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(role.getRoleCode())
								&& !StringUtils.isBlank(role
										.getRoleNameCn())
								&& !StringUtils.isBlank(role
										.getRoleNameEn())) {

							System.out.println("role:" + role.toString());
							roleService.addRole(role);
						}
					}
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
			Class exceptionClass = e.getClass();
			System.out.println("upload exception class:"
					+ exceptionClass.getSimpleName());
			return SystemErrorCode.UPLOAD_FILETYPE_FAILED;
		}

		return SystemErrorCode.OK;

	}

	
	
	public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }

}
