<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
 <%@include file="/common/bootstrapinit.jsp"%>  
 <%@include file="/common/common_import.jsp"%> 
  
 <%-- <link href="<%=request.getContextPath()%>/pages/demo/css/bootstrap.css" rel="stylesheet">
		<link href="<%=request.getContextPath()%>/pages/demo/css/content1.0.css" rel="stylesheet" />
		<script type="text/javascript" src="<%=request.getContextPath()%>/pages/demo/js/jquery-3.3.1.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/pages/demo/js/echarts.min.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/pages/demo/js/test2.js"></script>
		
		
		 --%>
 <style>
   .vsgray{
  position:absolute;
  color:black;
  width:28px;height:25px;background:#eeeeee;
  border-width:1px;
    border-color:#ffffff;
    border: 2px solid #F0F8FF;
    text-align:center;
}
.vsgreen{
  position:absolute;
  color:#ffffff;
  width:28px;height:25px;background:#099e67;
  border-width:1px;
    border-color:#ffffff;
    border: 2px solid #F0F8FF;
    text-align:center;
    
}
 .hgreen{
    position:absolute;
    color:#ffffff;
    width:29px;height:25px;background:#099e67;
    border-width:1px;
    border-color:#ffffff;
    border: 2px solid #F0F8FF;
    text-align:center;
 }
 .hgray{
    position:absolute;
    color:black;
    width:29px;height:25px;background:#eeeeee;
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
   font-size:5px;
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

.tvpline{
	background-position-x:center;
	/*background-image: url(../assets/images/rmdq.png)  ;  */
	height:132px;
	width:1380px;
	background-repeat: no-repeat;
	background-color:#006b91 !important;
	
	
}
.tvpage-content {
    background: #fff;
    margin: 0;
    padding: 3px 2px 0px;
}

</style>


 
 <script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 
 </script>

</head>
<body>
  <!-- 顶部条 -->
<%@include file="/common/topbarForTV.jsp"%>  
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
		  
		  <div class="container-fluid nopadding" id="mainContentDiv">
		        
		         
		       <!-- 主画面 --> 
		          <div class="tvpage-content ">
						<div class="row  tvpline" style="position:relative; align:center;"><!-- 开始 -->
						   <table width="100%" >
						   <tr><td width="100%">
						    <div   style="position:relative; margin-left:-50px;-webkit-transform: scale(0.90,0.90); ">
						       <div  class="vlineshort_dqs" style="left:74px;top:29px;height:25px;"></div>
						       <div  class="hlineshort_dqs" style="left:74px;top:29px;width:62px;"></div>
						       <div  class="hlineshort_dqs" style="left:74px;top:57px;width:62px;"></div>
						        <div  class='noteDiv' style="left:76px;top:3px;width:62px;height:25px;" >DQS焊接</div>
						                
						       <div id="ST23" class='vsgray' style="left:76px;top:31px;" onclick="showRMenu(this)">23</div>
						       <div id="ST22" class='vsgray' style="left:109px;top:31px;" onclick="showRMenu(this)">22</div>
						       
						       <div  class="vlineshort" style="left:140px;top:3px;height:50px;"></div>
						          <div  class="hlineshort" style="left:140px;top:3px;width:198px;"></div>
						          <div  class="hlineshort" style="left:140px;top:57px;width:198px;"></div>
						            
						            
						       <div id="ST71" class='vsgray' style="left:142px;top:5px;" onclick="showRMenu(this)">71</div>
						       <div id="ST21" class='vsgray' style="left:142px;top:31px;" onclick="showRMenu(this)">21</div>
						       
						       
						       <div id="ST70" class='vsgray' style="left:175px;top:5px;" onclick="showRMenu(this)">70</div>
						       
						       <div id="ST20" class='vsgray' style="left:175px;top:31px;" onclick="showRMenu(this)">20</div>
						       <div  class='noteDiv' style="left:205px;top:5px;width:25px;height:45px;" >烘干冷却</div>
						            
						       
						       <div id="ST69" class='vsgray' style="left:231px;top:5px;" onclick="showRMenu(this)">69</div>
						       <div id="ST19" class='vsgray' style="left:231px;top:31px;" onclick="showRMenu(this)">19</div>
						       
						       <div id="ST68" class='vsgray' style="left:274px;top:5px;" onclick="showRMenu(this)">68</div>
						       <div id="ST18" class='vsgray' style="left:274px;top:31px;" onclick="showRMenu(this)">18</div>
						       
						       <div id="ST67" class='vsgray' style="left:307px;top:5px;" onclick="showRMenu(this)">67</div>
						       <div id="ST17" class='vsgray' style="left:307px;top:31px;" onclick="showRMenu(this)">17</div>
						       
						       
						          <div  class="vlineshort" style="left:338px;top:3px;height:50px;"></div>
						         <div  class="vlineshort_dqs" style="left:373px;top:3px;height:50px;"></div>
						          <div  class="hlineshort_dqs" style="left:373px;top:3px;width:122px;"></div>
						          <div  class="hlineshort_dqs" style="left:373px;top:57px;width:122px;"></div>
						         <div  class='noteDiv' style="left:375px;top:5px;width:25px;height:45px;" >DQS连锁装配</div>
						           
						         <div id="ST66" class='vsgray' style="left:406px;top:5px;" onclick="showRMenu(this)">66</div>
						         <div id="ST16" class='vsgray' style="left:406px;top:31px;" onclick="showRMenu(this)">16</div>
						         <div  class="vlineshort" style="left:436px;top:2px;height:135px;"></div>
						         <div id="ST65" class='vsgray' style="left:439px;top:5px;" onclick="showRMenu(this)">65</div>
						         <div id="ST15" class='vsgray' style="left:439px;top:31px;" onclick="showRMenu(this)">15</div>
						         <div  class='noteDiv' style="left:470px;top:5px;width:25px;height:45px;" >DQS特性测试</div>
						            <div  class="vlineshort_dqs" style="left:495px;top:3px;height:50px;"></div>
						          
						           
						          <div  class="vlineshort_dqs" style="left:503px;top:29px;height:25px;"></div>
						           <div  class="hlineshort_dqs" style="left:505px;top:29px;width:196px;"></div>
						           <div  class="hlineshort_dqs" style="left:505px;top:57px;width:196px;"></div>
						         <div id="ST14" class='vsgray' style="left:505px;top:31px;" onclick="showRMenu(this)">14</div>
						         <div  class='noteDiv' style="left:536px;top:31px;width:25px;height:25px;" >磨合</div>
						            
						         
						          <div id="ST13" class='vsgray' style="left:571px;top:31px;" onclick="showRMenu(this)">13</div>
						          <div id="ST12" class='vsgray' style="left:604px;top:31px;" onclick="showRMenu(this)">12</div>
						             <div  class='noteDiv' style="left:635px;top:31px;width:25px;height:25px;" >测试</div>
						            
						          
						          <div id="ST11" class='vsgray' style="left:670px;top:31px;" onclick="showRMenu(this)">11</div>
						           <div  class="vlineshort_dqs" style="left:700px;top:29px;height:25px;"></div>
						          
						         <div  class="vlineshort_dqs" style="left:767px;top:3px;height:50px;"></div>
						          <div  class="hlineshort_dqs" style="left:767px;top:3px;width:96px;"></div>
						          <div  class="hlineshort_dqs" style="left:767px;top:57px;width:96px;"></div>
						            
						          <div id="ST60" class='vsgray' style="left:769px;top:5px;" onclick="showRMenu(this)">60</div>
						          <div id="ST10" class='vsgray' style="left:769px;top:31px;" onclick="showRMenu(this)">10</div>
						          <div  class='noteDiv' style="left:800px;top:5px;width:25px;height:45px;" >DQS操作机构</div>
						            
						         
						           <div id="ST59" class='vsgray' style="left:835px;top:5px;" onclick="showRMenu(this)">59</div>
						          <div id="ST9" class='vsgray' style="left:835px;top:31px;" onclick="showRMenu(this)">9</div>
						          <div  class="vlineshort_dqs" style="left:865px;top:3px;height:50px;"></div>
						           
						            <div  class="vlineshort" style="left:899px;top:3px;height:50px;"></div>
						            <div  class="hlineshort" style="left:899px;top:3px;width:67px;"></div>
						            <div  class="hlineshort" style="left:899px;top:57px;width:67px;"></div>
						            
						          <div id="ST58" class='vsgray' style="left:901px;top:5px;" onclick="showRMenu(this)">58</div>
						          <div id="ST8" class='vsgray' style="left:901px;top:31px;" onclick="showRMenu(this)">8</div>
						           
						           
						          <div id="ST57" class='vsgray' style="left:934px;top:5px;" onclick="showRMenu(this)">57</div>
						          <div id="ST7" class='vsgray' style="left:934px;top:31px;" onclick="showRMenu(this)">7</div>
						          <div  class="vlineshort" style="left:965px;top:3px;height:50px;"></div>
						          <div  class='noteDiv' style="left:968px;top:5px;width:13px;height:45px;" >缓存</div>
						           
						           <div  class="vlineshort_dqs" style="left:998px;top:3px;height:50px;"></div>
						            <div  class="hlineshort_dqs" style="left:998px;top:3px;width:96px;"></div>
						            <div  class="hlineshort_dqs" style="left:998px;top:57px;width:96px;"></div>
						            
						           <div id="ST56" class='vsgray' style="left:1000px;top:5px;" onclick="showRMenu(this)">56</div>
						            <div id="ST6" class='vsgray' style="left:1000px;top:31px;" onclick="showRMenu(this)">6</div>
						            <div  class='noteDiv' style="left:1030px;top:5px;width:25px;height:45px;" >DQS开关装配</div>
						            
						            <div id="ST55" class='vsgray' style="left:1066px;top:5px;" onclick="showRMenu(this)">55</div>
						            <div id="ST5" class='vsgray' style="left:1066px;top:31px;" onclick="showRMenu(this)">5</div>
						             <div  class="vlineshort_dqs" style="left:1096px;top:3px;height:50px;"></div>
						            
						             <div  class="vlineshort" style="left:1130px;top:29px;height:25px;"></div>
						            <div  class="hlineshort" style="left:1130px;top:29px;width:62px;"></div>
						            <div  class="hlineshort" style="left:1130px;top:57px;width:62px;"></div>
						              <div  class='noteDiv' style="left:1132px;top:3px;width:62px;height:25px;" >缓存</div>
						            
						             <div id="ST4" class='vsgray' style="left:1132px;top:31px;" onclick="showRMenu(this)">4</div>
						             <div id="ST3" class='vsgray' style="left:1165px;top:31px;" onclick="showRMenu(this)">3</div>
						             <div  class="vlineshort" style="left:1196px;top:29px;height:25px;"></div>
						             
						             <div  class="vlineshort" style="left:1228px;top:29px;height:25px;"></div>
						            <div  class="hlineshort" style="left:1229px;top:29px;width:62px;"></div>
						            <div  class="hlineshort" style="left:1229px;top:57px;width:62px;"></div>
						               <div  class='noteDiv' style="left:1231px;top:3px;width:62px;height:25px;" >上线</div>
						              <div id="ST2" class='vsgray' style="left:1231px;top:31px;" onclick="showRMenu(this)">2</div>
						             <div id="ST1" class='vsgray' style="left:1264px;top:31px;" onclick="showRMenu(this)">1</div>
						          <div  class="vlineshort" style="left:1294px;top:29px;height:25px;"></div>
						             
						          <c:forEach  var="wk" begin="1" end="41" step="1">
						           <div id="M${wk}" class='hgray' style="left:${(wk-1)*33+10}px;top:60px;" onclick="showRMenu(this)"></div>
						              
						          </c:forEach>
						       <div  class="vlineshort" style="left:8px;top:87px;height:50px;"></div>
						          <div  class="hlineshort" style="left:8px;top:87px;width:62px;"></div>
						          <div  class="hlineshort" style="left:8px;top:141px;width:62px;"></div>
						               
						       <div id="ST42" class='vsgray' style="left:10px;top:89px;" onclick="showRMenu(this)">42</div>
						       <div id="ST92" class='vsgray' style="left:10px;top:115px;" onclick="showRMenu(this)">92</div>
						       
						       <div id="ST41" class='vsgray' style="left:43px;top:89px;" onclick="showRMenu(this)">41</div>
						       <div id="ST91" class='vsgray' style="left:43px;top:115px;" onclick="showRMenu(this)">91</div>
						       <div  class="vlineshort" style="left:73px;top:87px;height:50px;"></div>
						       <div  class='noteDiv' style="left:75px;top:89px;width:13px;height:50px;" >氦检</div>
						              
						      
						         <div id="ST40" class='vsgray' style="left:208px;top:89px;" onclick="showRMenu(this)">40</div>
						       <div id="ST90" class='vsgray' style="left:208px;top:115px;" onclick="showRMenu(this)">90</div>
						       <div  class='noteDiv' style="left:239px;top:89px;width:25px;height:50px;" >耐压测试</div>
						              
						      
						        
						        <div  class="vlineshort" style="left:338px;top:87px;height:50px;"></div>
						          <div  class="hlineshort" style="left:338px;top:87px;width:62px;"></div>
						          <div  class="hlineshort" style="left:338px;top:141px;width:62px;"></div>
						            
						       <div id="ST39" class='vsgray' style="left:340px;top:89px;" onclick="showRMenu(this)">39</div>
						       <div id="ST89" class='vsgray' style="left:340px;top:115px;" onclick="showRMenu(this)">89</div>
						       
						       <div id="ST38" class='vsgray' style="left:373px;top:89px;" onclick="showRMenu(this)">38</div>
						       <div id="ST88" class='vsgray' style="left:373px;top:115px;" onclick="showRMenu(this)">88</div>
						       <div  class='noteDiv' style="left:405px;top:89px;width:13px;height:50px;" >下线</div>
						              
						       <div  class="vlineshort" style="left:402px;top:87px;height:50px;"></div>
						        
						        <div id="ST37" class='vsgray' style="left:472px;top:89px;" onclick="showRMenu(this)">37</div>
						        <div  class='noteDiv' style="left:472px;top:120px;width:25px;height:23px;" >缓存</div>
						           
						         
						       
						       
						         <div id="ST36" class='vsgray' style="left:538px;top:89px;" onclick="showRMenu(this)">36</div>
						         <div  class='noteDiv' style="left:538px;top:120px;width:62px;height:23px;" >空托盘堆垛</div>
						                
						         <div  class="vlineshort_dqc" style="left:635px;top:87px;height:50px;"></div>
						          <div  class="hlineshort_dqc" style="left:635px;top:87px;width:99px;"></div>
						          <div  class="hlineshort_dqc" style="left:635px;top:141px;width:99px;"></div>
						            
						        
						          <div id="ST35" class='vsgray' style="left:637px;top:89px;" onclick="showRMenu(this)">35</div>
						          <div id="ST85" class='vsgray' style="left:637px;top:115px;" onclick="showRMenu(this)">85</div>
						           <div  class='noteDiv' style="left:667px;top:89px;width:25px;height:50px;" >DQC特性测试</div>
						                
						         
						       
						          <div id="ST34" class='vsgray' style="left:703px;top:89px;" onclick="showRMenu(this)">34</div>
						          <div id="ST84" class='vsgray' style="left:703px;top:115px;" onclick="showRMenu(this)">84</div>
						          <div  class="vlineshort_dqc" style="left:734px;top:89px;height:50px;"></div>
						          
						          <div  class="hlineshort_dqs" style="left:734px;top:87px;width:167px;"></div>
						          <div  class="hlineshort_dqs" style="left:734px;top:141px;width:167px;"></div>
						           
						          <div id="ST33" class='vsgray' style="left:736px;top:89px;" onclick="showRMenu(this)">33</div>
						          <div id="ST83" class='vsgray' style="left:736px;top:115px;" onclick="showRMenu(this)">83</div>
						          <div  class='noteDiv' style="left:765px;top:89px;width:25px;height:50px;" >DQS铜排母线</div>
						                
						         
						          <div id="ST32" class='vsgray' style="left:802px;top:89px;" onclick="showRMenu(this)">32</div>
						          <div id="ST82" class='vsgray' style="left:802px;top:115px;" onclick="showRMenu(this)">82</div>
						          <div  class='noteDiv' style="left:832px;top:89px;width:25px;height:23px;" >圆盘机构</div>
						                
						         
						          
						          <div id="ST31" class='vsgray' style="left:868px;top:89px;" onclick="showRMenu(this)">31</div>
						          <div id="ST81" class='vsgray' style="left:868px;top:115px;" onclick="showRMenu(this)">81</div>
						          <div  class="vlineshort_dqs" style="left:899px;top:89px;height:50px;"></div>
						           
						           
						         <div  class="vlineshort_dqc" style="left:965px;top:89px;height:50px;"></div>
						          <div  class="hlineshort_dqc" style="left:965px;top:87px;width:167px;"></div>
						          <div  class="hlineshort_dqc" style="left:965px;top:141px;width:167px;"></div>
						            
						            
						           <div id="ST30" class='vsgray' style="left:967px;top:89px;" onclick="showRMenu(this)">30</div>
						           <div id="ST80" class='vsgray' style="left:967px;top:115px;" onclick="showRMenu(this)">80</div>
						           <div  class='noteDiv' style="left:1000px;top:89px;width:25px;height:23px;" >DQC三工位</div>
						                
						           
						            <div id="ST29" class='vsgray' style="left:1033px;top:89px;" onclick="showRMenu(this)">29</div>
						            <div id="ST79" class='vsgray' style="left:1033px;top:115px;" onclick="showRMenu(this)">79</div>
						            <div  class='noteDiv' style="left:1064px;top:89px;width:25px;height:23px;" >开关装配</div>
						            
						             <div id="ST28" class='vsgray' style="left:1099px;top:89px;" onclick="showRMenu(this)">28</div>
						             <div id="ST78" class='vsgray' style="left:1099px;top:115px;" onclick="showRMenu(this)">78</div>
						             <div  class="vlineshort_dqc" style="left:1130px;top:89px;height:50px;"></div>
						           
						            <div  class="vlineshort_dqc" style="left:1196px;top:87px;height:50px;"></div>
						            <div  class="hlineshort_dqc" style="left:1196px;top:87px;width:164px;"></div>
						             <div  class="hlineshort_dqc" style="left:1196px;top:141px;width:164px;"></div>
						             
						             <div id="ST27" class='vsgray' style="left:1198px;top:89px;" onclick="showRMenu(this)">27</div>
						             <div id="ST77" class='vsgray' style="left:1198px;top:115px;" onclick="showRMenu(this)">77</div>
						              <div  class='noteDiv' style="left:1230px;top:89px;width:25px;height:23px;" >DQC并箱</div>
						                <div  class="vlineshort_dqc" style="left:1256px;top:87px;height:52px;"></div>
						      
						             
						              <div id="ST26" class='vsgray' style="left:1297px;top:89px;" onclick="showRMenu(this)">26</div>
						              <div  class='noteDiv' style="left:1265px;top:118px;width:62px;height:23px;" >DQC互感器</div>
						                 <!-- <div  class="vlineshort_dqc" style="left:1328px;top:87px;height:52px;"></div>
						                  -->
						             
						              <div id="ST25" class='vsgray' style="left:1330px;top:89px;" onclick="showRMenu(this)">25</div>
						              <div  class='noteDiv' style="left:1320px;top:118px;width:50px;height:23px;" >DQC断路器</div>
						                
						              <div  class="vlineshort_dqc" style="left:1360px;top:87px;height:52px;"></div>
						     
						    </div>
						    </td>
						    <!-- <td>
							    <div class="totalDiv ">
							       <table>
							         <tr><td><label>今日新上线数:</label></td><td><label id="todayActualOnlineLabel"></label></td></tr>
							         <tr><td><label>今日下线数:</label></td><td><label id="todayActualOfflineLabel"></label></td></tr>
							         <tr><td><label>在线数:</label></td><td><label id="workingCountLabel"></label></td></tr>
							        
							         
							       </table>
							    </div>  
						   
						    </td>  -->
						    <tr>
						    </table>
						  
						  
						</div>
						
					    <div class="row"  style="position:relative;left:8px; align:center;">
						    <div  style="position:relative; align:center;" class="col-xs-7 col-sm-7 col-md-7"><%@include file="plineSub1.jsp"%> </div>
						   <%--  <div class="col-xs-4 col-sm-4 col-md-4"><%@include file="plineSub2.jsp"  %> </div> --%>
						</div>
						  
						  
		       </div>
		  </div>
	</div>
 </div>
 
 
   <div id="infoDiv" class="dropdown" style="width:240px;"> 
		   <div class="border ">
                 <table id='infoTable' class='dropdown-menu flowmenudiv-nomargin'>
                    <tr><td>工站:</td><td ><label id='stnameTxt'></label></td></tr>
                     <tr><td>托盘号:</td><td id='platformTxt'></td></tr>
                     <tr><td>产品编号:</td><td id='produtSnTxt'></td></tr>
                     <tr><td>进站时间:</td><td id='enterTimeTxt'></td></tr>
                     <tr><td>操作员工:</td><td id='staffNameTxt'></td></tr>
                 </table>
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
	  //displayToday();
	});
