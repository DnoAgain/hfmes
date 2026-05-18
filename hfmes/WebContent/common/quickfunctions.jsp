<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<style>
.online{
    /*background:#30a3e4;*/
    background:#3385ff;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    margin-left:0px;
}

.document{
    /*background:#30a3e4;*/
    background:#428bca;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
}

.offline{
    background:#43b51f;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}
.config{
    background:#6a6cac;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}



.order{
    background:#640f6c;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}
.trace{
    background:#d32c2c;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}

.warning{
    background:#f58d00;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}



.report{
    /*background:#9894d4;*/
    background:#f3482d;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}

.productlineoverview{
    background:#ff3391;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}
.rfidmove{
    background:#0bd2bf;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}
.workstationactive{
    /*background:#36ff33;*/
    background:#099e67;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}
.productoutput{
    /*background:#36ff33;*/
    background:#099e67;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}
.productconfig{
    background:#2c8ed3;
    width:200px;
    height:120px;
    font-family: PingFang SC ExtraLight;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    
    border-width:20px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
    margin-left:0px;
    border-top-left-radius:25px;
    border-top-right-radius:15px;
    border-bottom-left-radius:15px;
    border-bottom-right-radius:15px;
    border-shadow:20px#ff 0 0 20px#f00
}
.productpart{
    background:#932cd3;
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}
.routes{
    background:rgba(211, 44, 113, 0.88);
    width:200px;
    height:120px;
    font-size:15pt;
    color:#ffffff;
    text-align:center;
    line-height:120px;
    align:center;
    border-width:2px;
    border-color:#ffffff;
    border: 4px solid #F0F8FF;
}

</style>    
<%
   String remotepc= (String)(session.getAttribute("remotepc"));
   
%>
<div class='container-fluid row'>
    
    <c:if test="${not empty remotepc}" >
  <%--      <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/process/startAssemleBreaker.ef" style="color:white">断路器预装</a></div> --%>
       
       
    <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/process/startProduct.ef" style="color:white">气箱上线</a></div> 
    
      <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/process/startAssemble.ef" style="color:white">气箱组装</a></div>
    <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/process/startOffline.ef" style="color:white">气箱下线</a></div>
<%--     <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/product/routerProduct.ef" style="color:white">总装</a></div>  --%>
   
    <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/process/rebindProduct.ef" style="color:white">重新绑定</a></div>
    
    
    <%-- <div class="col-xs-1 col-sm-1 online"><a href="<%=request.getContextPath() %>/process/startAssInsulating.ef" style="color:white">绝缘件预装</a></div>
     --%>
    
    </c:if>
    

    
    
     <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/qc/qcRecordList.ef" style="color:white">气箱质检</a></div>
   
     
    
    <%-- <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/process/productlineoverview.ef" style="color:white">产线总览</a></div> --%>
    
    
    <c:forEach var="murl" items="${bottomfuns}">
        <c:if test="${ murl == '/process/productlinecontrol.ef' }">
           <c:if test="${not empty remotepc}" >
             <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/process/productlinecontrol.ef" style="color:white">工位调度</a></div>
           </c:if>
        </c:if>
    </c:forEach>
    
    <c:forEach var="murl" items="${bottomfuns}">
        <c:if test="${ murl == '/qa/qaStart.ef' }">
           
            <%--  <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/qa/qaStart.ef" style="color:white">环网柜气箱/开关柜过程检</a></div> --%>
<%--              <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/qa/qaBreakerStart.ef" style="color:white">断路器过程检</a></div> --%>
        </c:if>
    </c:forEach>
    
    
    
     
    
    <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/product/productPlanList.ef" style="color:white">生产计划单</a></div>
    
   <%--  <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/work/readSchematicDiagram.ef" style="color:white">图纸</a></div> --%>
    
    <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/switch/productPlanSwitchgearList.ef" style="color:white">气箱产品</a></div>
   
<%--     <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/product/productPlanBreakerList.ef" style="color:white">断路器产品</a></div> --%>
    
    <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/switch/srouteList.ef" style="color:white">主线产品工序</a></div>
    
<%--      <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/product/productPlanRouterList.ef"  style="color:white">柜产品</a></div> --%>
   
   
    <div class="col-xs-1 col-sm-1 productconfig"><a href="<%=request.getContextPath() %>/product/importPlanList.ef" style="color:white">导入生产计划</a></div> 
    
    <div class="col-xs-1 col-sm-1 routes" id='backupBtn'><span style="color:white">数据备份</span></div> 
    
    
</div>
<script>

	$("#backupBtn").click(function(){
		 backupdata();
	});
function backupdata(){
	console.log("ready to backup");
	
    
   
    var  formdata = new FormData();
    formdata.append("user","backup");
	   
     
	

    
    var actionUrl= "<%=request.getContextPath()%>/plc/confirmBackup.ef";
    jQuery.ajax( {  
			type:"POST",
	        url : actionUrl,  
	        data : formdata , /*formdata,*/  
	        user : "json",  
	        cache : false,  
	        processData : false,
	        contentType : false,  
	        error : function(e) {  				              
	            alert("操作不成功！"+e);
	        },  
	        success : function(data) {
		        	data=JSON.parse(data);
		        	if(data.resultCode.localeCompare("success")!=0){
		        		Message.showNotify(data.message,1000);
		        	}else{
		        		showNotify();
		        	    
		         } /**end return ok*/ 
	         }/**end success**/
	        }); /**end ajax**/
	        return false;
}
function showNotify(){
	 Message.showNotify("已经确认完成",1000);
} 
</script>
