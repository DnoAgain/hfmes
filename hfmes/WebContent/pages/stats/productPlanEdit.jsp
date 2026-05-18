
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.proiot.bas.domain.Factory" %>
<%@page import="java.util.List"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

<%
  List<Factory> factoryList=(List<Factory>)request.getAttribute("factoryList");
  System.out.println("factorylist productplanedit ="+factoryList);
%>


     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="productPlan" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											

											<input id="oldProductPlanTxt" value="${oldProductPlan}" type="hidden" >
											<input id='planQty' type='hidden' value='${productPlan.planQty}'>
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  计划单编码</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<c:if test="${productPlan.status>1}">
      

												
												
												<div class='input-group' style='margin:8px'>
																		<label for="actualStartTimeDateTxt" class="input-group-text ems-input-label">
																		  开始安装日期</label>
	
																		<div class="col-xs-10 col-sm-3">
																			
																			<div class="input-group date form_date" data-date="" data-date-format="yyyy/MM/dd" data-link-field="dtp_input2" data-link-format="yyyy-mm-dd">
                                                                                    <input id="actualStartTimeDateTxt" class="form-control" path="actualStartTime"  size="16" type="text" value=""  readonly>
                                                                                      
					                                                                  <span class="input-group-text"><span class="glyphicon glyphicon-calendar"></span></span>
                                                                                   </div>
                                                                                   <input type="hidden" id="dtp_input2" value="" />
																		</div>
																		 <input type="text"   id="actualStartTimeHhMmTxt" class="col-sm-1 "/> 
																			  
																		
												</div>
												
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="actualEndTimeTxt" class="input-group-text ems-input-label">
																		  安装结束时间</label>
																		<div class="col-xs-10 col-sm-3">
																			<div class="input-group date form_date" data-date="" data-date-format="yyyy/MM/dd" data-link-field="dtp_input2" data-link-format="yyyy-mm-dd">
                                                                                    <input id="actualEndTimeTxt" class="form-control" path="actualEndTime" size="16" type="text" value=""  readonly>
                                                                                       <!--<span class="input-group-text"><span class="glyphicon glyphicon-remove"></span></span>-->
					                                                                  <span class="input-group-text"><span class="glyphicon glyphicon-calendar"></span></span>
                                                                                   </div>
                                                                                  
				                                                            <input type="hidden" id="dtp_input2" value="" />
																		</div>
																		
																		 <input type="text"   id="actualEndTimeHhMmTxt" class="col-sm-1 "/> 
												</div>
												
												</c:if>
												<div class='input-group' style='margin:8px'>
																		<label for="statusTxt" class="input-group-text ems-input-label">
																		  状态</label>
	
																		
																			
																				<springform:input type="hidden"  id='statusTxt' path="status" class="form-control"  />
																				<input type="text" id='statusTxtShow'   placeholder="状态"  class="form-control " readOnly="true">
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
<script type="text/javascript">

if($('#statusTxt').val()==0){
	$('#statusTxtShow').val('新建');

}else if($('#statusTxt').val()==1){
	$('#statusTxtShow').val('已下发');
	$('#saveBtn').attr("disabled",true);
}else if($('#statusTxt').val()==2){
	$('#statusTxtShow').val('开始生产');
	$('#saveBtn').attr("disabled",true);
}else if($('#statusTxt').val()==3){
	$('#statusTxtShow').val('已完成');
	$('#saveBtn').attr("disabled",true);
}else if($('#statusTxt').val()==4){
	$('#statusTxtShow').val('已中止');
	$('#saveBtn').attr("disabled",true);
}else if($('#statusTxt').val()==5){
	$('#statusTxtShow').val('已暂停生产');
	
}

