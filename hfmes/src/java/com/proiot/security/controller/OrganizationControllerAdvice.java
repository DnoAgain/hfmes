package com.proiot.security.controller;
import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import com.proiot.frame.controller.BaseAdvice;
import com.proiot.frame.domain.SystemError;
import com.proiot.security.domain.User;
@ControllerAdvice("com.proiot.security.controller.OrganizationController")
public class OrganizationControllerAdvice extends BaseAdvice{

}
