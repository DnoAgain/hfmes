<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<c:set var="currentx" value="${pageContext.request.contextPath}"/>
<html>
<head>
<meta name="description" content="edit" />
		<meta name="viewport" content="width=device-width, initial-scale=1.0" />

		<!-- basic styles -->
        <link rel="stylesheet" href="<%=request.getContextPath()%>/css/ems.css">
        <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/bootstrap.min.css"  /> 
        <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/font-awesome.min.css" />     	
		 
		<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-fonts.css" />
		<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace.min.css" />		
		<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-rtl.min.css" />
		<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-skins.min.css" />
		<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/jquery-ui-1.10.3.full.min.css" />
		
		<script src="<%=request.getContextPath()%>/external/jquery/jquery-1.11.0.js" type="text/javascript"></script>    
		<script src="<%=request.getContextPath()%>/external/bootstrap/js/bootstrap.min.js" type="text/javascript"></script>		
		<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script>	
		<script src="<%=request.getContextPath()%>/assets/js/ace-extra.min.js" type="text/javascript"></script>	
		
		

		<!--[if IE 7]>
		  <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/font-awesome-ie7.min.css" />
		<![endif]-->
		<!--[if lte IE 8]>
		  <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-ie.min.css" />
		<![endif]-->

		
		<!--[if lt IE 9]>
		<script src="<%=request.getContextPath()%>/assets/js/html5shiv.js"></script>
		<script src="<%=request.getContextPath()%>/assets/js/respond.min.js"></script>		
		<![endif]-->
</head>
<body>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form  action="${currentx}/security/updateUser.ef"  method="post"  modelAttribute="user" class="form-horizontal" role="form">
											<springform:input type="hidden" id='userIdTxt'  path="userId" class="form-control" placeholder="User Id" />
											<div class='input-group' style='margin:8px'>
																	<label for="userCodeTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.userCode'/></label>

																	<div class="col-xs-12 col-sm-5">
																		
																			<springform:input type="text" id='userCodeTxt'  path="userCode" class="form-control" placeholder="User Code" />
																			<i class="icon-user"></i>
																		</span>
																	</div>
																	
																		Success tip help!
																	</div>
											</div>
											
											
											<div class='input-group' style='margin:8px'>
																	<label for="passWordTxt" class="input-group-text ems-input-label">
																	  <spring:message code='user.password'/></label>

																	
																		
																			<springform:input type="password"  id='passWordTxt' path="password"  placeholder="Password"  class="form-control "  />
																			<i class="icon-lock"></i>
																		</span>
																	</div>
																	
																		Success tip help!
																	</div>
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="repasswordTxt" class="input-group-text ems-input-label">
																	  <spring:message code='user.confirmpassword'/></label>

																	
																		
																			<springform:input type="password"  id='repasswordTxt' path="rePassword"  placeholder="Confirm Password"  class="form-control "  />
																			<i class="icon-retweet"></i>
																		</span>
																	</div>
																	
																		Success tip help!
																	</div>
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="userNameCNTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.chineseName'/></label>

																	
																		
																			 <springform:input type="text"  id="userNameCNTxt" placeholder=""  path="userNameCN"  class="form-control" />
																			
																		</span>
																	</div>
																	
																		Success tip help!
																	</div>
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="userNameENTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.englishName'/></label>

																	
																		
																			 <springform:input type="text"  id="userNameENTxt" placeholder=""  path="userNameEN"  class="form-control" />
																			
																		</span>
																	</div>
																	
																		Success tip help!
																	</div>
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="emailTxt" class="input-group-text ems-input-label">
																	  <spring:message code='label.email'/></label>

																	
																		
																			 <springform:input type="email"  id="emailTxt" placeholder=""  path="email"  class="form-control" />
																			  <i class="icon-envelope"></i>
																		</span>
																	</div>
																	
																		Success tip help!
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
                    
                    formdata.append('userCode',$('#userCodeTxt').val()); 
                    formdata.append('userNameEN',$('#userNameENTxt').val());
                    formdata.append('userNameCN',$('#userNameCNTxt').val());
                    formdata.append('email',$('#emailTxt').val());
                    formdata.append('password',$('#passwordTxt').val());
                    formdata.append('userId', $('#userIdTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/security/ajaxSaveUserDetail.ef";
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
				        	/**do some function after save ok**/
				        	$('#messageDiv').html('保存成功');
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>						

</body>
</html>