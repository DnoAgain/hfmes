<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() { 
                	 // Message.showWarning("serch organization");
                	 // Message.showWarning("<%=request.getContextPath()%>/security/ajaxSearchEmsList.ef"); 
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 		organizationCode:$("#organizationCodeId").val(),
                 		organizationNameEn: $("#organizationNameEnId").val(),
                 		organizationNameCn:$("#organizationNameCnId").val(),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }}); 
                 	  
                 	  
                 	 /*  Message.showWarning($("#userNameEnId").val());
                 	  Message.showWarning($("#userNameCnId").val()); */
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/security/ajaxSearchEmsList.ef",  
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
									         	 <span class="input-group-text ems-input-label">EMS编码</span>
									               <input type="text" id="organizationCodeId"  class="form-control" placeholder="" name="organizationCode"> 
									           </div>
									    </div>						
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">英文名</span>
									               <input type="text"  id="organizationNameEnId"  class="form-control" placeholder="" name="organizationNameEn" > 
									           </div>
									    </div>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">中文名</span>
									               <input type="text"  id="organizationNameCnId" class="form-control" placeholder="" name="organizationNameCn"> 
									           </div>
									    </div>
									   <div class="col-sm-3">
									         <button class="btn btn-primary" id='ajaxSearchBtn' >
												<i class="icon-ok "></i>
												 查询
											</button> 	
												
											<button class="btn " type="reset">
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
    