<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
function showAgvMenu(it){
	$("#agvMenu ul").show();
	agvMenu=$("#agvMenu");
	div=$("#agvdiv");
	x= div.offset().left;
	y=div.offset().top+div.height()*1/3;
	x=x+div.width()*1/5;
	agvMenu.css({"position":"absolute","top":y+"px", "left":x+"px", "visibility":"visible"});
	$("body").bind("mousedown", onBodyMouseDown);
}

function hideAgvMenu() {
	agvMenu=$("#agvMenu");
	if (agvMenu) rMenu.css({"visibility": "hidden"});
	$("body").unbind("mousedown", onBodyMouseDown);
}

function openAgvInfo(){
	
	/**get position **/
	div=$("#agvdiv");
    x= div.offset().left;
    y=div.offset().top+div.height()*1/3;
    x=x+div.width()*1/5;


	/**end position**/
	
	
	carinfo_div = $( "#carinfo_div" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: "AGV详情",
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
	
	$( "#carinfo_div" ).load('<%=request.getContextPath()%>/agv/getAgvInfo.ef',{agv:1}, function(){
		 
	 });
    $(".ui-dialog-title").addClass("ems-edit-dialog-title");

	
}

</script>