<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<HTML>
 <HEAD>
   <%@include file="/common/bootstrapinit.jsp"%> 
   <link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
  <link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
  <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script>  

<!-- jqgrid -->

<link rel="stylesheet" type="text/css" media="screen" href="<%=request.getContextPath()%>/plugins/jqgrid/css/ui.jqgrid.css" />
 

<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/i18n/grid.locale-cn.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.fmatter.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.jqGrid.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/plugins/jqgrid/js/jquery.jqGrid.js" type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script> 

 <!-- -ACE的css文件要在所有标准插件的后面，因为要覆盖，继承前面的属性 -->
 

 <%@include file="/common/common_import.jsp"%> 
 
 <link rel="stylesheet" href="<%=request.getContextPath()%>/plugins/ztree/css/zTreeStyle/zTreeStyle.css" type="text/css">
  <TITLE> ZTREE DEMO </TITLE>
  <meta http-equiv="content-type" content="text/html; charset=UTF-8">
  
  <style>
	body {
	background-color: white;
	margin:0; padding:0;
	text-align: center;
	}
	div, p, table, th, td {
		list-style:none;
		margin:0; padding:0;
		color:#333; font-size:12px;
		font-family:dotum, Verdana, Arial, Helvetica, AppleGothic, sans-serif;
	}
	#testIframe {margin-left: 10px;}
  </style>

