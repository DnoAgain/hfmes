<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$("#productPlanDetailOutputCodeId").val().toUpperCase(),
                 	    	planCode: $("#planCodeId").val().toUpperCase(),
                 	    	orderCode:$("#orderCodeId").val().toUpperCase(),
                 	    	offline:$("#offlineId").val(),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/product/ajaxSearchProductPlanDetailOutputList.ef",  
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
						                <div class="col-sm-2">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">产品编码</span>
									               <input type="text" id="productPlanDetailOutputCodeId"  class="form-control" placeholder="" name="productPlanDetailOutputCode"> 
									           </div>
									    </div>	
									    <div class="col-sm-2">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">合同号</span>
									               <input type="text"  id="orderCodeId" class="form-control" placeholder=""> 
									           </div>
									    </div>					
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">计划单号</span>
									               <input type="text"  id="planCodeId"  class="form-control" > 
									           </div>
									    </div>
									    
									    <div class="col-sm-2">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">下线</span>
									              <!--  <input type="text"  id="testedId" class="form-control" placeholder=""> --> 
									               <select id="offlineId"  class="form-control">
									                 <option value=""></option>
									                 <option value="1">是</option>
									                 <option value="0">否</option>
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
