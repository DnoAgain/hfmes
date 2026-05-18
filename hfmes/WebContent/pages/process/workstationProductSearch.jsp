<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	factoryCode: $("#factoryCodeId").val(),
                 	    	productlineCode:$("#productlineCodeId").val(),
                     	    startIndex:0,
                     	   rowsPerPage:20
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/process/ajaxSearchWorkstationProductList.ef",  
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
									         	 <span class="input-group-text ems-input-label">所属企业</span>
									         	  <select   id="factoryCodeId" class="form-control" >		
									                  				  <option></option>		              
                                                                      <c:forEach var="factory" items="${factoryList}">
                                                                           <option value="${factory.code}">${factory.nameCn}</option>
                                                                        </c:forEach>
                                                  </select> 
									           </div>
									    </div>
						                <div class="col-sm-3">
									          <div class="input-group">
									         	 <span class="input-group-text ems-input-label">所属生产线</span>
									         	  <select   id="productlineCodeId" class="form-control" >		
									                  				  <option></option>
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
						
					  </form> 	
					  </div>
					   
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
     <script>
     $("#factoryCodeId").change(function(){
   	  var  formdata = new FormData();
         
		  formdata.append('factoryCode',$('#factoryCodeId').val());

         var actionUrl= "<%=request.getContextPath()%>/bas/getproductlineByFactory.ef";
             jQuery.ajax( {  
				type:"POST",
		        url : actionUrl,  
		        data : formdata , /*formdata,*/  
		        user : "json",  
		        cache : false,  
		        processData : false,
		        contentType : false,  
		        error : function() {  				              
		            Message.showWarning("操作不成功！");
		        },  
		        success : function(data) {
		        	//var arrlist=JSON.parse("[{code:'a',value:1},{code:'b',value:2}]");
		        	//var arrlist=eval("[{code:'a',value:1},{code:'b',value:2}]");
		        	
		        	var arrlist=eval(data);
		        	$("#productlineCodeId").empty();
		        	$("#productlineCodeId").append("<option selected></option>")
		        	for(i=0;i<arrlist.length;i++){
		        		
		        			$("#productlineCodeId").append("<option value='"+arrlist[i].code+"'>"+arrlist[i].nameCn+"</option>");	
		        		
		        		
		        	}
		        	
		        }  
		    });   
   });
     
     


     
     </script>
