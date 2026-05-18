<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>  
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>   
<html>    
<head>
    <%@include file="/common/bootstrapinit.jsp"%> 
    <%@include file="/common/common_import.jsp"%> 
    
</head>
<body>
  <!-- 顶部条 -->
 <%@include file="/common/topbar.jsp"%>  
 
 <div class="container-fluid nopadding" id="main-container">
    <!--  <script type="text/javascript">
				try{ace.settings.check('main-container' , 'fixed')}catch(e){}
	</script> -->
	<div class="container-fluid nopadding">
	  <!--    <a class="menu-toggler" id="menu-toggler" href="#">
					<span class="menu-text"></span>
		</a> -->
		  <!-- 左边菜单 -->

		  <%@include file="/common/leftMenu.jsp"%>   
		
		    
		  <div class="container-fluid nopadding"  id="mainContentDiv">
		        <!-- 步骤 -->
		       <%@include file="ishoeFocus_header.jsp"%> 
		       <!-- 主画面 --> 
		         <div class="row">
		           
						<div class="row"><!-- 开始 -->
						    <div class="col-xs-12">
						    
						           <!-- 开始-填写页面 -->
						           
						            <div class="row">
						                 <%@include file="ishoeFocus_product.jsp"  %>
						           </div> 
						          
						           
						           <div class="row">
						                 <%@include file="ishoeFocus_oeeboard.jsp"  %>
						           </div>
						            <div class="row">
						                 <%@include file="ishoeFocus_productPlan.jsp"  %>
						           </div> 
						            <div class="row">
						                 <%@include file="ishoeFocus_devicetrouble.jsp"  %>
						           </div> 
						           
						           <div class="row">
						                
						                   <%@include file="ishoeFocus_matertial.jsp"  %>  
						                 
						                   <%@include file="ishoeFocus_energy.jsp"  %> 
						                 
						           </div>  
						           
						         <%--   <div class="row">
						                 <div class="space-6"></div> <!-- -6个空白 -->
						                  <%@include file="stat1.jsp"  %> 
						                  <div class="vspace-sm"></div>
						                  
						                  <%@include file="stat2.jsp"  %>
						           </div>
						           
						           
						           <div class="hr hr32 hr-dotted"></div>
						           <div class="row">
						               <%@include file="stat5.jsp"  %>
						               <%@include file="stat6.jsp"  %>
						              
						           </div>
						           <div class="hr hr32 hr-dotted"></div>
						           <div class="row">
							           <%@include file="stat3.jsp"  %>
							           <%@include file="stat4.jsp"  %>
						           </div> --%>
						            <!-- 结束-填写页面 -->
						    </div>
						</div>
		       </div>
		  </div>
	</div>
 </div>
 
 
 <script type="text/javascript">
			 $(function(){
				 $('#process_menu_group').addClass('open');
				 $('#process_menu_group').addClass('active');
			 	 $('#ishoeFocusMenu').addClass('active');
			}); 
			
		</script>
</body>
</html>