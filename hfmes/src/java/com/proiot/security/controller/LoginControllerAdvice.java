package com.proiot.security.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import com.proiot.frame.controller.BaseAdvice;
import com.proiot.frame.domain.SystemError;
import com.proiot.security.domain.User;
import com.proiot.utils.network.URLTools;

@ControllerAdvice("com.proiot.security.controller.LoginController")
public class LoginControllerAdvice  extends BaseAdvice{
	@ExceptionHandler(RuntimeException.class)  
	/*@RequestMapping(value = "admin/loginCheck.ef")*/
	/*@ResponseBody */
    public ModelAndView  exceptionHandler(RuntimeException runtimeException,HttpServletRequest request ) {		   
       logger.error("LoginControllerAdvice catch exception resolve:"+runtimeException.getLocalizedMessage());  
      
       
       String requestAction=URLTools.getSpringUrlMapping(request);
       switch(requestAction){
           case "admin/loginCheck.ef":
        	   return  loginExecptionHanler(runtimeException,request);
           case "admin/registerUser.ef":
        	   return registerUserExceptionHandler(runtimeException,request);
        	   
       }
       SystemError err = new SystemError();
       err.setCode(999999);
	   err.setCodeName("sys.err");
	   err.setDescription("System Problem");	   
	   ModelAndView mv = new ModelAndView("exception/exception");	   
       mv.addObject("error",err);
       return mv;  
    }
	
	
	private ModelAndView loginExecptionHanler(RuntimeException runtimeException,HttpServletRequest request){
		SystemError err = new SystemError();
	       err.setCode(999999);
		   err.setCodeName("sys.err");
		   err.setDescription("System Problem");	   
		   ModelAndView mv = new ModelAndView("login");
		   User loginUser = new User();
		   loginUser.setUserCode(request.getParameter("userCode"));
	       mv.addObject("user",loginUser);
	       mv.addObject("newuser",new User());
	       mv.addObject("error",err);
	       return mv;  
	}
	
	public ModelAndView  registerUserExceptionHandler(RuntimeException runtimeException,HttpServletRequest request ) {		   
	       logger.error("LoginControllerAdvice catch exception resolve:"+runtimeException.getLocalizedMessage());  
	       
	       SystemError err = new SystemError();
	       err.setCode(999999);
		   err.setCodeName("sys.err");
		   err.setDescription("System Problem");	   
		   ModelAndView mv = new ModelAndView("login");
		   User loginUser = new User();
		   loginUser.setUserCode(request.getParameter("userCode"));
		   loginUser.setEmail(request.getParameter("email"));
		   mv.addObject("location","register");
		   mv.addObject("user",new User());
	       mv.addObject("newuser",loginUser);
	       mv.addObject("error",err);
	       return mv;  
	    }  
}
