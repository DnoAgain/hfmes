<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$.trim($("#qcDefectCodeCodeId").val()),
                 	    
                 	    	nameCn:$.trim($("#qcDefectCodeNameCnId").val()),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qc/ajaxSearchQcDefectCodeList.ef",  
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
									               <input type="text" id="qcDefectCodeCodeId"  class="form-control" placeholder="" name="qcDefectCodeCode"> 
									           </div>
									    </div>						
									   
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">描述</span>
									               <input type="text"  id="qcDefectCodeNameCnId" class="form-control" placeholder="" name="qcDefectCodeNameCn"> 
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
					  </form> 	 
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
     <script>
     
		 function  getDefectCodeFromQMS(){
			    var  formdata = new FormData();
        	        
				
				
             var actionUrl= "<%=request.getContextPath()%>/qc/getQcdefectFromQMS.ef";
                jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function(e) {  				              
			            alert("操作不成功！"+e);
			        },  
			        success : function(data) {
			        	data=JSON.parse(data);
			        
				        	if(data.resultCode.localeCompare("success")==0){
				        		//Message.showNotify("成功",1000);
				        		
				        		reloadDataGrid();
				        		
				        	}else{
				        		Message.showNotify(data.message,1000);
				        		
				        		
				        	   
				          }  
			        	
			        } //**end success **/ 
			    });  //end ajax **/ 
		 }
	</script>
