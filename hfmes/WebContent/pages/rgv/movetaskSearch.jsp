<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	sn:$.trim($("#snId").val()),
                 	    	fromCell: $.trim($("#fromCellId").val()),
                 	    	toCell:$.trim($("#toCellId").val()),
                 	    	status:$.trim($("#statusId").val()),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/rgv/ajaxSearchMovetaskList2.ef",  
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
									         	 <span class="input-group-text ems-input-label">SN</span>
									               <input type="text" id="snId"  class="form-control" placeholder="" name="sn"> 
									           </div>
									    </div>						
									    <div class="col-sm-2">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">起点</span>
									               <input type="text"  id="fromCellId"  class="form-control" placeholder="" name="fromCell" > 
									           </div>
									    </div>
									    <div class="col-sm-2">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">终点</span>
									               <input type="text"  id="toCellId" class="form-control" placeholder="" name="toCell"> 
									           </div>
									    </div>
									    <div class="col-sm-2">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">状态</span>
									               <select id="statusId" class="form-control" name="toCell"> 
									                 <option value="-1">所有</option>
									                 <option value="0">新</option>
									                 <option value="1">正在执行</option>
									                 <option value='2'>已经完成</option>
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
					 </div>
					 </div>
					  
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
