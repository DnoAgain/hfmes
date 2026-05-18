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
                 	    	code:$("#breakerCharactersTestCodeId").val().toUpperCase(),
                 	    	orderCode:$("#orderCodeId").val().toUpperCase(),
                 	    	result: $("#resultId").val(),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qc/ajaxSearchBreakerCharactersTestList.ef",  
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
									         	 <span class="input-group-text ems-input-label">编码</span>
									               <input type="text" id="breakerCharactersTestCodeId"  class="form-control" placeholder="" name="breakerCharactersTestCode"> 
									           </div>
									    </div>	
									    
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">合同号</span>
									               <input type="text" id="orderCodeId"  class="form-control" placeholder="" name="orderCode"> 
									           </div>
									    </div>
									    					
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">测试结果</span>
												    <select   id="resultId" class="form-control" >
												      <option value=""></option>
												      <option value="1">通过</option>
												      <option value="0">不通过</option>
												    </select>
									           </div>
									    </div>
									   <%--  <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">特性测试工位</span>
									               <select   id="workstationcodeId" class="form-control" >	
									                                  <option value=""></option>	
                                                                      <c:forEach var="ProductlineWorkstation" items="${workstationcodeList}">
                                                                           <option value="${ProductlineWorkstation.code}">${ProductlineWorkstation.nameCn}</option>
                                                                        </c:forEach>
                                                  </select> 
									           </div>
									    </div> --%>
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
