<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$.trim($("#qaTemplateItemCodeId").val()),
                 	    	nameEn: $.trim($("#qaTemplateItemNameEnId").val()),
                 	    	nameCn:$.trim($("#qaTemplateItemNameCnId").val()),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qa/ajaxSearchQaTemplateItemList.ef",  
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
						 <a class="accordion-toggle" data-toggle="collapse" data-parent="#accordion-parent" href="#status-according">分级</a>
					</div>
					<p  class='ems-small-dot-blue'></p>
					<%-- <form action="<%=request.getContextPath()%>/basdict/searchDataTypes.ef"> --%>
				 <%--  <form method="post"  action="<%=request.getContextPath()%>/basdict/ajaxSearchDataTypes.ef"> --%>
				 <form>
					<div id="status-according" class="accordion-body in collapse">
						<div class="accordion-inner  row">	
						                <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">模版编码</span>
									               <input type="text" id="qaTemplateCodeId"  class="form-control"  name="qaTemplateCode" value="${category.code }" readonly="true"> 
									           </div>
									    </div>						
									    <div class="col-sm-2">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">　目录序号</span>
									               <input type="text"  id="qaTemplateItemCategoryId"  class="form-control"   value="${category.seq }" readonly="true"> 
									           </div>
									    </div>
									    <div class="col-sm-7">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">上级目录中文描述</span>
									               <input type="text"  id="qaTemplateCategoryNameCnId" class="form-control"  value="${category.nameCn }" readonly="true"> 
									           </div>
									    </div>
									   
								      
								    </div> 
						</div>
					  </form> 	 
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
