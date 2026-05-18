<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
  <%@include file="/common/bootstrapinit.jsp"%> 
   <%@include file="/common/common_import.jsp"%> 
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="viewport" content="width=device-width,initial-scale=1" />
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%-- <link rel="stylesheet" href="<%=request.getContextPath()%>/external/bootstrap/css/bootstrap.min.css">  --%> 

<title>产线工位设置</title>
<%-- <script src="<%=request.getContextPath()%>/external/jquery/jquery-1.11.0.js"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/i18n/grid.locale-cn.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.fmatter.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script>  --%>

<link rel="stylesheet" type="text/css" media="screen" href="<%=request.getContextPath()%>/css/workstation.css" />
<style  type="text/css">


</style>
<script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
	 $('#custrequest_menu_group').addClass('open');
	 $('#custrequest_menu_group').addClass('active');
 	 $('#rgvoverview_menu').addClass('active');
 }); 
 
$(function(){
	 
	 fullscreen=true;
	 $("#screenchoice").text("显示菜单栏");
	 $("#sidebar").addClass("hide");
	 $("#mainContentDiv").css({"margin-left":"0px"});
 });
 </script>
</head>
<body>
<%@include file="/common/topbar.jsp"%>  
<div class="container-fluid nopadding">
<%@include file="/common/leftMenu.jsp"%>  
 <div class="container-fluid nopadding"  id="mainContentDiv">
    <%@include file="rgvoverviewHead.jsp"%> 
   
	
    <div style="border: 0px solid #000000;  height: 840px auto; position: relative; top: 5%;width: auto;margin: 0 auto; text-align:center">
	       <table  style="border:0px solid #000000;  height: 840px auto; position: relative; top: 5%;width: auto;text-align:center;margin: 0 auto; top:20px">
	           
	           <tr> 
	             <c:forEach var="wk" begin="0" end="14" step="1" items="${workstations}">   
	             
	             
	             <td  class="postitleDesc ">
	             
                  <c:out value="${wk.nameCn}" />   
                  </td>
                  
                </c:forEach> 
                
	          </tr>
	          <tr> 
	             <c:forEach var="wk" begin="0" end="14" step="1" items="${workstations}">   
	             <td  class="postitle ">
	             
                  <c:out value="${wk.code}" />   
                  </td>
                </c:forEach>  
                 
	          </tr>
	           <tr> 
	              
	             <c:forEach var="wk" begin="0" end="14" step="1" items="${workstations}">   
	             <c:if test="${wk.macAddr>=0}">
                      <td  class="posonelong" id="${wk.code}" onclick="showRMenu('${wk.code}')" platformType="0" macAddr="${wk.macAddr}">
                         <table>
                            <tr> 
                               <td><label id='online${wk.macAddr}'>在席</td>
                               <td><label id='enterenable${wk.macAddr}'>允入</td>
                            </tr>
                            <tr>
                               <td><label id='exitenbale${wk.macAddr}'>允出</td>
                               <td><label id='complete${wk.macAddr}'>完工</td>
                            </tr>
                            <tr>
                              <td><label id='entering${wk.macAddr}'>进件中</td>
                              <td><label id='exitongoing${wk.macAddr}'>出件中</td>
                            </tr>
                            <tr>
                              <td><label id='workstationoverload${wk.macAddr}'>过载</td>
                              <td><label id='railwarning${wk.macAddr}'>触栏</td>
                            </tr>
                            <tr>
                               <td><label id='urgentstop${wk.macAddr}'>急停</td>
                               <td><label id='destion${wk.macAddr}'></td>
                            </tr>
                         </table>
                      </td>
                  </c:if>
	             <c:if test="${wk.macAddr <0}">
                      <td class="posonelongwhite"></td>
                  </c:if>
	             
                </c:forEach> 
	          </tr>
	          
	          
	          
	          
	          <tr>
	             <c:forEach var="wk" begin="0" end="14" step="1" items="${workstations}">   
	              <td class="posmid"></td>
                </c:forEach> 
	            
	          </tr>
	         
	          <tr> 
	             <c:forEach var="wk" begin="15" end="29" step="1" items="${workstations}">   
	             <c:if test="${wk.macAddr >=0}">
	                  
                      <td  class="posonelong" id="${wk.code}" onclick="showRMenu('${wk.code}')" platformType="0" macAddr="${wk.macAddr}">
                          <table>
                            <tr> 
                               <td><label id='online${wk.macAddr}'>在席</td>
                               <td><label id='enterenable${wk.macAddr}'>允入</td>
                            </tr>
                            <tr>
                               <td><label id='exitenbale${wk.macAddr}'>允出</td>
                               <td><label id='complete${wk.macAddr}'>完工</td>
                            </tr>
                            <tr>
                              <td><label id='entering${wk.macAddr}'>进件中</td>
                              <td><label id='exitongoing${wk.macAddr}'>出件中</td>
                            </tr>
                            <tr>
                              <td><label id='workstationoverload${wk.macAddr}'>过载</td>
                              <td><label id='railwarning${wk.macAddr}'>触栏</td>
                            </tr>
                            <tr>
                               <td><label id='urgentstop${wk.macAddr}'>急停</td>
                               <td><label id='destion${wk.macAddr}'></td>
                            </tr>
                         </table>
                       </td>
                  </c:if>
	             <c:if test="${wk.macAddr <0}">
                      <td class="posonelongwhite"></td>
                  </c:if>
                  
                </c:forEach> 
	          </tr>
	           <tr> 
	             <c:forEach var="wk" begin="15" end="29" step="1" items="${workstations}">   
	             <td  class="postitle ">
                  <c:out value="${wk.code}" />   
                  </td>
                </c:forEach>  
	            
	             
	          </tr>
	           <tr> 
	             <c:forEach var="wk" begin="15" end="29" step="1" items="${workstations}">   
	             
	             
	             <td  class="postitleDesc ">
	             
                  <c:out value="${wk.nameCn}" />   
                  </td>
                  
                </c:forEach> 
	          </tr>
	       </table>
	    </div>	
	    
	    <br>
	    <br>
	    <div>
	    <table class='table'>
	       <tr><td>RGV 当前位 <label id="rgvCurrentPos"></label></td>
	           <td>RGV 目标位 <label id="rgvDestPos"></label></td>
	           
	        </tr>   
	    </table>
	    </div>	
		
  		
   <div id="edit_productlineWorkstation_dialog" class="hide" ></div>
   
  
   
   
