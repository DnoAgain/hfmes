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
<%@ taglib prefix="fmt" 
           uri="http://java.sun.com/jsp/jstl/fmt" %>
<style>
.qcItem{
   font-size:16px !important;
}
</style>
</head>
<body>
  

<%@include file="/common/shortWindow.jsp"%> 	
		
<div class="accordion" id="accordion-parent">
	<div class="accordion-group">

		<div class="accordion-heading row">
			<a class="accordion-toggle" data-toggle="collapse"
				data-parent="#accordion-parent" href="#status-according"> &nbsp;&nbsp;&nbsp;&nbsp;加工过程追踪</a>
				
		</div>
		<p class='ems-small-dot-blue'></p>

		<div id="status-according" class="accordion-body in collapse">
			<div class="accordion-inner  row">
			   <div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">SN</span> <input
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
							value="${ product.serialTypeName}"  readOnly="true">
							
							
							
							
					</div>
				</div>
				<div class="col-sm-3">
					<div class="input-group">
						<span class="input-group-text ems-input-label">项目</span> <input
							type="text" id="cabinetSerialId" class="form-control"  
							value="${ product.customerNameCn}"  readOnly="true">
							
							
							
							
					</div>
				</div>
				<div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">额定电压/电流</span> <input
							type="text" id="sizeModelId" class="form-control"  
							value="${ product.ratedVoltage}kV/ ${product.ratedCurrent}A" readOnly="true">
							 <input
							type="hidden" id="capacityId" >
					</div>
				</div>
				
 
            </div>



			</div>
			
			

		</div>
	</div>
<p class='ems-inner-line'>&nbsp;</p>	
	

<div class="page-content table-responsive">
    <div class="col-sm-12">
       BOM追踪
    </div>
    <table class="table table-striped" >
       <thead>
       
       <tr>
       <th width="5%"></th>
       <th width="10%">物料编码</th>
       <th width="20%">物料名称</th>
       <th width="20%">型号</th>
       <th width="5%">数量</th>
       <th width="5%">单位</th>
      <!--  <th width="10%">工序</th>
       <th width="10%">扫码工位</th>
       <th width="15%">条码(序列号)</th>
       <th width="5%">关键料</th>
       <th width="5%">受控料</th> -->
       
       </tr>
       </thead>
       <c:forEach var="item" items="${bomlist}" varStatus="p">
        <tr>
           <td>${p.count}</td>
           <td>${item.materialNo}</td>
           <td>${item.nameEn }</td>
           <td>${item.materialDescription }</td>
           <td>
               <fmt:formatNumber type="number" 
               maxIntegerDigits="3" value="${item.requiredQty}" />
           </td>
           <td>${item.bomUnit}
         <%--   <td> ${item.processName } </td>
           <td>
              <c:if test="${item.pickMacaddr>0}" >
                 是
              </c:if> 
           
           </td>
           <td>${item.serialSns }</td>
           <td>
              <c:if test="${item.keyed==1}" >
                 是
              </c:if> 
           </td>
           <td>
              <c:if test="${item.controlled==1}" >
                 是
              </c:if> 
           </td> --%>
           
           <%-- <c:if test="${item.wkMacAddr>=0 }" >
              <td>${item.wkNamecn }[ST${item.wkMacAddr}]</td>
           </c:if>
           
           
           <td>${fn:substring(item.planEnterTime, 0, 16) }</td>
           --%>
        </tr>
       </c:forEach>
    </table>
</div>
 <script>
   
  /*function getSeqInfo(sequenceCode){
	  for(var item:seqlist){
		  if(item.code==sequenceCode){
			  return item.nameCn;
		  }
	  }
	  return  "";
  } */
 </script>
 

			
</body>
</html>
