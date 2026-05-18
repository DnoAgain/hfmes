<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="breakerParameter" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  编码</label>
	
																		<div class="col-xs-10 col-sm-6">
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="编码"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<%-- <div class='input-group' style='margin:8px'>
																		<label for="productCodeTxt" class="input-group-text ems-input-label">
																		  产品型号（大型号）</label>
	
																		
																			
																				<springform:input type="text"  id='productCodeTxt' path="productCode"  placeholder="产品型号（大型号）"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div> --%>
												
												
												
												<div class='input-group' style='margin:8px'>
																	<label for="highlandCheckbox" class="col-xs-5 col-sm-3 control-label no-padding-right">
																	 适用高海拔</label>

																	<div class="col-xs-4 col-sm-2">
																		
																			<springform:checkbox id="highlandCheckbox"  path='highland'  class="form-control"/>
																		</span>
																	</div>
																	<label for="functioncarCheckbox" class="col-xs-4 col-sm-2 control-label no-padding-left">
																	 属于隔离车</label>

																	<div class="col-xs-2 col-sm-1">
																		
																			<springform:checkbox id="functioncarCheckbox"  path='functioncar'  class="form-control"/>
																		</span>
																	</div>
																	
											</div>
											
												<div class='input-group' style='margin:8px'>
												                        <label for="ratedVoltageTxt" class="col-xs-5 col-sm-3 control-label no-padding-right">
																		  额定电压(KV)</label>
	
																		<div class="col-xs-4 col-sm-2">
																			
																				<springform:select id='ratedVoltageTxt' path="ratedVoltage"  items="${ratedVoltages}" itemValue="value"  itemLabel="nameCn" >
																				  
																				</springform:select>
																			</span>
																		</div>
																		<label for="frameModelTxt" class="col-xs-4 col-sm-2 control-label no-padding-left">
																		  框架型号</label>
	
																		<div class="col-xs-4 col-sm-2">
																			
																				<springform:select  id='frameModelTxt' path="frameModel"  items="${frameModels}" itemValue="value" itemLabel="nameCn">
																				   
																				</springform:select>
																			</span>
																		</div>
																		
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="heightTxt" class="input-group-text ems-input-label">
																		  整体高度(mm)</label>
	
																		<div class="col-xs-4 col-sm-2">
																			
																				<springform:input type="text"  id='heightTxt' path="height"  placeholder="整体高度(mm)"  class="form-control "  />
																				
																			</span>
																		</div>
																		<label for="depthTxt" class="col-xs-4 col-sm-2 control-label no-padding-left">
																		  深度(mm)</label>
	
																		<div class="col-xs-4 col-sm-2">
																			
																				<springform:input type="text"  id='depthTxt' path="depth"   class="form-control "  />
																				
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="ratedCurrentTxt" class="input-group-text ems-input-label">
																		  额定电流序列（A）</label>
	
																		<div class="col-xs-10 col-sm-6">
																			
																				<springform:input type="text"  id='ratedCurrentListTxt' path="ratedCurrentList"  placeholder="额定电流（A）"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedShortcutSwcurrentTxt" class="input-group-text ems-input-label">
																		  额定短路开断电流系列(KA)</label>
	
																		<div class="col-xs-10 col-sm-6">
																			
																				<springform:input type="text"  id='ratedShortcutSwcurrentListTxt' path="ratedShortcutSwcurrentList"  placeholder="额定短路开断电流(KA)"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="pollProviderTxt" class="input-group-text ems-input-label">
																		  极柱供应商编码</label>
	
																		<div class="col-xs-10 col-sm-6">
																			
																				<springform:input type='text' id='pollProviderTxt' path="pollProvider"      class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="phraseDistanceTxt" class="col-xs-3 col-sm-3 control-label no-padding-right">
																		  相间距(mm)</label>
	
																		<div class="col-xs-4 col-sm-2">
																			
																				<springform:input type="text"  id='phraseDistanceTxt' path="phraseDistance"  placeholder="相间距(mm)"  class="form-control "  />
																				
																			</span>
																		</div>
																		<label for="contactUpdownDistanceTxt" class="col-xs-4 col-sm-2 control-label no-padding-left">
																		  上下触头间距(mm)</label>
	
																		<div class="col-xs-4 col-sm-2">
																			
																				<springform:input type="text"  id='contactUpdownDistanceTxt' path="contactUpdownDistance"  placeholder="上下触头间距(mm)"  class="form-control "  />
																				
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="contactGroundDistanceTxt" class="input-group-text ems-input-label">
																		  下触头到壳体底部距离(mm)</label>
	
																		<div class="col-xs-4 col-sm-2">
																			
																				<springform:input type="text"  id='contactGroundDistanceTxt' path="contactGroundDistance"  placeholder="下触头到壳体底部距离(mm)"  class="form-control "  />
																				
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
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					//formdata.append('productCode',$('#productCodeTxt').val());
					formdata.append('frameModel',$('#frameModelTxt').val());
					formdata.append('ratedCurrentList',$('#ratedCurrentListTxt').val());
					formdata.append('ratedShortcutSwcurrentList',$('#ratedShortcutSwcurrentListTxt').val());
					formdata.append('pollProvider',$('#pollProviderTxt').val());
					formdata.append('ratedVoltage',$('#ratedVoltageTxt').val());
					formdata.append('phraseDistance',$('#phraseDistanceTxt').val());
					formdata.append('contactUpdownDistance',$('#contactUpdownDistanceTxt').val());
					formdata.append('contactGroundDistance',$('#contactGroundDistanceTxt').val());
					formdata.append('height',$('#heightTxt').val());
					formdata.append('depth',$('#depthTxt').val());
					if($('#highlandCheckbox').is(':checked')){
	              	       
	                  	   formdata.append('highland',true);
	                   }else{
	                	      
	                  	   formdata.append('highland',false);
	                  } 
					
					if($('#functioncarCheckbox').is(':checked')){
	             	       
	                  	   formdata.append('functioncar',true);
	                   }else{
	                	      
	                  	   formdata.append('functioncar',false);
	                  } 

                    var actionUrl= "<%=request.getContextPath()%>/bas/ajaxSaveBreakerParameterDetail.ef";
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
				        	   //$('#messageDiv').html('保存成功');
				        	    showNotify();
				        	    edit_breakerParameter_dialog.dialog("close");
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

</script>				

