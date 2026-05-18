<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="productTestHead" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  产品序列号</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="产品序列号"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  型号中文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="型号中文名"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  英文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="英文名"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="testTypeTxt" class="input-group-text ems-input-label">
																		  类型，1-磨合测试 2-耐压测试 ，3-特性测试 ，4-终检</label>
	
																		
																			
																				<springform:input type="text"  id='testTypeTxt' path="testType"  placeholder="类型，1-磨合测试 2-耐压测试 ，3-特性测试 ，4-终检"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="startTimeTxt" class="input-group-text ems-input-label">
																		  测试开始时间</label>
	
																		
																			
																				<springform:input type="text"  id='startTimeTxt' path="startTime"  placeholder="测试开始时间"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="endTimeTxt" class="input-group-text ems-input-label">
																		  测试结束时间</label>
	
																		
																			
																				<springform:input type="text"  id='endTimeTxt' path="endTime"  placeholder="测试结束时间"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="resultTxt" class="input-group-text ems-input-label">
																		  测试结果，1－通过， 0-不通过</label>
	
																		
																			
																				<springform:input type="text"  id='resultTxt' path="result"  placeholder="测试结果，1－通过， 0-不通过"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="workstationCodeTxt" class="input-group-text ems-input-label">
																		  测试工作站编码</label>
	
																		
																			
																				<springform:input type="text"  id='workstationCodeTxt' path="workstationCode"  placeholder="测试工作站编码"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="recordIdTxt" class="input-group-text ems-input-label">
																		  测试id(product_breaker_breakerin_test.id, chracters_test.id)</label>
	
																		
																			
																				<springform:input type="text"  id='recordIdTxt' path="recordId"  placeholder="测试id(product_breaker_breakerin_test.id, chracters_test.id)"  class="form-control "  />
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
                   
					formdata.append('code',$('#codeTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('testType',$('#testTypeTxt').val());
					formdata.append('startTime',$('#startTimeTxt').val());
					formdata.append('endTime',$('#endTimeTxt').val());
					formdata.append('result',$('#resultTxt').val());
					formdata.append('id',$('#idTxt').val());
					formdata.append('workstationCode',$('#workstationCodeTxt').val());
					formdata.append('recordId',$('#recordIdTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/qc/ajaxSaveProductTestHeadDetail.ef";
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

<script type="text/javascript">
function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
}

</script>				

