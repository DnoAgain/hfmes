<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$.trim($("#yidunMapCodeId").val()),
                 	    	nameCn: $.trim($("#yidunMapNameCnId").val()),
                 	    
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qa/ajaxSearchYidunMapList.ef",  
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
									         	 <span class="input-group-text ems-input-label">编码</span>
									               <input type="text" id="yidunMapCodeId"  class="form-control" placeholder="" name="yidunMapCode"> 
									           </div>
									    </div>						
									    
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">中文名</span>
									               <input type="text"  id="yidunMapNameCnId" class="form-control" placeholder="" name="yidunMapNameCn"> 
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
						</div>
						
					  </form> 
					  </div>
					  	 
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
