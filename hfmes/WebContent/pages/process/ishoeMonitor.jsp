<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta name="viewport" content="width=device-width,initial-scale=1" />
<script src="<%=request.getContextPath()%>/external/jquery/jquery-1.11.0.js"></script>  
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/ems.css"> 
<link rel="stylesheet" href="<%=request.getContextPath()%>/external/bootstrap/css/bootstrap.min.css">  
<script src="<%=request.getContextPath()%>/external/bootstrap/js/bootstrap.min.js"></script>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<title>产线工位实景</title>

<style  type="text/css">

/****荧幕自适应*****/
body,html{height: 100%;width:100%; 
    text-align: center;
    background: #e0e0e0;
}


#centerDiv1 {text-align: center;  position:fixed;left:20%;top:20%; 
      height: 800px;width:600px ;overflow:hidden;
      
       background-position: center;img{ 
     max-width:800px;_width:expression(this.width > 800px ? "800px" : this.width) ;
     max-height:465px;_width:expression(this.height > 465px ? "465px" : this.height) 
  };
  background-image:url('<%=request.getContextPath()%>/images/ishoeline3.png') 
   }
}

#centerDiv {text-align: center;  
  };
  background-image:url('<%=request.getContextPath()%>/images/ishoeline4.png') 
   }
}
.dataList{
  text-align:left;
}
.dataRecord{
  text-align:left;
  background: #e0e0e0;
  
}
.dataRecordCenter{
  text-align:center;
  background: #e0e0e0;
}

