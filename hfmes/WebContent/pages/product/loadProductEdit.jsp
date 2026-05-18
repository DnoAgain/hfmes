<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@include file="/common/including.jsp"%> 
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="loadProduct" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="containerCodeTxt" class="input-group-text ems-input-label">
																		  托盘型号编码，数字1,2,3. （0表示无效)</label>
	
																		
																			
																				<springform:input type="text"  id='containerCodeTxt' path="containerCode"  placeholder="托盘型号编码，数字1,2,3. （0表示无效)"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="productlineCodeTxt" class="input-group-text ems-input-label">
																		  生产线编码,默认'P0001'</label>
	
																		
																			
																				<springform:input type="text"  id='productlineCodeTxt' path="productlineCode"  placeholder="生产线编码,默认'P0001'"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="serialCodeTxt" class="input-group-text ems-input-label">
																		  产品序列号</label>
	
																		
																			
																				<springform:input type="text"  id='serialCodeTxt' path="serialCode"  placeholder="产品序列号"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="productTypeTxt" class="input-group-text ems-input-label">
																		  产品型号，对应(breaker.code)</label>
	
																		
																			
																				<springform:input type="text"  id='productTypeTxt' path="productType"  placeholder="产品型号，对应(breaker.code)"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="workstationFlowTxt" class="input-group-text ems-input-label">
																		  工位序列</label>
	
																		
																			
																				<springform:input type="text"  id='workstationFlowTxt' path="workstationFlow"    class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="turnonVoltageTxt" class="input-group-text ems-input-label">
																		  合闸系安全电压(V)</label>
	
																		
																			
																				<springform:input type="text"  id='turnonSafeVoltageTxt' path="turnonSafeVoltage"  placeholder="合闸系安全电压(V)"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="turnoffVoltageTxt" class="input-group-text ems-input-label">
																		  分闸系安全电压(V)</label>
	
																		
																			
																				<springform:input type="text"  id='turnoffVoltageTxt' path="turnoffSafeVoltage"  placeholder="分闸系安全电压(V)"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="storageVoltageTxt" class="input-group-text ems-input-label">
																		  储能电机电压(V)</label>
	
																		
																			
																				<springform:input type="text"  id='storageVoltageTxt' path="storageVoltage"  placeholder="储能电机电压(V)"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="lockTxt" class="input-group-text ems-input-label">
																		  合闸回路闭锁电磁铁(Y1)（是否带有闭锁） 1:有 0：无</label>
	
																		
																			
																				<springform:input type="text"  id='lockTxt' path="lock"  placeholder="合闸回路闭锁电磁铁(Y1)（是否带有闭锁） 1:有 0：无"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="readTxt" class="input-group-text ems-input-label">
																		  是否已经被调度系统读取</label>
	
																		
																			
																				<springform:input type="text"  id='readTxt' path="read"  placeholder="是否已经被调度系统读取"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="phrasewithstandVoltageTxt" class="input-group-text ems-input-label">
																		  相间耐压值</label>
	
																		
																			
																				<springform:input type="text"  id='phrasewithstandVoltageTxt' path="phrasewithstandVoltage"  placeholder="相间耐压值"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="groundwithstandVoltageTxt" class="input-group-text ems-input-label">
																		  对地耐压值</label>
	
																		
																			
																				<springform:input type="text"  id='groundwithstandVoltageTxt' path="groundwithstandVoltage"  placeholder="对地耐压值"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="phraseDistanceTxt" class="input-group-text ems-input-label">
																		  相间距(mm)</label>
	
																		
																			
																				<springform:input type="text"  id='phraseDistanceTxt' path="phraseDistance"  placeholder="相间距(mm)"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="updownDistanceTxt" class="input-group-text ems-input-label">
																		  上下触头的间距</label>
	
																		
																			
																				<springform:input type="text"  id='updownDistanceTxt' path="updownDistance"  placeholder="上下触头的间距"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="downshellDistanceTxt" class="input-group-text ems-input-label">
																		  下触头到壳体间距(mm)</label>
	
																		
																			
																				<springform:input type="text"  id='downshellDistanceTxt' path="downshellDistance"  placeholder="下触头到壳体间距(mm)"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="armLengthTxt" class="input-group-text ems-input-label">
																		  触臂长度(mm)</label>
	
																		
																			
																				<springform:input type="text"  id='armLengthTxt' path="armLength"  placeholder="触臂长度(mm)"  class="form-control "  />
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
					formdata.append('containerCode',$('#containerCodeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('productlineCode',$('#productlineCodeTxt').val());
					formdata.append('serialCode',$('#serialCodeTxt').val());
					formdata.append('productType',$('#productTypeTxt').val());
					formdata.append('workstationFlow',$('#workstationFlowTxt').val());
					formdata.append('turnonSafeVoltage',$('#turnonSafeVoltageTxt').val());
					formdata.append('turnoffSafeVoltage',$('#turnoffSafeVoltageTxt').val());
					formdata.append('storageVoltage',$('#storageVoltageTxt').val());
					formdata.append('lock',$('#lockTxt').val());
					formdata.append('read',$('#readTxt').val());
					formdata.append('phrasewithstandVoltage',$('#phrasewithstandVoltageTxt').val());
					formdata.append('groundwithstandVoltage',$('#groundwithstandVoltageTxt').val());
					formdata.append('phraseDistance',$('#phraseDistanceTxt').val());
					formdata.append('updownDistance',$('#updownDistanceTxt').val());
					formdata.append('downshellDistance',$('#downshellDistanceTxt').val());
					formdata.append('armLength',$('#armLengthTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/product/ajaxSaveLoadProductDetail.ef";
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

