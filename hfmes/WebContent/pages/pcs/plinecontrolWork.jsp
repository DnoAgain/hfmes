<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>

	
    


<script type="text/javascript"> 

             <!--将查询条件传送给jqgrid-->
              
           
              $(function() { 
                  $("#confirmBtn").click(function() {
                	   
                	     var movefrom= $("movefromId").val();
                	     var moveto= $("movetoId").val();
                	     var sn3= $("productsn3").val();
                	     if(movefrom=='' ){
                	       
              	    	   Message.showNotify("请输入起始工位",1000);
              	    	   return;
              	     }
                	     if(moveto=='' ){
                  	       
                	    	   Message.showNotify("请输入目的工位",1000);
                	    	   return;
                	     }
                	  confirmSubmit(); 
                	    
	             });/**end click **/
                  
              });
              
              $(function() { 
                  $("#cancelBtn").click(function() {
                	   
                	     var movefrom= $("movefromId").val();
                	     var moveto= $("movetoId").val();
                	     
                	     if(movefrom=='' ){
                	       
              	    	   Message.showNotify("请输入要取消的起始工位",1000);
              	    	   return;
              	     }
                	     if(moveto=='' ){
                  	       
                	    	   Message.showNotify("请输入要取消的目的工位",1000);
                	    	   return;
                	     }
                	  cancelMoveSubmit(); 
                	    
	             });/**end click **/
                  
              });
              
          $(function() {        
              $("#resetStationBtn").click(function(){
          	   
          	     resetStation();
          	     return false;
              }) ; 
            });
          function  resetStation(){
          	 var  formdata = new FormData();
          	    
      			formdata.append("wkmacAddr",$('#resetStationId').val());
      		   
      			
            var actionUrl= "<%=request.getContextPath()%>/plc/updateResetStation.ef";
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
      			        	if(data.resultCode.localeCompare("success")!=0){
      			        		Message.showWarning(data.message,1000);
      			        	}else{
      			        		Message.showNotify(data.message,1000);
      			         }  
      		        	
      		        }/*end sucess **/  
      		    });/**end ajax **/  
          }  
          
          $(function() {        
              $("#resetRgv1Btn").click(function(){
          	   
            	     resetRgv(101);
          	     return false;
              }) ; 
            });
          $(function() {        
              $("#resetRgv2Btn").click(function(){
          	   
            	     resetRgv(102);
          	     return false;
              }) ; 
            });
          
          
          
          $(function() {        
              $("#askRGV1Btn").click(function(){
          	   
            	     askRGV(1,$("#rgv1AskPosId").val());
          	     return false;
              }) ; 
            });
          $(function() {        
              $("#askRGV2Btn").click(function(){
          	   
            	  askRGV(2,$("#rgv2AskPosId").val());
          	     return false;
              }) ; 
            });
          function askRGV(rgvNum, pos){
        	 
  	        
  	        
  	        
  	        var  formdata = new FormData();
  	        formdata.append("movefrom",0);
  			formdata.append("moveto",0);
  			formdata.append("askpos",pos);
  			formdata.append("rgvnum",rgvNum);
  			
  			
  		     
  			
              
              var actionUrl= "<%=request.getContextPath()%>/plc/addRGVDirectTask.ef";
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
  				        	if(data.resultCode.localeCompare("success")!=0){
  				        		Message.showNotify(data.message,1000);
  				        	}else{
  				        		showNotify();
  				        	   
  				        		
  				         } /**end return ok*/ 
  			         }/**end success**/
  			        }); /**end ajax**/
          }
          function  resetRgv(agvNum){
          	 var  formdata = new FormData();
          	    
      			formdata.append("agvNum",agvNum);
      		   
      			
            var actionUrl= "<%=request.getContextPath()%>/plc/updateResetRgv.ef";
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
      			        	if(data.resultCode.localeCompare("success")!=0){
      			        		Message.showWarning(data.message,1000);
      			        	}else{
      			        		Message.showNotify(data.message,1000);
      			         }  
      		        	
      		        }/*end sucess **/  
      		    });/**end ajax **/  
          }
          $(function() {        
              $("#bindPlatformBtn").click(function(){
            	   bindPlatform();
            	   return false;
              });
          });
              
          function bindPlatform(){
         	 
    	        
    	        wkaddr=$("#bindPosId").val();
    	        platform=$("#bindPlatformId").val();
    	        
    	        
    	        var  formdata = new FormData();
    	        formdata.append("wkaddr",wkaddr);
    			formdata.append("platform",platform);
    			
    			
    		     
    			
                
                var actionUrl= "<%=request.getContextPath()%>/plc/addBindStation.ef";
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
    				        	if(data.resultCode.localeCompare("success")!=0){
    				        		Message.showNotify(data.message,1000);
    				        	}else{
    				        		showNotify();
    				        	   
    				        		
    				         } /**end return ok*/ 
    			         }/**end success**/
    			        }); /**end ajax**/
            }	   
          
          
          
          $(function() {        
              $("#clearRgv1Btn").click(function(){
          	   
            	     clearRgv(1);
          	     return false;
              }) ; 
            });
          $(function() {        
        	  $("#clearRgv2Btn").click(function(){
             	   
         	     clearRgv(2);
       	     return false;
           }) ; 
            });
          function  clearRgv(agvNum){
          	 var  formdata = new FormData();
          	    
      			formdata.append("agvNum",agvNum);
      		   
      			
            var actionUrl= "<%=request.getContextPath()%>/plc/updateClearRGVTask.ef";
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
      			        	if(data.resultCode.localeCompare("success")!=0){
      			        		Message.showWarning(data.message,1000);
      			        	}else{
      			        		Message.showNotify(data.message,1000);
      			         }  
      		        	
      		        }/*end sucess **/  
      		    });/**end ajax **/  
          }
   function showNotify(){
            		 Message.showNotify("已经确认完成",1000);
            	} 
   function confirmSubmit(){
	        console.log("confirm submit");
	        
	        
	        
	        var  formdata = new FormData();
	        formdata.append("movefrom",$("#movefromId").val());
			formdata.append("moveto",$("#movetoId").val());
		     
			
            
            var actionUrl= "<%=request.getContextPath()%>/plc/addMoveTask.ef";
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
				        	if(data.resultCode.localeCompare("success")!=0){
				        		Message.showNotify(data.message,1000);
				        	}else{
				        		showNotify();
				        	   
				        		
				         } /**end return ok*/ 
			         }/**end success**/
			        }); /**end ajax**/
			        
   }  
   
   
   
   function cancelMoveSubmit(){
       console.log("cancelMoveSubmit");
       
       
       
       var  formdata = new FormData();
       formdata.append("movefrom",$("#movefromId").val());
		formdata.append("moveto",$("#movetoId").val());
	     
		
       
       var actionUrl= "<%=request.getContextPath()%>/plc/deleteMoveTask.ef";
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
			        	if(data.resultCode.localeCompare("success")!=0){
			        		Message.showNotify(data.message,1000);
			        	}else{
			        		showNotify();
			        	   
			        		
			         } /**end return ok*/ 
		         }/**end success**/
		        }); /**end ajax**/
		        
}  
  
  
   var focusInput="";
   $(function() { 
   $("#movefromId").focus(function(){
	   
	   $("#movefromId").css("background-color","#FFFFCC");
	   $("#movetoId").css("background-color","#FFFFFF");
	   $("#resetStationId").css("background-color","#FFFFFF");
	   $("#bindPosId").css("background-color","#FFFFFF");
	   $("#bindPlatformId").css("background-color","#FFFFFF");
	   focusInput="movefromId";
	 });
   
    $("#movetoId").focus(function(){
	   $("#movetoId").css("background-color","#FFFFCC");
	   $("#movefromId").css("background-color","#FFFFFF");
	   $("#resetStationId").css("background-color","#FFFFFF");
	   $("#bindPosId").css("background-color","#FFFFFF");
	   $("#bindPlatformId").css("background-color","#FFFFFF");
	   focusInput="movetoId";
	 });
    
    $("#resetStationId").focus(function(){
 	   
 	   $("#resetStationId").css("background-color","#FFFFCC");
 	   $("#movetoId").css("background-color","#FFFFFF");
 	   $("#movefromId").css("background-color","#FFFFFF");
 	   $("#bindPosId").css("background-color","#FFFFFF");
 	  $("#bindPlatformId").css("background-color","#FFFFFF");
 	   focusInput="resetStationId";
 	 });
    
    $("#bindPosId").focus(function(){
  	   
  	   $("#bindPosId").css("background-color","#FFFFCC");
  	   $("#movetoId").css("background-color","#FFFFFF");
  	   $("#movefromId").css("background-color","#FFFFFF");
  	   $("#resetStationId").css("background-color","#FFFFFF");
  	    $("#bindPlatformId").css("background-color","#FFFFFF");
  	   focusInput="bindPosId";
  	 });
    $("#bindPlatformId").focus(function(){
   	   
   	   $("#bindPlatformId").css("background-color","#FFFFCC");
   	   $("#movetoId").css("background-color","#FFFFFF");
   	   $("#movefromId").css("background-color","#FFFFFF");
   	   $("#resetStationId").css("background-color","#FFFFFF");
   	    $("#bindPosId").css("background-color","#FFFFFF");
   	   focusInput="";
   	 });
   
    
   });



