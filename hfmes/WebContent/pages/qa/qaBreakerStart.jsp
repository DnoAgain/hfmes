<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
     <%@include file="/common/bootstrapinit.jsp"%> 

    
    <!-- icheck  -->

<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script>  

<!-- jqgrid -->

<link rel="stylesheet" type="text/css" media="screen" href="<%=request.getContextPath()%>/plugins/jqgrid/css/ui.jqgrid.css" />
 

<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/i18n/grid.locale-cn.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.fmatter.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.jqGrid.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.jqGrid.js" type="text/javascript"></script>


 <!-- -ACE的css文件要在所有标准插件的后面，因为要覆盖，继承前面的属性 -->
 

 <%@include file="/common/common_import.jsp"%> 
 <style type="text/css" media="screen">
    th.ui-th-column div{
        white-space:normal !important;
        height:auto !important;
        padding:0px;
    }
    .ui-jqgrid tr.jqgrow td {
      white-space: normal !important;
      height:auto !important;
      vertical-align:text-top;
      padding-top:2px;
 }
 </style> 
 
 <script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
	 $('#breakerqc_group').addClass('open');
	 $('#breakerqc_group').addClass('active');
 	 $('#qastart_menu').addClass('active');
 });  
 var fullscreen=false
 function setFullScreen(){
	 
	 if(fullscreen){
		 fullscreen=false;
		 $("#screenchoice").text("隐藏菜单栏");
		 $("#sidebar").removeClass("hide");
		 $("#mainContentDiv").css({"margin-left":"190px"});
	 }else{
		 fullscreen=true;
		 $("#screenchoice").text("显示菜单栏");
		 $("#sidebar").addClass("hide");
		 $("#mainContentDiv").css({"margin-left":"0px"});
		 
	 }
	
	 
 } 
$(function(){
	 
	 fullscreen=true;
	 $("#screenchoice").text("显示菜单栏");
	 $("#sidebar").addClass("hide");
	 $("#mainContentDiv").css({"margin-left":"0px"});
 });
 </script>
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
		  <div class="container-fluid nopadding" id="mainContentDiv">
		        <!-- 步骤 -->
		          <%@include file="qaBreakerStartHeader.jsp"%> 
		       <!-- 主画面 --> 
		         <div class="row">
		             <!--<div class="page-header">
							<h1>
								QA
								<small>
									<i class="icon-double-angle-right"></i>
								过程检验目录
								</small>
							</h1>
						</div>-->
						<div class="row"><!-- 开始 -->
						    <div class="col-xs-12">
						        <%@include file="qaBreakerStartSearch.jsp"%> 
						    </div>
						     <div class="col-xs-12"> 
						           
								    
								     
								    <div id="catetable" style="align:center;text-align:center;width:100%"></div>
								      
								    
						    </div> 
						    
						    
						  
						</div>
						
						  
		       </div>
		  </div>
	</div>
 </div>
 
 
 
</body>
</html>