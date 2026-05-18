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

<link rel="stylesheet" type="text/css" media="screen" href="<%=request.getContextPath()%>/css/workstation2.css" />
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
 	 $('#workstation_RFID_menu').addClass('active');
 }); 
 
 $(function(){
	 
	 fullscreen=true;
	 $("#screenchoice").text("显示菜单栏");
	 $("#sidebar").addClass("hide");
	 $("#mainContentDiv").css({"margin-left":"0px"});
 });
 </script>
</head>
<body >
<%@include file="/common/topbar.jsp"%>  
<div class="container-fluid nopadding">
<%@include file="/common/leftMenu.jsp"%>  
 <div class="container-fluid nopadding"  id="mainContentDiv" >
    <%@include file="workstationRFIDHeader.jsp"%> 
   
	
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
	             <c:forEach var="wk" begin="0" end="14" step="1" >   
	              <td class="posmid" id="mid${wk }"></td>
                 
                </c:forEach> 
	            
	          </tr>
	          
	          <tr> 
	             <c:forEach var="wk" begin="15" end="29" step="1" items="${workstations}">   
	             <c:if test="${wk.macAddr >=0}">
	                  
                      <td  class="posonelong" id="${wk.code}" onclick="showRMenu('${wk.code}')" platformType="0"  macAddr="${wk.macAddr}">
                        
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
	<br>	
	<br>	
	 
  	<div style="align:right;" class="col-sm-3">
  	  <label style="text-align:center;background-color:#099e67;color:#ffffff">允许送入</label>
  	  <label style="text-align:center;background-color:#c0c0c0;color:#ffffff">不允许送入</label>
  	</div>
  		
   <div id="edit_productlineWorkstation_dialog" class="hide" ></div>
   <div id="confirmMove_dialog"  class="hide clearfix form-actions" >
        <table width="90%"><tr>
               <td width="50%" align="center"><button id="confirmMoveBtn" class=" btn btn-sm btn-primary" >确定移动</button></td>
               
               <td width="50%" align="center"><button id="cancelMoveBtn" class=" btn btn-sm" >取消移动</button></td>
               </tr>
         </table>
   </div>
  
   
   <div id="rMenu" class="dropdown"> 
		   <div class="border">工位操作

		        <ul class="dropdown-menu flowmenudiv-nomargin">	
				<!-- <li id="rfidMenu" onclick='setWorkstationRFID()' ><a href="#">设置开关柜条形码</a></li> -->
				<li id="rfidMoveMenuFrom" onclick='moveRFIDFrom()' ><a href="#">从这里移出工件</a></li>
				<li id="rfidMoveMenuTo" onclick='moveRFIDTo()' ><a href="#">移动工件到这里</a></li>
				<li id="rfidMenu" onclick='openHistoryWindow()' ><a href="#">查看加工过程</a></li>
			    </ul>
		   </div> 
           <div class="out"> 
            <div class="in"></div> 
</div> 
</div> 
</div>

</body>


<script type="text/javascript">

$(function(){
	setCurrentTime();
});

function setCurrentTime(){
	var dd = new Date();
	var yy= dd.getFullYear();
	var mon= dd.getMonth()+1;
	var d= dd.getDate();
	var hh= dd.getHours();
	var m= dd.getMinutes();
	if(m<10)m="0"+m;
	var today= "当前时间:"+yy+"-"+mon+"-"+d +" "+hh+":"+m;
	$("#todayId").text(today);
}

</script>

<script type="text/javascript">
$(function(){
	rMenu = $("#rMenu");
	getMonitor();
});
setInterval("getMonitor()",6000); //6秒刷新一次
function getMonitor(){
	
	getWorkstaitonProduct();
	getCurrentRGVStatus();
	//getPlanMonitor();
	//setCurrentTime();
	
}
</script>

<script type="text/javascript">
function getPlanMonitor(){
	
	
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
				//Message.showWarning(data);
				var data = JSON.parse(data);
				$("#workingQtyText").html(data.wkQty);
				$("#completedQtyText").html(data.completedQty);
				  
				//$("#todayId").text("当前时间:"+data.currentDateTime );
			}
      });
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
		        	   //$("#sn"+i).text(sn);
		        	  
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
/**boolean **/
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

function rgb2hex(rgb) {
	rgb = rgb.match(/^rgb\((\d+),\s*(\d+),\s*(\d+)\)$/);
	function hex(x) {
		return ("0" + parseInt(x).toString(16)).slice(-2);
	}
	return "#" + hex(rgb[1]) + hex(rgb[2]) + hex(rgb[3]);
}

function hideRMenu() {
	
	if (rMenu) rMenu.css({"visibility": "hidden"});
	$("body").unbind("mousedown", onBodyMouseDown);
	
}
function onBodyMouseDown(event){
	if (!(event.target.id == "rMenu" || $(event.target).parents("#rMenu").length>0)) {
		rMenu.css({"visibility" : "hidden"});
	}
}

</script>
<script>
 function setWorkstationRFID(){
	 hideRMenu();
	 //Message.showWarning(operateCellId);
	 openWorkstationRFID(operateCellId);
}
 
