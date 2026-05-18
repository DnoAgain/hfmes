<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 		    deviceCode:$("#deviceCodeId").val(),
                 	    	parameterCode:$("#parameterCodeId").val(),
                 	    	fromDate:$("#fromDateTxt").val(),
                 	        endDate:$("#toDateTxt").val(),
                 	    	//nameEn: $("#processRecordNameEnId").val(),
                 	    	//nameCn:$("#processRecordNameCnId").val(),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/process/getDeviceProcessDataByDeviceAndParas.ef",  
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
					<!-- <p  class='ems-small-dot-blue'></p> -->
					<%-- <form action="<%=request.getContextPath()%>/basdict/searchDataTypes.ef"> --%>
				 <%--  <form method="post"  action="<%=request.getContextPath()%>/basdict/ajaxSearchDataTypes.ef"> --%>
				 <form>
					<div id="status-according" class="accordion-body in collapse">
							
					 <div  class="accordion-inner  row">     
						<div class="col-sm-4">
						<div class="input-group">
							<span class="input-group-text">从</span>
							<div class="input-group date form_datetime" data-date=""
								data-date-format="yyyy-MM-dd hh:ii" data-link-field="fromdate_input2"
								data-link-format="yyyy-mm-dd">
								<input class="form-control" id="fromDateTxt" name="fromDatetime" size="16" type="text" value=""
									readonly> <span class="input-group-text"><span
									class="glyphicon glyphicon-remove"></span></span> <span
									class="input-group-text"><span
									class="glyphicon glyphicon-calendar"></span></span>
							</div>
							<input type="hidden" id="fromdate_input2" value="" />
					   </div>
					</div>
					
					<div class="col-sm-4">
						<div class="input-group">
							<span class="input-group-text">到</span>
							<div class="input-group date form_datetime" data-date=""
								data-date-format="yyyy-MM-dd hh:ii" data-link-field="todate_input2"
								data-link-format="yyyy-mm-dd">
								<input class="form-control" id="toDateTxt" name="toDatetime" size="16" type="text" value=""
									readonly> <span class="input-group-text"><span
									class="glyphicon glyphicon-remove"></span></span> <span
									class="input-group-text"><span
									class="glyphicon glyphicon-calendar"></span></span>
							</div>
							<input type="hidden" id="todate_input2" value="" />
						</div>
					</div>
					
					<div class="col-sm-3">
									         <div class="input-group">
									             <input type='hidden' id='deviceCodeId' value='${device.code}'>
									         	 <span class="input-group-text ems-input-label">参数</span>									         	 
									               <!-- <input type="text" id="processRecordCodeId"  class="form-control" placeholder="" name="processRecordCode"> -->
									               <!-- <input type="text" id="parameterCodeId"  class="form-control" placeholder="" name="parameterCode">  -->
									               <select id='parameterCodeId'>
									               <option value=''>所有</option>
									               <c:forEach var="parameter" items="${parameters}">
									               <option value='${parameter.code}'>${parameter.nameCn}</option>
									               </c:forEach>
									               </select> 
									           </div>
									    </div>	
					</div>				    	
					
					<div class="accordion-inner  row">	
								        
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
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
     
     <script type="text/javascript">


/***hh:mm(08:09) 取得小时***/
function getHourFromHHMM(hm){
	//hm= actualStartHhMm;
	if(hm.length>5){
	  hh= hm.substr(0,3);
	  return Number(hh);
	}else{
		return (new Date()).getHours();
	}
	
}
/***hh:mm(09:09) 取得分钟***/
function getMinuteFromHhMm(hm){
	//hm= actualStartHhMm;
	if(hm.length>5){
	  mm= hm.substr(4,2);
	  return Number(mm);
	}else{
		return (new Date()).getMinutes();
	}
	
	
}



    $('.form_datetime').datetimepicker({
        language:  'zh-CN',
        weekStart: 1,
        todayBtn:  1,
		autoclose: 1,
		todayHighlight: 1,
		startView: 2,
		forceParse: 0,
        showMeridian: 1,
        todayHighlight:true
    });
	$('.form_date').datetimepicker({
        language:  'zh-CN',
        weekStart: 0,
        todayBtn:  1,
		autoclose: 1,
		todayHighlight: 1,
		startView: 2,
		minView: 2,
		forceParse: 0
    });
	$('.form_time').datetimepicker({
        language:  'zh-CN',
        weekStart: 1,
        todayBtn:  0,
		autoclose: 1,
		todayHighlight: 1,
		startView: 1,
		minuteStep:5,
		minView: 0,
		maxView: 1,
		forceParse: 0
    });
	
	
	
	 
</script>
