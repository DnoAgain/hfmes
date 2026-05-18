<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
<%@ taglib prefix="springform"
	uri="http://www.springframework.org/tags/form"%>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/external/json/json2.js"></script>
<script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$.trim($("#productPlanCodeId").val()),
                 	    	plandate1:$("#plandate1").val(),
                 	    	plandate2:$("#plandate2").val(),
                 	    	actualdate1:$("#actualdate1").val(),
                 	    	actualdate2:$("#actualdate2").val(),
                 	    	statusSearch:$("#statusSearch").val(),
                     	    startIndex:0,
                     	   rowsPerPage:20
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/product/ajaxSearchProductPlanList2.ef",
												datatype : "json",
												search : true,
												mtype : "post"
											}).trigger("reloadGrid");
							return false;
						});
	});
</script>

<div class="accordion container-fluid nopadding" id="accordion-parent">
	<div class="accordion-group">

		<div class="accordion-item container-fluid nopadding">
                  <h4 class="accordion-header container-fluid nopadding" id="headingOne">
     
                   <a  class="accordion-button nopadding" data-bs-toggle="collapse" data-bs-target="#status-according" aria-expanded="true" aria-controls="collapseOne">
                       输入信息
                   </a>  
      
                   </h4>

		<div id="status-according" class="accordion-body in collapse show">
					  <div class="accordion-body">
						<div class="row">	
					<div class="col-sm-3">
						<div class="input-group">
							<span class="input-group-text ems-input-label">编码</span> <input
								type="text" id="productPlanCodeId" class="form-control"
								placeholder="" name="productPlanCode">
						</div>
					</div>

					<div class="col-sm-4">
						<div class="input-group nowrap">
							<span class="input-group-text">计划开始时间 从：</span>
							<div class="input-group date form_date" data-date=""
								data-date-format="yyyy/MM/dd" data-link-field="dtp_input2"
								data-link-format="yyyy-mm-dd">
								<input class="form-control" id="plandate1" name="updateDatetime"
									size="16" type="text" value="" readonly> <span
									class="input-group-text"><span
									class="glyphicon glyphicon-remove"></span></span> <span
									class="input-group-text"><span
									class="glyphicon glyphicon-calendar"></span></span>
							</div>
							<input type="hidden" id="dtp_input2" value="" />
						</div>
					</div>

					<div class="col-sm-3">
						<div class="input-group nowrap">
							<span class="input-group-text">到</span>
							<div class="input-group date form_date" data-date=""
								data-date-format="yyyy/MM/dd" data-link-field="dtp_input2"
								data-link-format="yyyy-mm-dd">
								<input class="form-control" id="plandate2" name="updateDatetime"
									size="16" type="text" value="" readonly> <span
									class="input-group-text"><span
									class="glyphicon glyphicon-remove"></span></span> <span
									class="input-group-text"><span
									class="glyphicon glyphicon-calendar"></span></span>
							</div>
							<input type="hidden" id="dtp_input2" value="" />
						</div>
					</div>
					
				</div>
				<p></p>
				<div class="row">
					<div class="col-sm-4">
						<div class="input-group nowrap">
							<span class="input-group-text">实际安装时间 从：</span>
							<div class="input-group date form_date" data-date=""
								data-date-format="yyyy/MM/dd" data-link-field="dtp_input2"
								data-link-format="yyyy-mm-dd">
								<input class="form-control" id="actualdate1"
									name="updateDatetime" size="16" type="text" value="" readonly>
								<span class="input-group-text"><span
									class="glyphicon glyphicon-remove"></span></span> <span
									class="input-group-text"><span
									class="glyphicon glyphicon-calendar"></span></span>
							</div>
							<input type="hidden" id="dtp_input2" value="" />
						</div>
					</div>

					<div class="col-sm-3">
						<div class="input-group nowrap">
							<span class="input-group-text">到</span>
							<div class="input-group date form_date" data-date=""
								data-date-format="yyyy/MM/dd" data-link-field="dtp_input2"
								data-link-format="yyyy-mm-dd">
								<input class="form-control" id="actualdate2"
									name="updateDatetime" size="16" type="text" value="" readonly>
								<span class="input-group-text"><span
									class="glyphicon glyphicon-remove"></span></span> <span
									class="input-group-text"><span
									class="glyphicon glyphicon-calendar"></span></span>
							</div>
							<input type="hidden" id="dtp_input2" value="" />
						</div>
					</div>

					<div class="col-sm-2">
						<div class="input-group">
							<span class="input-group-text ems-input-label">状态</span> <select
								id="statusSearch" class="form-control">
								<option selected="selected"></option>
								<c:forEach var="item" items="${planStatusList}">
									<option value="${item.value}">${item.nameCn}</option>
								</c:forEach>
							</select>
							

							<!-- <select id="statusSearch" class="form-control">
									    <option selected="selected"></option>
					                    <option value="0">新建</option>
					                    <option value="1">已下发</option>
					                    <option value="2">开始生产</option>
					                    <option value="3">已完成</option>
					                    <option value="4">已中止</option>
	                                </select>  -->
						</div>
					</div>



					<div class="col-sm-3">
						<button class="btn btn-primary" id='ajaxSearchBtn'>
							<i class="icon-ok "></i> 查询
						</button>

						<button class="btn" type="reset">
							<i class="icon-undo "></i> 重置
						</button>

					</div>
					
				</div>

			</div>
			</div>
			</div>
			
		
	
	</div>
</div>
<p class='ems-inner-line'>&nbsp;</p>
<p class='ems-small-dot-blue'></p>

<script type="text/javascript">
	$('.form_datetime').datetimepicker({
		language : 'zh-CN',
		weekStart : 1,
		todayBtn : 1,
		autoclose : 1,
		todayHighlight : 1,
		startView : 2,
		forceParse : 0,
		showMeridian : 1,
		todayHighlight : true
	});
	$('.form_date').datetimepicker({
		language : 'zh-CN',
		weekStart : 0,
		todayBtn : 1,
		autoclose : 1,
		todayHighlight : 1,
		startView : 2,
		minView : 2,
		forceParse : 0
	});
	$('.form_time').datetimepicker({
		language : 'zh-CN',
		weekStart : 1,
		todayBtn : 0,
		autoclose : 1,
		todayHighlight : 1,
		startView : 1,
		minuteStep : 5,
		minView : 0,
		maxView : 1,
		forceParse : 0
	});
</script>
