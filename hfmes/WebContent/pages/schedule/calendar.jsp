
<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
     <%@include file="/common/bootstrapinit.jsp"%> 
    <%@include file="/common/common_import.jsp"%> 
 <script>
 $(function(){

 	 $('#calendar_menu_group').addClass('active');
 	 $('#calendar_menu_group').addClass('open');
 	$('#calendarMenuItem').addClass('active');
 }); 
 </script>
</head>
<body>
  <!-- 顶部条 -->
 <%@include file="/common/topbar.jsp"%>  
 
 <div class="container-fluid nopadding" id="main-container">
     <script type="text/javascript">
				try{ace.settings.check('main-container' , 'fixed')}catch(e){}
	</script>
	<div class="container-fluid nopadding">
	     <a class="menu-toggler" id="menu-toggler" href="#">
					<span class="menu-text"></span>
		</a>
		  <!-- 左边菜单 -->
		  <%@include file="/common/leftMenu.jsp"%>  
		  <div class="container-fluid nopadding"  id="mainContentDiv">
		        <!-- 步骤 -->
		       <%@include file="calendar_header.jsp"%> 
		       <!-- 主画面 --> 
		         <div class="row">
		             <div class="page-header">
							<h1>
								我的安排
								<small>
									<i class="icon-double-angle-right"></i>
									日历
								</small>
							</h1>
						</div>
						<div class="row"><!-- 开始 -->
						    <div class="col-xs-12">
						           <!-- -填写页面 -->
						            <%@include file="calendarbody.jsp"%>  
						    </div>
						</div>
		       </div>
		  </div>
	</div>
 </div>
</body>
</html>