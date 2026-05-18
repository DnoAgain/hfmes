<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<html>
<head>
<%@include file="/common/bootstrapinit.jsp"%>


<!-- icheck  -->

<link rel="stylesheet" type="text/css"
	href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css">
<link rel="stylesheet" type="text/css"
	href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css"
	rel="stylesheet">
<script type="text/javascript"
	src="<%=request.getContextPath()%>/plugins/icheck/icheck.js"></script>

<!-- jqgrid -->


<script
	src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js"
	type="text/javascript"></script>

<!-- -ACE的css文件要在所有标准插件的后面，因为要覆盖，继承前面的属性 -->


<%@include file="/common/common_import.jsp"%>
<script>
	$(document).ready(function() {
		//$('#contenttab a:first').tab('show');
	});

	/***左边菜单打开,必须手工更改***/
	$(function() {
		$('#process_menu_group').addClass('open');
		$('#process_menu_group').addClass('active');
		$('#reinstall_menu').addClass('active');
	});
</script>
</head>
<div id="assignRoleMenu_Dialog" class="hide">

	<IFRAME ID="steps" Name="departUserFrame" FRAMEBORDER="0"
		SCROLLING="AUTO" width="100%" height="600px"> </IFRAME>
</div>
<div id="assignTest_Dialog" class="hide">

	<IFRAME ID="testFrame" Name="departUserFrame" FRAMEBORDER="0"
		SCROLLING="AUTO" width="100%" height="600px"> </IFRAME>
</div>
<body>
	<!-- 顶部条 -->
	<%@include file="/common/topbar.jsp"%>

	<div class="container-fluid nopadding" id="main-container">
		<script type="text/javascript">
			try {
				ace.settings.check('main-container', 'fixed')
			} catch (e) {
			}
		</script>

		<div class="container-fluid nopadding">
			<a class="menu-toggler" id="menu-toggler" href="#"> <span
				class="menu-text"></span>
			</a>
			<!-- 左边菜单 -->
			<%@include file="/common/leftMenu.jsp"%>
			<div class="container-fluid nopadding"  id="mainContentDiv">
				<!-- 步骤 -->
				<%@include file="airbaseassetHeader.jsp"%>
				<!-- 主画面 -->
				<div class="page-content">
					<!-- <div class="page-header">
						<h1>
							生产作业 <small> <i class="icon-double-angle-right"></i>
								元器件序列号跟踪
							</small>
						</h1>
					</div> -->
					<div class="row">
						<!-- 开始 -->
						<div class="col-xs-12">
							<%@include file="airbaseassetSearch.jsp"%>
						</div>
						<div id="signup-box"
							class="signup-box widget-box no-border  col-sm-12">
							<div class="widget-body">
								<div class="widget-main">
									<div class="row">
										<div class="col-sm-3">
											<div class="input-group">
												<span class="input-group-text ems-input-label">产品序列号</span>
												<span class="block"> <label
													id="productSerialCodeText" class="ems_output_lable"></label>
												</span>
											</div>
										</div>

										<div class="col-sm-3">
											<div class="input-group">
												<span class="input-group-text ems-input-label">产品型号</span>
												<span class="block"> <input type="hidden"
													id="planDetailId"> <a
													onclick="openProductInfoViewDialog();"
													id="productDetailIdText" title="参数详情" target="blank"
													class="ems_output_lable"></a>
												</span>
											</div>
										</div>

										<div class="col-sm-3">
											<div class="input-group">
												<span class="input-group-text ems-input-label">计划单号</span>
												<span class="block"> <label id="planCodeTxt"
													class=" ems_output_lable"></label>
												</span>
											</div>
										</div>


										<div class="col-sm-3">
											<div class="input-group">
												<span class="input-group-text ems-input-label">合同号</span> <span
													class="block"> <label id="contactNoTxt"
													class="ems_output_lable "></label>
												</span>
											</div>
										</div>

									</div>


									<div class="row">
										<p></p>
										<div class="col-sm-3">
											<div class="input-group">
												<span class="input-group-text ems-input-label">客户名称</span>
												<span class="block"> <label id="customerText"
													class="ems_output_lable"></label>
												</span>
											</div>
										</div>
									</div>
									<div class="row  col-sm-12">
										<p class='ems-small-dot-blue  '></p>
									</div>
									<div class="row">
										<p></p>
										<div class="col-sm-3">
											<div class="input-group">
												<span class="input-group-text ems-input-label">托盘RFID</span>
												<span class="block"> <input type="text"
													id="platformCodeId" class="form-control" placeholder=""  onkeyup="value=value.replace(/[^\d]/g,'')" onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))">
												</span>

											</div>
										</div>

										<div class="col-sm-5">
											<button class="btn btn-primary" id='confirmReintallBtn'>
												<i class="icon-ok "></i> 确认重新上线
											</button>

											<button class="btn" type="button" id="clearPlatformBtn">
												<i class="icon-undo "></i> 清空托盘号
											</button>

										
									</div>
								</div>
							</div>
						</div>
					</div>



				</div>


			</div>
		</div>
	</div>
	</div>


	<div id='messageDiv'></div>

	<script type="text/javascript">
     function openProductInfoViewDialog(){
    	 planDetailId=$("#planDetailId").val();
    	 url="<%=request.getContextPath()%>/product/productPlanDetailView.ef?id="+ planDetailId;
		
			window.open(url, "产品详情");
		}
     jQuery(function($){
    	 
    	 $("#clearPlatformBtn").on("click",function(){
    		 $("#platformCodeId").val("");
    	 });
    	 $( "#confirmReintallBtn" ).on('click', function(){

             var  formdata = new FormData();
                if($('#productSerialCodeText').text()==""){
                	Message.showWarning("请输入产品编码");
                	return;
                }
                if($("#platformCodeId").val()==""){
                	Message.showWarning("请输入托盘编码");
                	return;
                }
				formdata.append('serialCode',$('#productSerialCodeText').text().toUpperCase());
				formdata.append("platformCode",$("#platformCodeId").val().toUpperCase());
            

             var actionUrl= "<%=request.getContextPath()%>/process/confirmRestall.ef";
								jQuery
										.ajax({
											type : "POST",
											url : actionUrl,
											data : formdata, /*formdata,*/
											user : "json",
											cache : false,
											processData : false,
											contentType : false,
											error : function(jqXHR, textStatus,
													errorThrown) {
												Message.showWarning("操作不成功！");

												Message.showWarning(jqXHR.readyState + "--"
														+ jqXHR.status);

												//Message.showWarning(jqXHR.statusText);
												//Message.showWarning(errorThrown);

												//Message.showWarning(jqXHR.readyState +"--"+jqXHR.status+"--"+jqXHR.statusText+"--"+jqXHR.responseText);
												//Message.showWarning(textStatus);
												//Message.showWarning(errorThrown);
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
													errstr = errstr
															+ "</table>";
													$('#messageDiv').html(errstr);

													
												} else {
													
													Message.showNotify("修改托盘，重新上线成功",1000);
												}

											}
										});
							});//end click
		});
	</script>


</body>
</html>