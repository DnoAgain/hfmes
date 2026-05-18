<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<script src="<%=request.getContextPath()%>/plugins/tipwindow/js/jquery.messagetip.js" type="text/javascript"></script>
<c:set var="currentx" value="${pageContext.request.contextPath}"/>
<html>    
<head>
 
 <link rel="stylesheet" href="<%=request.getContextPath()%>/css/ems.css">
</head>
<body>
<div class='ems-error'>
 
 
      <spring:message code='Authenticated.Failed'></spring:message>
      <p><a href='${currentx}/'>返回首页</a></p>
         
 </p>
 </div>
 
 <script type="text/javascript">
 function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
	 window.location.href= '${currentx}/';
 }

</script>
</body>
</html>