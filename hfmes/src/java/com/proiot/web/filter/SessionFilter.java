package com.proiot.web.filter;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.web.context.support.XmlWebApplicationContext;
import org.springframework.web.filter.OncePerRequestFilter;

import com.proiot.security.domain.User;
import com.proiot.utils.network.URLTools;

public class SessionFilter extends OncePerRequestFilter {

	protected Logger logger ;
	public SessionFilter(){
		super();
		logger = LoggerFactory.getLogger("controllerLogger");
	}
	
	@Override
	protected void doFilterInternal(HttpServletRequest request,
			HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		 String uri = request.getRequestURI();
		 
	
		 String baseUrl= URLTools.getContextFullURL(request);
		 logger.debug("session filter locale:"+request.getLocale().getDisplayName());
		 logger.debug("sessionFilter baseurl:"+baseUrl);
		 User user =(User)( request.getSession().getAttribute("user"));
		 logger.debug("sessionFilter uri:"+uri);
		 
		 if(user!=null)
			 logger.debug("sessionFilter user code:"+user.getUserCode()+",user name:"+user.getUserNameCN());
		 if(!checkSessionInUse(user, baseUrl,  uri)){
		
			 if (request.getHeader("x-requested-with") != null 
					 && request.getHeader("x-requested-with").equals( 
					 "XMLHttpRequest")) { // ajax请求 
				      System.out.println("ajax session timeout");
					    response.setHeader("sessionstatus", "timeout"); 
			 } else { 
				 String errorPage = baseUrl+"/pages/exception/authenticated_falied.jsp"; 
				 System.out.println("errorPage="+errorPage); 
				 //request.getRequestDispatcher(errorPage).forward(request, response);
				 //returnExceptionURL(request,response, baseUrl);
				 response.sendRedirect(errorPage);
	              return;
			 } 
			 
			   
                   
		 }
		 
		 /****uri=/emspro/task/androidCustomerServlet.ef****/
		 logger.debug("sessionFilter passed ,ready to filterChain");
		 filterChain.doFilter(request, response);

	}
	/*** baseUrl: http://localhost:8080/emspro
	 *     uri:/emspro/basdict/start.ef
	 * @param user
	 * @param baseUrl
	 * @param uri
	 * @return
	 */
	private boolean checkSessionInUse(User user, String baseUrl, String uri){
		 
		 logger.debug("SessionFilter checkSessionInUse userUrl:"+baseUrl +",uri"+uri);
		 if((baseUrl+"/").endsWith(uri))return true;/**根目录，首页***/
		 if(user==null && uri.indexOf("registerUser.ef")>0)return true;/**注册**/
		 if(user==null && uri.indexOf("login")<0){return false;}
		 
		 return true;
		
	}
	private void returnExceptionURL(HttpServletRequest request,
			HttpServletResponse response, String baseUrl) throws ServletException, IOException{
		
		response.setCharacterEncoding("UTF-8");  
        PrintWriter out = response.getWriter();  
        String errorPage = baseUrl+"/pages/exception/authenticated_falied.jsp";  
        logger.debug("errorPage:="+errorPage);
        StringBuilder builder = new StringBuilder();  
        builder.append("<script type=\"text/javascript\" charset='utf-8'>"); 
        builder.append("window.top.location.href='");  
        builder.append(errorPage);  
        builder.append("';");  
        builder.append("</script>");  
        out.print(builder.toString());	
       
	}

}
