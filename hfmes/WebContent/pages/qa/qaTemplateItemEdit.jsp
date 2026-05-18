<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="qaTemplateItem" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='categoryIdTxt'  path="categoryId" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="seqTxt" class="input-group-text ems-input-label">
																		  显示顺序</label>
	
																		
																			
																				<springform:input type="text"  id='seqTxt' path="seq"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('seqTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="seqCodeTxt" class="input-group-text ems-input-label">
																		  编码</label>
	
																		
																			
																				<springform:input type="text"  id='seqCodeTxt' path="seqCode"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('seqCodeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  中文描述</label>
	
																		
																			
																				<springform:textarea  id='nameCnTxt' path="nameCn"   cols="30" rows="5"   class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nameCnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  英文描述</label>
	
																		
																			
																				<springform:textarea  id='nameEnTxt' path="nameEn"  cols="30" rows="5"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nameEnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="inputTypeTxt" class="input-group-text ems-input-label">
																		  输如类型</label>
	
																		
																			
																				<springform:select id='inputTypeTxt' path="inputType"    class="form-control "  >
																				    <springform:option value='0'>是否选择</springform:option>
																				    <springform:option value='1'>文本输入</springform:option>
																				</springform:select>
																				
																			</span>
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
					formdata.append('categoryId',$('#categoryIdTxt').val());
					formdata.append('seq',$('#seqTxt').val());
					formdata.append('seqCode',$('#seqCodeTxt').val());
					formdata.append('nameEn',$.trim($('#nameEnTxt').val()));
					formdata.append('nameCn',$.trim($('#nameCnTxt').val()));
					formdata.append('inputType',$.trim($("#inputTypeTxt").val()));
					formdata.append('version',$('#versionTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/qa/ajaxSaveQaTemplateItemDetail.ef";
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
				        	    edit_qaTemplateItem_dialog.dialog("close");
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

