<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
     <%@include file="/common/bootstrapinit.jsp"%> 

<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">


 <%@include file="/common/common_import.jsp"%> 
 
 
 <style>
 element.style {
    left: 670px;
    
}
 .wmsoverviewnew {
    background-position-x: center;
    /* background-image: url(../assets/images/rmdq.png); */
    height: 362px;
    width: 1425px;
    background-repeat: no-repeat;
    background-color: #006b91 !important;
}
 
   .vsgray{
  position:absolute;
  color:black;
  width:87px;height:75px;background:#eeeeee;
  border-width:1px;
    border-color:#ffffff;
    border: 2px solid #F0F8FF;
    text-align:center;
}
   .vsgray4{
  position:absolute;
  color:black;
  width:43px;height:37px;background:#eeeeee;
  border-width:1px;
    border-color:#ffffff;
    border: 2px solid #F0F8FF;
    text-align:center;
}
.vsgreen{
  position:absolute;
  color:#ffffff;
  width:87px;height:75px;background:#099e67;
  border-width:1px;
    border-color:#ffffff;
    border: 2px solid #F0F8FF;
    text-align:center;
    
}
 .hgreen{
    position:absolute;
    color:#ffffff;
   
    width:87px;height:75px;background:#099e67;
    border-width:1px;
    border-color:#ffffff;
    border: 2px solid #F0F8FF;
    text-align:center;
 }
 .hgray{
    position:absolute;
    color:black;
    width:87px;height:75px;background:#eeeeee;
    border-width:1px;
    border-color:#ffffff;
    border: 2px solid #F0F8FF;
    text-align:center;
 }
.noteDiv{
    position:absolute;
  color:#ffffff;
  background:#006b91;
  border-width:0px;
   font-size:9px;
    text-align:center;
} 
 .totalDiv{
    background-position-x:center;
	height:180px;
	width:300px;
	background-repeat: no-repeat;
	background-color:#f0f0f0!important;
 }
 
 
 
 
  
  
  


.vlineshort{
   position:absolute;
  color:black;
  width:0px;background:#006b91;
  
  border-left:1px dashed #ffffff;
  
    
}

.hlineshort{
   position:absolute;
  color:black;
  height:0px;background:#006b91;
  
  border-top:1px dashed #ffffff;
  
    
}

.vlineshort_red{
   position:absolute;
  color:black;
  width:0px;background:#006b91;
  
  border-left:1px solid #ff0000;
}

.hlineshort_red{
   position:absolute;
  color:black;
  height:0px;background:#006b91;
  border-top:1px solid #ff0000;
}


.vlineshort_dqs{
   position:absolute;
  color:black;
  width:0px;background:#006b91;
  
  border-left:2px solid #cc00ff;
}

.hlineshort_dqs{
   position:absolute;
  color:black;
  height:0px;background:#006b91;
  border-top:2px solid #cc00ff;
}

.vlineshort_dqc{
   position:absolute;
  color:black;
  width:0px;background:#006b91;
  
  border-left:2px solid #ff6347;
}

.hlineshort_dqc{
   position:absolute;
  color:black;
  height:0px;background:#006b91;
  border-top:2px solid #ff6347;
}


#infoDiv {
  background-color: white; /* 背景颜色设置为白色 */
  border: 1px solid #ccc; /* 边框颜色为浅灰色 */
  padding: 10px; /* 内边距，保证内容不会紧贴边缘 */
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1); /* 添加阴影效果使下拉框更突出 */
}

.infoRow {
  display: flex; /* 使用flex布局 */
  justify-content: space-between; /* 标签和值两端对齐 */
  margin-bottom: 5px; /* 每行之间的间距 */
}

.infoRow span {
  font-size: 14px; /* 设置字体大小 */
  color: black; /* 字体颜色设置为黑色 */
}

.border {
  background-color: white; /* 边框内的背景为白色 */
}
</style>


 
 <script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
	 $('#wms_group').addClass('open');
	 $('#wms_group').addClass('active');
 	 $('#wlocation_init_menu').addClass('active');
 }); 
 </script>

