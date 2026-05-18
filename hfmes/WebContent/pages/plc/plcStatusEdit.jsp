<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="plcStatus" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='macAddrTxt' path="macAddr"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='platformCodeTxt' path="platformCode"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='targetAddrTxt' path="targetAddr"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='fullIndicationTxt' path="fullIndication"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='workReadyTxt' path="workReady"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='workCompleteTxt' path="workComplete"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='enterableTxt' path="enterable"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='enteringTxt' path="entering"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='exitableTxt' path="exitable"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='exitingTxt' path="exiting"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='int1Txt' path="int1"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='int2Txt' path="int2"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='mesControlTxt' path="mesControl"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='plcStartTxt' path="plcStart"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='plcAskStopTxt' path="plcAskStop"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='boolean2Txt' path="boolean2"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='boolean1Txt' path="boolean1"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='codeTxt' path="code"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='wkNamecnTxt' path="wkNamecn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='seqMacAddrTxt' path="seqMacAddr"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='mesCodeTxt' path="mesCode"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='errorCodesTxt' path="errorCodes"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='productTypeTxt' path="productType"  placeholder="BLANKFORREADY"  class="form-control "  />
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
                   
					formdata.append('macAddr',$('#macAddrTxt').val());
					formdata.append('platformCode',$('#platformCodeTxt').val());
					formdata.append('targetAddr',$('#targetAddrTxt').val());
					formdata.append('fullIndication',$('#fullIndicationTxt').val());
					formdata.append('workReady',$('#workReadyTxt').val());
					formdata.append('workComplete',$('#workCompleteTxt').val());
					formdata.append('enterable',$('#enterableTxt').val());
					formdata.append('entering',$('#enteringTxt').val());
					formdata.append('exitable',$('#exitableTxt').val());
					formdata.append('exiting',$('#exitingTxt').val());
					formdata.append('int1',$('#int1Txt').val());
					formdata.append('int2',$('#int2Txt').val());
					formdata.append('mesControl',$('#mesControlTxt').val());
					formdata.append('plcStart',$('#plcStartTxt').val());
					formdata.append('plcAskStop',$('#plcAskStopTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('boolean2',$('#boolean2Txt').val());
					formdata.append('boolean1',$('#boolean1Txt').val());
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('wkNamecn',$('#wkNamecnTxt').val());
					formdata.append('seqMacAddr',$('#seqMacAddrTxt').val());
					formdata.append('mesCode',$('#mesCodeTxt').val());
					formdata.append('errorCodes',$('#errorCodesTxt').val());
					formdata.append('productType',$('#productTypeTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/plc/ajaxSavePlcStatusDetail.ef";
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
				        	    edit_plcStatus_dialog.dialog("close");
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

