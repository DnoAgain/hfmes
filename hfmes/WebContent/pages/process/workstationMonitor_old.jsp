<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="viewport" content="width=device-width,initial-scale=1" />
<title>产线工位实景</title>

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
    <div id="outer">
    <div id="middle">
	<div
		style="border: 0px solid #000000; padding: 20px; height: 840px auto; position: relative; top: -50%;width: 1500px;margin: 0 auto;text-align:left;">
		<a
			href="<%=request.getContextPath()%>/process/workstationProductList.ef"
			style="width: 200px; height: 200px; border: 1px solid green; 
			background: #4682B4; font-family: 黑体; 
			color: #FFFFFF; filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);">
			回到前一页</a>
		<div class="wrap">
			<div class="title"></div>
			<div class="title">W01</div>
			<div class="title"></div>
			<div class="title">W02</div>
			<div class="title"></div>
			<div class="title">W03</div>
			<div class="title"></div>
			<div class="title">W04</div>
			<div class="title"></div>
			<div class="title">W05</div>
			<div class="title"></div>
			<div class="title">W06</div>
			<div class="title"></div>
			<div class="title">W07</div>
			<div class="title"></div>
			<div class="title">W08</div>
			<div class="two"></div>
			<div class="one" id="W1_1">
				W1L
			</div>
			<div class="space"></div>
			<div class="one" id="W2_1">
				W02L
			</div>
			<div class="space"></div>
			<div class="one" id="W3_1">
				W03L
			</div>
			<div class="space"></div>
			<div class="one" id="W4_1">
				W04L
			</div>
			<div class="space"></div>
			<div class="one" id="W5_1">
				W05L
			</div>
			<div class="space"></div>
			<div class="one" id="W6_1">W06L</div>
			<div class="space"></div>
			<div class="one" id="W7_1">W07L</div>
			<div class="space"></div>
			<div class="one" id="W8_1">W08L</div>
			<div class="one"></div>
			<div class="one">
				
			</div>
			<div class="one">interval</div>
			<div class="one">
				W02CB<br>201511060854
			</div>
			<div class="one">
				interval<br>201511060854
			</div>
			<div class="one">
				W03CB<br>201511060854
			</div>
			<div class="one">interval</div>
			<div class="one">W04CB</div>
			<div class="one">interval</div>
			<div class="one">W05CB</div>
			<div class="one">interval</div>
			<div class="one">W06CB</div>
			<div class="one">interval</div>
			<div class="one">W07CB</div>
			<div class="one">interval</div>
			<div class="one">W08CB</div>
			<div class="four"></div>
			<div class="one" id="W1_2">W01R</div>
			<div class="space"></div>
			<div class="one" id="W2_2">W02R</div>
			<div class="space"></div>
			<div class="one" id="W3_2">W03R</div>
			<div class="space"></div>
			<div class="one" id="W4_2">W04R</div>
			<div class="space"></div>
			<div class="one" id="W5_2">W05R</div>
			<div class="space"></div>
			<div class="one" id="W6_2">W06R</div>
			<div class="space"></div>
			<div class="one" id="W7_2">W07R</div>
			<div class="space"></div>
			<div class="one" id="W8_2">W08R</div>
		</div>


		<div
			style="border: 2px dotted #000000; padding-left: -20px; padding-top: -50px; padding-bottom: 20px; margin-top: -10px; margin-right: 550px; height: 250px; width: 990px; background: #F0F8FF; -webkit-box-shadow: 2px 2px 10px #909090;">
			<div
				style="font-size: 15pt; color: #000000; font-family: 黑体; filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
				&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
				&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
				&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
				&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
				&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;机械磨合测验</div>
			<div class="wrap">
				<div class="title2"></div>
				<div class="title2">W09(1)</div>
				<div class="title2"></div>
				<div class="title2">W09(2)</div>
				<div class="title2"></div>
				<div class="title2">W09(3)</div>
				<div class="title2"></div>
				<div class="title2">W09(4)</div>
				<div class="title2"></div>
				<div class="title2">W09(5)</div>
				<div class="title2"></div>
				<div class="title">W10</div>
				<div class="title"></div>
				<div class="title">W11</div>
				<div class="title"></div>
				<div class="title">W12</div>
				<div class="space"></div>
				<div class="one" id="W9_1">
					
				</div>
				<div class="space"></div>
				<div class="one" id="W9_3">
					
				</div>
				<div class="space"></div>
				<div class="one" id="W9_5">W09(3)L</div>
				<div class="space"></div>
				<div class="one" id="W9_7">W09(4)L</div>
				<div class="space"></div>
				<div class="one" id="W9_9">W09(5)L</div>
				<div class="space"></div>
				<div class="one" id="W10_1">W10L</div>
				<div class="space"></div>
				<div class="one" id="W11_1">W11L</div>
				<div class="space"></div>
				<div class="one" id="W12_1">W12L</div>
				<div class="one"></div>
				<div class="one">W09(1)CB</div>
				<div class="one">interval</div>
				<div class="one">W09(2)CB</div>
				<div class="one">interval</div>
				<div class="one">W09(3)CB</div>
				<div class="one">interval</div>
				<div class="one">W09(4)CB</div>
				<div class="one">interval</div>
				<div class="one">W09(5)CB</div>
				<div class="one">interval</div>
				<div class="one">W10CB</div>
				<div class="one">interval</div>
				<div class="one">W11CB</div>
				<div class="one">interval</div>
				<div class="one">W12CB</div>
				<div class="four"></div>
				<div class="one" id="W9_2">W09(1)R</div>
				<div class="space"></div>
				<div class="one" id="W9_4">W09(2)R</div>
				<div class="space"></div>
				<div class="one" id="W9_6">W09(3)R</div>
				<div class="space"></div>
				<div class="one" id="W9_8">W09(4)R</div>
				<div class="space"></div>
				<div class="one" id="W9_10">W09(5)R</div>
				<div class="space"></div>
				<div class="one">W10R</div>
				<div class="space"></div>
				<div class="one">W11R</div>
				<div class="space"></div>
				<div class="one">W12R</div>
			</div>
		</div>

		<div class="wrap">
			<div class="title"></div>
			<div class="title">W13</div>
			<div class="title"></div>
			<div class="title">W14</div>
			<div class="title"></div>
			<div class="title">W15</div>
			<div class="title"></div>
			<div class="title">W16</div>
			<div class="title"></div>
			<div class="title"></div>
			<div class="title"></div>
			<div class="title"></div>
			<div class="title"></div>
			<div class="title"></div>
			<div class="title"></div>
			<div class="title"></div>
			<div class="two"></div>
			<div class="one" id="W13_1">W13L</div>
			<div class="space"></div>
			<div class="one" id="W14_1">W14L</div>
			<div class="space"></div>
			<div class="one" id="W15_1">W15L</div>
			<div class="space"></div>
			<div class="one" id="W16_1">W16L</div>
			<div class="space"></div>
			<div class="one"></div>
			<div class="space"></div>
			<div class="one"></div>
			<div class="space"></div>
			<div class="one"></div>
			<div class="space"></div>
			<div class="one"></div>
			<div class="one"></div>
			<div class="one">W13CB</div>
			<div class="one">interval</div>
			<div class="one">W14CB</div>
			<div class="one">interval</div>
			<div class="one">W15CB</div>
			<div class="one">interval</div>
			<div class="one">W16CB</div>
			<div class="one"></div>
			<div class="one"></div>
			<div class="one"></div>
			<div class="one"></div>
			<div class="one"></div>
			<div class="one"></div>
			<div class="one"></div>
			<div class="one"></div>
			<div class="four"></div>
			<div class="one" id="W13_2">W13R</div>
			<div class="space"></div>
			<div class="one" id="W14_2">W14R</div>
			<div class="space"></div>
			<div class="one" id="W15_2">W15R</div>
			<div class="space"></div>
			<div class="one" id="W16_2">W16R</div>
			<div class="space"></div>
			<div class="one"></div>
			<div class="space"></div>
			<div class="one"></div>
			<div class="space"></div>
			<div class="one"></div>
			<div class="space"></div>
			<div class="one"></div>
		</div>
		<!-- <div class="div_parent">
			<div class="div_child">
				<ul>
					<li>W01-框架上线.</li>
					<li>W02-2次线及辅助开关安装.</li>
					<li>W03-油缓冲及主轴安装及拐臂和连板连接及分闸簧安装.</li>
					<li>W04-驱动轴及合闸线圈储能指示安装.</li>
					<li>W05-合分闸半轴,电机,挚子半轴,二级脱扣装配ZN63A安装.</li>
				</ul>
			</div>
			<div class="div_child">
				<ul>
					<li>W06-合闸簧,储能部件,联锁版安装.</li>
					<li>w07-分闸线圈部件装配,计数器安装.</li>
					<li>W08-绝缘筒,固封极柱安装.</li>
					<li>W09(1)~(5)-机械磨合试验.</li>
					<li>W10-机械特性测试.</li>
				</ul>
			</div>
			<div class="div_child">
				<ul>
					<li>W11-底盘车装配.</li>
					<li>W12-触臂,梅花触头装配,左右封板,中封板,活门压板安装.</li>
					<li>W13-自动耐压.</li>
					<li>W14-终检,动作试验,回路电阻测试,进车和标准据校验,2次线检测,挂合格证</li>
					<li>W15-下线包装.</li>
				</ul>
			</div>
		</div> -->
	</div>