</head>
<body>
  <!-- 顶部条 -->
 <%@include file="/common/topbar.jsp"%>  
 <%@include file="/common/screen.jsp"%> 
 
 <div class="container-fluid nopadding" id="main-container">
     <script type="text/javascript">
				try{ace.settings.check('main-container' , 'fixed')}catch(e){}
	</script>
	<div class="container-fluid nopadding">
	     <a class="menu-toggler" id="menu-toggler" href="#">
					<span class="menu-text"></span>
		</a>
		  <!-- 左边菜单 -->
		  <%@include file="/common/leftMenu.jsp"%>  
		  <div class="container-fluid nopadding" id="mainContentDiv">
		        <!-- 步骤 -->
		        
		       <!-- 主画面 --> 
		         <div class="row">
		                <%@include file="plinecontrolHeader.jsp"%> 
												<div class="row wmsoverviewnew" style="position:relative; align:center;"><!-- 开始 -->
						   <table width="100%" class="table">
						   						   <tr><td>
						    <div  style="position:relative; margin-left:1%">
						       <div  class="vlineshort_dqs" style="left:965px;top:206px;height:103px;"></div>
						       <div  class="hlineshort_dqs" style="left:965px;top:206px;width:94px;"></div>
						        <div  class="hlineshort_dqs" style="left:965px;top:309px;width:94px;"></div> 
						        <div  class='noteDiv' style="left:996px;top:289px;width:42px;height:10px;" >下线</div>
						        <div id="ST30" class='vsgray' style="left:970px;top:210px;" onclick="showRMenu(this)">30</div>	
						       <div  class="vlineshort_dqs" style="left:1059px;top:206px;height:103px;"></div>					    				       
						       
						       
						       
						       
						       <div  class="vlineshort" style="left:776px;top:206px;height:103px;"></div>
						       <div  class="hlineshort" style="left:776px;top:206px;width:188px;"></div>
						       <div  class="hlineshort" style="left:776px;top:309px;width:188px;"></div>
						       <div  class='noteDiv' style="left:903px;top:285px;width:42px;height:10px;" >回路电阻测试</div>
						       <div  class='noteDiv' style="left:806px;top:285px;width:42px;height:10px;" >机械特性测试</div>
						       <div id="ST29" class='vsgray' style="left:874px;top:210px;" onclick="showRMenu(this)">29</div>
						       <div id="ST28" class='vsgray' style="left:778px;top:210px;" onclick="showRMenu(this)">28</div>
							   <div  class="vlineshort" style="left:964px;top:206px;height:103px;"></div> 					       
						       
						       
                                 <div  class="vlineshort_dqs" style="left:390px;top:206px;height:103px;"></div>
						         <div  class="hlineshort_dqs" style="left:390px;top:206px;width:383px;"></div>
						         <div  class="hlineshort_dqs" style="left:390px;top:309px;width:383px;"></div>
						        <div id="ST27" class='vsgray' style="left:682px;top:210px;" onclick="showRMenu(this)">27</div>
						        <div id="ST26" class='vsgray' style="left:586px;top:210px;" onclick="showRMenu(this)">26</div>
						      	<div id="ST25" class='vsgray' style="left:490px;top:210px;" onclick="showRMenu(this)">25</div>
                                <div id="ST24" class='vsgray' style="left:394px;top:210px;" onclick="showRMenu(this)">24</div>
						       	<div  class='noteDiv' style="left:462px;top:289px;width:42px;height:15px;" >机构安装</div>
						       	<div  class='noteDiv' style="left:656px;top:289px;width:42px;height:15px;" >铜排安装</div>						          
						         <div  class="vlineshort_dqs" style="left:773px;top:206px;height:103px;"></div>
						         
						         
			                      <div  class="vlineshort" style="left:198px;top:206px;height:103px;"></div>
						         <div  class="hlineshort" style="left:198px;top:206px;width:188px;"></div>
						         <div  class="hlineshort" style="left:198px;top:309px;width:188px;"></div> 
						         <div id="ST23" class='vsgray' style="left:298px;top:210px;" onclick="showRMenu(this)">23</div>
						         <div id="ST22" class='vsgray' style="left:202px;top:210px;" onclick="showRMenu(this)">22</div>
						         <div  class='noteDiv' style="left:266px;top:289px;width:42px;height:15px;" >开关安装</div>
						         <div  class="vlineshort" style="left:386px;top:206px;height:103px;"></div>						   
						       
						       
						       

                                  <!-- <div id="ST21" class='vsgray' style="left:970px;top:31px;" onclick="showRMenu(this)">21</div>
						         <div  class='noteDiv' style="left:994px;top:5px;width:50px;height:25px;" >气箱上线</div> -->					
						         <div id="ST21" class='vsgray' style="left:106px;top:210px;" onclick="showRMenu(this)">21</div>
						         <div  class='noteDiv' style="left:126px;top:289px;width:53px;height:10px;" >气箱上线</div>
						         
						          
						         
						         
						         


						           
						           <!-- <div  class="vlineshort" style="left:930px;top:0px;height:351px;"></div> -->
						           


						           

						           
						             
						          
						          
						  
						            
						      

						             
						          <c:forEach  var="wk" begin="1" end="11" step="1">
						           <div id="M${wk}" class='hgray' style="left:${(wk-1)*96+10}px;top:120px;" ></div>
						              
						          </c:forEach>
						          
						       <!-- <div  class="vlineshort" style="left:6px;top:206px;height:100px;"></div>
						       <div  class="hlineshort" style="left:6px;top:206px;width:94px;"></div>
						       <div  class="hlineshort" style="left:6px;top:309px;width:94px;"></div> -->
						       <div  class="vlineshort" style="left:966px;top:3px;height:105px;"></div>
						       <div  class="hlineshort" style="left:966px;top:3px;width:94px;"></div> 
						       <div  class="hlineshort" style="left:966px;top:108px;width:94px;"></div>   
						       <div id="ST11" class='vsgray' style="left:970px;top:31px;" onclick="showRMenu(this)">11</div>
					        	   <div  class='noteDiv' style="left:994px;top:5px;width:50px;height:25px;" >局放测试</div>
						       <div  class="vlineshort" style="left:1060px;top:3px;height:105px;"></div>
						       
						        <div  class="vlineshort_dqs" style="left:582px;top:3px;height:105px;"></div>
						       <div  class="hlineshort_dqs" style="left:582px;top:3px;width:381px;"></div>
						       <div  class="hlineshort_dqs" style="left:582px;top:108px;width:381px;"></div>  						         
						       <div id="ST10" class='vsgray' style="left:874px;top:31px;" onclick="showRMenu(this)">10</div>
						       <div  class='noteDiv' style="left:900px;top:5px;width:24px;height:10px;" >检漏</div>
						       <div id="ST9" class='vsgray' style="left:778px;top:31px;" onclick="showRMenu(this)">9</div>
						       <div id="ST8" class='vsgray' style="left:682px;top:31px;" onclick="showRMenu(this)">8</div>
						       <div  class='noteDiv' style="left:800px;top:5px;width:24px;height:10px;" >缓存</div>
                               <div  class='noteDiv' style="left:720px;top:5px;width:24px;height:10px;" >缓存</div>
                               <div id="ST7" class='vsgray4' style="left:586px;top:31px;" onclick="showRMenu(this)">7</div>
                               <div id="ST15" class='vsgray4' style="left:630px;top:31px;" >15</div>
                               <div id="ST16" class='vsgray4' style="left:586px;top:70px;" >16</div>
                               <div id="ST17" class='vsgray4' style="left:630px;top:70px;" >17</div>
						       <div  class='noteDiv' style="left:618px;top:5px;width:24px;height:10px;" >检漏</div>					       
						      <div  class="vlineshort_dqs" style="left:963px;top:3px;height:105px;"></div> 

						      
								<div  class="vlineshort" style="left:294px;top:3px;height:105px;"></div>
						        <div  class="hlineshort" style="left:294px;top:3px;width:286px;"></div>
						        <div  class="hlineshort" style="left:294px;top:108px;width:286px;"></div> 
						        <div id="ST6" class='vsgray' style="left:490px;top:31px;" onclick="showRMenu(this)">6</div>
						       <div id="ST5" class='vsgray' style="left:394px;top:31px;" onclick="showRMenu(this)">5</div>
						       <div id="ST4" class='vsgray' style="left:298px;top:31px;" onclick="showRMenu(this)">4</div>
						      	<div  class='noteDiv' style="left:410px;top:5px;width:42px;height:10px;" >磨合工位</div>  					   
						         <div  class="vlineshort" style="left:580px;top:3px;height:105px;"></div> 
						      
						      
						      
						       <div  class="vlineshort_dqs" style="left:6px;top:3px;height:105px;"></div>
						       <div  class="hlineshort_dqs" style="left:6px;top:3px;width:286px;"></div>
						       <div  class="hlineshort_dqs" style="left:6px;top:108px;width:286px;"></div> 
						      <div id="ST3" class='vsgray' style="left:202px;top:31px;" onclick="showRMenu(this)">3</div>
						      <div  class='noteDiv' style="left:222px;top:5px;width:42px;height:10px;" >板点焊</div> 
						       <div id="ST2" class='vsgray' style="left:106px;top:31px;" onclick="showRMenu(this)">2</div>
						       <div  class='noteDiv' style="left:128px;top:5px;width:42px;height:10px;" >板补焊</div> 
						      <div id="ST1" class='vsgray' style="left:10px;top:31px;" onclick="showRMenu(this)">1</div>
						      <div  class='noteDiv' style="left:34px;top:5px;width:42px;height:10px;" >板满焊</div> 
						       <div  class="vlineshort_dqs" style="left:292px;top:3px;height:105px;"></div> 

						    </div>
						    </td>
						    <!-- <td>
						    <div class="totalDiv ">
						       <table>
						         <tr><td><label>今日新上线数:</label></td><td><label id="todayActualOnlineLabel"></label></td></tr>
						         <tr><td><label>今日下线数:</label></td><td><label id="todayActualOfflineLabel"></label></td></tr>
						         <tr><td><label>在线数:</label></td><td><label id="workingCountLabel"></label></td></tr>
						         <tr><td><label>在线托盘数:</label></td><td><label id="platformCountLabel"></label></td></tr>
						         <tr><td><label>上线机器人状态:</label></td><td><label id="robotOnlineStatusLabel"></label></td></tr>
						         <tr><td><label>触臂机器人状态:</label></td><td><label id="robotChubiStatusLabel"></label></td></tr>
						         <tr><td><label>下线机器人状态:</label></td><td><label id="robotOfflineStatusLabel"></label></td></tr>
						         
						       </table>
						    </div>  
						   
						    </td> -->
						    <tr>
						    </table>
						  
						  
						</div>
						
						
						 
						  
		       </div>
		       <!--  add -->
		         <div class="row"   style="position: relative">
						   <%@include file="plinecontrolWork.jsp"%> 
						</div>
						
					    <div class="row"  style="position:relative; align:center;">
						    <div  style="position:relative; align:center;"><%@include file="plinedetail.jsp"%> </div>
						</div>
		        <!-- -add  -->
		  </div>
	</div>
 </div>
 
 
   <div id="infoDiv" class="dropdown" style="width:auto;"> 
		   <div class="border ">
                 <div class="infoRow">
			      <span>工站: </span><span id="stnameTxt"></span>
			    </div>
			    <div class="infoRow">
			      <span>托盘号: </span><span id="platformTxt"></span>
			    </div>
			    <div class="infoRow">
			      <span>产品编号: </span><span id="produtSnTxt"></span>
			    </div>
			    <div class="infoRow">
			      <span>进站时间: </span><span id="enterTimeTxt"></span>
			    </div>
			    <div class="infoRow">
			      <span>操作员工: </span><span id="staffNameTxt"></span>
			    </div>
		   </div> 
           <div class="out"> 
            <div class="in"></div> 
           </div> 
