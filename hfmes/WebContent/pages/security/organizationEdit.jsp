<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="organization" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  编码</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="编码"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="superCodeTxt" class="input-group-text ems-input-label">
																		  上级组织编码</label>
	
																		
																			
																				<springform:input type="text"  id='superCodeTxt' path="superCode"  placeholder="上级组织编码"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="contactTxt" class="input-group-text ems-input-label">
																		  联系人</label>
	
																		
																			
																				<springform:input type="text"  id='contactTxt' path="contact"  placeholder="联系人"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="telephoneTxt" class="input-group-text ems-input-label">
																		  电话</label>
	
																		
																			
																				<springform:input type="text"  id='telephoneTxt' path="telephone"  placeholder="电话"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="faxTxt" class="input-group-text ems-input-label">
																		  传真</label>
	
																		
																			
																				<springform:input type="text"  id='faxTxt' path="fax"  placeholder="传真"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="addressTxt" class="input-group-text ems-input-label">
																		  详细地址</label>
	
																		
																			
																				<springform:input type="text"  id='addressTxt' path="address"  placeholder="详细地址"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  中文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="中文名"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="weixinNoTxt" class="input-group-text ems-input-label">
																		  微信号（公共服务号或者订阅号)</label>
	
																		
																			
																				<springform:input type="text"  id='weixinNoTxt' path="weixinNo"  placeholder="微信号（公共服务号或者订阅号)"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="emailTxt" class="input-group-text ems-input-label">
																		  电子邮件</label>
	
																		
																			
																				<springform:input type="text"  id='emailTxt' path="email"  placeholder="电子邮件"  class="form-control "  />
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
																		<label for="countryCodeTxt" class="input-group-text ems-input-label">
																		  国家</label>
	
																		
																			
																				<springform:input type="text"  id='countryCodeTxt' path="countryCode"  placeholder="国家"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="provinceCodeTxt" class="input-group-text ems-input-label">
																		  省份</label>
	
																		
																			
																				<springform:input type="text"  id='provinceCodeTxt' path="provinceCode"  placeholder="省份"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="cityCodeTxt" class="input-group-text ems-input-label">
																		  城市</label>
	
																		
																			
																				<springform:input type="text"  id='cityCodeTxt' path="cityCode"  placeholder="城市"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="zoneCodeTxt" class="input-group-text ems-input-label">
																		  区县</label>
	
																		
																			
																				<springform:input type="text"  id='zoneCodeTxt' path="zoneCode"  placeholder="区县"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="streeCodeTxt" class="input-group-text ems-input-label">
																		  街道/村庄</label>
	
																		
																			
																				<springform:input type="text"  id='streeCodeTxt' path="streeCode"  placeholder="街道/村庄"  class="form-control "  />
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
					formdata.append('id',$('#idTxt').val());
					formdata.append('superCode',$('#superCodeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('contact',$('#contactTxt').val());
					formdata.append('telephone',$('#telephoneTxt').val());
					formdata.append('fax',$('#faxTxt').val());
					formdata.append('address',$('#addressTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('weixinNo',$('#weixinNoTxt').val());
					formdata.append('email',$('#emailTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('countryCode',$('#countryCodeTxt').val());
					formdata.append('provinceCode',$('#provinceCodeTxt').val());
					formdata.append('cityCode',$('#cityCodeTxt').val());
					formdata.append('zoneCode',$('#zoneCodeTxt').val());
					formdata.append('streeCode',$('#streeCodeTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/security/ajaxSaveOrganizationDetail.ef";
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
				        	    edit_organization_dialog.dialog("close");
				        	    reloadDataGrid();
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>		

<script type="text/javascript">
function showNotify(){
	 Message.showNotify("保存成功",1000);
}

</script>				

