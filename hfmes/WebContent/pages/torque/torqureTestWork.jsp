<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
<head>
<style>
#submit {
	clear: both;
}

#barcodeTarget, #canvasTarget {
	margin-top: 20px;
}

.div_dadcode {
	position: absolute;
	top: 3px;
	right: 50px;
	height: 120px;
	border: 0px solid #000000;
	padding: 10px;
	width: 200px
}

.div_code2 {
	position: absolute;
	top: 82px;
	width: 90px;
	right: 60px;
	border: 0px solid #000000;
	height: 20px;
	margin: 5px;
	font-size: 1pt;
}

.div_code {
	position: absolute;
	top: 3px;
	right: 40px;
	width: 180px;
	height: 90px;
	border: 0px solid #F03;
	color: #FFFFFF;
	font-size: 1px;
	margin: 5px;
}
</style>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/plugins/barcode/jquery-barcode.min.js"></script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/plugins/barcode/jquery.PrintArea.js"></script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/external/json/json2.js"></script>


</head>


<script type="text/javascript"> 
$(function() {  
	$("#resetBtn").click(function(){
		if($("#IPId").val().trim()=='')return;
		disconnectTorqure();
		$("#IPId").val("");
		$("#portId").val("");
	});
    $("#sendBtn").click(function() {
		  if($("#IPId").val().trim()=='')return;
		  sendConnectToDf();
     });/****end change function ***/
    $("#sendMIXBtn").click(function() {
		  if($("#MIXId").val().trim()=='')return;
		  sendMessageToTorqure();
   });

});/****end function**/

function sendConnectToDf(){
	var IPUrl=$("#IPId").val();
	var portValue = $("#portId").val();
	var formdata = new FormData();
	formdata.append("IP",IPUrl);
	formdata.append("port",portValue);
	var actionUrl= "<%=request.getContextPath()%>/torque/connectToPFTest.ef";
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
		        	if(data.resultCode!="success"){
		        		Message.showWarning(data.message,1000);
		        		$("#reseponseId").val(json);
		        	}else{
		        		var fromPFData = data.message; 
	        		 	var parts = fromPFData.split(';');
	        		 	if (parts.length == 3){
	        		 		var formattedData = parts[0];
		        	        var hexData = parts[1];
		        	        var sendData = parts[2];
			        		
			    			$("#reseponseId").val(formattedData);
			    			$("#reseponseASCIIId").val(hexData);
			    			$("#jsonId").val(sendData);
	        		 	}else {
	        		 		var formattedData = parts[0];
	        		 		$("#reseponseASCIIId").val(formattedData);
	        	            console.log("Unexpected response format: ", fromPFData);
	        	            
	        	        }
	        		 	
	        	        
		         }  
	       	
	       }/*end sucess **/  
	   });/**end ajax **/ 
}

function disconnectTorqure(){
	var IPUrl=$("#IPId").val();
	var portValue = $("#portId").val();
	var formdata = new FormData();
	formdata.append("IP",IPUrl);
	formdata.append("port",portValue);
	var actionUrl= "<%=request.getContextPath()%>/torque/disconnectToPFTest.ef";
	jQuery.ajax( {  
		type:"POST",
	       url : actionUrl,  
	       data : formdata ,
	       user : "json",  
	       cache : false,  
	       processData : false,
	       contentType : false,  
	       error : function(e) {  				              
	           alert("操作不成功！"+e);
	       },  
	       success : function(data) {
		        	data=JSON.parse(data);
		        	if(data.resultCode!="success"){
		        		Message.showWarning(data.message,1000);
		        		$("#reseponseId").val(json);
		        	}else{
		        		var fromPFData = data.message; 
	        		 	var parts = fromPFData.split(';');
	        		 	if (parts.length == 3){
	        		 		var formattedData = parts[0];
		        	        var hexData = parts[1];
		        	        var sendData = parts[2];
			        		
			    			$("#reseponseId").val(formattedData);
			    			$("#reseponseASCIIId").val(hexData);
			    			$("#jsonId").val(sendData);
	        		 	}else {
	        		 		var formattedData = parts[0];
	        		 		$("#reseponseASCIIId").val(formattedData);
	        	            console.log("Unexpected response format: ", fromPFData);
	        	            
	        	        }
	        		 	
	        	        
		         }  
	       	
	       }/*end sucess **/  
	   });/**end ajax **/ 
}

