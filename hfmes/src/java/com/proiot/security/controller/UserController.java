package com.proiot.security.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;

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
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.Role;
import com.proiot.security.domain.SysUserRole;
import com.proiot.security.domain.User;
import com.proiot.security.domain.UserDepart;
import com.proiot.security.service.UserService;
import com.proiot.security.service.impl.RoleServiceImpl;
import com.proiot.security.service.impl.SysUserRoleServiceImpl;
import com.proiot.security.service.impl.UserDepartServiceImpl;
import com.proiot.security.service.impl.UserServiceImpl;
import com.proiot.security.view.OrganizationListExcelView;
import com.proiot.security.view.OrganizationListItext5PDFView;
import com.proiot.security.view.UserListExcelView;
import com.proiot.security.view.UserListItext5PDFView;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/security")
public class UserController extends BaseController {
	@Autowired
	private UserServiceImpl userService;
	
	@Autowired
	private  UserDepartServiceImpl userDepartService;
	@Autowired
	RoleServiceImpl roleService;
	@Autowired
	private  SysUserRoleServiceImpl userRoleService;
	
	@PostConstruct
	public void register() {
		logger.debug("UserController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end UserController will destory");
	}

	@RequestMapping(value = "/userList.ef")
	public String startPage() {
		return "security/userList";
	}

