package com.proiot.security.controller;

import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.security.domain.User;
import com.proiot.security.service.UserService;
import com.proiot.security.service.impl.SysUserRoleServiceImpl;
import com.proiot.security.service.impl.UserServiceImpl;
import com.proiot.util.security.EncryptUtil;

@Controller
@RequestMapping(value = "/admin")
public class LoginController extends BaseController {

    @Autowired
    private UserServiceImpl  userService;
    
    @Autowired
    private ProductlineWorkstationServiceImpl workStationService;
    
    @Autowired
    private SysUserRoleServiceImpl userRoleService;
    
    @PostConstruct
	public void register(){
		logger.debug("LoginController is created");
	}
    /*@RequestMapping(value = "/login.ef")
    public String loginPage() {    	
        return "login";
    }*/
    
    @RequestMapping(value = "/login.ef")
    public ModelAndView  loginPage() { 
    	ModelAndView mv = new ModelAndView("login");/***login--view name,这个名字就是login.jsp的前缀login，不可以是随便的名字***/
	
    	User user =new User();
    	user.setUserCode("");
    	mv.addObject("user", user);
    	mv.addObject("newuser", user);
    	return mv;
    }
    
    @RequestMapping(value = "/loginoff.ef")
    public ModelAndView loginoffPage(HttpServletRequest request) {
    	if(request.getSession().getAttribute("user")!=null){
    		request.getSession().removeAttribute("user");
    	}
    	ModelAndView mv = new ModelAndView("login");/***login--view name***/
    	User user =new User();
    	user.setUserCode("");
    	mv.addObject("user", user);
    	mv.addObject("newuser", user);
    	return mv;
       
    }
    
