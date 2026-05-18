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
import com.proiot.security.domain.SysRoleMenu;
import com.proiot.security.domain.SysUserRole;
import com.proiot.security.domain.UserDepart;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.security.service.SysUserRoleService;
import com.proiot.security.service.impl.RoleServiceImpl;
import com.proiot.security.service.impl.SysUserRoleServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/security")
public class SysUserRoleController extends BaseController {
	@Autowired
	private SysUserRoleServiceImpl sysUserRoleService;
	
	@Autowired
	private RoleServiceImpl roleService;

	@PostConstruct
	public void register() {
		logger.debug("SysUserRoleController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end SysUserRoleController will destory");
	}

	
    
    @RequestMapping(value = "/editUserRole.ef")
    @ResponseBody 
    public ModelAndView   editUserRole(HttpServletRequest request) {
		ModelAndView mv = new ModelAndView("/security/editUserRole");
		String userCode= request.getParameter("userCode");
		List list = roleService.getRoleListForEdit(userCode);
		System.out.println("editUserRole.ef list size="+list.size());
		mv.addObject("roleList",list);
		mv.addObject("userCode",userCode);
		return mv; 
    }
    
   
    
    @RequestMapping(value = "/saveUserRoles.ef")
   	@ResponseBody
   	public Result saveUseRole(
   			HttpServletRequest request) {
		String userCode = request.getParameter("userCode");		
		
		String roleCodes[]=request.getParameterValues("roleCode");
		
		sysUserRoleService.deleteUserRolesByUser(userCode);
		User user= (User)(request.getSession().getAttribute("user"));
		for(int i=0;i<roleCodes.length;i++){
			//System.out.println(roleCode+","+ids[i]+","+nameCns[i]+","+nameEns[i]);
			SysUserRole m= new SysUserRole();	
			m.setCreateBy(user.getUserCode());
			m.setCreateDatetime(new Date());
			m.setUpdateBy(user.getUserCode());
			m.setUpdateDatetime(new Date());
			m.setRoleCode(roleCodes[i]);
			m.setUserCode(userCode);
			m.setVersion(0);
			sysUserRoleService.addSysUserRole(m);
		}
		
		Result result = new Result(Result.Success);
		return result;

   	}
    
    
    
}
