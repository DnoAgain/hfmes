<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

<c:set var="currentx" value="${pageContext.request.contextPath}"/>
<html>
	<head>
	
		<title>修改密码</title>
		
  
		<meta name="description" content="User login page" />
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
		
		<style>
		 .yilogin{
		   /* background-color:#e2efc3; */
		    background-color:#000000;
		 }
		 
		 .yilogin1{
		    background-color:#438eb9  !important;
		 }
		</style>
		
	</head>

	<body class="login-layout yilogin">
		<div class="container-fluid nopadding">
			<div class="container-fluid nopadding"  id="mainContentDiv">
				<div class="row">
					<div class="col-sm-10 col-sm-offset-1">
						<div class="login-container ">
							<div class="center">
								<h1>
									<!-- <i class="icon-leaf green"></i> -->
									
									<image src="<%=request.getContextPath()%>/assets/images/<spring:message code="provider.icon"/>" width="100px" height="30x" />
									<!-- <span class="red">EMS</span> -->
									<span class="white"><spring:message code="system.name"/></span>
								</h1>
								<h4 class="blue"><spring:message code='system.provider' /></h4>
								
							</div>
							
							<c:if test="${not empty error}" var="visits">
											 <input type="hidden" id="haveError" value="${error.codeName}">                                      
                                                    
                             </c:if>
							

							<div class="space-6"></div>
                            <div><input type="hidden" id="location" value="${location}"></div>
                            
							<div class="position-relative ">
								<div id="login-box" class="login-box visible widget-box no-border ">
									<div class="widget-body yilogin1">
										<div class="widget-main ">
											<h4 class="header blue lighter bigger">
												<i class="icon-coffee green"></i>												
												重新设置我的密码:<br/>
											</h4>

											<div class="space-6"></div>
											 
											

											<springform:form   action="${currentx}/admin/savepassword.ef"  modelAttribute="user">
											     
												<fieldset>
												    <springform:errors path="userCode"   cssClass="ems-error" />
													<label class="block clearfix">
														
															<springform:input type="text" id='loginCodeTxt' class="form-control login_input" path="userCode"  readonly="true"/>
															<i class="icon-user"></i>
														</span>
													</label>
													<label class="block clearfix">
														
															<springform:input type="text" id='userNameCnTxt' class="form-control login_input" path="userNameCN"  readonly="true"/>
															<i class="icon-user"></i>
														</span>
													</label>
                                                    <springform:errors path="password"  cssClass="ems-error"/> 
													<label class="block clearfix">
														
															<springform:input  type="password" id='passwordTxt' path="password"  class="form-control  login_input"  placeholder="密码" />
															<i class="icon-lock"></i>
														</span>
													</label>
													<label class="block clearfix">
														
															<springform:input type="password" id='repasswordTxt' path="rePassword" class="form-control  login_input"  placeholder="确认密码" />
															<i class="icon-lock"></i>
														</span>
													</label>

													
													
													
                                                   <div class="space"></div>
													<div class="clearfix">
														

														<button type="submit" class="width-35 pull-right btn btn-sm btn-primary">
															<i class="icon-ok"></i>
															保存
														</button>
													</div>

													<div class="space-4"></div>
												</fieldset>
											</springform:form>
                                            <div>
                                               <h4 class="blue">&copy; 厦门全向物联网科技有限公司</h4>
                                                <h4 class="blue">&nbsp;&nbsp;&nbsp;&nbsp;南平德赛技术装备有限公司</h4> 
                                            </div>
										   
										</div><!-- /widget-main -->

										
									</div><!-- /widget-body -->
								</div><!-- /login-box -->
                                
								

								
							</div><!-- /position-relative -->
						</div>
					</div><!-- /.col -->
				</div><!-- /.row -->
			</div>
		</div><!-- /.main-container -->
		
		<div id="dialog-message" class="hide" >
													<p>
													    <c:if test="${not empty error}" var="visits">
											                   <spring:message code="${error.codeName}"/>     
                                                       </c:if>														 
													</p>
		
													<p>
													  
													    <!-- <spring:message code="ContactCustomerServicer"/>-->   
													</p>
		  </div>
		

		<!-- basic scripts -->

		


	

		

		<script type="text/javascript">
			function show_box(id) {
			    jQuery('.widget-box.visible').removeClass('visible');
			    jQuery('#'+id).addClass('visible');
			}		
			$(document).ready(function(){
				  var error=$("#haveError").val();	
				 
				  if(error!=null){					 
					  showError();
				  }
				  
				});
			
			
			function showError(){
				var dialog = $("#dialog-message").removeClass('hide').dialog({
					modal: true,
					title_html: true,		
					width:500,
					buttons: [ 						
						{
							text: "<spring:message code='Button.Close'/>",
							"class" : "btn btn-primary btn-xs",
							 click: function() {
								$( this ).dialog( "close" ); 
							} 
						}
					]
				   });
				 $(".ui-dialog-title").addClass("ems-dialog-title");
				 //$(".ui-dialog-title").empty();
				$(".ui-dialog-title").append("<i class='icon-warning-sign red' />提示");				
			}
			
			
		</script>
		
	</body>
</html>
