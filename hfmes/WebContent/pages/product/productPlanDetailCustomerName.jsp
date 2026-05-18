<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@include file="/common/including.jsp"%>

<div id="signup-box" class="signup-box widget-box no-border">
	<div class="widget-body">
		<div class="widget-main">
         <form class="form-horizontal" >
            <input
						type="hidden" id="planDetailId" value="${planDeatilId}" 
						class="form-control">
			<div class='input-group' style='margin:8px'>
				<label for="customerNameCnId"
					class="input-group-text ems-input-label">
					客户名称</label>

				
					 <input
						type="text" id="customerNameCnId" value="${customerNameCn}"
						class="form-control">
					</span>
				</div>
				</div>
			</div>



			<div class="clearfix form-actions" style='text-align: center'>
				<!-- <div class="col-md-offset-3  col-md-9">-->
				<button type="button" class=" btn btn-sm btn-primary" id="saveBtn">
					<spring:message code="button.save" />
					<i class="icon-ok bigger-110"></i>
				</button>

				&nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;
				<button type="reset" class="btn btn-sm">
					<spring:message code='button.reset' />
					<i class="icon-undo"></i>
				</button>



				<div id='messageDiv'></div>
			</div>
		  </form>	
		</div>
		</div>
	<!-- /widget-body -->
</div>
<!-- /signup-box -->
<script type='text/javascript'>
jQuery(function($){
	     $("#serialNoTxt").focus();
         $( "#saveBtn").on('click', function(e){ 
                    
                    var  formdata = new FormData();
					formdata.append('productPlanDetaiId',$('#planDetailId').val());
					formdata.append('customerNameCn',$('#customerNameCnId').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/product/saveCustomerName.ef";
							jQuery
									.ajax({
										type : "POST",
										url : actionUrl,
										data : formdata, /*formdata,*/
										user : "json",
										cache : false,
										processData : false,
										contentType : false,
										error : function() {
											Message.showWarning("操作不成功！");
										},
										success : function(data) {
											data = JSON.parse(data);
											if (data.resultCode
													.localeCompare("success") != 0) {
												errstr = "<table><tr><th align='center'>错误属性</th><th align='center'>错误代码</th><th align='center'>错误信息</th></tr>";
												errstr = errstr
														+ "<tr><td align='left'>数据错误</td><td align='left'>"
														+ data.resultCode
														+ "</td><td align='left'>"
														+ data.message
														+ "</td></tr>";
												//if(typeof(data.baseErrors)!="undefined")
												if (data.baseErrors)
													for (i = 0; i < data.baseErrors.length; i++) {
														ferror = data.baseErrors[i];
														errstr = errstr
																+ "<tr><td align='left'>"
																+ ferror.fieldName
																+ "</td><td align='left'>"
																+ ferror.codeName
																+ "</td><td align='left'>"
																+ ferror.description
																+ "</td></tr>";

													}
												errstr = errstr + "</table>";
												$('#messageDiv').html(errstr);
											} else {
												$('#messageDiv').html('保存成功');
											}

										}
									});
						});//end click
	});//end ready
</script>

