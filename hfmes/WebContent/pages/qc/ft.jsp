<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
     <%@include file="/common/bootstrapinit.jsp"%> 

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
 
 .thbold{
     font-size: 17px;
     color: #777;
     font-weight: bold;
 }
 
 .tdbold{
     font-size: 16px;
     color: #777;
     font-weight: normal;
 }
  
 </style>

<link rel="stylesheet" type="text/css" media="screen" href="<%=request.getContextPath()%>/plugins/jqgrid/css/ui.jqgrid.css" />
 

<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/i18n/grid.locale-cn.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.fmatter.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.jqGrid.js" type="text/javascript"></script><%-- 
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.jqGrid.js" type="text/javascript"></script> --%>
<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script> 
<script src="<%=request.getContextPath()%>/plugins/tipwindow/js/jquery.messagetip.js" type="text/javascript"></script>
<script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery-barcode.min.js"></script>
<script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery.PrintArea.js"></script>

<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script>  
 <!-- -ACE的css文件要在所有标准插件的后面，因为要覆盖，继承前面的属性 -->
 

 <%@include file="/common/common_import.jsp"%> 
 <script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
	 $('#breakerqc_group').addClass('open');
	 $('#breakerqc_group').addClass('active');
 	 $('#qc_featuretest_menu').addClass('active');
 }); 
 </script>
 
 
 
	<style>   
	
	.SelectBG{
     background-color:#ff0000;
    }  
     
    
    input[type="checkbox"]{
       
        zoom:200%;
       
    }
	</style>
	
	
</head>
<div id="assignRoleMenu_Dialog" class="hide" >
 
    <IFRAME  ID="steps" Name="departUserFrame"  FRAMEBORDER="0" SCROLLING="AUTO" width="100%"  height="600px">
                             </IFRAME>
  </div>
<body>
  <!-- 顶部条 -->
 <%@include file="/common/topbar.jsp"%>  
 <%@include file="/common/screen.jsp"%> 
 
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
		          <%@include file="ftHeader.jsp"%> 
		       <!-- 主画面 --> 
		         <div class="row">
		                <div class="col-xs-12">
						        <%@include file="ftWork.jsp"%> 
						  </div>
		             
						<div class="row"><!-- 开始 -->
						    <div class="col-xs-12">
						           
						             <table id="qcitemTable" class="table table-striped">
						               <tr><th class='thbold'>项目代码</th><th class='thbold'>测试项目</th><th class='thbold'>数据类型</th><th class='thbold'>最大值</th><th class='thbold'>最小值</th><th class='thbold'>值</th><th class='thbold'>判定结果</th></tr>
						             </table>
						    </div>
						  
						  
						</div>
						  
						  
		       </div>
		  </div>
	</div>
 </div>
 
 
 
		
	
		
		
</body>
</html>