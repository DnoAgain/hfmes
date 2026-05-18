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

<link rel="stylesheet" type="text/css" media="screen" href="<%=request.getContextPath()%>/css/workstationactive.css" />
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
 	 $('#workstation_active_menu').addClass('active');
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
 <div class="container-fluid nopadding" id="mainContentDiv">
    <%@include file="workstationActiveHeader.jsp"%> 
   <div>
	<label style="font-size:11pt;" >图示:</label>	
										        <label style="background: #19ad4d;color: #FFFFFF;width:90px;text-align:center">可用</label>	
										        <label style="background: #ff0000;color: #FFFFFF;width:90px;text-align:center">禁用</label>
	</div>									        	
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
		                    <td  class="posonelongactive${wk.isActive}" id="${wk.code}" onclick="showRMenu('${wk.code}')" platformType="0" macAddr="${wk.macAddr}">
		                          <c:if test="${wk.rfid>0 }">
	                               ${wk.rfid }
	                               </c:if>
		                       </td>
                         </c:if>
                         <c:if test="${wk.macAddr < 0}">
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
	                  <td  class="posonelongactive${wk.isActive}" id="${wk.code}" onclick="showRMenu('${wk.code}')" platformType="0" macAddr="${wk.macAddr}">
	                          <c:if test="${wk.rfid>0 }">
                               ${wk.rfid }
                               </c:if>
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
	        <div class="clearfix form-actions" style='text-align:center'>
                                                							         
											    <button type="button"  id="confirmActiveBtn"  class=" btn btn-sm btn-primary" id="saveBtn">
															<spring:message code="button.save"/>
															<i class="icon-ok bigger-110"></i>
												</button>		

											     &nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;
											     <button type="reset" id="cancelActiveBtn" class="btn btn-sm" >
															<spring:message code='button.reset'/>															
															<i class="icon-undo"></i>
												</button>
												
									      	
									      
									     
												
           </div>	
	    </div>		
		
  		
   <div id="edit_productlineWorkstation_dialog" class="hide" ></div>
   
  <!-- <div id="edit_shift_dialog" class="hide  " ></div> -->
   <!--  <div id="rMenu" class="dropdown">
	<ul class="dropdown-menu">	
		<li id="workDayMenu" onclick='setWorkDay()' ><a href="#">设置成工作日</a></li>
		<li id="restDayMenu" onclick='setRestDay()' ><a href="#">设置成节假日</a></li>
		<li id="shiftMenu" onclick='setShift()' ><a href="#">设置班次</a></li>
	</ul>
   </div> -->
   
    
</div>

</body>



<script>

/*function showRMenu(wkid){
	Message.showWarning(wkid);
}*/

var rMenu;
var operateCellId;
var operateTdid;

function showRMenu(wkid){
	operateTdid=wkid;
	
	var org= $("#"+operateTdid).css("background-color");
	org=rgb2hex(org);
	if(org=='#19ad4d'){
		rfid=$("#"+operateTdid).text();
		rfid=rfid.trim();
		if(rfid.length>0){
			Message.showWarning("该工位还有托盘，不能关闭");
			return;
		}
		
		$("#"+operateTdid).css("background-color","#ff0000");
    }else{
    	
    	$("#"+operateTdid).css("background-color","#19ad4d");
    }

		
	
}
function showRMenu_old(wkid){
	
	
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
 



$("#confirmActiveBtn").click(function(){
	//Message.showWarning("confirm move from "+ movefromCellId + " to "+movetoCellId );
	var  formdata = new FormData();
	for(i=0;i<=22;i++){
		
		org=$("[macaddr='"+i+"']").css("background-color");
		
        org=rgb2hex(org);
        if(org=='#19ad4d'){
        	//formdata.append('wkip'+i,1);
        	formdata.append('active',i);
        }else{
        	//formdata.append('wkip'+i,0);
        	formdata.append('inactive',i);
        }
	}
	
	
	
	
	
	var actionUrl= "<%=request.getContextPath()%>/plc/confirmWorkstationActive.ef";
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
		    		
		    	}else{
		    		Message.showWarning("设置完成");
		    	   
		    	    
		         }  
		    	
		    }  
    }); 
	
	
});

$("#cancelMoveBtn").click(function(){
	
	edit_productlineWorkstation_dialog.dialog('close');
});



</script>
</html>