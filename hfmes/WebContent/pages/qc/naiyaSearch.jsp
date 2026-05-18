<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$.trim($("#qcRecordCodeId").val()),
                 	    	wbs: $.trim($("#wbsId").val()),
                 	    	testType:$.trim($("#testTypeId").val()),
                 	   	startDate:$("#startDateId").val(),
             	      	endDate:$("#endDateId").val(),
             	      	result:$("#resultId").val(),
                 	    	orderProperty:'id',
                 	    	orderAsc:'DESC',
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qc/getQcRecordList.ef",  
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
						 <a class="accordion-toggle" data-toggle="collapse" data-parent="#accordion-parent" href="#status-according">查询条件</a>
					</div>
					<p  class='ems-small-dot-blue'></p>
					<%-- <form action="<%=request.getContextPath()%>/basdict/searchDataTypes.ef"> --%>
				 <%--  <form method="post"  action="<%=request.getContextPath()%>/basdict/ajaxSearchDataTypes.ef"> --%>
				 <form>
					<div id="status-according" class="accordion-body in collapse">
						<div class="accordion-inner  row">	
						                <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">产品SN</span>
									               <input type="text" id="qcRecordCodeId"  class="form-control" placeholder="" name="qcRecordCode"> 
									           </div>
									    </div>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">WBS</span>
									               <input type="text" id="wbsId"  class="form-control" placeholder="" name="qcRecordCode"> 
									           </div>
									    </div>		
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">测试类型</span>
									         	   <select id="testTypeId">
									         	      <option value="-1">全部</option>
									         	      <option value="DQSMH">DQS磨合测试</option>
									         	      <option value="DQSJX">DQS机械特性测试</option>
									         	      <option value="DQCMH">DQC断路器磨合测试</option>
									         	      <option value="DQCJX">DQC断路器机械特性测试</option>
									         	      <option value="DQCSGW">DQC三工位开关测试</option>
									         	      
									         	      <option value="HJ">氦检</option>
									         	      <option value="NY">耐压测试</option>
									         	   </select>
									              
									           </div>
									    </div>	
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">判定结果</span>
									         	   <select id="resultId">
									         	      <option value="-1">全部</option>
									         	      <option value="1">通过</option>
									         	      <option value="2">不通过</option>
									         	   </select>
									              
									           </div>
									    </div>						
									   
									   
								      
								    </div> 
								    <p/>
								    <div class="accordion-inner  row">	
						                <div class="col-sm-3 col-sm-3-compact">
											<div class="input-group">
												<span class="input-group-text">测试日期从:</span>
												<div class="input-group date form_date" data-date=""
													data-date-format="yyyy-MM-dd" data-link-field="dtp_input2"
													data-link-format="yyyy-mm-dd">
													<input class="form-control" id="startDateId" name="startDate"
														size="16" type="text" value="" readonly> <span
														class="input-group-text"><span
														class="glyphicon glyphicon-remove"></span></span> <span
														class="input-group-text"><span
														class="glyphicon glyphicon-calendar"></span></span>
												</div>
												<input type="hidden" id="dtp_input2" value="" />
											</div>
										</div>
										<div class="col-sm-3 col-sm-3-compact">
											<div class="input-group">
												<span class="input-group-text">到:</span>
												<div class="input-group date form_date" data-date=""
													data-date-format="yyyy-MM-dd" data-link-field="dtp_input2"
													data-link-format="yyyy-mm-dd">
													<input class="form-control" id="endDateId" name="endDate"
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
									         <button class="btn btn-primary" id='ajaxSearchBtn' >
												<i class="icon-ok "></i>
												 查询
											</button> 	
													
											<button class="btn" type="reset">
												<i class="icon-undo "></i>
												重置
											</button> 	
											
								       </div>
								      
								    </div> 
						</div>
					  </form> 	 
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p>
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