function moveRFID(){
	 hideRMenu();
	 
	 moveWorkstationRFID(operateCellId);
}
 
 var edit_productlineWorkstation_dialog;
	function openWorkstationRFID(cellvalue){
		
		edit_productlineWorkstation_dialog = $( "#edit_productlineWorkstation_dialog" ).removeClass('hide').dialog({
			modal: true,		
			autoOpen:true,
			title: "手工设置工位上的RFID编码",
			title_html: true,
			closeOnEscape:true, /**esc key for exit **/
			closeText: '离开',
			maxHeight: 800,maxWidth:1000,minHeight:500,minWidth:800,
			buttons: [ 
				
				{
					text: "关闭",
					"class" : "btn btn-primary btn-xs",
					click: function() {
						//$("#edit_user_dialog").dialog( "close" );
						//$(this).dialog( "destroy" );
						edit_productlineWorkstation_dialog.dialog('close');
					} 
				}
			],
			close: function(event, ui){
				//reloadDataGrid();
				//Message.showWarning('will exit'); 关闭前
			},
		   beforeClose: function( event, ui ){
			   //Message.showWarning('before exit');//关闭前 
			   //reloadDataGrid();
		   }
		}); 
    $( "#edit_productlineWorkstation_dialog" ).load('<%=request.getContextPath()%>/plc/setWorkstationRFID.ef',{workstation:cellvalue}, function(){
			 
		 });
    $(".ui-dialog-title").addClass("ems-edit-dialog-title");
  
		
	}
	
	
function moveWorkstationRFID(cellvalue){
		
		edit_productlineWorkstation_dialog = $( "#edit_productlineWorkstation_dialog" ).removeClass('hide').dialog({
			modal: true,		
			autoOpen:true,
			title: "手工移动工件",
			title_html: true,
			closeOnEscape:true, /**esc key for exit **/
			closeText: '离开',
			maxHeight: 800,maxWidth:800,minHeight:500,minWidth:500,
			buttons: [ 
				
				{
					text: "关闭",
					"class" : "btn btn-primary btn-xs",
					click: function() {
						//$("#edit_user_dialog").dialog( "close" );
						//$(this).dialog( "destroy" );
						edit_productlineWorkstation_dialog.dialog('close');
					} 
				}
			],
			close: function(event, ui){
				//reloadDataGrid();
				//Message.showWarning('will exit'); 关闭前
			},
		   beforeClose: function( event, ui ){
			   //Message.showWarning('before exit');//关闭前 
			   //reloadDataGrid();
		   }
		}); 
    $( "#edit_productlineWorkstation_dialog" ).load('<%=request.getContextPath()%>/plc/workstationRFIDMove.ef',{workstation:cellvalue}, function(){
			 
		 });
    $(".ui-dialog-title").addClass("ems-edit-dialog-title");
  
		
	}
var movefromCellId='0',movetoCellId='0';	
function moveRFIDFrom(){
	 hideRMenu();
	 
	 if(movefromCellId!='0'){
		 $("#"+movefromCellId).css("background-color","#4682B4");
		 //$("#"+movefromCellId).text("");
		 t1=$("#"+movefromCellId).text();
		 t1=t1.substr(8);
		 $("#"+movefromCellId).text(t1);
	 }
	 if(movetoCellId!='0'){
		 $("#"+movetoCellId).css("background-color","#4682B4");
		 
		 $("#"+movetoCellId).text("");
	 }
	 movefromCellId=operateCellId;
	 $("#"+operateCellId).css("background-color","#f14605");
	 txt= $("#"+operateCellId).text();
	 
	 $("#"+operateCellId).text("从这移出"+txt);
	 //moveWorkstationRFID(operateCellId);
}
function moveRFIDTo(){
	 hideRMenu();
	 if(movefromCellId=='0'){
		 Message.showWarning("请先设置从工位移出");
		 return;
	 }
	 /*fromPlatformType=$("#"+movefromCellId).attr("platformType");
	 toPlatformType=$("#"+operateCellId).attr("platformType");
	 if(fromPlatformType==0 && (toPlatformType==1 || toPlatformType==2) ){
		 Message.showWarning("源托盘和目的工位的托盘类型不一致！");
		 return;
	 }
	 if(fromPlatformType!=toPlatformType){
		 Message.showWarning("源托盘和目的工位的托盘类型不一致！");
		 return;
	 }*/
	 
	 if(movetoCellId!='0'){
		 $("#"+movetoCellId).css("background-color","#4682B4");
		 $("#"+movetoCellId).text("");
	 }
	 movetoCellId=operateCellId;
	 $("#"+operateCellId).css("background-color","#100f0f");
	 $("#"+operateCellId).text("移动到这");
	// moveWorkstationRFIDFromTo(movefromCellId,movetoCellId);
	 moveWorkstationRFIDFromToConfirm(movefromCellId,movetoCellId);
}