.dataRecordRight{
  text-align:right;
  background: #e0e0e0;
}
.headLine{ text-align:left;}
.apptitle{
    float: center;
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

.itable>thead>tr>th, .itable>tbody>tr>th, .itable>tfoot>tr>th, .itable>thead>tr>td, .itable>tbody>tr>td, .itable>tfoot>tr>td {
    padding: 2px !important;
    line-height: 1.428571429;
    vertical-align: top;
    border-top: 1px solid #ddd;
}
.deviceLabel{
    float: left;
	font-size: 5px;
	width:120px;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	
	color: #000000;
	font-family: arial;
	font-weight:normal;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

.deviceMoreLabel{
    float: left;
	font-size: 5px;
	width:140px;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	
	color: #000000;
	font-family: arial;
	font-weight:normal;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
	text-align: left;
}

.deviceWarnLabel{
    float: left;
	font-size: 5px;
	width:120px;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #FFFF00;
	color: #000000;
	font-family: arial;
	font-weight:normal;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

.deviceFaultLabel{
    float: left;
	font-size: 5px;
	width:120px;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #ee0000;
	color: #ffffff;
	font-family: arial;
	font-weight:normal;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}




.deviceLabelCenter{
    float: center;
	font-size: 2px;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	
	color: #000000;
	font-family: arial;
	font-weight:normal;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}
.valueLable {
	float: left;
	width: 80.5px;
	height: 50px;
	border: 1px solid #F0F8FF;
	font-size: 10pt;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #4682B4;
	color: #FFFFFF;
	font-family: Helvetica;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

.ovenDeviceLabel{
    float: left;
    width:125px;
    height:70px;
	font-size: 5px;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	
	color: #000000;
	font-family: arial;
	font-weight:normal;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

.ovenDeviceLabelRight{
    float: left;
    width:125px;
	font-size: 5px;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	
	color: #000000;
	font-family: arial;
	font-weight:normal;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}


.ovenValueLable {
	float: left;
	width: 40px;	
	height: 30px;
	border: 1px solid #F0F8FF;
	font-size: 5px;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #4682B4;
	color: #FFFFFF;
	font-family: Helvetica;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}
.statusLable {
	float: left;
	
	height: 20px;
	border: 1px solid #F0F8FF;
	font-size: 10pt;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #c0c0co;
	color: #000000;
	font-family: arial;
	font-weight:normal;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

.statusFaultLable {
	float: left;
	width: 80.5px;
	height: 20px;
	border: 1px solid #F0F8FF;
	font-size: 10pt;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #ee0000;
	color: #ffffff;
	font-family: arial;
	font-weight:normal;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}

#outer[id] {display: table; position: static;}
#outer[id] {display: table; position: static;}
#middle {position: absolute; top: 50%;text-align:center;} /* for explorer only*/
#middle[id] {display: table-cell; vertical-align: middle; position: static;}

.wrap {
	margin: 15px 30px 0 100px;
	width: 1390px;
	height: 200px;
}
.gohome{
    height: 200px; border: 1px solid green; 
			background: #4682B4; font-family: 黑体; 
			color: #FFFFFF; filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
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


.ovenValueTable{
   border-collapse:   separate;  
    border-spacing:   1px; 
}
.warnhead{
  font-size: 5px;
   background: #d9d9d9;
}
.faulthead{
  font-size: 5px;
   background: #d9d9d9;
}
.warnMessage{
   font-size: 5px;
   background: #e8e8e8;
}
.faultMessage{
   font-size: 5px;
   background: #e8e8e8;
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
<body >
    <table width='100%'><tr width='100%'>
    <td width='15%' align='center'><image src="<%=request.getContextPath()%>/assets/images/<spring:message code="provider.icon"/>" width="111px" height="30x" /></td>
    <td width='76%'><label  class='apptitle'>智能制鞋生产线监控</label></td>
    <td width='8%'><a href='<%=request.getContextPath()%>/pages/index.jsp' class='gohome '>返回上页</a></td>
    
    </tr></table> 
    <table  class='table'>
    <tr>
       <td>
		   <div id='dataDiv1' class='dataList col-sm-12'>
		        <table class='table table-striped itable'>
			    <tr><td><div class='dataRecord'><table>
			                <tr><td>
			                    <label id='G01001' class='deviceLabel'>鞋底喷照射剂工作站1</label>
			                 </td></tr>
			                 <tr><td><label id='IRSI_RB1_STATUS' class='statusLable'></td></tr>
			                 </table></div></td>
			                 <td><label id='IRSI_RB1_OUTPUT' class='valueLable'></label></td></tr>
			    		    
			    <tr><td><div class='dataRecord'><table><tr><td><label id="G01002" class='deviceLabel'>鞋底喷照射剂工作站2</label></td></tr><tr><td><label id='IRSI_RB2_STATUS' class='statusLable'></td></tr></table></div></td><td><label id='IRSI_RB2_OUTPUT' class='valueLable'></label></div></td></tr>
			    <tr><td ><div class='dataRecord'><label id='G01003' class='ovenDeviceLabel'>烘箱1</label>
			         </div></td><td>
			                       <table width='80.5px' class='ovenValueTable'>
			                            <tr><td>
			                              <label id='IRSI_OVEN01_TEMP' class='ovenValueLable'></label>
			                               <label id='IRSI_OVEN01_Ia' class='ovenValueLable'></label>
			                            </td></tr>
			                           <tr><td>
			                             <label id='IRSI_OVEN01_P' class='ovenValueLable'></label>
			                             <label id='IRSI_OVEN01_Uab' class='ovenValueLable'></label>
			                         </td></tr>
			                       </table>
			                       
			                        
			                       </div></td></tr>		
			    <tr><td><div class='dataRecord'>
			            <table><tr><td><label id='G01005' class='deviceLabel'>鞋底喷照射剂工作站3</label></td></tr>
			               <tr><td><label id='IRSI_RB3_STATUS' class='statusLable'></td></tr></table></div></td><td> <label id='IRSI_RB3_OUTPUT' class='valueLable'></label></div></td></tr>	
			    <tr><td ><div class='dataRecord'><label id='G01007' class='ovenDeviceLabel'>烘箱2</label>
			        </div></td><td>
			                         <table width='80.5px' class='ovenValueTable'>
			                            <tr><td>
			                             <label id='IRSI_OVEN02_TEMP' class='ovenValueLable'></label>
			                             <label id='IRSI_OVEN02_Ia' class='ovenValueLable'></label>
			                            </td></tr>
			                           <tr><td>
			                              <label id='IRSI_OVEN02_P' class='ovenValueLable'></label>
			                         <label id='IRSI_OVEN02_Uab' class='ovenValueLable'></label>
			                         </td></tr>
			                       </table>
			                        </div></td></tr>	
			    <tr><td><div class='dataRecord'><label id='G02001' class='deviceLabel'>UV照射机</label></div>
			                  </td><td>     
			                         <table width='80.5px' class='ovenValueTable'>
			                            <tr><td>
			                             <label id='towait' class='ovenValueLable'></label>
			                             <label id='UVIS_Ia' class='ovenValueLable'></label>
			                            </td></tr>
			                           <tr><td>
			                              <label id='UVIS_P' class='ovenValueLable'></label>
			                         <label id='UVIS_Uab' class='ovenValueLable'></label>
			                         </td></tr>
			                       </table>
			                  </td></tr>	
			    <tr><td><div class='dataRecord'><table><tr><td><label id='G01006' class='deviceLabel'>鞋底喷照射剂工作站4</label></td></tr><tr><td><label id='IRSI_RB4_STATUS' class='statusLable'></td></tr></table> </div></td><td><label id='IRSI_RB4_OUTPUT' class='valueLable'></label></div></td></tr>	
			    <tr><td><div class='dataRecord'><table><tr><td><label id='G05003' class='deviceLabel'>激光切割下料装置</label></td></tr><tr><td><label id='ABS_STATUS' class='statusLable'></td></tr></table></div></td><td> <label id='ABS_OUTPUT' class='valueLable'></label></div></td></tr>	
			    <tr><td><div class='dataRecord'><table><tr><td><label id='G06001' class='deviceLabel'>智能标记印线机</label></td></tr><tr><td><label id='ILP_STATUS' class='statusLable'></td></tr></table></div></td><td><label id='ILP_OUTPUT' class='valueLable'></label></div></td></tr>	
			    <tr><td><div class='dataRecord'><table><tr><td><label id='G06002' class='deviceLabel'>印线下料装置</label></td></tr><tr><td><label id='ILP_BLANKING_STATUS' class='statusLable'></td></tr></table> </div></td><td><label id='ILP_BLANKING_OUTPUT' class='valueLable'></label></div></td></tr>	
			    </table>
		    </div>
	       </td>
	       <td>
           <div id='centerDiv'>
                 <table >
                    <tr ><td colspan='3' align='center'><img src="<%=request.getContextPath()%>/images/ishoeline6.png" width='800pt' ></td></tr>
                    <tr><td  width='33%'><div class='dataRecordCenter'><table><tr><td><label id='G14001' class='deviceMoreLabel'>机器人脱楦搬运工作站&nbsp;</label></td></tr><tr><td><label id='IRLS_RB_STATUS' class='statusLable'></td></tr></table><label id='IRLS_RB_OUTPUT' class='valueLable'></label></td>
                        <td  width='33%'><div class='dataRecordCenter'><table><tr><td><label id='G13001' class='deviceMoreLabel'>冷冻机&nbsp;</label></td></tr><tr><td><label id='' class='statusLable'></td></tr></table></div> <label id='towait' class='valueLable'></label></td>
                        <td  width='33%'><div class='dataRecordCenter'><table><tr><td><label id='G12001' class='deviceMoreLabel'>机器人压底搬运工作站&nbsp;</label></td></tr><tr><td><label id='PBI_RB_STATUS' class='statusLable'></td></tr></table></div> <label id='IRSP_RB_OUTPUT' class='valueLable'></label></td>
                    </tr>
                    <tr><td colspan='3' align='center'>
                         
                          <div class="row" id='messageDiv'>
							  <div class="col-xs-8 col-md-6">
							     <table id='warnningTable' class='table'>
							     <tr><td class='warnhead'>报警</td></tr>
							     </table>
							  </div>
							  <div class="col-xs-8 col-md-6">
							      <table id='faultTable'  class='table'>
							       <tr><td class='faulthead'>故障</td></tr>
							      </table> 
							  </div>
							</div>
							
                        </td>
                    </tr>
                   
                 </table>
                 
                 
            </div> 
           </td>
           <td>        
			    <div id='dataDiv2' class='dataList col-sm-12'>
			           <table class='table table-striped itable'>
			            <tr><td><div class='dataRecord'><table><tr><td><label id='G07006' class='deviceLabel'>视觉补强喷胶机</label></td></tr><tr><td><label id='' class='statusLable'></label></td></tr></table></div></td><td> <label id='VSC_SGM_OUTPUT' class='valueLable'></label></td></tr>
			            <tr><td><div class='dataRecord'><table><tr><td><label id='G09001' class='deviceLabel'>鞋底喷处理剂工作站</label></td></tr><tr><td><label id='IASS_RB1_STATUS' class='statusLable'></label></td></tr></table></div></td><td> <label id='IASS_RB1_OUTPUT' class='valueLable'></label></td></tr>
			            <tr><td><div class='dataRecord'><label id='G09002' class='ovenDeviceLabel'>鞋底烘箱</label>
			                    </div></td><td>
			                                <table width='80.5px' class='ovenValueTable'>
						                            <tr><td>
						                            <label id='IASS_OVEN_TEMP' class='ovenValueLable'></label>
			                                        <label id='IASS_OVEN_Ia' class='ovenValueLable'></label>
						                            </td></tr>
						                           <tr><td>
						                             <label id='IASS_OVEN_P' class='ovenValueLable'></label>
			                                         <label id='IASS_OVEN_Uab' class='ovenValueLable'></label>
						                         </td></tr>
			                               </table>
			                       
			                                 
			                                 
			                                </div></td></tr>
			            <tr><td><div class='dataRecord'><table><tr><td><label id='G09003' class='deviceLabel'>鞋底喷胶工作站</label></td></tr><tr><td><label id='IASS_RB2_STATUS' class='statusLable'></label> </td></tr></table> </div></td><td><label id='IASS_RB2_OUTPUT' class='valueLable'></label></td></tr>
			            <tr><td><div class='dataRecord'><table><tr><td><label id='G10001' class='deviceLabel'>鞋面喷处理剂工作站</label></td></tr><tr><td><label id='IASV_RB1_STATUS' class='statusLable'></label></td></tr></table></div></td><td> <label id='IASV_RB1_OUTPUT' class='valueLable'></label></td></tr>
			            
			            <tr><td ><div class='dataRecord'>
			                      <label id='G10002' class='ovenDeviceLabel'>鞋面烘箱</label>
			                     </div></td><td>
			                     
			                      
			                       <table width='80.5px' class='ovenValueTable'>
						                            <tr><td>
						                             <label id='IASV_OVEN_TEMP' class='ovenValueLable'></label>
			                                         <label id='IASV_OVEN_Ia' class='ovenValueLable'></label>
						                            </td></tr>
						                           <tr><td>
						                              <label id='IASV_OVEN_P' class='ovenValueLable'></label>
			                                          <label id='IASV_OVEN_Uab' class='ovenValueLable'></label>
						                         </td></tr>
			                               </table>
			                      </div></td></tr>	
			            <tr><td><div class='dataRecord'><table><tr><td><label id='G10003' class='deviceLabel'>鞋面喷胶工作站</label></td></tr><tr><td><label id='IASV_RB2_STATUS' class='statusLable'></label></td></tr></table></div></td><td> <label id='IASV_RB2_OUTPUT' class='valueLable'></label></td></tr>
			            <tr><td><div class='dataRecord'>
			                       <label id='G11001' class='ovenDeviceLabel'>双层烤箱</label>
			                       </div></td><td>
			                      <table width='80.5px' class='ovenValueTable'>
						                            <tr><td>
						                            <label id='DS_OVEN_TEMP' class='ovenValueLable'></label>
			                                        <label id='DS_OVEN_Ia' class='ovenValueLable'></label>
						                            </td></tr>
						                           <tr><td>
						                             <label id='DS_OVEN_P' class='ovenValueLable'></label>
			                                         <label id='DS_OVEN_Uab' class='ovenValueLable'></label>
						                         </td></tr>
			                               </table>
			            </div></td></tr>
			           
			            
			           </table> 		
			    </div>
		    </td>
         </tr>
   </table>
  <!--  <table >
   <tr>
     <td>
        <table id='alarmTable' class='table'>
          <tr>
	          <td>&nbsp;&nbsp;</td>
	          <td>报警</td>
          </tr>
        </table>
     </td>
     <td>
         <table id='troubleTable' class='table'>
          <tr>
	          <td>&nbsp;&nbsp;</td>
	          <td>故障</td>
          </tr>
        </table>
     </td>
   </tr>
   </table> -->
</body>




<script type="text/javascript">
$(document).ready(function(){
	getProductList();
	getStatusList();
	getWarnList();
	getFaultList();
	getOvenList();
});


/***产量数据， 1次/60秒读取***/
setInterval("getProductList()",60000);
/***状态数据***/
setInterval("getStatusList()",60000);
/****报警数据***/
setInterval("getWarnList()",30000);
/****获取故障***/
 
setInterval("getFaultList()",30000);
/****获取烘箱数据***/
setInterval("getOvenList()",70000);


</script>

<script type="text/javascript">

var deviceCodes = new Array("G01001","G01002","G01003","G01004","G01005","G01006","G01007","G02001","G03001",
		                    "G04001","G04002","G04003","G05001","G05002","G05003","G06001","G06002","G07001",
		                    "G07002","G07003","G07004","G07005","G07006","G07007","G07008","G07009","G08001",
		                    "G08002","G08003","G08004","G08005","G09001","G09002","G09003","G09004","G10001",
		                    "G10002","G10003","G11001","G11002","G12001","G12002","G13001","G14001","G14002",
		                    "G15001","G15002","G16001");




function getProductList(){
	var  formdata = new FormData();
	var actionUrl= "<%=request.getContextPath()%>/process/getAllProductDataLatest.ad";
	jQuery.ajax( {  
	type:"POST",
	url : actionUrl,  
	data : formdata , /*formdata,*/  
	user : "json",  
	cache : false,  
	processData : false,
	contentType : false,  
	error : function() {  				              
	   // Message.showWarning("操作不成功！");
	},  
	success : function(data) {
		//Message.showWarning(data);
		var list = JSON.parse(data);
		//var W1;
		
		//Message.showWarning(list.length);
		for(i=0;i<list.length;i++){
			
	        var deviceCode= list[i].deviceCode;
	        var parameterCode= list[i].parameterCode;
	        var digitalValue=list[i].digitalValue;
			$('#'+parameterCode).html(digitalValue+" PC");
	   }                                           
	}
	});
	}
function getStatusList(){
	var  formdata = new FormData();
	var actionUrl= "<%=request.getContextPath()%>/process/getAllStatusDataLatest.ad";
	jQuery.ajax( {  
	type:"POST",
	url : actionUrl,  
	data : formdata , /*formdata,*/  
	user : "json",  
	cache : false,  
	processData : false,
	contentType : false,  
	error : function() {  				              
	   // Message.showWarning("操作不成功！");
	},  
	success : function(data) {
		//Message.showWarning(data);
		var list = JSON.parse(data);
		//var W1;
		
		//Message.showWarning(list.length);
		for(i=0;i<list.length;i++){
			
	        var deviceCode= list[i].deviceCode;
	        var parameterCode= list[i].parameterCode;
	        var digitalValue=list[i].digitalValue;
	        var status= list[i].status;
	        //Message.showWarning(parameterCode+","+status);
			$('#'+parameterCode).html(status);
	   }                                           
	}
	});
	}	
	
	
	
function getWarnList(){
	var  formdata = new FormData();
	var actionUrl= "<%=request.getContextPath()%>/process/getAllWarnDataLatest.ad";
	jQuery.ajax( {  
	type:"POST",
	url : actionUrl,  
	data : formdata , /*formdata,*/  
	user : "json",  
	cache : false,  
	processData : false,
	contentType : false,  
	error : function() {  				              
	   // Message.showWarning("操作不成功！");
	},  
	success : function(data) {
		//Message.showWarning(data);
		var list = JSON.parse(data);
		//var W1;
		
		//Message.showWarning(list.length);
		for(i=0;i<deviceCodes.length;i++){
			$('#'+deviceCodes[i]).attr("class","deviceLabel");
		}
		
		$('#G01003').attr("class","ovenDeviceLabel");
		$('#G01007').attr("class","ovenDeviceLabel");
		
		$('#G14001').attr('class','deviceMoreLabel');
		$('#G12001').attr('class','deviceMoreLabel');
		$("#warnningTable tr:gt(0)").remove();
		for(i=0;i<list.length;i++){
			
	        var deviceCode= list[i].deviceCode;
	        var parameterCode= list[i].parameterCode;
	        var digitalValue=list[i].digitalValue;
	        var status= list[i].status;
	        //$('#'+deviceCode).css("background","yellow");
	        $('#'+deviceCode).attr("class","deviceWarnLabel");
	        newRow="<tr><td class='warnMessage'>"+$('#'+deviceCode).text()+","+status+"</td></tr>";
	        $('#warnningTable').append(newRow);
	   } 
		
	}
	});
	}	
	

	
function getFaultList(){
	var  formdata = new FormData();
	var actionUrl= "<%=request.getContextPath()%>/process/getAllFaultDataLatest.ad";
	jQuery.ajax( {  
	type:"POST",
	url : actionUrl,  
	data : formdata , /*formdata,*/  
	user : "json",  
	cache : false,  
	processData : false,
	contentType : false,  
	error : function() {  				              
	   // Message.showWarning("操作不成功！");
	},  
	success : function(data) {
		//Message.showWarning(data);
		var list = JSON.parse(data);
		//var W1;
		
		//Message.showWarning(list.length);
		for(i=0;i<deviceCodes.length;i++){
			$('#'+deviceCodes[i]).attr("class","deviceLabel");
		}
		$('#G01003').attr("class","ovenDeviceLabel");
		$('#G01007').attr("class","ovenDeviceLabel");
		
		$('#G14001').attr('class','deviceMoreLabel');
		$('#G12001').attr('class','deviceMoreLabel');
		$("#faultTable tr:gt(0)").remove();
		for(i=0;i<list.length;i++){
			
	        var deviceCode= list[i].deviceCode;
	        var parameterCode= list[i].parameterCode;
	        var digitalValue=list[i].digitalValue;
	        var status= list[i].status;
	        //$('#'+deviceCode).css("background","yellow");
	        $('#'+deviceCode).attr("class","deviceFaultLabel");
	        newRow="<tr><td class='faultMessage'>"+$('#'+deviceCode).text()+","+status+"</td></tr>";
	        $('#faultTable').append(newRow);
			
	   }                                           
	}
	});
	}	
	
	
function getOvenList(){
	var  formdata = new FormData();
	var actionUrl= "<%=request.getContextPath()%>/process/getAllOvensLatest.ad";
	jQuery.ajax( {  
	type:"POST",
	url : actionUrl,  
	data : formdata , /*formdata,*/  
	user : "json",  
	cache : false,  
	processData : false,
	contentType : false,  
	error : function() {  				              
	   // Message.showWarning("操作不成功！");
	},  
	success : function(data) {
		//Message.showWarning(data);
		var list = JSON.parse(data);
		//var W1;
		
		//Message.showWarning(list.length);
		for(i=0;i<list.length;i++){
			
	        var deviceCode= list[i].deviceCode;
	        var parameterCode= list[i].parameterCode;
	        var digitalValue=list[i].digitalValue;
	        if(parameterCode.indexOf('TEMP')>0){$('#'+parameterCode).html(digitalValue+"℃");}
	        
	        if(parameterCode.indexOf('Ia')>0){$('#'+parameterCode).html(digitalValue+"A");}
	        
	        if(parameterCode.indexOf('_P')>0){$('#'+parameterCode).html(digitalValue+"KWh");}
	        
	        if(parameterCode.indexOf('_Uab')>0){$('#'+parameterCode).html(digitalValue+"V");}
			//$('#'+parameterCode).html(digitalValue);
	   }                                           
	}
	});
	}
	
</script>
</html>