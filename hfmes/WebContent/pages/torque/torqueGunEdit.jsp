<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="torqueGun" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group"  style="display:none">
																					<span class="input-group-text ems-input-label"> BLANKFORREADY</span>
																						<springform:input type="text"  id='macAddrTxt' path="macAddr"  placeholder="BLANKFORREADY"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label">型号</span>
																						<springform:input type="text"  id='typeTxt' path="type"  placeholder=""  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label">编码</span>
																						<springform:input type="text"  id='codeTxt' path="code"  placeholder=""  class="form-control "  />
																				</div>
													</div>
												</div>
												
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label"> 扭矩枪名称</span>
																						<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="请输入扭矩枪名称"  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label">控制器编号</span>
																						<springform:input type="text"  id='controlCodeTxt' path="controlCode"  placeholder=""  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label">IP</span>
																						<springform:input type="text"  id='gunIpTxt' path="gunIp"  placeholder=""  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label">端口</span>
																						<springform:input type="text"  id='gunPortTxt' path="gunPort"  placeholder=""  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow" >
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label">设备可执行任务</span>
																						<springform:input type="text"  id='gunPsetTxt' path="gunPset"  placeholder=""  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label">设备需执行任务数量</span>
																						<springform:input type="text"  id='gunJobnumTxt' path="gunJobnum"  placeholder=""  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label">设备当前执行任务</span>
																						<springform:input type="text"  id='currentJobTxt' path="currentJob"  placeholder=""  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label">已执行任务数量</span>
																						<springform:input type="text"  id='jobSrewnumTxt' path="jobSrewnum"  placeholder=""  class="form-control "  />
																				</div>
													</div>
												</div>
												<div class="proiotrow">
													<div class="form-group col-sm-6">
																			    <div class="input-group">
																					<span class="input-group-text ems-input-label">设备状态</span>
																						<springform:input type="text"  id='gunStatusTxt' path="gunStatus"  placeholder=""  class="form-control "  />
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
					formdata.append('type',$('#typeTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('controlCode',$('#controlCodeTxt').val());
					formdata.append('gunIp',$('#gunIpTxt').val());
					formdata.append('gunPort',$('#gunPortTxt').val());
					formdata.append('gunPset',$('#gunPsetTxt').val());
					formdata.append('gunJobnum',$('#gunJobnumTxt').val());
					formdata.append('currentJob',$('#currentJobTxt').val());
					formdata.append('jobSrewnum',$('#jobSrewnumTxt').val());
					formdata.append('gunStatus',$('#gunStatusTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/torque/ajaxSaveTorqueGunDetail.ef";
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
				        	    edit_torqueGun_dialog.dialog("close");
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

