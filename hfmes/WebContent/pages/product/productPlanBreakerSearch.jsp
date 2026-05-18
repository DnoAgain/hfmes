<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$.trim($("#productPlanBreakerCodeId").val()),
                 	    	wbs: $.trim($("#wbsId").val()),
                 	    	sn:$.trim($("#snId").val()),
                 	    	endDate:$("#endDateId").val(),
                 	    	nameEn: $.trim($("#productPlanBreakerNameEnId").val()),
                 	    	nameCn:$.trim($("#productPlanBreakerNameCnId").val()),
                     	    startIndex:0,
                     	   rowsPerPage:100
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/product/ajaxSearchProductBreakerList2.ef",  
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
									         	 <span class="input-group-text ems-input-label">编码</span>
									               <input type="text" id="productPlanBreakerCodeId"  class="form-control" placeholder="" name="productPlanBreakerCode"> 
									           </div>
									    </div>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">SN</span>
									               <input type="text" id="snId"  class="form-control" placeholder="" name="sn"> 
									           </div>
									    </div>
									   
									    
									    <div class="col-sm-3">
									     <div class="input-group">
									         	 <span class="input-group-text ems-input-label">WBS</span>
									               <input type="text"  id="wbsId"  class="form-control" placeholder="" name="productPlanBreakerWbs" > 
									           </div>
									    </div>
									    <div class="col-sm-3 col-sm-3-compact">
											<div class="input-group nowrap">
												<span class="input-group-text">完工日期:</span>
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
									   
								       
								    </div>
								    <p/>
								    <!-- new row -->  
								    <div class=" row">	
						                
									    
									   
									    
									    
									   <div class="col-sm-2 col-compact">
									         <button class="btn btn-primary" id='ajaxSearchBtn' >
												<i class="icon-ok "></i>
												 查询
											</button> 	
													&nbsp;
											<button class="btn" type="reset">
												<i class="icon-undo "></i>
												重置
											</button> 	
											
								       </div>
								       
								    </div>  
					 </div> 
						</div>
						</div>
						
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
