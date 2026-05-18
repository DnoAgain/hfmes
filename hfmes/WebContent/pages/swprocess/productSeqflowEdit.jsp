<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="productSeqflow" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  工序名</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="工序名"  class="form-control "  />
																			
																		
																		
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
																			
																		
																		
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="operatorNameTxt" class="input-group-text ems-input-label">
																		  操作员</label>
	
																		
																			
																				<springform:input type="text"  id='operatorNameTxt' path="operatorName"  placeholder="操作员"  class="form-control "  />
																			
																		
																		
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="seqCodeTxt" class="input-group-text ems-input-label">
																		  工序编码</label>
	
																		
																			
																				<springform:input type="text"  id='seqCodeTxt' path="seqCode"  placeholder="工序编码"  class="form-control "  />
																				
																		</div>
																		
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="flowIndexTxt" class="input-group-text ems-input-label">
																		  在加工流程中的顺序</label>
	
																		
																			
																				<springform:input type="text"  id='flowIndexTxt' path="flowIndex"  placeholder="在加工流程中的顺序"  class="form-control "  />
																			
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="productIdTxt" class="input-group-text ems-input-label">
																		  product_plan_cabinet.id</label>
	
																		
																			
																				<springform:input type="text"  id='productIdTxt' path="productId"  placeholder="product_plan_cabinet.id"  class="form-control "  />
																				
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="seqMacAddrTxt" class="input-group-text ems-input-label">
																		  工序名</label>
	
																		
																			
																				<springform:input type="text"  id='seqMacAddrTxt' path="seqMacAddr"  placeholder="工序名"  class="form-control "  />
																			
																		
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkMacAddrTxt" class="input-group-text ems-input-label">
																		  工位macaddr</label>
	
																		
																			
																				<springform:input type="text"  id='wkMacAddrTxt' path="wkMacAddr"  placeholder="工位macaddr"  class="form-control "  />
																			
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkNamecnTxt" class="input-group-text ems-input-label">
																		  工位名</label>
	
																		
																			
																				<springform:input type="text"  id='wkNamecnTxt' path="wkNamecn"  placeholder="工位名"  class="form-control "  />
																				
																		
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="enterTimeTxt" class="input-group-text ems-input-label">
																		  进入时间</label>
	
																		
																			
																				<springform:input type="text"  id='enterTimeTxt' path="enterTime"  placeholder="进入时间"  class="form-control "  />
																			
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="exitTimeTxt" class="input-group-text ems-input-label">
																		  离开时间</label>
	
																		
																			
																				<springform:input type="text"  id='exitTimeTxt' path="exitTime"  placeholder="离开时间"  class="form-control "  />
																				
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="planExitTimeTxt" class="input-group-text ems-input-label">
																		  计划离开时间</label>
	
																		
																			
																				<springform:input type="text"  id='planExitTimeTxt' path="planExitTime"  placeholder="计划离开时间"  class="form-control "  />
																				
																			
																		
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="planEnterTimeTxt" class="input-group-text ems-input-label">
																		  计划到达时间</label>
	
																		
																			
																				<springform:input type="text"  id='planEnterTimeTxt' path="planEnterTime"  placeholder="计划到达时间"  class="form-control "  />
																			
																		
																			
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="operatorIdTxt" class="input-group-text ems-input-label">
																		  操作员</label>
	
																		
																			
																				<springform:input type="text"  id='operatorIdTxt' path="operatorId"  placeholder="操作员id"  class="form-control "  />
																				
																			
																	
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  开关柜SN</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="开关柜SN"  class="form-control "  />
																				
																			
																		
																			
																		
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
					formdata.append('opertorName',$('#opertorNameTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('seqCode',$('#seqCodeTxt').val());
					formdata.append('flowIndex',$('#flowIndexTxt').val());
					formdata.append('productId',$('#productIdTxt').val());
					formdata.append('seqMacAddr',$('#seqMacAddrTxt').val());
					formdata.append('wkMacAddr',$('#wkMacAddrTxt').val());
					formdata.append('wkNamecn',$('#wkNamecnTxt').val());
					formdata.append('enterTime',$('#enterTimeTxt').val());
					formdata.append('exitTime',$('#exitTimeTxt').val());
					formdata.append('planExitTime',$('#planExitTimeTxt').val());
					formdata.append('planEnterTime',$('#planEnterTimeTxt').val());
					formdata.append('operatorId',$('#operatorIdTxt').val());
					formdata.append('code',$('#codeTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/swprocess/ajaxSaveProductSeqflowDetail.ef";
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
				        	    edit_productSeqflow_dialog.dialog("close");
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

