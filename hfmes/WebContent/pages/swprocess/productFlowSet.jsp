<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>    

<head>
<%@include file="/common/bootstrapinit.jsp"%> 


 <%@include file="/common/common_import.jsp"%> 
 <link rel="stylesheet" type="text/css"   href="<%=request.getContextPath()%>/plugins/icheck/skins/all.css"> 
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/plugins/icheck/skins/minimal/orange.css" rel="stylesheet">
<script type="text/javascript" src="<%=request.getContextPath()%>/plugins/icheck/icheck.js" ></script> 
 

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<style>
.qcItem{
   font-size:16px !important;
}
</style>
</head>
<body>
  

<%@include file="/common/shortWindow.jsp"%> 	
		
<div class="accordion" id="accordion-parent">
	<div class="accordion-group">

		<div class="accordion-heading row">
			<a class="accordion-toggle" data-toggle="collapse"
				data-parent="#accordion-parent" href="#status-according"> &nbsp;&nbsp;&nbsp;&nbsp;重新上线设置加工过程</a>
				
		</div>
		<p class='ems-small-dot-blue'></p>

		<div id="status-according" class="accordion-body in collapse">
			<div class="accordion-inner  row">
			   <div class="col-sm-3">
					<div class="input-group">
						<span class="input-group-text ems-input-label">开关柜SN</span> <input
							type="text" id="productSerialCodeId" class="form-control"
							readOnly="true" value="${sn }">
							
					</div>
				</div>
				<div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">WBS</span> <input
							type="text" id="wbsId" class="form-control" value="${product.wbs }"  readOnly="true">
					</div>
				</div>

				<div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">产品系列</span> <input
							type="text" id="cabinetSerialId" class="form-control"  
							value="${ product.serialTypeName}"  readOnly="true">
							
							
							
							
					</div>
				</div>
				<div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">额定电压/电流</span> <input
							type="text" id="sizeModelId" class="form-control"  
							value="${ product.ratedVoltage}kV/ ${product.ratedCurrent}A" readOnly="true">
							 <input
							type="hidden" id="capacityId" >
					</div>
				</div>
				
 
            </div>



			</div>
			
			

		</div>
	</div>
<p class='ems-inner-line'>&nbsp;</p>	
	

<div class="page-content table-responsive">
    <div class="col-sm-12">
       重新上线后的加工工序设置
       <input type='hidden' id='maxIndex' value='${traceList.size()}'>
       <input type='hidden' id='productIdToSet' value='${productId}'>
       
    </div>
    <table class="table table-striped" >
       <thead>
       
       <tr>
       <th></th>
       <th>代码</th>
       <th>工序</th>
       <th></th>
       <th></th>
       
       </tr>
       </thead>
       <c:forEach var="item" items="${traceList}" varStatus="p">
        <tr id="tr${p.count}">
           
           <td><label id="seqIndex${p.count}" flowIndex="${p.count}">${p.count}</label></td>
           <td><label id="seqCode${p.count}" flowIndex="${p.count}">${item.seqCode}</label></td>
           <td>${item.nameCn }</td>
           <td><label  id="add${p.count}" flowIndex="${p.count}" flowIndex="${p.count}" class="green glyphicon glyphicon-plus" onClick="addRow(this)">往后增加</label></td>
           <td><label id="delete${p.count}" flowIndex="${p.count}" flowIndex="${p.count}" class="red glyphicon glyphicon-trash" onClick="removeRow(this)">删除</label></td>
           
        </tr>
       </c:forEach>
    </table>
    
    <div class="clearfix form-actions" style='text-align:center'>
              <button type="button"   class=" btn btn-sm btn-primary" id="saveBtn">
							<spring:message code="button.save"/>
							<i class="icon-ok bigger-110"></i>
				</button>		

			     &nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;
			     <button type="reset" class="btn btn-sm">
							<spring:message code='button.reset'/>															
							<i class="icon-undo"></i>
				</button>
    </div>
    
