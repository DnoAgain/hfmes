<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="viewport" content="width=device-width,initial-scale=1" />
<%-- <link rel="stylesheet" href="<%=request.getContextPath()%>/external/bootstrap/css/bootstrap.min.css">  --%> 

<title>产线工位实景</title>
<script src="<%=request.getContextPath()%>/external/jquery/jquery-1.11.0.js"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/i18n/grid.locale-cn.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.fmatter.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script> 

<style  type="text/css">

/****荧幕自适应*****/
body,html{height: 100%; }
#outer {height: 100%; overflow: hidden; position: relative;width: 100%; background:white; }
#outer[id] {display: table; position: static;}
#middle {position: absolute; top: 50%;text-align:center;} /* for explorer only*/
#middle[id] {display: table-cell; vertical-align: middle; position: static;}

.wrap {
	margin: 15px 30px 0 100px;
	width: 1390px;
	height: 200px;
}

.tableDiv {
	
	float: left;
	width: 150px;
	height: 25px;
	border: 2px solid #F0F8FF;
	font-size: 13pt;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #4682B4;
	color: #FFFFFF;
	font-family: 黑体;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
	
}


.planDiv {
	
	float: left;
	width: 250px;
	height: 25px;
	border: 2px solid #F0F8FF;
	font-size: 13pt;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #4682B4;
	color: #FFFFFF;
	font-family: 黑体;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
	
}