</script>
												<div class='input-group' style='margin:8px'>
																		<label for="factoryCodeTxt" class="input-group-text ems-input-label">
																		  工厂编码</label>
	
																		
																			
							                                        	<springform:select  path="factoryCode" items="${factoryList}" itemLabel="nameCn"  
                                                                        itemValue="code"  class="form-control" id="factoryCodeTxt"></springform:select>   
	                                                                            																		
																			</span>
																		</div>
																		
																		
																		</div>
												</div>

												<div class='input-group' style='margin:8px'>
																		<label for="productlineCodeTxt" class="input-group-text ems-input-label">
																		  生长线编码</label>
	
																		
																			
																				
                                                                                 
                                                                                 <springform:select  path="productlineCode" items="${productlineList}" itemLabel="nameCn"  
                                                                                   itemValue="code"  class="form-control" id="productlineCodeTxt"></springform:select>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="planStartTimeTxt" class="input-group-text ems-input-label">
																		  计划开始时间</label>
	
																		<div class="col-xs-10 col-sm-3">
																				<%-- <springform:input type="text"  id='planStartTimeTxt' path="planStartTime"  placeholder="计划开始时间"  class="form-control "  /> --%>
																			<div class="input-group date form_date" data-date="" data-date-format="yyyy/MM/dd" data-link-field="dtp_input2" data-link-format="yyyy-mm-dd">
                                                                                    <input id="planStartTimeTxt" class="form-control" path="planStartTime" size="16" type="text" value=""  readonly>
                                                                                     <!--<span class="input-group-text"><span class="glyphicon glyphicon-remove"></span></span>-->
					                                                                  <span class="input-group-text"><span class="glyphicon glyphicon-calendar"></span></span>
                                                                                   </div>
                                                                                  
				                                                            <input type="hidden" id="dtp_input2" value="" />
																		</div>
																		
																		<!-- <input type="text"   id="planStartTimeHhMmTxt" class="col-sm-1 "/> -->
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="planEndTimeTxt" class="input-group-text ems-input-label">
																		  计划结束时间</label>
	
																		<div class="col-xs-10 col-sm-3">
																				<%-- <springform:input type="text"  id='planEndTimeTxt' path="planEndTime"  placeholder="计划结束时间"  class="form-control "  /> --%>
																			<div class="input-group date form_date" data-date="" data-date-format="yyyy/MM/dd" data-link-field="dtp_input2" data-link-format="yyyy-mm-dd">
                                                                                    <input id="planEndTimeTxt" class="form-control" path="planEndTime" size="16" type="text" value=""  readonly>
                                                                                      <!--<span class="input-group-text"><span class="glyphicon glyphicon-remove"></span></span>-->
					                                                                  <span class="input-group-text"><span class="glyphicon glyphicon-calendar"></span></span>
                                                                                   </div>
                                                                                  
				                                                            <input type="hidden" id="dtp_input2" value="" />
																		</div>
																		
																		<!-- <input type="text"   id="planEndTimeHhMmTxt" class="col-sm-1 "/> -->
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
Message.showWarning(year); */
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){
        	        //showNotify();
                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val().toUpperCase());
					//formdata.append('nameCn',$('#nameCnTxt').val());
					//formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					
					
					
					formdata.append('status',$('#statusTxt').val());
					formdata.append('factoryCode',$('#factoryCodeTxt').val());
					formdata.append('productlineCode',$('#productlineCodeTxt').val());
					/****从开始日期的0点，到截止日期的23:59, clark rao 2016-7-3********/
					/* formdata.append('planStartTime',$('#planStartTimeTxt').val()+" "+$("#planStartTimeHhMmTxt").val()+":00");
					formdata.append('planEndTime',$('#planEndTimeTxt').val()+" "+$("#planEndTimeHhMmTxt").val()+":00"); */
					
					formdata.append('planStartTime',$('#planStartTimeTxt').val()+" 00:00:00");
					formdata.append('planEndTime',$('#planEndTimeTxt').val()+" 23:59:59");

					formdata.append('oldProductPlan',$('#oldProductPlanTxt').val());
					formdata.append('planQty',$('#planQty').val());
					
                    /* var date1=$('#planStartTimeTxt').val()+" "+$("#planStartTimeHhMmTxt").val();
					var date2=$('#planEndTimeTxt').val()+$("#planEndTimeHhMmTxt").val(); */
					
					var date1=$('#planStartTimeTxt').val()+" 00:00:00";
					var date2=$('#planEndTimeTxt').val()+ " 23:59:59";
					
					
					var date3=$('#actualStartTimeDateTxt').val()+" "+$("#actualStartTimeHhMmTxt").val();
					var date4=$('#actualEndTimeTxt').val()+$("#actualEndTimeHhMmTxt").val();
					
					
					if(date3==' '||date4==' '){
						formdata.append('actualStartTime',null);
						formdata.append('actualEndTime',null);
					}else{
					   formdata.append('actualStartTime',$('#actualStartTimeDateTxt').val()+" "+$("#actualStartTimeHhMmTxt").val()+":00");
					   formdata.append('actualEndTime',$('#actualEndTimeTxt').val()+" "+$("#actualEndTimeHhMmTxt").val()+":00");
					}
					/*******时间比较，函数可能有些问题***/
					if( date1>date3 && $('#statusTxtShow').val()!='新建'){
						Message.showWarning("date1="+date1);
						Message.showWarning("date3="+date3)
						Message.showWarning("实际开始时间应该比计划开始时间要晚!");
						Message.showWarning(date5);
					}

										
                     if(date1>date2){
                    	 Message.showWarning("计划开始时间不得大于计划结束时间！");
                    	 return;
                     }
                     
                     
                     if(date3!=' ' && date4!=' '  &&  date3>date4){
                    	 Message.showWarning("实际开始时间不得大于实际结束时间！");
                    	 return;
                     }
                     
                     
                    	 
                     if(str<$('#planStartTimeTxt').val()){
                    		 Message.showWarning("系统日期早于计划开始日期！");
                    		 Message.showWarning(date5);
                    	 }
                    	
                    var actionUrl= "<%=request.getContextPath()%>/product/ajaxSaveProductPlan.ef";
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
				        		
				        		//Message.showWarning("aaa");
				        		showNotify();
				        	   
				        	    //$('#messageDiv').html('保存成功');
				        	   //setTimeout("Message.showWarning('okok')",4000);
				        	   
				        	   //setTimeout(function(){Message.showWarning('保存成功')},4000);
				        	   edit_productPlan_dialog.dialog("close");
				        	   
				             }  
				        	
				        }  
				    });   
                    	 
                     
          });//end click
});//end ready

</script>						
<script type="text/javascript">
function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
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
			            Message.showWarning("操作不成功！");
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