</div> 
   
   



  

<%
    String path = request.getContextPath();
    String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path;
%>



</body>
<script>
var infoDiv;
$(function(){
	  
	 
	  infoDiv=$("#infoDiv");
	  getMonitor();
	  displayToday();
	});
//setInterval("getMonitor()",60000); //60刷新一次
function getMonitor(){
	getWlocationStatus();
	/*wait for get status **/
}

/* onlineCount=${currentData.onlineCount};
offlineCount=${currentData.offlineCount};
robotOnlineStatus=${currentData.robotOnlineStatus};
robotChubiStatus=${currentData.robotChubiStatus};
robotOfflineStatus=${currentData.robotOfflineStatus};
workingCount=${currentData.workingCount};
platformCount=${currentData.platformCount}; */


 onlineCount=0;
offlineCount=0;
robotOnlineStatus=0;
robotChubiStatus=0;
robotOfflineStatus=0;
workingCount=0;
platformCount=0; 
function displayToday(currentData){
	$("#todayActualOnlineLabel").text(onlineCount);
	$("#todayActualOfflineLabel").text(offlineCount);
	$("#robotOnlineStatusLabel").text(getStatusDescription(robotOnlineStatus));
	$("#robotChubiStatusLabel").text(getStatusDescription(robotChubiStatus));
	$("#robotOfflineStatusLabel").text(getStatusDescription(robotOfflineStatus));
	
	$("#workingCountLabel").text(workingCount);
	$("#platformCountLabel").text(platformCount)
	
	
}
function getStatusDescription(status){
	if(status==0){
		return "空闲";
		
	}
	if(status==1){
		return "工作中";
		
	}
	if(status==2){
		return "故障";
		
	}
}

