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
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.security.domain.Depart;
import com.proiot.security.domain.Menu;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.security.service.MenuService;
import com.proiot.security.service.impl.MenuServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.utils.session.SessionUtil;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/security")
public class MenuController extends BaseController {
	@Autowired
	private MenuServiceImpl menuService;

	@PostConstruct
	public void register() {
		logger.debug("MenuController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end MenuController will destory");
	}

	@RequestMapping(value = "/menuList.ef")
	public String startPage() {
		return "security/menuList";
	}

	

	
	
	
	@RequestMapping(value = "/ajaxUpdateMenu.ef")
	@ResponseBody
	public Result ajaxUpdateMenu(HttpServletRequest request) {
		
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String parentCode= request.getParameter("parentNode");
		String oper = request.getParameter("oper");
		String userCode= (SessionUtil.getUser(request)).getUserCode();
		String murl= request.getParameter("murl");
		int seqindex= Integer.valueOf(request.getParameter("seqindex")).intValue();
		String screenid=request.getParameter("screenid");
		System.out.println("Menu Controller : single ajaxUpdate.ef seqindex="+seqindex+",url="+murl);
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Menu menu = (Menu) (menuService
					.getById(id));			
			menu.setCode(code);
			menu.setNameCn(nameCn);
			menu.setNameEn(nameEn);
			menu.increaseVersion();
			menu.setUpdateDatetime(new Date());
			menu.setUpdateBy(userCode);
			menu.setSeqindex(seqindex);
			menu.setMurl(murl);
			menu.setScreenid(screenid);
			Result result=menuService.updateMenu(menu);
			System.out.println("screenid="+screenid);
			logger.debug("updatedeparts nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ menu.getVersion());
			result.setRetObject(menu);
			return result;
		}

		if (oper.equalsIgnoreCase("add")) {
			Menu menu = new Menu();
			menu.setCode(code);
			menu.setNameCn(nameCn);
			menu.setNameEn(nameEn);			
			menu.setVersion(1);
			menu.setParentCode(parentCode);
			menu.setUpdateDatetime(new Date());
			menu.setCreateDatetime(new Date());
			menu.setUpdateBy(userCode);
			menu.setCreateBy(userCode);
			menu.setSeqindex(seqindex);
			menu.setMurl(murl);
			menu.setScreenid(screenid);
			Result result=menuService.addMenu(menu);
			System.out.println("controller new departs id="+menu.getId());
			result.setRetObject(menu);
			return result;

		}
		
		return  new Result(Result.Success,getLocalMessage(Result.Success));

		

	}

	
	
	
	@RequestMapping(value = "/ajaxDeleteMenureeeNode.ef")
	@ResponseBody
	public Result ajaxDeleteMenuNode(HttpServletRequest request) {
		System.out
				.println("Menu controller :ajaxDeleteMenureeeNode.ef ");
		String code = request.getParameter("code");
		String parentCode= request.getParameter("parentCode");
		
		System.out.println("Menu controller :ajaxDeleteMenuTreeNode.ef  code= "+code+",parent="+ parentCode);
		
		int id = Integer.valueOf(request.getParameter("id"))
				.intValue();
		User user= SessionUtil.getUser(request);
		Result result=menuService.deleteMenu(id);
		
		if(!result.getResultCode().equals(Result.Success)){
			System.out.println("controller delete err1");
			return result;
		}
		
		return  new Result(Result.Success,getLocalMessage(Result.Success));

	}

	

	

	


	
	public String trimCode(String source){
		String des[]= StringUtils.split(source,".");
		return des[0];
	}

	
    
   @RequestMapping(value = "/menuEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditMenu(HttpServletRequest request) {
		System.out.println("Menu controller :menuEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/security/menuEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Menu menu = new Menu();
			mv.addObject("menu",menu);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Menu menu = menuService.getById(id);
		  mv.addObject("menu",menu);
		}
	
		return mv;
    }
    
    
    
    @RequestMapping(value = "/startMenuTree.ef")	
   	public String startMenuTree(
   			HttpServletRequest request) {
   		return "security/menuTree";

   	}
    
    /****Ztree要求节点有name和isParent***/
    @RequestMapping(value = "/initMenuTree.ef")
	@ResponseBody
	public Object ajaxGetMenuDeptreeRoot(
			HttpServletRequest request) {
		logger.info("Menutree Controller init menu tree List----");
		ArrayList<Menu> retList= new ArrayList<Menu>();
		Menu rootNode= menuService.findByCode("ROOT");
		retList.add(rootNode);
		String str= JSON.toJSONString(rootNode);
		return str;
		

	}

    @RequestMapping(value = "/getMenuNodeChildren.ef")
	@ResponseBody
	public Object ajaxGetNodeChildren(
			HttpServletRequest request) {
		
		System.out.println(this.getClass().getClassLoader().getResource("").getPath());
		logger.info("Menu Controller init  ajaxGetNodeChildren List----");
		String parentCode= request.getParameter("code");
		List rootNode= menuService.getNodeChildren(parentCode);
		System.out.println("nodelist:"+rootNode.size());
		String str= JSON.toJSONString(rootNode);
		System.out.println("get node children="+str);
		//JSON.toJSON(str);
		return  JSON.toJSON(str);

	}
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
    @RequestMapping(value = "/getMenuFullTree.ef")
   	@ResponseBody
   	public Object ajaxGetMenuFulltree(
   			HttpServletRequest request) {
    	logger.info("Menutree Controller init menu tree List----");
		
		Menu rootNode= menuService.findByCode("ROOT");
		rootNode.setOpen(true);
		//@SuppressWarnings("unchecked")
		//List<Menu> childrens= menuService.getNodeChildren(rootNode.getCode());
   		
   		//rootNode.setChildren(childrens);
		
		rootNode= getSubMenu(rootNode);
		String str= JSON.toJSONString(rootNode);
		
		
		
		System.out.println("str="+str);
		//return  JSON.toJSON(str);
		return str;

   	}
    
    private Menu getSubMenu(Menu menu){
    	if(!menu.getHaschild())return menu;
    	@SuppressWarnings("unchecked")
    	List<Menu> childrens= menuService.getNodeChildren(menu.getCode());
        for(Menu subMenu:childrens){
   			subMenu= getSubMenu(subMenu);
   			subMenu.setOpen(true);
   		}
        menu.setChildren(childrens);
        return menu;
    	
    	
    }
    
    
}