	@RequestMapping(value = "/ajaxSearchUserList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchUserList(HttpServletRequest request) {
		logger.info("UserController ajaxSearchUserList----");

		String userNameEN = request.getParameter("userNameEN");
		String userNameCN = request.getParameter("userNameCN");
		String userCode = request.getParameter("userCode");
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
        
		PaginationSupport page = userService.findLikeCombindToPage(userCode,
				userNameCN, userNameEN, startIndex, rowsPerPage, orderProperty,
				orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	
	
	@RequestMapping(value = "/ajaxUpdateUser.ef")
    @ResponseBody 
    public String   ajaxUpdateUser(HttpServletRequest request) {
    	System.out.println("User Controller : single ajaxUpdate.ef ");
    	String userNameEN = request.getParameter("userNameEN");
		String userNameCN = request.getParameter("userNameCN");
		String userCode = request.getParameter("userCode");
		String email = request.getParameter("email");
    	
    	String oper= request.getParameter("oper");/***edit***/
    	if(oper.equalsIgnoreCase("edit")){
    		int userId =  Integer.valueOf( request.getParameter("id")).intValue();
    		User user =(User)( userService.getUserById(userId));
    		logger.debug("user password"+user.getPassword());
    		user.setUserCode(userCode);
    		user.setUserNameCN(userNameCN);
    		user.setUserNameEN(userNameEN);
    		user.setEmail(email);
    		
        	
        	user.increaseVersion();
        	user.setUpdateDatetime(new Date());
        	/*dataTypeService.updateDataType(dataType);*/
        	userService.updateUser(user);
        	logger.debug("update user  userNameCn="+userNameCN+",userEn="+userNameEN+",version="+user.getVersion());
    	}
    	
    /**通过注册用户***/	
    /*	if(oper.equalsIgnoreCase("add")){
    		DataType dataType= new DataType();
        	dataType.setDataTypeCode(typeCode);
        	dataType.setNameCn(nameCn);
        	dataType.setNameEn(nameEn);
        	dataType.setVersion(1);
        	dataType.setUpdateDatetime(new Date());
        	dataType.setCreateDatetime(new Date());
        	dataTypeService.addDataType(dataType);
        	System.out.println("nameCn="+nameCn+",nameEn="+nameEn+",version="+dataType.getVersion());
    	}*/
    	
    	String successStr="0";
    	return successStr;
    	
       
    }
	
	@RequestMapping(value = "/ajaxDeleteUsers.ef")
    @ResponseBody 
    public String   ajaxDeleteUsers(HttpServletRequest request) {
    	System.out.println("user controller :ajaxDeleteUsers.ef ");
    	String userIdStr=  request.getParameter("userId");
    	String[] userIdStrs= StringUtils.split(userIdStr,",");
    	for(int i=0; i<userIdStrs.length;i++){
    	  System.out.println("usercontroller :start delete rows  dataUser:" +  userIdStrs[i] );
    	  int dataTypeId = Integer.valueOf(  userIdStrs[i]).intValue();
    	  userService.deleteUser(dataTypeId);
    	}
    	String successStr="0";
    	return successStr;
    	
       
    }
	
	@RequestMapping(value = "/userEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditUser(HttpServletRequest request) {
		System.out.println("user controller :userEWdit.ef ");
    	/*
    	String userIdStr=  request.getParameter("userId");
    	String[] userIdStrs= StringUtils.split(userIdStr,",");
    	for(int i=0; i<userIdStrs.length;i++){
    	  System.out.println("usercontroller :start delete rows  dataUser:" +  userIdStrs[i] );
    	  int dataTypeId = Integer.valueOf(  userIdStrs[i]).intValue();
    	  userService.deleteUser(dataTypeId);
    	}
    	String successStr="0";
    	return successStr;*/
		
		ModelAndView mv = new ModelAndView("/security/userEdit");
		String userIdStr=  request.getParameter("id"); 
		int userId = Integer.valueOf( userIdStr).intValue();
		User user = userService.getUserById(userId);
		user.setPassword("");
		user.setRePassword("");
		mv.addObject("user",user);
		return mv;
    	
       
    }

	@RequestMapping(value = "/ajaxSaveUserDetail.ef")
    @ResponseBody 
    public String   ajaxSaveUserDetail(@Valid   User user,BindingResult bindingResult,HttpServletRequest request) {
    	/*System.out.println("User Controller : single ajaxSaveUserDetail ");
    	String userNameEN = request.getParameter("userNameEN");
		String userNameCN = request.getParameter("userNameCN");
		String userCode = request.getParameter("userCode");
		String email = request.getParameter("email");
    	
    	int userId =  Integer.valueOf( request.getParameter("id")).intValue();
    	User user =(User)( userService.getUserById(userId));
    	logger.debug("user password"+user.getPassword());
    	user.setUserCode(userCode);
    	user.setUserNameCN(userNameCN);
    	user.setUserNameEN(userNameEN);
    	user.setEmail(email);*/
		User userEdit= (User)( userService.getUserById(user.getUserId()));
		userEdit.setUserCode(user.getUserCode());
		userEdit.setUserNameCN(user.getUserNameCN());
		userEdit.setUserNameEN(user.getUserNameEN());
		userEdit.setEmail(user.getEmail());
		userEdit.increaseVersion();
		userEdit.setUpdateDatetime(new Date());
        userService.updateUser(userEdit);
        logger.debug("update user  userNameCn="+user.toString());
    	String successStr="0";
    	return successStr;    	
       
    }
	@RequestMapping(value = "/exportUserListToExcel.ef")
	public ModelAndView exportUserListToExcel(HttpServletRequest request) {
		String userNameEn = request.getParameter("userNameEn");
		String userNameCn = request.getParameter("userNameCn");
		String userCode = request.getParameter("userCode");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportUserListToExcel  rowsPerPageStr:"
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

		List retList = userService
				.findAllData(userCode, userNameCn,
						userNameEn, orderProperty, orderAsc);

		// return retList;
		UserListExcelView view = new UserListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("userList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportUserListToPDF.ef")
	public ModelAndView exportUserListToPDF(HttpServletRequest request) {
		String userNameEn = request.getParameter("userNameEn");
		String userNameCn = request.getParameter("userNameCn");
		String userCode = request.getParameter("userCode");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportUserListToExcel  rowsPerPageStr:"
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

		List retList = userService
				.findAllData(userCode, userNameCn,
						userNameEn, orderProperty, orderAsc);
		UserListItext5PDFView view = new UserListItext5PDFView(PageSize.A4);
		ModelAndView md = new ModelAndView();
		md.addObject("userList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportUserCurrentListToExcel.ef")
	public ModelAndView exportOrganizationCurrentListToExcel(
			HttpServletRequest request) {
		String userNameEn = request.getParameter("userNameEn");
		String userNameCn = request.getParameter("userNameCn");
		String userCode = request.getParameter("userCode");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportUserListToExcel  rowsPerPageStr:"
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

		PaginationSupport page = userService
				.findLikeCombindToPage(
						userCode, userNameCn, userNameEn,
						startIndex, rowsPerPage, orderProperty, orderAsc);
		List retList = page.getItems();
		// return retList;
		UserListExcelView view = new UserListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("userList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportUserCurrentListToPDF.ef")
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
		
        String userNameEn = request.getParameter("userNameEn");
		String userNameCn = request.getParameter("userNameCn");
		String userCode = request.getParameter("userCode");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportUserListToExcel  rowsPerPageStr:"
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

		PaginationSupport page = userService
				.findLikeCombindToPage(
						userCode, userNameCn, userNameEn,
						startIndex, rowsPerPage, orderProperty, orderAsc);
		List retList = page.getItems();
		// return retList;
		UserListItext5PDFView view = new UserListItext5PDFView(PageSize.A4);
		ModelAndView md = new ModelAndView();
		md.addObject("userList", retList);
		md.setView(view);
		return md;
	}
	
	@RequestMapping(value = "/ajaxUploadUserList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadUserList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("User Controller ajaxUploadList----");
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
		logger.info("upload User tByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("User Controller ajaxUpload User List.ef- is not empty ,file name:"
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
				Sheet  sheet = wb.getSheetAt(2);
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
					for (int i = 2; i <= rowNum; i++) {
						row = sheet.getRow(i);
						User user = new User();
						String userCodeString = getCellFormatValue(row.getCell(2));
						int index = userCodeString.indexOf(".");
						String userCode="";
						if (index >0) {
							userCode = userCodeString.substring(0, index);
						}else {
							userCode = userCodeString;
						}
						
						if (userCode.isEmpty()) {
							continue;
						}
						user.setUserCode(userCode);
					    String roleName = getCellFormatValue(row.getCell(3));
					    String nameCn = getCellFormatValue(row.getCell(1));
						user.setUserNameCN(nameCn);
						user.setUpdateDatetime(new Date());
						user.setCreateDatetime(new Date());
						user.setPassword("");
						if (!StringUtils.isBlank(user.getUserCode())
								&& ! StringUtils.isBlank(user.getUserNameCN())
								) {

							System.out.println("user:" + user.toString());
							//userService.registerUser(user);
							userService.addUser(user);
							UserDepart ud=new UserDepart();
							ud.setUserCode(userCode);
							ud.setNameCn(nameCn);
							ud.setDepartCode("prod");
							userDepartService.addUserDepart(ud);
							Role role=(Role) roleService.getByProperty(Role.class, "roleNameCn", roleName);
							SysUserRole item=new SysUserRole();
							item.setRoleCode(role.getRoleCode());
							item.setUserCode(userCode);
							userRoleService.addSysUserRole(item);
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
