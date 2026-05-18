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
                 	    	code:$.trim($("#qcItemCodeId").val()),
                 	    	categoryId: $.trim($("#categoryId").val()),
                 	    	orderProperty:'code',
                 	    	orderAsc:'ASC',
                 	    	nameCn:$.trim($("#qcItemNameCnId").val()),
                     	    startIndex:0,
                     	   rowsPerPage:rowNum
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qc/ajaxSearchQcItemList.ef",  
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
									         	 <span class="input-group-text ems-input-label">气箱分类</span>
									         	   <select id="airCategoryId"  class="form-control" placeholder="" name="airCategory" >
									         	   <c:forEach var="item" items="${products}">
									         	     <option value="${item.value}">${item.nameCn}</option>
									         	   </c:forEach>
									         	   </select>
									                
									           </div>
									    </div>					
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">目录</span>
									         	   <select select id='categoryId'>
									         	       <option value='-1'> </option>
									         	       <c:forEach var="category" items="${categoryListFind}">
                                                                           <option value="${category.id}">${category.nameCn}</option>
                                                                        </c:forEach>
									         	   </select>
									              
                                                   </div>
									    </div>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">编码</span>
									               <input type="text" id="qcItemCodeId"  class="form-control" placeholder="" name="qcItemCode"> 
									           </div>
									    </div>
									    <!-- <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">中文名</span>
									               <input type="text"  id="qcItemNameCnId" class="form-control" placeholder="" name="qcItemNameCn"> 
									           </div>
									    </div> -->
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
