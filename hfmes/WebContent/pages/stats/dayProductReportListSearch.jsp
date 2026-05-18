<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
            	  
            	  
                  $("#ajaxSearchBtn").click(function() {
                	 if($("#productdateId").val()==''){
                		 return;
                	 }
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 		   productDate:$("#productdateId").val(),
                     	   rowsPerPage:50
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/stats/searchTodayProductReport.ef",  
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
						
						                <div class="col-sm-4">
												<div class="input-group">
													<span class="input-group-text">生产日期</span>
													<div class="input-group date form_date" data-date=""
														data-date-format="yyyy/MM/dd" data-link-field="dtp_input1"
														data-link-format="yyyy-mm-dd">
														<input class="form-control" id="productdateId" name="productdateId" size="16" type="text" value=""
															readonly> 
															<span class="input-group-text"><span
															class="glyphicon glyphicon-remove"></span></span> <span
															class="input-group-text"><span
															class="glyphicon glyphicon-calendar"></span></span>
													</div>
													<input type="hidden" id="dtp_input1" value="" />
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