</div>
</div>
	<%-- <div class="two"><img src="<%=request.getContextPath() %>/images/W12L.jpg" /></div>   --%>

</body>
<!--  -->
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/i18n/grid.locale-cn.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.fmatter.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script> 
<script src="<%=request.getContextPath()%>/external/jquery/jquery-1.11.0.js"></script>

<script type="text/javascript">

setInterval("getCode()",5000); //5秒刷新一次

</script>

<script type="text/javascript">
function getCode(){
var  formdata = new FormData();
var actionUrl= "<%=request.getContextPath()%>/process/getWorkstationProduct.ef";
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
        
		
		if(i<=20){
			    var wkCode="#"+list[i].workstationCode;
			    var code=list[i].code;
			    var W1=("#W"+[i]+"_"+"1");
			    var W2=("#W"+[i]+"_"+"2");
			    //Message.showWarning(W1);
			    //Message.showWarning(wkCode);
			    //Message.showWarning(W2);
 			    //Message.showWarning(("#W"+[i]+"_"+"1"));
			    //Message.showWarning(wkCode+"<br>"+W1);
 			 
			    
 			    W1="<br>"+list[i].workstationCode+"<br>"+list[i].code;
				//$("#W"+[i]+"_"+"1").append(W1);
 			     
 			    $(wkCode).html("<br>"+list[i].code);
 			    
 			   //setTimeout(function () { 
 				  //$(wkCode).html("");
			   // }, 3000);
 
		}
		
   }                                           
}
});
}
</script>
</html>