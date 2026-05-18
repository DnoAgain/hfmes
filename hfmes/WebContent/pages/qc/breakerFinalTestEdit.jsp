<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
   


     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="breakerFinalTest" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  产品序列号</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="断路器产品编码(breaker_product.code)"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="breakerTypeCodeTxt" class="input-group-text ems-input-label">
																		  断路器型号</label>
	
																		
																			
																				<springform:input type="text"  id='breakerTypeCodeTxt' path="breakerTypeCode"  placeholder="断路器型号"  class="form-control "  readOnly="true" />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  中文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="中文名"  class="form-control "  readOnly="true"  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  英文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="英文名"  class="form-control "  readOnly="true"   />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="countOfHightvoltageTxt" class="input-group-text ems-input-label">
																		  终检测试工位</label>
	
																		
																			
																				<%-- <springform:input type="text"  id='workstationcodeTxt' path="workstationCode"  placeholder=""  class="form-control " /> --%>
                                                                                 <springform:select  path="workstationCode" items="${workstationcodeList}" itemLabel="nameCn"  
                                                                                  itemValue="code"  class="form-control" id="workstationcodeTxt"></springform:select>   
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="startTimeTxt" class="input-group-text ems-input-label">
																		    开始时间</label>
	
																		<div class="col-xs-10 col-sm-3">
																				<%-- 	<springform:input type="text"  id='arriveDatetimeTxt' path="arriveDatetime"  placeholder="到达该站点时间"  class="form-control "  /> --%>
																			<div class="input-group date form_date" data-date="" data-date-format="yyyy/MM/dd" data-link-field="dtp_input2" data-link-format="yyyy-mm-dd">
                                                                                    <input id="startTimeTxt" class="form-control" path="startTime"  size="16" type="text" value=""  readonly>
                                                                                      
					                                                                  <span class="input-group-text"><span class="glyphicon glyphicon-calendar"></span></span>
                                                                                   </div>
                                                                                   <input type="hidden" id="dtp_input2" value="" />
																		</div>
																		<input type="text"   id="starttimeHhMmTxt" class="col-sm-1 "/>
																			  
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="endTimeTxt" class="input-group-text ems-input-label">
																		  结束时间</label>
	
																		<div class="col-xs-10 col-sm-3">
																				<%-- <springform:input type="text"  id='exitDatetimeTxt' path="exitDatetime"  placeholder="离开该站点时间"  class="form-control "  /> --%>
																			<div class="input-group date form_date" data-date="" data-date-format="yyyy/MM/dd" data-link-field="dtp_input2" data-link-format="yyyy-mm-dd">
                                                                                    <input id="endtimeTxt" class="form-control" path="endTime"  size="16" type="text" value=""  readonly>
                                                                                      
					                                                                  <span class="input-group-text"><span class="glyphicon glyphicon-calendar"></span></span>
                                                                                   </div>
                                                                                   <input type="hidden" id="dtp_input2" value="" />
																		</div>
																		<input type="text"   id="endtimeHhMmTxt" class="col-sm-1 "/>
																			  
																		
												</div>
												

<script type="text/javascript">

 if($('#withstandVoltageResultTxt').val()=='1'){
	  document.getElementById('checkbox1').checked=true;

}else{
	  document.getElementById('checkbox2').checked=true;

}

if($('#resistanceResultTxt').val()=='1'){
	  document.getElementById('checkbox3').checked=true;

}else{
	  document.getElementById('checkbox4').checked=true;

}

if($('#switchonoffResultTxt').val()=='1'){
	  document.getElementById('checkbox5').checked=true;

}else{
	  document.getElementById('checkbox6').checked=true;

} 

