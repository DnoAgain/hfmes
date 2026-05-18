<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
function getMaterialCarInfo(){
	hideRMenu();
	 
	 status=$("#"+operateCellId).prop("status");
	 if(!(status==3  ||  status==1) ){
		 $("#"+operateCellId).css("border","");
		 operateCellId=0;
		 Message.showWarning("该库位无料车");
		 return;
		 
	 }
	 openMaterialCarInfo(operateCellId);
}
var carinfo_div;
function openMaterialCarInfo(wlocationId){
	
	/**get position **/
	div=$("#"+wlocationId);
    x= div.offset().left;
    y=div.offset().top+div.height()*1/3;
    x=x+div.width()*1/5;


	/**end position**/
	
	
	carinfo_div = $( "#carinfo_div" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: "料车门板详情",
		title_html: true,
		closeOnEscape:true, /**esc key for exit **/
		closeText: '离开',
		position:{"position":"absolute","top":y+"px", "left":x+"px"},
		maxHeight: 800,maxWidth:1000,minHeight:500,minWidth:800,
		buttons: [ 
			
			{
				text: "关闭",
				"class" : "btn btn-primary btn-xs",
				click: function() {
					
					carinfo_div.dialog('close');
				} 
			}
		],
		close: function(event, ui){
			
			//Message.showWarning('will exit'); 关闭前
		},
	   beforeClose: function( event, ui ){
		   //Message.showWarning('before exit');//关闭前 
		   //reloadDataGrid();
	   }
	}); 
	
	$( "#carinfo_div" ).load('<%=request.getContextPath()%>/wms/getCarInfo.ef',{wlocation:wlocationId}, function(){
		 
	 });
    $(".ui-dialog-title").addClass("ems-edit-dialog-title");

	
}

</script>