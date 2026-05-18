<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="monthPlan" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="yearTxt" class="input-group-text ems-input-label">
																		  年</label>
	
																		
																			
																				<springform:input type="text"  id='yearTxt' path="year" class="form-control"  onkeyup="value=value.replace(/[^\d]/g,'')" 
																				    onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))"  />
																				
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="monthTxt" class="input-group-text ems-input-label">
																		  月</label>
	
																		
																			
																			 
																			    <springform:select  id='monthTxt' path="month"   class="form-control " >
																			           <springform:option value='1'>1月</springform:option>
																		              <springform:option value='2'>2月</springform:option>
																		               <springform:option value='3'>3月</springform:option>
																		              <springform:option value='4'>4月</springform:option>
																		               <springform:option value='5'>5月</springform:option>
																		               <springform:option value='6'>6月</springform:option>
																		             <springform:option value='7'>7月</springform:option>
																		              <springform:option value='8'>8月</springform:option>
																		              <springform:option  value='9'>9月</springform:option>
																		              <springform:option value='10'>10月</springform:option>
									                                                  <springform:option  value='11'>11月</springform:option>
																		              <springform:option value='12'>12月</springform:option>
																			    </springform:select>
																				
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="planQtyTxt" class="input-group-text ems-input-label">
																		  计划产量</label>
	
																		
																			
																				<springform:input type="text"  id='planQtyTxt' path="planQty"  placeholder="计划产量"  class="form-control"
																				 onkeyup="value=value.replace(/[^\d]/g,'')" onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))"  />
																			
												</div>
												<%-- <div class='input-group' style='margin:8px'>
																		<label for="actualQtyTxt" class="input-group-text ems-input-label">
																		  完成产量</label>
	
																		
																			
																				<springform:input type="text"  id='actualQtyTxt' path="actualQty"  placeholder="完成产量"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div> --%>
									        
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
					formdata.append('year',$('#yearTxt').val());
					formdata.append('month',$('#monthTxt').val());
					formdata.append('planQty',$('#planQtyTxt').val());
					//formdata.append('actualQty',$('#actualQtyTxt').val());
					formdata.append('actualQty',0);
					formdata.append('version',$('#versionTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/stats/ajaxSaveMonthPlanDetail.ef";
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
				        	   //$('#messageDiv').html('保存成功');
				        	    showNotify();
				        	    edit_monthPlan_dialog.dialog("close");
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

</script>				

