<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 
<link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script>  

<script>

$(document).ready(function(){
  $('#functioncarCheckbox').iCheck({
    checkboxClass: 'icheckbox_square-green'
  });
  
  $('#highlandCheckbox').iCheck({
	    checkboxClass: 'icheckbox_square-green'
	  });
});
</script>
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                	  var functioncarv=false;
                	  var hightlandv=false;
                	  if($('#functioncarCheckboxFind').is(':checked')){
                		  
                		  functioncarv=1;
                		  Message.showWarning(functioncarv);
	                   }else{
	                	   functioncarv=0;
	                   }
                	  if($('#highlandCheckboxFind').is(':checked')){
                		  highlandv=1;
	                   }else{
	                	   highlandv=0;
	                   }
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	ratedVoltage:$.trim($("#ratedVoltageId").val()),
                 	    	ratedCurrent: $.trim($("#ratedCurrentId").val()),
                 	    	ratedShortcutSwcurrent:$.trim($("#ratedShortcutSwcurrentId").val()),
                 	    	frameModel:$.trim($("#frameModelId").val()),
                 	    	pollProvider:$.trim($("#pollProviderId").val()),
                 	        functioncar:functioncarv,
                 	    	highland:highlandv,
                     	    startIndex:0,
                     	    rowsPerPage:50
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/bas/ajaxSearchBreakerParameterList.ef",  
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
									         	 <span class="input-group-text ems-input-label">额定电压(KV)</span>
									               <select id="ratedVoltageId"  class="form-control" placeholder="" > 
									                 <option value=''></option>
									                   <c:forEach var="item" items="${ratedVoltages}" > 
                                                      <option value="${item.value}">${item.nameCn}</option>
                                                     </c:forEach> 
									               </select>
									           </div>
									    </div>						
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">额定电流(A)</span>
									               <select  id="ratedCurrentId"  class="form-control"  > 
									               <option value=''></option>
									               <c:forEach var="item" items="${ratedCurrents}" > 
                                                      <option value="${item.value}">${item.nameCn}</option>
                                                    </c:forEach> 
									               </select>
									           </div>
									    </div>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">额定开断电流(KA)</span>
									               <select  id="ratedShortcutSwcurrentId" class="form-control"> 
									                 <option value=''></option>
									                  <c:forEach var="item" items="${ratedShortsCurrents}" > 
                                                      <option value="${item.value}">${item.nameCn}</option>
                                                      </c:forEach>
									               </select>
									           </div>
									    </div>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">框架型号(mm)</span>
									               <select  id="frameModelId" class="form-control" > 
									               <option value=''></option>
									               <option value='650' >650</option>
									               <option value='800'>800</option>
									               <option value='1000'>1000</option>
									               </select>
									           </div>
									    </div>
								       <br/>
								       <br/>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">极柱供应商</span>
									             <select  id="pollProviderId" class="form-control"> 
									               <option value=''></option>
									               <c:forEach var="item" items="${pollProviderList}" > 
                                                      <option value="${item.code}">${item.nameCn}</option>
                                                     </c:forEach> 
									             </select>
									           </div>
									    </div>
									    
									     <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">隔离车</span>
									         	 <input type="checkbox" id="functioncarCheckboxFind"  class="">
									           </div>
									    </div>
									    <div class="col-sm-3">
									          <div class="input-group">
									         	 <span class="input-group-text ems-input-label">适于高海拔</span>
									         	 <input type="checkbox" id="highlandCheckboxFind" >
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
