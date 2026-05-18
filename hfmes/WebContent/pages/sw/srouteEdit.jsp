<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="springform"
	uri="http://www.springframework.org/tags/form"%>
<style>
.selectcss {
	width: 200px !important;
}

.stcss {
	width: 300px !important;
}
</style>
<div id="signup-box" class="signup-box widget-box no-border">
	<div class="widget-body">
		<div class="widget-main">

			<springform:form method="post" modelAttribute="sroute"
				class="form-horizontal" role="form">

				<springform:input type="hidden" id='idTxt' path="id"
					class="form-control" />
				<springform:input type="hidden" id='versionTxt' path="version"
					class="form-control" />

				<div class='row' style='margin: 8px'>
					<div class="input-group">

						<label for="serialTypeTxt"
							class="input-group-text ems-input-label"> 产品系列</label>



						<springform:select id='categoryTxt' path="category"
							class="form-control ">

							<springform:option value="GIS">GIS开关柜</springform:option>
							<springform:option value="AIR">环网柜气箱</springform:option>

						</springform:select>


					</div>
				</div>
				<div class='row' style='margin: 8px'>
					<div class="input-group">
						<label for="ratedVoltageTxt"
							class="input-group-text ems-input-label"> 额定电压</label>



						<springform:select id='ratedVoltageTxt' path="ratedVoltage"
							class="form-control ">

							<springform:option value="12">12kV</springform:option>
							<springform:option value="24">24kV</springform:option>
							<springform:option value="38">38kV</springform:option>
							<springform:option value="40.5">40.5kV</springform:option>

						</springform:select>



					</div>
				</div>
				<div class='row' style='margin: 8px'>
					<div class="input-group">
						<label for="nameCnTxt" class="input-group-text ems-input-label">
							中文名（路线别名)</label>



						<springform:input type="text" id='nameCnTxt' path="nameCn"
							placeholder="中文名（路线别名)" class="form-control " />




					</div>
			     </div>		
			     <div class='row' style='margin: 8px'>
					<div class="col-xs-5 col-sm-5">
						<div class="input-group">
							<label for="codeTxt" class="input-group-text ems-input-label">
								编码</label>

							<springform:input type="text" id='codeTxt' path="code"
								placeholder="编码" class="form-control " />

						</div>
					</div>
					<div class="col-xs-5 col-sm-5">
						<div class="input-group">
							<label for="isActiveTxt" class="input-group-text ems-input-label">
								是否启用该线路</label>



							<springform:select id='isActiveTxt' path="isActive"
								placeholder="是否启用该线路" class="form-control ">
								<springform:option value="true">是</springform:option>
								<springform:option value="false">否</springform:option>
							</springform:select>


                         </div>

						</div>
					</div>
				
				<c:forEach var="i" begin="1" end="14">
					<div class='row' style='margin: 8px'>
					  <div class='col-sm-5'>
						<div class="input-group">
							<label for="wkip${i}Txt" class="input-group-text ems-input-label">
								加工流程顺序${i}</label>

							<springform:select id='wkip${i}Txt' path="wkip${i}"
								class="form-control selectcss">
								<springform:option value="-1">--无--</springform:option>
								<c:forEach var="item" items="${seqList}">
									<springform:option value="${item.macAddr }">${item.nameCn }</springform:option>
								</c:forEach>
							</springform:select>

						</div>
                        </div>
                        <div class='col-sm-7'>
						<div class="input-group ">
							<span class="input-group-text ems-input-label">工位</span>
							<springform:input type="text" id='wkip${i}StTxt'
								path="wkip${i}St" class="form-control stcss  " />


						</div>
						</div>
					</div>
				</c:forEach>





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

			</springform:form>
		</div>


	</div>
	<!-- /widget-body -->
</div>
<!-- /signup-box -->
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					//formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('isActive',$('#isActiveTxt').val());
					formdata.append('productlineCode','Y001');
					formdata.append('factoryCode','CKDQ');
					for(var i=1;i<=14;i++){
						 formdata.append('wkip'+i,$('#wkip'+i+'Txt').val()); 
						 formdata.append('wkip'+i+'St',$('#wkip'+i+'StTxt').val()); 
						
					 }
					
					formdata.append('routeNum',0);
					formdata.append('category',$('#categoryTxt').val());
					formdata.append('ratedVoltage',$('#ratedVoltageTxt').val());
					
					formdata.append('serialType',-1);
                   

                    var actionUrl= "<%=request.getContextPath()%>/switch/ajaxSaveSrouteDetail.ef";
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
											alert("操作不成功！");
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
												//$('#messageDiv').html('保存成功');
												showNotify();
												edit_sroute_dialog
														.dialog("close");
												reloadDataGrid();
											}

										}
									});
						});//end click
	});//end ready
</script>

<script type="text/javascript">
	function showNotify() {
		Message.showSuccessInfo("保存成功", 1000);
	}
	function clearText(textId) {

		$("#" + textId).val("");

	}
</script>

