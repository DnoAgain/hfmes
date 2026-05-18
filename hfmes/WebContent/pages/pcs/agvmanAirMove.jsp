<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
var airMenu;
function showAirMenu(it){
	$("#airMenu ul").show();
	airMenu=$("#airMenu");
	div=$("#w2001");
	x= div.offset().left;
	y=div.offset().top+div.height()*1/3;
	x=x+div.width()*1/5;
	airMenu.css({"position":"absolute","top":y+"px", "left":x+"px", "visibility":"visible"});
	$("body").bind("mousedown", onBodyMouseDown);
}

function hideAirMenu() {
	airMenu=$("#airMenu");
	if (airMenu) rMenu.css({"visibility": "hidden"});
	$("body").unbind("mousedown", onBodyMouseDown);
}

function showAirMenu(){
	 hideRMenu();
	
	 airMoveConfirm();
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


function airMoveConfirm(){
	//$("#confirmMove_dialog").removeClass('hide');
	edit_productlineWorkstation_dialog = $( "#confirmAirMove_dialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: "确认气缸推进",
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
  $("#confirmAirMoveBtn").attr("disabled",false);

	
}
$("#confirmAirMoveBtn").click(function(){
	$("#confirmAirMoveBtn").attr("disabled",true);
	alert("move air without car");
	
	var actionUrl= "<%=request.getContextPath()%>/agv/saveAirMove.ef";
	
	var  formdata = new FormData();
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
		    		Message.showWarning("气缸推进下发成功");
		    	    edit_productlineWorkstation_dialog.dialog("close");
		    	    getMonitor();/**refresh wlocations **/
		    	   
		      }  
		    	
		    }  
    }); 
	
	
});

$("#cancelAirMoveBtn").click(function(){
	 //alert("cancel air move task");
	 edit_productlineWorkstation_dialog.dialog('close');
	
});

</script>