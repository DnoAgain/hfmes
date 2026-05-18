<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
     <%@include file="/common/bootstrapinit.jsp"%> 

<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">


 <%@include file="/common/common_import.jsp"%> 
 <style type="text/css" media="screen">
.hlocationgreen{
  position:absolute;
  color:#ffffff;
  
  width:170px;height:96px;background:#7FFF00;
}
.hlocationgred{
  position:absolute;
  color:#ffffff;
  
  width:170px;height:100px;background:#FF00FF;
}
.hlocationgreenlarger{
  position:absolute;
  color:#ffffff;
  width:170px;height:100px;background:#7FFF00;
}
.hlocationredlarger{
  position:absolute;
  color:#ffffff;
  width:170px;height:100px;background:#FF00FF;
}

.vlocationgreen{
  position:absolute;
  color:#ffffff;
  
  width:50px;height:48px;background:#36a58ce0;
}
.vlocationgred{
  position:absolute;
  color:#ffffff;
  width:109px;height:170px;background:#FF00FF;
}

.vagvgreen{
  position:absolute;
  color:#ffffff;
  
  width:100px;height:170px;background:#FFB90F;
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
		          <%@include file="agvmanHeader.jsp"%> 
		          
		       <!-- 主画面 --> 
		         <div class="row">
		             
						<div class="row"><!-- 开始 -->
						    
						    <div class="wmsoverviewnew"  style="position:relative; ">
						    
						    <div id="w68" class='vlocationgreen ' style="left:423px;top:13px;" onclick="showRMenu(this)">磨合8</div>
						    <div id="w67" class='vlocationgreen ' style="left:501px;top:13px;" onclick="showRMenu(this)">磨合7</div>
						    <div id="w66" class='vlocationgreen ' style="left:581px;top:13px;" onclick="showRMenu(this)">磨合6</div>
						    <div id="w65" class='vlocationgreen ' style="left:658px;top:13px;" onclick="showRMenu(this)">磨合5</div>
						    <div id="w64" class='vlocationgreen ' style="left:738px;top:13px;" onclick="showRMenu(this)">磨合4</div>
						    <div id="w63" class='vlocationgreen ' style="left:816px;top:13px;" onclick="showRMenu(this)">磨合3</div>
						    <div id="w62" class='vlocationgreen ' style="left:896px;top:13px;" onclick="showRMenu(this)">磨合2</div>
						    <div id="w61" class='vlocationgreen ' style="left:974px;top:13px;" onclick="showRMenu(this)">磨合1</div>
						    
						    <div id="w60" class='vlocationgreen ' style="left:430px;top:89px;" onclick="showRMenu(this)">移载车</div>
						    
						    <div id="w72" class='vlocationgreen ' style="left:1142px;top:50px;" onclick="showRMenu(this)">机构暂存</div>
						    <div id="w71" class='vlocationgreen ' style="left:1200px;top:50px;" onclick="showRMenu(this)">机构暂存</div>
						    
						    <div id="w57" class='vlocationgreen ' style="left:530px;top:163px;" onclick="showRMenu(this)">特测缓存2</div>
						    <div id="w56" class='vlocationgreen 'style="left:640px;top:163px;" onclick="showRMenu(this)">特测缓存1</div>
						    
						    <div id="w55" class='vlocationgreen '  style="left:696px;top:163px;" onclick="showRMenu(this)">出磨合</div>
						    <div id="w54" class='vlocationgreen ' style="left:751px;top:163px;" onclick="showRMenu(this)">进磨合</div>
						    
						    <div id="w53" class='vlocationgreen ' style="left:860px;top:163px;" onclick="showRMenu(this)">极柱安装缓存3</div>
						    <div id="w52" class='vlocationgreen ' style="left:968px;top:163px;" onclick="showRMenu(this)">极柱安装缓存2</div>
						    
						    <div id="w51" class='vlocationgreen ' style="left:1078px;top:163px;" onclick="showRMenu(this)">极柱安装缓存1</div>
						    
						    
						    <div id="w17" class='vlocationgreen ' style="left:314px;top:218px;" onclick="showRMenu(this)">W17</div>
						    <div id="w16" class='vlocationgreen ' style="left:369px;top:218px;" onclick="showRMenu(this)">W16</div>
						    <div id="w15" class='vlocationgreen ' style="left:423px;top:218px;" onclick="showRMenu(this)">W15</div>
						    <div id="w14" class='vlocationgreen ' style="left:478px;top:218px;" onclick="showRMenu(this)">W14</div>
						    <div id="w13" class='vlocationgreen ' style="left:533px;top:218px;" onclick="showRMenu(this)">W13</div>
						    <div id="w12" class='vlocationgreen ' style="left:587px;top:218px;" onclick="showRMenu(this)">W12</div>
						    
						    <div id="w11" class='vlocationgreen ' style="left:640px;top:218px;" onclick="showRMenu(this)">W11</div>
						    <div id="w10" class='vlocationgreen ' style="left:695px;top:218px;" onclick="showRMenu(this)">W10</div>
						    <div id="w9" class='vlocationgreen ' style="left:750px;top:218px;" onclick="showRMenu(this)">W9</div>
						    <div id="w8" class='vlocationgreen ' style="left:805px;top:218px;" onclick="showRMenu(this)">W8</div>
						    <div id="w7" class='vlocationgreen ' style="left:860px;top:218px;" onclick="showRMenu(this)">W7</div>
						    <div id="w6" class='vlocationgreen ' style="left:915px;top:218px;" onclick="showRMenu(this)">W6</div>
						    <div id="w5" class='vlocationgreen ' style="left:970px;top:218px;" onclick="showRMenu(this)">W5</div>
						    <div id="w4" class='vlocationgreen ' style="left:1024px;top:218px;" onclick="showRMenu(this)">W4</div>
						    <div id="w3" class='vlocationgreen ' style="left:1079px;top:218px;" onclick="showRMenu(this)">W3</div>
						    <div id="w2" class='vlocationgreen ' style="left:1134px;top:218px;" onclick="showRMenu(this)">W2</div>
						    <div id="w1" class='vlocationgreen ' style="left:1189px;top:218px;" onclick="showRMenu(this)">上线</div>
						     
						    
						    <div id="w38" class='vlocationgreen ' style="left:315px;top:273px;" onclick="showRMenu(this)">返修下线2</div>
						    <div id="w37" class='vlocationgreen ' style="left:423px;top:273px;" onclick="showRMenu(this)">特性3</div>
						    <div id="w36" class='vlocationgreen ' style="left:533px;top:273px;" onclick="showRMenu(this)">特性2</div>
						    <div id="w35" class='vlocationgreen ' style="left:640px;top:273px;" onclick="showRMenu(this)">特性1</div>
						    <div id="w34" class='vlocationgreen ' style="left:750px;top:273px;" onclick="showRMenu(this)">返修下线1</div>
						     
						    <div id="w33" class='vlocationgreen ' style="left:860px;top:273px;" onclick="showRMenu(this)">极柱安装3</div>
						    <div id="w32" class='vlocationgreen ' style="left:968px;top:273px;" onclick="showRMenu(this)">极柱安装2</div>
						    <div id="w31" class='vlocationgreen ' style="left:1077px;top:273px;" onclick="showRMenu(this)">极柱安装1</div>
						    
						    
						    <div id="w82" class='vlocationgreen ' style="left:372px;top:378px;" onclick="showRMenu(this)">下线托盘2</div>
						    <div id="w81" class='vlocationgreen ' style="left:427px;top:378px;" onclick="showRMenu(this)">下线托盘1</div>
						    
						    <div id="w90" class='vlocationgreen ' style="left:694px;top:378px;" onclick="showRMenu(this)">一次耐压</div>
						    
						    <div id="w74" class='vlocationgreen' style="left:812px;top:380px;" onclick="showRMenu(this)">触臂车2</div>
						    <div id="w73" class='vlocationgreen' style="left:867px;top:380px;" onclick="showRMenu(this)">触臂车1</div>
						    
						     <div id="w75" class='vlocationgreen' style="left:323px;top:419px;" onclick="showRMenu(this)">木托位1</div>
						     <div id="w76" class='vlocationgreen' style="left:324px;top:473px;" onclick="showRMenu(this)">木托位2</div>
						   
						     <div id="w59" class='vlocationgreen' style="left:696px;top:473px;" onclick="showRMenu(this)">移载车</div>
						   
						     <div id="w58" class='vlocationgreen' style="left:808px;top:475px;" onclick="showRMenu(this)">触臂安装</div>
						    
						    <div id="w28" class='vlocationgreen' style="left:320px;top:533px;" onclick="showRMenu(this)">下线</div>
						    <div id="w27" class='vlocationgreen' style="left:378px;top:533px;" onclick="showRMenu(this)">终检</div>
						    <div id="w26" class='vlocationgreen' style="left:433px;top:533px;" onclick="showRMenu(this)">终检</div>
						    <div id="w25" class='vlocationgreen' style="left:487px;top:533px;" onclick="showRMenu(this)">二次耐压</div>
						    
						    
						    <div id="w23" class='vlocationgreen' style="left:587px;top:533px;" onclick="showRMenu(this)">W23</div>
						    <div id="w22" class='vlocationgreen' style="left:645px;top:533px;" onclick="showRMenu(this)">W22</div>
						    <div id="w21" class='vlocationgreen' style="left:698px;top:533px;" onclick="showRMenu(this)">W21</div>
						    <div id="w20" class='vlocationgreen' style="left:752px;top:533px;" onclick="showRMenu(this)">W20</div>
						    <div id="w19" class='vlocationgreen' style="left:809px;top:533px;" onclick="showRMenu(this)">W19</div>
						    <div id="w18" class='vlocationgreen' style="left:864px;top:533px;" onclick="showRMenu(this)">W18</div>
						   
						    <div id="w41" class='vlocationgreen' style="left:648px;top:589px;" onclick="showRMenu(this)">返修下线3</div>
						    <div id="w40" class='vlocationgreen' style="left:703px;top:589px;" onclick="showRMenu(this)">底盘车安装2</div>
						    <div id="w39" class='vlocationgreen' style="left:807px;top:589px;" onclick="showRMenu(this)">底盘车安装1</div>
						    
						    
						      <!--  <div id="agvdiv" class='vagvgreen'style="left:120px;top:196px;" onclick="showAgvMenu(this)">AGV快捷</div>
						       
						       <div id="w21" class='vlocationgreen 'style="left:518px;top:196px;" onclick="showRMenu(this)">21</div>
						       <div id="w23" class='vlocationgreen 'style="left:740px;top:196px;" onclick="showRMenu(this)">23</div>
						       <div id="w25" class='vlocationgreen 'style="left:847px;top:196px;" onclick="showRMenu(this)">25</div>
						       <div id="w27" class='vlocationgreen 'style="left:957px;top:196px;" onclick="showRMenu(this)">27</div>
						       <div id="w29" class='vlocationgreen 'style="left:1068px;top:196px;" onclick="showRMenu(this)">29</div>
						       <div id="w31" class='vlocationgreen 'style="left:1173px;top:196px;" onclick="showRMenu(this)">31</div>
						       <div id="w33" class='vlocationgreen 'style="left:1280px;top:196px;" onclick="showRMenu(this)">33</div>
						       <div id="w35" class='vlocationgreen 'style="left:1498px;top:196px;" onclick="showRMenu(this)">35</div>
						       
						       <div id="w37" class='vlocationgreen ' style="left:1610px;top:196px;" onclick="showRMenu(this)">37</div>
						       
						       <div id="w39" class='vlocationgreen ' style="left:2008px;top:196px;" onclick="showRMenu(this)">39</div>
						       <div id="w41" class='vlocationgreen ' style="left:2115px;top:196px;" onclick="showRMenu(this)">41</div>
						       <div id="w43" class='vlocationgreen ' style="left:2219px;top:196px;" onclick="showRMenu(this)">43</div>
						       <div id="w45" class='vlocationgreen ' style="left:2449px;top:196px;" onclick="showRMenu(this)">45</div>
						       
						       
						       <div id="w19" class='hlocationgreen ' style="left:160px;top:433px;" onclick="showRMenu(this)">19</div>
						       <div id="w17" class='hlocationgreen' style="left:160px;top:540px;" onclick="showRMenu(this)">17</div>
						     
						     
						       <div id="w15" class='hlocationgreen' style="left:78px;top:846px;" onclick="showRMenu(this)">15</div>
						       <div id="w13" class='hlocationgreen' style="left:78px;top:953px;" onclick="showRMenu(this)">13</div>
						       <div id="w11" class='hlocationgreen' style="left:78px;top:1060px;" onclick="showRMenu(this)">11</div>
						        <div id="w9" class='hlocationgreen' style="left:78px;top:1168px;" onclick="showRMenu(this)">9</div>
						       
						       <div id="w7" class='hlocationgreen' style="left:78px;top:1458px;" onclick="showRMenu(this)">7</div>
                               <div id="w5" class='hlocationgreen' style="left:78px;top:1564px;" onclick="showRMenu(this)">5</div>
						       <div id="w3" class='hlocationgreen' style="left:78px;top:1672px;" onclick="showRMenu(this)">3</div>
						       <div id="w1" class='hlocationgreen' style="left:78px;top:1782px;" onclick="showRMenu(this)">1</div>
						       
						       <div id="w161" class='hlocationgreen' style="left:490px;top:1814px;" onclick="showRMenu(this)">161</div>
						       <div id="w163" class='hlocationgreen' style="left:674px;top:1814px;" onclick="showRMenu(this)">163</div>
						       
						       <div id="w47" class='hlocationgreen' style="left:621px;top:598px;" onclick="showRMenu(this)">47</div> 
						       <div id="w49" class='hlocationgreen' style="left:809px;top:598px;" onclick="showRMenu(this)">49</div> 
						       <div id="w51" class='hlocationgreen' style="left:996px;top:598px;" onclick="showRMenu(this)">51</div> 
						       <div id="w53" class='hlocationgreen' style="left:1190px;top:598px;" onclick="showRMenu(this)">53</div> 
						       <div id="w55" class='hlocationgreen' style="left:1385px;top:598px;" onclick="showRMenu(this)">55</div>
						       <div id="w57" class='hlocationgreen' style="left:1663px;top:598px;" onclick="showRMenu(this)">57</div> 
						       <div id="w59" class='hlocationgreen' style="left:1850px;top:598px;" onclick="showRMenu(this)">59</div>
						       <div id="w61" class='hlocationgreen' style="left:2037px;top:598px;" onclick="showRMenu(this)">61</div>
						       <div id="w63" class='hlocationgreen' style="left:2225px;top:598px;" onclick="showRMenu(this)">63</div>
						       <div id="w65" class='hlocationgreen' style="left:2410px;top:598px;" onclick="showRMenu(this)">65</div>
						       
						       <div id="w67" class='hlocationgreen' style="left:621px;top:719px;" onclick="showRMenu(this)">67</div>
						       <div id="w69" class='hlocationgreen' style="left:809px;top:719px;" onclick="showRMenu(this)">69</div>
						       <div id="w71" class='hlocationgreen' style="left:996px;top:719px;" onclick="showRMenu(this)">71</div> 
						       <div id="w73" class='hlocationgreen' style="left:1190px;top:719px;" onclick="showRMenu(this)">73</div> 
						       <div id="w75" class='hlocationgreen' style="left:1385px;top:719px;" onclick="showRMenu(this)">75</div>
						       
						       <div id="w77" class='hlocationgreen' style="left:1663px;top:719px;" onclick="showRMenu(this)">77</div> 
						       <div id="w79" class='hlocationgreen' style="left:1850px;top:719px;" onclick="showRMenu(this)">79</div>
						       <div id="w81" class='hlocationgreen' style="left:2037px;top:719px;" onclick="showRMenu(this)">81</div>
						       <div id="w83" class='hlocationgreen' style="left:2225px;top:719px;" onclick="showRMenu(this)">83</div>
						       <div id="w85" class='hlocationgreen' style="left:2410px;top:719px;" onclick="showRMenu(this)">85</div>
						       
						       <div id="w87" class='hlocationgreen' style="left:541px;top:929px;" onclick="showRMenu(this)">87</div>
						       <div id="w89" class='hlocationgreen' style="left:729px;top:929px;" onclick="showRMenu(this)">89</div> 
						       <div id="w91" class='hlocationgreen' style="left:916px;top:929px;" onclick="showRMenu(this)">91</div>  
						       <div id="w93" class='hlocationgreen' style="left:1103px;top:929px;" onclick="showRMenu(this)">93</div>
						       <div id="w95" class='hlocationgreen' style="left:1290px;top:929px;" onclick="showRMenu(this)">95</div> 
						       <div id="w97" class='hlocationgreen' style="left:1476px;top:929px;" onclick="showRMenu(this)">97</div>
						       <div id="w99" class='hlocationgreen' style="left:1663px;top:929px;" onclick="showRMenu(this)">99</div>
						       <div id="w101" class='hlocationgreen' style="left:1850px;top:929px;" onclick="showRMenu(this)">101</div>
						       <div id="w103" class='hlocationgreen' style="left:2037px;top:929px;" onclick="showRMenu(this)">103</div>
						       <div id="w105" class='hlocationgreen' style="left:2225px;top:929px;" onclick="showRMenu(this)">105</div>
						       <div id="w107" class='hlocationgreen' style="left:2410px;top:929px;" onclick="showRMenu(this)">107</div>
						       
						       <div id="w109" class='hlocationgreen 'style="left:2771px;top:135px;" onclick="showRMenu(this)">109</div>
						       <div id="w111" class='hlocationgreen 'style="left:2990px;top:135px;" onclick="showRMenu(this)">111</div>
						      
						       <div id="w113" class='hlocationgreen 'style="left:2826px;top:385px;" onclick="showRMenu(this)">113</div>
						       <div id="w115" class='hlocationgreen 'style="left:3012px;top:385px;" onclick="showRMenu(this)">115</div>
						       <div id="w117" class='hlocationgreen 'style="left:3288px;top:385px;" onclick="showRMenu(this)">117</div>
						       <div id="w119" class='hlocationgreen 'style="left:3476px;top:385px;" onclick="showRMenu(this)">119</div>
						      
						       <div id="w121" class='hlocationgreen 'style="left:2821px;top:598px;" onclick="showRMenu(this)">121</div>
						       <div id="w123" class='hlocationgreen 'style="left:3007px;top:598px;" onclick="showRMenu(this)">123</div>
						       <div id="w125" class='hlocationgreen 'style="left:3288px;top:598px;" onclick="showRMenu(this)">125</div>
						       <div id="w127" class='hlocationgreen 'style="left:3476px;top:598px;" onclick="showRMenu(this)">127</div>
						       
						       <div id="w129" class='hlocationgreen 'style="left:2864px;top:719px;" onclick="showRMenu(this)">129</div>
						       <div id="w131" class='hlocationgreen 'style="left:3052px;top:719px;" onclick="showRMenu(this)">131</div>
						       <div id="w133" class='hlocationgreen 'style="left:3238px;top:719px;" onclick="showRMenu(this)">133</div>
						       <div id="w135" class='hlocationgreen 'style="left:3425px;top:719px;" onclick="showRMenu(this)">135</div>
						       
						       <div id="w137" class='hlocationgreen' style="left:2627px;top:929px;" onclick="showRMenu(this)">137</div>
						       <div id="w139" class='hlocationgreen' style="left:2862px;top:929px;" onclick="showRMenu(this)">139</div>
						       <div id="w141" class='hlocationgreen' style="left:3048px;top:929px;" onclick="showRMenu(this)">141</div>
						       
						       
						       <div id="w143" class='hlocationgreenlarger' style="left:530px;top:1060px;" onclick="showRMenu(this)">143</div>
						       <div id="w145" class='hlocationgreenlarger' style="left:735px;top:1060px;" onclick="showRMenu(this)">145</div>
						       <div id="w147" class='hlocationgreenlarger' style="left:1058px;top:1173px;" onclick="showRMenu(this)">147</div>
						       <div id="w149" class='hlocationgreenlarger' style="left:1276px;top:1173px;" onclick="showRMenu(this)">149</div>
						       
						       <div id="w151" class='hlocationgreenlarger' style="left:2732px;top:1173px;" onclick="showRMenu(this)">151</div>
						       <div id="w153" class='hlocationgreenlarger' style="left:2950px;top:1173px;" onclick="showRMenu(this)">153</div>
						       
						       <div id="w155" class='hlocationgreenlarger' style="left:2850px;top:1060px;" onclick="showRMenu(this)">155</div>
						       <div id="w157" class='hlocationgreenlarger' style="left:3055px;top:1060px;" onclick="showRMenu(this)">157</div>
						       
						       <div id="w1093" class='hlocationgreen' style="left:655px;top:1429px;" onclick="showRMenu(this)" >1093</div>
						       <div id="w1095" class='hlocationgreen' style="left:655px;top:1553px;" onclick="showRMenu(this)">1095</div>
						       
						       <div id="w1099" class='hlocationgreenlarger' style="left:3210px;top:1350px;" onclick="showRMenu(this)">1099</div>
						       <div id="w1101" class='vlocationgreen ' style="left:3080px;top:1480px;" onclick="showRMenu(this)">1101</div>
						       
						       <div id="w165" class='vlocationgreen 'style="left:130px;top:1958px;" onclick="showRMenu(this)">165</div>
						       <div id="w167" class='vlocationgreen 'style="left:238px;top:1958px;" onclick="showRMenu(this)">167</div>
						       
						        <div id="w2001" class='vlocationgreen 'style="left:346px;top:1956px;" onclick="showAirMenu(this)">2001</div>
						        <div id="w2002" class='vlocationgreen 'style="left:447px;top:1956px;" onclick="showAirMenu(this)">2002</div>
						       
						       <div id="w169" class='vlocationgreen 'style="left:553px;top:1956px;" onclick="showRMenu(this)">169</div>
						       <div id="w171" class='vlocationgreen 'style="left:653px;top:1954px;" onclick="showRMenu(this)">171</div> -->
						    </div> 
						  
						</div>
						
						  
		       </div>
		  </div>
	</div>
 </div>
 
 <div id="rMenu" class="dropdown"> 
		   <div class="border ">

		        <ul class="dropdown-menu flowmenudiv-nomargin">	
		        <li id="carDetailmenu" onclick='getMaterialCarInfo()' ><a href="#">查看料车详情</a></li>
				<li id="rfidMenu" onclick='setWorkstationRFID()' ><a href="#">设置料车RFID</a></li> 
				<li id="rfidMoveMenuTo" onclick='clearStationRFID()' ><a href="#">清空库位上的料车</a></li>
				
				<li id="rfidMoveMenuFrom" onclick='moveCarRFIDFrom()' ><a href="#">从这里移出料车</a></li>
				<li id="rfidMoveMenuTo" onclick='moveCarRFIDTo()' ><a href="#">移动料车到这里</a></li>
				
				
				<li id="agvMoveMenuTo" onclick='moveAgvTo()' ><a href="#">AGV空载到达该库位</a></li>
				
				<li id="enableWloactionMenu" onclick='activeWorkstation(0)' ><a href="#">库位启用</a></li>
				<li id="disenableWloactionMenu" onclick='activeWorkstation(-1)' ><a href="#">库位禁用</a></li>
			    </ul>
		   </div> 
           <div class="out"> 
            <div class="in"></div> 
           </div> 
</div> 

<div id="edit_productlineWorkstation_dialog" class="hide widget-main" >
      <div class='input-group' style='margin:8px'>
								<label for="carSnId" class="input-group-text ems-input-label">
								  料车编码:</label>

								
									
										<input type="text"  id='carSnId'   class="form-control "  />
										
									</span>
								</div>
								<br/>
								<br/>
								<div class="col-xs-10 col-sm-5 " style='text-align:center'>
										        <button id='saveCarRFIDBtn' type="button"   class=" btn btn-sm btn-primary" id="saveBtn">
															保存
															<i class="icon-ok bigger-110"></i>
												</button>		

											     
									      	
									      
									             <div id='messageDiv'></div>
												
										   </div>
								
		</div>
 </div>
 
<div id="confirmMove_dialog"  class="hide clearfix form-actions" >
        <table width="90%"><tr>
               <td width="50%" align="center"><button id="confirmMoveBtn" class=" btn btn-sm btn-primary" >确定移动</button></td>
               
               <td width="50%" align="center"><button id="cancelMoveBtn" class=" btn btn-sm" >取消移动</button></td>
               </tr>
         </table>
   </div>
 <div id="confirmAgvMove_dialog"  class="hide clearfix form-actions col-sm-6" >
        <table class="col-sm-6"><tr>
               <td class="col-sm-3" align="center"><button id="confirmAgvMoveBtn" class=" btn btn-sm btn-primary" >确定移动</button></td>
               
               <td class="col-sm-3" align="center"><button id="cancelAgvMoveBtn" class=" btn btn-sm" >取消移动</button></td>
               </tr>
         </table>
   </div>  
 <div id="carinfo_div"  class="hide clearfix form-actions" >
 </div>
 
 <div id="clearStationRFID_dialog"  class="hide clearfix form-actions" >
        <table width="90%"><tr>
               <td width="50%" align="center"><button id="confirmClearRFIDBtn" class=" btn btn-sm btn-primary" >确定清空</button></td>
               
               
               </tr>
         </table>
   </div>
   
   
   <div id="agvMenu" class="dropdown"> 
		   <div class="border ">

		        <ul class="dropdown-menu flowmenudiv-nomargin">
				<li id="showAgvStatusMenu" onclick='openAgvInfo()' ><a href="#">AGV详情</a></li> 
				<li id="showAgvStatusMenu" onclick='openRouteToCharge()' ><a href="#">去充电</a></li>
				
			    </ul>
		   </div> 
           <div class="out"> 
            <div class="in"></div> 
           </div> 
           
</div> 


 <div id="confirmAirMove_dialog"  class="hide clearfix form-actions col-sm-6" >
        <table class="col-sm-6"><tr>
               <td class="col-sm-3" align="center"><button id="confirmAirMoveBtn" class=" btn btn-sm btn-primary" >确定推进</button></td>
               
               <td class="col-sm-3" align="center"><button id="cancelAirMoveBtn" class=" btn btn-sm" >取消推进</button></td>
               </tr>
         </table>
   </div> 
 <div id="airMenu" class="dropdown"> 
		   <div class="border ">

		        <ul class="dropdown-menu flowmenudiv-nomargin">
				<li id="showAgvStatusMenu" onclick='airMove()' ><a href="#">气缸推进</a></li> 
			    </ul>
		   </div> 
           <div class="out"> 
            <div class="in"></div> 
           </div> 
           
</div> 


<%@include file="agvmanWlocationInfo.jsp"%> 
<%@include file="agvmanAgvMoveMaterialCar.jsp"%> 
<%@include file="agvmanAgvMoveWithoutCar.jsp"%> 
<%@include file="agvmanAgvInfo.jsp"%> 
<%@include file="agvmanMaterialCarInfo.jsp"%> 
<%@include file="agvmanMaterialCarRFID.jsp"%> 
<%@include file="agvmanAirMove.jsp"%> 

</body>
<script>

$(function(){
	  
	  rMenu = $("#rMenu");
	  getMonitor();
	});
//setInterval("getMonitor()",60000); //60刷新一次
function getMonitor(){
	getWlocationStatus();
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
function onBodyMouseDown(event){
	if (!(event.target.id == "rMenu" || $(event.target).parents("#rMenu").length>0)) {
		rMenu.css({"visibility" : "hidden"});
	}
	if (!(event.target.id == "agvMenu" || $(event.target).parents("#agvMenu").length>0)) {
		$("#agvMenu").css({"visibility" : "hidden"});
	}
	
	if (!(event.target.id == "airMenu" || $(event.target).parents("#airMenu").length>0)) {
		$("#airMenu").css({"visibility" : "hidden"});
	}
}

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