</script>

						


<div class="accordion " id="accordion-parent">
	<div class="accordion-group">

		<div class="accordion-item ">
                  <h4 class="accordion-header " id="headingOne">
     
                   <a  class="accordion-button " data-bs-toggle="collapse" data-bs-target="#status-according" aria-expanded="true" aria-controls="collapseOne">
                       调度信息
                   </a>  
      
                   </h4>

		<div id="status-according" class="accordion-body in collapse show">
					  <div class="accordion-body">
						<div class="row">	
			   <div class="col-sm-3 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">移动托盘从</span> <input
							type="text" id="movefromId" class="form-control note_large"
							placeholder=""  value="${currentStationMac}">
					</div>
				 </div>	
				 
				
			   <div class="col-sm-2 col-compact">
					<div class="input-group">
					    
						<span class="input-group-text ems-input-label ">到</span> <input
							type="text" id="movetoId" class="form-control note_large"
							placeholder=""  >
					</div>
				 </div>
				 <div class="col-sm-2 col-compact">
					     <div class="input-group">
					      <span >&nbsp;&nbsp;</span> 
					       <button class="btn btn-success" id='confirmBtn'>
							     <span class="glyphicon glyphicon-ok"></span><b>确认</b>
						         </button>
						       <span >&nbsp;&nbsp;</span> 
						      <button class="btn btn-warning" id='cancelBtn'>&nbsp;&nbsp;
							     <span class="glyphicon glyphicon-remove"></span><b>取消</b>
						      </button>   
			           </div>
					</div>	
					<div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">复位工位</span> <input
							type="text" id="resetStationId" class="form-control note_large"
							placeholder="" value="${currentStationMac}" >
					</div>
				   </div>	
				   <div class="col-sm-3 col-compact">
					     <div class="input-group">
					      <span >&nbsp;&nbsp;</span> 
					        <button class="btn btn-danger" id='resetStationBtn'>&nbsp;&nbsp;
							     <span class=""></span><b>站位报警复位</b>
						         </button> 
			           </div>
					</div>	
 
            </div><!-- end row -->
            <div>&nbsp;</div>
            <div class="accordion-inner  row">
			   <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">RGV1 当前任务</span> <input
							 type="text" id="rgv1TaskId" class="form-control note_large"
							   value="${plineStatus.agv1Tasknum }" readonly
							 >
					</div>
				 </div>	
				 
				
			   <div class="col-sm-2 col-compact">
					<div class="input-group">
					    
						<span class="input-group-text ems-input-label ">当前位置</span> <input
							type="text" id="rgv1CurrentposId" class="form-control note_large"
							value="${plineStatus.agv1Currentpos }"  readonly>
					</div>
				 </div>
				 <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">目标位置</span> <input
							type="text" id="rgv1TargetId" class="form-control note_large"
							value="${plineStatus.agv1Target }" readonly > 
					</div>
				 </div>
				
					<div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">取托盘工位</span> <input
							type="text" id="rgv1FromId" class="form-control note_large"
							value="${plineStatus.agv1From }" readonly >
					</div>
				   </div>
				   <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">放托盘工位</span> <input
							type="text" id="rgv1ToId" class="form-control note_large"
							value="${plineStatus.agv1To }" readonly >
					</div>
				   </div>		
				   <div class="col-sm-2 col-compact">
					     <div class="input-group">
					      <button class="btn btn-danger" id='clearRgv1Btn'>&nbsp;&nbsp;
							 <span class=""/><b>清空任务</b>
						         </button> 
						     <span >&nbsp;&nbsp;</span>     
					        <button class="btn btn-danger" id='resetRgv1Btn'>&nbsp;&nbsp;
							     <span class=""/><b>RGV1复位</b>
						         </button> 
			           </div>
					</div>	
 
            </div><!-- end row -->
            <div>&nbsp;</div>
            <%-- <div class="accordion-inner  row">
			   <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">RGV2 当前任务</span> <input
							 type="text" id="rgv2TaskId" class="form-control note_large"
							 value="${plineStatus.agv2Tasknum }" readonly>
					</div>
				 </div>	 --%>
				 
				<%-- 
			   <div class="col-sm-2 col-compact">
					<div class="input-group">
					    
						<span class="input-group-text ems-input-label ">当前位置</span> <input
							type="text" id="rgv2CurrentposId" class="form-control note_large"
							value="${plineStatus.agv2Currentpos }" readonly>
					</div>
				 </div>
				 <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">目标位置</span> <input
							type="text" id="rgv2TargetId" class="form-control note_large"
							value="${plineStatus.agv2Target }" readonly >
					</div>
				 </div> --%>
				
					<%-- <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">取托盘工位</span> <input
							type="text" id="rgv2FromId" class="form-control note_large"
							value="${plineStatus.agv2From }" readonly >
					</div>
				   </div>
				   <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">放托盘工位</span> <input
							type="text" id="rgv2ToId" class="form-control note_large"
							value="${plineStatus.agv2To }" readonly >
					</div> --%>
				   <!-- </div>		
				   <div class="col-sm-2 col-compact">
					     <div class="input-group">
					     
					        <button class="btn btn-danger" id='clearRgv2Btn'>&nbsp;&nbsp;
							 <span class=""/><b>清空任务</b>
						         </button> 
					      <span >&nbsp;&nbsp;</span> 
					        <button class="btn btn-danger" id='resetRgv2Btn'>&nbsp;&nbsp;
							     <span class=""/><b>RGV2复位</b>
						         </button> 
			           </div>
					</div>	 -->
 
           <!--  </div>end row -->
            <!-- <div>&nbsp;</div> -->
            <!-- <div class="accordion-inner  row"> -->
			  <!--  <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">RGV1 直到</span> <input
							 type="text" id="rgv1AskPosId" class="form-control note_large">
					</div>
					
				 </div>	
				 
				 <div class="col-sm-1 col-compact">
				    <button class="btn btn-success" id='askRGV1Btn'>
							     <span class="glyphicon glyphicon-ok"></span><b>确认</b>
						         </button>
				 </div>
				 
				 
				  <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">RGV2 直到</span> <input
							 type="text" id="rgv2AskPosId" class="form-control note_large">
							
					</div>
					
				 </div>	
				  <div class="col-sm-1 col-compact">
				    <button class="btn btn-success" id='askRGV2Btn'>
							     <span class="glyphicon glyphicon-ok"></span><b>确认</b>
						         </button>
				 </div> -->
				   <div class="accordion-inner  row">
				  <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">工位</span> <input
							 type="text" id="bindPosId" class="form-control note_large" value="${currentStationMac}">
							
							
					</div>
				</div>
					
				<div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label ">载具</span> <input
							 type="text" id="bindPlatformId" class="form-control note_large">
							
					</div>
					
					
				 </div>	
				  <div class="col-sm-1 col-compact">
				    <button class="btn btn-success" id='bindPlatformBtn'>
							     <span class="glyphicon glyphicon-ok"></span><b>绑定</b>
						         </button>
				 </div>
 
            </div><!-- end row -->

			</div>
			<div>&nbsp;</div>
			

		</div>
	</div>
	</div>
	</div>
	
	
	<table width="98%" class="table" >
	     <tr><th>最新故障代码</th><th>故障描述</th><th>故障原因</th><th>解决方法</th></tr>
	     <c:forEach var="error" items="${errors}" >
	            <tr><td>${error.code}</td><td>${error.desc}</td><td>${error.reason}</td><td>${error.solution}</td></tr>
						          
	      </c:forEach>
	     
	</table>
	
	
	<br/>

		
	
	
	
	