//setInterval("getMonitor()",60000); //60刷新一次
function getMonitor(){
	getWlocationStatus();
	getWeekProducts();
	
}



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
    var actionUrl= "<%=request.getContextPath()%>/demo/getVstations.tv";
	
	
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
function showRMenu(it){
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
	//y=div.offset().top+div.height()*1/3;
	y=div.offset().top+div.height();
	x=x+div.width()*1/5;
	
	$("#infoTable").show();
	var org= div.css("background-color");
	org=rgb2hex(org);
	div.css("border","3px solid red");
	
	$("body").bind("mousedown", onBodyMouseDown);
	
	stName=$("#t"+wkid).text();
	$("#stnameTxt").text(stName);
	platformCode=$("#platform"+wkid).text();
	$("#platformTxt").text(platformCode);
	sn=$("#sn"+wkid).text();
	$("#produtSnTxt").text(sn);
	enter=$("#enter"+wkid).text();
	$("#enterTimeTxt").text(enter);
	staff=$("#staff"+wkid).text();
	$("#staffNameTxt").text(staff);
	//alert(stName);
	
	infoDiv.css({"position":"absolute","top":y+"px", "left":x+"px", "visibility":"visible"});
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
	if (!(event.target.id == "#infoDiv" || $(event.target).parents("#infoDiv").length>0)) {
		infoDiv.css({"visibility" : "hidden"});
	}
	if (!(event.target.id == "agvMenu" || $(event.target).parents("#agvMenu").length>0)) {
		$("#agvMenu").css({"visibility" : "hidden"});
	}
	
	if (!(event.target.id == "airMenu" || $(event.target).parents("#airMenu").length>0)) {
		$("#airMenu").css({"visibility" : "hidden"});
	}
}


 
var movefromCellId='0',movetoCellId='0';	

</script>

</html>