<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<html>
	<head>
		<meta charset="utf-8">
		<title>中压断路器产线总览</title>
		<link href="<%=request.getContextPath()%>/pages/atv/css/bootstrap.css" rel="stylesheet">
		<link href="<%=request.getContextPath()%>/pages/atv/css/content1.0.css" rel="stylesheet" />
		<script type="text/javascript" src="<%=request.getContextPath()%>/pages/atv/js/jquery-3.3.1.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/pages/atv/js/echarts.min.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/pages/atv/js/test2.js"></script>
		
		<title></title>

		<script>
			
		         var topFullScreen=true;
		       
		         
		         function validateFullScreen(){
			       	  if(topFullScreen){
			       		  exitFullscreen();
			       		  $("#topFullScreenTxt").text("全屏显示");
			       		  topFullScreen=false;
			       	  }else{
			       		  
			       		  setTOPFullScreen();
			       		  $("#topFullScreenTxt").text("退出全屏");
			       		  topFullScreen=true;
			       	  }
		         }
				  function setTOPFullScreen(){
					  
					  var docElm = document.documentElement;
					//W3C  
					if (docElm.requestFullscreen) {  
					    docElm.requestFullscreen();  
					}
					//FireFox  
					else if (docElm.mozRequestFullScreen) {  
					    docElm.mozRequestFullScreen();  
					}
					//Chrome等  
					else if (docElm.webkitRequestFullScreen) {  
					    docElm.webkitRequestFullScreen();  
					}
					//IE11
					else if (elem.msRequestFullscreen) {
					  elem.msRequestFullscreen();
					}
				  }
				  function exitFullscreen(){
					 
					  if (document.exitFullscreen) {  
						    document.exitFullscreen();  
						}  
						else if (document.mozCancelFullScreen) {  
						    document.mozCancelFullScreen();  
						}  
						else if (document.webkitCancelFullScreen) {  
						    document.webkitCancelFullScreen();  
						}
						else if (document.msExitFullscreen) {
						      document.msExitFullscreen();
						}
				  }
				</script>
				
	</head>
	<body   style="height: 720px; width: 1280px;">
			<!-- banner start -->
			<div class="banner-caption clearfix">
				<div id="title" style="height: 93.7px;">
					<div class="caption-title clearfix" style="margin-right: auto;height: 70px;position: relative;left: -40px;">
						<i class="title-left" style="position: relative;"><img src="<%=request.getContextPath()%>/pages/atv/img/title-left.png"></i>
						<p class="title-left-title-font">真空断路器智能生产线数据看板</p>
						<i class="title-left" style="position: relative;left: 750px;top: -65px;"><img src="<%=request.getContextPath()%>/pages/atv/img/title-right.png"></i>
					</div>
					<div class="title-date" style="height: 40px;margin-top: -20px;width: 1270px;">
						 <p id="todayTime" style="height: 40px;text-align: center;width: 100%; line-height: 20px;"></p>
						 
					</div>
					
				</div>
				<div id="main" style="
				height: 580px;
				position: relative;
				top: -20px;
				
				">
					<div class="col-md-12">
						<div class="row">
							<div id="title01" class="col-xs-12 col-sm-12 col-md-3">
								<div class="data-box1 clearfix" id="box01" style="height: 350px;">
									<i class="topL"></i>
									<i class="topR"></i>
									<i class="bottomL"></i>
									<i class="bottomR"></i>
									<div class="data-title">
										<b class="data-title-left">[</b>
										<span>当月产量信息</span>
										<b class="data-title-right">]</b>
									</div>
									<div style="height: 200px;width: 140px;float:left;text-align:center;white-space: nowrap;position: relative;top: 20px;right: 10px;">
										<span style=""><font size="5px" color="#00ffff">当月出产量</font></span><br />
										<span><font size="5px" color="#55ff7f"><label id="productCompleteMonthLabel"></label></font></span>
									</div>
									<div style="height: 200px;width: 140px;float:right;text-align:center;white-space: nowrap;position: relative;top:20px">
										<span style=""><font size="5px" color="#00ffff">待完成</font></span><br />
										<span><font size="5px" color="#ffaa00"><label id="productTocompleteMonthLabel"></label></font></span>
									</div>
									<div id="PolarGauge" class="PolarGauge"></div>
								</div>
								<div class="data-box1" id="box8-box" style="margin-top: 15px; height: 195px;">
									<i class="topL"></i>
									<i class="topR"></i>
									<i class="bottomL"></i>
									<i class="bottomR"></i>
									<div class="data-title">
										<b class="data-title-left">[</b>
										<span>当月质量指标</span>
										<b class="data-title-right">]</b>
									</div>
									<!-- <div id="qc_1" class="qc" style="height: 100px;width: 6.25rem;background-color:red ;display: none;" ></div>
									<div id="qc_2" class="qc" style="height: 150px;background-color: #105EDA;"></div>
									<div id="qc_3" class="qc" style="height: 100px;width: 6.25rem;background-color:yellow ;display: none;"></div> -->
									 <!-- <div id="box8" class="box-echart"  style=" -webkit-tap-highlight-color: transparent; user-select: none; position: relative;">
										<div class="total-mn" id="total-mn1" style="height: 10.96px;">
											<span>总合格率：</span>
											<span class="live-box-font1"><span style="font-size: 30px;">&nbsp;&nbsp;98.8</span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; %</span>
											<br />
											<span>当月合格率：</span>
											<span class="live-box-font1"><span style="font-size: 30px;">98.8</span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; %</span>
											<br />
											<span>当日合格率：</span>
											<span class="live-box-font1" ><span style="font-size: 30px;">100</span> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;%</span>
											<br />
										<br />
										</div>
									</div> 	 -->
									<div id="qc_1" style="height: 120px;"></div>
									<div style="height: 50px;width: 140px;float:left;text-align:center;white-space: nowrap;position: relative;right: 5px;bottom: 10px;">
										<span style=""><font size="4px" color="#00aaff"><label id="qcPassedLabel"></label></font></span><br />
										<span><font size="3px" color="#105EDA">一次合格数量</font></span>
									</div>
									<div style="height: 50px;width: 140px;float:right;text-align:center;white-space: nowrap;position: relative;right: 3px;bottom: 10px;">
										<span style=""><font size="4px" color="#ff5500"><label id="qcFailedLabel"></label></font></span><br />
										<span><font size="3px" color="#105EDA">一次不合格数量</font></span>
									</div>
								</div>
							</div>
							<div id="title02" class="col-xs-12 col-sm-12 col-md-6 panel-top panel-bottom" style="width: 630px;"> 
								<div class="data-box1 box1-back" id="box02" style="margin-top: 15px;height: 285px;width: 600px;">
									<i class="topL"></i>
									<i class="topR"></i>
									<i class="bottomL"></i>
									<i class="bottomR"></i>
									<div class="data-title">
										<b class="data-title-left">[</b>
										<span>生产数据统计</span>
										<b class="data-title-right">]</b>
									</div>
									<!-- <p class="title-left-title-font" style="font-size: 25px;" id="h1">屏幕分辨率的高：window.screen.height</p>
									<p class="title-left-title-font" style="font-size: 25px;" id="w1">屏幕分辨率的宽：window.screen.width</p>
									<p class="title-left-title-font" style="font-size: 25px;" id="h2">网页可见区域高：document.body.clientHeight</p>
									<p class="title-left-title-font" style="font-size: 25px;" id="w2">网页可见区域宽：document.body.clientWidth</p>
									<p class="title-left-title-font" style="font-size: 25px;" id="h3" >网页可见区域高：document.body.offsetHeight (包括边线的高)</p>
									<p class="title-left-title-font" style="font-size: 25px;" id="w3">网页可见区域宽：document.body.offsetWidth (包括边线的宽)</p> -->
									
									
										<div id="middle-echart" class="middle-echart">
											
										</div>
										<!-- <span>本周累计生产</span>
										<span class="live-box-font1"><span style="font-size: 2.2rem;">85</span>台</span> -->
									
									
								</div>
								<div>
									<div class="data-title" style="height: 30px;position: relative;right: 30px; top: 20px;white-space: nowrap;">
										<b class="data-title-left">[</b>
										<span>机器人实时状态监控</span>
										<b class="data-title-right">]</b>
										
									</div>
									<!-- 下面三个机器人模块 S  -->
								<div class="data-box1" id="box9-box" style="position: relative;top: -20px; margin-top: 20px;height: 230px;width: 180px;display:inline-block; text-align:center;margin-right: 10px;margin-left: 5px;">
									<i class="topL"></i>
									<!-- <i class="topR"></i> -->
									<i class="bottomL"></i>
									<!-- <i class="bottomR"></i> -->
									<div class="data-title" style="">
										<!-- <b class="data-title-left">[</b>
										<span>下0</span>
										<b class="data-title-right">]</b> -->
									</div>
									<div id="box9" class="box9-1" style="font-size: 20px;color: #83c7e3;">
										<div style="width: 150px;height: 130px;position: relative; top:15px ;left: 13px;">
											<video src="../../qc/mtv/robotOffline.mp4" style="width: 150px;height: 130px;" muted autoplay="autoplay" loop="loop"></video>
										</div>
										<br />
										<div style="position: relative;top: -30px;">
											<span>产品下线</span>
										</div >
										<div style="position: relative;top: -10px;">
										<span>机器人运行时间</span>
										<span class="live-box-font1" id="robotOnlineTimeLabel"><span style="font-size: 2rem;">00:00:00</span> </span>
										</div>
									</div>
									
								</div>
								<!-- test1 -->
								<div class="data-box1" id="box9-box-1" style="position: relative;top: 0px; margin-top: 20px;height: 230px;width: 180px;display:inline-block; text-align:center;margin-right: 10px;margin-left: 5px;">
									<!-- <i class="topL"></i>
									<i class="topR"></i>
									<i class="bottomL"></i>
									<i class="bottomR"></i> -->
									
									<div id="box9" class="box9-1" style="font-size: 20px;color: #83c7e3;">
										<div style="width: 150px;height: 130px;position: relative; top:-3px ;left: 13px;">
										   <video src="../../qc/mtv/robotChubi.mp4" style="width: 150px;height: 130px;" muted autoplay="autoplay" loop="loop"></video>
										</div>
										<br />
										<div style="position: relative;top: -50px;">
											<span>触臂安装</span>
										</div >
										<div style="position: relative;top: -30px;">
										<span>机器人运行时间</span>
										<span class="live-box-font1" id="robotChubiTimeLabel"><span style="font-size: 2rem;">00:00:00</span> </span>
										</div>
									</div>
								</div>
								<!-- test2 -->
								<div class="data-box1" id="box9-box-2" style="position: relative;top: -20px; margin-top: 20px;height: 230px;width: 180px;display:inline-block; text-align:center;margin-right: 5px;margin-left: 10px">
									<!-- <i class="topL"></i> -->
									<i class="topR"></i>
									<!-- <i class="bottomL"></i> -->
									<i class="bottomR"></i>
									<div class="data-title" style="">
										<!-- <b class="data-title-left">[</b>
										<span>下2</span>
										<b class="data-title-right">]</b> -->
									</div>
									<div id="box9" class="box9-1" style="font-size: 20px;color: #83c7e3;">
										<div style="width: 150px;height: 130px;position: relative; top:15px ;left: 13px;">
											<video src="../../qc/mtv/robotOnline.mp4" style="width: 150px;height: 130px;" muted autoplay="autoplay" loop="loop" ></video>
										</div>
										<br />
										<div style="position: relative;top: -30px;">
											<span>机构上线</span>
										</div >
										<div style="position: relative;top: -10px;">
										<span>机器人运行时间</span>
										<span class="live-box-font1" id="robotOfflineTimeLabel"><span style="font-size: 2rem;">00:00:00</span> </span>
										</div>
									</div>
								</div>
							</div>
							</div>
							
							<!-- 下面三个机器人模块 E  -->
							<div id="title03" class="col-xs-12 col-sm-12 col-md-3" style="float: left;">
								<div class="data-box1" id="box03"  style="height: 255px;">
									<i class="topL"></i>
									<i class="topR"></i>
									<i class="bottomL"></i>
									<i class="bottomR"></i>
									<div class="data-title" style="width: 208px">
										<b class="data-title-left">[</b>
										<span>今日工位状态</span>
										<b class="data-title-right">]</b>
									</div>
								<!-- 	<ul class="ym-menu clearfix" id="ym-menu" style="height: 28.6px;">
										<li class="ym-active">
											<a href="">本年</a>
										</li>
										<li class="taba">
											<a href="">本月</a>
										</li>
									</ul> -->
								<!-- 	<div id="box3" class="box-echart tabcontent"  style=" -webkit-tap-highlight-color: transparent; user-select: none; position: relative; display: block;"></div>
									<div id="boxes3" class="box-echart tabcontent" style=" -webkit-tap-highlight-color: transparent; user-select: none; position: relative; display: none;" ></div> -->
									<div class="total-mn">
									<br />
									<span>平均磨合时间：</span>
									<span class="live-box-font1"><span style="font-size: 25px;"><label id="averMoheLabel"></label></span>&nbsp;分钟</span>
									<br />
									<span>平均触臂装配时间：</span>
									<span class="live-box-font1"><span style="font-size: 25px;"><label id="averChubiLabel"></label></span>&nbsp;分钟</span>
									<br />
									<span>平均耐压时间：</span>
									<span class="live-box-font1"><span style="font-size: 25px;"><label id="averNaiyaLabel"></label></span>分钟</span>
									<br />
									<span>平均终检时间：</span>
									<span class="live-box-font1"><span style="font-size: 25px;"><label id="averEndtestLabel"></label></span>&nbsp;分钟</span>
									<br />
									<span>平均生产节拍时间：</span>
									<span class="live-box-font1"><span style="font-size: 25px;"><label id="averProduceLabel"></label></span>&nbsp;分钟</span>
									<br />
									</div>
								</div>
								<div class="data-box1" id="box04" style="margin-top: 15px; height: 287px;">
									<i class="topL"></i>
									<i class="topR"></i>
									<i class="bottomL"></i>
									<i class="bottomR"></i>
									<div class="data-title" style="width: 238px">
										<b class="data-title-left">[</b>
										<span>今日生产数量</span>
										<b class="data-title-right">]</b>
									</div>
									<!-- <div id="low_right" class="low_right" style="position: relative;top:25px"></div> -->
									
									<div class="total-mn">
									<br />
									<span>今日上线产品数：</span>
									<span class="live-box-font1"><span style="font-size: 25px;"><label id="actualOnlineTodayLabel"></label></span>&nbsp;台</span>
									<br />
									<span>今日下线产品数：</span>
									<span class="live-box-font1"><span style="font-size: 25px;"><label id="actualOfflineTodayLabel"></label></span>&nbsp;台</span>
									<br />
									<span>在线产品数：</span>
									<span class="live-box-font1"><span style="font-size: 25px;"><label id="actualDoingTodayLabel"></label></span>&nbsp;台</span>
									<br />
									<span>在线托盘数：</span>
									<span class="live-box-font1"><span style="font-size: 25px;"><label id="platformCountLabel"></label></span>&nbsp;片</span>
									<br />
									
									</div>
									
								</div>
							</div>
						</div>
						<!--asad-->
					</div>
				</div>
	
			</div>
			
		
			
			
 			<script type="text/javascript">
				$(document).ready(function() {
					$('.ym-menu li').click(function() {
						var index = $(this).index();
						$(this).attr('class', "ym-active").siblings('li').attr('class', 'taba');
						$('.tabcontent').eq(index).show(200).siblings('.tabcontent').hide();
					});
					var t = 0;
					var timer = setInterval(function() {
						if(t == $('.ym-menu li').length) t = 0;
						$('.ym-menu li:eq(' + t + ')').click();
						t++;
					}, 3000)
				})
			</script> 
			<script type="text/javascript">
				/*控制三个质量指标循环显示隐藏*/
				/* $(document).ready(function() {
						var index=2;
						var timer = setInterval(function(){
						index = (index == 2) ? 0 : index + 1;          
						//某个div显示，其他的隐藏
						$(".qc").hide().eq(index).show();   
						 
					}, 3000);
					}) */
			</script> 
			
			<div onclick="validateFullScreen()" style="width:70px;height:40px; position: absolute;right: 0;top: 0; align:center;">
				<span  style="font-size=15px;align:center;">
				   <i class="full"><label id="topFullScreenTxt">全屏显示</label></i>
				  </span>
			</div>
		

	</body>
	<script>
	var slidint;
    function newTimer() {
	  stopit();
	  getData();
	  slidint = setTimeout(newTimer, 60000);
    }
      
    function stopit() {
      clearTimeout(slidint);
    }
	 $(function(){
		  getData();
		  newTimer();
	 });
	  
	  
	  
	  function getData(){
		   var  formdata = new FormData();
          
			formdata.append('id',1);

          var actionUrl= "<%=request.getContextPath()%>/demo/getCurrentData.tv";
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
			        		alert("取数据不成功");
			        	}else{
			        		
			        		displayData(data.simpleObject);
			        }  
		        	
		        }/***end sucess **/  
		    }); /**end ajax get **/
	  }
	  
	  function displayData(data){
		 
		  $("#todayTime").html(data.today);
		  $("#productCompleteMonthLabel").text(data.productCompleteMonth+"台");
		  $("#planTodoMonthLabel").text(data.planTodoMonth+"个");
		  $("#productTocompleteMonthLabel").text((data.productPlanMonth-data.productCompleteMonth)+"台");
		  setCompletePercent(data.productCompleteMonth/data.productPlanMonth);
		  //setProductInfo(data.productPlanToday,data.productCompleteToday,data.productDoingToday);
		 // setProductInfo(data.actualOnlineToday,data.actualOfflineToday,data.actualDoingToday);
		  displayTodayProductInfo(data.actualOnlineToday,data.actualOfflineToday,data.actualDoingToday,data.onlinePlatformCount);
		  
		  $("#averMoheLabel").text(formatDataBit(data.averMohe));
		  $("#averChubiLabel").text(formatDataBit(data.averChubi));
		  $("#averNaiyaLabel").text(formatDataBit(data.averNaiya));
		  $("#averEndtestLabel").text(formatDataBit(data.averEndtest));
		  $("#averProduceLabel").text(formatDataBit(data.averProduce));
		  $("#qcPassedLabel").text(data.qcPassed);
		  $("#qcFailedLabel").text(data.qcFailed);
		  setQcPassPercent(data.qcPassed,data.qcFailed);
		  setMonthDatas(data.monthDatas);
		  
		 /*  $("#robotOnlineTimeLabel").text(data.robotOnlineTime);
		  $("#robotChubiTimeLabel").text(data.robotChubiTime);
		  $("#robotOfflineTimeLabel").text(data.robotOfflineTime); */
		  
		  $("#robotOnlineTimeLabel").text("1:02");
		  $("#robotChubiTimeLabel").text("3:15");
		  $("#robotOfflineTimeLabel").text("1:10");
		  
		  
	  }
	  function formatDataBit(s){
		  s=''+s;
		  var p= s.length;
		  if(p<=1)return s;
		  s=s.substr(0,p-1)+"."+s.substr(p-1);
		  return s;
	  }
	  function setCompletePercent(per){
		       per=per*100;
		       per=Math.floor(per);
		       
		       chart = echarts.init(document.getElementById('PolarGauge'));
		       option = {
		    		    series: [
		    		        {  
		    		           	
		    		          	detail: {formatter: '{value}%',
		    		    			textStyle:{
		    		    					fontSize: 25,  // 最下面显示百分比的大小
		    		    					color:"#ffffff",  // 颜色
		    		    			             }
		    		    			},
		    		        	   data: [{
		    						value: per, 
		    						name: '完成率',
		    				      }]
		    		        },
		    				
		    		    ]
		    	   };
		       
		       chart.setOption(option);
		       
		       
	  }
	  function setProductInfo(actualOnlineToday,actualOfflineToday,actualDoingToday){
		 
	      /* var t1='新上线'+actualOnlineToday;
	       var t2='在线上'+actualDoingToday;
	       var t3='已下线'+actualOfflineToday;
	       
	       */
	       var t1='新上线';
	       var t2='在线上';
	       var t3='已下线';
	       chart = echarts.init(document.getElementById('low_right'));
	       option = {
	    		   legend: {
	    		        orient: 'horizontal',
	    		        //left: 10,
	    				bottom:-5,
	    				
	    		        data: ['新上线', '在线上','已下线'],
	    				textStyle:{
	    					color:["#ffff00","#ff0000","#00ff00"],
	    					
	    				}
	    		        
	    		    },
	    		    series: [
	    		        {
	    		            name: '',
	    		            type: 'pie',
	    		            data: [
	    		                {value: actualOnlineToday, name: '新上线'},
	    		                {value: actualDoingToday, name: '在线上'},
	    		                {value: actualOfflineToday, name: '已下线'}
	    		            ]
	    		        },
	    		        {
	    		            name: '产品',
	    		            type: 'pie',
	    		            radius: ['50%', '65%'],
	    		            
	    		            data: [
	    		            	  {value: actualOnlineToday, name: '新上线'},
		    		          {value: actualDoingToday, name: '在线上'},
		    		           {value: actualOfflineToday, name: '已下线'}
	    		                
	    		            ]
	    		        }
	    		    ]
	    		};
	       
	       chart.setOption(option);
	  }
	  /***actualOnlineToday--新上线**/
	 function  displayTodayProductInfo(actualOnlineToday,actualOfflineToday,actualDoingToday,onlinePlatformCount){
		   /*  $("#actualOnlineTodayLabel").text(actualOnlineToday);
		    $("#actualOfflineTodayLabel").text(actualOfflineToday); */
		    
		      $("#actualOnlineTodayLabel").text(22);
		    $("#actualOfflineTodayLabel").text(26); 
		    $("#actualDoingTodayLabel").text(actualDoingToday);
		    $("#platformCountLabel").text(onlinePlatformCount);
	  }
	  function setQcPassPercent(qcPassed,qcFailed){
		  per=(qcPassed/(qcPassed+qcFailed))*100;
	       per=Math.floor(per);
	       per=100;
		  chart = echarts.init(document.getElementById('qc_1'));
		  option = {
					
			        
			        series: [{
						
			            type: 'pie',
			            radius: ['60%', '75%'],
			            avoidLabelOverlap: false,
			            hoverAnimation:false,
			            
			            data: [{
			                    value: per,
			                    name: "合格率",
			                    label:{
									//color:"#00ffff",
			                        normal:{
			                            show:true,
										color:"#ffaa00" 
			                        },
			                    },
								itemStyle: {
								     normal: {//颜色渐变
								                        color: new echarts.graphic.LinearGradient(
								                            0, 0, 0, 1,
								                            [
								                                {offset: 0, color: '#55aaff'},
								                                {offset: 0.7, color: '#00ff00'},
								                                {offset: 1, color: '#ffff00'}
								                            ]
								                        )
								                    }
								    }
			                 },
			                {
			                    value: 100-per,
			                    name: '',
								itemStyle:{
									normal:{
										color:"#00000000"
									}
									
									
								}
			                }
			            ]
			        }]
			  };
		  
		  chart.setOption(option);
			 
	  }
	  
	  function setMonthDatas(monthDatasList){
		  
		  chart = echarts.init(document.getElementById("middle-echart"),'customed');
		 //chart = echarts.init(document.getElementById("middle-echart"));
		  option = {
		            series: [{
		                name: '计划产量',
		                type: 'bar',
		                //stack:'使用情况',
						//detail: {formatter: '{value}台',
		                data: [monthDatasList[0].planQty, monthDatasList[1].planQty, 
		                	monthDatasList[2].planQty,monthDatasList[3].planQty,
		                	monthDatasList[4].planQty,monthDatasList[5].planQty,
		                	monthDatasList[6].planQty,monthDatasList[7].planQty,
		                	monthDatasList[8].planQty,monthDatasList[9].planQty,
		                	monthDatasList[10].planQty,monthDatasList[11].planQty],
		                itemStyle:{
		                     normal:{
								color:"#3195cc",
								label:{
									show:true,
									position:'top',
									textStyle:{
										color:'#ffffff',
										fontSize:10,
										
									},
									formatter: function(params) {
									     if (params.value > 0) {
									        return params.value;
									     } else {
									        return ' ';
									     }
									}
								}
							 
							 
							 },
		                },
						//silent: true,
						barWidth: 20,//柱宽
						barGap: '-100%', //柱间距
						barCategoryGap:'50%	',  
						 
		            },{
		                name: '实际产量',
		                type: 'bar',
						//detail: {formatter: '{value}台',
						data: [monthDatasList[0].completeQty, monthDatasList[1].completeQty, 
		                	monthDatasList[2].completeQty,monthDatasList[3].completeQty,
		                	monthDatasList[4].completeQty,monthDatasList[5].completeQty,
		                	monthDatasList[6].completeQty,monthDatasList[7].completeQty,
		                	monthDatasList[8].completeQty,monthDatasList[9].completeQty,
		                	monthDatasList[10].completeQty,monthDatasList[11].completeQty],
		                itemStyle:{
		                     normal:{
								 color:"#0055ff",
								 label:{
									 show:true,
									 position:'middle',
									 textStyle:{
									 	color:'#ffffff',
									 	fontSize:10,
									 },
									 formatter: function(params) {
									     if (params.value > 0) {
									        return params.value;
									     } else {
									        return ' ';
									     }
									}
								 }
								 },
		                },
						//silent: true,
						barWidth: 20,
						barGap: '-100%',
						barCategoryGap:'20%',
		            }]
		}
		            
		  chart.setOption(option);
	  }
	</script>
</html>

