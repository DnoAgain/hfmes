<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
     <%@include file="/common/bootstrapinit.jsp"%> 

    
    <!-- icheck  -->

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
 <script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
	 $('#device_menu_group').addClass('open');
	 $('#device_menu_group').addClass('active');
 	 $('#online_check_menu_item').addClass('active');
 }); 
 </script>
 
  <%-- <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/Highcharts-4.1.5/jquery-1.8.3.min.js"></script>
  <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/Highcharts-4.1.5/highcharts.js"></script> --%>
  

  <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/Highcharts-4.2.4/js/highcharts.js"></script> 
 <!--  <script type="text/javascript" src="http://cdn.hcharts.cn/highcharts/exporting.js"></script> -->
  <script>
  $(function () {                                                                     
	    $(document).ready(function() {                                                  
	        Highcharts.setOptions({                                                     
	            global: {                                                               
	                useUTC: false                                                       
	            }                                                                       
	        });                                                                         
	                                                                                    
	        var chart;                                                                  
	        $('#container').highcharts({                                                
	            chart: {                                                                
	                type: 'spline',                                                     
	                animation: Highcharts.svg, // don't animate in old IE               
	                marginRight: 10,                                                    
	                events: {                                                           
	                    load: function() {                                              
	                                                                                    
	                        // set up the updating of the chart each second             
	                        var series = this.series[0];                                
	                        setInterval(function() {                                    
	                            var x = (new Date()).getTime(), // current time         
	                                y = Math.random();               
	                            if(y>0.8) {
	                            	 Point(x,y).Color='#FF0033';
	                            	  Point(x,y).setColor='#FF0033'; }          
	                             series.addPoint([x, y], true, true);                     
	                        }, 1000);  
	                        
	                    }                                                               
	                }                                                                   
	            }, 
	            exporting:false,
		        
		        credits:{
		            enabled:false 
		       },
	            title: {                                                                
	                text: '排风压力偏差'                                            
	            },                                                                      
	            xAxis: {                                                                
	                type: 'datetime',                                                   
	                tickPixelInterval: 150                                              
	            },                                                                      
	            yAxis: {                                                                
	                title: {                                                            
	                    text: 'Value'                                                   
	                },                                                                  
	                plotLines: [{                                                       
	                    value: 0,                                                       
	                    width: 1,                                                       
	                    color: '#808080'                                                
	                }]                                                                  
	            },                                                                      
	            tooltip: {                                                              
	                formatter: function() {                                             
	                        return '<b>'+ this.series.name +'</b><br/>'+                
	                        Highcharts.dateFormat('%Y-%m-%d %H:%M:%S', this.x) +'<br/>'+
	                        Highcharts.numberFormat(this.y, 2);                         
	                }                                                                   
	            },                                                                      
	            legend: {                                                               
	                enabled: false                                                      
	            },                                                                      
	            exporting: {                                                            
	                enabled: false                                                      
	            },                                                                      
	            series: [{                                                              
	                name: 'Random data',                                                
	                data: (function() {                                                 
	                    // generate an array of random data                             
	                    var data = [],                                                  
	                        time = (new Date()).getTime(),                              
	                        i;                                                          
	                                                                                    
	                    for (i = -19; i <= 0; i++) {                                    
	                        data.push({                                                 
	                            x: time + i * 1000,                                     
	                            y: Math.random()  
	                             
	                            	
	                        });                                                         
	                    }                                                               
	                    return data;                                                    
	                })()                                                                
	            }]                                                                      
	        });                                                                         
	    });                                                                             
	                                                                                    
	});                                                                                 		
  </script>
 
 
</head>
<body>
  <!-- 顶部条 -->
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

		         <div class="row">		            
						<div class="row"><!-- 开始 -->
						    <div class="col-xs-12">
						           <!-- -开始填写页面 -->
						            <div id="container" style="min-width:700px;height:400px"></div>
								   
						           <!-- 填写页面结束 -->
						    </div>
						  
						</div>
						
						  <div id='test'>
						                <div id='dialoglist'>
						                        
						                          
                                                 <div   id="upload_dialog"  class="hide" >
                                                       <!-- <form id=‘uploadform' method="post"  enctype="multipart/form-data">-->
                                                          <!--  <input   type="file" id='uploadfile' name="file"  />-->                                                           
                                                          <!--  <input type='submit' id='uploadFileBtn' value='上传'  class='btn btn-purple btn-sm' /> -->
                                                          <span class="btn btn-success">
                                                              <i class="glyphicon glyphicon-plus"></i>
                                                                  <span><spring:message code='add.file.btn'/></span>
                                                               <input type="file" id='nextAddFiles' name="file"  multiple="multiple"  class='ems-fileinput-button' >
                                                           </span>                                                           
                                                           <button id='uploadFileBtn'   class='btn btn-primary' ><i class="glyphicon glyphicon-upload"></i><spring:message code="upload.title"/></button>
                                                           <div>
                                                           <span><spring:message code='files.toupload'/> </span>
                                                           <select class="form-control" id="selectedFileList" multiple>																																
															</select>
                                                           </div>
                                                           <div>
                                                           <span><spring:message code='files.uploaded'/> </span>
                                                             <select class="form-control" id="uploadedFileList" multiple>																																
															</select>
															<span><spring:message code='files.uploadFailed'/> </span>
                                                             <select class="form-control" id="uploadFailedFileList" multiple>																																
															</select>
                                                           </div>
                                                           
                                                      <!-- </form>-->
                                                  </div>
                                                <div id="edit_checksteprecord_dialog" class="hide" >
										        </div><!-- #edit dialog-message -->
										         <div id="delete_checksteprecord_dialog" class="hide  " >
										               <div class="space-6"></div>
                                                       <div class='form-group has-warning'>
                                                            <span >&nbsp;&nbsp;<spring:message code='msg.confirm.delete'/></span>
                                                       </div>
                                                       <div class="space-4"><input type='hidden' id='id_to_delete'/></div>

                                                        
													    <div    style='text-align:center'>
													       
														    <button type="button"   class=" btn btn-sm btn-primary" id="delete_confirm_btn">
																		<spring:message code="Button.confirmed"/>
																		<i class="icon-ok "></i>
															</button>		
			                                                  &nbsp;&nbsp;&nbsp;&nbsp;
														     
														     <button type="reset" class="btn btn-sm" id="delete_cancel_btn">
																		<spring:message code='Button.cancel'/>															
																		<i class="icon-undo"></i>
															</button>
													      </div>
												     									
													
										        </div><!-- #edit dialog-message -->
                                                
                                              
                                         </div>   
						    </div>
		       </div>
		  </div>
	</div>
 </div>
 
 
 <script type="text/javascript">
 
</script>

</body>
</html>