function getWlocationStatus(){
	var  formdata = new FormData();
	//alert(<%=request.getContextPath()%>);
    var actionUrl= "<%=request.getContextPath()%>/process/getVstations.ef";
	
	
	jQuery.ajax( {  
	type:"POST",
	url : actionUrl,  
	data : formdata , /*formdata,*/  
	user : "json",  
	cache : false,  
	processData : false,
	contentType : false,  
	error : function() {  				              
	    //Message.showWarning("网络故障！");
	},  
	success : function(data) {
		
		data=JSON.parse(data);
		list= data.simpleObject;
		
		refreshWlocations(list); 
		refreshStationsTable(list);
		
	}
	});
}

function refreshWlocations(list){
	for(i=0;i<list.length;i++){
		//$("#w"+list[i].id).prop("status",list[i].status);
		
		if(list[i].qcStatus==1 || list[i].qcStatus==2){
			$("#ST"+list[i].id).css("background","#099e67");
			$("#ST"+list[i].id).css("color","#ffffff");
		}
		if(list[i].qcStatus==0 && list[i].fullIndication==true){
			
			$("#ST"+list[i].id).css("background","#099e67");
			$("#ST"+list[i].id).css("color","#ffffff");
		}
		
		if(list[i].qcStatus==4  || list[i].qcStatus==3){
			$("#ST"+list[i].id).css("background","#ff0000");
			$("#ST"+list[i].id).css("color","#ffffff");
		}
		
		
	}
}

