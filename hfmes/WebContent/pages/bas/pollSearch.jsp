<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                	  var highlandv=false;
                	  if($('#highlandCheckboxFind').is(':checked')){
                		  highlandv=1;
	                   }else{
	                	   highlandv=0;
	                   }
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$.trim($("#pollCodeId").val()),
                 	    	ratedVoltage:$.trim($("#ratedVoltageId").val()),
                 	    	ratedCurrent: $.trim($("#ratedCurrentId").val()),
                 	    	ratedShortcutSwcurrent:$.trim($("#ratedShortcutSwcurrentId").val()),
                 	    	pollProvider:$.trim($("#pollProviderId").val()),
                 	    	highland:highlandv,
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/bas/ajaxSearchPollList.ef",  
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
									         	 <span class="input-group-text ems-input-label">型号</span>
									               <input type="text" id="pollCodeId"  class="form-control" placeholder="" name="pollCode"> 
									           </div>
									    </div>						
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
									    <br/>
									    <br/>
									    <div class="col-sm-3">
									          <div class="input-group">
									         	 <span class="input-group-text ems-input-label">适于高海拔</span>
									         	 <input type="checkbox" id="highlandCheckboxFind" >
									           </div>
									           
									          
									    </div>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">供应商</span>
									             <select  id="pollProviderId" class="form-control" > 
									               <option value=''></option>
									                <c:forEach var="item" items="${pollProviderList}" > 
                                                      <option value="${item.code}">${item.nameCn}</option>
                                                     </c:forEach> 
									             </select>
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
