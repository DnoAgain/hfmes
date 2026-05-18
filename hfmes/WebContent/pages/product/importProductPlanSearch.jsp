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
                	  var wbscode=$.trim($("#productPlanCodeId").val());
                	  wbscode= wbscode.toUpperCase();
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	wbs:wbscode,
                 	    	plandate1:$("#plandate1").val(),
                 	    	plandate2:$("#plandate2").val(),
                 	    	actualdate1:$("#actualdate1").val(),
                 	    	actualdate2:$("#actualdate2").val(),
                 	    	statusSearch:$("#statusSearch").val(),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/product/confirmImport.ef",
												datatype : "json",
												search : true,
												mtype : "post"
											}).trigger("reloadGrid");
							return false;
						});
	});
</script>

<script type="text/javascript"> 
         
             
             <!--SAP-->
              $(function() { 
                  $("#importMESBtn").click(function() {
                	 
                	  var wbscode=$.trim($("#productPlanCodeId").val());
                	  
                	  //alert("ready to import wbs="+wbscode);
                	  alert($("#productCategory").val());
                	  wbscode= wbscode.toUpperCase();
                	  var productCategory=$.trim($("#productCategory").val());
                	  var productType=$.trim($("#productType").val());
                	  alert("ready to import wbs="+wbscode+",cate="+productCategory+",pr=="+productType);
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	wbs:wbscode,
                 	    	category:productCategory,
                 	    	product:productType,
                 	    
                 	    	statusSearch:$("#statusSearch").val(),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/work/murgeReadWBSToDoPage.ef",
												datatype : "json",
												search : true,
												mtype : "post"
											}).trigger("reloadGrid");
							return false;
						});
	});
</script>

<script type="text/javascript"> 
         
             
             <!--SAP-->
              $(function() { 
                  $("#ajaxSAPBtn").click(function() {
                	  var d1=$("#plandate1").val();
                	  if(d1==''){
                		  alert("can't send ");
                		  return;
                	  }
                	  var wbscode=$.trim($("#productPlanCodeId").val());
                	  wbscode= wbscode.toUpperCase();
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:wbscode,
                 	    	plandate1:$("#plandate1").val(),
                 	    
                 	    	statusSearch:$("#statusSearch").val(),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/work/readSAPWBSToDoPage.ef",
												datatype : "json",
												search : true,
												mtype : "post"
											}).trigger("reloadGrid");
							return false;
						});
	});
</script>

<script type="text/javascript"> 
         
             
             <!--SAP-->
              $(function() { 
                  $("#ajaxSAPBreakerBtn").click(function() {
                	  var wbscode=$.trim($("#productPlanCodeId").val());
                	  wbscode= wbscode.toUpperCase();
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:wbscode,
                 	    	plandate1:$("#plandate1").val(),
                 	    
                 	    	statusSearch:$("#statusSearch").val(),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/work/readSAPBreakerToDoPage.ef",
												datatype : "json",
												search : true,
												mtype : "post"
											}).trigger("reloadGrid");
							return false;
						});
	});
</script>
<div class="accordion container-fluid nopadding"" id="accordion-parent">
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
							<span class="input-group-text ems-input-label">项目号</span> <input
								type="text" id="productPlanCodeId" class="form-control"
								placeholder="" name="productPlanCode">
						</div>
					</div>
					<div class="col-sm-3" style="display:none">
						<div class="input-group">
							<span class="input-group-text ems-input-label">产品系列</span> 
							<select id="productCategory" class="form-control">
							  <option value="C-GIS" selected>C-GIS</option>
							  <option value="HWG">环网柜</option>
							</select>
						</div>
					</div>
					<div class="col-sm-3" style="display:none">
						<div class="input-group">
							<span class="input-group-text ems-input-label">产品</span> 
							<select id="productType" class="form-control">
							  <option value="1">柜体</option>
							  <option value="2" selected>气箱</option>
							  <option value="3">机构</option>
							</select>
							
						</div>
					</div>
                    
					<!-- <div class="col-sm-3">
						<div class="input-group">
							<span class="input-group-text">下发日期</span>
							<div class="input-group date form_date" data-date=""
								data-date-format="yyyy-MM-dd" data-link-field="dtp_input2"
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
					</div> -->
					 <!-- <div class="col-sm-2">
						<button class="btn btn-primary" id='ajaxSearchBtn'>
							<i class="icon-ok "></i> 从设计平台导入气箱计划
						</button>

					</div> -->
					 <div class="col-sm-2">
						<button class="btn btn-primary" id='ajaxSAPBtn'>
							<i class="icon-ok "></i> 从MES导入计划
							
						</button>

					</div>
					<!--  <div class="col-sm-2">
						<button class="btn btn-primary" id='ajaxSAPBtn'>
							<i class="icon-ok "></i> 从MES平台导入气箱计划
						</button>

					</div>
					 <div class="col-sm-2">
						<button class="btn btn-primary" id='ajaxSAPBreakerBtn'>
							<i class="icon-ok "></i> 从MES平台导入断路器计划
						</button>

					</div> -->
					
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