</script>
<script>
var operateCellId;
var operateTdid;
var edit_productlineWorkstation_dialog;
function showRMenu(it) {
    wkid = it.id;
    setSelectStation(wkid);

    if (operateCellId != 0) {
        if (operateCellId != movefromCellId && operateCellId != movetoCellId) {
            $("#" + operateCellId).css("border", "");
        }
    }

    operateCellId = wkid;
    operateTdid = wkid;

    var div = $("#" + wkid);
    var x = div.offset().left;
    var y = div.offset().top + div.height();
    x = x + div.width() * 1 / 5;

    // 显示 infoTable (也就是下拉框)
    $("#infoDiv").css({"position": "absolute", "top": y + "px", "left": x + "px", "visibility": "visible", "display": "block"});

    // 设置红色边框
    div.css("border", "3px solid red");

    // 绑定点击事件，点击页面其他地方时关闭下拉框
    $("body").bind("mousedown", onBodyMouseDown);

    // 填充工站信息
    var stName = $("#t" + wkid).text();
    $("#stnameTxt").text(stName);

    var platformCode = $("#platform" + wkid).text();
    $("#platformTxt").text(platformCode);

    var sn = $("#sn" + wkid).text();
    $("#produtSnTxt").text(sn);

    var enter = $("#enter" + wkid).text();
    $("#enterTimeTxt").text(enter);

    var staff = $("#staff" + wkid).text();
    $("#staffNameTxt").text(staff);
}

