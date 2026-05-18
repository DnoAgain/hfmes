<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    

<head>
<%@include file="/common/bootstrapinit.jsp"%> 


 <%@include file="/common/common_import.jsp"%> 
 <link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script> 
 

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<style>
.qcItem{
   font-size:16px !important;
}
</style>
</head>
<body>
  

<%@include file="/common/shortWindow.jsp"%> 	
		
 <div class="accordion container-fluid nopadding" id="accordion-parent">
        <div class="accordion-group">
				   
					<div class="accordion-item container-fluid nopadding">
                  <h4 class="accordion-header container-fluid nopadding" id="headingOne">
     
                   <a  class="accordion-button nopadding" data-bs-toggle="collapse" data-bs-target="#status-according" aria-expanded="true" aria-controls="collapseOne">
                       查询条件
                   </a>  
      
                   </h4>
				 <form>
					<div id="status-according" class="accordion-body in collapse show">
					  <div class="accordion-body">
						<div class="row">	
			   <div class="col-sm-3">
					<div class="input-group">
						<span class="input-group-text ems-input-label">产品SN</span> <input
							type="text" id="productSerialCodeId" class="form-control"
							readOnly="true" value="${sn }">
							
					</div>
				</div>
				<div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">WBS</span> <input
							type="text" id="wbsId" class="form-control" value="${product.wbs }"  readOnly="true">
					</div>
				</div>

				<div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">产品系列</span> <input
							type="text" id="cabinetSerialId" class="form-control"  
							value="${ product.category}-${ product.ratedVoltage}"  readOnly="true">
							
							
							
							
					</div>
				</div>
				<div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">组合类型</span> <input
							type="text" id="combineTypeId" class="form-control"  
							value="${ product.combineType}" readOnly="true">
							 
					</div>
				</div>
				<div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">气箱数</span> <input
							type="text" id="sizeModelId" class="form-control"  
							value="${ product.gasboxNum}" readOnly>
							 <input
							type="hidden" id="capacityId" >
					</div>
				</div>
				
 
            </div>

</div>
</div>
</form>


			</div>
			
			

		</div>
	</div>
<p class='ems-inner-line'>&nbsp;</p>	
	

<div class="page-content table-responsive">
    <div class="col-sm-12">
       加工流程追踪
    </div>
    <table class="table table-striped" >
       <thead>
       
       <tr>
       <th></th>
       <th>工序</th><th>工位</th>
      <!--  <th>计划到站时间</th> -->
       <th>实际到站时间</th>
     <!--   <th>计划出站时间</th> -->
      <!--  <th>请求离开</th> -->
       <th>实际出站时间</th><th>用时</th><th>操作员工</th>
       
       </tr>
       </thead>
       <c:forEach var="item" items="${traceList}" varStatus="p">
        <tr>
           <td>${p.count}</td>
           <td>${item.nameCn }</td>
           <c:if test="${item.wkMacAddr>=0 }" >
              <td>${item.wkNamecn }[ST${item.wkMacAddr}]</td>
           </c:if>
           <c:if test="${item.wkMacAddr<0 }" >
              <td>${item.wkNamecn }</td>
           </c:if>
           
           
         <%--   <td>${fn:substring(item.planEnterTime, 0, 16) }</td> --%>
           <td>${fn:substring(item.enterTime , 0, 16)}</td>
        <%--    <td>${fn:substring(item.planExitTime , 0, 16)}</td> --%>
          <%--  <td>${fn:substring(item.applyExitTime, 0, 16)}</td> --%>
           <td>${fn:substring(item.exitTime, 0, 16) }</td>
           <td>${item.remark1 }</td>
           <td>${item.operatorName }</td>
        </tr>
       </c:forEach>
    </table>
</div>
  
 

			
</body>
</html>
