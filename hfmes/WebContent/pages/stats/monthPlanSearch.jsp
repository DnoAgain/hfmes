<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/external/json/json2.js"></script>
<script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
            	  var myDate= new Date();
            	  var year= myDate.getFullYear();
            	 
      			
      			 var month = myDate.getMonth() + 1;
      			 $("#fromYearId").val(year);  
      			 $("#toYearId").val(year);
      			 $("#fromMonthId").val(month);
      			 $("#toMonthId").val(month);
      			 
      			$("#fromYearMinusBtn").click(function(){
      				$("#fromYearId").val($("#fromYearId").val()-1);  
      			});
      			
      			$("#fromYearPlusBtn").click(function(){
      				//Message.showWarning("s="+$("#fromYearId").val());
      				$("#fromYearId").val($("#fromYearId").val()-0+1);  
      			});
      			
      			$("#toYearMinusBtn").click(function(){
      				$("#toYearId").val($("#toYearId").val()-1);  
      			});
      			
      			$("#toYearPlusBtn").click(function(){
      				$("#toYearId").val($("#toYearId").val()-0+1);  
      			});
      			
      			
                  $("#ajaxSearchBtn").click(function() {
                	  var  yy= $("#fromYearId").val();
                	  if(yy<2000){
                		  Message.showWarning('查询时间不得早于2000年!');
                		  return;
                	  }
                	  var  yy1= $("#toYearId").val();
                	 /* if(yy1<2000 || yy1>year){
                		  Message.showWarning('查询时间不得晚于今年!');
                		  return;
                	  }*/
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	fromYear: $("#fromYearId").val(),
                 	    	fromMonth:$("#fromMonthId").val(),
                 	    	toYear:$("#toYearId").val(),
                 	    	toMonth:$("#toMonthId").val(),	
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/stats/ajaxSearchMonthPlanList.ef",
												datatype : "json",
												search : true,
												mtype : "post"
											}).trigger("reloadGrid");
							return false;
						});
	});
</script>

<div class="accordion" id="accordion-parent">
	<div class="accordion-group">

		<div class="accordion-heading">
			<a class="accordion-toggle" data-toggle="collapse"
				data-parent="#accordion-parent" href="#status-according">查询条件</a>
		</div>
		<p class='ems-small-dot-blue'></p>
		<%-- <form action="<%=request.getContextPath()%>/basdict/searchDataTypes.ef"> --%>
		<%--  <form method="post"  action="<%=request.getContextPath()%>/basdict/ajaxSearchDataTypes.ef"> --%>
		<form>
			<div id="status-according" class="accordion-body in collapse">
				<div class="accordion-inner  row">
					<div class="col-sm-3">
						<div class="input-group">
							<span class="input-group-text ems-input-label">从[年]</span> <span
								class=" input-group-text" id='fromYearMinusBtn'> <i
								class='glyphicon glyphicon-minus'></i>
							</span> <input type="text" id="fromYearId" class="form-control"
								placeholder="" name="fromYear"
								onkeyup="value=value.replace(/[^\d]/g,'')"
								onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))">

							<span class=" input-group-text" id='fromYearPlusBtn'> <i
								class='glyphicon glyphicon-plus'></i>
							</span>


						</div>
					</div>
					<div class="col-sm-2">
						<div class="input-group">
							<select id="fromMonthId" class="form-control" name="fromMonth">
								<option value='1'>1月</option>
								<option value='2'>2月</option>
								<option value='3'>3月</option>
								<option value='4'>4月</option>
								<option value='5'>5月</option>
								<option value='6'>6月</option>
								<option value='7'>7月</option>
								<option value='8'>8月</option>
								<option value='9'>9月</option>
								<option value='10'>10月</option>
								<option value='11'>11月</option>
								<option value='12'>12月</option>
							</select>



						</div>
					</div>
					<div class="col-sm-3">
						<div class="input-group">
							<span class="input-group-text ems-input-label">到[年]</span> <span
								class=" input-group-text" id='toYearMinusBtn'> <i
								class='glyphicon glyphicon-minus'></i>
							</span> <input type="text" id="toYearId" class="form-control"
								placeholder="" name="toYear"
								onkeyup="value=value.replace(/[^\d]/g,'')"
								onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))">

							<span class=" input-group-text" id='toYearPlusBtn'> <i
								class='glyphicon glyphicon-plus'></i>
							</span>


						</div>


					</div>
					<div class="col-sm-2">
						<div class="input-group">

							<select id="toMonthId" class="form-control" name="toMonth">
								<option value='1'>1月</option>
								<option value='2'>2月</option>
								<option value='3'>3月</option>
								<option value='4'>4月</option>
								<option value='5'>5月</option>
								<option value='6'>6月</option>
								<option value='7'>7月</option>
								<option value='8'>8月</option>
								<option value='9'>9月</option>
								<option value='10'>10月</option>
								<option value='11'>11月</option>
								<option value='12'>12月</option>
							</select>
						</div>
					</div>
				</div>
				<div class='row'>
                    <p></p>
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
		</form>
	</div>
</div>
<p class='ems-inner-line'>&nbsp;</p>
<p class='ems-small-dot-blue'></p>
