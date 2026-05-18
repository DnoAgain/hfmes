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

import com.alibaba.fastjson.JSON;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.security.domain.Menu;
import com.proiot.security.domain.SysRoleMenu;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.security.service.SysRoleMenuService;
import com.proiot.security.service.impl.MenuServiceImpl;
import com.proiot.security.service.impl.SysRoleMenuServiceImpl;
import com.proiot.security.view.SysRoleMenuListExcelView;
import com.proiot.security.view.SysRoleMenuListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/security")
public class SysRoleMenuController extends BaseController {
	@Autowired
	private SysRoleMenuServiceImpl sysRoleMenuService;
	
	@Autowired
	private MenuServiceImpl menuService;

	@PostConstruct
	public void register() {
		logger.debug("SysRoleMenuController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end SysRoleMenuController will destory");
	}

	@RequestMapping(value = "/sysRoleMenuList.ef")
	public String startPage() {
		return "security/sysRoleMenuList";
	}
	
	
	@RequestMapping(value = "/menuByRole.ef")
	public ModelAndView getMenuByRole(HttpServletRequest request) {
		String roleCode= request.getParameter("roleCode");
		System.out.println("getMenuByRole roleCode="+roleCode);
		ModelAndView md = new ModelAndView("/security/RoleAssignMenuTree");
		md.addObject("roleCode",roleCode);
		return md;
		
	}

	
	

	
	
	
	
	
	public String trimCode(String source){
		String des[]= StringUtils.split(source,".");
		return des[0];
	}

	
    
   @RequestMapping(value = "/sysRoleMenuEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditSysRoleMenu(HttpServletRequest request) {
		System.out.println("SysRoleMenu controller :sysRoleMenuEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/security/sysRoleMenuEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			SysRoleMenu sysRoleMenu = new SysRoleMenu();
			mv.addObject("sysRoleMenu",sysRoleMenu);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  SysRoleMenu sysRoleMenu = sysRoleMenuService.getById(id);
		  mv.addObject("sysRoleMenu",sysRoleMenu);
		}
	
		return mv;
    }
    
    
    
    
    @RequestMapping(value = "/getRoleMenuFullTree.ef")
   	@ResponseBody
   	public Object ajaxGetMenuFulltree(
   			HttpServletRequest request) {
    	logger.info("Menutree Controller init menu tree List----");
    	String roleCode = request.getParameter("roleCode");
		
		Menu rootNode= menuService.GetMenuFulltree(roleCode);
		
		return JSON.toJSONString(rootNode);

   	}
    
    
    
   
    
    
    
    @RequestMapping(value = "/saveRoleMenu.ef")
   	@ResponseBody
   	public Result saveRoleMenu(
   			HttpServletRequest request) {
		String roleCode = request.getParameter("roleCode");		
		String ids[] = request.getParameterValues("menuId");
		String codes[]=request.getParameterValues("menuCode");
		String nameCns[]=request.getParameterValues("menuNameCn");
		String nameEns[]=request.getParameterValues("menuNameEn");
		sysRoleMenuService.dropSysRoleMenu(roleCode);
		 User user= (User)(request.getSession().getAttribute("user"));
		for(int i=0;i<ids.length;i++){
			//System.out.println(roleCode+","+ids[i]+","+nameCns[i]+","+nameEns[i]);
			SysRoleMenu m= new SysRoleMenu();	
			m.setCreateBy(user.getUserCode());
			m.setCreateDatetime(new Date());
			m.setUpdateBy(user.getUserCode());
			m.setUpdateDatetime(new Date());
			m.setRoleCode(roleCode);
			m.setMenuCode(codes[i]);
			m.setMenuNamecn(nameCns[i]);
			m.setMenuNameen(nameEns[i]);
			m.setVersion(0);
			sysRoleMenuService.addSysRoleMenu(m);
		}
		
		Result result = new Result(Result.Success);
		return result;

   	}
    
    
    
    
    
}
