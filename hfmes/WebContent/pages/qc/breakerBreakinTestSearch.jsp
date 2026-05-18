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
                 	    	code:$("#breakerBreakinTestCodeId").val().toUpperCase(),
                 	    	result: $("#resultId").val(),
                 	    	orderCode:$("#orderCodeId").val().toUpperCase(),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qc/ajaxSearchBreakerBreakinTestList.ef",  
              			datatype : "json",
              			search : true,
              			mtype : "post"
              		 }).trigger("reloadGrid");
                	  return false;
                  });
              });
              
              
              $(function() { 
                  $("#readGYBtn").click(function() {
                	  var actionUrl= "<%=request.getContextPath()%>/qc/readQCFromSQLServer.ef";
                	  var  formdata = new FormData();
                	  formdata.append("readSQL",1);
                      jQuery.ajax( {  
						type:"post",
				        url : actionUrl,  
				        data : formdata ,
				        user : "json",  
				        cache : false,  
				        processData : false,
				        contentType : false,  
				        error : function(e) {  
				          Message.showWarning("操作不成功！");
				        },  
				        success : function(data) {
				           //Message.showWarning("成功读取GY");
				        	
				        }  
				    });   
                 	  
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
									         	 <span class="input-group-text ems-input-label">产品序列号</span>
									               <input type="text" id="breakerBreakinTestCodeId"  class="form-control" placeholder="" name="breakerBreakinTestCode">
									               
									                
									           </div>
									    </div>	
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">合同号</span>
									               <input type="text" id="orderCodeId"  class="form-control" name="orderCode"> 
									           </div>
									    </div>					
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">测试结果</span>
									               <!-- <input type="hidden"  id="resultId"  class="form-control" placeholder="" name="breakerBreakinTestNameEn" >
									               <input type="checkbox" id='checkboxSearch1' value='true' onclick = 'check(this)' />通过
												   <input type="checkbox" id='checkboxSearch2'  value='false' onclick = 'check(this)' />不通过  -->
												    <select   id="resultId" class="form-control" >
												      <option value=""></option>
												      <option value="1">通过</option>
												      <option value="0">不通过</option>
												    </select>
									           </div>
									    </div>
									    
									    
									   <%--  <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">磨合测试工位</span>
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
											<!-- <button class="btn" id='readGYBtn'>
												<i class="icon-ok "></i>
												ReadGY
											</button>  -->	
											
								       </div>
								      
								    </div> 
						</div>
					  </form> 	 
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
     
     
<!-- <script>
     function check(obj){
	   if(obj.id == 'checkboxSearch1' && obj.checked == true){
	      document.getElementById('checkboxSearch2').checked = false;
	      $('#resultId').val('1');
	     }
	   else if(obj.id == 'checkboxSearch2' && obj.checked == true){
	      document.getElementById('checkboxSearch1').checked = false;
	      $('#resultId').val('0');
	     }

	   }
</script> -->


