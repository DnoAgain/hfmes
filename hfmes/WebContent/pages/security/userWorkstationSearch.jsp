<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                      var rowNum= $("#grid-table").getGridParam('rowNum');
                
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$.trim($("#userWorkstationCodeId").val()),
                 	    	nameEn: $.trim($("#userWorkstationNameEnId").val()),
                 	    	nameCn:$.trim($("#userWorkstationNameCnId").val()),
                     	    startIndex:0,
                     	   rowsPerPage:rowNum
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/security/ajaxSearchUserWorkstationList.ef",  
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
				   
					<div class="accordion-heading">
						 <a class="accordion-button nopadding"  data-bs-toggle="collapse"     data-bs-target="#status-according">查询条件</a>
					</div>
					<p  class='ems-small-dot-blue'></p>
					<%-- <form action="<%=request.getContextPath()%>/basdict/searchDataTypes.ef"> --%>
				 <%--  <form method="post"  action="<%=request.getContextPath()%>/basdict/ajaxSearchDataTypes.ef"> --%>
				 <form>
					<div id="status-according" class="accordion-body in collapse show">
						<div class="row"> 	
						                <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">编码</span>
									               <input type="text" id="userWorkstationCodeId"  class="form-control" placeholder="" name="userWorkstationCode"> 
									           </div>
									    </div>						
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">英文名</span>
									               <input type="text"  id="userWorkstationNameEnId"  class="form-control" placeholder="" name="userWorkstationNameEn" > 
									           </div>
									    </div>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">中文名</span>
									               <input type="text"  id="userWorkstationNameCnId" class="form-control" placeholder="" name="userWorkstationNameCn"> 
									           </div>
									    </div>
									   <div class="col-sm-3">
									         <button type='btn'  class="btn btn-primary" id='ajaxSearchBtn' >
												<i class="icon-ok "></i>
												 查询
											</button> 	
													
											<button type='btn'  class="btn" type="reset">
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