    @RequestMapping(value = "/newpassword.ef")
    public ModelAndView newpassword(HttpServletRequest request) {
    	User user= (User)request.getSession().getAttribute("user");
    	
    	ModelAndView mv = new ModelAndView("admin/newpassword");/***login--view name***/
    	user.setPassword("");
    	user.setRePassword("");
    	mv.addObject("user", user);
    	return mv;
       
    }
    @RequestMapping(value = "/savepassword.ef")
    public ModelAndView savepassword(@Valid   User loginUser, BindingResult bindingResult, HttpServletRequest request) {
    	if(!loginUser.getPassword().equalsIgnoreCase(loginUser.getRePassword())){
    		ModelAndView mv = new ModelAndView("admin/newpassword");/***login--view name***/
    		User user= (User)request.getSession().getAttribute("user");
    		user.setPassword("");
        	user.setRePassword("");
        	mv.addObject("user", user);
        	BaseError error = new BaseError();
         	error.setCode(100100);
         	error.setCodeName("repassrod.diffrent.password");
         	error.setDescription("输入的两个密码不相同!");
         	mv.addObject("error",error);    
        	return mv;
    	}
    	userService.updatePassword(loginUser);
    	
    	ModelAndView mv = new ModelAndView("login");
    	
    	
    	User user =new User();
    	user.setUserCode("");
    	mv.addObject("user", user);
    	mv.addObject("newuser", user);
    	return mv;
       
    }
    
    
    @RequestMapping(value = "/loginCheck.ef")
    public ModelAndView loginCheck( @Valid   User loginUser, BindingResult bindingResult, HttpServletRequest request) {
    	logger.info("LoginCheck controller ......userCode="+request.getParameter("userCode"));
    	
    	//System.out.println("randCode="+request.getParameter("randCode"));
    	System.out.println("session random code="+request.getSession().getAttribute("randCode"));
    	
    
    	
    	
    	/*String randCode=request.getParameter("randCode");
    	String checkcode= (String)(request.getSession().getAttribute("randCode"));
    	if(!randCode.equalsIgnoreCase(checkcode)){
    		BaseError error = new BaseError();
         	error.setCode(100000);
         	error.setCodeName("ValidationCode.error");
         	error.setDescription("验证码输入错误!");
         	ModelAndView mv = new ModelAndView("login");
         	mv.addObject("error",error);        	
         	mv.addObject("location","login");
         	mv.addObject("user",loginUser);         	
         	mv.addObject("newuser", new User());
         	logger.debug("Login  error  验证码出错");
             return mv;
    	}*/
    	
    	
    	 if (bindingResult.hasErrors()) {
         	logger.debug(" loginCheck bind....error:"+bindingResult.getErrorCount());         	
         	List fieldErrors = bindingResult.getFieldErrors();
         	for(int i=0;i<fieldErrors.size();i++){
         		FieldError ferr=(FieldError)( fieldErrors.get(i));       
         		
         		logger.debug(" loginCheck bind....FieldError "+i+" feild :"+ferr.getField()+", object "+ferr.getObjectName()+","+ferr.getDefaultMessage() +",code:"+ferr.getCode());
         	}
         	ModelAndView mv = new ModelAndView("login");
         	mv.addObject("user",loginUser);
         	mv.addObject("newuser",new User());
         	/***返回名字，user 必须为JSP前台的ModuleAndAttribute 名称**/
         	logger.debug("loginCheck   BindingResult.class.getName():"+BindingResult.class.getName());
         	mv.addObject(BindingResult.class.getName()+".user",bindingResult);
         	return mv;
         }
    	 boolean isValidUser =false;
    	 if (!checkUserNeedPassword(loginUser)) {
 			isValidUser = true;
 		} else {
 			isValidUser = userService.hasMatchUser(loginUser.getUserCode(), loginUser.getPassword());
 		}
    	
         if (!isValidUser) {
         	BaseError error = new BaseError();
         	error.setCode(100000);
         	error.setCodeName("Login.failed");
         	error.setDescription("登录用户名或者密码出错!");
         	ModelAndView mv = new ModelAndView("login");
         	mv.addObject("error",error);        	
         	mv.addObject("location","login");
         	mv.addObject("user",loginUser);         	
         	mv.addObject("newuser", new User());
         	logger.debug("Login  error  登录用户名或者密码出错");
             return mv;
         } else {
             User user = userService.findUserByUserCode(loginUser
                     .getUserCode());
             user.setLastIp(request.getRemoteAddr());
             user.setLastVisit(new Date());
             userService.loginSuccess(user);
             String clientIP= request.getRemoteAddr();
             System.out.println("login client pc IP="+clientIP);
             ProductlineWorkstation wk= workStationService.getWorkstationByComputerIP(clientIP);
             if(wk==null){
            	 request.getSession().setAttribute("remotepc","" );
            	 if(clientIP.equalsIgnoreCase("0:0:0:0:0:0:0:1")){
            		 request.getSession().setAttribute("remotepc","D01" );
            		 request.getSession().setAttribute("remotemac", "-1");
            	 }
            	 if(userRoleService.checkUserIsROOTUser(user.getUserCode())){
            		 request.getSession().setAttribute("remotepc","ROOT" );
            		 request.getSession().setAttribute("remotemac", "-1");
            	 }
             }else{
            	    request.getSession().setAttribute("remotepc",wk.getMesCode() );
            	    request.getSession().setAttribute("remotemac",""+ wk.getMacAddr());
             }
             if(wk!=null) {
 				wk.setStaffCode(user.getUserCode());
 				workStationService.updateProductlineWorkstation(wk);
 			}
             List flist= userService.findUserFunctions(loginUser
                     .getUserCode());
             request.getSession().setAttribute("user", user);
             request.getSession().setAttribute("ufuns", flist);
             System.out.println("login remotemac="+request.getSession().getAttribute("remotemac"));
             List bottomfuns = userService.findUserBottomFuns(loginUser.getUserCode());
             request.getSession().setAttribute("bottomfuns", bottomfuns);
             /*** session timeout set，12个小时， 2020/4/10 ****/
  			request.getSession().setMaxInactiveInterval(60 * 60 * 12);
  			
             return new ModelAndView("index");
         }
       
    }
    private boolean checkUserNeedPassword(User loginUser) {
		boolean needed = true;
		if (userRoleService.checkUserIsWorker(loginUser.getUserCode())) {
			System.out.println("need not  password" + loginUser.getUserCode());
			needed = false;
		}
		return needed;
	}
    @RequestMapping(value = "/registerUser.ef")
    public ModelAndView registerUser( @Valid   User loginUser, BindingResult bindingResult, HttpServletRequest request) {
    	logger.info("LoginCheck controller ......userCode="+request.getParameter("userCode"));
    	
    	 if (bindingResult.hasErrors()) {
         	logger.debug(" register user ...error:"+bindingResult.getErrorCount());         	
         	List fieldErrors = bindingResult.getFieldErrors();
         	for(int i=0;i<fieldErrors.size();i++){
         		FieldError ferr=(FieldError)( fieldErrors.get(i));       
         		
         		logger.debug("  register user....FieldError "+i+" feild :"+ferr.getField()+", object "+ferr.getObjectName()+","+ferr.getDefaultMessage() +",code:"+ferr.getCode());
         	}
         	ModelAndView mv = new ModelAndView("login");
         	mv.addObject("user",new User());
         	mv.addObject("newuser",loginUser);
         	
         	/***返回名字，user 必须为JSP前台的ModuleAndAttribute 名称**/
         	logger.debug("loginCheck   BindingResult.class.getName():"+BindingResult.class.getName());
         	mv.addObject(BindingResult.class.getName()+".newuser",bindingResult);
         	mv.addObject("location","register");
         	return mv;
         }
    	
    	 
    	   BaseError err= userService.registerUser(loginUser);
    	   if(err.getCode()==1){
    		   ModelAndView mv = new ModelAndView("login");
    		   bindingResult.rejectValue(err.getFieldName(), err.getCodeName());
    		   mv.addObject(BindingResult.class.getName()+".newuser",bindingResult);
    		   logger.debug("register user error:"+err.getFieldName() +","+err.getCodeName());
    		   mv.addObject("location","register");
    		   mv.addObject("user",new User());
            	mv.addObject("newuser",loginUser);
    		   return mv;
    	   }
    	   
    	   if(err.getCode()==999999){
    		   ModelAndView mv = new ModelAndView("login");
    		   BaseError error = new BaseError();
            	error.setCode(999999);
            	error.setCodeName("sys.err");
            	error.setDescription("系统错误，请联系管理员!");
            	mv.addObject("error",error);    		  
    		   logger.debug("register user error 999999:");
    		   mv.addObject("location","register");
    		   mv.addObject("user",new User());
               mv.addObject("newuser",loginUser);
    		   return mv;    		   
    	   }
    	 
             User user = userService.findUserByUserCode(loginUser
                     .getUserCode());
             user.setLastIp(request.getLocalAddr());
             user.setLastVisit(new Date());
             userService.loginSuccess(user);
             request.getSession().setAttribute("user", user);
             /*** session timeout set，4个小时， 2020/4/10 ****/
 			request.getSession().setMaxInactiveInterval(60 * 60 * 4);
 			
             return new ModelAndView("index");
         
       
    }
    
