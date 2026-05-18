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
		$("#urlId").val("");
		$("#reseponseId").val("");
		$("#reseponseId").val("");
		
	});
    $("#sendBtn").click(function() {
			  if($("#urlId").val().trim()=='')return;
			  dowithAction();
			  //postJson();
			 // postFormdata();
			 // getResponse();
	 
       });/****end change function ***/
});/****end function**/
function dowithAction(){
	actionMethod=$("#actionId").val();
	dataFormat=$("#dataFormatId").val();
	  
	if(actionMethod=='get'){
		request_get();
		return false;
	}
	if(actionMethod=='post'){
		if(dataFormat='json'){
			postJson();
			return false;
		}
        if(dataFormat='form'){
        	postFormdata();
        	return false;
		}
	}
	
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
				data-bs-target="#status-according">Postman仿真：</a> <label
				id="seqFlowDiv"></label> <label id="customerDiv"></label>



			<div id="status-according" class="accordion-body in collapse show">
				<div class="row accordion-body">

					<div class='col-sm-1'>
						<select id='actionId' class="form-control "><option
								value='post'>post</option>
							<option value='get'>get</option>
						</select>
					</div>
					 <div class="col-sm-9 col-compact">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">URL</span>
									               <input type="text"  id="urlId"  class="form-control" placeholder="" name="productPlanSwitchgearWbs" > 
									           </div>
				     </div>
					
					
					<div class='col-sm-2'>
						<button type='btn' class="btn btn-primary" id='sendBtn'>
							<span class='glyphicon glyphicon-ok'></span><b>Send</b>
						</button>&nbsp;&nbsp;
						<button type='btn' class="btn btn-primary" id='resetBtn'>
							<span class='glyphicon glyphicon-ok'></span><b>Reset</b>
						</button>
					</div>

				</div>
             <p/>
               <div class="row accordion-body">

					<div class='col-sm-2'>
					   
						<select id='secId' class="form-control ">
						<option
								value='Base'>Basic Auth</option>
						<option
								value='Base'>Basic Auth</option>
							<option value='Bearer'>Bearer</option>
						</select>
					</div>
					<div class="col-sm-6 col-compact">
						<div class="input-group">

							<span class="input-group-text ems-input-label">user</span> <input
								type="text" id="userId" class="form-control" placeholder="">
							<span class="input-group-text ems-input-label">pwd</span> <input
								type="text" id="pwdId" class="form-control" placeholder="">	
						</div>
					</div>
					

				</div>
				 <div class="row accordion-body">

					<div class="col-sm-12 col-compact">
						<div class="input-group">
							<span class="input-group-text ems-input-label">bearer <br>token </span>
							<textarea id="tokenId" class="form-control" placeholder=""
								rows="2" cols="300">
						</textarea>
						</div>
					</div>

				</div>



				<div class="row accordion-body">

					<div class="col-sm-12 col-compact">
						<div class="input-group">
							<span class="input-group-text ems-input-label">Send Data</span>
							<select id='dataformatId' class="form-control ">
						       <option value='json'>JSON Data</option>
							   <option value='form'>form data</option>
						     </select>
							<textarea id="jsonId" class="form-control" placeholder=""
								rows="10" cols="300">
						</textarea>
						</div>
					</div>

				</div>
				<div class="row accordion-body">

					<div class="col-sm-12 col-compact">
						<div class="input-group">
							<span class="input-group-text ems-input-label">Response </span>
							<textarea id="reseponseId" class="form-control" placeholder=""
								rows="15" cols="300">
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

