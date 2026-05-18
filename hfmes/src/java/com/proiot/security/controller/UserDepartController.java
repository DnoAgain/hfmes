package com.proiot.security.controller;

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
import com.proiot.security.domain.UserDepart;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.security.service.UserDepartService;
import com.proiot.security.service.impl.UserDepartServiceImpl;
import com.proiot.security.service.impl.UserServiceImpl;
import com.proiot.security.view.UserDepartListExcelView;
import com.proiot.security.view.UserDepartListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.util.security.EncryptUtil;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/security")
public class UserDepartController extends BaseController {
	@Autowired
	private UserDepartServiceImpl userDepartService;
	
	@Autowired
	private UserServiceImpl userService;

	@PostConstruct
	public void register() {
		logger.debug("UserDepartController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end UserDepartController will destory");
	}

	@RequestMapping(value = "/userDepartList.ef")
	public String startPage() {
		return "security/userDepartList";
	}

	
	
	
	@RequestMapping(value = "/displayUsersByDepart.ef")
	@ResponseBody
	public ModelAndView displayUsersByDeaprt(
			HttpServletRequest request) {
		String departCode = request.getParameter("departCode");
		System.out.println("displayUsersByDeaprt.ef departCode="+departCode);
		ModelAndView mv = new ModelAndView("/security/userDepartListByDepart");
		mv.addObject("departCode", departCode);
		return mv;

	}
	
	
	
	@RequestMapping(value = "/ajaxSearchUserByDepart.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchUserByDepart(
			HttpServletRequest request) {
		String departCode=  request.getParameter("departCode");
        System.out.println("UserDepart Controller ajaxSearchUserByDepart.ef----"+departCode);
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

		PaginationSupport page = userDepartService. findUserByDepartToPage(
				departCode,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		return page;
	}

	
	
	
	


	@RequestMapping(value = "/ajaxDeleteUserDepartes.ef")
	@ResponseBody
	public String ajaxDeleteUserDepartes(HttpServletRequest request) {
		System.out
				.println("UserDepart controller :ajaxDelete UserDepartes.ef ");
		String userDepartIdStr = request.getParameter("userDepartId");
		String[] userDepartIdStrs = StringUtils.split(userDepartIdStr, ",");
		for (int i = 0; i < userDepartIdStrs.length; i++) {
			System.out
					.println("userDepart controller :start delete rows  data userDepart:"
							+ userDepartIdStrs[i]);
			int userDepartId = Integer.valueOf(userDepartIdStrs[i])
					.intValue();
			userDepartService.deleteUserDepart(userDepartId);
		}
		String successStr = "0";
		return successStr;

	}
	
	@RequestMapping(value = "/AddUserDeaprt.ef")
    @ResponseBody 
    public ModelAndView   addUserDepart(HttpServletRequest request) {
		ModelAndView mv = new ModelAndView("/security/editUserDepart");
		String departCode=  request.getParameter("departCode");
		UserDepart ud = new UserDepart();
		ud.setDepartCode(departCode);
		User user = new User();
		mv.addObject("userDepart",ud);
		mv.addObject("user",user);
		return mv; 
    }
	
	@RequestMapping(value = "/editUserDepart.ef")
    @ResponseBody 
    public ModelAndView   editUserDepart(HttpServletRequest request) {
		ModelAndView mv = new ModelAndView("/security/editUserDepart");
		
		int id = Integer.valueOf(request.getParameter("id")).intValue();
		UserDepart ud = userDepartService.getById(id);
		String userCode= ud.getUserCode();
		User user = userService.findUserByUserCode(userCode);
		
		mv.addObject("userDepart",ud);
		mv.addObject("user",user);
		
		return mv; 
    }
	
	
	@RequestMapping(value = "/saveUserToDepart.ef")
    @ResponseBody 
    public Result   saveUserToDepart(HttpServletRequest request) {
    	
    	String userNameEN = request.getParameter("userNameEN");
		String userNameCN = request.getParameter("userNameCN");
		String userCode = request.getParameter("userCode");
		String email = request.getParameter("email");
    	String departCode= request.getParameter("departCode");
    	String id= request.getParameter("id");
    	String password =request.getParameter("password");
    	String enable=request.getParameter("enable");
    	System.out.println("saveUserToDepart  id="+id);
    
    	if(id==null || id.trim().length()==0 || id.equalsIgnoreCase("0")){
    		User user = new User();
        	user.setUserCode(userCode);
        	user.setUserNameCN(userNameCN);
        	user.setUserNameEN(userNameEN);
        	user.setEmail(email);
        	user.setPassword(password);
        	user.setEnable(Short.valueOf(enable).shortValue());
	    	
	    	Result result= userService.addUser(user);
	    	
	    	System.out.println("after add user result="+result.getResultCode());
	    	if(!result.getResultCode().equalsIgnoreCase(Result.Success)){
	    		result.setMessage(getLocalMessage(result.getResultCode()));
	    		return result;
	    	}
	    	
	    	user= (User)result.getRetObject();
	    	
	    	result=userDepartService.addUserDepart(user, departCode);
	    	return result;
    	}else{
    		
    		System.out.println("update userCode="+userCode);
    		String userId= request.getParameter("userId");
    		User user =  userService.getUserById(Integer.valueOf(userId).intValue());
    		user.setUserCode(userCode);
        	user.setUserNameCN(userNameCN);
        	user.setUserNameEN(userNameEN);
        	user.setEmail(email);
        	user.setPassword(EncryptUtil.encryptPassword(password));
        	user.setEnable(Short.valueOf(enable).shortValue());
        	Result result=userService.updateUser(user);
    		if(!result.getResultCode().equalsIgnoreCase(Result.Success)){
	    		result.setMessage(getLocalMessage(result.getResultCode()));
	    		return result;
	    	}
    		UserDepart ud= userDepartService.getById(Integer.valueOf(id).intValue());
    		ud.setUserCode(userCode);
    		ud.setNameCn(userNameCN);
    		ud.setNameEn(userNameEN);
    		
    		
    		Result result2=userDepartService.updateUserDepart(ud);
    		return result2;
    		
    	}
       
    }
	
	
	
	
	

	
	

	

	
	public String trimCode(String source){
		String des[]= StringUtils.split(source,".");
		return des[0];
	}

	
    
   @RequestMapping(value = "/userDepartEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditUserDepart(HttpServletRequest request) {
		System.out.println("UserDepart controller :userDepartEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/security/userDepartEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			UserDepart userDepart = new UserDepart();
			mv.addObject("userDepart",userDepart);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  UserDepart userDepart = userDepartService.getById(id);
		  mv.addObject("userDepart",userDepart);
		}
	
		return mv;
    }
    
   
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