    @RequestMapping(value = "/loginFace.ad")
    @ResponseBody 
    public String  loginFace( HttpServletRequest request) {
    	logger.info("LoginCheck controller ......userCode="+request.getParameter("userCode"));
    	String userCode=request.getParameter("userCode");
    	System.out.println("loginFace.ad userCode="+userCode);
    	System.out.println("session random code="+request.getSession().getAttribute("randCode"));
    	
             User user = userService.findUserByUserCode( userCode);
             if(user==null || user.getUserCode().equalsIgnoreCase("")) {
            	 
            	  return "FAILED";
             }else {
            	 return "OK";
             }
             
         }       
    @RequestMapping(value = "/loginDirect.ad")
    public ModelAndView loginDirect(  HttpServletRequest request) {
    	logger.info("LoginCheck controller ......userCode="+request.getParameter("userCode"));
    	System.out.println("LoginCheck controller ......userCode="+request.getParameter("userCode"));
    	String userCode=request.getParameter("userCode");
             User loginUser = userService.findUserByUserCode(userCode);
          
             loginUser.setLastIp(request.getRemoteAddr());
             loginUser.setLastVisit(new Date());
             userService.loginSuccess( loginUser);
             String clientIP= request.getRemoteAddr();
             System.out.println("login client pc IP="+clientIP);
             ProductlineWorkstation wk= workStationService.getWorkstationByComputerIP(clientIP);
             if(wk==null){
            	 request.getSession().setAttribute("remotepc","" );
            	 if(clientIP.equalsIgnoreCase("0:0:0:0:0:0:0:1")){
            		 request.getSession().setAttribute("remotepc","D01" );
            		 request.getSession().setAttribute("remotemac", "-1");
            	 }
            	 if(userRoleService.checkUserIsROOTUser( loginUser.getUserCode())){
            		 request.getSession().setAttribute("remotepc","ROOT" );
            		 request.getSession().setAttribute("remotemac", "-1");
            	 }
             }else{
            	    request.getSession().setAttribute("remotepc",wk.getMesCode() );
            	    request.getSession().setAttribute("remotemac",""+ wk.getMacAddr());
             }
             if(wk!=null) {
 				wk.setStaffCode( loginUser.getUserCode());
 				workStationService.updateProductlineWorkstation(wk);
 			}
             List flist= userService.findUserFunctions(loginUser
                     .getUserCode());
             request.getSession().setAttribute("user",  loginUser);
             request.getSession().setAttribute("ufuns", flist);
             System.out.println("login remotemac="+request.getSession().getAttribute("remotemac"));
             List bottomfuns = userService.findUserBottomFuns(loginUser.getUserCode());
             request.getSession().setAttribute("bottomfuns", bottomfuns);
             /*** session timeout set，12个小时， 2020/4/10 ****/
  			request.getSession().setMaxInactiveInterval(60 * 60 * 12);
  			
             return new ModelAndView("index");
         } 
    
    
	
   
}
