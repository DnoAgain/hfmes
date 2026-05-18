<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	code:$.trim($("#qaTemplateCategoryCodeId").val()),
                 	    	nameEn: $.trim($("#qaTemplateCategoryNameEnId").val()),
                 	    	nameCn:$.trim($("#qaTemplateCategoryNameCnId").val()),
                     	    startIndex:0,
                     	   rowsPerPage:100
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/qa/ajaxSearchQaTemplateCategoryList.ef",  
              			datatype : "json",
              			search : true,
              			mtype : "post"
              		 }).trigger("reloadGrid");
                	  return false;
                  });
              });
              jQuery(function($){
                  $( "#ajaxCopyBtn" ).on('click', function(e){

                             var  formdata = new FormData();
                            
         					formdata.append('fromTemplate',$('#qaTemplateCategoryCodeId').val());
         					formdata.append('toTemplate',$('#copyTemplateCodeId').val());

                             var actionUrl= "<%=request.getContextPath()%>/qa/ajaxCopyTemplate.ef";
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
         				        	
         				        }  
         				    });   
                   });//end click
         });//end ready
              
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
									         	 <span class="input-group-text ems-input-label">模版编码</span>
									               <input type="text" id="qaTemplateCategoryCodeId"  class="form-control" placeholder="" name="qaTemplateCategoryCode"> 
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
								       <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">复制到</span>
									               <input type="text"  id="copyTemplateCodeId"  class="form-control" placeholder="" name="copyTemplateCode" > 
									           </div>
									    </div>
									    <div class="col-sm-3">
									         <button class="btn btn-primary" id='ajaxCopyBtn' >
												<i class="icon-ok "></i>
												 确认复制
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
