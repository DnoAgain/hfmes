<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="productPlanBreaker" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  编号</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"   class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="wbsTxt" class="input-group-text ems-input-label">
																		  WBS</label>
	
																		
																			
																				<springform:input type="text"  id='wbsTxt' path="wbs"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="asnTxt" class="input-group-text ems-input-label">
																		   A极柱编号</label>
	
																		
																			
																				<springform:input type="text"  id='asnTxt' path="asn"   class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="bsnTxt" class="input-group-text ems-input-label">
																		  B极柱编号</label>
	
																		
																			
																				<springform:input type="text"  id='bsnTxt' path="bsn"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="csnTxt" class="input-group-text ems-input-label">
																		  C相极柱编号</label>
	
																		
																			
																				<springform:input type="text"  id='csnTxt' path="csn"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="jasnTxt" class="input-group-text ems-input-label">
																		  A相绝缘拉杆</label>
	
																		
																			
																				<springform:input type="text"  id='jasnTxt' path="jasn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="lijua1Txt" class="input-group-text ems-input-label">
																		  压缩0.5mm时力矩</label>
	
																		
																			
																				<springform:input type="text"  id='lijua1Txt' path="lijua1"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="lijua2Txt" class="input-group-text ems-input-label">
																		  压缩3mm时力矩</label>
	
																		
																			
																				<springform:input type="text"  id='lijua2Txt' path="lijua2"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="jbsnTxt" class="input-group-text ems-input-label">
																		  B相绝缘拉杆</label>
	
																		
																			
																				<springform:input type="text"  id='jbsnTxt' path="jbsn"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="lijub1Txt" class="input-group-text ems-input-label">
																		  压缩0.5mm时力矩</label>
	
																		
																			
																				<springform:input type="text"  id='lijub1Txt' path="lijub1"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="lijub2Txt" class="input-group-text ems-input-label">
																		  压缩3mm时力矩</label>
	
																		
																			
																				<springform:input type="text"  id='lijub2Txt' path="lijub2"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="jcsnTxt" class="input-group-text ems-input-label">
																		  C相绝缘拉杆</label>
	
																		
																			
																				<springform:input type="text"  id='jcsnTxt' path="jcsn"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="lijuc1Txt" class="input-group-text ems-input-label">
																		  压缩0.5mm时力矩</label>
	
																		
																			
																				<springform:input type="text"  id='lijuc1Txt' path="lijuc1"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="lijuc2Txt" class="input-group-text ems-input-label">
																		  压缩3mm时力矩</label>
	
																		
																			
																				<springform:input type="text"  id='lijuc2Txt' path="lijuc2"    class="form-control "  />
																				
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
					formdata.append('qty',1);
					formdata.append('wbs',$('#wbsTxt').val());
					formdata.append('asn',$('#asnTxt').val());
					formdata.append('bsn',$('#bsnTxt').val());
					formdata.append('csn',$('#csnTxt').val());
					formdata.append('jasn',$('#jasnTxt').val());
					formdata.append('jbsn',$('#jbsnTxt').val());
					formdata.append('jcsn',$('#jcsnTxt').val());
					formdata.append('depth',$('#depthTxt').val());
					formdata.append('sortNo',$('#sortNoTxt').val());
					
					formdata.append('lijua1',$('#lijua1Txt').val());
					formdata.append('lijua2',$('#lijua2Txt').val());
					
					formdata.append('lijub1',$('#lijub1Txt').val());
					formdata.append('lijub2',$('#lijub2Txt').val());
					
					formdata.append('lijuc1',$('#lijuc1Txt').val());
					formdata.append('lijuc2',$('#lijuc2Txt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/product/ajaxSaveProductPlanBreakerDetail.ef";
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
				        	    edit_productPlanBreaker_dialog.dialog("close");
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

