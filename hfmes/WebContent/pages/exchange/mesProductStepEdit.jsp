<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="mesProductStep" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  抽屉SN</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"    class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="workStationTxt" class="input-group-text ems-input-label">
																		 工位</label>
	
																		
																			
																				<springform:input type="text"  id='workStationTxt' path="workStation"   class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="enterDatetimeTxt" class="input-group-text ems-input-label">
																		  进入时间[2019/03/04 01:02:03]</label>
	
																		
																			
																				<springform:input type="text"  id='enterDatetimeTxt' path="enterDatetime"    class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="exitDatetimeTxt" class="input-group-text ems-input-label">
																		  离开时间[2019/03/04 01:02:03]</label>
	
																		
																			
																				<springform:input type="text"  id='exitDatetimeTxt' path="exitDatetime"    class="form-control "  />
																				<i class="icon-retweet"></i>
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
					formdata.append('code',$.trim($('#codeTxt').val()));
					formdata.append('workStation',$('#workStationTxt').val());
					formdata.append('enterDatetime',$('#enterDatetimeTxt').val());
					formdata.append('exitDatetime',$('#exitDatetimeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					
                   

                    var actionUrl= "<%=request.getContextPath()%>/exchange/ajaxSaveMesProductStepDetail.ef";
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
				        	    //$("#versionTxt").val(data.returnVersion);
				        	   //$("#idTxt").val(data.retObject.id);
				        	    showNotify();
				        	    edit_mesProductStep_dialog.dialog("close");
				        	    reloadDataGrid();
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>		

<script type="text/javascript">
function showNotify(){
	 Message.showNotify("保存成功",1000);
}

</script>	

<script>
var enterDatetime=  "${mesProductStep.enterDatetime}";


jQuery(function($){	
	if(enterDatetime.length>1){
		
		enterDatetime = enterDatetime.replace(/-/g,"/");
		$("#enterDatetimeTxt").val(enterDatetime);
		
	}
	
	
});	

var exitDatetime=  "${mesProductStep.exitDatetime}";


jQuery(function($){	
	if(exitDatetime.length>1){
		
		exitDatetime = exitDatetime.replace(/-/g,"/");
		$("#exitDatetimeTxt").val(exitDatetime);
		
	}
	
	
});	