if($('#lineResultTxt').val()=='1'){
	  document.getElementById('checkbox7').checked=true;

}else{
	  document.getElementById('checkbox8').checked=true;

}

 function check(obj){
	   if(obj.id == 'checkbox1' && obj.checked == true){
	      document.getElementById('checkbox2').checked = false;
	      $('#withstandVoltageResultTxt').val('1');
	     }
	   else if(obj.id == 'checkbox2' && obj.checked == true){
	      document.getElementById('checkbox1').checked = false;
	      $('#withstandVoltageResultTxt').val('0');
	     }
	   
	   if(obj.id == 'checkbox3' && obj.checked == true){
		      document.getElementById('checkbox4').checked = false;
		      $('#resistanceResultTxt').val('1');
		     }
		   else if(obj.id == 'checkbox4' && obj.checked == true){
		      document.getElementById('checkbox3').checked = false;
		      $('#resistanceResultTxt').val('0');
		     }
	   
	   if(obj.id == 'checkbox5' && obj.checked == true){
		      document.getElementById('checkbox6').checked = false;
		      $('#switchonoffResultTxt').val('1');
		     }
		   else if(obj.id == 'checkbox6' && obj.checked == true){
		      document.getElementById('checkbox5').checked = false;
		      $('#switchonoffResultTxt').val('0');
		     }
	   
	   if(obj.id == 'checkbox7' && obj.checked == true){
		      document.getElementById('checkbox8').checked = false;
		      $('#lineResultTxt').val('1');
		     }
		   else if(obj.id == 'checkbox8' && obj.checked == true){
		      document.getElementById('checkbox7').checked = false;
		      $('#lineResultTxt').val('0');
		     }

	   } 

</script>	
												
												<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	     耐压测试结果</label>

																	
																		
																			<springform:input type="hidden"  id='withstandVoltageResultTxt' path="withstandVoltageResult"   class="form-control "  />
																			<input type="checkbox" id='checkbox1' style= "height:25px;width:60px" value='true' onclick = 'check(this)' />通过
																			<input type="checkbox" id='checkbox2' style= "height:25px;width:60px" value='false' onclick = 'check(this)' />不通过
																		</span>
																	</div>
																	
																		
																	</div>
											 </div>
												
												<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	电阻测试结果</label>

																	
																		
																			<springform:input type="hidden"  id='resistanceResultTxt' path="resistanceResult"   class="form-control "  />
																			<input type="checkbox" id='checkbox3' style= "height:25px;width:60px" value='true' onclick = 'check(this)' />通过
																			<input type="checkbox" id='checkbox4' style= "height:25px;width:60px"  value='false' onclick = 'check(this)' />不通过
																		</span>
																	</div>
																	
																		
																	</div>
											 </div>
												
												<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	   分合测试结果</label>

																	
																		
																			<springform:input type="hidden"  id='switchonoffResultTxt' path="switchonoffResult"   class="form-control "  />
																			<input type="checkbox" id='checkbox5' style= "height:25px;width:60px" value='true' onclick = 'check(this)' />通过
																			<input type="checkbox" id='checkbox6' style= "height:25px;width:60px" value='false' onclick = 'check(this)' />不通过
																		</span>
																	</div>
																	
																		
																	</div>
											 </div>
												
												<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	  线路结果</label>

																	
																		
																			<springform:input type="hidden"  id='lineResultTxt' path="lineResult"   class="form-control "  />
																			<input type="checkbox" id='checkbox7' style= "height:25px;width:60px" value='true' onclick = 'check(this)' />通过
																			<input type="checkbox" id='checkbox8' style= "height:25px;width:60px"  value='false' onclick = 'check(this)' />不通过
																		</span>
																	</div>
																	
																		
																	</div>
											 </div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="resistanceATxt" class="input-group-text ems-input-label">
																		  回路电阻A(μΩ)</label>
	
																		
																			
																				<springform:input type="text"  id='resistanceATxt' path="resistanceA"  placeholder="BLANKFORREADY"  class="form-control "
																				onkeypress="return event.keyCode >= 48 && event.keyCode <= 57 || event.keyCode==46"  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="resistanceBTxt" class="input-group-text ems-input-label">
																		  回路电阻B(μΩ)</label>
	
																		
																			
																				<springform:input type="text"  id='resistanceBTxt' path="resistanceB"  placeholder="BLANKFORREADY"  class="form-control " 
																				onkeypress="return event.keyCode >= 48 && event.keyCode <= 57 || event.keyCode==46" />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="resistanceCTxt" class="input-group-text ems-input-label">
																		  回路电阻C(μΩ)</label>
	
																		
																			
																				<springform:input type="text"  id='resistanceCTxt' path="resistanceC"  placeholder="电阻C"  class="form-control "
																				onkeypress="return event.keyCode >= 48 && event.keyCode <= 57 || event.keyCode==46"  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="inspectorCodeTxt" class="input-group-text ems-input-label">
																		  质检员编码</label>
	
																		
																			
																				<springform:input type="text"  id='inspectorCodeTxt' path="inspectorCode"  placeholder="质检员编码"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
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
<script src="<%=request.getContextPath()%>/plugins/tipwindow/js/jquery.messagetip.js" type="text/javascript"></script>						

