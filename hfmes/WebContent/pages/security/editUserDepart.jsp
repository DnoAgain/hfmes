<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<c:set var="currentx" value="${pageContext.request.contextPath}"/>


     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">
										    																					
											
											<input type="hidden" id="departCodeTxt" value="${userDepart.departCode}">
											<input type="hidden" id="userDepartIdTxt" value="${userDepart.id}">
											<input type="hidden" id="userIdTxt" value="${user.userId}">
											
											<div class='input-group' style='margin:8px'>
																	<label for="userCodeTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.userCode'/></label>

																	
																		
																			<input type="text" id='userCodeTxt'   class="form-control" placeholder="User Code"  value="${user.userCode}"/>
																		
											</div>
											
											
											<div class='input-group' style='margin:8px'>
																	<label for="passWordTxt" class="input-group-text ems-input-label">
																	  <spring:message code='user.password'/></label>

																	
																		
																			<input type="password"  id='passWordTxt'   placeholder="Password"  class="form-control "  />
																		
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="repasswordTxt" class="input-group-text ems-input-label">
																	  <spring:message code='user.confirmpassword'/></label>

																	
																		
																			<input type="password"  id='repasswordTxt'  placeholder="Confirm Password"  class="form-control "  />
																			
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="userNameCNTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.chineseName'/></label>

																	
																		
																			 <input type="text"  id="userNameCNTxt" placeholder=""   class="form-control"  value="${user.userNameCN}"/>
																			
																		
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="userNameENTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.englishName'/></label>

																	
																		
																			 <input type="text"  id="userNameENTxt" placeholder=""    class="form-control" value="${user.userNameEN}" />
																			
																		
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="emailTxt" class="input-group-text ems-input-label">
																	  <spring:message code='label.email'/></label>

																	
																		
																			 <input type="email"  id="emailTxt" placeholder=""   class="form-control"  value="${user.email}" />
																		
											</div>  
											
											
											<div id='messageDiv'></div>
												
										   </div>	
									        
											<div class="clearfix form-actions" style='text-align:center'>
										       <!-- <div class="col-md-offset-3  col-md-9">-->										         
											    <button type="button"   class=" btn btn-sm btn-primary" id="saveBtn">
															<spring:message code="button.save"/>
															<i class="icon-ok bigger-110"></i>
												</button>		

											     &nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;
											     <button type="reset" class="btn btn-sm" id="resetBtn">
															<spring:message code='button.reset'/>															
															<i class="icon-undo"></i>
												</button>
									      
									      								
												
									
								</div>

										
						</div><!-- /widget-body -->
						</div><!-- /signup-box -->
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){
                    if(!validateData())return;

                    var  formdata = new FormData();
                    
                    formdata.append('userCode',$('#userCodeTxt').val()); 
                    formdata.append('userNameEN',$('#userNameENTxt').val());
                    formdata.append('userNameCN',$('#userNameCNTxt').val());
                    formdata.append('email',$('#emailTxt').val());
                    formdata.append('password',$('#passWordTxt').val());
                    formdata.append('departCode', $('#departCodeTxt').val());
                    formdata.append('id', $('#userDepartIdTxt').val());
                    formdata.append('userId', $('#userIdTxt').val());
                    formdata.append('enable', 1);
                    
                    
                    
                    

                    var actionUrl= "<%=request.getContextPath()%>/security/saveUserToDepart.ef";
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
				           	//$('#messageDiv').html('保存成功');
				          
				         
				           	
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
				        		showNotify();
				        	   //$('#messageDiv').html('保存成功');
				        	   edit_userDepart_dialog.dialog("close");
				         }  
				        	
				        }  
				    });   
          });//end click
          $( "#resetBtn" ).on('click', function(e){
        	  $('#userCodeTxt').val("");
        	  $("#passWordTxt").val("");
        	  $("#repasswordTxt").val("");
        	  $('#userNameENTxt').val("");
        	  $('#userNameCNTxt').val("");
        	  $('#messageDiv').html("");
        	  $('#emailTxt').val("");
          });
          
});//end ready

function validateData(){
	var userCode= $('#userCodeTxt').val();
	var passWordTxt= $("#passWordTxt").val();
	var repasswordTxt=$("#repasswordTxt").val();
	if(userCode.length<5){
		  $('#messageDiv').html("<font color='#ff0000'>用户名长度应大于5</font>") ;
		  return false;
	}
	if(passWordTxt.length<6){
		$('#messageDiv').html("<font color='#ff0000'>密码长度应大于5</font>") ;
		  return false;
	}
	if(passWordTxt!=repasswordTxt){
		  $('#messageDiv').html("<font color='#ff0000'>两个密码必须相同</font>") ;
		  return false;
		 }
	return true;
	
}

</script>						

</body>
</html>