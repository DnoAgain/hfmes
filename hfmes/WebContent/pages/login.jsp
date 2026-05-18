
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<c:set var="currentx" value="${pageContext.request.contextPath}"/>
<html style="min-width:960px;min-height:470px;"><head><meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="”renderer”" content="”webkit|ie-comp|ie-stand”">
    <meta name="viewport" content="width=device-width">
    
    <meta http-equiv="X-UA-Compatible" content="chrome=1,IE=edge">
   
    <link rel="icon" href="http://10.212.100.28:60000/favicon.ico">
    <script src="<%=request.getContextPath()%>/pages/loginacc/jquery-1.10.2.min.js"></script>
    <script src="<%=request.getContextPath()%>/pages/loginacc/jquery.signalR-2.2.2.min.js"></script>
    <link href="<%=request.getContextPath()%>/pages/loginacc/font-awesome.min.css" rel="stylesheet">
    <link href="<%=request.getContextPath()%>/pages/loginacc/bootstrap.min.css" rel="stylesheet">
    <script src="<%=request.getContextPath()%>/pages/loginacc/layer.js"></script>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/pages/loginacc/layer.css" id="layuicss-skinlayercss">
    <title>厦门宏发电气有限公司气箱智能生产系统- 登录页面</title>
    
    <link href="<%=request.getContextPath()%>/pages/loginacc/bootstrap.min.css" rel="stylesheet">
    <link href="<%=request.getContextPath()%>/pages/loginacc/Site.css" rel="stylesheet">
    <link href="<%=request.getContextPath()%>/pages/loginacc/Index.css" rel="stylesheet">
    <link href="<%=request.getContextPath()%>/pages/loginacc/Index.js" rel="stylesheet">
    <style id="igtranslator-color" type="text/css"></style>
</head>
    
    <body style="background-color: white; width: 100%; height: 100%; margin: 0px; padding: 0px;">
        <style></style>
        <div style="height:90px;width:100%;">
            <div style="height:calc(100% - 4px);">
                <div class="lr-frame-left" style="height:90px;">
                    <div class="lr-text-top" style="font-size:28px;margin-left:0px;line-height:90px;">
                        厦门宏发电气有限公司气箱智能制造系统
                    </div>
                </div>
                <div class="lr-logo-modify" style="margin-right:40px;float:right;margin-top:30px;">
                    <div class="lr-login-title">
                        <img src="<%=request.getContextPath()%>/assets/images/wzmj-color.svg" style="transform:scale(1.4);"> 
                    </div>
                </div>
            </div>
            <div class="lr-frame-top0" style="margin-top:2px;box-shadow: 0 0 1px 1px green;"></div>
        </div>

        <div style="width:100%;height:calc(100% - 130px);background-image:url(<%=request.getContextPath()%>/pages/loginacc/moleback2.jpg);background-repeat:no-repeat; background-size:100% 100%;-moz-background-size:100% 100%;">

            <div id="mainContainer" style="width:470px;height:270px;background-color:white;position: absolute;left:350px;right:0;top: 0;bottom: 0;margin: auto;box-shadow: 0 0 5px 5px forestgreen;border-radius: 5px;">
                
                <div style="width:100%;height:100%;" id="loginbox">
						<form action="${currentx}/admin/loginCheck.ef" method="post"   class="" method="post">                        <div style="width:100%;height:10%;">
						                        </div>
						                        <div style="width:100%;height:30%;">
						                            <div class="col-xs-3" style="display:table;height:100%;">
						                                <label class="control-label" for="UserName" style="font-size:16px;display:table-cell;vertical-align:middle;text-align:center;">用户名</label>
						                            </div>
						                            <div class="col-xs-9" style="display:table;height:100%;">
						                                <div style="display:table-cell;vertical-align:middle;text-align:center;">
						                                    <input class="form-control input-lg"  name="userCode" id='login.userCode'  style="color:forestgreen" type="text" value="">
						                                   
						                                </div>
						                            </div>
						                        </div>
						                        <div style="width:100%;height:30%;">
						                            <div class="col-xs-3" style="display:table;height:100%;">
						                                <label class="control-label" for="Password" style="font-size:16px;display:table-cell;vertical-align:middle;text-align:center;">密码</label>
						                            </div>
						                            <div class="col-xs-9" style="display:table;height:100%;">
						                                <div style="display:table-cell;vertical-align:middle;text-align:center;">
						                                    <input class="form-control input-lg" name="password" id='login.password'  style="color:forestgreen" type="password">
						                                </div>
						                            </div>
						                        </div>
						                        <div style="width:100%;height:20%;">
						                            <div class="col-xs-9 col-xs-offset-3">
						                                
						                            </div>
						                            <div class="col-xs-12" style="width:100%;height:40px;color:forestgreen;right:5px;text-align:right;top:5px;">
						                                <button type="submit" class="btn btn-primary" style="font-weight:900;font-size:16px;background-color:forestgreen">登 录</button>
						                            </div>
						                        </div>
						                        <div style="width:100%;height:10%;">
						                        </div>
						</form>   
					 </div>
               
            </div>

        </div>

      

        <div style="height:40px;width:100%;">
            <div class="lr-frame-bottom" style="margin-top:0px;box-shadow: 0 0 1px 1px green;">
            </div>
            <div class="lr_windows_start" style="font-size:16px;margin-top:10px;font-family: PingFangSC-Regular;color: forestgreen;margin-right: 10px;text-align: right;">
                 版权所有© 厦门全向物联网科技有限公司
            </div>
        </div>

    
     <script>
$(function(){
   $("#login.userCode").val("");
   $("#login.password").val("");
});
</script>
    

</body></html>
