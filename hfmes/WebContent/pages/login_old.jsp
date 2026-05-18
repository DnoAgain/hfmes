<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<c:set var="currentx" value="${pageContext.request.contextPath}"/>
<html style="overflow-x:auto;overflow-y:auto;"><head><meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	<title>厦门宏发PCS 登录</title><!--  - Powered By JeeSite -->
       <link rel="icon" type="image/x-icon" href="http://dc.jsske.com:9080/nfcreader/static/images/logo.ico">	
	
<meta name="renderer" content="webkit"><meta http-equiv="X-UA-Compatible" content="IE=8,IE=9,IE=10">
<meta http-equiv="Expires" content="0"><meta http-equiv="Cache-Control" content="no-cache"><meta http-equiv="Cache-Control" content="no-store">
<script src="<%=request.getContextPath()%>/homeacc/jquery-1.8.3.min.js" type="text/javascript"></script>
<link href="<%=request.getContextPath()%>/homeacc/bootstrap.min.css" type="text/css" rel="stylesheet">
<script src="<%=request.getContextPath()%>/homeacc/bootstrap.min.js" type="text/javascript"></script>
<link href="<%=request.getContextPath()%>/homeacc/font-awesome.min.css" type="text/css" rel="stylesheet">
<!--[if lte IE 7]><link href="/nfcreader/static/bootstrap/2.3.1/awesome/font-awesome-ie7.min.css" type="text/css" rel="stylesheet" /><![endif]-->
<!--[if lte IE 6]><link href="/nfcreader/static/bootstrap/bsie/css/bootstrap-ie6.min.css" type="text/css" rel="stylesheet" />
<script src="/nfcreader/static/bootstrap/bsie/js/bootstrap-ie.min.js" type="text/javascript"></script><![endif]-->
<link href="<%=request.getContextPath()%>/homeacc/select2.min.css" rel="stylesheet">
<script src="<%=request.getContextPath()%>/homeacc/select2.min.js" type="text/javascript"></script>
<link href="<%=request.getContextPath()%>/homeacc/jquery.validate.min.css" type="text/css" rel="stylesheet">
<script src="<%=request.getContextPath()%>/homeacc/jquery.validate.min.js" type="text/javascript"></script>
<link href="<%=request.getContextPath()%>/homeacc/jbox.min.css" rel="stylesheet">
<script src="<%=request.getContextPath()%>/homeacc/jquery.jBox-2.3.min.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/homeacc/WdatePicker.js" type="text/javascript"></script><link href="<%=request.getContextPath()%>/homeacc/WdatePicker.css" rel="stylesheet" type="text/css">
<script src="<%=request.getContextPath()%>/homeacc/mustache.min.js" type="text/javascript"></script>
<link href="<%=request.getContextPath()%>/homeacc/jeesite.css" type="text/css" rel="stylesheet">
<script src="<%=request.getContextPath()%>/homeacc/jeesite.js" type="text/javascript"></script>
<script type="text/javascript">var ctx = '/nfcreader/a', ctxStatic='/nfcreader/static';</script>
	
	
	<meta name="decorator" content="blank">
	<style type="text/css">
html, body, table {
	width: 100%;
	text-align: center;
}

.form-signin-heading {
	font-family: Helvetica, Georgia, Arial, sans-serif, 微软雅黑;
	font-size: 45px;
	margin-bottom: 20px;
	color: #ffffff;
}

.form-signin {
	position: relative;
	text-align: left;
	width: 320px;
	padding: 30px 29px 40px;
	margin: 0 auto 10px;
	background-color:rgba(255,255,255,.2);	
	-webkit-border-radius: 10px;
	-moz-border-radius: 10px;
	border-radius: 10px;
	-webkit-box-shadow: 0 1px 2px rgba(255,255,255,.1);
	-moz-box-shadow: 0 1px 2px rgba(255,255,255,.1);
	box-shadow: 0 1px 2px rgba(255,255,255,.1);
}

.form-signin .checkbox {
	margin-bottom: 8px;
	color: #0663a2;
}

.form-signin .input-label {
	font-size: 18px;
	line-height: 23px;
	font-weight:bold;
	color: #ffffff;
	margin-bottom:4px;
}

.form-signin .input-block-level {
	font-size: 16px;
	height: auto;
	margin-bottom: 6px;
	padding-left: 12px;
	padding-right: 12px;
	*width: 283px;
	*padding-bottom: 0;
	_padding: 7px 7px 9px 7px;
}

.form-signin .btn.btn-large {
	font-size: 16px;
}

.form-signin #themeSwitch {
	position: absolute;
	right: 15px;
	bottom: 10px;
}

