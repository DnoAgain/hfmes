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

<script>

var onlinetime;
var kaiguantime;
var jigoutime;
var tongpaitime;
var jixietime;
var huilutime;
var mohetime;
var dianhantime;
var buhantime;
var manhantime;
var jufangtime;
var jianloutime;
var xiaxiantime;

var wbsseqtiemlist;
var workseqtiemlist;

$(function() { 
	initwbs();
	initsn();
	//Table();
	//plantime();
	
}); 

console.log("tses");

function timezhuan(time){
	
	var timetamp = time*60*1000;
	
	return timetamp;
	
}


function plantime(workseqtiemlist){
	
	console.log("tableplantime");
	
	var seqarr = ['S101','S102','S103','S104','S105','S106','S107','S108','S109','S110','S202','S203','S206'];
	var seqarrtime = [onlinetime,kaiguantime,jigoutime,tongpaitime,jixietime,huilutime,mohetime,dianhantime,buhantime,manhantime,jufangtime,jianloutime,xiaxiantime];
	
	var seq = 0;
	var index;
	
	console.log("length"+workseqtiemlist.length);
	
	for (var a = 0; a < workseqtiemlist.length; a++) {
		var worktime = workseqtiemlist[a].enterTime+"--"+ workseqtiemlist[a].exitTime;
		console.log("worktime"+worktime);
		$("#S"+workseqtiemlist[a].seqMacAddr).html(worktime);
		$("#S" +workseqtiemlist[a].seqMacAddr).css("color", "LimeGreen");
	}
	
	
	for(var i=0;i<seqarr.length;i++){
		
		var timevalue = $("#"+seqarr[i]).text();
		
		console.log("timevalue:"+timevalue);
		
		if(timevalue==""||timevalue==null){
			seq = seqarr[i];
			index = i;
			break;
		}
		
		
		
	}
	
	console.log("seq:"+seq);
	
	for(var i=index;i<seqarr.length;i++){
		
		var timevalue = $("#"+seqarr[i-1]).text();
		
		var time  = timevalue.split("--");
		
		if(time.length==2){
			
			var exittimetamp = new Date(time[1]).getTime();
			
			
			console.log("exittime:"+time[1]);
			
			console.log("soptime:"+seqarrtime[i]);
			
			var endtime  = exittimetamp+timezhuan(seqarrtime[i]);
			
			var newDate = new Date(endtime);
			
			var formattedDate = newDate.getFullYear() + '-' +
            ('0' + (newDate.getMonth() + 1)).slice(-2) + '-' +
            ('0' + newDate.getDate()).slice(-2) + ' ' +
            ('0' + newDate.getHours()).slice(-2) + ':' +
            ('0' + newDate.getMinutes()).slice(-2) + ':' +
            ('0' + newDate.getSeconds()).slice(-2);
			console.log("endtime:"+formattedDate);
			
			var time = time[1]+"--"+formattedDate;
			
			$("#"+seqarr[i]).html(time);
			$("#"+seqarr[i]).css("color", "darkgray");
			
		}

		
	}
	
	
	/* var i ;
	
	for(i=0;i<seqarr.length;i++){
		if(seqarr[i]!=seq){
			for (var a = 0; a < workseqtiemlist.length; a++) {
				
				if(workseqtiemlist[a].seqCode==seqarr[i]){
					var worktime = workseqtiemlist[a].enterTime+"--"+ workseqtiemlist[a].exitTime;
					console.log("worktime"+worktime);
					$("#"+seqarr[i]).html(worktime);
					$("#" + seqarr[i]).css("color", "green");
				}
			}
			continue;
		}
	 return i;
	}
	
	for(var b=i;b<seqarr.length;b++){
		
		var exititmetamp = new Date(workseqtiemlist[b-1].exitTime).getTime();
		
		var endtime  = exititmetamp+timezhuan(seqarrtime[b]);
		
		var newDate = new Date(endtime);
		
		var plantime = workseqtiemlist[b-1].exitTime +"--"+ newDate;
		
		$("#"+seqarr[b]).html(plantime);
		$("#" + seqarr[b]).css("color", "black");
		
		
	}
	 */
	
	
}