.postitle {
	float: left;
	width: 55px;
	height: 25px;
	border: 2px solid #FFFFFF;
	font-size: 13pt;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #FFFFFF;
	font-family: 黑体;
	font-weight: bold;
	color: #000000;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

.posone {
	float: left;
	width: 55px;
	height: 100px;
	border: 2px solid #F0F8FF;
	font-size: 10pt;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #4682B4;
	color: #FFFFFF;
	font-family: 黑体;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

.posmid {
	float: left;
	width: 55px;
	height: 30px;
	border: 2px solid #F0F8FF;
	font-size: 10pt;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #c0c0c0;
	color: #FFFFFF;
	font-family: 黑体;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

.title {
	float: left;
	width: 80.5px;
	height: 25px;
	border: 2px solid #FFFFFF;
	font-size: 13pt;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #FFFFFF;
	font-family: 黑体;
	font-weight: bold;
	color: #000000;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

.one {
	float: left;
	width: 80.5px;
	height: 50px;
	border: 2px solid #F0F8FF;
	font-size: 10pt;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #4682B4;
	color: #FFFFFF;
	font-family: 黑体;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

.two {
	float: left;
	width: 82px;
	height: 20px;
	border: 2px solid #F0F8FF;
	font-size: 20pt;
	border-right: 1 none;
	border-left: 0 none;
	border-top: 0 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 0;
	background: #FFFFFF;
	color: #FFFFFF;
}

.three {
	float: left;
	width: 80px;
	height: 50px;
	border: 2px solid #F0F8FF;
	border-right: 1 none;
	border-left: 1 none;
	border-top: 0 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 0;
}

.four {
	float: left;
	width: 82px;
	height: 50px;
	border: 2px solid #F0F8FF;
	border-right: 1 none;
	border-left: 0 none;
	border-top: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 0 none;
}





.space {
	float: left;
	width: 80.5px;
	height: 50px;
	border: 2px solid #F0F8FF;
	border-right: 1 none;
	border-left: 1 none;
	border-top: 0 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 0 none;
}

.title2 {
	float: left;
	width: 80.5px;
	height: 10px;
	border: 2px solid #F0F8FF;
	font-size: 13pt;
	border-right: 1 none;
	border-left: 1 none;
	border-top: 0 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	border-bottom: 0 none;
	font-family: 黑体;
	font-weight: bold;
	color: #000000;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}


</style>

<style>
.div_parent {
	width: 1550px;
	border: 0px solid purple;
	overflow-y: hidden;
	overflow-x: auto;
	white-space: nowrap;
}

.div_child {
	width: 450px;
	height: 100px;
	border: 0px solid green;
	display: inline-block;
	margin: 1ex;
	color: #000000;
	font-family: 黑体;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}
</style>

</head>
<body>
    <div>
        <a   id="todayId" 
			href="<%=request.getContextPath()%>/process/workstationProductList.ef"
			style="width: 200px; height: 200px; border: 1px solid green; 
			background: #4682B4; font-family: 黑体; 
			color: #FFFFFF; filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);">
			回到前一页</a>
    </div>
   
	<div  >
	     <table style="border: 0px solid #000000; padding: 20px; height: auto; position: relative; left:5%;width: 100%;margin: 0 auto;text-align:center; align:center">
	        <tr>
	            <td class="tableDiv">正在加工台数</td>
	            <td class="tableDiv">今日已经完成台数</td>
	            <!-- <td class="planDiv">正在加工计划单</td> -->
	        </tr>
	        <tr>
	            <td  id="workingQtyText" class="tableDiv"></td>
	            <td id="completedQtyText"  class="tableDiv"></td>
	            <!-- <td id="contactText" class="planDiv"></td> -->
	       
	        </tr>
	     </table>
	     
	     
	</div>	
    <div style="border: 0px solid #000000; padding: 20px; height: 840px auto; position: relative; top: 5%;width: 100%;margin: 0 auto;text-align:center; align:center">
	       <table class='table' align="center">
	          <tr> 
	             <td  class="postitle "> W1_2
	             </td>
	             <td class="postitle">W2_2
	             </td>
	             <td  class="postitle">
	               W3_2
	             </td>
	             <td class="postitle">
	              W4_2
	             </td>
	             <td class="postitle">
	              W5_2
	             </td>
	             <td class="postitle">
	              W6_2
	             </td>
	             <td class="postitle">
	              W7_2
	             </td>
	             <td  class="postitle">
	               W8_2
	             </td>
	             <td  class="postitle">
	               W9_2
	             </td>
	             
	             <td  class="postitle">
	               W9_4
	             </td>
	             
	             <td  class="postitle">
	               W9_6
	             </td>
	            
	             <td  class="postitle">
	               W9_8
	             </td>
	             
	             <td  class="postitle">
	               W9_10
	             </td>
	             <td class="postitle">
	               W10_2
	             </td>
	             <td class="postitle">
	               W10_4
	             </td>
	             <td  class="postitle">
	                W11_2
	             </td>
	             <td class="postitle">
	               W12_2
	             </td>
	             <td class="postitle">
	               W13_2
	             </td>
	             <td class="postitle">
	              W14_2
	             </td>
	             <td class="postitle">
	               W15_2
	             </td>
	          </tr>
	          
	          <tr> 
	             <td  class="posone" > 
	               <div id='W1_2'></div>
	             </td>
	             <td class="posone" >
	               <div id='W2_2'></div>
	             </td>
	             <td  class="posone" >
	             <div  id='W3_2'></div>  
	             </td>
	             <td class="posone" >
	               <div id='W4_2'></div>
	             </td>
	             <td class="posone" >
	               <div id='W5_2'></div>
	             </td>
	             <td class="posone" >
	              <div id='W6_2'> </div>
	             </td>
	             <td class="posone" >
	              <div   id='W7_2'> </div>
	             </td>
	             <td  class="posone" >
	               <div id='W8_2'></div>
	             </td>
	             <td  class="posone" >
	                <div  id='W9_2'></div>
	             </td>
	             
	             <td  class="posone" >
	               <div  id='W9_4'></div>
	             </td>             
	             <td  class="posone" >
	               <div  id='W9_6'></div>
	             </td>
	            
	             <td  class="posone" >
	               <div id='W9_8'></div>
	             </td>
	             
	             <td  class="posone" >
	               <div id='W9_10'></div>
	             </td>
	             <td class="posone" >
	              <div  id='W10_2' ></div> 
	             </td>
	             <td class="posone" >
	              <div  id='W10_4' ></div> 
	             </td>
	             <td  class="posone" >
	                <div id='W11_2'></div>
	             </td>
	             <td class="posone" >
	               <div id='W12_2'></div>
	             </td>
	             <td class="posone" >
	              <div id='W13_2NOTUSED'> </div>
	             </td>
	             <td class="posone" >
	              <div  id='W14_2'></div>
	             </td>
	             <td class="posone" >
	              <div  id='W15_2NOTUSED'> </div>
	             </td>
	          </tr>
	          <tr>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             <td class="posmid"></td>
	             
	          </tr>
	          
	           <tr> 
	             <td  class="posone" > 
	               <div  id='W1_1'></div>
	             </td>
	             <td class="posone" >
	               <div id='W2_1'></div>
	             </td>
	             <td  class="posone" >
	              <div id='W3_1'> </div>
	             </td>
	             <td class="posone" >
	              <div id='W4_1'></div>
	             </td>
	             <td class="posone" >
	               <div id='W5_1'></div>
	             </td>
	             <td class="posone" >
	              <div id='W6_1'></div>
	             </td>
	             <td class="posone" >
	              <div id='W7_1'></div>
	             </td>
	             <td  class="posone" >
	               <div id='W8_1'></div>
	             </td>
	             <td  class="posone" >
	               <div  id='W9_1'></div>
	             </td>
	             
	             <td  class="posone" >
	               <div id='W9_3'></div>
	             </td>
	             
	             <td  class="posone" >
	              <div id="W9_5"></div>
	             </td>
	            
	             <td  class="posone" >
	               <div  id='W9_7'></div>
	             </td>
	             
	             <td  class="posone" >
	               <div  id='W9_9'></div>
	             </td>
	             <td class="posone" >
	               <div id='W10_1'></div>
	             </td>
	             <td class="posone" >
	               <div id='W10_3'></div>
	             </td>
	             <td  class="posone" >
	               <div id='W11_1'></div>
	             </td>
	             <td class="posone" >
	               <div id='W12_1'></div>
	             </td>
	             <td class="posone" >
	              <div  id='W13_1'></div>
	             </td>
	             <td class="posone" >
	              <div  id='W14_1'></div>
	             </td>
	             <td class="posone" >
	               <div  id='W15_1'></div>
	             </td>
	          </tr>
	          <tr> 
	             <td  class="postitle "> W1_1
	             </td>
	             <td class="postitle">W2_1
	             </td>
	             <td  class="postitle">
	               W3_1
	             </td>
	             <td class="postitle">
	              W4_1
	             </td>
	             <td class="postitle">
	              W5_1
	             </td>
	             <td class="postitle">
	              W6_1
	             </td>
	             <td class="postitle">
	              W7_1
	             </td>
	             <td  class="postitle">
	               W8_1
	             </td>
	             <td  class="postitle">
	               W9_1
	             </td>
	             
	             <td  class="postitle">
	               W9_3
	             </td>
	             
	             <td  class="postitle">
	               W9_5 
	             </td>
	            
	             <td  class="postitle">
	               W9_7
	             </td>
	             
	             <td  class="postitle">
	               W9_9
	             </td>
	             <td class="postitle">
	               W10_1
	             </td>
	              <td class="postitle">
	               W10_3
	             </td>
	             <td  class="postitle">
	                W11_1
	             </td>
	             <td class="postitle">
	               W12_1
	             </td>
	             <td class="postitle">
	               W13_1
	             </td>
	             <td class="postitle">
	              W14_1
	             </td>
	             <td class="postitle">
	               W15_1
	             </td>
	          </tr>
	       </table>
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
	getMonitor();
});
setInterval("getMonitor()",60000); //60秒刷新一次
function getMonitor(){
	getWorkstaitonProduct();
	getPlanMonitor();
}
</script>

<script type="text/javascript">
function getPlanMonitor(){
	
	
			var  formdata = new FormData();
			
			var actionUrl= "<%=request.getContextPath()%>/product/getPlanMonitor.ef";
			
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
				  
				$("#todayId").text(data.currentDateTime );
			}
      });
}
</script>
<script type="text/javascript">
function getWorkstaitonProduct(){
	
	//setCurrentTime(); /***设置时间***/
var  formdata = new FormData();

var actionUrl= "<%=request.getContextPath()%>/process/getWorkstationMonitor.ef";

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
	var W2;
	var wkCode;
	
	for(i=0;i<list.length;i++){
		
		
			    var wkCode="#"+list[i].workstationCode;
			    var code=list[i].code;
 			    $(wkCode).html("<br>"+list[i].code);
		
		
   }                                           
}
});
}
</script>
</html>