<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
 jQuery(function($){
	 
	 $( "#resestBtn" ).on('click', function(){
		 $('#productSerialCodeInput').val("");
		 $("#planCodeTxt").text("");
         $("#contactNoTxt").text("");
         $('#customerText').text("");
         $("#productSerialCodeText").text("");
         $("#productDetailIdText").text("");
         $("#planDetailId").val("");
         
	 });
	 
	 
	 $( "#trashBtn" ).on('click', function(){
		 var  formdata = new FormData();
		
         var actionUrl= "<%=request.getContextPath()%>/process/clearProcess.ef";
             jQuery.ajax( {  
				type:"POST",
		        url : actionUrl,  
		        data : formdata , /*formdata,*/  
		        user : "json",  
		        cache : false,  
		        processData : false,
		        contentType : false,  
		        error : function(jqXHR,textStatus,errorThrown) {  				              
		            Message.showWarning("操作不成功！");
		           
		        },  
		        success : function(data) {
		        	
		        	Message.showWarning("完成清除数据!");
		        	
		        }  
		    }); 
         
	 });
     $( "#ajaxSearchBtn" ).on('click', function(){

                var  formdata = new FormData();
               
				formdata.append('serialCode',$('#productSerialCodeInput').val().toUpperCase());
				
               

                var actionUrl= "<%=request.getContextPath()%>/process/productSearchBySearial.ef";
                    jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function(jqXHR,textStatus,errorThrown) {  				              
			            Message.showWarning("查询操作不成功！");
			            
			            Message.showWarning(jqXHR.readyState +"--"+jqXHR.status);
			            
			            //Message.showWarning(jqXHR.statusText);
			            //Message.showWarning(errorThrown);
			            
			            //Message.showWarning(jqXHR.readyState +"--"+jqXHR.status+"--"+jqXHR.statusText+"--"+jqXHR.responseText);
			            //Message.showWarning(textStatus);
			            //Message.showWarning(errorThrown);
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
				     		 //$('#messageDiv').html(errstr);
				     		
				     		$("#planCodeTxt").text("");
				            $("#contactNoTxt").text("");
				            $('#customerText').text("");
				            $("#productSerialCodeText").text("");
				            $("#productDetailIdText").text("");
				            $("#planDetailId").val("");
				     	}else{
				     		$("#planCodeTxt").text(data.simpleObject.planNo);
				            $("#contactNoTxt").text(data.simpleObject.orderNo);
				            $('#customerText').text(data.simpleObject.customerName);
				            $("#productSerialCodeText").text(data.simpleObject.serialCode);
				            $("#productDetailIdText").text(data.simpleObject.productCode+"-"+data.simpleObject.ratedVoltage+"/"+data.simpleObject.ratedCurrent+"-"+data.simpleObject.ratedShortcutCurrent);
				     		$("#planDetailId").val(data.simpleObject.planDetailId);
				            // $('#messageDiv').html("");
				          }  
			        	
			        }  
			    });   
      });//end click
});//end ready
           
        </script> 
 
     <div class="accordion" id="accordion-parent">
        <div class="accordion-group">
				   
					<div class="accordion-heading">
						 <a class="accordion-toggle" data-toggle="collapse" data-parent="#accordion-parent" href="#status-according">输入产品编号</a>
					</div>
					<p  class='ems-small-dot-blue'></p>
			
				 
					<div id="status-according" class="accordion-body in collapse">
					 
						<div class="accordion-inner  row">	
						             			
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">产品序列号</span>
									               <input type="text"  id="productSerialCodeInput"  class="form-control" placeholder="" > 
									           </div>
									    </div>
					                    
					                    <div class="col-sm-6">
									         <button class="btn btn-primary" id='ajaxSearchBtn' >
												<i class="icon-ok "></i>
												 查询
											</button> 	
													
											<button class="btn" type="button" id="resestBtn">
												<i class="icon-undo "></i>
												重置
											</button> 
											<button class="btn" type="button" id="trashBtn">
												<i class="icon-trash "></i>
												清除废旧数据
											</button> 	
											
								       </div>
								     
		                      </div>	      
							
						</div>
					 	 
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