function sendMessageToTorqure(){
	
	var MIX=$("#MIXId").val();
	var formdata = new FormData();
	formdata.append("MIX",MIX);
	var version=$("#versionId").val();
	formdata.append("version",version);
	var IPUrl=$("#IPId").val();
	var portValue = $("#portId").val();
	formdata.append("IP",IPUrl);
	formdata.append("port",portValue);
	var actionUrl= "<%=request.getContextPath()%>/torque/sendMessageToPFTest.ef";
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
		        	if(data.resultCode!="success"){
		        		Message.showWarning(data.message,1000);
		        		$("#reseponseId").val(json);
		        	}else{
		        		var fromPFData = data.message; 
	        		 	var parts = fromPFData.split(';');
	        		 	if (parts.length == 3){
	        		 		var formattedData = parts[0];
		        	        var hexData = parts[1];
		        	        var sendData = parts[2];
			        		
			    			$("#reseponseId").val(formattedData);
			    			$("#reseponseASCIIId").val(hexData);
			    			$("#jsonId").val(sendData);
	        		 	}else {
	        		 		var formattedData = parts[0];
	        		 		$("#reseponseASCIIId").val(formattedData);
	        	            console.log("Unexpected response format: ", fromPFData);
	        	            
	        	        }
	        		 	
	        	        
		         }  
	       	
	       }/*end sucess **/  
	   });/**end ajax **/ 
}


function postFormdata(){
	myUrl=$("#urlId").val();
	var formdata = new FormData();
	formdata.append("serialCode","60206345/3009/001");
	var httpRequest = new XMLHttpRequest();//第一步：创建需要的对象
	
	httpRequest.open('POST', myUrl, true); //第二步：打开连接
	httpRequest.setRequestHeader("Access-Control-Allow-Credentials","true");
	httpRequest.setRequestHeader("Access-Control-Allow-Origin","*");
	httpRequest.setRequestHeader("Access-Control-Allow-Method","POST,GET");
	//httpRequest.setRequestHeader("Content-type","application/x-www-form-urlencoded");//设置请求头 注：post方式必须设置请求头（在建立连接后设置请求头）
	httpRequest.send(formdata);//发送请求 将情头体写在send中
	/**
	 * 获取数据后的处理程序
	 */
	httpRequest.onreadystatechange = function () {//请求后的回调接口，可将请求成功后要执行的程序写在其中
	    if (httpRequest.readyState == 4 && httpRequest.status == 200) {//验证请求是否发送成功
	        var json = httpRequest.responseText;//获取到服务端返回的数据
	        $("#reseponseId").val(escape2Html(json));
	        
	    }
	};
}


function postJson(){
  
	
var  formdata = new FormData();
    
    myUrl=$("#urlId").val();
    alert("ready to post json "+myUrl);
	formdata.append("url",myUrl);
	jonstr=$("#jsonId").val();
	formdata.append("jsondata",jonstr);
	
	var sec=$("#secId").val();
	formdata.append("AuthorizationMethod",sec);
	if(sec=='Bearer'){
		var token=$("#tokenId").val();
		formdata.append("Authorization","Bearer "+token);
    }
  
	
var actionUrl= "<%=request.getContextPath()%>/demo/postJsonHttpMan.tv";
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
	        		$("#reseponseId").val(json);
	        	}else{
	        		var json = data.message; //获取到json字符串，还需解析
	    			$("#reseponseId").val(escape2Html(json));
	         }  
       	
       }/*end sucess **/  
   });/**end ajax **/  
  return false;

}

function request_get(){
	var  formdata = new FormData();
    
    myUrl=$("#urlId").val();
	formdata.append("url",myUrl);
  
	alert(myUrl);
var actionUrl= "<%=request.getContextPath()%>/demo/getHttpMan.tv";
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
	        		var json = data.message; //获取到json字符串，还需解析
	    			$("#reseponseId").val(escape2Html(json));
	         }  
       	
       }/*end sucess **/  
   });/**end ajax **/  
}

