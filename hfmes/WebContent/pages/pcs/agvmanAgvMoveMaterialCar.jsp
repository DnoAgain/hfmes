<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>

function moveCarRFIDFrom(){
	 
	 hideRMenu();
	 status1=$("#"+operateCellId).prop("status");
	 /***no need to indentify,because no car check **/
	 if(status1==0 || status==-1){
		 $("#"+operateCellId).css("border","");
		 Message.showWarning("该库位没有料车");
		 return;
	 } 
	 if(status1==1){
		 $("#"+operateCellId).css("border","");
		 Message.showWarning("该库位的料车已经预定移动");
		 return;
	 }
	 if(status1==2){
		 $("#"+operateCellId).css("border","");
		 Message.showWarning("该库位的料车已经预定移动");
		 return;
	 }
	 if(movefromCellId!='0'){
		 $("#"+movefromCellId).css("background-color","#FF00FF");
		 $("#"+movefromCellId).css("border","");
	 }
	 if(movetoCellId!='0'){
		 $("#"+movetoCellId).css("background-color","#87CEFF");
		 movetoCellId=0;
		 //$("#"+movetoCellId).text("");
	 }
	 movefromCellId=operateCellId;
	 $("#"+operateCellId).css("background-color","#87CEFF");
	 
	 
	 
	 
}

function moveCarRFIDTo(){
	 hideRMenu();
	 if(movefromCellId=='0'){
		 $("#"+operateCellId).css("border","");
		 Message.showWarning("请先设置源库位");
		 return;
	 }
	 status1=$("#"+operateCellId).prop("status");
	 if(status1!=0){
		 $("#"+operateCellId).css("border","");
		 Message.showWarning("该库位已经预约或占用");
		 return;
	 }
	 
	 
	 if(movetoCellId!='0'){
		 $("#"+movetoCellId).css("background","#7FFF00");
		 $("#"+movetoCellId).css("border","");
	 }
	 movetoCellId=operateCellId;
	 $("#"+operateCellId).css("background","#1E90FF");
	
	 moveWorkstationRFIDFromToConfirm(movefromCellId,movetoCellId);
}
/**move to when agv withoud loading  **/




function moveWorkstationRFIDFromToConfirm(movefromCellId,movetoCellId){
	//$("#confirmMove_dialog").removeClass('hide');
	edit_productlineWorkstation_dialog = $( "#confirmMove_dialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: "手工移动料车确认",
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
  $("#confirmMoveBtn").attr("disabled",false);

	
}
var readPLCConfrimMoveTimer;
$("#confirmMoveBtn").click(function(){
	$("#confirmMoveBtn").attr("disabled",true);
	
	var fromMacAddr= movefromCellId;
	var toMacAddr=movetoCellId;
	//Message.showWarning("confirm move from "+ fromMacAddr + " to "+toMacAddr );
	var  formdata = new FormData();
	formdata.append('wlocationFrom',fromMacAddr);
	formdata.append('wlocationTo',toMacAddr);
	var actionUrl= "<%=request.getContextPath()%>/agv/saveManAgvTask.ef";
	
	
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

$("#cancelMoveBtn").click(function(){
	
	edit_productlineWorkstation_dialog.dialog('close');
	if(movefromCellId!='0'){
		 $("#"+movefromCellId).css("background-color","#FF00FF");
		 $("#"+movefromCellId).css("border","");
		 
		 movefromCellId=0;
	 }
	 if(movetoCellId!='0'){
		 $("#"+movetoCellId).css("background-color","#7FFF00");
		 $("#"+movetoCellId).css("border","");
		 movetoCellId=0;
	 }
});

</script>