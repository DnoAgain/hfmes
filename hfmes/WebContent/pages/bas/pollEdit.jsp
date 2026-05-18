<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="poll" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											    <div class='input-group' style='margin:8px'>
																		<label for="providerTxt" class="input-group-text ems-input-label">
																		  供应商</label>
	
																		
																			
																				<springform:select type="text"  id='providerTxt' path="provider.code"  class="form-control " 
																				   items="${pollProviderList}" itemLabel="nameCn"  
                                                                                     itemValue="code"  >
																				  
																				</springform:select>
																			</span>
																		</div>
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  型号</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"    class="form-control "  />
																				
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="closedTxt" class="input-group-text ems-input-label">
																		  是固封极柱</label>
	
																		<div class="col-xs-10 col-sm-1">
																			
																				<springform:checkbox  id='closedTxt' path="closed"    class="form-control "  />
																				
																			</span>
																		</div>
																		<label for="closedTxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  适于高海拔</label>
	
																		<div class="col-xs-10 col-sm-1">
																			
																				<springform:checkbox  id='highlandTxt' path="highland"  class="form-control "  />
																				
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="ratedValtageTxt" class="input-group-text ems-input-label">
																		  额定电压(KV)</label>
	
																		
																			
																				<springform:select   id='ratedVoltageTxt' path="ratedVoltage"  items="${ratedVoltages}" itemValue="value"  itemLabel="nameCn" class="form-control "  />
																				
																			</span>
																		</div>
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedCurrentTxt" class="input-group-text ems-input-label">
																		  额定电流(A)</label>
	
																		
																			
																				<springform:select  id='ratedCurrentTxt' path="ratedCurrent"  items="${ratedCurrents}" itemValue="value"  itemLabel="nameCn"   class="form-control "  />
																				
																			</span>
																		</div>
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedShortcutSwcurrentTxt" class="input-group-text ems-input-label">
																		  额定短路开断电流 (KA)</label>
	
																		
																			
																				<springform:select  id='ratedShortcutSwcurrentTxt' path="ratedShortcutSwcurrent"  items="${ratedShortsCurrents}" itemValue="value"  itemLabel="nameCn"  class="form-control "  />
																				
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
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                    if($('#closedTxt').is(':checked')){
              	       
	                  	   formdata.append('cloesed',true);
	                   }else{
	                	      
	                  	   formdata.append('closed',false);
	                  } 
                    
                    if($('#highlandTxt').is(':checked')){
               	       
	                  	   formdata.append('highland',true);
	                   }else{
	                	      
	                  	   formdata.append('highland',false);
	                  } 
                    
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('ratedVoltage',$('#ratedVoltageTxt').val());
					formdata.append('ratedCurrent',$('#ratedCurrentTxt').val());
					formdata.append('ratedShortcutSwcurrent',$('#ratedShortcutSwcurrentTxt').val());
					formdata.append('providerCode',$('#providerTxt').val());
					formdata.append('closed',$('#closedTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/bas/ajaxSavePollDetail.ef";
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
				        	    edit_poll_dialog.dialog("close");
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