function getResponse(){
	 var  formdata = new FormData(); 
	  //formdata.append("serialCode",$("#productSerialCodeId").val().toUpperCase().trim());
	  
	  formdata.append("serialCode","60206345/3009/001");
	  
	  var actionUrl= "<%=request.getContextPath()%>/cabinet/getCabinetInfo.ef";
     jQuery.ajax( {  
		  type:"POST",
	      url : actionUrl,  
	      data : formdata , /*formdata,*/  
	      user : "json",  
	      cache : false,  
	      processData : false,
	      contentType : false,  
        error : function() {  				              
        alert("查找计划单操作不成功！");
    },  
    success : function(data) {
    	data=JSON.parse(data);
    	if(data.resultCode.localeCompare("success")!=0){
    		Message.showNotify("该产品数据查询不成功",1000);
	    	  return;
    	}else{
    		
    		
		    		$("#wbsId").val(data.retObject.wbs);
		    		$("#cabinetSerialId").val(data.retObject.cabinetSerial);
		    		$("#sizeModelId").val(data.retObject.capacity+"/"+data.retObject.sizeModel);
		    		$("#capacityId").val(data.retObject.capacity);
		    		$("#productPlanCabinetId").val(data.retObject.id);
		    		$('#planCodeId').val(data.retObject.planCode);
  				$('#secondCircuitId').val(data.retObject.secondCircuit);
  				$("#switchNoId").val(data.retObject.switchNo);
  				var s=data.retObject.seqFlow.substr(1);
  				s="元件预装"+s;
  				//$("#seqFlowDiv").text(s);
  				$("#remark1Id").val(data.retObject.remark1);
  				$("#customerDiv").text(data.retObject.customerNameCn);
  				
		    		
         }  
    	
    }  
    });  /***end ajax**/ 
}/***end get cabinet info **/


              
             
              /**end  fight for task **/
              function showNotify(){
            		 Message.showNotify("已经确认完成",1000);
            	} 
              function escape2Html(str) { 
            	  var arrEntities={'lt':'<','gt':'>','nbsp':' ','amp':'&','quot':'"'}; 
            	   str.replace(/&(lt|gt|nbsp|amp|quot);/ig,function(all,t){return arrEntities[t];}); 
            	    str=str.replace(/\\"/g, '"');
            	    str=str.replace(/\\'/g, "'");
            	    return str;
            	 }
  
</script>

<div class="accordion container-fluid nopadding" id="accordion-parent">
	<div class="accordion-group">

		<div class="accordion-item container-fluid nopadding">
			<a class="accordion-button nopadding" data-bs-toggle="collapse"
				data-bs-target="#status-according">扭矩枪调试：</a> <label
				id="seqFlowDiv"></label> <label id="customerDiv"></label>



			<div id="status-according" class="accordion-body in collapse show">
				<div class="row accordion-body">

					 <div class="col-sm-2 col-compact">
				         <div class="input-group">
				         	 <span class="input-group-text ems-input-label">IP</span>
				               <input type="text"  id="IPId"  class="form-control" placeholder="" name="productPlanSwitchgearWbs" > 
				           </div>
				     </div>
				     <div class="col-sm-2 col-compact">
				         <div class="input-group">
				         	 <span class="input-group-text ems-input-label">PORT</span>
				               <input type="text"  id="portId"  class="form-control" placeholder="" name="productPlanSwitchgearWbs" > 
				           </div>
				     </div>
					
					
					<div class='col-sm-2'>
						<button type='button' class="btn btn-primary" id='sendBtn'>
							<span class=''></span><b>连接</b>
						</button>&nbsp;&nbsp;
						<button type='button' class="btn btn-danger" id='resetBtn'>
							<span class=''></span><b>断开</b>
						</button>
					</div>

				</div>
				
				<div class="row accordion-body">

					 <div class="col-sm-2 col-compact">
				         <div class="input-group">
				         	 <span class="input-group-text ems-input-label">MIX</span>
				               <input type="text"  id="MIXId"  class="form-control" placeholder="" > 
				         </div>
				     </div>
					
					<div class="col-sm-2 col-compact">
				         <div class="input-group">
				         	 <span class="input-group-text ems-input-label">版本</span>
				               <input type="text"  id="versionId"  class="form-control" placeholder="" > 
				         </div>
				     </div>
					
					<div class='col-sm-2'>
						<button type='button' class="btn btn-primary" id='sendMIXBtn'>
							<span class=''></span><b>发送</b>
						</button>
					</div>
					
					<div class="col-sm-4 col-compact">
				         <div class="input-group">
				         	 <span class="input-group-text ems-input-label">FullMessage</span>
				               <input type="text"  id="messageId"  class="form-control" placeholder="" > 
				         </div>
				     </div>
					
					<div class='col-sm-2'>
						<button type='button' class="btn btn-primary" id='sendFullMessageBtn'>
							<span class=''></span><b>发送</b>
						</button>
					</div>

				</div>

				<div class="row accordion-body">

					<div class="col-sm-12 col-compact">
						<div class="input-group">
							<span class="input-group-text ems-input-label">To PF</span>
							<textarea id="jsonId" class="form-control" placeholder=""
								rows="2" cols="20" style="font-size: 25px;">
						</textarea>
						</div>
						
					</div>

				</div>
				<div class="row accordion-body">

					<div class="col-sm-6 col-compact">
						<div class="input-group">
							<span class="input-group-text ems-input-label">From PF</span>
							<textarea id="reseponseId" class="form-control" placeholder=""
								rows="6" cols="40" style="font-size: 25px;">
						</textarea>
						</div>
					</div>
					
					<div class="col-sm-6 col-compact">
						<div class="input-group">
							<span class="input-group-text ems-input-label">ASCII</span>
							<textarea id="reseponseASCIIId" class="form-control" placeholder=""
								rows="6" cols="40" style="font-size: 25px;">
						</textarea>
						</div>
					</div>

				</div>
			</div>
		</div>

	</div>
</div>

<p class='ems-inner-line'>&nbsp;</p>
<p class='ems-small-dot-blue'></p>