<script type="text/javascript">
function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
}
</script>	
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('startTime',$('#startTimeTxt').val()+" "+$("#starttimeHhMmTxt").val()+":00");
					formdata.append('endTime',$('#endtimeTxt').val()+" "+$("#endtimeHhMmTxt").val()+":00");
					formdata.append('withstandVoltageResult',$('#withstandVoltageResultTxt').val());
					formdata.append('resistanceResult',$('#resistanceResultTxt').val());
					formdata.append('switchonoffResult',$('#switchonoffResultTxt').val());
					formdata.append('lineResult',$('#lineResultTxt').val());
					formdata.append('resistanceA',$('#resistanceATxt').val());
					formdata.append('resistanceB',$('#resistanceBTxt').val());
					formdata.append('resistanceC',$('#resistanceCTxt').val());
					formdata.append('inspectorCode',$('#inspectorCodeTxt').val());
					formdata.append('workstationCode',$('#workstationcodeTxt').val());
                   
					 if($('#startTimeTxt').val()==''||$("#starttimeHhMmTxt").val()==''){
	                    	Message.showWarning("开始时间不为空!");
							return;
	                    }
	                    if($('#endtimeTxt').val()==''||$("#endtimeHhMmTxt").val()==''){
	                    	Message.showWarning("结束时间不为空!");
							return;
	                    }
						var starttime=new Date($('#startTimeTxt').val()+" "+$("#starttimeHhMmTxt").val()+":00");
						var endtime=new Date($('#endtimeTxt').val()+" "+$("#endtimeHhMmTxt").val()+":00");
						
						if(starttime>=endtime){
							Message.showWarning("结束时间一定要晚于开始时间!");
							return;
						}

                    var actionUrl= "<%=request.getContextPath()%>/qc/ajaxSaveBreakerFinalTestDetail.ef";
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
				        		showNotify();
				        	   //$('#messageDiv').html('保存成功');
				        	   edit_breakerFinalTest_dialog.dialog("close");
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>
<script type="text/javascript">
jQuery(function($){
	$("#codeTxt").change(function(){
	   
	
	  var  formdata = new FormData();
	  formdata.append('serialCode',$("#codeTxt").val());
	 var actionUrl= "<%=request.getContextPath()%>/product/getProductPlanDetailOutput.ef";
     jQuery.ajax( {  
		 type:"POST",
	     url : actionUrl,  
	     data:formdata, 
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
	     		//Message.showWarning(data.nameCn);
	     		$("#breakerTypeCodeTxt").val(data.retObject.breakerCode);
	     		$("#nameCnTxt").val(data.retObject.nameCn);
	     		$("#nameEnTxt").val(data.retObject.nameEn);
	     		 $('#messageDiv').html("");
	          }  
	     	
	     }  
	   }); 
	});
});

</script>							
<script type="text/javascript">
var startTime=  "${breakerFinalTest.startTime}";
var starttimeHhMm="";
if(startTime.length>1){
	starttimeHhMm= startTime.substr(10,6);
}
jQuery(function($){	
	    startDate= startTime.substr(0,10);
	    startDate = startDate.replace(/-/g,"/");
		$("#startTimeTxt").val(startDate);
		starttimeHhMmTxt= startTime.substr(10,6);
		$("#starttimeHhMmTxt").val(starttimeHhMmTxt);
	
});

var endtime=  "${breakerFinalTest.endTime}";
var endtimeHhMm="";
if(endtime.length>1){
	endtimeHhMm= endtime.substr(10,6);
}
jQuery(function($){	
	endDate= endtime.substr(0,10);
	endDate = endDate.replace(/-/g,"/");
	$("#endtimeTxt").val(endDate);
	endtimeHhMmTxt= endtime.substr(10,6);
	$("#endtimeHhMmTxt").val(endtimeHhMmTxt);
		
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
	
	
	 $("#starttimeHhMmTxt").timepicki(
			 {
			 			initHour:getHourFromHHMM(starttimeHhMm),
			 			initMinute:getMinuteFromHhMm(starttimeHhMm)
			 }); 
			  
	 $("#endtimeHhMmTxt").timepicki(
			 {
			 		 	initHour:getHourFromHHMM(endtimeHhMm),
			 		 	initMinute:getMinuteFromHhMm(endtimeHhMm)
			 }); 	
	
	 
</script>
