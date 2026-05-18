<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="springform"
	uri="http://www.springframework.org/tags/form"%>
<c:set var="currentx" value="${pageContext.request.contextPath}" />
<html>
<head>
<meta name="description" content="edit" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />

<!-- basic styles -->
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/ems.css">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/bootstrap.min.css" />
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/font-awesome.min.css" />

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/ace-fonts.css" />
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/ace.min.css" />
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/ace-rtl.min.css" />
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/ace-skins.min.css" />
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/assets/css/jquery-ui-1.10.3.full.min.css" />

<script
	src="<%=request.getContextPath()%>/external/jquery/jquery-1.11.0.js"
	type="text/javascript"></script>
<script
	src="<%=request.getContextPath()%>/external/bootstrap/js/bootstrap.min.js"
	type="text/javascript"></script>
<script
	src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js"
	type="text/javascript"></script>
<script src="<%=request.getContextPath()%>/assets/js/ace-extra.min.js"
	type="text/javascript"></script>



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

				<input type="hidden" id="userCodeTxt" value="${userCode}">
				<div class="table-responsive">
					<table class="table table-striped table-bordered table-hover">
						<tr>
							<td align="center"><input type="checkbox" class="ace" id="checkAll"  >
							     <span
									class="lbl"></span> 
							</td>
							<td>角色编码</td>
							<td>角色名称</td>

						</tr>
						<c:forEach var="role" items="${roleList}">
							<tr>
								<td align="center">
								
								<c:choose>  
  
                                 <c:when test="${role.checked}">   
                                     <input type="checkbox" class="ace" id="roleCodeCheck" name="roleCode" value="${role.roleCode}"  checked="checked">  
                                 </c:when>  
     
                                 <c:otherwise>  
                                     <input type="checkbox" class="ace" id="roleCodeCheck" name="roleCode" value="${role.roleCode}" >
                                 </c:otherwise>  
                                </c:choose>  
								
								<span
									class="lbl"></span></td>
								<td>${role.roleCode}</td>
								<td>${role.roleNameCn}</td>

							</tr>

						</c:forEach>

					</table>
				</div>





				<div id='messageDiv'></div>

			</div>

			<div class="clearfix form-actions" style='text-align: center'>
				<!-- <div class="col-md-offset-3  col-md-9">-->
				<button type="button" class=" btn btn-sm btn-primary" id="saveBtn">
					<spring:message code="button.save" />
					<i class="icon-ok bigger-110"></i>
				</button>

				&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;
				<button type="reset" class="btn btn-sm" id="resetBtn">
					<spring:message code='button.reset' />
					<i class="icon-undo"></i>
				</button>




			</div>


		</div>
		<!-- /widget-body -->
	</div>
	<!-- /signup-box -->
	<script type='text/javascript'>
jQuery(function($){
          $( "#saveBtn").on('click', function(e){
                   

                    var  formdata = new FormData();
                    
                    formdata.append('userCode',$('#userCodeTxt').val()); 
                    var rolestr='';
                    
                    $("input[name^='roleCode']:checkbox:checked").each(function(){
                       rolestr += $(this).val()+'';
                       formdata.append("roleCode",$(this).val());
                    });
                    if(rolestr==''){
                    	
                    	$('#messageDiv').html("<font color='#ff0000'><b>请选择角色!</b></font>");
                    	return;
                    }
                    

                    var actionUrl= "<%=request.getContextPath()%>/security/saveUserRoles.ef";
								jQuery.ajax({
									type : "POST",
									url : actionUrl,
									data : formdata, /*formdata,*/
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
			$("#resetBtn").on('click', function(e) {
				
			});

		});//end ready
		
		$("#checkAll").on('click', function(e){
			if($("#checkAll").is(':checked')){
				
				 $("input[name^='roleCode']").each(function(){
					 $(this).prop("checked","checked");
                  });
			}else{
				
				 $("input[name^='roleCode']").each(function(){
					 $(this).prop("checked","");
                  });
			}
			 
		});
		
		jQuery(function($){
			 var checkall =true;
			 var i=0;
			 var j=0;
			 $("input[name^='roleCode']").each(function(){
				 i++;
				 if($(this).is(':checked')){
					 j++;
				 }
			 });
			 if(i==j){
				 $("#checkAll").prop("checked","checked");
			 }
			
		});

			</script>

</body>
</html>