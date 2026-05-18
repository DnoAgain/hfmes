<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
function setWorkstationRFID(){
	 
	 hideRMenu();
	 //Message.showWarning(operateCellId);
	 status=$("#"+operateCellId).prop("status");
	 if(operateCellId=='w1095' || operateCellId=='w1093'
	     || 	operateCellId=='w1099' || operateCellId=='w1101'	 
	    	 || operateCellId=='w161' || operateCellId=='w163'
	    	 ||	operateCellId=='w155' ||	operateCellId=='w157'
	     ||	operateCellId=='w133' ||	operateCellId=='w135')
	 {
		 openWorkstationRFID(operateCellId);
		 return;
	 }	 
	 if(status==1 ||status==2 || status==-1 ){
		 $("#"+operateCellId).css("border","");
		 operateCellId=0;
		 Message.showWarning("该库位的状态不允许修改料车编码!");
		 return;
		 
	 }
	 openWorkstationRFID(operateCellId);
}




	function openWorkstationRFID(cellvalue){
		
		/**get position **/
		div=$("#"+cellvalue);
	    x= div.offset().left;
	    y=div.offset().top+div.height()*1/3;
	    x=x+div.width()*1/5;
	
	
		/**end position**/
		
		
		edit_productlineWorkstation_dialog = $( "#edit_productlineWorkstation_dialog" ).removeClass('hide').dialog({
			modal: true,		
			autoOpen:true,
			title: "手工设置库位的料车编码",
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
						
						edit_productlineWorkstation_dialog.dialog('close');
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
        $(".ui-dialog-title").addClass("ems-edit-dialog-title");
		
	}
	
	
	function clearStationRFID(){
		 hideRMenu();
		 
		 status=$("#"+operateCellId).prop("status");
		 if(!(status==3  ||  status==1) ){
			 $("#"+operateCellId).css("border","");
			 operateCellId=0;
			 Message.showWarning("该库位无料车");
			 return;
			 
		 }
		 openClearCarWindow(operateCellId);
	}

	var clearStationRFID_dialog;
	function openClearCarWindow(wlocationId){
		
		/**get position **/
		div=$("#"+wlocationId);
	    x= div.offset().left;
	    y=div.offset().top+div.height()*1/3;
	    x=x+div.width()*1/5;


		/**end position**/
		
		
		clearStationRFID_dialog = $( "#clearStationRFID_dialog" ).removeClass('hide').dialog({
			modal: true,		
			autoOpen:true,
			title: "清空库位"+wlocationId+" RFID",
			title_html: true,
			closeOnEscape:true, /**esc key for exit **/
			closeText: '离开',
			position:{"position":"absolute","top":y+"px", "left":x+"px"},
			maxHeight: 300,maxWidth:500,minHeight:200,minWidth:400,
			buttons: [ 
				
				{
					text: "取消",
					"class" : "btn btn-primary btn-xs",
					click: function() {
						
						clearStationRFID_dialog.dialog('close');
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
		
		
	    //$(".ui-dialog-title").addClass("ems-edit-dialog-title");

		
	}

	$("#confirmClearRFIDBtn").click(function(){
		$("#confirmClearRFIDBtn").attr("disabled",true);
		
		
		var  formdata = new FormData();
		
		formdata.append('wlocation',operateCellId);
		
		var actionUrl= "<%=request.getContextPath()%>/wms/saveBlankWlocationCar.ef";
		
		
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
			    		$("#saveCarRFIDBtn").attr("disabled",false);
			    		
			    	}else{
			    		Message.showWarning("库位料车设置完成");
			    		$("#saveCarRFIDBtn").attr("disabled",false);
			    	    edit_productlineWorkstation_dialog.dialog("close");
			    	    getMonitor();/**refresh wlocations **/
			    	   
			      }  
			    	
			    }  
	    }); 
		
		
	});
	
	
	$("#saveCarRFIDBtn").click(function(){
		$("#saveCarRFIDBtn").attr("disabled",true);
		
		
		var  formdata = new FormData();
		
		formdata.append('wlocation',operateCellId);
		formdata.append('sn',$("#carSnId").val());
		var actionUrl= "<%=request.getContextPath()%>/wms/saveWlocationCar.ef";
		
		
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
			    		$("#saveCarRFIDBtn").attr("disabled",false);
			    		
			    	}else{
			    		Message.showWarning("库位料车设置完成");
			    		$("#saveCarRFIDBtn").attr("disabled",false);
			    	    edit_productlineWorkstation_dialog.dialog("close");
			    	    getMonitor();/**refresh wlocations **/
			    	   
			      }  
			    	
			    }  
	    }); 
		
		
	});

</script>