<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/ztree/js/jquery.ztree.core-3.5.js"></script>
  <SCRIPT type="text/javascript" >
  <!--
	var zTree;
	var demoIframe;

	var setting = {
		view: {
			dblClickExpand: false,
			showLine: true,
			selectedMulti: false
		},
		data: {
			simpleData: {
				enable:true,
				idKey: "id",
				pIdKey: "pId",
				rootPId: ""
			}
		},
		callback: {
			beforeClick: function(treeId, treeNode) {
				var zTree = $.fn.zTree.getZTreeObj("tree");
				if (treeNode.isParent) {
					zTree.expandNode(treeNode);
					return false;
				} else {
					demoIframe.attr("src",treeNode.file + ".html");
					return true;
				}
			},
		   onClick: zTreeOnClick
		}
	};
	
	function zTreeOnClick(event, treeId, treeNode) {
	    Message.showWarning(treeNode.tId + ", " + treeNode.name + "," + treeId);
	    switch(treeNode.tId+""){
	    case "tree_172":
	    	Message.showWarning("hello");
	    	document.getElementById("testIframe").src="<%=request.getContextPath()%>/pages/devices/device_edit.jsp";
	    	break;
	    }
	};

	var zNodes =[
	     		{id:1, pId:0, name:"[紫金铜业] 铜冶炼车间", open:false},
	     		{id:101, pId:1, name:"精矿库", open:false},
	     		{id:10101, pId:101, name:"胶带运输机", open:false},
	     		{id:1010101, pId:10101, name:"1#"},
	     		{id:1010102, pId:10101, name:"2#"},
	     		{id:1010103, pId:10101, name:"3#"},
	     		{id:1010104, pId:10101, name:"4#"},
	     		{id:1010105, pId:10101, name:"5#"},
	     		{id:1010106, pId:10101, name:"6#"},
	     		{id:1010107, pId:10101, name:"7#"},
	     		{id:1010108, pId:10101, name:"8#"},
	     		{id:10102, pId:101, name:"抓斗桥式起重机"},
	     		{id:102, pId:1, name:"蒸汽干燥机"},
	     		{id:103, pId:1, name:"闪速炉",  open:false},
	     		{id:10300, pId:103, name:"精矿炉喷嘴"},
	     		{id:10301, pId:103, name:"反应塔",open:false},
	     		{id:1030101, pId:10301, name:"鼓风机"},
	     		{id:10302, pId:103, name:"沉降池",open:false},
	     		{id:1030201, pId:10302, name:"送风机",open:false},
	     		{id:10303, pId:103, name:"上升烟道"},
	     		
	     		{id:104, pId:1, name:"PS 转炉", open:false},
	     		{id:10401, pId:104, name:"送风机"},
	     		{id:10402, pId:104, name:"包子吊车"},
	     		
	     		{id:108, pId:1, name:"渣缓冷场", open:false},
	     		{id:10801, pId:108, name:"包车"},
	     		
	     		{id:105, pId:1, name:"阳极精炼", open:false},
	     		{id:10501, pId:105, name:"阳极炉",open:false},
	     		{id:1050101, pId:10501, name:"燃烧风机"},
	     		{id:10502, pId:105, name:"双圆盘浇铸机"},
	     		{id:107, pId:1, name:"电解精炼", open:false},
	     		{id:10701, pId:107, name:"电解槽"},
	     		{id:10702, pId:107, name:"专用吊车"},
	     		{id:10703, pId:107, name:"阳极整形加工机组"},
	     		{id:10705, pId:107, name:"阴极剥片机组"},
	     		{id:10706, pId:107, name:"残极洗涤机组"},
	     		{id:10707, pId:107, name:"直流电源"},
	     		{id:10708, pId:107, name:"电解液循环槽"},
	     		{id:10709, pId:107, name:"上清液贮	槽"},
	     		{id:10710, pId:107, name:"阳极泥贮槽"},
	     		{id:10711, pId:107, name:"电解液高位槽"},
	     		{id:10712, pId:107, name:"电解液循环泵"},
	     		{id:10713, pId:107, name:"电解液压滤泵"},
	     		{id:10714, pId:107, name:"板式交换机"},
	     		{id:10715, pId:107, name:"净化过滤机"},
	     		{id:10716, pId:107, name:"阳极泥压滤机"},
	     		
	     		{id:108, pId:1, name:"净液工段", open:false},
	     		{id:10801, pId:108, name:"硫酸铜蒸发器组"},
	     		{id:10802, pId:108, name:"硫酸铜水结晶槽"},
	     		{id:10803, pId:108, name:"硫酸铜带式真空过滤机"},
	     		{id:10804, pId:108, name:"硫酸铜重溶槽"},
	     		{id:10805, pId:108, name:"脱铜电解槽"},
	     		{id:10805, pId:108, name:"脱铜电解整流器"},
	     		

	     		{id:2, pId:0, name:"[紫金铜业] 硫酸工艺", open:false},
	     		{id:201, pId:2, name:"主要塔器", open:false},
	     		{id:20101, pId:201, name:"一级动力波洗涤器"},
	     		{id:20102, pId:201, name:"气体冷却塔"},
	     		{id:20103, pId:201, name:"二级动力波洗涤器"},
	     		{id:20104, pId:201, name:"干燥塔"},
	     		{id:20105, pId:201, name:"第一吸收塔"},
	     		{id:20106, pId:201, name:"第二吸收塔"},
	     		
	     		{id:204, pId:2, name:"槽类",open:false},
	     		{id:20401, pId:204, name:"斜板沉降槽"},
	     		{id:20402, pId:204, name:"上清液出贮槽"},
	     		{id:20403, pId:204, name:"事故高位槽"},
	     		{id:20404, pId:204, name:"原液贮槽"},
	     		{id:20404, pId:204, name:"干燥塔循环泵槽"},
	     		{id:20405, pId:204, name:"一吸塔循环泵槽"},
	     		{id:20406, pId:204, name:"成品酸中间槽"},
	     		
	     		
	     		{id:208, pId:2, name:"泵类",open:false},
	     		{id:20801, pId:208, name:"一级动力波循环泵", open:false},
	     		{id:2080101, pId:20801, name:"卧式离心泵1"},
	     		{id:2080102, pId:20801, name:"卧式离心泵2"},
	     		
	     		
	     		{id:20802, pId:208, name:"气体冷却塔循环泵", open:false},
	     		{id:2080201, pId:20802, name:"卧式离心泵1"},
	     		{id:2080202, pId:20802, name:"卧式离心泵2"},
	     		
	     		{id:20803, pId:208, name:"二级动力波循环泵", open:false},
	     		{id:2080301, pId:20803, name:"卧式离心泵1"},
	     		{id:2080302, pId:20803, name:"卧式离心泵2"},
	     		{id:2080303, pId:20803, name:"卧式离心泵3"},
	     		
	     		{id:20804, pId:208, name:"上清液输送泵",  open:false},
	     		{id:2080401, pId:20804, name:"卧式离心泵1"},
	     		{id:2080402, pId:20804, name:"卧式离心泵2"},
	     		{id:2080403, pId:20804, name:"卧式离心泵3"},
	     		
	     		
	     		{id:20805, pId:208, name:"干燥塔循环泵", open:false},
	     		{id:2080501, pId:20805, name:"立式液下泵01"},
	     		{id:2080502, pId:20805, name:"立式液下泵02"},
	     		
	     		{id:20806, pId:208, name:"一吸塔循环泵", open:false},
	     		{id:2080601, pId:20806, name:"立式液下泵01"},
	     		{id:2080602, pId:20806, name:"立式液下泵02"},
	     		
	     		{id:20807, pId:208, name:"二吸塔循环泵", open:false},
	     		{id:2080701, pId:20807, name:"立式液下泵21"},
	     		{id:2080702, pId:20807, name:"立式液下泵22"},
	     		
	     		{id:20808, pId:208, name:"成品酸输送泵", open:false},
	     		{id:2080801, pId:20808, name:"立式液下泵23"},
	     		{id:2080802, pId:20808, name:"立式液下泵24"},
	     		
	     		{id:20809, pId:208, name:"干吸地下槽泵", open:false},
	     		{id:2080901, pId:20809, name:"立式液下泵25"},
	     		{id:2080902, pId:20809, name:"立式液下泵26"},
	     		
	     		{id:20810, pId:208, name:"酸库地下槽泵", open:false},
	     		{id:2081001, pId:20810, name:"立式液下泵27"},
	     		{id:2081002, pId:20810, name:"立式液下泵28"},
	     		
	     		
	     		{id:20811, pId:208, name:"铅压滤机给液泵", open:false},
	     		{id:2081101, pId:20811, name:"卧式离心泵1"},
	     		{id:2081102, pId:20811, name:"卧式离心泵2"},
	     		
	     		{id:20812, pId:208, name:"硫化压滤机给液泵", open:false},
	     		{id:2081201, pId:20812, name:"卧式离心泵1"},
	     		{id:2081202, pId:20812, name:"卧式离心泵2"},
	     		
	     		{id:209, pId:2, name:"主要酸冷却器",open:false},
	     		{id:20901, pId:209, name:"稀酸冷却器"},
	     		
	     		{id:20902, pId:209, name:"干燥酸冷却器"},
	     		
	     		{id:20903, pId:209, name:"一吸酸冷却器"},
	     		
	     		{id:20904, pId:209, name:"二吸酸冷却器"},
	     		
	     		{id:20905, pId:209, name:"成品酸冷却器" },
	     		
	     		{id:210, pId:2, name:"主要热交换器"},
	     		
	     		{id:21001, pId:210, name:"第I热交换器" },
	     		
	     		{id:21002, pId:210, name:"第II热交换器"},
	     		
	     		{id:21003, pId:210, name:"第III热交换器"},
	     		
	     		{id:21004, pId:210, name:"第IV热交换器"},
	     		
	     		{id:3, pId:0, name:"[紫金铜业] 收尘系统", open:false},
	     		{id:301, pId:3, name:"蒸汽干燥收尘", open:false},
	     		{id:30101, pId:301, name:"布袋收尘器"},
	     		{id:30102, pId:301, name:"排风机"},
	     		{id:302, pId:3, name:"干矿收尘", open:false},
	     		{id:30201, pId:302, name:"气力提升槽"},
	     		{id:30202, pId:302, name:"鼓风机"},
	     		{id:30203, pId:302, name:"扩散分离室"},
	     		{id:30204, pId:302, name:"旋风收尘器"},
	     		{id:30205, pId:302, name:"布袋收尘器"},
	     		
	     		{id:303, pId:3, name:"闪速炉收尘", open:false},
	     		{id:30301, pId:303, name:"电收尘"},
	     		{id:30302, pId:303, name:"排风机"},
	     		{id:30303, pId:303, name:"开炉风机"},
	     		{id:30304, pId:303, name:"电动单梁起重机"},
	     		
	     		
	     		{id:304, pId:3, name:"转炉收尘", open:false},
	     		{id:30401, pId:304, name:"电收尘"},
	     		{id:30402, pId:304, name:"排风机"},
	     		{id:30403, pId:304, name:"电动单梁起重机"},
	     		
	     		{id:305, pId:3, name:"烟尘处理", open:false},
	     		{id:30501, pId:305, name:"烟尘破碎", open:false},
	     		{id:3050101, pId:30501, name:"电动葫芦"},
	     		{id:3050102, pId:30501, name:"对辊破碎机"},
	     		{id:3050103, pId:30501, name:"双层振动筛"},
	     		{id:3050104, pId:30501, name:"球磨机"},
	     		{id:30502, pId:305, name:"烟尘输送", open:false},
	     		{id:3050201, pId:30502, name:"烟尘中间仓"},
	     		{id:3050202, pId:30502, name:"输送泵"},
	     		{id:3050203, pId:30502, name:"A烟尘目标仓"},
	     		{id:3050204, pId:30502, name:"袋收尘"},
	     		{id:3050205, pId:30502, name:"排风机"},
	     		{id:3050206, pId:30502, name:"ABC烟尘仓"},
	     		
	     		{id:305, pId:3, name:"白烟尘包装系统", open:false},
	     		{id:30501, pId:305, name:"白烟尘仓"},
	     		{id:30502, pId:305, name:"螺旋输送机"},
	     		{id:30503, pId:305, name:"半自动称量包装机"},
	     		
	     		{id:306, pId:3, name:"阳极炉收尘", open:false},
	     		{id:30601, pId:306, name:"空气冷却器"},
	     		{id:30602, pId:306, name:"袋收尘器"},
	     		{id:30603, pId:306, name:"主排风机"},
	     		{id:30604, pId:306, name:"旁通风机"},

	     		{id:4, pId:0, name:"[伊利乳业]灭菌", open:false},
	     		{id:401, pId:4, name:"常温灭菌", open:false},
	     		{id:40101, pId:401, name:"板式热交换器", open:false},
	     		{id:40102, pId:401, name:"管式热交换器", open:false},
	     		
	     		{id:402, pId:4, name:"UHT", open:false},
	     		{id:40201, pId:402, name:"套管式热交换器", open:false},
	     		{id:40202, pId:402, name:"流体运输", open:false},
	     		{id:4020201, pId:40202, name:"离心泵", open:false},
	     		{id:4020202, pId:40202, name:"螺杆泵", open:false},
	     		{id:4020203, pId:40202, name:"齿轮泵", open:false},

	     		{id:5, pId:0, name:"[伊利乳业]牛奶灌装车间", open:false},
	     		{id:501, pId:5, name:"灌装机", open:false},
	     		{id:50101, pId:501, name:"灌装机1#",file:"chsr/hello"},
	     		{id:50102, pId:501, name:"灌装机2#",file:"devices/device_edit"},
	     		{id:50103, pId:501, name:"灌装机3#",url:"<%=request.getContextPath()%>/pages/devices/device_edit.jsp", target:"_self"},
	     	];
	

	$(document).ready(function(){
		var t = $("#tree");
		t = $.fn.zTree.init(t, setting, zNodes);
		demoIframe = $("#testIframe");
		demoIframe.bind("load", loadReady);
		var zTree = $.fn.zTree.getZTreeObj("tree");
		zTree.selectNode(zTree.getNodeByParam("id", 101));

	});

	function loadReady() {
		var bodyH = demoIframe.contents().find("body").get(0).scrollHeight,
		htmlH = demoIframe.contents().find("html").get(0).scrollHeight,
		maxH = Math.max(bodyH, htmlH), minH = Math.min(bodyH, htmlH),
		h = demoIframe.height() >= maxH ? minH:maxH ;
		if (h < 530) h = 530;
		demoIframe.height(h);
	}
	


  //-->
  </SCRIPT>
  
   <script   type="text/javascript">
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
	 $('#device_menu_group').addClass('open');
	 $('#device_menu_group').addClass('active');
 	 $('#device_tree_menu_item').addClass('active');
 }); 
 </script>
 </HEAD>

<BODY>
<%@include file="/common/topbar.jsp"%>  


	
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
		  <div class="container-fluid nopadding"  id="mainContentDiv">
		        <!-- 步骤 -->
		         
		       <!-- 主画面 --> 
		         <div class="row">
		             <div class="page-header">
							<h1>
								设备管理
								<small>
									<i class="icon-double-angle-right"></i>
									设备树
								</small>
							</h1>
						</div>
						
						

						<div  style="float:left"><!-- 开始 -->
					       <TABLE border=0 height=600px align=left>
	                         <TR>
		                       <TD width=260px align=left valign=top style="BORDER-RIGHT: #999999 1px dashed">
			                     <ul id="tree" class="ztree" style="width:260px; overflow:auto;"></ul>
		                      </TD>
		                     <TD width=770px align=left valign=top>
		                   
		                    <IFRAME  ID="testIframe" Name="testIframe"  FRAMEBORDER=0 SCROLLING=AUTO width=100%  height=600px">
                             </IFRAME>
		                     </TD>
	                         </TR>
                          </TABLE>		      
					   </div>												
		 
		       </div>
		  </div>
	</div>
 </div>
 
 
 
 
 


</BODY>
</HTML>
