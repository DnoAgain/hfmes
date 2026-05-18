<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="monthQcdata" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nameCnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nameEnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('codeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="moheNumNgTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='moheNumNgTxt' path="moheNumNg"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('moheNumNgTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="moheNumPassedTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='moheNumPassedTxt' path="moheNumPassed"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('moheNumPassedTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="moheFirstNgProductTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='moheFirstNgProductTxt' path="moheFirstNgProduct"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('moheFirstNgProductTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="moheFirstPassedProductTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='moheFirstPassedProductTxt' path="moheFirstPassedProduct"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('moheFirstPassedProductTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="txNumNgTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='txNumNgTxt' path="txNumNg"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('txNumNgTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="txNumPassedTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='txNumPassedTxt' path="txNumPassed"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('txNumPassedTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="txFirstNgProductTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='txFirstNgProductTxt' path="txFirstNgProduct"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('txFirstNgProductTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="txFirstPassedProductTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='txFirstPassedProductTxt' path="txFirstPassedProduct"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('txFirstPassedProductTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="hiNumNgTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='hiNumNgTxt' path="hiNumNg"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('hiNumNgTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="hiNumPassedTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='hiNumPassedTxt' path="hiNumPassed"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('hiNumPassedTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="hiFirstNgProductTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='hiFirstNgProductTxt' path="hiFirstNgProduct"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('hiFirstNgProductTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="hiFirstPassedProductTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='hiFirstPassedProductTxt' path="hiFirstPassedProduct"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('hiFirstPassedProductTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nyNumNgTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nyNumNgTxt' path="nyNumNg"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nyNumNgTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nyNumPassedTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nyNumPassedTxt' path="nyNumPassed"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nyNumPassedTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nyFirstNgProductTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nyFirstNgProductTxt' path="nyFirstNgProduct"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nyFirstNgProductTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nyFirstPassedProductTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nyFirstPassedProductTxt' path="nyFirstPassedProduct"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nyFirstPassedProductTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="endNumNgTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='endNumNgTxt' path="endNumNg"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('endNumNgTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="endNumPassedTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='endNumPassedTxt' path="endNumPassed"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('endNumPassedTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="endFirstNgProductTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='endFirstNgProductTxt' path="endFirstNgProduct"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('endFirstNgProductTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="endFirstPassedProductTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='endFirstPassedProductTxt' path="endFirstPassedProduct"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('endFirstPassedProductTxt')"></i>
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
					formdata.append('moheNumNg',$('#moheNumNgTxt').val());
					formdata.append('moheNumPassed',$('#moheNumPassedTxt').val());
					formdata.append('moheFirstNgProduct',$('#moheFirstNgProductTxt').val());
					formdata.append('moheFirstPassedProduct',$('#moheFirstPassedProductTxt').val());
					formdata.append('txNumNg',$('#txNumNgTxt').val());
					formdata.append('txNumPassed',$('#txNumPassedTxt').val());
					formdata.append('txFirstNgProduct',$('#txFirstNgProductTxt').val());
					formdata.append('txFirstPassedProduct',$('#txFirstPassedProductTxt').val());
					formdata.append('hiNumNg',$('#hiNumNgTxt').val());
					formdata.append('hiNumPassed',$('#hiNumPassedTxt').val());
					formdata.append('hiFirstNgProduct',$('#hiFirstNgProductTxt').val());
					formdata.append('hiFirstPassedProduct',$('#hiFirstPassedProductTxt').val());
					formdata.append('nyNumNg',$('#nyNumNgTxt').val());
					formdata.append('nyNumPassed',$('#nyNumPassedTxt').val());
					formdata.append('nyFirstNgProduct',$('#nyFirstNgProductTxt').val());
					formdata.append('nyFirstPassedProduct',$('#nyFirstPassedProductTxt').val());
					formdata.append('endNumNg',$('#endNumNgTxt').val());
					formdata.append('endNumPassed',$('#endNumPassedTxt').val());
					formdata.append('endFirstNgProduct',$('#endFirstNgProductTxt').val());
					formdata.append('endFirstPassedProduct',$('#endFirstPassedProductTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/qc/ajaxSaveMonthQcdataDetail.ef";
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
				        	    edit_monthQcdata_dialog.dialog("close");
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

