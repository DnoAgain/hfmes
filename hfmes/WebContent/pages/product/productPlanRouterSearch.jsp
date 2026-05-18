<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$.trim($("#productPlanRouterCodeId").val()),
                 	    	nameEn: $.trim($("#productPlanRouterNameEnId").val()),
                 	    	nameCn:$.trim($("#productPlanRouterNameCnId").val()),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/product/ajaxSearchProductPlanRouterList.ef",  
              			datatype : "json",
              			search : true,
              			type : "post"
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
					  <form>
						<div class="row">	
						                <div class="col-sm-3 col-compact">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">SN</span>
									               <input type="text" id="productPlanSwitchgearCodeId"  class="form-control" placeholder="" name="productPlanSwitchgearCode"> 
									           </div>
									    </div>
									    						
									    <div class="col-sm-3 col-compact">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">WBS</span>
									               <input type="text"  id="wbsId"  class="form-control" placeholder="" name="productPlanSwitchgearWbs" > 
									           </div>
									    </div>
									    
									    <div class="col-sm-2 col-compact">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">产品大类</span>
									         	   <select id="category">
									         	      <option value="-1">全部</option>
									         	      <option value="24">DQS-12</option>
									         	      <option value="25">DQS-24</option>
									         	      <option value="26">DQS-40.5</option>
									         	      <option value="27">DQC-12</option>
									         	      <option value="28">DQC-24</option>
									         	      <option value="29">DQC-40.5</option>
									         	      <option value="30">DQC-38(伊顿)</option>
									         	      <option value="41">DQK-12</option>
									         	      <option value="42">DQK-24</option>
									         	      <option value="44">DQN-12</option>
									         	   </select>
									                
									           </div>
									    </div>
									    <div class="col-sm-2 col-compact">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">组合类型</span>
									         	   <input id="combineTypeId" class="form-control" >
									           </div>
									    </div>
									    <div class="col-sm-2 col-compact">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">状态</span>
									         	   <select id='statusId'>
									         	      <option value='-1'>所有</option>
									         	      <option value='0'>新</option>
									         	      <option value='1'>下发生产</option>
									         	      <option value='2'>已开工</option>
									         	      <option value='3'>已完工</option>
									         	      <option value='4'>终止</option>
									         	      <option value='5'>取消</option>
									         	   </select>
									                
									           </div>
									    </div>
									  
								      
								    </div> <!-- end row -->
								    <p/>
								    <div class=" row">
								     
								        <div class="col-sm-3 col-compact">
											<div class="input-group nowrap">
												<span class="input-group-text">开工日期:</span>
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
										<div class="col-sm-3 col-compact">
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
								    </div><!-- end row -->
								    </form>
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