<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="plineStatus" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('codeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nameCnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nameEnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv1CurrentposTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv1CurrentposTxt' path="agv1Currentpos"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv1CurrentposTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv1TargetTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv1TargetTxt' path="agv1Target"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv1TargetTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv1TasknumTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv1TasknumTxt' path="agv1Tasknum"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv1TasknumTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv1FromTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv1FromTxt' path="agv1From"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv1FromTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv1ToTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv1ToTxt' path="agv1To"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv1ToTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv1PlatformTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv1PlatformTxt' path="agv1Platform"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv1PlatformTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv2CurrentposTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv2CurrentposTxt' path="agv2Currentpos"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv2CurrentposTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv2TargetTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv2TargetTxt' path="agv2Target"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv2TargetTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv2TasknumTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv2TasknumTxt' path="agv2Tasknum"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv2TasknumTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv2FromTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv2FromTxt' path="agv2From"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv2FromTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv2ToTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv2ToTxt' path="agv2To"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv2ToTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="agv2PlatformTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='agv2PlatformTxt' path="agv2Platform"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('agv2PlatformTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="platformLongNumTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='platformLongNumTxt' path="platformLongNum"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('platformLongNumTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="platformShortNumTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='platformShortNumTxt' path="platformShortNum"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('platformShortNumTxt')"></i>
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
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('agv1Currentpos',$('#agv1CurrentposTxt').val());
					formdata.append('agv1Target',$('#agv1TargetTxt').val());
					formdata.append('agv1Tasknum',$('#agv1TasknumTxt').val());
					formdata.append('agv1From',$('#agv1FromTxt').val());
					formdata.append('agv1To',$('#agv1ToTxt').val());
					formdata.append('agv1Platform',$('#agv1PlatformTxt').val());
					formdata.append('agv2Currentpos',$('#agv2CurrentposTxt').val());
					formdata.append('agv2Target',$('#agv2TargetTxt').val());
					formdata.append('agv2Tasknum',$('#agv2TasknumTxt').val());
					formdata.append('agv2From',$('#agv2FromTxt').val());
					formdata.append('agv2To',$('#agv2ToTxt').val());
					formdata.append('agv2Platform',$('#agv2PlatformTxt').val());
					formdata.append('platformLongNum',$('#platformLongNumTxt').val());
					formdata.append('platformShortNum',$('#platformShortNumTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/plc/ajaxSavePlineStatusDetail.ef";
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
				        	    edit_plineStatus_dialog.dialog("close");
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

