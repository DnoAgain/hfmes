<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

    
     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="breakerBreakinTest" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  产品序列号</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="产品序列号"  class="form-control "   />
																				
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
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="中文名"  class="form-control " readOnly="true" />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="countOfHightvoltageTxt" class="input-group-text ems-input-label">
																		  磨合测试工位</label>
	
																		
																			
																				<%-- <springform:input type="text"  id='workstationcodeTxt' path="workstationCode"  placeholder=""  class="form-control " /> --%>
                                                                                 <springform:select  path="workstationCode" items="${workstationcodeList}" itemLabel="nameCn"  
                                                                                  itemValue="code"  class="form-control" id="workstationcodeTxt"></springform:select>   
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="startTimeTxt" class="input-group-text ems-input-label">
																		    开始测试时间</label>
	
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
																		  测试结束时间</label>
	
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
												
												<div class='input-group' style='margin:8px'>
																	<label for="resultTxt" class="input-group-text ems-input-label">
																	   测试结果</label>

																	
																		
																			<springform:select  id='resultTxt' path="result"   class="form-control "  >
																			<springform:option value="1">通过</springform:option>
																			<springform:option value="0">不通过</springform:option>
																		    </springform:select>
																		</span>
																	</div>
																	
											 </div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="countOfRatedvoltageTxt" class="input-group-text ems-input-label">
																		  额定电压磨合次数</label>
	
																		
																			
																				<springform:input type="text"  id='countOfRatedvoltageTxt' path="countOfRatedvoltage"  placeholder="额定电压磨合次数"  class="form-control "
																				onkeyup="value=value.replace(/[^\d]/g,'')" onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))"  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="countOfLowvoltateTxt" class="input-group-text ems-input-label">
																		  低压磨合次数</label>
	
																		
																			
																				<springform:input type="text"  id='countOfLowvoltateTxt' path="countOfLowvoltate"  placeholder="低压磨合次数"  class="form-control " 
																				onkeyup="value=value.replace(/[^\d]/g,'')" onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))" />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="countOfHightvoltageTxt" class="input-group-text ems-input-label">
																		  高压测试次数</label>
	
																		
																			
																				<springform:input type="text"  id='countOfHightvoltageTxt' path="countOfHightvoltage"  placeholder="高压测试次数"  class="form-control "
																				onkeyup="value=value.replace(/[^\d]/g,'')" onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))"  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="reCloseCountTxt" class="input-group-text ems-input-label">
																		  重合闸次数</label>
	
																		
																			
																				 <springform:input type="text"  id='reCloseCountTxt' path="reCloseCount"  placeholder=""  class="form-control "/>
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

<script type="text/javascript">
function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
}

</script>
<script type='text/javascript'>
jQuery(function($){
	//var pageEdit=${pageEdit};
	//Message.showWarning(pageEdit);
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('breakerTypeCode',$('#breakerTypeCodeTxt').val());
					formdata.append('startTime',$('#startTimeTxt').val()+" "+$("#starttimeHhMmTxt").val()+":00");
					formdata.append('endTime',$('#endtimeTxt').val()+" "+$("#endtimeHhMmTxt").val()+":00");
					formdata.append('result',$('#resultTxt').val());
					formdata.append('countOfRatedvoltage',$('#countOfRatedvoltageTxt').val());
					formdata.append('countOfLowvoltate',$('#countOfLowvoltateTxt').val());
					formdata.append('countOfHightvoltage',$('#countOfHightvoltageTxt').val());
					formdata.append('reCloseCount',$('#reCloseCountTxt').val());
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

                    var actionUrl= "<%=request.getContextPath()%>/qc/ajaxSaveBreakerBreakinTestDetail.ef";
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
				        	   edit_breakerBreakinTest_dialog.dialog("close");
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>		

<script type="text/javascript">

$("#breakerTypeCodeTxt").autocomplete({
	   
    source: function( request, response ) {
           $.ajax({                                        
             url: "<%=request.getContextPath()%>/dev/getBreakerList.ef",
               type:"POST",    
             dataType: "json",
             data: {
                 nameCnPrefix: request.term
             },
             success: function( data ) {
               //Message.showWarning(data);
                var list = JSON.parse(data);
                 var toList = new Array();
                 for(i=0;i<list.length;i++){
                     var br= new Object();
                     br.label= list[i].code+"--"+list[i].nameCn;
                     br.value=  list[i].code;
                     br.nameEn= list[i].nameEn;
                     br.nameCn= list[i].nameCn;
                     br.breakerCode= list[i].code;
                     toList[i]=br;
                }                                           
                 response(toList );      
             }
           });
         },
         select: function( event, ui ) {
             var s= ui.item.label;
             
             var index1 = s.indexOf("--");
             s= s.substr(0,index1);
             $("#breakerTypeCodeTxt").val(ui.item.value);
             $('#nameCnTxt').val(ui.item.nameCn);
             $('#messageDiv').html("");
              return true;
           },   
     minLength: 2,
        
   });  
   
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
var startTime=  "${breakerBreakinTest.startTime}";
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

var endtime=  "${breakerBreakinTest.endTime}";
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

