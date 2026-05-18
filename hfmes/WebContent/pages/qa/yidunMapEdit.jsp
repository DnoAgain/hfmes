<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="yidunMap" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		   方案编码</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"    class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="partNameTxt" class="input-group-text ems-input-label">
																		  部件号</label>
	
																		
																			
																				<springform:input type="text"  id='partNameTxt' path="partName"    class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  名称</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"    class="form-control "  />
																			
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="neizhuiTxt" class="input-group-text ems-input-label">
																		  内锥套管装配</label>
	
																		
																			
																				<springform:select  id='neizhuiTxt' path="neizhui"    class="form-control "  >
																				 <springform:option value='0'>N/A</springform:option>
																				 <springform:option value='1'>有</springform:option>
																				</springform:select>
																					
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="vcbTxt" class="input-group-text ems-input-label">
																		  断路器VCB</label>
	
																		
																			
																				<springform:select id='vcbTxt' path="vcb"    class="form-control "  >
																				 <springform:option value='0'>N/A</springform:option>
																				 <springform:option value='1'>有</springform:option>
																				</springform:select>
																				
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ps3Txt" class="input-group-text ems-input-label">
																		  三工位开关3PS</label>
	
																		
																			
																				<springform:select id='ps3Txt' path="ps3"    class="form-control "  >
																				 <springform:option value='0'>N/A</springform:option>
																				 <springform:option value='1'>有</springform:option>
																				</springform:select>
																				
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="vtgeliTxt" class="input-group-text ems-input-label">
																		  VT隔离开关安装</label>
	
																		
																			
																				<springform:select id='vtgeliTxt' path="vtgeli"    class="form-control "  >
																				 <springform:option value='0'>N/A</springform:option>
																				 <springform:option value='1'>有</springform:option>
																				</springform:select>
																				
																		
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
					formdata.append('nameEn',"");
					formdata.append('version',$('#versionTxt').val());
					formdata.append('partName',$('#partNameTxt').val());
					formdata.append('neizhui',$('#neizhuiTxt').val());
					formdata.append('vtgeli',$('#vtgeliTxt').val());
					formdata.append('vcb',$('#vcbTxt').val());
					formdata.append('ps3',$('#ps3Txt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/qa/ajaxSaveYidunMapDetail.ef";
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
				        	    edit_yidunMap_dialog.dialog("close");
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

