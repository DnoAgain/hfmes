<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  
  <meta name="description" content="overview &amp; stats" />  
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/ems.css"> 
    <link rel="stylesheet" href="<%=request.getContextPath()%>/external/bootstrap/css/bootstrap.min.css">   
    <link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/bootstrapdatetime/css/bootstrap-datetimepicker.min.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/font-awesome.min.css" />
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/jquery-ui-1.10.3.full.min.css" />
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-fonts.css" />
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace.min.css" />
	<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-rtl.min.css" />
	<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-skins.min.css" />
	<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/bootstrapclockpicker/css/bootstrap-clockpicker.min.css">
	
	<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/timepicker_hhmm/css/timepicki.css" />
	
		
    <!--[if IE 7]>
		  <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/font-awesome-ie7.min.css" />
		<![endif]-->
    <!--[if lt IE 9]>
        <script src="/external/html5shiv/3.7.0/html5shiv.min.js"></script>
        <script src="http://cdn.bootcss.com/respond.js/1.3.0/respond.min.js"></script>
    <![endif]-->
    <!--[if lte IE 8]>
		  <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-ie.min.css" />
		<![endif]-->
    
     <script src="<%=request.getContextPath()%>/external/jquery/jquery-1.11.0.js"></script>    
     <script src="<%=request.getContextPath()%>/external/bootstrap/js/bootstrap.min.js"></script>
     
     
    <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrapdatetime/js/bootstrap-datetimepicker.js" charset="UTF-8"></script>
    <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrapdatetime/js/locales/bootstrap-datetimepicker.zh-CN.js" charset="UTF-8"></script>
    
    
	

		<script src="<%=request.getContextPath()%>/assets/js/ace-extra.min.js"></script>

		<script type="text/javascript">
			if("ontouchend" in document) document.write("<script src='assets/js/jquery.mobile.custom.min.js'>"+"<"+"/script>");
		</script>
		

		<script src="<%=request.getContextPath()%>/assets/js/typeahead-bs2.min.js"></script>
		
		<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js"></script> 
		<script src="<%=request.getContextPath()%>/assets/js/jquery.ui.touch-punch.min.js"></script>

		<!-- page specific plugin scripts -->

		

		
		<script src="<%=request.getContextPath()%>/assets/js/jquery.slimscroll.min.js"></script>
		<script src="<%=request.getContextPath()%>/assets/js/jquery.easy-pie-chart.min.js"></script>
		<script src="<%=request.getContextPath()%>/assets/js/jquery.sparkline.min.js"></script>
		<script src="<%=request.getContextPath()%>/assets/js/flot/jquery.flot.min.js"></script>
		<script src="<%=request.getContextPath()%>/assets/js/flot/jquery.flot.pie.min.js"></script>
		<script src="<%=request.getContextPath()%>/assets/js/flot/jquery.flot.resize.min.js"></script>



		<script src="<%=request.getContextPath()%>/assets/js/ace-elements.min.js"></script>
		<script src="<%=request.getContextPath()%>/assets/js/ace.min.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/bootstrapclockpicker/js/bootstrap-clockpicker.min.js" ></script>
		
		<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/timepicker_hhmm/js/timepicki.js" ></script>
		
