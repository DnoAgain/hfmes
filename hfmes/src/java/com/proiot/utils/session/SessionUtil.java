package com.proiot.utils.session;

import javax.servlet.http.HttpServletRequest;

import com.proiot.security.domain.User;

public class SessionUtil {
	public static User getUser(HttpServletRequest request){
		com.proiot.security.domain.User user = (User)(request.getSession().getAttribute("user"));
		return user;
	}

}
