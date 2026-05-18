<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
     <%@include file="/common/bootstrapinit.jsp"%> 
    <%@include file="/common/common_import.jsp"%> 
   <!-- -datagrid  resource import -->
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/assets/css/jquery-ui-1.10.3.full.min.css">
<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script>
<!--  if timepicker is used in filters -->
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/datetimepickeraddon/jquery-ui-timepicker-addon.min.css"/>
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/datetimepickeraddon/jquery-ui-timepicker-addon.min.js"></script> 
<!--  if touch event support is needed (mobile devices) -->
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrapdatagrid/jquery.ui.touch-punch.min.js"></script>



<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/bootstrappager/jquery.bs_pagination.css">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrappager/jquery.bs_pagination.min.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrappager/localization/zh_CN.js"></script>


 
<!--  FILTERS plugin --> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/juifilter/jquery.jui_filter_rules.css">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/juifilter/jquery.jui_filter_rules.min.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/juifilter/localization/en.js"></script>
<!--  required from filters plugin -->
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bowser/bowser.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/moment/moment.min.js"></script>
 
<!--  DATAGRID plugin -->
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/bootstrapdatagrid/jquery.bs_grid.min.css">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrapdatagrid/jquery.bs_grid.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrapdatagrid/localization/en.min.js"></script>
<!-- -end datagrid  resource import -->

    <link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/bootstrapdatetime/css/bootstrap-datetimepicker.min.css"> 
    <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrapdatetime/js/bootstrap-datetimepicker.js" charset="UTF-8"></script>
    <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrapdatetime/js/locales/bootstrap-datetimepicker.zh-CN.js" charset="UTF-8"></script>  
 <script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 /***左边菜单打开***/
 $(function(){
	 $('#task_menu_group').addClass('open');
	 $('#task_menu_group').addClass('active');
 	 $('#auto_create_item').addClass('active');
 }); 
 </script>
 <!-- -clock picker  -->
 <link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/bootstrapclockpicker/css/bootstrap-clockpicker.min.css"> 
 <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrapclockpicker/js/bootstrap-clockpicker.min.js" ></script>
<!-- icheck  -->

<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script>
 
 <!-- grumble.min.css -->
 
 <link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/grumble/css/grumble.min.css?v=5"> 
 <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/grumble/js/jquery.grumble.min.js" ></script>
 <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/grumble/js/Bubble.js" ></script>
 
 
    <!-- icheck  -->

<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script>  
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

		       <!-- 主画面 --> 
		         <div class="row">
		             <div class="page-header">
							<h1>
								任务管理
								<small>
									<i class="icon-double-angle-right"></i>
									自动生成任务
								</small>
							</h1>
						</div>
						<div class="row"><!-- 开始 -->
						<div class="col-xs-12">
                              <button class="btn btn-purple btn-sm" id="button1">自动生成任务</button>
                              </div>
						</div>
		       </div>
		  </div>
	</div>
 </div>
</body>
<script type="text/javascript">
    $("#button1").on('click',function(){
    	
	        	Message.showWarning("hello!")
	         
	  
    });
    
</script>
</html>