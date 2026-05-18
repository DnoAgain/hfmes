<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@include file="/common/including.jsp"%> 

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="productPlanDetailOutput" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  产品型号</label>
	
																		
																			
																			    <label  id='productTypeTxt'  class="form-control " >${productPlanDetailOutput.planDetail.nameCn}  ${productPlanDetailOutput.planDetail.productCode}/${productPlanDetailOutput.planDetail.ratedCurrent}-${productPlanDetailOutput.planDetail.ratedShortcutSwcurrent}
																				</label>
																			</span>
																		</div>
																		
												</div>
												
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="planCodeTxt" class="input-group-text ems-input-label">
																		  计划单号</label>
	
																		
																			
																			   <label  id='planCodeTxt'   class="form-control ">${productPlanDetailOutput.planCode}</label>
																				
																			</span>
																		</div>
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="serialNoTxt" class="input-group-text ems-input-label">
																		    产品编号</label>
	
																		
																			
																				<springform:input type="text"  id='serialNoTxt' path="code"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="orderCodeTxt" class="input-group-text ems-input-label">
																		  合同编号</label>
	
																		
																			
																				<springform:input type="text"  id='orderCodeTxt' path="planDetail.orderNo"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="orderCodeTxt" class="input-group-text ems-input-label">
																		  客户名称</label>
	
																		
																			
																				<springform:input type="text"  id='customerNameCnTxt' path="planDetail.customerNameCn"    class="form-control "  />
																				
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
                    var serialCode=$('#serialNoTxt').val().toUpperCase().trim();
                    var orderCode=$('#orderCodeTxt').val().toUpperCase().trim();
                    var customerNameCn=$('#customerNameCnTxt').val().trim();
                    if(serialCode.length<2){
                    	Message.showWarning("产品编号不能少于2位");
                    	return;
                    }
                    if(orderCode.length<2){
                    	Message.showWarning("合同编号不能少于2位");
                    	return;
                    }
                    
                    if(customerNameCn.length<2){
                    	Message.showWarning("客户名称不能少于2位");
                    	return;
                    }
                    
                    var  formdata = new FormData();
					formdata.append('id',$('#idTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('serialCode',serialCode);
					formdata.append('orderCode',orderCode);
					formdata.append('customerNameCn',customerNameCn);
                   

                    var actionUrl= "<%=request.getContextPath()%>/product/transferProductOrder.ef";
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

