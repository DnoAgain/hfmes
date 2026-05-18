<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<table width="100%">
    <tr><td width="98%">
          <div id="stationDiv">
              <!-- <table id="stationTable" class="table table-striped"> -->
             <table id="stationTable" class="table ">
                
                <tr><th>本周生产计划单</th>
                    <th>产品编号</th>
                    <th>类别</th>
                    <td>组合单元</td>
                    <th>开工时间</th>
                    <th>客户</th>
                    
                  </tr>
             </table>
          </div>
        </td>
       
    </tr>    
    
</table>
<script>
var productlist;
function getWeekProducts(){
	var  formdata = new FormData();
	//alert(<%=request.getContextPath()%>);
    var actionUrl= "<%=request.getContextPath()%>/demo/getWeekProducts.tv";
	
	
	jQuery.ajax( {  
	type:"POST",
	url : actionUrl,  
	data : formdata , /*formdata,*/  
	user : "json",  
	cache : false,  
	processData : false,
	contentType : false,  
	error : function() {  				              
	    //Message.showWarning("网络故障！");
	},  
	success : function(data) {
		
		data=JSON.parse(data);
		list= data.simpleObject;
		productlist= list;
		 refreshProductTable(list);
		
	}
	});
}
var productTimer = setInterval(function () {
    
    
    cycleProductList();

}, 2000);
function cycleProductList(){
	var firstElement=productlist[0];
	var lastElement=productlist[productlist.length-1];
	for(var i=0;i<productlist.length-1;i++){
		productlist[i]=productlist[i+1];
		
	}
	productlist[productlist.length-1]=firstElement;
	refreshProductTable(productlist);
}

  function refreshProductTable(list){
	  //$("#stationTable").append();
	  $("#stationTable tr:not(:first)").empty(); 
	  for(i=0;i<list.length;i++){
		    var s="<tr><td>"+list[i].wbs +"</td><td>"+list[i].code
		    +"</td><td>"+getCategory(list[i].productCode) 
		    +"</td><td>"+list[i].combineType
		    + "</td><td>"+list[i].actualStartDatetime 
		    +"</td><td>"+list[i].customerNameCn+"</td></tr>";
		    $("#stationTable").append(s);
		}
  }
  function getCategory(productCode){
	  switch(productCode) {
		 case  "24":
			 return "DQS-12";
		 case "25":
			 return "DQS-24";
		 case "26":
			 return "DQS-40.5";
		 case "27":
			 return "DQC-12";
		 case "28":
			 return "DQC-24";
		 case "29":
			 return "DQC-40.5";
		 case "30":
			 return "DQC-38";
		 case "41":
			 return "DQK-12";
		 case "42":
			 return "DQK-24";
		 case "44":
			 return "DQN-12";
		 }
	  return "";
  }
  function getProductSnDisplay(sn){
	  if(sn==null)return "";
	  if(sn=='undefined'){
		  return "";
	  }
	  return  sn;
  }
  function getPlatformDisplay(platformCode){
	 if(platformCode==0)return "";
	  return platformCode;
	 
  }
  function getQcDisplay(qcStatus){
	  if(qcStatus==0){
		  return "";
	  }
	  if(qcStatus==1){
		  return "正在测试";
	  }
	  if(qcStatus==2){
		  return "测试合格";
	  }
	  if(qcStatus==3){
		  return "测试不合格";
	  }
	  if(qcStatus==4){
		  return "测试故障";
	  }
  }
 
</script>
