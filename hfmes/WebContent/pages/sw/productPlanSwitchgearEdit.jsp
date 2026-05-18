<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="productPlanSwitchgear" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  SN</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"   class="form-control "  />
																				
																			
																		
																		
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="wbsTxt" class="input-group-text ems-input-label">
																		  wbs</label>
	
																		
																			
																				<springform:input type="text"  id='wbsTxt' path="wbs"  placeholder="wbs"  class="form-control "  />
																				
																			
																		
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="categroyTxt" class="input-group-text ems-input-label">
																		  产品序列</label>
	
																		
																			
																				<springform:select   id='categoryTxt' path="category"    class="form-control ">
																				   <springform:option value="HWG">环网柜</springform:option>
																				   <springform:option value="C-GIS">开关柜</springform:option>
																				</springform:select>
																				
																			
																		
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedVoltageTxt" class="input-group-text ems-input-label">
																		  额定电压(kV)</label>
	
																		
																			
																				<springform:select  id='ratedVoltageTxt' path="ratedVoltage"  placeholder="额定电压(kV)"  class="form-control "  >
																				    <springform:option value="12">12kV</springform:option>
																				    <springform:option value="24">24kV</springform:option>
																				    <springform:option value="38">38kV</springform:option>
																				    <springform:option value="40.5">40.5kV</springform:option>
																				</springform:select>
																				
																				
																			
																		
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="gasboxNumTxt" class="input-group-text ems-input-label">
																		  气箱数</label>
	
																		
																			
																				<springform:select   id='gasboxNumTxt' path="gasboxNum"    class="form-control ">
																				   <springform:option value="1">1</springform:option>
																				   <springform:option value="2">2</springform:option>
																				</springform:select>
																				
																			
																		
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="combineTypeTxt" class="input-group-text ems-input-label">
																		  组合类型</label>
	
																		
																			
																				<springform:input type="text"  id='combineTypeTxt' path="combineType"    class="form-control "  />
																				
																			
																		
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="solutionCodeTxt" class="input-group-text ems-input-label">
																		  方案号</label>
	
																		
																			
																				<springform:input type="text"  id='solutionCodeTxt' path="solutionCode"    class="form-control "  />
																				
																			
																	
																		
												</div>
												
												 <div class='input-group' style='margin:8px'>
																		<label for="switchNoTxt" class="input-group-text ems-input-label">
																		  柜号</label>
	
																		
																			
																				<springform:input type="text"  id='switchNoTxt' path="switchNo"    class="form-control "  />
																				
																			
																		
																		
												</div> 
												<div class='input-group' style='margin:8px'>
																		<label for="seqTxt" class="input-group-text ems-input-label">
																		  在计划单序号</label>
	
																		
																			
																				<springform:input type="text"  id='seqTxt' path="seq"  placeholder="排序"  class="form-control "  />
																				
																			
																		
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="completeQtyTxt" class="input-group-text ems-input-label">
																		  完成数量</label>
	
																		
																			
																				<springform:input type="text"  id='completeQtyTxt' path="completeQty"  placeholder="完成数量"  class="form-control "  />
																				
																			
																		
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="workingQtyTxt" class="input-group-text ems-input-label">
																		  已经领取，正在加工数量</label>
	
																		
																			
																				<springform:input type="text"  id='workingQtyTxt' path="workingQty"  placeholder="已经领取，正在加工数量"  class="form-control "  />
																				
																			
																		
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="customerNameCnTxt" class="input-group-text ems-input-label">
																		  客户名称中文</label>
	
																		
																			
																				<springform:input type="text"  id='customerNameCnTxt' path="customerNameCn"  placeholder="客户名称中文"  class="form-control "  />
																				
																			
																		
																		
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
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$.trim($('#idTxt').val()));
					formdata.append('code',$.trim($('#codeTxt').val()));
					formdata.append('version',$.trim($('#versionTxt').val()));
					formdata.append('qty',1);
					formdata.append('wbs',$.trim($('#wbsTxt').val()));
					formdata.append('switchNo',$.trim($('#switchNoTxt').val()));
					
					formdata.append('completeQty',$.trim($('#completeQtyTxt').val()));
					formdata.append('workingQty',$.trim($('#workingQtyTxt').val()));
					formdata.append('customerNameCn',$.trim($('#customerNameCnTxt').val()));
					
					formdata.append('category',$.trim($('#categoryTxt').val()));
					formdata.append('combineType',$.trim($('#combineTypeTxt').val()));
					formdata.append('solutionCode',$.trim($('#solutionCodeTxt').val()));
					formdata.append('gasboxNum',$.trim($('#gasboxNumTxt').val()));
					formdata.append('height',2200);
					formdata.append('depth',1450);
					formdata.append('weight',1000);
					formdata.append('width',1100);
					formdata.append('serialType',101);
					formdata.append('ratedVoltage',$.trim($('#ratedVoltageTxt').val()));
					formdata.append('ratedCurrent',630);
					formdata.append('rateFrquency',50);
					formdata.append('ratedShortcircuitBreakingCurrent',25);
					formdata.append('ratedShortcircuitMakingPeakCurrent',63);
					formdata.append('ratedPeakWithstandPeakCurrent',63);
					formdata.append('ratedShorttimeWithstandCurrent',63);
					formdata.append('ratedShortDuration',4);
					formdata.append('ratedLightningImpulseWithstandPhaseVoltage',125);
					formdata.append('ratedLightningImpulseWithstandAcrossVoltage',145);
					formdata.append('ratedPowerfrequencyWithstandPhaseVoltage',65);
					formdata.append('ratedPowerfrequencyWithstandAcrossVoltage',65);
					formdata.append('ratedPowerfrequencyWithstandVoltage',2);
					formdata.append('ratedVoltageAuxiliary',"AC220");
					
					/*formdata.append('height',$.trim($('#heightTxt').val()));
					formdata.append('depth',$.trim($('#depthTxt').val()));
					formdata.append('weight',$.trim($('#weightTxt').val()));
					formdata.append('width',$.trim($('#widthTxt').val()));
					formdata.append('serialType',$.trim($('#serialTypeTxt').val()));
					formdata.append('ratedVoltage',$.trim($('#ratedVoltageTxt').val()));
					formdata.append('ratedCurrent',$.trim($('#ratedCurrentTxt').val()));
					formdata.append('rateFrquency',$.trim($('#rateFrquencyTxt').val()));
					formdata.append('ratedShortcircuitBreakingCurrent',$.trim($('#ratedShortcircuitBreakingCurrentTxt').val()));
					formdata.append('ratedShortcircuitMakingPeakCurrent',$.trim($('#ratedShortcircuitMakingPeakCurrentTxt').val()));
					formdata.append('ratedPeakWithstandPeakCurrent',$.trim($('#ratedPeakWithstandPeakCurrentTxt').val()));
					formdata.append('ratedShorttimeWithstandCurrent',$.trim($('#ratedShorttimeWithstandCurrentTxt').val()));
					formdata.append('ratedShortDuration',$.trim($('#ratedShortDurationTxt').val()));
					formdata.append('ratedLightningImpulseWithstandPhaseVoltage',$.trim($('#ratedLightningImpulseWithstandPhaseVoltageTxt').val()));
					formdata.append('ratedLightningImpulseWithstandAcrossVoltage',$.trim($('#ratedLightningImpulseWithstandAcrossVoltageTxt').val()));
					formdata.append('ratedPowerfrequencyWithstandPhaseVoltage',$.trim($('#ratedPowerfrequencyWithstandPhaseVoltageTxt').val()));
					formdata.append('ratedPowerfrequencyWithstandAcrossVoltage',$.trim($('#ratedPowerfrequencyWithstandAcrossVoltageTxt').val()));
					formdata.append('ratedPowerfrequencyWithstandVoltage',$.trim($('#ratedPowerfrequencyWithstandVoltageTxt').val()));
					formdata.append('ratedVoltageAuxiliary',$.trim($('#ratedVoltageAuxiliaryTxt').val()));
					*/
					/*formdata.append('remark1',$('#remark1Txt').val());
					formdata.append('remark2',$('#remark2Txt').val());
					*/
					formdata.append('seq',$.trim($('#seqTxt').val()));
                   

                    var actionUrl= "<%=request.getContextPath()%>/switch/ajaxSaveProductPlanSwitchgearDetail.ef";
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
				        	   //$('#messageDiv').html('保存成功');
				        	    showNotify();
				        	    edit_productPlanSwitchgear_dialog.dialog("close");
				        	    reloadDataGrid();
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
function clearText(textId){
	
	$("#"+textId).val("");
	
}
</script>				

