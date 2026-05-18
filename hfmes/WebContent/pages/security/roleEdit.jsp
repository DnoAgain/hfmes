
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.proiot.bas.domain.Factory" %>
<%@page import="java.util.List"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>




     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="role" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='roleIdTxt'  path="roleId" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											

											
											
												<div class='input-group' style='margin:8px'>
																		<label for="roleCodeTxt" class="input-group-text ems-input-label">
																		  编码</label>
	
																		
																			
																				<springform:input type="text"  id='roleCodeTxt' path="roleCode"    class="form-control "  />
																				
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="roleNameCnTxt" class="input-group-text ems-input-label">
																		  中文名</label>
	
																		
																			
																				<springform:input type="text"  id='roleNameCnTxt' path="roleNameCn"    class="form-control "  />
																				
																			</span>
																		</div>
																		
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="roleNameEnTxt" class="input-group-text ems-input-label">
																		  英文名</label>
	
																		
																			
																				<springform:input type="text"  id='roleNameEnTxt' path="roleNameEn"    class="form-control "  />
																				
																			</span>
																		</div>
																		
												</div>
												
												
												
												

												
												
									        
											<div class="clearfix form-actions" style='text-align:center'>
										       <!-- <div class="col-md-offset-3  col-md-9">-->										         
											    <button type="button"   class=" btn btn-sm btn-primary" id="saveBtn">
															<spring:message code="button.save"/>
															<i class="icon-ok bigger-110"></i>
												</button>		

											     &nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;
											     <button type="reset" class="btn btn-sm">
															<spring:message code='button.reset'/>															
															<i class="icon-undo"></i>
												</button>
												
									      	
									      
									      <div id='messageDiv'></div>
												
										   </div>									
												
									</springform:form >
								</div>

										
						</div><!-- /widget-body -->
						</div><!-- /signup-box -->


<script type='text/javascript'>

var d = new Date();
var str = d.getFullYear()+"/"+(d.getMonth()+1)+"/"+d.getDate();

/* var d = new Date();
var year = d.getFullYear();
var month=d.getMonth();
var day=d.getDate();
var 
alert(year); */
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){
        	        //showNotify();
                    var  formdata = new FormData();
                   
					formdata.append('roleId',$('#roleIdTxt').val());
					formdata.append('roleCode',$('#roleCodeTxt').val().toUpperCase());
					formdata.append('roleNameCn',$('#roleNameCnTxt').val());
					formdata.append('roleNameEn',$('#roleNameEnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					
					
					
					
					
					
                    	
                    var actionUrl= "<%=request.getContextPath()%>/security/ajaxUpdateRole.ef";
                        jQuery.ajax( {  
						type:"POST",
				        url : actionUrl,  
				        data : formdata , /*formdata,*/  
				        user : "json",  
				        cache : false,  
				        processData : false,
				        contentType : false,  
				        error : function() {  				              
				            alert("操作不成功！");
				        },  
				        success : function(data) {
				        	data=JSON.parse(data);
				        	if(data.resultCode.localeCompare("success")!=0){
				        		errstr="<table><tr><th align='center'>错误属性</th><th align='center'>错误代码</th><th align='center'>错误信息</th></tr>";
				        		errstr= errstr+"<tr><td align='left'>数据错误</td><td align='left'>"+data.resultCode +"</td><td align='left'>"+data.message+"</td></tr>";
				        		//if(typeof(data.baseErrors)!="undefined")
				        		if(data.baseErrors)
				        		for(i=0 ;i< data.baseErrors.length;i++){
				        			ferror= data.baseErrors[i];	
				        			errstr= errstr+"<tr><td align='left'>"+ferror.fieldName+"</td><td align='left'>"+ferror.codeName+"</td><td align='left'>"+ferror.description+"</td></tr>";
			        			   
			        		    }
				        		errstr=errstr+"</table>";
				        		 $('#messageDiv').html(errstr);
				        	}else{
				        		 Message.showNotify("保存成功",1000);
				        		
				        	   
				        	    //$('#messageDiv').html('保存成功');
				        	   //setTimeout("alert('okok')",4000);
				        	   
				        	   //setTimeout(function(){alert('保存成功')},4000);
				        	   edit_role_dialog.dialog("close");
				        	   
				             }  
				        	
				        }  
				    });   
                    	 
                     
          });//end click
});//end ready

</script>						
<script type="text/javascript">
function showNotify(){
	 Message.showNotify("保存成功",1000);
}

</script>
<script type="text/javascript">

var actualStartTime=  "${productPlan.actualStartTime}";
var actualStartHhMm="";
if(actualStartTime.length>1){
   actualStartHhMm= actualStartTime.substr(10,6);
}
jQuery(function($){	
	if(actualStartTime.length>1){
		actualStartTimeDate= actualStartTime.substr(0,10);
		actualStartTimeDate = actualStartTimeDate.replace(/-/g,"/");
		$("#actualStartTimeDateTxt").val(actualStartTimeDate);
		actualStartTimeHhMmTxt= actualStartTime.substr(10,6);
		$("#actualStartTimeHhMmTxt").val(actualStartTimeHhMmTxt);
	}
	
	
});

