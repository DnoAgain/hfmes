<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="springform"
	uri="http://www.springframework.org/tags/form"%>
<style>
.selectcss {
	width: 200px !important;
}

.stcss {
	width: 300px !important;
}
</style>

    <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="factory" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											<div class='input-group mb-3' style='margin:8px'>
																	<label for="codeTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.factoryCode'/></label>

																	
																			<springform:input type="text" id='codeTxt'  path="code" class="form-control" placeholder="Factory Code" />
																			
																		
											</div>
											
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameCnTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.chineseName'/></label>

																	
																			<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="Chinese name"  class="form-control "  />
																			
																		
																	
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.englishName'/></label>

																
																			<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="English Name"  class="form-control "  />
																			
																		
											</div>
											
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	  地址</label>

																	
																			<springform:input type="text"  id='addressTxt' path="address"  placeholder=""  class="form-control "  />
																			
																		
																	
											</div>
											
											
											<div class='input-group' style='margin:8px'>
																	<label for="isDefault" class="input-group-text ems-input-label">
																	  是否默认工厂</label>

																	
																		    <springform:checkbox path='isDefault' id="isDefaultCheckbox" class="form-control " />
																		       
																		   
																		
																	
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
	 Message.showNotify("保存成功",8000);
}
</script>	
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){
        	           
        	           
                    
                    var  formdata = new FormData();
                    formdata.append('code',$('#codeTxt').val().toUpperCase());
                    formdata.append('nameCn',$('#nameCnTxt').val());
                    formdata.append('nameEn',$('#nameEnTxt').val());
                    formdata.append('address',$('#addressTxt').val());
                    	if($('#isDefaultCheckbox').is(':checked')){	   
 	            	       formdata.append('isDefault',true);
 	                }else{
 	                
 	            	      formdata.append('isDefault',false);
 	                } 
                    
                    formdata.append('id',$('#idTxt').val());
                    formdata.append('version',$('#versionTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/bas/ajaxSaveFactoryDetail.ef";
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
						        	   edit_factory_dialog.dialog("close");
						         }  
				        	
				        }/***end success data ***/  
				    });   
          });//end click
});//end ready

</script>						

