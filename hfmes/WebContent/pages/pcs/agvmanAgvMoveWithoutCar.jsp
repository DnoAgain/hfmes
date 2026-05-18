<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
function openRouteToCharge(){
	hideRMenu();
	operateCellId=1079;
	movetoCellId=1079;
	 
		 $("#"+movetoCellId).css("background","#7FFF00");
		 $("#"+movetoCellId).css("border","");
	 
	 movetoCellId=operateCellId;
	 $("#"+operateCellId).css("background","#1E90FF");
	 /***confirm move agv to hear **/
	 moveAgvWithoutLoadConfirm(movefromCellId,movetoCellId);
}
function moveAgvTo(){
	 hideRMenu();
	 
	 if(movetoCellId!='0'){
		 $("#"+movetoCellId).css("background","#7FFF00");
		 $("#"+movetoCellId).css("border","");
	 }
	 movetoCellId=operateCellId;
	 $("#"+operateCellId).css("background","#1E90FF");
	 /***confirm move agv to hear **/
	 moveAgvWithoutLoadConfirm(movefromCellId,movetoCellId);
}


function moveAgvWithoutLoadConfirm(movefromCellId,movetoCellId){
	//$("#confirmMove_dialog").removeClass('hide');
	edit_productlineWorkstation_dialog = $( "#confirmAgvMove_dialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: "移动AGV【不带料车】移动",
		title_html: true,
		closeOnEscape:true, /**esc key for exit **/
		closeText: '关闭',
		maxHeight: 150,maxWidth:200,minHeight:50,minWidth:100,
		buttons: [ 
			 
		],
		close: function(event, ui){
			//reloadDataGrid();
			//Message.showWarning('will exit'); 关闭前
		},
	   beforeClose: function( event, ui ){
		   //Message.showWarning('before exit');//关闭前 
		   //reloadDataGrid();
	   }
	}); 

  $(".ui-dialog-title").addClass("ems-edit-dialog-title");
  $("#confirmAgvMoveBtn").attr("disabled",false);

	
}
$("#confirmAgvMoveBtn").click(function(){
	$("#confirmAgvMoveBtn").attr("disabled",true);
	//alert("move agv without car");
	var fromMacAddr= 0;
	var toMacAddr=movetoCellId;
	//Message.showWarning("confirm move from "+ fromMacAddr + " to "+toMacAddr );
	var  formdata = new FormData();
	formdata.append('wlocationFrom',fromMacAddr);
	formdata.append('wlocationTo',toMacAddr);
	var actionUrl= "<%=request.getContextPath()%>/agv/saveManAgvWithoutCarTask.ef";
	
	
    jQuery.ajax( {  
			type:"POST",
		    url : actionUrl,  
		    data : formdata , /*formdata,*/  
		    user : "json",  
		    cache : false,  
		    processData : false,
		    contentType : false,  
		    error : function() {  				              
		        Message.showWarning("操作不成功！");
		    },  
		    success : function(data) {
		    	data=JSON.parse(data);
		    	if(data.resultCode.localeCompare("success")!=0){
		    		Message.showWarning(data.message);
		    		
		    	}else{
		    		Message.showWarning("移动命令下发成功");
		    	    edit_productlineWorkstation_dialog.dialog("close");
		    	    getMonitor();/**refresh wlocations **/
		    	   
		      }  
		    	
		    }  
    }); 
	
	
});

$("#cancelAgvMoveBtn").click(function(){
	 //alert("cancel agv move task");
	 edit_productlineWorkstation_dialog.dialog('close');
	
	 if(movetoCellId!='0'){
		 $("#"+movetoCellId).css("background-color","#7FFF00");
		 $("#"+movetoCellId).css("border","");
		 movetoCellId=0;
	 }
});

</script>