</div>

</body>




<script type="text/javascript">
$(function(){
	
	getMonitor();
});
setInterval("getMonitor()",60000); //60秒刷新一次
function getMonitor(){
	
	//getWorkstaitonRFIDs();
	
	getCurrentRGVStatus();
	
	
	
}
</script>


<script type="text/javascript">
function getWorkstaitonRFIDs(){
	
	
var  formdata = new FormData();

var actionUrl= "<%=request.getContextPath()%>/plc/getWorkstationRFIDs.ef";

jQuery.ajax( {  
type:"POST",
url : actionUrl,  
data : formdata , /*formdata,*/  
user : "json",  
cache : false,  
processData : false,
contentType : false,  
error : function() {  				              
    Message.showWarning("网络故障！");
},  
success : function(data) {
	//Message.showWarning(data);
	var list = JSON.parse(data);
	
	for(i=0;i<list.length;i++){
		macAddr= i+1;
		wk=$("[macaddr='"+macAddr+"']");
		if(list[i].rdataval==0){
			$(wk).text('');
		}else{
			$(wk).text(list[i].rdataval);
		}
		
   }                                           
}
});
}
</script>
<script>
function getCurrentRGVStatus(){
	
	
var  formdata = new FormData();

var actionUrl= "<%=request.getContextPath()%>/rgv/ajaxGetRGVStatus.ef";

jQuery.ajax( {  
type:"POST",
url : actionUrl,  
data : formdata , /*formdata,*/  
user : "json",  
cache : false,  
processData : false,
contentType : false,  
error : function() {  				              
    Message.showWarning("网络故障！");
},  
success : function(data) {
	//Message.showWarning(data);
	var data = JSON.parse(data);
	displayRGV(data);
	for(i=0;i<24;i++){
		macAddr= i+1;
		displayValueText("destion"+i,data.destions[i]);
		displayRunningBoolean("online"+i,data.onlines[i]);
		displayRunningBoolean("enterenable"+i,data.enterEnables[i]);
		displayRunningBoolean("exitenable"+i,data.exitEnables[i]);
		displayRunningBoolean("complete"+i,data.completes[i]);
		displayRunningBoolean("entering"+i,data.enterings[i]);
		displayRunningBoolean("exitongoing"+i,data.exitOngoings[i]);
		
		displayWarningBoolean("railwarning"+i,data.railWarnings[i]);
		displayWarningBoolean("workstationoverload"+i,data.workstationOverloads[i]);
		displayWarningBoolean("urgentstop"+i,data.urgentStops[i]);
		//$("#online"+i).text(data.onlines[i]);
		//wk=$("[macaddr='"+macAddr+"']");
		/* if(list[i].rdataval==0){
			$(wk).text('');
		}else{
			$(wk).text(list[i].rdataval);
		} */
		
   }                                           
}
});
}
/**boolean **/
function displayRunningBoolean(divId, b){
	if(b){
		$("#"+divId).css("color","#00ff00");
	}else{
		$("#"+divId).css("color","#c0c0c0");
	}
}
function displayWarningBoolean(divId, b){
	if(b){
		$("#"+divId).css("color","#ff0000");
	}else{
		$("#"+divId).css("color","#c0c0c0");
	}
}
function displayValueText(divId, b){
	if(b>0){
		$("#"+divId).text("目标:"+b);
	}else{
		$("#"+divId).text("目标:");
	}
	
}

function displayRGV(data){
	$("#rgvDestPos").text(data.rgvDestPos);
	$("#rgvCurrentPos").text(data.rgvCurrentPos);
}
</script>
<script>

/*function showRMenu(wkid){
	Message.showWarning(wkid);
}*/

var rMenu;
var operateCellId;
var operateTdid;
function showRMenu(wkid){
	
	
	cellid=wkid;
	cell=$("#"+wkid);
	
	
	operateCellId= cellid;
	operateTdid=wkid;
	
	td=$("#"+wkid);
	x= td.offset().left;
	y=td.offset().top+td.height()*1/3;
	x=x+td.width()*1/5;
	
	$("#rMenu ul").show();
	var org= $("#"+operateTdid).css("background-color");
	org=rgb2hex(org);
	/*if(org=='#00ced1'){
		$("#workDayMenu").hide();
		$("#restDayMenu").show();
	}
	
	if(org=='#f29cb1'){
		$("#workDayMenu").show();
		$("#restDayMenu").hide();
	}*/
	$("#shiftMenu").show();
	
	 $("body").bind("mousedown", onBodyMouseDown);
	rMenu.css({"top":y+"px", "left":x+"px", "visibility":"visible"});
}

function rgb2hex(rgb) {
	rgb = rgb.match(/^rgb\((\d+),\s*(\d+),\s*(\d+)\)$/);
	function hex(x) {
		return ("0" + parseInt(x).toString(16)).slice(-2);
	}
	return "#" + hex(rgb[1]) + hex(rgb[2]) + hex(rgb[3]);
}



</script>

</html>