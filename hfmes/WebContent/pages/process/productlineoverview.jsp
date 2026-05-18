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
	 $('#assist_group').addClass('open');
	 $('#assist_group').addClass('active');
 	 $('#prouductline_overview_menu').addClass('active');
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
    <%@include file="productlineoverviewHeader.jsp"%> 
   
	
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
                       
                          <label id='sn${wk.macAddr}' style="word-break:break-all;word-wrap:break-word;"></label>
                          <label id='enterDatetime${wk.macAddr}'></label>
                          <label id='exitDatetime${wk.macAddr}'></label>
                        
                        </td>
                  </c:if>
	             <c:if test="${wk.macAddr <0}">
                      <td class="posonelongwhite"></td>
                  </c:if>
	             
                </c:forEach> 
	          </tr>
	          
	          
	          
	          
	          <tr>
	             <c:forEach var="wk" begin="0" end="14" step="1" >   
	              <td class="posmid" id="mid${wk}"></td>
                </c:forEach> 
	            
	          </tr>
	         
	          <tr> 
	             <c:forEach var="wk" begin="15" end="29" step="1" items="${workstations}">   
	             <c:if test="${wk.macAddr >=0}">
	                  
                      <td  class="posonelong" id="${wk.code}" onclick="showRMenu('${wk.code}')" platformType="0" macAddr="${wk.macAddr}">
                       
                          <label id='sn${wk.macAddr}' style="word-break:break-all;word-wrap:break-word;"></label>
                          <label id='enterDatetime${wk.macAddr}'></label>
                          <label id='exitDatetime${wk.macAddr}'></label>
                        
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
		
  		
   <div id="edit_productlineWorkstation_dialog" class="hide" ></div>
   
   <!-- <div class="col-sm-12">
      <table width="90%" align="center">
         <tr><td ><button id='clearAll'  class=" btn btn-sm btn-primary">清空所有站位的进出记录</button>
            </td></tr>
      </table>
   </div> -->
</div>

<div id="rMenu" class="dropdown"> 
		   <div class="border">查看

		        <ul class="dropdown-menu flowmenudiv-nomargin">	
				<li id="productHistoryMenu" onclick='viewProductHistory()' ><a href="#">产品加工历史</a></li>
				<!-- <li id="rfidMoveMenuFrom" onclick='moveRFIDFrom()' ><a href="#">从这里移出工件</a></li>
				<li id="rfidMoveMenuTo" onclick='moveRFIDTo()' ><a href="#">移动工件到这里</a></li> -->
			    </ul>
		   </div> 
           <div class="out"> 
            <div class="in"></div> 
</div> 
</div> 

</body>




<script type="text/javascript">
$(function(){
	rMenu = $("#rMenu");
	getMonitor();
});
//setInterval("getMonitor()",60000); //60秒刷新一次
function getMonitor(){
	
	getWorkstaitonProduct();
	getCurrentRGVStatus();
	
	
}
</script>



<script type="text/javascript">
function getWorkstaitonProduct(){
	
	//setCurrentTime(); /***设置时间***/
	var  formdata = new FormData();
	
	var actionUrl= "<%=request.getContextPath()%>/plc/getCurrentWorkstations.ef";
	
	jQuery.ajax( {  
	type:"POST",
	url : actionUrl,  
	data : formdata , /*formdata,*/  
	user : "json",  
	cache : false,  
	processData : false,
	contentType : false,  
	error : function() {  				              
	    Message.showWarning("操作不成功！");
	},  
	success : function(data) {
		displayWorkstation(data);
		                                          
	  }/**end success**/
	});
}