function onBodyMouseDown(event) {
    if (!$(event.target).closest("#infoDiv").length && !$(event.target).closest(".vsgray").length) {
        // 如果点击的不是下拉框或其触发元素，隐藏下拉框
        $("#infoDiv").hide();
        $("body").unbind("mousedown", onBodyMouseDown); // 移除事件监听
    }
}

function rgb2hex(rgb) {
    // 将rgb颜色转换为hex格式
    if (/^#[0-9A-F]{6}$/i.test(rgb)) return rgb;

    rgb = rgb.match(/^rgb\((\d+),\s*(\d+),\s*(\d+)\)$/);
    function hex(x) {
        return ("0" + parseInt(x).toString(16)).slice(-2);
    }
    return "#" + hex(rgb[1]) + hex(rgb[2]) + hex(rgb[3]);
}
function setSelectStation(selectedId){
	if(focusInput=='')return;
	
	selectedId=selectedId.substr(2);
	$("#"+focusInput).val(selectedId);
}
function showRMenu_old(it){
	
	
	wkid=it.id;
	
	if(operateCellId!=0){
		if(operateCellId!=movefromCellId &&  operateCellId!=movetoCellId){
			$("#"+operateCellId).css("border","");
		}
	}
	operateCellId= wkid;
	operateTdid=wkid;
	
	div=$("#"+wkid);
	x= div.offset().left;
	y=div.offset().top+div.height()*1/3;
	x=x+div.width()*1/5;
	
	$("#rMenu ul").show();
	var org= div.css("background-color");
	org=rgb2hex(org);
	div.css("border","3px solid red");
	
	$("body").bind("mousedown", onBodyMouseDown);
	
	rMenu.css({"position":"absolute","top":y+"px", "left":x+"px", "visibility":"visible"});
	
	
	
	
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
/* function onBodyMouseDown(event){
	if (!(event.target.id == "rMenu" || $(event.target).parents("#rMenu").length>0)) {
		rMenu.css({"visibility" : "hidden"});
	}
	if (!(event.target.id == "#infoDiv" || $(event.target).parents("#infoDiv").length>0)) {
		infoDiv.css({"visibility" : "hidden"});
	}
	if (!(event.target.id == "agvMenu" || $(event.target).parents("#agvMenu").length>0)) {
		$("#agvMenu").css({"visibility" : "hidden"});
	}
	
	if (!(event.target.id == "airMenu" || $(event.target).parents("#airMenu").length>0)) {
		$("#airMenu").css({"visibility" : "hidden"});
	}
} */

function activeWorkstation(active){
	status1=$("#"+operateCellId).prop("status");
	
	if(!(status1==0 ||  status1==-1)){
		
		$("#"+operateCellId).css("border","");
		operateCellId=0;
		Message.showWarning("该库位不允许关闭，已经占用或者预约");
		
		return;
	}
	var  formdata = new FormData();
	formdata.append('wlocation',operateCellId);
	formdata.append('enable',active);
	var actionUrl= "<%=request.getContextPath()%>/wms/ajaxSaveWlocationStatus.ef";
	
	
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
		    		Message.showWarning("已经完成");
		    	    $("#"+operateCellId).css("border","");
		    	    getMonitor();/**refresh wlocations **/
		    	   
		      }  
		    	
		    }  
    }); 
	
}
 
var movefromCellId='0',movetoCellId='0';	

</script>

</html>