var actualEndTime=  "${productPlan.actualEndTime}";
var actualEndHhMm="";

if(actualEndTime.length>1){
	actualEndHhMm= actualEndTime.substr(10,6);
}

jQuery(function($){
	
	actualEndTimeDate= actualEndTime.substr(0,10);
	actualEndTimeDate = actualEndTimeDate.replace(/-/g,"/");
	$("#actualEndTimeTxt").val(actualEndTimeDate);
	actualEndTimeHhMmTxt= actualEndTime.substr(10,6);
	$("#actualEndTimeHhMmTxt").val(actualEndTimeHhMmTxt);
	
	
});

var planEndTime=  "${productPlan.planEndTime}";
var planEndHhMm="";
if(planEndTime.length>1){
	planEndHhMm= planEndTime.substr(10,6);
}
jQuery(function($){	
	planEndTimeDate= planEndTime.substr(0,10);
	planEndTimeDate = planEndTimeDate.replace(/-/g,"/");
	$("#planEndTimeTxt").val(planEndTimeDate);
	planEndHhMm= planEndTime.substr(10,6);
	$("#planEndTimeHhMmTxt").val(planEndHhMm);
		
});

var planStartTime=  "${productPlan.planStartTime}";
var planStartHhMm="";
if(planStartTime.length>1){
	planStartHhMm= planStartTime.substr(10,6);
}
jQuery(function($){	
	planStartTimeDate= planStartTime.substr(0,10);
	planStartTimeDate = planStartTimeDate.replace(/-/g,"/");
	$("#planStartTimeTxt").val(planStartTimeDate);
	planStartHhMm= planStartTime.substr(10,6);
	$("#planStartTimeHhMmTxt").val(planStartHhMm);
		
});


/***hh:mm(08:09) 取得小时***/
function getHourFromHHMM(hm){
	//hm= actualStartHhMm;
	if(hm.length>5){
	  hh= hm.substr(0,3);
	  return Number(hh);
	}else{
		return (new Date()).getHours();
	}
	
}
/***hh:mm(09:09) 取得分钟***/
function getMinuteFromHhMm(hm){
	//hm= actualStartHhMm;
	if(hm.length>5){
	  mm= hm.substr(4,2);
	  return Number(mm);
	}else{
		return (new Date()).getMinutes();
	}
	
	
}



    $('.form_datetime').datetimepicker({
        language:  'zh-CN',
        weekStart: 1,
        todayBtn:  1,
		autoclose: 1,
		todayHighlight: 1,
		startView: 2,
		forceParse: 0,
        showMeridian: 1,
        todayHighlight:true
    });
	$('.form_date').datetimepicker({
        language:  'zh-CN',
        weekStart: 0,
        todayBtn:  1,
		autoclose: 1,
		todayHighlight: 1,
		startView: 2,
		minView: 2,
		forceParse: 0
    });
	$('.form_time').datetimepicker({
        language:  'zh-CN',
        weekStart: 1,
        todayBtn:  0,
		autoclose: 1,
		todayHighlight: 1,
		startView: 1,
		minuteStep:5,
		minView: 0,
		maxView: 1,
		forceParse: 0
    });
</script>

<script type="text/javascript">
  


 $("#actualStartTimeHhMmTxt").timepicki(
{
			initHour:getHourFromHHMM(actualStartHhMm),
			initMinute:getMinuteFromHhMm(actualStartHhMm)
}); 
$("#actualEndTimeHhMmTxt").timepicki(
		{
					initHour:getHourFromHHMM(actualEndHhMm),
					initMinute:getMinuteFromHhMm(actualEndHhMm)
		});
		
$("#planStartTimeHhMmTxt").timepicki(
		{
					initHour:getHourFromHHMM(planStartHhMm),
					initMinute:getMinuteFromHhMm(planStartHhMm)
		});
$("#planEndTimeHhMmTxt").timepicki(
		{
					initHour:getHourFromHHMM(planEndHhMm),
					initMinute:getMinuteFromHhMm(planEndHhMm)
		}); 
</script>  

 <script>
 
 
 
        //选择生产线
 
        /***选择生产线，自动返回工序***/
        $("#factoryCodeTxt").change(function(){
        	  var  formdata = new FormData();
              
			  formdata.append('factoryCode',$('#factoryCodeTxt').val());

              var actionUrl= "<%=request.getContextPath()%>/bas/getproductlineByFactory.ef";
                  jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function() {  				              
			            alert("操作不成功！");
			        },  
			        success : function(data) {
			        	//var arrlist=JSON.parse("[{code:'a',value:1},{code:'b',value:2}]");
			        	//var arrlist=eval("[{code:'a',value:1},{code:'b',value:2}]");
			        	
			        	var arrlist=eval(data);
			        	$("#productlineCodeTxt").empty();
			        	for(i=0;i<arrlist.length;i++){
			        		$("#productlineCodeTxt").append("<option value='"+arrlist[i].code+"'>"+arrlist[i].nameCn+"</option>")
			        	}
			        	
			        }  
			    });   
        });
     </script>