.form-signin div.validateCode {
	padding-bottom: 15px;
}

.mid {
	vertical-align: middle;
}

.header {
	height: 80px;
	padding-top: 30px;
}

.alert {
	position: relative;
	width: 300px;
	margin: 0 auto;
	*padding-bottom: 0px;
}

label.error {
	background: none;
	width: 270px;
	font-weight: normal;
	color: inherit;
	margin: 0;
}
</style>
	
	
	<style>
	
	.sky {
  left:0;
  top:0;
  right:0;
  bottom:0;

  background: #007fd5;
  position: absolute;
  overflow: hidden;
  -webkit-animation: sky_background 50s ease-out infinite;
  -moz-animation: sky_background 50s ease-out infinite;
  -o-animation: sky_background 50s ease-out infinite;
  animation: sky_background 50s ease-out infinite;
  -webkit-transform: translate3d(0, 0, 0);
  -ms-transform: translate3d(0, 0, 0);
  -o-transform: translate3d(0, 0, 0);
  transform: translate3d(0, 0, 0);
}

.sky .clouds_one {
  background: url("<%=request.getContextPath()%>/homeacc/cloud_one.png");
  position: absolute;
  left: 0;
  top: 0;
  height: 100%;  
  width: 300%;
  -webkit-animation: cloud_one 50s linear infinite;
  -moz-animation: cloud_one 50s linear infinite;
  -o-animation: cloud_one 50s linear infinite;
  animation: cloud_one 50s linear infinite;
  -webkit-transform: translate3d(0, 0, 0);
  -ms-transform: translate3d(0, 0, 0);
  -o-transform: translate3d(0, 0, 0);
  transform: translate3d(0, 0, 0);
}

.sky .clouds_two {
  background: url("<%=request.getContextPath()%>/homeacc/cloud_two.png");
  position: absolute;
  left: 0;
  top: 0;
  height: 100%;
  width: 300%;
  -webkit-animation: cloud_two 75s linear infinite;
  -moz-animation: cloud_two 75s linear infinite;
  -o-animation: cloud_two 75s linear infinite;
  animation: cloud_two 75s linear infinite;
  -webkit-transform: translate3d(0, 0, 0);
  -ms-transform: translate3d(0, 0, 0);
  -o-transform: translate3d(0, 0, 0);
  transform: translate3d(0, 0, 0);
}

.sky .clouds_three {
  background: url("<%=request.getContextPath()%>/homeacc/cloud_three.png");
  position: absolute;
  left: 0;
  top: 0;
  height: 100%;
  width: 300%;
  -webkit-animation: cloud_three 100s linear infinite;
  -moz-animation: cloud_three 100s linear infinite;
  -o-animation: cloud_three 100s linear infinite;
  animation: cloud_three 100s linear infinite;
  -webkit-transform: translate3d(0, 0, 0);
  -ms-transform: translate3d(0, 0, 0);
  -o-transform: translate3d(0, 0, 0);
  transform: translate3d(0, 0, 0);
}

@-webkit-keyframes sky_background {
  0% {
	background: #2a79b5;
	color: #2a79b5
  }
  50% {
	background: #23609a;
	color: #a3d9ff
  }
  100% {
	background: #2a79b5;
	color: #2a79b5
  }
}
@-moz-keyframes sky_background {
  0% {
	background: #2a79b5;
	color: #2a79b5
  }
  50% {
	background: #23609a;
	color: #a3d9ff
  }
  100% {
	background: #2a79b5;
	color: #2a79b5
  }
}
@keyframes sky_background {
  0% {
	background: #2a79b5;
	color: #2a79b5
  }
  50% {
	background: #23609a;
	color: #a3d9ff
  }
  100% {
	background: #2a79b5;
	color: #2a79b5
  }
}

@-webkit-keyframes cloud_one {
  0% {
	left: 0
  }
  100% {
	left: -200%
  }
}
@-moz-keyframes cloud_one {
  0% {
	left: 0
  }
  100% {
	left: -200%
  }
}
@keyframes cloud_one {
  0% {
	left: 0
  }
  100% {
	left: -200%
  }
}

@-webkit-keyframes cloud_two {
  0% {
	left: 0
  }
  100% {
	left: -200%
  }
}
@-moz-keyframes cloud_two {
  0% {
	left: 0
  }
  100% {
	left: -200%
  }
}
@keyframes cloud_two {
  0% {
	left: 0
  }
  100% {
	left: -200%
  }
}

@-webkit-keyframes cloud_three {
  0% {
	left: 0
  }
  100% {
	left: -200%
  }
}
@-moz-keyframes cloud_three {
  0% {
	left: 0
  }
  100% {
	left: -200%
  }
}
@keyframes cloud_three {
  0% {
	left: 0
  }
  100% {
	left: -200%
  }
}
	
	</style>
	

