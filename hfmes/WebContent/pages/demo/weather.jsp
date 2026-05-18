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


 <!-- -ACE的css文件要在所有标准插件的后面，因为要覆盖，继承前面的属性 -->
 

 <%@include file="/common/common_import.jsp"%> 
 <style type="text/css" media="screen">
    th.ui-th-column div{
        white-space:normal !important;
        height:auto !important;
        padding:0px;
    }
    .ui-jqgrid tr.jqgrow td {
      white-space: normal !important;
      height:auto !important;
      vertical-align:text-top;
      padding-top:2px;
 }
 </style> 
 <script>
 $(document).ready(function(){
	 //$('#contenttab a:first').tab('show');
 });
 
 /***左边菜单打开,必须手工更改***/
 $(function(){
	 $('#tw_group').addClass('open');
	 $('#tw_group').addClass('active');
 	 $('#clienttw_menu').addClass('active');
 }); 
 </script>
</head>
<body>
     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<form   method="post"  class="form-horizontal" role="form">
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  用户ID</label>
	
																		
																			
																				<input type="text"  id='codeTxt' path="code"    class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="perNumTxt" class="input-group-text ems-input-label">
																		 用户名</label>
	
																		
																			
																				<input type="text"  id='perNumTxt' path="perNum"  placeholder=""  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="perNumTxt" class="input-group-text ems-input-label">
																		 今日天气</label>
	
																		
																			
																				<input type="text"  id='perNumTxt' path="perNum"  placeholder=""  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
											<div class="clearfix form-actions" style='text-align:center'>
										       <!-- <div class="col-md-offset-3  col-md-9">-->										         
											    <button type="button"   class=" btn btn-sm btn-primary" id="saveBtn">
															查询天气
															<i class="icon-ok bigger-110"></i>
												</button>		

											     &nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;
											     <button type="reset" class="btn btn-sm">
															<spring:message code='button.reset'/>															
															<i class="icon-undo"></i>
												</button>
												
									      	
									      
									      <div id='messageDiv'></div>
												
										   </div>									
												
									</form >
								</div>

										
						</div><!-- /widget-body -->
						</div><!-- /signup-box -->
</body>
</html>
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('userId',$('#codeTxt').val());
					formdata.append('name',$('#perNumTxt').val());
					
					
					var dobj = {
					    userId: $('#codeTxt').val(),
					    name: $('#perNumTxt').val() };
					var eobj={
						  "billId": "2020021901",
						  "beginDate": "2020-03-02T06:05:10.452Z",
						  "endDate": "2020-03-02T06:05:10.452Z",
						  "materialInfos": [
						    {
						      "Name": "CMOS整流",
						      "Code": "M200002",
						      "amount": 3,
						      "unit": "只"
						    }
						  ],
						  "wipInfos": [
						    {
						      "wipCode": "FF202003",
						      "CheckIn": "2020-03-02T06:05:10.452Z",
						      "CheckOut": "2020-03-02T06:05:10.452Z"
						    }
						  ]
						};
                    //var actionUrl= "http://182.150.53.173:60013/api/DemoApi/PostUserName";
                    var actionUrl= "http://wthrcdn.etouch.cn/weather_mini?citykey=101280101";
                        jQuery.ajax( {  
						type:"get",
				        url : actionUrl,
				        contentType: 'application/json',
				       
				        user : "json",  
				        cache : false,  
				        processData : false,  
				        error : function() {  				              
				            alert("操作不成功！");
				        },  
				        success : function(data) {


				        	    console.log(data);
				        	    
				           	data=JSON.parse(data);
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>		

			