function displayWorkstation(data){
	//Message.showWarning(data);
	var list = JSON.parse(data);
	//var W1;
	var enterDatetime;
	var exitDatetime;
	var sn;
	var staffCode;
	
	for(i=0;i<list.length;i++){
		        sn=list[i].sn;
		        enterDatetime= list[i].enterDatetime;
		        exitDatetime=list[i].exitDatetime;
		        if(sn!=null){
		        	   sn=$.trim(sn);
		        	   if(sn.length>0){
		        		   var pre=sn.substring(0,10);
			        	   var next= sn.substring(10);
			        	   $("#sn"+i).text(pre+"_"+next);
		        	   }else{
		        		   $("#sn"+i).text("");
		        	   }
		        }else{
		           $("#sn"+i).text("");
		        }
		        if(enterDatetime!=null ){
		        	  $("#enterDatetime"+i).text("进:"+enterDatetime);
		        }else{
		        	   $("#enterDatetime"+i).text("");
		        }
		        if(exitDatetime!=null ){
		        	  $("#exitDatetime"+i).text("出:"+exitDatetime);
		        }else{
		          	$("#exitDatetime"+i).text("");
		        }
   } /**end for cycle **/
}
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
			displayRunningBoolean("ST"+i,data.enterEnables[i]);
			//displayRunningBoolean("enterenable"+i,data.enterEnables[i]);
			/*displayValueText("destion"+i,data.destions[i]);
			displayRunningBoolean("online"+i,data.onlines[i]);
			displayRunningBoolean("exitenable"+i,data.exitEnables[i]);
			displayRunningBoolean("complete"+i,data.completes[i]);
			displayRunningBoolean("entering"+i,data.enterings[i]);
			displayRunningBoolean("exitongoing"+i,data.exitOngoings[i]);
			
			displayWarningBoolean("railwarning"+i,data.railWarnings[i]);
			displayWarningBoolean("workstationoverload"+i,data.workstationOverloads[i]);
			displayWarningBoolean("urgentstop"+i,data.urgentStops[i]);
			*/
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
function displayRunningBoolean(divId, b){
	/*if(b){
		$("#"+divId).css("color","#00ff00");
	}else{
		$("#"+divId).css("color","#c0c0c0");
	}
	*/
	if(b){
		$("#"+divId).css("background-color","#099e67");
	}else{
		$("#"+divId).css("background-color","#c0c0c0");
	}
}	
function displayRGV(data){
	//alert(data.rgvCurrentPos);
	for(i=0;i<=14;i++){
		$("#mid"+i).text("");
	}
	i=data.rgvCurrentPos;
	i=getMidRailPos(i);
	j=data.rgvDestPos;
	j=getMidRailPos(j);
	$("#mid"+i).text("RGV");
	if(j>0){
	  $("#mid"+j).text("RGV-->|");
	}
	
}
function getMidRailPos(i){
	if(i>=0 && i<=14) return i;
	switch(i){
	  case 15:
		  i=2;
		  break;
	  case 16:
		  i=3;
		  break;
	  case 17:
		  i=4;
		  break;
	  case 18:
		  i=6;
	      break;
	  case 19: 
		  i=8;
		  break;
	  case 20:
		  i=10;
		  break;
	  case 21:
		  i=12;
		  break;
	  case 22:
		  i=14;
		  break;
	}
	return  i;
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

function onBodyMouseDown(event){
	if (!(event.target.id == "rMenu" || $(event.target).parents("#rMenu").length>0)) {
		rMenu.css({"visibility" : "hidden"});
	}
}
function hideRMenu() {
	
	if (rMenu) rMenu.css({"visibility": "hidden"});
	$("body").unbind("mousedown", onBodyMouseDown);
	
}
function rgb2hex(rgb) {
	rgb = rgb.match(/^rgb\((\d+),\s*(\d+),\s*(\d+)\)$/);
	function hex(x) {
		return ("0" + parseInt(x).toString(16)).slice(-2);
	}
	return "#" + hex(rgb[1]) + hex(rgb[2]) + hex(rgb[3]);
}



</script>
<script>
function viewProductHistory(){
	 hideRMenu();
	 s=operateCellId;
	 s=s.substring(2);
	 s="sn"+s;
	 s=$("#"+s).text();
	 openHistoryWindow(s);
}
function openHistoryWindow(s){
 	  //s=$("#productSerialCodeId").val();
 	  s=s.trim();
 	  if(s=="")return;
 	  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
 		
 		url="<%=request.getContextPath()%>/swprocess/swTrace.ef?sn="+s ;
 		window.open( url, '_blank', sFeatures );
 		
 		return false;
 }
</script>

</html>