</head>
<body><style type="text/css">.com-zoom-flash{position:absolute;bottom:0;right:0;height:10px;width:10px;}.com-zoom-tips-hack{height:2em;display:none;}.com-zoom-warn{display:none;position:fixed;top:0;left:0;width:100%;line-height:2em;text-align:center;background-color:#ffffcc;font-size:1.2em;color:#8e0000;z-index:9999;}.com-zoom-close{float:right;width:2em;height:1.7em;line-height:1.7em;font-weight:bold;font-family:"Tahoma";color:#8e0000;text-decoration:none;}.com-zoom-close:hover{color:#d8ab57;}.com-zoom-notip{color:#3e3e3e;text-decoration:underline;}.com-zoom-notip:hover{text-decoration:none;}.com-zoom-text{margin:0;}</style><div class="com-zoom-flash"><object codebase="http://download.macromedia.com/pub/shockwave/cabs/flash/swflash.cab#version=7,0,19,0" width="10" height="10"><param name="movie" value="/nfcreader/static/flash/zoom.swf"><param name="quality" value="high"><param name="wmode" value="transparent"><embed src="/nfcreader/static/flash/zoom.swf" quality="high" pluginspage="http://www.macromedia.com/go/getflashplayer" type="application/x-shockwave-flash" width="10" height="10" wmode="transparent"></object></div><div class="com-zoom-tips-hack"><div class="com-zoom-warn" id="com-zoom-warn"><a href="javascript:void(0);" class="com-zoom-close" title="关闭" hidefocus="true" target="_self">x</a><p class="com-zoom-text">您的浏览器目前处于缩放状态，会导致网页显示不正常，您可以键盘按“ctrl+数字0”组合键恢复初始状态。<a href="javascript:void(0);" class="com-zoom-notip" target="_self" hidefocus="true">不再提示</a></p></div></div>
	

<div class="sky">
	<div class="clouds_one"></div>
	<div class="clouds_two"></div>
	<div class="clouds_three"></div>
		<!--[if lte IE 6]><br/><div class='alert alert-block' style="text-align:left;padding-bottom:10px;"><a class="close" data-dismiss="alert">x</a><h4>温馨提示：</h4><p>你使用的浏览器版本过低。为了获得更好的浏览体验，我们强烈建议您 <a href="http://browsehappy.com" target="_blank">升级</a> 到最新版本的IE浏览器，或者使用较新版本的 Chrome、Firefox、Safari 等。</p></div><![endif]-->
	<div class="header">
			
			<c:if test="${not empty error}" var="visits">
			   <div id="messageBox" class="alert alert-error "><button data-dismiss="alert" class="close">×</button>
			   <label id="loginError" class="error">${error.description }</label>
			   </div>
			</c:if>
	</div>
	
	<h1 class="form-signin-heading" style="margin-top:5px;margin-bottom:40px">厦门宏发充气柜产线</h1>
     
	
	<springform:form   action="${currentx}/admin/loginCheck.ef" method="post" modelAttribute="user" class="form-signin">
		<label class="input-label" for="username">登录名：</label>
		<springform:input type="text" id='login.userCode' class="input-block-level required" path="userCode" placeholder="用户代码" style="height:40px" />
		<label class="input-label" for="password">密码：</label>
		<springform:input type="password" id='login.password' class="input-block-level required" path="password" placeholder="密码" style="height:40px"/>
			<!-- <div style="color:#FFF;float:right"><a style="color:#FFF;" href="http://dc.jsske.com:9080/nfcreader/public/auth/forgetEmail">忘记密码</a></div>  -->
		<input class="btn btn-large btn-primary" type="submit" value="登    录" style="width:320px;font-weight:bold;font-size:20px;margin-top: 17px;">
		
		
			 <!--  <p class="register" style="color:#FFF;margin-top:6px">没有账号？<a href="http://dc.jsske.com:9080/nfcreader/public/auth/register" style="color:#FFF">立即注册</a></p> -->
			 
	</springform:form>

         <br/>
         <br/>
		<script src="<%=request.getContextPath()%>/homeacc/zoom.min.js" type="text/javascript"></script>
		  
		<div class="footer" style="color:#FFF;margin-top:16px;margin-bottom:6px;">
		<p>服务电话:<a href="tel:18359405950"><font color='black'>18359405950</font></a>
		</p>
		<p> 版权所有© 厦门全向物联网科技有限公司</a>
		</p>
		
		  
	</div>
</div>	



</body></html>