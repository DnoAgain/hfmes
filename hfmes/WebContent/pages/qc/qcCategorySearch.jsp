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
                 	    	code:$.trim($("#qcCategoryCodeId").val()),
                 	    	nameEn: $.trim($("#qcCategoryNameEnId").val()),
                 	    	nameCn:$.trim($("#qcCategoryNameCnId").val()),
                 	    	product:$("#airCategoryId").val(),
                     	    startIndex:0,
                     	   rowsPerPage:rowNum
                  	     }}); 
                 	 
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qc/ajaxSearchQcCategoryList1.ef",  
              			datatype : "json",
              			search : true,
              			mtype : "post"
              		 }).trigger("reloadGrid");
                	  return false;
                  });
              });
              
              $(function() { 
                  $("#ajaxCopyBtn").click(function() {
                        copyCategory();
                  });
              });
              function copyCategory(){
            	      fromId=$("#airCategoryFromId").val();
            	      toId=$("#airCategoryToId").val();
            	      alert(fromId+","+toId);
            	      sendCopy(fromId,toId);
              }
           
        
        
              function sendCopy(fromCategoryId, toCateogryId){
         

                    var  formdata = new FormData();
                   
					formdata.append('fromProduct',fromCategoryId);
					formdata.append('toProduct',toCateogryId);
					
                   

                    var actionUrl= "<%=request.getContextPath()%>/qc/ajaxCopyCategory.ef";
                        jQuery.ajax( {  
						type:"POST",
				        url : actionUrl,  
				        data : formdata , /*formdata,*/  
				        user : "json",  
				        cache : false,  
				        processData : false,
				        contentType : false,  
				        error : function() {  				              
				            alert("操作不成功！");
				        },  
				        success : function(data) {
				        	        data=JSON.parse(data);
						        	if(data.resultCode.localeCompare("success")!=0){
						        		errstr="<table><tr><th align='center'>错误属性</th><th align='center'>错误代码</th><th align='center'>错误信息</th></tr>";
						        		errstr= errstr+"<tr><td align='left'>数据错误</td><td align='left'>"+data.resultCode +"</td><td align='left'>"+data.message+"</td></tr>";
						        		//if(typeof(data.baseErrors)!="undefined")
						        		if(data.baseErrors)
						        		for(i=0 ;i< data.baseErrors.length;i++){
						        			ferror= data.baseErrors[i];	
						        			errstr= errstr+"<tr><td align='left'>"+ferror.fieldName+"</td><td align='left'>"+ferror.codeName+"</td><td align='left'>"+ferror.description+"</td></tr>";
					        			   
					        		    }
						        		errstr=errstr+"</table>";
						        		 $('#messageDiv').html(errstr);
						        	}else{
						        	   //$('#messageDiv').html('保存成功');
						        	    showNotify();
						           }  
				        	
				             }  //**end scuccess **/
				            }); /**end ajax **/
                        }
                        
                      function showNotify(){
                       	 Message.showNotify("操作成功",1000);
                      }       
                        
        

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
									               <input type="text" id="qcCategoryCodeId"  class="form-control" placeholder="" name="qcCategoryCode"> 
									           </div>
									    </div>
									    						
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">气箱分类</span>
									         	   <select id="airCategoryId"  class="form-control" placeholder="" name="airCategory" >
									         	   <c:forEach var="item" items="${products}">
									         	     <option value="${item.value}">${item.nameCn}(${item.value})</option>
									         	   </c:forEach>
									         	   </select>
									                
									           </div>
									    </div>
									    <!--  <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">中文名</span>
									               <input type="text"  id="qcCategoryNameCnId" class="form-control" placeholder="" name="qcCategoryNameCn"> 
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
								    <p/>
								    <div class="accordion-inner  row">	
						                
									    						
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">从气箱分类</span>
									         	   <select id="airCategoryFromId"  class="form-control" placeholder="" name="airCategory" >
									         	   <c:forEach var="item" items="${products}">
									         	     <option value="${item.value}">${item.nameCn}(${item.value})</option>
									         	   </c:forEach>
									         	   </select>
									                
									           </div>
									    </div>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">-->到气箱分类</span>
									         	   <select id="airCategoryToId"  class="form-control" placeholder="" name="airCategory" >
									         	   <c:forEach var="item" items="${products}">
									         	     <option value="${item.value}">${item.nameCn}(${item.value})</option>
									         	   </c:forEach>
									         	   </select>
									                
									           </div>
									    </div>
									   
									   <div class="col-sm-3">
									         <button class="btn btn-primary" id='ajaxCopyBtn' >
												复制检测目录
											</button> 
								       </div>
								      
								    </div> 
						</div>
					  </form> 	 
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