function moveWorkstationRFIDFromTo(movefromCellId,movetoCellId){
	
	edit_productlineWorkstation_dialog = $( "#edit_productlineWorkstation_dialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: "手工移动工件",
		title_html: true,
		closeOnEscape:true, /**esc key for exit **/
		closeText: '离开',
		maxHeight: 800,maxWidth:800,minHeight:500,minWidth:500,
		buttons: [ 
			
			{
				text: "关闭",
				"class" : "btn btn-primary btn-xs",
				click: function() {
					//$("#edit_user_dialog").dialog( "close" );
					//$(this).dialog( "destroy" );
					edit_productlineWorkstation_dialog.dialog('close');
				} 
			
			}
		],
		close: function(event, ui){
			//reloadDataGrid();
			//Message.showWarning('will exit'); 关闭前
		},
	   beforeClose: function( event, ui ){
		   //Message.showWarning('before exit');//关闭前 
		   //reloadDataGrid();
	   }
	}); 
$( "#edit_productlineWorkstation_dialog" ).load('<%=request.getContextPath()%>/plc/workstationRFIDMoveFromTo.ef',{fromwk:movefromCellId,towk:movetoCellId}, function(){
		 
	 });
$(".ui-dialog-title").addClass("ems-edit-dialog-title");

	
}


function moveWorkstationRFIDFromToConfirm(movefromCellId,movetoCellId){
	//$("#confirmMove_dialog").removeClass('hide');
	edit_productlineWorkstation_dialog = $( "#confirmMove_dialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: "手工移动工件确认",
		title_html: true,
		closeOnEscape:true, /**esc key for exit **/
		closeText: '关闭',
		maxHeight: 150,maxWidth:200,minHeight:50,minWidth:100,
		buttons: [ 
			 
		],
		close: function(event, ui){
			//reloadDataGrid();
			//Message.showWarning('will exit'); 关闭前
		},
	   beforeClose: function( event, ui ){
		   //Message.showWarning('before exit');//关闭前 
		   //reloadDataGrid();
	   }
	}); 

   $(".ui-dialog-title").addClass("ems-edit-dialog-title");
   $("#confirmMoveBtn").attr("disabled",false);

	
}
var readPLCConfrimMoveTimer;
$("#confirmMoveBtn").click(function(){
	$("#confirmMoveBtn").attr("disabled",true);
	
	//Message.showWarning("confirm move from "+ movefromCellId + " to "+movetoCellId );
	var fromMacAddr= $("#"+movefromCellId).attr("macAddr");
	var toMacAddr=$("#"+movetoCellId).attr("macAddr");
	//Message.showWarning("confirm move from "+ fromMacAddr + " to "+toMacAddr );
	var  formdata = new FormData();
	formdata.append('fromMacAddr',fromMacAddr);
	formdata.append('toMacAddr',toMacAddr);
	var actionUrl= "<%=request.getContextPath()%>/plc/confirmMoveRFID.ef";
	
	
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
		    	data=JSON.parse(data);
		    	if(data.resultCode.localeCompare("success")!=0){
		    		Message.showWarning(data.message);
		    		edit_productlineWorkstation_dialog.dialog("close");
		    	}else{
		    		Message.showWarning("指令下发");
		    	   
		    	    //edit_productlineWorkstation_dialog.dialog("close");
		    	    /**comment by clark 20190521**/
		    	   // readPLCConfrimMoveTimer=setInterval('readPLCConfirmRFIDMove();', 3000); 
		    	    
		      }  
		    	
		    }  
    }); 
	
	
});

$("#cancelMoveBtn").click(function(){
	
	edit_productlineWorkstation_dialog.dialog('close');
	if(movefromCellId!='0'){
		 $("#"+movefromCellId).css("background-color","#4682B4");
		 t1=$("#"+movefromCellId).text();
		 t1=t1.substr(8);
		 $("#"+movefromCellId).text(t1);
		 movefromCellId=0;
	 }
	 if(movetoCellId!='0'){
		 $("#"+movetoCellId).css("background-color","#4682B4");
		 $("#"+movetoCellId).text("");
		 movetoCellId=0;
	 }
});

function readPLCConfirmRFIDMove(){
	
	
	   var  formdata = new FormData();
	   formdata.append("rfid",$("#platformCodeId").val());
	   formdata.append("route",$("#routeId").val());

	   var actionUrl= "<%=request.getContextPath()%>/plc/getPLCConfirmRFIDMove.ef";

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
	   	        if(data=='YES'){
	   	        	/*****PLC成功接受移动指令***/
	   	        	window.clearInterval(readPLCConfrimMoveTimer);
	   	           // Message.showWarning("成功移动");
	   	            
	   	            Message.showSuccessInfo("成功移动",1000);
			    	   
		    	    edit_productlineWorkstation_dialog.dialog("close");
	   	  	  
	   	        }
			   	
	   	                                          
	     }
	   });
	  }
function openHistoryWindow(){
	
	 
	 t1=operateCellId.substr(2);
	 s= $("#sn"+t1).text();
	 
 	  s=s.trim();
 	  if(s=="")return;
 	  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
 		
 		url="<%=request.getContextPath()%>/swprocess/swTrace.ef?sn="+s ;
 		window.open( url, '_blank', sFeatures );
 		
 		return false;
 }
</script>
</html>