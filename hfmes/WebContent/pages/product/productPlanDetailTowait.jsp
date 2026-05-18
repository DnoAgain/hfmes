<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@include file="/common/including.jsp"%> 

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="toConfirmObject" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='productDetailId'  path="productDetailId" class="form-control"  />
											
											
											
											
											
												<div class='input-group' style='margin:8px'>
																	<label for="haveLockCheckbox" class="input-group-text ems-input-label">
																	 含合闸闭锁</label>

																	
																		
																			<springform:select id="haveLockCheckbox"   path='haveLock'  class="form-control">
																			  <springform:option  value='1'>是</springform:option>
																			   <springform:option  value='0'>否</springform:option>
																			   <springform:option  value='-1'>待定</springform:option>
																			</springform:select> 
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
												
											<div class='input-group' style='margin:8px'>
																	<label for="carLockCheckbox" class="input-group-text ems-input-label">
																	 含小车闭锁</label>

																	
																		
																			
																			<springform:select id="carLockCheckbox"   path='carLock' class="form-control">
																			   <springform:option  value='1'>是</springform:option>
																			   <springform:option  value='0'>否</springform:option>
																			   <springform:option  value='-1'>待定</springform:option>
																			</springform:select>
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											<div class='input-group' style='margin:8px'>
																	<label for="skipEnableCheckbox" class="input-group-text ems-input-label">
																	 防跳设置</label>

																	
																		
																			<springform:select id="skipEnableCheckbox"   path='skipEnable' class="form-control">
																			   <springform:option value='1'>是</springform:option>
																			   <springform:option  value='0'>否</springform:option>
																			   <springform:option  value='-1'>待定</springform:option>
																			</springform:select>
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											<div class='input-group' style='margin:8px'>
																		<label for="secondCircuitTxt" class="input-group-text ems-input-label">
																		  二次回路原理图</label>
	
																		
																			
																			
																				  <springform:select  path="secondCircuit"
																				 class="form-control" id='secondCircuitTxt'
																				 items="${secondCircuitList}" itemLabel="nameCn"  
                                                                                     itemValue="value">
																				 </springform:select> 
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
	     $("#serialNoTxt").focus();
         $( "#saveBtn" ).on('click', function(e){
        	       
                    
                    
                    var  formdata = new FormData();
					formdata.append('productDetaiId',$('#productDetailId').val());
					formdata.append('haveLock',$('#haveLockCheckbox').val());
					formdata.append('carLock',$("#carLockCheckbox").val());
					formdata.append('skipEnable',$("#skipEnableCheckbox").val());
					formdata.append('secondCircuit',$("#secondCircuitTxt").val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/product/saveConfirmToWait.ef";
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
				        	   $('#messageDiv').html('保存成功');
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>						