function Table(wbsseqtiemlist){
		
		for (var i = 0; i < wbsseqtiemlist.length; i++) {
		    // 从每个列表项中取出mcode和qty
		    if(wbsseqtiemlist[i].productSeqcode=="S101"){
		    	onlinetime = wbsseqtiemlist[i].timePeriod;
		    	
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S102"){
		    	kaiguantime = wbsseqtiemlist[i].timePeriod;
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S103"){
		    	jigoutime = wbsseqtiemlist[i].timePeriod;
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S104"){
		    	tongpaitime = wbsseqtiemlist[i].timePeriod;
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S105"){
		    	mohetime = wbsseqtiemlist[i].timePeriod;
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S106"){
		    	jixietime = wbsseqtiemlist[i].timePeriod;
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S107"){
		    	huilutime = wbsseqtiemlist[i].timePeriod;
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S108"){
		    	dianhantime = wbsseqtiemlist[i].timePeriod;
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S109"){
		    	manhantime = wbsseqtiemlist[i].timePeriod;
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S110"){
		    	buhantime = wbsseqtiemlist[i].timePeriod;
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S202"){
		    	jianloutime = wbsseqtiemlist[i].timePeriod;
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S203"){
		    	jufangtime = wbsseqtiemlist[i].timePeriod;
		    	
		    }
		    if(wbsseqtiemlist[i].productSeqcode=="S206"){
		    	xiaxiantime = wbsseqtiemlist[i].timePeriod;
		    	
		    }
		  
		 	
		
		  }
		

		
		
	}	 

function initwbs(){
	 
	//console.log("seq:"+item.productSeqcode);
	
	
	 var  formdata = new FormData(); 
	 formdata.append("wbs",$("#wbsId").val().trim());
	  
	  var actionUrl= "<%=request.getContextPath()%>/swprocess/returnwbs.ef";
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
   		
   	 	wbsseqtiemlist = data.simpleObject;
   	 	console.log("wbsseqtiemlist:"+wbsseqtiemlist);	
   	    Table(wbsseqtiemlist);
        }  
   	
   }  
   });  
	
}

function initsn(){
	 
	
	 var  formdata = new FormData(); 
	 
	 formdata.append("sn",$("#productSerialCodeId").val().trim());
	 
	  
	  var actionUrl= "<%=request.getContextPath()%>/swprocess/returnprocesssn.ef";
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
   		workseqtiemlist = data.simpleObject;
   	 	console.log("worktimelist:"+workseqtiemlist);
   	   plantime(workseqtiemlist);
		    		
        }  
   	
   }  
   });  
	
}




</script>

 
<%@include file="/common/shortWindow.jsp"%> 

		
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
						<span class="input-group-text ems-input-label">产品SN</span> <input
							type="text" id="productSerialCodeId" class="form-control"
							readOnly="true" value="${sn}">
							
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
							value="${ product.category}-${ product.ratedVoltage}"  readOnly="true">
							
							
							
							
					</div>
				</div>
				<div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">组合类型</span> <input
							type="text" id="combineTypeId" class="form-control"  
							value="${ product.combineType}" readOnly="true">
							 
					</div>
				</div>
				<div class="col-sm-2">
					<div class="input-group">
						<span class="input-group-text ems-input-label">气箱数</span> <input
							type="text" id="sizeModelId" class="form-control"  
							value="${ product.gasboxNum}" readOnly>
							 <input
							type="hidden" id="capacityId" >
					</div>
				</div>
				
 
            </div>

</div>
</div>
</form>


			</div>
			
			

		</div>
	</div>
<p class='ems-inner-line'>&nbsp;</p>	
	

<div class="page-content table-responsive">
    <div class="col-sm-12">
       加工推移图预测时间
    </div>
    <table class="table table-striped" id="shiftTable">
       <thead>
       
       <tr>
       <th>气箱上线</th>
       <th>开关安装安装时间</th>
       <th>机构安装</th>
       <th>铜排安装</th>
       <th>磨合测试</th>
       <th>电焊</th>
       <th>满焊</th>
       <th>补焊</th>
       <th>机械特性</th>
       <th>回路电阻</th>
       <th>检漏时间</th>
       <th>局放</th>
       <th>下线</th>
       
       </tr>
       
       </thead>
		<tr>
        <td id="S101"></td>
        <td id="S102"></td>
        <td id="S103"></td>
        <td id="S104"></td>
        <td id="S105"></td>
        <td id="S106"></td>
        <td id="S107"></td>
        <td id="S108"></td>
        <td id="S109"></td>
        <td id="S110"></td>
        <td id="S202"></td>
        <td id="S203"></td>
        <td id="S206"></td>
    
        </tr>
    </table>
</div>
  


			
</body>
</html>
