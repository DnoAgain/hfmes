<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>  
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>   
<html>    
<head>
     <meta name="viewport" content="width=device-width, initial-scale=1">
    <%@include file="/common/bootstrapinit.jsp"%> 
    <%@include file="/common/common_import.jsp"%> 
    
</head>
<body>
<%
   if(session.getAttribute("user")==null){
	   response.sendRedirect("../");
	   return;
   }
%>
  <!-- 顶部条 -->
 <%@include file="/common/topbar.jsp"%>  
  <%@include file="index_header.jsp"%> 
 <div class="container-fluid nopadding" id="main-container">
     <script type="text/javascript">
				try{ace.settings.check('main-container' , 'fixed')}catch(e){}
	</script>
	<div class="container-fluid nopadding">
	     <a class="menu-toggler" id="menu-toggler" href="#">
					<span class="menu-text"></span>
		</a>
		  <!-- 左边菜单 -->

		 
		  <jsp:include page="/common/leftMenu.jsp" >
           <jsp:param name="activeMenuItem" value="index_menu_item" />            
         </jsp:include> 
		    
		  <div class="container-fluid nopadding" id="mainContentDiv">
		        <!-- 步骤 -->
		      
		       <!-- 主画面 --> 
		       <div class='row'>
		         
		             <div class="page-header">
							 <h1>
								<!-- 我的关注 -->
								<!-- <small>
									<i class="icon-double-angle-right"></i>
									快捷功能
								</small> -->
							</h1> 
						</div>
						<div class="row container"  ><!-- 开始 -->
						     <%@include file="/common/quickfunctions.jsp"  %> 
						      
						</div>
		       </div>
		      </div> 
		  </div>
	</div>
 </div>
 
 
 
</body>
</html>