</div>
  
 <script>
 $(function() { 
	  
	 $("[id^='deleteNNNN']").click(function(e) {
		 removeRow(e);
     });
 });
 
 function removeRow(e){
	 //pid=e.target.id;
	 pid=e.id;
     flowIndex=$("#"+pid).attr("flowIndex");
     currentRow=$("#"+pid).parent().parent();
     currentRow.remove();
     decreaseFLow(parseInt(flowIndex));
	 
 }
 
 $(function() { 
	  
	 $("[id^='addNNNN']").click(function(e) {
		 addRow(e);
     });
 });
 function addRow(e){
	 //pid=e.target.id;
     pid=e.id;
     flowIndex=$("#"+pid).attr("flowIndex");
     //alert(flowIndex);
     
     currentRow=$("#"+pid).parent().parent();
     
     increaseFLow(parseInt(flowIndex));
     toAddIndex=parseInt(flowIndex)+1;
     var selectSeq="<select id='seqcodeSelectId"+toAddIndex+"'+ flowIndex='"+toAddIndex+"' onChange='changeSeqCode(this)' >";
     selectSeq=selectSeq+"<option value=''>--选择工序--</option>";
     selectSeq=selectSeq+"<option value='TAOG'>上线余下柜体装配</option>";
     selectSeq=selectSeq+"<option value='GELI'>接地开关装配位置</option>";
     selectSeq=selectSeq+"<option value='HUGAN'>互感器安装</option>";
     selectSeq=selectSeq+"<option value='INSTR'>仪表箱安装</option>";
     selectSeq=selectSeq+"<option value='DOOR'>柜门装配</option>";
     selectSeq=selectSeq+"<option value='SECOND1'>接线1</option>";
     selectSeq=selectSeq+"<option value='SECOND2'>接线2</option>";
     selectSeq=selectSeq+"<option value='TONGPAI'>铜排安装</option>";
     selectSeq=selectSeq+"<option value='HANDCAR'>手车进柜</option>";
     selectSeq=selectSeq+"<option value='FUNCTEST1'>功能试验1</option>";
     selectSeq=selectSeq+"<option value='FUNCTEST2'>功能试验2</option>";
     selectSeq=selectSeq+"<option value='VOLTTEST'>耐压试验</option>";
     selectSeq=selectSeq+"<option value='ANOFFLIE'>下线</option>";
     selectSeq=selectSeq+"</select>";
     addRowHtml="<label  id='add"+toAddIndex+"' flowIndex='"+toAddIndex+"' class='green glyphicon glyphicon-plus'  onClick='addRow(this)'>往后增加</label>";
     delRowHtml="<label  id='delete"+toAddIndex+"' flowIndex='"+toAddIndex+"' class='red glyphicon glyphicon-trash' onClick='removeRow(this)'>删除</label>";
     
     var trHtml="<tr>";
     trHtml=trHtml+"<td ><label id='seqIndex"+toAddIndex+"' flowIndex='"+toAddIndex+"' >"+toAddIndex+"</label></td>";
     trHtml=trHtml+"<td ><label id='seqCode"+toAddIndex+"' flowIndex='"+toAddIndex+"'></label></td>";
     trHtml=trHtml+"<td>"+selectSeq+"</td>";
     trHtml=trHtml+"<td >"+addRowHtml + "</td><td>"+delRowHtml+"</td></tr>";
     currentRow.after(trHtml); 
	 
 }
 
 
 function changeSeqCode(e){
	 i=e.getAttribute("flowIndex");
	 $("#seqCode"+i).text(e.value);
 }
 /**change current flowIndex+1 **/
 function increaseFLow(flowIndex){
	 
	 max=$("#maxIndex").val();
	 max=parseInt(max);
	 min=parseInt(flowIndex)+1;
	 for(i=max;i>=min;i--){
		 p=$("#seqIndex"+i); 
		 currentIndex=i+1;
		 p.attr("id","seqIndex"+currentIndex);
		 p.attr("flowIndex",currentIndex);
		 p.text(currentIndex);
		 p=$("#seqCode"+i); 
		 p.attr("id","seqCode"+currentIndex);
		 p.attr("flowIndex",currentIndex);
		 p=$("#seqcodeSelectId"+i); 
		 p.attr("id","seqcodeSelectId"+currentIndex);
		 p.attr("flowIndex",currentIndex);
		 
		 p=$("#add"+i); 
		 p.attr("id","add"+currentIndex);
		 p.attr("flowIndex",currentIndex);
		 
		 p=$("#delete"+i); 
		 p.attr("id","delete"+currentIndex);
		 p.attr("flowIndex",currentIndex);
	 }
	 $("#maxIndex").val(max+1);
 }
 
function decreaseFLow(flowIndex){
	 
	 max=$("#maxIndex").val();
	 max=parseInt(max);
	 min=parseInt(flowIndex)+1;
	 for(i=min;i<=max;i++){
		 p=$("#seqIndex"+i); 
		 currentIndex=i-1;
		 p.attr("id","seqIndex"+currentIndex);
		 p.attr("flowIndex",currentIndex);
		 p.text(currentIndex);
		 p=$("#seqCode"+i); 
		 p.attr("id","seqCode"+currentIndex);
		 p.attr("flowIndex",currentIndex);
		 p=$("#seqcodeSelectId"+i); 
		 p.attr("id","seqcodeSelectId"+currentIndex);
		 p.attr("flowIndex",currentIndex);
		 
		 p=$("#add"+i); 
		 p.attr("id","add"+currentIndex);
		 p.attr("flowIndex",currentIndex);
		 
		 p=$("#delete"+i); 
		 p.attr("id","delete"+currentIndex);
		 p.attr("flowIndex",currentIndex);
	 }
	 $("#maxIndex").val(max-1);
 }
 </script>
<script>
$(function() { 
	  
	 $("#saveBtn").click(function() {
		 saveProductFlow();
    });
});
function saveProductFlow(){
	max=$("#maxIndex").val();
	max=parseInt(max);
	var  formdata = new FormData();
	formdata.append('productId',$("#productIdToSet").val());
	for(i=1;i<=max;i++){
		seqIndex=$("#seqIndex"+i).text();
		seqCode=$("#seqCode"+i).text();
		console.log(seqIndex+","+seqCode);
		formdata.append('seqIndex',seqIndex);
		formdata.append('seqCode',seqCode);
	}
	
	
	/**ajax***/
	var actionUrl= "<%=request.getContextPath()%>/swprocess/ajaxSaveAppendSwitchgearFlow.ef";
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
	/**end ajax**/
}

function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
}
</script>
			
</body>
</html>
