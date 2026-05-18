<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="productSerialcode" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											<springform:input type="hidden" id="numberCodeTxt" path="numberCode"/>
											
											
											
											
												<%-- <div class='input-group' style='margin:8px'>
																		<label for="numberCodeTxt" class="input-group-text ems-input-label">
																		  数字编号</label>
	
																		
																			
																				<springform:input type="text"  id='numberCodeTxt' path="numberCode"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div> --%>
												<div class='input-group' style='margin:8px'>
																		<label for="serialCodeTxt" class="input-group-text ems-input-label">
																		  产品编号</label>
	
																		
																			
																				<springform:input type="text"  id='serialCodeTxt' path="serialCode"   class="form-control "  />
																				
																			</span>
																		</div>
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="inUsedTxt" class="input-group-text ems-input-label">
																		  在用</label>
	
																		
																			
																				
																				<springform:checkbox id="inUsedTxt"  path='inUsed'  class="form-control"/>
																				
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
                   
					//formdata.append('numberCode',$('#numberCodeTxt').val());
					formdata.append('id',$('#idTxt').val());
					formdata.append("numberCode",$("#numberCodeTxt").val());
					formdata.append('serialCode',$('#serialCodeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					
					if($('#inUsedTxt').is(':checked')){
	             	       
	                  	   formdata.append('inUsed',true);
	                   }else{
	                	      
	                  	   formdata.append('inUsed',false);
	                  } 
					
                   

                    var actionUrl= "<%=request.getContextPath()%>/product/ajaxSaveProductSerialcodeDetail.ef";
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
				        	    edit_productSerialcode_dialog.dialog("close");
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

