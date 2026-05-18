<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    
<head>
     <%@include file="/common/bootstrapinit.jsp"%> 
     <%@include file="/common/common_import.jsp"%> 
      <%@taglib prefix="spring" uri="http://www.springframework.org/tags" %> 
      <link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
    <link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
     <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script> 
 
   <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
   <%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
   <style>
.qcItem{
   font-size:16px !important;
}
</style>
</head>
<body>

<%@include file="/common/shortWindow.jsp"%> 	
<div class="widget-header">
    <input type='hidden' id='qaCategoryIdTxt' value="${category.id}">
   <h4>产品SN:${category.code}   ：${category.seqCode}  ${category.nameCn} 
</div> 

<div>&nbsp;</div>
<div class="container-fluid nopadding" id="main-container">
     <form>
     <div class="accordion-inner  row">
			     
				 <div class="col-sm-3 col-compact">
				     
					<div class="input-group">
					    &nbsp;
						<span class="input-group-text ems-input-label ">&nbsp;检验人员工号</span> <input
							type="text" id="checkerStaffnoId" class="form-control note_large" value="${category.checkerStaffno}">
					     
					</div>
				 </div>	
				 <div class="col-sm-2 col-compact">
					<div class="input-group">
					     
					     <button class="btn btn-primary glyphicon " id='qaSaveBtn' >
												<i class="icon-ok "></i>
												 检验完成
											</button> 
					</div>
				 </div>
				 
				 <div class="col-sm-3 col-compact">
					<div class="input-group">
					    
						<span class="input-group-text ems-input-label ">审核人员工号</span> <input
							type="text" id="approverStaffnoId" class="form-control note_large" value="${category.approverStaffno}">
					</div>
				 </div>	
				 <div class="col-sm-2 col-compact">
					<div class="input-group">
					     <button id="approvedBtn" class="btn btn-primary glyphicon glyphicon-check"> 审核完成</button>
					</div>
				 </div>
	 </div>
	 <div>&nbsp;</div>
	 <div class="accordion-inner  row">
			     
				 <div class="col-sm-3 col-compact">
				    
					<div class="input-group">
					     &nbsp;
						<span class="input-group-text ems-input-label ">&nbsp;自检日期</span> <input
							type="text" id="checkTimeId" class="form-control note_large" value="${category.checkTime}" readonly=true>
					     
					</div>
				 </div>	
				 <div class="col-sm-2 col-compact">
					<div class="input-group">
					     &nbsp;
						<span class="input-group-text ems-input-label ">&nbsp;自检员</span> <input
							type="text" id="checkerId" class="form-control note_large" value="${category.checker}" readonly=true>
					     
					</div>
				 </div>
				 
				 <div class="col-sm-3 col-compact">
					 <div class="input-group">
					    
						<span class="input-group-text ems-input-label ">&nbsp;批准日期</span> <input
							type="text" id="approveTimeId" class="form-control note_large" value="${category.approveTime}" readonly=true>
					     
					</div>
				 </div>	
				 <div class="col-sm-2 col-compact">
					   <div class="input-group">
						<span class="input-group-text ems-input-label ">&nbsp;批准人</span> <input
							type="text" id="approverId" class="form-control note_large" value="${category.approver}" readonly=true>
					     </div>
				 </div>
	 </div>
	 </form>
	<div class="widget-main padding-4">
		<div class="tab-content padding-8 overflow-visible">
			<div id="task-tab" class="tab-pane active">
   
<table class="table table-striped table-condensed">
  <thead>
		  <tr><th></th><th>检查内容</th><th>通过</th></tr>
  </thead>
  <c:forEach var="item" items="${items}">
      <tr><td>${item.seqCode} </td><td class="qcItem">${item.nameCn} <br/>${item.nameEn}</td>
      <td>
         <c:if test="${item.inputType==0}" >
              <input type="checkbox" id="item_${item.id}" value="${item.qcpassed}" idc='YES'>
         </c:if>
         <c:if test="${item.inputType==1}" >
              <input type="text" id="item_${item.id}" value="${item.textvalue}" class='form-control'>
         </c:if>
      </td>
     
     </tr>
  </c:forEach>
  
  
</table>
</div>
</div>
</div>
</div>
<script>
$(document).ready(function(){
	checkerStaffnoId.focus();
	 initQcItems();
	  /* $(':checkbox').icheck({
	     checkboxClass: 'icheckbox_square-red',
	     increaseArea: '20%' // optional
	   }); */
	   
	  $("input[idc='YES']").icheck({
		     checkboxClass: 'icheckbox_square-green',
		     increaseArea: '20%' // optional
		   });
	  
});
$(':checkbox').on('ifChecked', function(event){
	  //alert(event.type + ' callback' + event.target.id);
	  targetId= event.target.id;
	  $("#"+targetId).val("1");
	});
$(':checkbox').on('ifUnchecked', function(event){
	  //alert(event.type + ' callback');
	 targetId= event.target.id;
	  $("#"+targetId).val("2");
	  
	});	

function initQcItems(){
	 $(":checkbox").each(function(){
	    v= $(this).val();
	    
	    if(v==1){
	       	$(this).attr("checked",true);
	    }else{
	    	   $(this).attr("checked",false);
	    }
    
   }); 
	 
}	



jQuery(function($){
         $( "#qaSaveBtn" ).on('click', function(e){
        	           /*if(!checkQcPassed()){
        	        	       confirmQcFailed();
        	           }else{
        	        	       submitQc();
        	           }*/
        	           submitQc();
        	           return false;
                    
          });//end click
});//end ready

function submitQc(){
	
	var  formdata = new FormData();
	formdata.append('qaCategoryid',$('#qaCategoryIdTxt').val());
	formdata.append('checkerStaffno',$('#checkerStaffnoId').val());
	$('[id^="item_"]') .each(function(e){
		
		
		formdata.append('ids',$(this).attr("id"));
		formdata.append('idvs',$(this).val());
	});
	
   

    var actionUrl= "<%=request.getContextPath()%>/qa/ajaxSaveQaRecordItems.ef";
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
        		
        	    $("#checkerId").val(data.retObject.checker);
        	    $("#checkTimeId").val(data.retObject.checkTime);
        	    
        	    showNotify();
        	   
          }  
        	
        }/**end sucess**/  
    }); /**end ajax**/
}



jQuery(function($){
    $( "#approvedBtn" ).on('click', function(e){
   	           
   	           approveQc();
   	           return false;
               
     });//end click
});//end ready

function approveQc(){

var  formdata = new FormData();
formdata.append('qaCategoryid',$('#qaCategoryIdTxt').val());
formdata.append('approverStaffno',$('#approverStaffnoId').val());
$('[id^="item_"]') .each(function(e){
	
	
	formdata.append('ids',$(this).attr("id"));
	formdata.append('idvs',$(this).val());
});



var actionUrl= "<%=request.getContextPath()%>/qa/ajaxApproveQaRecordItems.ef";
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
   		
	    $("#approverId").val(data.retObject.approver);
	    $("#approveTimeId").val(data.retObject.approveTime);
   	    showNotify();
   	   
     }  
   	
   }/**end sucess**/  
}); /**end ajax**/
}
function showNotify(){
	 Message.showNotify("保存成功",1000);
}

</script>
</script>

</body>
</html>