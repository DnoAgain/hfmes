<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>

function getWlocationStatus(){
	var  formdata = new FormData();
	
	var actionUrl= "<%=request.getContextPath()%>/demo/getWlocationStatus.tv";
	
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
		
		refreshWlocations(list); 
		
		refreshAgvStatus(data.retObject);
	}
	});
}
function refreshAgvStatus(agvStatus){
	$("#agvdiv").html("AGV 当前位置："+agvStatus.currentCellId
			    +",电池电量:"+agvStatus.battery+"%");
	
}
function refreshWlocations(list){
	for(i=0;i<list.length;i++){
		$("#w"+list[i].id).prop("status",list[i].status);
		
		if(list[i].status==-1){
			$("#w"+list[i].id).css("background","#FFC125");
			$("#w"+list[i].id).css("color","#000000");
			
		}
		if(list[i].status==0){
			$("#w"+list[i].id).css("background","#7FFF00");
			$("#w"+list[i].id).css("color","#000000");
			if(list[i].exitDatetime==undefined){
				$("#w"+list[i].id).html(""+list[i].id);
			}else{
				$("#w"+list[i].id).html(""+list[i].id+"<br>"+"<br>出:"+list[i].exitDatetime);
			}
			
			
		}
		if(list[i].status==1){
			$("#w"+list[i].id).css("background","#87CEFF");
			$("#w"+list[i].id).css("color","#000000");
			if(list[i].exitDatetime==undefined){
				$("#w"+list[i].id).html(list[i].id+"<br>料车:"+list[i].sn +"<br>目的位:"+list[i].moveTo);
				
			}else{
				$("#w"+list[i].id).html(list[i].id+"<br>"+"<br>料车:"+list[i].sn +"<br>目的位:"+list[i].moveTo);
				
			}
		}
		if(list[i].status==2){
			$("#w"+list[i].id).css("background","#1E90FF");
			$("#w"+list[i].id).html(list[i].id+"<br>"+"源库位:"+list[i].moveFrom)
			$("#w"+list[i].id).css("color","#000000");
		}
		
        if(list[i].status==3){
        	    
			$("#w"+list[i].id).css("background","#FF00FF");
			$("#w"+list[i].id).css("color","#000000");
			if(list[i].enterDatetime==undefined){
				$("#w"+list[i].id).html(""+list[i].id);
			}else{
				$("#w"+list[i].id).html(""+list[i].id+"<br>料车:"+list[i].sn+"<br>进:"+list[i].enterDatetime);
				
			}
			
		}
	}
}

</script>
</script>