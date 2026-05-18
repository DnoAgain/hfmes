<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() { 
                	  <%-- alert("serch user");
                	  alert("<%=request.getContextPath()%>/security/ajaxSearchUserList.ef"); --%>
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	userCode:$("#userCodeId").val(),
                 	    	userNameEN: $("#userNameEnId").val(),
                 	    	userNameCN:$("#userNameCnId").val(),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                 	 /*  alert($("#userNameEnId").val());
                 	  alert($("#userNameCnId").val()); */
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/security/ajaxSearchUserList.ef",  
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
             查询条件
             </a>  
      
          </h4>
          <form>
					<div id="status-according" class="accordion-body in collapse show">
						
						    <div class="accordion-body">
						       <div class="row"> 	
						                <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">登录码</span>
									               <input type="text" id="userCodeId"  class="form-control" placeholder="" name="userCode"> 
									           </div>
									    </div>	
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">中文名</span>
									               <input type="text"  id="userNameCnId" class="form-control" placeholder="" name="userNameCn"> 
									           </div>
									    </div>					
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">英文名</span>
									               <input type="text"  id="userNameEnId"  class="form-control" placeholder="" name="userNameEn" > 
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
						</div>
					  </form> 	 
				</div>
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
    