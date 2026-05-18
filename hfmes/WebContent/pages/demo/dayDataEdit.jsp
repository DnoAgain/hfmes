<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="dayData" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  编码</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('codeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="planQtyTxt" class="input-group-text ems-input-label">
																		  计划数</label>
	
																		
																			
																				<springform:input type="text"  id='planQtyTxt' path="planQty"   class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('planQtyTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="completeQtyTxt" class="input-group-text ems-input-label">
																		  完成数</label>
	
																		
																			
																				<springform:input type="text"  id='completeQtyTxt' path="completeQty"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('completeQtyTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="onlineCountTxt" class="input-group-text ems-input-label">
																		  上线数</label>
	
																		
																			
																				<springform:input type="text"  id='onlineCountTxt' path="onlineCount"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('platformCountTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="offlineCountTxt" class="input-group-text ems-input-label">
																		  下线数</label>
	
																		
																			
																				<springform:input type="text"  id='offlineCountTxt' path="offlineCount"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('platformCountTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="workingCountTxt" class="input-group-text ems-input-label">
																		  在加工数</label>
	
																		
																			
																				<springform:input type="text"  id='workingCountTxt' path="workingCount"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('workingCountTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="platformCountTxt" class="input-group-text ems-input-label">
																		  在线托盘数</label>
	
																		
																			
																				<springform:input type="text"  id='platformCountTxt' path="platformCount"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('platformCountTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="averProduceTxt" class="input-group-text ems-input-label">
																		  平均生产节拍(0.1min)</label>
	
																		
																			
																				<springform:input type="text"  id='averProduceTxt' path="averProduce"   class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('averProduceTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="averMoheTxt" class="input-group-text ems-input-label">
																		  平均磨合时间(0.1min)</label>
	
																		
																			
																				<springform:input type="text"  id='averMoheTxt' path="averMohe"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('averMoheTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="averTexingTxt" class="input-group-text ems-input-label">
																		  平均特性测试时间(0.1min)</label>
	
																		
																			
																				<springform:input type="text"  id='averTexingTxt' path="averTexing"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('averTexingTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="averHijianTxt" class="input-group-text ems-input-label">
																		  平均氦检时间(0.1min)</label>
	
																		
																			
																				<springform:input type="text"  id='averHijianTxt' path="averHijian"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('averHijianTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="averNaiyaTxt" class="input-group-text ems-input-label">
																		  平均耐压时间(0.1min)</label>
	
																		
																			
																				<springform:input type="text"  id='averNaiyaTxt' path="averNaiya"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('averNaiyaTxt')"></i>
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
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('reportDate',$('#reportDateTxt').val());
					formdata.append('planQty',$('#planQtyTxt').val());
					formdata.append('completeQty',$('#completeQtyTxt').val());
					formdata.append('onlineCount',$('#onlineCountTxt').val());
					formdata.append('offlineCount',$('#offlineCountTxt').val());
					formdata.append('workingCount',$('#workingCountTxt').val());
					formdata.append('platformCount',$('#platformCountTxt').val());
					
					formdata.append('workingQty',0);
					formdata.append('qcPassed',0);
					formdata.append('averMohe',$('#averMoheTxt').val());
					formdata.append('averChubi',0);
					formdata.append('averNaiya',$('#averNaiyaTxt').val());
					formdata.append('averTexing',$('#averTexingTxt').val());
					formdata.append('averHijian',$('#averHijianTxt').val());
					formdata.append('averEndtest',0);
					formdata.append('averProduce',$('#averProduceTxt').val());
					formdata.append('plansTodo',0);
                   

                    var actionUrl= "<%=request.getContextPath()%>/demo/ajaxSaveDayDataDetail.ef";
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
				        	    edit_dayData_dialog.dialog("close");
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

