<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
<head>
	<style>
      #submit{
          clear: both;
      }
      #barcodeTarget,
      #canvasTarget{
        margin-top: 20px;
      } 
      
      .div_dadcode{
      position: absolute;
      top: 3px;
      right: 50px;
      height: 120px;
      border:0px solid #000000;
      padding:10px;
      width:200px
      
      }
      .div_code2{
      position: absolute;
      top: 82px;
      width: 90px;
      right: 60px;
      border:0px solid #000000;
      height:20px;
      margin:5px;
      font-size:1pt;
      }
      
      .div_code{ 
        position: absolute;
        top: 3px;
        right:40px;
        width: 180px;
        height: 90px;
        border: 0px solid #F03;
        color:#FFFFFF;
        font-size:1px;
        
        margin:5px;
      }
      
       .ems-label-do{
          background-color: #428bca!important;
          border-color: #428bca;
          color:#ffffff;
       }
       .ems-label-cancel{
          background-color: #f0ad4e;
          border-color: #eea236;
          color:#ffffff;
       }
       select{
       	height: auto !important;
       }
      
    
    </style>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery-barcode.min.js"></script>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery.PrintArea.js"></script>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/external/json/json2.js"></script>

</head>


<script type="text/javascript"> 
$(function() {  
	/* $("#productSerialCodeId").focus(); */
	$("#breakerBarcode").focus();
	/*$("#refreshStationBtn").click();*/
    $("#productSerialCodeId").change(function() {
			  
			  if($("#productSerialCodeId").val().trim()=='')return;
			  //getCabinetInfo();
			  //getBomList();
			  
	 
       });/****end change function ***/
});/****end function**/


function getCabinetInfo(){
	 var  formdata = new FormData(); 
	  formdata.append("serialCode",$("#productSerialCodeId").val().toUpperCase().trim());
	  
	  var actionUrl= "<%=request.getContextPath()%>/cabinet/getCabinetInfo.ef";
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
    		
    		
		    		$("#wbsId").val(data.retObject.wbs);
		    		$("#cabinetSerialId").val(data.retObject.cabinetSerial);
		    		$("#sizeModelId").val(data.retObject.capacity+"/"+data.retObject.sizeModel);
		    		$("#capacityId").val(data.retObject.capacity);
		    		$("#productPlanCabinetId").val(data.retObject.id);
		    		$('#planCodeId').val(data.retObject.planCode);
  				$('#secondCircuitId').val(data.retObject.secondCircuit);
  				$("#switchNoId").val(data.retObject.switchNo);
  				var s=data.retObject.seqFlow.substr(1);
  				s="元件预装"+s;
  				$("#seqFlowDiv").text(s);
  				$("#remark1Id").val(data.retObject.remark1);
		    		
         }  
    	
    }  
    });  /***end ajax**/ 
}/***end get cabinet info **/

function getBomList(){
	  serialCode=$("#productSerialCodeId").val().toUpperCase().trim();
	   $("#grid-table").jqGrid('setGridParam', { postData: {
		serialCode:serialCode,
		orderProperty:'code',
		orderAsc:"ASC",
   	    startIndex:0,
   	    rowsPerPage:200
	     }});  
	  
	  $("#grid-table").jqGrid("setGridParam", {
		  url : "<%=request.getContextPath()%>/cabinet/getBomPageBySerialcode.ef",
								datatype : "json",
								search : true,
								mtype : "post"
							}).trigger("reloadGrid");
	  	
}/***end getBomList**/
             <!--将查询条件传送给jqgrid-->
              
             $(function() { 
                 $("#refreshBtn").click(function() {
               	
                	 $("#breakerSpan1").css("background-color", "#ffffff");
                	 $("#breakerSpan2").css("background-color", "#ffffff");
                	 $("#breakerSpan3").css("background-color", "#ffffff");
                	 $("#breakerSpan4").css("background-color", "#ffffff");
                	 
                	 $("#breakerSpan1").text("");
                	 $("#breakerSpan2").text("");
                	 $("#breakerSpan3").text("");
                	 $("#breakerSpan4").text("");
                	 
                	 
               	var  formdata = new FormData();
               	
               
 					formdata.append("wkmacAddr",$('#wkMacaddrId').val());
 					
 					
                    var actionUrl= "<%=request.getContextPath()%>/swprocess/getCurrentData.ef";
                       jQuery.ajax( {  
 						type:"POST",
 				        url : actionUrl,  
 				        data : formdata , /*formdata,*/  
 				        user : "json",  
 				        cache : false,  
 				        processData : false,
 				        contentType : false,  
 				        error : function(e) {  				              
 				            alert("操作不成功！"+e);
 				        },  
 				        success : function(data) {
 				        	data=JSON.parse(data);
 				        
 				        	if(data.resultCode.localeCompare("success")==0){
 				        		
 				        		$("#wbsId").val(data.retObject.wbs);
 				        		$('#productSerialCodeId').val(data.retObject.code);
 					    		
 					    		$("#remark1Id").val(data.retObject.width+"*"+data.retObject.depth+"*"+data.retObject.height);
 					    		$("#seqFlowDiv").text(data.retObject.routeDesc);
 					    		$("#switchNoId").val(data.retObject.switchNo);
 					    		$("#sizeModelId").val(data.retObject.ratedVoltage+"Kv/"+data.retObject.ratedCurrent+"A");
 					    		$("#planCabinetId").val(data.retObject.id);
 					    		
 					    		reloadBomDataGrid();
 				        		
 				        	}else{
 				        		Message.showNotify(data.message,1000);
 				        		
 				        		
 				        	   $("#lastplanDetailId").val($('#productPlanCabinetId').val());
 						   $("#lastSerialCode").val($('#productSerialCodeId').val());
 								
 								
 				        		
 				        		$("#wbsId").val("");
 				        		$('#productSerialCodeId').val("");
 					    		$("#cabinetSerialId").val("");
 					    		$("#sizeModelId").val("");
 					    		$("#capacityId").val("");
 					    		$("#planCabinetId").val("");
 					    		$('#planCodeId').val("");
 			  				$('#secondCircuitId').val("");
 			  			    $("#switchNoId").val("");
 			  			    $("#asnId").val("");
			  			    $("#bsnId").val("");
			  			    $("#csnId").val("");
 				            }  
 				        	
 				        }  
 				    });   
	               });
                 
             });
             
             
			 function validateBomList(){
            	      var checkall=true;
	            	  $("#grid-table").find("tbody tr").not(".jqgfirstrow").each(function (i) {
	            	      sbar=$(this).find('[aria-describedby="grid-table_scanbar"]').text();
	            	      sbar=$.trim(sbar);
	            	      needcheck=$(this).find('[aria-describedby="grid-table_controlled"]').text();
	            	      console.log("validate ="+sbar+","+needcheck);
	            	      var scandiv = $(this).find('[aria-describedby="grid-table_scandiv"]').html();
	            	      if (scandiv.indexOf('<span class="green glyphicon glyphicon-ok"></span>') === -1) {
	            	            console.log("Element does not contain glyphicon-ok: " + scandiv);
	            	            Message.showNotify("物料"+sbar+"未安装",1000);  
	            	            checkall=false;
       	    	    	    	return  false;
	            	      } 
	            	      
	            	      if(needcheck=="是"){
	            	    	      console.log("not finish 1 length="+ sbar.length);
	            	    	      if(sbar==""){
	            	    	    	     console.log("not finish 2");
	            	    	    	     checkall=false;
	            	    	    	     return  false;
	            	    	      }
	            	      }
	            	  });
	            	  
            	      return checkall;
                  
              }
              
              $(function() { 
                  $("#confirmBtn").click(function() {
                	    // alert("confirm btn c");
                	     var sn1= $("productsn1").val();
                	     var sn2= $("productsn2").val();
                	     var sn3= $("productsn3").val();
                	    
                	     if(sn1=='' && sn2=='' && sn3==''){
                	       
              	    	   Message.showNotify("没有找到该产品",1000);
              	    	   return;
              	     }
  
                	    var bomcheck=validateBomList();
                	    console.log("validate bomcheck="+bomcheck);
    
                	    
                	  if(bomcheck==false){
                		  leakConfirm();
                		  
                	  }else{
                		  confirmSubmit(); 
                	  }
                	  
                	    
	             });/**end click **/
                  
              });
          $(function() {        
              $("#resetStationBtn").click(function(){
          	    
          	     resetStation();
          	     return false;
              }) ; 
            });
          function  resetStation(){
          	 var  formdata = new FormData();
          	    
      			formdata.append("wkmacAddr",$('#wkMacaddrId').val());
      		   
      			
            var actionUrl= "<%=request.getContextPath()%>/plc/updateResetStation.ef";
               jQuery.ajax( {  
      				type:"POST",
      		        url : actionUrl,  
      		        data : formdata , /*formdata,*/  
      		        user : "json",  
      		        cache : false,  
      		        processData : false,
      		        contentType : false,  
      		        error : function(e) {  				              
      		            alert("操作不成功！"+e);
      		        },  
      		        success : function(data) {
      			        	data=JSON.parse(data);
      			        	if(data.resultCode.localeCompare("success")!=0){
      			        		Message.showWarning(data.message,1000);
      			        	}else{
      			        		Message.showNotify(data.message,1000);
      			         }  
      		        	
      		        }/*end sucess **/  
      		    });/**end ajax **/  
          }          
   function showNotify(){

            		 Message.showNotify("已经确认完成",1000);
            	} 
   function confirmSubmit(){
	        console.log("confirm submit");
	        
	        var platform=$("#platformId").val();
	        var regp=new RegExp("^[0-9]{2}$|^[0-9]{4}$");
	        if(regp.test(platform)){
	         	//Message.showWarning("托盘号正确"+platform,1000);
	        }else{
	           	Message.showWarning("托盘号只能2位数字或则4位数字",1000);
	           	return;
	        } 
	        
	        var  formdata = new FormData();
	        formdata.append("platformCode",$("#platformId").val());
			formdata.append("productsn1",$('#productsn1').val().toUpperCase().trim());
			if($('#productsn2').val()!=null)
			formdata.append("productsn2",$('#productsn2').val().toUpperCase().trim());
			if($('#productsn3').val()!=null)
			formdata.append("productsn3",$('#productsn3').val().toUpperCase().trim());
			if($('#productsn4').val()!=null)
			formdata.append("productsn4",$('#productsn4').val().toUpperCase().trim());
			if($('#breakersn1').val()!=null)
			formdata.append("breakersn1",$('#breakersn1').val().toUpperCase().trim());
			if($('#breakersn2').val()!=null)
			formdata.append("breakersn2",$('#breakersn2').val().toUpperCase().trim());
			if($('#breakersn3').val()!=null)
			formdata.append("breakersn3",$('#breakersn3').val().toUpperCase().trim());
			if($('#breakersn4').val()!=null)
			formdata.append("breakersn4",$('#breakersn4').val().toUpperCase().trim());
			
			formdata.append("wkmacAddr",$('#wkMacaddrId').val());
			formdata.append("platformCode",$('#platformId').val());
			formdata.append("nextSeq",$('#nextSeqId').val());
			   
		     
			/***add scan **/
			$("#grid-table").find("tbody tr").not(".jqgfirstrow").each(function (i) {
              var scanbar = $(this).find('[aria-describedby="grid-table_scanbar"]').text();
              scanbar=$.trim(scanbar);
               if (scanbar!="") {
            	     formdata.append("scanbar",scanbar);
               }      
            });
			/***end scan **/

            
            var actionUrl= "<%=request.getContextPath()%>/process/confirmAssemble.ef";
            jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function(e) {  				              
			            alert("操作不成功！"+e);
			        },  
			        success : function(data) {
				        	data=JSON.parse(data);
				        	if(data.resultCode.localeCompare("success")!=0){
				        		Message.showNotify(data.message,1000);
				        	}else{
				        		showNotify();
				        	    $("#lastplanDetailId").val($('#productPlanCabinetId').val());
						    $("#lastSerialCode").val($('#productSerialCodeId').val());
				        		$("#grid-table").trigger("reloadGrid");
				        		$("#wbsId").val("");
				        		$('#platformId').val("");
				        		$('#platformCodeId').val("");
				        		$('#productSerialCodeId').val("");
					    		$("#cabinetSerialId").val("");
					    		$("#sizeModelId").val("");
					    		$("#capacityId").val("");
					    		$("#planCabinetId").val("");
					    		$('#planCodeId').val("");
			  				$('#secondCircuitId').val("");
			  			    $("#switchNoId").val("");
			  			    $("breakerSpan1").text("");
			  			    $("breakerSpan2").text("");
			  			    $("breakerSpan3").text("");
			  			    $("#breakersn1").val("");
			  			    $("#breakersn2").val("");
			  			    $("#breakersn3").val("");
			  			    $("#snSpan1").text("");
				    		    $("#snSpan2").text("");
				    		    $("#snSpan3").text("");
				    		    $("#productsn1").val("");
				    		    $("#productsn2").val("");
				    		    $("#productsn3").val("");
				    		    $("#barScan").val("");
			  			    $('#productSerialCodeId').focus();
				         } /**end return ok*/ 
			         }/**end success**/
			        }); /**end ajax**/
			        
   }  
    /* $(function() {  
 	  $("#cancelBtn").click(function() {
       
 		 cancelAssemble();
       
				 
          });
    });  */
    $(function() {
        $("#cancelBtn").click(function(event) {
            event.preventDefault(); // 防止默认行为
            cancelAssemble();
        });
    });
   function cancelAssemble(){
     	var platform=$("#platformId").val();
     	
     	
     	var regp=new RegExp("^[0-9]{2}$|^[0-9]{4}$");
        if(regp.test(platform)){
         	//Message.showWarning("托盘号正确"+platform,1000);
        }else{
           	Message.showWarning("托盘号只能2位数字或则4位数字",1000);
           	return;
        } 
        
        /* if($('#productSerialCodeId').val().trim()==''){
          	Message.showWarning("没有产品SN",1000);
        	    return;
        } */
      
       var  formdata = new FormData();
       formdata.append("platformCode",$("#platformId").val());
		/* formdata.append("code",$('#productSerialCodeId').val().toUpperCase().trim()); */
		formdata.append("wkmacAddr",$('#wkMacaddrId').val());
		formdata.append("code",$('#productsn1').val());
		
       
       var actionUrl= "<%=request.getContextPath()%>/process/cancelAssemble.ef";
       jQuery.ajax( {  
				type:"POST",
		        url : actionUrl,  
		        data : formdata , /*formdata,*/  
		        user : "json",  
		        cache : false,  
		        processData : false,
		        contentType : false,  
		        error : function(e) {  				              
		            alert("操作不成功！"+e);
		        },  
		        success : function(data) {
			        	data=JSON.parse(data);
			        	if(data.resultCode.localeCompare("success")!=0){
			        		alert("cancel ="+data.message);
			        		Message.showNotify(data.message,1000);
			        	}else{
			        		showNotify();
			        	    $("#lastplanDetailId").val($('#productPlanCabinetId').val());
					    $("#lastSerialCode").val($('#productSerialCodeId').val());
			        		$("#grid-table").trigger("reloadGrid");
			        		$("#wbsId").val("");
			        		$('#platformId').val("");
			        		$('#productSerialCodeId').val("");
		  			    $('#productSerialCodeId').focus();
			         } /**end return ok*/ 
		         }/**end success**/
		        }); /**end ajax**/
   } 
 /*  $(function() {  
            	  $("#cancelBtn").click(function() {
            		  cancelStartInstall(); 
  	               });
               }); */
              
      $(function(){
    	    $("#readBomBtn").click(function() {
    	    	getBomList();
    	    });
      });
 $(function(){
	 $("#inshortBtn").click(function(){
		 readyInshortBom();
	 });
 }) ;  
 
 function readyInshortBom(){
	
	 var  formdata = new FormData();	
	 formdata.append("platformCode",$("#platformId").val());
	  formdata.append("wkmacAddr",$('#wkMacaddrId').val());
	  formdata.append("code",$('#productsn1').val());
	   var missbom = "";
	  $("#grid-table").find("tbody tr").not(".jqgfirstrow").each(function (i) {
	      sbar=$(this).find('[aria-describedby="grid-table_scanbar"]').text();
	      
	      var mcode = $(this).find('[aria-describedby="grid-table_materialNo"]').text();
	      mcode=$.trim(mcode);
	   
	      console.log("validate ="+mcode);
	     
		  
	      var scandiv = $(this).find('[aria-describedby="grid-table_scandiv"]').html();
	      if (scandiv.indexOf('<span class="green glyphicon glyphicon-ok"></span>') === -1) {
	    	 
	    	  missbom = mcode+","+missbom;
	    	  
	      }   
	    
	  });
	  
	  formdata.append("missBomId",missbom);
	
	saveInshortBom(formdata);
 }
  function saveInshortBom(formdata){
	 var actionUrl= "<%=request.getContextPath()%>/process/confirmmissbom.ef";
     jQuery.ajax( {  
	  type:"POST",
       url : actionUrl,  
       data : formdata , /*formdata,*/  
       user : "json",  
       cache : false,  
       processData : false,
       contentType : false,  
       error : function(e) {  				              
           alert("操作不成功！"+e);
       },  
       success : function(data) {
       	    data=JSON.parse(data);
	       	if(data.resultCode.localeCompare("success")!=0){
	       		
	       		 
	       		Message.showNotify(data.message,1000);
	       	}else{
	       		Message.showNotify("缺料已登！",1000);
	       	
	       }  
       }   /***end success **/	
     });/****end ajax function ***/
 } 
  
<%--   $(function(){  
		 $("#readGuideBtn").click(function(){
			  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
	            
	       		
	       		//url="../../qc/guide/V01H0101.pdf";
	       		//url="http://10.85.80.3:3000/?embeddedLocationView=true#/com.siemens.splm.clientfx.tcui.xrt.showObject?uid=BCY99kdk50L5EA&revrule=Latest%20Working&stepUid=SR::N::Mfg0BvrOperation..6.TKAmuHZWsTArrB.im7VKmQGsTAznB.hdS99oPP50L5EA.1";
	       		//window.open( url, '_blank', sFeatures );
	       		
	       		var sn=$("#productSerialCodeId").val();
	       		//if(sn=='')return;
	       		var macaddr=$("#wkMacaddrId").val();
	       		/* var  formdata = new FormData();
	       		formdata.append("sn",sn);
	       		formdata.append("macaddr",macaddr); */
	       		
	       		var params = $.param({
	                sn: sn,
	                macaddr: macaddr
	            });
	       		
	       		var actionUrl= "<%=request.getContextPath()%>/product/getGuide.ef";
	       		var actionUrl= "<%=request.getContextPath()%>/map/readSCSM.m?"+ params;
	            jQuery.ajax( {  
	       	  type:"GET",
	              url : actionUrl,  
	              
	              dataType: "json",
	              user : "json",  
	              cache : false,  
	              
	              error : function(e) {  				              
	                  alert("操作不成功！"+e);
	              },  
	              success : function(data) {
	              	 data=JSON.parse(data);
	       	       	if(data.resultCode.localeCompare("success")!=0){
	       	       		Message.showNotify(data.message,1000);
	       	       	}else{
	       	       		url=data.retObject.linkurl;
	       	       	    window.open( url, '_blank', sFeatures );
	       	       	
	       	       }  
	              }   /***end success **/	
	            });/****end ajax function ***/
	            
	            
	       		
	       		
	       		return false;
		 });
}); --%>

$(function(){  
	 $("#readGuideBtn").click(function(){
		  
		  s=$("#productPlanCabinetId").val();
		  var macaddr=$("#wkMacaddrId").val();
		  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
           
      		
      		url="<%=request.getContextPath()%>/map/readSCSM.m?macaddr="+macaddr;
      		window.open( url, '_blank', sFeatures );
      		return false;
	 });
});

  
  $(function(){
		 $("#readFirstCircuitBtn").click(function(){
			 readFirstCircuit();
			 return false;
		 });
		});
		function readFirstCircuit() {
			
			<%--  var formdata = new FormData();
			 formdata.append("wbs", $("#wbsId").val());
			 var actionUrl= "<%=request.getContextPath()%>/work/getDocumentWS.ef";
          	 jQuery.ajax( {  
						type:"GET",
				        url : actionUrl,  
				        data : formdata , /*formdata,*/
				        user : "json",  
				        cache : false,  
				        processData : false,
				        contentType : false,  
				     
				        error: function(xhr, status, error) {
				            console.log("An error occurred: " + error);
				        },
				        success : function(data) {						
				        	 var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";			        	 
				        	 console.log(data);
						  	 window.open(data, "_blank", sFeatures ); 
				        }  
			   		 });  --%>
			   		 
			   		 
			   		 

				  var wbs= $("#wbsId").val();
				  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
				  url="<%=request.getContextPath()%>/work/getDocumentWS.ef?wbs="+wbs;
			      window.open( url, '_blank', sFeatures );
			      return false;
			   		 
			   		 
		}
		
    $(function(){
				 $("#readGongyiBtn").click(function(){
					 readGongyiBtn();
					 return false;
				 });
				});	
	
    
	function readGongyiBtn() {
		
		<%--  var formdata = new FormData();
		 formdata.append("wbs", $("#wbsId").val());
		 var actionUrl= "<%=request.getContextPath()%>/work/getDocumentWS.ef";
      	 jQuery.ajax( {  
					type:"GET",
			        url : actionUrl,  
			        data : formdata , /*formdata,*/
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			     
			        error: function(xhr, status, error) {
			            console.log("An error occurred: " + error);
			        },
			        success : function(data) {						
			        	 var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";			        	 
			        	 console.log(data);
					  	 window.open(data, "_blank", sFeatures ); 
			        }  
		   		 });  --%>
		   		 
		   		 
		   		 

			  var wbs= $("#wbsId").val();
			  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
			  url="<%=request.getContextPath()%>/work/getDocumentGY.ef?wbs="+wbs;
		      window.open( url, '_blank', sFeatures );
		      return false;
		   		 
		   		 
	}
		
  
  $(function(){  
		 $("#readSecondCircuitBtn").click(function(){
			  
			  s=$("#productPlanCabinetId").val();
			  if(s=="")return;
			  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
	            
	       		
	       		url="<%=request.getContextPath()%>/map/getSecond.m?productPlanCabinetId="+$("#productPlanCabinetId").val();
	       		window.open( url, '_blank', sFeatures );
	       		return false;
		 });
});
  
  $(function(){  
		 $("#readSCSMBtn").click(function(){
			  
			  s=$("#productPlanCabinetId").val();
			  if(s=="")return;
			  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
	            
	       		
	       		url="<%=request.getContextPath()%>/map/readSCSM.m?sn="+$("#productsn1").val();
	       		window.open( url, '_blank', sFeatures );
	       		return false;
		 });
});

$(function(){  
		 $("#readGGBtn_OLD").click(function(){
			  
			  s=$("#productPlanCabinetId").val();
			  if(s=="")return;
			  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
	            
	       		
	       		url="<%=request.getContextPath()%>/map/readGG.m?productPlanCabinetId="+$("#productPlanCabinetId").val();
	       		window.open( url, '_blank', sFeatures );
	       		return false;
		 });
		 $("#readGGBtn").click(function(){
			  
			  openGGDialog();
		 });
		 
});
$(function(){  
		 $("#readBWLBtn_OLD").click(function(){
			  
			  s=$("#productPlanCabinetId").val();
			  if(s=="")return;
			  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
	            
	       		
	       		url="<%=request.getContextPath()%>/map/readBWL.m?productPlanCabinetId="+$("#productPlanCabinetId").val();
	       		window.open( url, '_blank', sFeatures );
	       		return false;
		 });
		 
		 $("#readBWLBtn").click(function(){
			  
			  openBWLDialog();
		 });
});

$(function() { 
    $("#repairBtn").click(function() {
  	     
  	   repairAction();
  	  
  	    
   });/**end click **/
    
});
function repairAction(){
	console.log("confirm submit");
    var  formdata = new FormData();
    formdata.append("platformCode",$("#platformId").val());
	formdata.append("code",$('#productSerialCodeId').val().toUpperCase().trim());
	formdata.append("wkmacAddr",$('#wkMacaddrId').val());
    
    var actionUrl= "<%=request.getContextPath()%>/process/updateToRepairUnload.ef";
    jQuery.ajax( {  
			type:"POST",
	        url : actionUrl,  
	        data : formdata , /*formdata,*/  
	        user : "json",  
	        cache : false,  
	        processData : false,
	        contentType : false,  
	        error : function(e) {  				              
	            alert("操作不成功！"+e);
	        },  
	        success : function(data) {
		        	data=JSON.parse(data);
		        	if(data.resultCode.localeCompare("success")!=0){
		        		Message.showNotify(data.message,1000);
		        	}else{
		        		showNotify();
		        	    $("#lastplanDetailId").val($('#productPlanCabinetId').val());
				    $("#lastSerialCode").val($('#productSerialCodeId').val());
		        		$("#grid-table").trigger("reloadGrid");
		        		$("#wbsId").val("");
		        		$('#platformId').val("");
		        		$('#platformCodeId').val("");
		        		$('#productSerialCodeId').val("");
			    		$("#cabinetSerialId").val("");
			    		$("#sizeModelId").val("");
			    		$("#capacityId").val("");
			    		$("#planCabinetId").val("");
			    		$('#planCodeId').val("");
	  				$('#secondCircuitId').val("");
	  			    $("#switchNoId").val("");
	  			    $("#asnId").val("");
	  			    $("#bsnId").val("");
	  			    $("#csnId").val("");
		         } /**end return ok*/ 
	         }/**end success**/
	        }); /**end ajax**/
}
</script>

						
<script>
var readRfidTimerId;
$(function(){
	
	
	//startReadWorkingTime();
});
function startReadPlatformCode(){
	readRfidTimerId=setInterval('readPlatformCode();', 3000); 
	//alert("start read rfid:"+readRfidTimerId);
}
function readPlatformCode(){  
    //alert('每隔3秒循环执行过程函数！');  
    var  formdata = new FormData();
	//alert("startLocation preFrameModel="+frameModel);
  	
    var actionUrl= "<%=request.getContextPath()%>/work/readCurrentStationRFIDSerial.ef";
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
        //	alert(data);
        	data=JSON.parse(data);
        	$("#platformCodeId").val(data.platform);
        	$("#productSerialCodeId").val(data.serialCode);
        	 if(data.serialCode!=""){
        		 getCabinetInfo();
        		 getBomList();
        	 }
        	  
        }  
    });  
} 
function startReadWorkingTime(){
	readRfidTimerId=setInterval('readWorkingTime();', 60000); 
	//alert("start read rfid:"+readRfidTimerId);
}
function readWorkingTime(){  
    //alert('每隔3秒循环执行过程函数！');  
    var  formdata = new FormData();
    formdata.append("macaddr",$("#wkMacaddrId").val());
  	
    var actionUrl= "<%=request.getContextPath()%>/process/getWorkingTime.ad";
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
        //	alert(data);
	        	data=JSON.parse(data);
	        	var ts=data.simpleObject;
	        	if(ts!=''){
	        		$("#workingTimeLabel").text("进站时间 "+ts);
	        	}else{
	        		$("#workingTimeLabel").text("");
	        	}
        	  
        }  
    });  
} 

$(function() {  
	$("#readPlatformBtn").click(function(){
		readPlatformCode();
	});
});
$(function() {  
	$("#readOtherBtn").click(function(){
		openOtherPictureDialog();
	});
});
var otherPictureDialog
function openOtherPictureDialog(){
	productPlanCabinetId= $("#productPlanCabinetId").val();
	if(productPlanCabinetId=='')return;
	
	titleText="所有图文";
	otherPictureDialog = $( "#otherPictureDialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: titleText,
		title_html: true,
		closeOnEscape:true, /**esc key for exit **/
		closeText: '<spring:message code='Button.quit'/>',
		maxHeight: 400,maxWidth:800,minHeight:400,minWidth:600,
		buttons: [ 
			
			{
				text: "<spring:message code='Button.Close'/>",
				"class" : "btn btn-primary btn-xs",
				click: function() {
					
					otherPictureDialog.dialog('close');
				} 
			}
		],
		close: function(event, ui){
			
		}
	   
	}); 
	
	 $( "#otherPictureDialog" ).load('<%=request.getContextPath()%>/work/otherPictures.ef',{id:productPlanCabinetId}, function(){
		 
	 });
   $(".ui-dialog-title").addClass("ems-edit-dialog-title");
 
	
}

var GGDialog;
function openGGDialog(){
	//alert("read GG");
	productPlanCabinetId= $("#productPlanCabinetId").val();
	if(productPlanCabinetId=='')return;
	
	titleText="更改通知单";
	GGDialog = $( "#GGDialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: titleText,
		title_html: true,
		closeOnEscape:true, /**esc key for exit **/
		closeText: '<spring:message code='Button.quit'/>',
		maxHeight: 400,maxWidth:800,minHeight:400,minWidth:600,
		buttons: [ 
			
			{
				text: "<spring:message code='Button.Close'/>",
				"class" : "btn btn-primary btn-xs",
				click: function() {
					
					GGDialog.dialog('close');
				} 
			}
		],
		close: function(event, ui){
			
		}
	   
	}); 
	
	url="<%=request.getContextPath()%>/map/readGG.m?productPlanCabinetId="+$("#productPlanCabinetId").val();
	  
   $( "#GGDialog" ).load('<%=request.getContextPath()%>/map/readGG.m',{productPlanCabinetId:productPlanCabinetId}, function(){
		 
	 });
   $(".ui-dialog-title").addClass("ems-edit-dialog-title");
}


var BWLDialog;
function openBWLDialog(){
	//alert("read GG");
	productPlanCabinetId= $("#productPlanCabinetId").val();
	if(productPlanCabinetId=='')return;
	
	titleText="备忘录";
	BWLDialog = $( "#BWLDialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: titleText,
		title_html: true,
		closeOnEscape:true, /**esc key for exit **/
		closeText: '<spring:message code='Button.quit'/>',
		maxHeight: 400,maxWidth:800,minHeight:400,minWidth:600,
		buttons: [ 
			
			{
				text: "<spring:message code='Button.Close'/>",
				"class" : "btn btn-primary btn-xs",
				click: function() {
					
					BWLDialog.dialog('close');
				} 
			}
		],
		close: function(event, ui){
			
		}
	   
	}); 
	
	  
   $( "#BWLDialog" ).load('<%=request.getContextPath()%>/map/readBWL.m',{productPlanCabinetId:productPlanCabinetId}, function(){
		 
	 });
   $(".ui-dialog-title").addClass("ems-edit-dialog-title");
}

$(function(){
	$("#readHistoryBtn").click(function(){
		openHistoryWindow();
	});
});

function openHistoryWindow(){
	 
	  //s=$("#productSerialCodeId").val();
	  var sn=$("#productsn1").val();
	  sn=sn.trim();
	  if(sn==""){
		  Message.showNotify("请选择气箱",1000);
		  return;
	  }
	  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
		
		
		url="<%=request.getContextPath()%>/swprocess/swTrace.ef?sn="+sn ;
		window.open( url, '_blank', sFeatures );
		
		return false;
}


$(function(){
	$("#qcRecordBtn").click(function(){
		openQcrecordWindow();
	});
});
function openQcrecordWindow(){
	  s=$("#productPlanCabinetId").val();
	  if(s=="")return;
	  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
		
		
		url="<%=request.getContextPath()%>/qc/productSelfQc.ef?category=yc&productPlanCabinetId="+$("#productPlanCabinetId").val() ;
		window.open( url, '_blank', sFeatures );
		//otherPictureDialog.dialog('close');
		return false;
}

$(function(){
	$("#qaBtn").click(function(){
		openQaWindow();
	});
});
function openQaWindow(){
	 
	  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
		
		
		url="<%=request.getContextPath()%>/qa/qaStart.ef" ;
		//window.open( url, '_blank', sFeatures );
		window.open( url, '_blank' );
		//otherPictureDialog.dialog('close');
		return false;
}


</script>

 <div class="accordion container-fluid nopadding" id="accordion-parent">
        <div class="accordion-group">
				   
					<div class="accordion-item container-fluid nopadding">
                  <h4 class="accordion-header container-fluid nopadding" id="headingOne">
     
                   <a  class="accordion-button nopadding" data-bs-toggle="collapse" data-bs-target="#status-according" aria-expanded="true" aria-controls="collapseOne">
                       输入信息
                   </a>  
      
                   </h4>
					<div id="status-according" class="accordion-body in collapse show">
					  
					  <div class="accordion-inner row">	
			    <!-- <div class="col-sm-3 col-compact" style="display:none">
					<div class="input-group">
					    <input type='hidden' id='currentsn'>
					    <input type="hidden" id="currentindex" value="0">
						<span class="input-group-text ems-input-label ">SN扫码</span> <input
							type="text" id="productSerialCodeId" class="form-control note_large"
							placeholder=""  readonly="readonly">
					</div>
				 </div> -->	
			<!-- 	 <form id="exampleForm">
				  <div class="col-sm-3 col-compact">
					<div class="input-group">
					    <input type='hidden' id='currentsn'>
						<span class="input-group-text ems-input-label ">断路器扫码</span> <input
							type="text" id="breakerBarcode" class="form-control note_large" >
							
					</div>
				 </div>	
				 </form> -->
				<div class="col-sm-3 col-compact">	
					<div class="input-group">
					    <span class="input-group-text ems-input-label" id='sntitle1'>气箱1</span> 
					     <input type='hidden' id='productsn1' " >
						<button id="snId1" class='form-control btn btn-primary' type="button" ><label id='snSpan1'></label></button>	
						 
					</div>
					</div>
					<!-- <div class="col-sm-3 col-compact">	
					<div class="input-group">
					    <span class="input-group-text ems-input-label" id='sntitle2'>气箱2</span> 
					    <input type='hidden' id='productsn2'>
						<button id="snId2" class='form-control btn btn-primary' ><label id='snSpan2'></label></button>	
						
					</div>
					</div>
					<div class="col-sm-3 col-compact">	
					<div class="input-group">
					    <span class="input-group-text ems-input-label" id='sntitle3'>气箱3</span> 
					    <input type='hidden' id='productsn3'>
						<button id="snId3" class='form-control btn btn-primary' ><label id='snSpan3'></label></button>	
						
					</div>
				</div> -->
				<!-- <div class="col-sm-3 col-compact">	
				<div class="input-group">
					    <span class="input-group-text ems-input-label" >断路器1</span> 
					     <input type='hidden' id='breakersn1'>
						<label id='breakerSpan1' class='form-control  note_large' ></label>		
						
					</div>
					</div> -->
				
				
                 <div id="otherPictureDialog" class="hide" ></div>
                 <div id="GGDialog" class="hide" ></div>
                 <div id="BWLDialog" class="hide" ></div>
 
            </div>



			
			<div>&nbsp;</div>
		<!-- 	<div class="accordion-inner  row">
			  
				 
				<div class="col-sm-3 col-compact">	
					
					<div class="col-sm-3 col-compact">	
					<div class="input-group">
					    <span class="input-group-text ems-input-label" >断路器2</span> 
					     <input type='hidden' id='breakersn2'>
						<label id='breakerSpan2' class='form-control  note_large' ></label>		
						
					</div>
					</div>
					<div class="col-sm-3 col-compact">	
					<div class="input-group">
					    <span class="input-group-text ems-input-label" >断路器3</span> 
					     <input type='hidden' id='breakersn3'>
						<label id='breakerSpan3' class='form-control  note_large' ></label>		
						
					</div>
					</div>
					<div class="col-sm-3 col-compact">	
					<div class="input-group">
					    <span class="input-group-text ems-input-label" >断路器4</span> 
					     <input type='hidden' id='breakersn4'>
						<label id='breakerSpan4' class='form-control  note_large' ></label>		
						
					</div>
					</div>
 
            </div>
			<div>&nbsp;</div> -->
			<div class="accordion-inner  row">
			    
					<div class="col-sm-5 col-compact">	
					<div class="input-group">
							   
							   <span class="input-group-text ems-input-label">物料扫码</span> 
							   <input
								type="text" id="barScan" class="form-control note_large"  
								placeholder="" >
						    </div>
						 </div> 
						 <div class="col-sm-7 col-compact">	
					<div class="input-group">
							   <span >&nbsp;&nbsp;</span> 
							   <span class="input-group-text ems-input-label">项目名称</span> 
							   <input
								type="text" id="customerId" class="form-control note_large"  
								placeholder="" >
						    </div>
						 </div>     
            </div>
            <div>&nbsp;</div>
			<div class="accordion-inner  row">
			   <div class="col-sm-4 col-compact">
				   <div class="input-group ">
						      <span class="input-group-text ems-input-label">当前工位</span> 
						  
						       <select id="wkMacaddrId"   class="form-control note_large">
						   
						      <c:forEach var="wk" items="${wks}" >
						       
						         <c:if test="${wk.macAddr ==clientMacAddr+''}">
						            <option value="${wk.macAddr}" selected>${wk.nameCn}</option>
						         </c:if> 
						         <c:if test="${wk.macAddr !=clientMacAddr+''}">
						            <option value="${wk.macAddr}">${wk.nameCn}</option>
						         </c:if> 
						         
						      </c:forEach>
						      
						   </select>
						    <span id='refreshStationBtn' class="input-group-text ems-input-label  glyphicon glyphicon-refresh ems-label-do" >刷新</span>
						   <span >&nbsp;&nbsp;</span> 
							  <!--  <span class="glyphicon glyphicon-refresh input-group-text  ems-label-do">刷新</span> -->
						      
					</div>
					
					
				 </div>	
				  <div class="col-sm-2 col-compact">
				       
				   <div class="input-group">
				        
						  <span class="input-group-text  ">当前载具</span> <input
							type="text" id="platformId" class="form-control note_large"   value="${platformCode}" > 
							<span id='returnPlatformBtn'  class="glyphicon glyphicon-log-out input-group-text ems-label-cancel" style="display:none"> 退回</span>
							
					</div>
				   </div>
				   
				   <div class="col-sm-2 col-compact" style="display:none;"> 
					<div class="input-group ">
						      <span class="input-group-text ems-input-label">下一工序</span> 
						       <select id="nextSeqId"   class="form-control ">
						       <option value="-1" selected></option>
						      <c:forEach var="seq" items="${seqs}" >
						          <option value="${seq.code}">${seq.nameCn}</option>
						      </c:forEach>
						      
						   </select>
						  
					</div>
					</div>
					<div class="col-sm-4 col-compact nowrap">
					     <div class="input-group nowrap">
					       <button class="btn btn-success" id='confirmBtn'>
							     <span class="glyphicon glyphicon-ok"></span><b>安装完成</b>
						         </button>
						       <span >&nbsp;&nbsp;</span> 
						     <button class="btn btn-warning" id='cancelBtn' >&nbsp;&nbsp;
							     <span class="glyphicon glyphicon-remove"></span><b>取消安装</b>
						         </button>  
						         
						          <span >&nbsp;&nbsp;</span> 
						     <!-- <button class="btn btn-danger" id='resetStationBtn'>&nbsp;&nbsp;
							     <b>站位报警复位</b>
						         </button>     --> 
						  
			           </div>
					</div>
			    
			</div>
			
			
			
			<div>&nbsp;</div>
			<div class="accordion-inner  row">	
			        <%-- <div class="col-sm-4 col-compact" > 
					<div class="input-group">
						 <button class="btn btn-primary glyphicon glyphicon-log-in" id='askDQSPlatformBtn'>
							<i></i> 呼叫DQS空托盘
						</button>
						<label id="longPlatformNumTxt" class='notice'>可用:${longPlatformInDuiduo}</label>
						 <button class="btn btn-primary glyphicon glyphicon-log-in" id='askDQCPlatformBtn'>
							<i></i> 呼叫DQC空托盘
						</button>
						<label id="shortPlatformNumTxt" class='notice'>可用:${shortPlatformInDuiduo}</label>
					 </div>	
					</div> --%>    
					<div class="col-sm-4 col-compact" > 
					<div class="input-group">
					    <button class="btn btn-success" id='qaBtn'>
							     <span class="glyphicon glyphicon-paperclip"/><b>过程检验</b>
						   </button>
						 &nbsp;&nbsp;
					    <button class="btn btn-info" id='readSCSMBtn'>
							<i></i> 生产说明
						</button>  
						&nbsp;&nbsp;
						<button class="btn btn-info" id='readGongyiBtn'>
							<i></i> 工艺文件
						</button> 
						&nbsp;&nbsp;
						<button class="btn btn-info" id='readFirstCircuitBtn'>
							<i></i> 一次系统图
						</button> 
						&nbsp;&nbsp;
						<!-- <button class="btn btn-info" id='readGGBtn'>
							<i></i> 更改通知
						</button>  -->
						<!-- &nbsp;&nbsp;
						<button class="btn btn-info" id='readOtherBtn'>
							<i></i> 所有图文...
						</button>  -->
						<!--  &nbsp; 
					   <button class="btn btn-danger" id='repairBtn'>
								     <span class="glyphicon glyphicon-danger"/><b>返修下线</b>
							         </button> -->
						&nbsp;
						<button class="btn btn-info" id='readHistoryBtn'>
							<i></i> 加工历史
						</button>
						&nbsp;
						<button class="btn btn-info" id='readGuideBtn'>
							<i></i> 作业指导书
						</button> 
						
						
					 </div>	
					</div>
					
					<div class="col-8" >
					<div class="accordion-inner  row"> 
						<div class="col-2" >
							<select class="form-select" id="gunCode">
							  <option selected>扭矩枪选择</option>
				         	    <c:forEach var="item" items="${gunCodes}">
				         	      <option value="${item.code}">${item.nameCn}</option>
				         	    </c:forEach>
							</select>
						</div>
						
						<div class="col-2" >
							<button class="btn btn-info" id='confirmGuntn'>
							<i></i> 确认扭矩枪
							</button>
						</div>
						
						<div class="col-2" >
							<button class="btn btn-info" id='confirmPset'>
							<i></i> 执行工序扭矩任务
							</button>
						</div>
					
					</div>
					</div>
			</div>
					
					
					
					
				
				
				
			</div><!-- end row -->
			 
			
			
			
			<!-- -new row -->
			<!-- <div class="accordion-inner  row ">
				
			     <div class="col-sm-12 col-compact">
					<div class="input-group">
					    <button class="btn btn-info" id='moveinBtn'>
							<span class="glyphicon glyphicon-indent-left"/><b>手工进站</b>
						</button>
						
						&nbsp;&nbsp;
						<button class="btn btn-info" id='moveoutBtn'>
							<span class="glyphicon glyphicon-indent-left"/><b>手工出站</b>
						</button>
						&nbsp;&nbsp;
					    <button class="btn btn-info" id='stationClearBtn'>
							<i></i> 解除手工操作
						</button>
						&nbsp;&nbsp;
					    <button class="btn btn-info" id='stationResetBtn'>
							<i></i> 站位复位
						</button> 
						&nbsp;&nbsp;
					    <button class="btn btn-info" id='rgvRequestBtn'>
							<i></i> 呼叫RGV到
						</button> 
					</div>
					
				</div>
				
				
			</div> -->
			<!-- end  row -->
        </div>
        </div>
        
		</div>
	</div>
	
	<div id="confirmMove_dialog"  class="hide clearfix form-actions" >
        <table width="90%"><tr>
               <td width="50%" align="center"><button id="confirmMoveBtn" class=" btn btn-sm btn-primary" >确定缺料报工</button></td>
               
               <td width="50%" align="center"><button id="cancelMoveBtn" class=" btn btn-sm" >取消报工</button></td>
               </tr>
         </table>
   </div>
   
   <div id="confirmReturn_dialog"  class="hide clearfix form-actions" >
        <table width="90%"><tr>
               <td width="50%" align="center"><button id="confirmReturnBtn" class=" btn btn-sm btn-primary" >确定退回空托盘</button></td>
               
               <td width="50%" align="center"><button id="cancelReturnBtn" class=" btn btn-sm" >取消</button></td>
               </tr>
         </table>
   </div>
	<p class='ems-inner-line'>&nbsp;</p>
	<p class='ems-small-dot-blue'></p>
<script>

$("#productSerialCodeId").keyup(function(event){
	  if(event.keyCode ==13){
		 //sn= $("#productSerialCodeId").val();
		 //sn=$.trim(sn);
		 sn=$("#productSerialCodeId").val().toUpperCase().trim();
		 $("#productSerialCodeId").val(sn);
		 //alert(sn);
	     //updateBomChecked(sbar);
		 reloadBomDataGrid();
		 getProduct();
		 $("#productSerialCodeId").val("");
		 
	  }
	});	
$("#platformId").keyup(function(event){
	  if(event.keyCode ==13){
		 
		 $("#asnId").focus();
	  }
	});
	

	
	
	
	
/* $("#exampleForm").on("submit", function(event) {
    event.preventDefault();
});


$("#breakerBarcode").keyup(function(event){
	  if(event.keyCode ==13){
		 event.preventDefault();
		 var barcode=$("#breakerBarcode").val().toUpperCase().trim();
		 var b1=$("#breakerSpan1").text();
		 var b2=$("#breakerSpan2").text();
		 var b3=$("#breakerSpan3").text();
		 var b4=$("#breakerSpan4").text();
		 console.log("b1="+b1 +","+b2+","+b3+","+b4);
		 if(barcode==b1){
			 $("#breakerSpan1").css("background-color", "#eee!important");
			 $("#breakerBarcode").val("");
			 return;
		 }
		 if(barcode==b2){
			 $("#breakerSpan2").css("background-color", "#eee!important");
			 $("#breakerBarcode").val("");
			 return;
		 }
		 if(barcode==b3){
			 $("#breakerSpan3").css("background-color", "#eee!important");
			 $("#breakerBarcode").val("");
			 return;
		 }
		 if(barcode==b4){
			 $("#breakerSpan4").css("background-color", "#eee!important");
			 $("#breakerBarcode").val("");
			 return;
		 }
		 
		 $("#breakerBarcode").val("");
		 Message.showNotify("该断路器编号不在配置物料",1000);
        
		 
	  }
	});	 */
$("#asnId").keyup(function(event){
	  if(event.keyCode ==13){
		 var asn= $("#asnId").val();
		 $("#bsnId").focus();
	  }
	});	
$("#bsnId").keyup(function(event){
	  if(event.keyCode ==13){
		 var bsn= $("#bsnId").val();
		 $("#csnId").focus();
	  }
	});		
	
	
 function reloadBomDataGrid(){
	    	     startIndex=1;
			dataTableList.jqGrid('setGridParam', { postData: {
          	    rowsPerPage:10
       	     }});  
      	   dataTableList.jqGrid("setGridParam", {
				url:"<%=request.getContextPath()%>/switch/getProductBomPageBySN.ef",
				postData: {
					serialCode:$("#productSerialCodeId").val(),
					wkMacaddr:$("#wkMacaddrId").val(),
					rowsPerPage:200},
			  datatype : "json",
   			   search : true,
   			   mtype : "post"
   		    }).trigger("reloadGrid");
     	    return false;
	     }
function getCurrentProductBom(){
	 
     startIndex=1;
     alert("sn:"+$("#currentsn").val());
  
dataTableList.jqGrid('setGridParam', { postData: {
 
	    rowsPerPage:10
    }});  
  
dataTableList.jqGrid("setGridParam", {
	url:"<%=request.getContextPath()%>/switch/getProductBomPageBySN.ef",
	postData: {
		serialCode:$("#productsn1").val(),
		wkMacaddr:$("#wkMacaddrId").val(),
		rowsPerPage:200},
  datatype : "json",
	   search : true,
	   mtype : "post"
   }).trigger("reloadGrid");
 return false;
}
 function getProduct(productSn){
	 
	 
	 var  formdata = new FormData();
	 
	// var productSn=$("#productsn1").val().trim();
	 
	 formdata.append("productSn",productSn);
	 
	 alert("productSn:"+productSn);
	 var actionUrl= "<%=request.getContextPath()%>/product/getFeatureByProductSn.ef";
     jQuery.ajax( {  
		type:"POST",
        url : actionUrl,  
        data : formdata , /*formdata,*/  
        user : "json",  
        cache : false,  
        processData : false,
        contentType : false,  
        error : function(e) {  				              
            alert("操作不成功！"+e);
        },  
        success : function(data) {
	        	data=JSON.parse(data);
	        
	      	if(data.resultCode.localeCompare("success")!=0){
	        		Message.showNotify(data.message,1000);
	        		
	        		$("#wbsId").val("");
	        		$("#productSerialId").val("");
	        		$("#sizeModelId").val("");
	        		$("#platformId").val("");
	        		$("#productNameCnId").val("");
	        		
	        	}else{
	        		//alert("get produt ok");
	        		$("#wbsId").val(data.simpleObject.planCode);
	        		//$("#productSerialId").val(data.simpleObject.productSerial);
	        		console.debug(data.simpleObject.productSerial);
	        		$("#productNameCnId").val(data.simpleObject.productSerial);
	        		if($("#snSpan1").text()==''){
	        			$("#snSpan1").text(productSn+"/"+data.simpleObject.combineType);
	        			$("#productsn1").val(productSn);
	        		}else{
	        			if($("#snSpan2").text()==''){
		        			$("#snSpan2").text(productSn+"/"+data.simpleObject.combineType);
		        			$("#productsn2").val(productSn);
	        			}else{
	        				if($("#snSpan3").text()==''){
			        			$("#snSpan3").text(productSn+"/"+data.simpleObject.combineType);
			        			$("#productsn3").val(productSn);
	        				}
	        			}
	        		}
	        		if(data.simpleObject.platformId>0){
	        		    $("#platformId").val(data.simpleObject.platformId);
	        		}else{
	        			$("#platformId").val("");
	        		}
	        	  /*  data.simpleObject.forEach(function(item,index){
	        			//alert(item.id + ","+item.code);
	        			if(item.code=="ZRM033"){
	        				$("#productSerialId").val(item.textValue);
	        			}
	        			if(item.code=="ZRM001"){
	        				//alert(item.textValue);
	        				$("#sizeModelId").val(item.textValue);
	        			}
	        			if(item.code=="ZRM062"){
	        				//alert(item.textValue);
	        				$("#sizeModelId").val($("#sizeModelId").val()+"/"+item.textValue);
	        			}
	        		}); */
	        		//var list=JSON.parse(data.simpleObject[0].id);
	        		//alert(data.simpleObject[0].id);
	        		//showNotify();
	        	   
	         } 
        	
        }/*end sucess **/  
       });/**end ajax **/   
    
}


$("#barScan").keyup(function(event){
	//alert("event:"+event.keyCode);
			  if(event.keyCode ==13){
				  event.preventDefault(); 
				 sbar= $("#barScan").val();
				 sbar=$.trim(sbar);
			     updateBomChecked(sbar);
			     updateNoscanBom();
			  }
			});	

function updateBomChecked(sbar){
	var selected=false;
	$("#grid-table").find("tbody tr").not(".jqgfirstrow").each(function (i) {
        var mcode = $(this).find('[aria-describedby="grid-table_materialNo"]').text();
        //alert(mcode);
            if (mcode == sbar) {
                selected=true;
                $(this).find('[aria-describedby="grid-table_scanbar"]').text(sbar);
                
                var spn="<span class='green glyphicon glyphicon-ok' ></span>";
                $(this).find('[aria-describedby="grid-table_scandiv"]').html(spn);
            }      
    });
	if(selected==false){
		
		Message.showNotify("该物料不在BOM清单",1000);
	}
	if(selected==true){
		$("#barScan").val("");
	}
}



function updateNoscanBom(){
	var selected=false;
	$("#grid-table").find("tbody tr").not(".jqgfirstrow").each(function (i) {
        var mcodename = $(this).find('[aria-describedby="grid-table_materialDescription"]').text();
      //  alert(mcodename);
            if (mcodename.includes('螺')||mcodename.includes('弹垫')||mcodename.includes('润滑脂')) {
                selected=true;
                $(this).find('[aria-describedby="grid-table_scanbar"]').text(sbar);
                
                var spn="<span class='green glyphicon glyphicon-ok' ></span>";
                $(this).find('[aria-describedby="grid-table_scandiv"]').html(spn);
            }      
    });

}

var leakDialog;
function leakConfirm(){
	
	    leakDialog = $( "#confirmMove_dialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: "缺料报工确认",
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

$("#confirmMoveBtn").click(function(){
	$("#confirmMoveBtn").attr("disabled",true);
	
	readyInshortBom();
	
	confirmSubmit();
	leakDialog.dialog('close');
});

$("#cancelMoveBtn").click(function(){
	
	leakDialog.dialog('close');
	
});


/****confirm return  empty ***/
 var returnEmptyDialog;
 
 
 $("#returnPlatformBtn").click(function (){
	   returnPlatformDialog();
	    return  false;
 })  ;
 

 function returnPlatform(){
	   var  formdata = new FormData();
		
		formdata.append("wkmacAddr",$('#wkMacaddrId').val());
		  
   var actionUrl= "<%=request.getContextPath()%>/plc/addMoveEmptyPlatform.ef";
      jQuery.ajax( {  
			type:"POST",
	        url : actionUrl,  
	        data : formdata , /*formdata,*/  
	        user : "json",  
	        cache : false,  
	        processData : false,
	        contentType : false,  
	        error : function(e) {  				              
	            alert("操作不成功！"+e);
	        },  
	        success : function(data) {
		        	data=JSON.parse(data);
		        	if(data.resultCode.localeCompare("success")!=0){
		        		Message.showWarning(data.message,1000);
		        	}else{
		        		Message.showNotify(data.message,1000);
		         }  
	        	
	        }/*end sucess **/  
	    });/**end ajax **/  
 }

function returnPlatformDialog(){
	
	    returnEmptyDialog = $( "#confirmReturn_dialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: "将工位的空托盘退回堆垛",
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
   $("#confirmReturnBtn").attr("disabled",false);

	
}

$("#confirmReturnBtn").click(function(){
	$("#confirmReturnBtn").attr("disabled",true);
	returnPlatform();
	returnEmptyDialog.dialog('close');
});

$("#cancelReturnBtn").click(function(){
	
	returnEmptyDialog.dialog('close');
	
});
/****end confirm return  empty ***/

$(function(){
			 
			 
			 $("#moveinBtn").on("touchstart",function(e){
				 sendManualOpertation("MOVEIN");
				 e.preventDefault();
			 });
			 $("#moveinBtn").on("touchend",function(e){
				 sendManualOpertation("STATIONCLEAR");
				 e.preventDefault();
			 });
			 
			 $("#moveoutBtn").on("touchstart",function(e){
				 sendManualOpertation("MOVEOUT");
				 e.preventDefault();
			 });
			 $("#moveoutBtn").on("touchend",function(e){
				 sendManualOpertation("STATIONCLEAR");
				 e.preventDefault();
			 });
			 $("#stationResetBtn").click(function(){
				 sendManualOpertation("STATIONRESET");
			 });
			 $("#stationClearBtn").click(function(){
				 sendManualOpertation("STATIONCLEAR");
			 });
			 $("#rgvRequestBtn").click(function(){
				 sendManualOpertation("RGVREQUEST");
			 });
			 
		 }) ; 
		 function sendManualOpertation(commandData){
			 var  formdata = new FormData();
				formdata.append("commandData",commandData);
				formdata.append("wkmacAddr",$('#wkMacaddrId').val());
	    		
				
              var actionUrl= "<%=request.getContextPath()%>/plc/sendStationManualCommand.ef";
                 jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function(e) {  				              
			            alert("操作不成功！"+e);
			        },  
			        success : function(data) {
				        	data=JSON.parse(data);
				        	if(data.resultCode.localeCompare("success")!=0){
				        		Message.showNotify(data.message,1000);
				        	}else{
				        		showNotify();
				        	   
				         }  
			        	
			        }/*end sucess **/  
			    });/**end ajax **/   
           }/**end sendManualOpertation**/
		 
		</script>
		<script>
		
		$("#refreshStationBtn").click(function(){
			getPlatform();
			//getProduct();
		});
	 function getPlatform(){
		 $("#breakerSpan1").css("background-color", "#ffffff");
    	     $("#breakerSpan2").css("background-color", "#ffffff");
    	 $("#breakerSpan3").css("background-color", "#ffffff");
    	 $("#breakerSpan4").css("background-color", "#ffffff");
    	 
    	 $("#breakerSpan1").text("");
    	 $("#breakerSpan2").text("");
    	 $("#breakerSpan3").text("");
    	 $("#breakerSpan4").text("");
		 var  formdata = new FormData();
			
			formdata.append("wkmacAddr",$('#wkMacaddrId').val());
    		
			
          var actionUrl= "<%=request.getContextPath()%>/plc/getPlatformbyMac.ef";
             jQuery.ajax( {  
				type:"POST",
		        url : actionUrl,  
		        data : formdata , /*formdata,*/  
		        user : "json",  
		        cache : false,  
		        processData : false,
		        contentType : false,  
		        error : function(e) {  				              
		            alert("操作不成功！"+e);
		        },  
		        success : function(data) {
			        	data=JSON.parse(data);
			        	if(data.resultCode.localeCompare("success")!=0){
			        		Message.showNotify(data.message,1000);
			        		//alert("1="+data.retObject.platformCode);
			        	}else{
			        		//alert("2="+data.retObject.platformCode);
			        		//showNotify();
			        		$("#longPlatformNumTxt").text("可用:"+data.retObject.longPlatformInDuiduo);
			        		$("#shortPlatformNumTxt").text("可用:"+data.retObject.shortPlatformInDuiduo);
			        		    
			        		$("#platformId").val(data.retObject.platformCode);
			        		if(data.retObject.productSns!=null){
			        		    
			        		    $("#snSpan1").text(data.retObject. productInfos[0]);
			        		    $("#productsn1").val(data.retObject.productSns[0]);
			        		    $("#snSpan2").text(data.retObject.productInfos[1]);
			        		    $("#productsn2").val(data.retObject. productSns[1]);
			        		    $("#snSpan3").text(data.retObject.productInfos[2]);
			        		    $("#productsn3").val(data.retObject. productSns[2]);
			        		    
			        		    $("#breakersn1").val(data.retObject. breakersns[0]);
			        		    $("#breakersn2").val(data.retObject. breakersns[1]);
			        		    $("#breakersn3").val(data.retObject. breakersns[2]);
			        		    $("#breakersn4").val(data.retObject. breakersns[3]);
			        		    
			        		    $("#breakerSpan1").text(data.retObject. breakersns[0]);
			        		    $("#breakerSpan2").text(data.retObject. breakersns[1]);
			        		    $("#breakerSpan3").text(data.retObject. breakersns[2]);
			        		    $("#breakerSpan4").text(data.retObject. breakersns[3]);
			        		    $("#productNameCnId").val(data.retObject.category);
			        		    
			        		    $("#customerId").val(data.retObject.customer)
			        		    reloadNextseq(data.retObject.seqs);
			        		    getProduct(data.retObject.productSns[0]);
			        		    if(data.retObject.platformCode>0){
			        		    	   
			        		       //reloadBomDataGrid();
			        		       //getProduct();
			        		    }
			        		}else{
			        			
			        			$("#productSerialCodeId").val("");
			        			$("#wbsId").val("");
			        			$("#productNameCnId").val("");
			        			dataTableList.jqGrid('clearGridData');  
			        		}
			        	   
			         }  
		        	
		        }/*end sucess **/  
		    });/**end ajax **/   
       }/**end getPlatform**/
       
 $("#snId1").click(function(){
	       $("#currentindex").val(1);
           startSn1();
});
function    reloadNextseq(seqs){
	  $("#nextSeqId").empty();
	 
	  $("#nextSeqId").append("<option value='-1' selected></option>");
	  if(seqs==null)return;
	  for(var i=0;i<seqs.length;i++){
		  $("#nextSeqId").append("<option value='"+seqs[i].code+"'>"+seqs[i].nameCn+"</option>");
	  }
}  
function startSn1(){
       // $("#snId1").css("color","#ff0000");
       // $("#snId1").css("border-width","#2px");
        
        $("#snSpan1").css("border-width","#2px");
        $("#snSpan1").css("border-color","#ff0000");
        $("#sntitle2").css('color','#000000');
        $("#sntitle3").css('color','#000000');
        $("#sntitle1").css('color','#ff0000');
        $("#currentsn").val($("#productsn1").val());
        getCurrentProductBom();
     
}

$("#snId2").click(function(){
	$("#currentindex").val(2);
      startSn2();
});
function startSn2(){
	$("#snId2").css("color","#ff0000");
	$("#snId2").css("border-width","#2px");
	$("#sntitle1").css('color','#000000');
	$("#sntitle3").css('color','#000000');
	$("#sntitle2").css('color','#ff0000');
	$("#currentsn").val($("#productsn2").val());
	getCurrentProductBom();

}
$("#snId3").click(function(){
	$("#currentindex").val(3);
  startSn3();
});
function startSn3(){
	$("#snId3").css("color","#ff0000");
	$("#snId3").css("border-width","#2px");
	$("#sntitle1").css('color','#000000');
	$("#sntitle2").css('color','#000000');
	$("#sntitle3").css('color','#ff0000');
	$("#currentsn").val($("#productsn3").val());
	getCurrentProductBom();

}
$("#deleteSn1").click(function(){
        deleteSn1();
});
function deleteSn1(){
        $("#snSpan1").css("border-width","#2px");
    //$("#snSpan1").css("border-color","#ff0000");
    $("#sntitle2").css('color','#000000');
    $("#sntitle3").css('color','#000000');
    $("#sntitle1").css('color','#000000');
    $("#currentsn").val("");
    $("#snSpan1").text("");
    getCurrentProductBom();
}
$("#deleteSn2").click(function(){
    deleteSn2();
});
function deleteSn2(){
    
  $("#snSpan2").css("border-width","#2px");

 $("#sntitle2").css('color','#000000');
 $("#sntitle3").css('color','#000000');
 $("#sntitle1").css('color','#000000');
 $("#currentsn").val("");
 $("#snSpan2").text("");
 getCurrentProductBom();
}
$("#deleteSn3").click(function(){
     deleteSn3();
});
function deleteSn3(){
 
	$("#snSpan3").css("border-width","#2px");
	
	$("#sntitle2").css('color','#000000');
	$("#sntitle3").css('color','#000000');
	$("#sntitle1").css('color','#000000');
	$("#currentsn").val("");
	$("#snSpan3").text("");
	getCurrentProductBom();
}

$("#deleteBreakerSn1").click(function(){
	deleteBreakerSn1();
	});
function deleteBreakerSn1(){
    $("#breakerSpan1").text("");
    $("breakersn1").val("");

}
$("#deleteBreakerSn2").click(function(){
	deleteBreakerSn2();
});
function deleteBreakerSn2(){

	 $("#breakerSpan2").text("");
	 $("breakersn2").val("");
}
$("#deleteBreakerSn3").click(function(){
	deleteBreakerSn3();
});
function deleteBreakerSn3(){

	 $("#breakerSpan3").text("");
	  $("breakersn3").val("");
}
	</script>
	
	<script>
	   $("#askDQSPlatformBtn").click(function (){
		    askPlatform(2);
		    return  false;
	   })  ;
	   
	   $("#askDQCPlatformBtn").click(function (){
		    askPlatform(1);
		    return  false;
	   }) ;
	   function askPlatform(platformType){
		   var  formdata = new FormData();
			
			formdata.append("wkmacAddr",$('#wkMacaddrId').val());
   		    formdata.append("platformType",platformType);
			
         var actionUrl= "<%=request.getContextPath()%>/plc/getDQSPlatform.ef";
            jQuery.ajax( {  
				type:"POST",
		        url : actionUrl,  
		        data : formdata , /*formdata,*/  
		        user : "json",  
		        cache : false,  
		        processData : false,
		        contentType : false,  
		        error : function(e) {  				              
		            alert("操作不成功！"+e);
		        },  
		        success : function(data) {
			        	data=JSON.parse(data);
			        	if(data.resultCode.localeCompare("success")!=0){
			        		Message.showWarning(data.message,1000);
			        	}else{
			        		Message.showNotify(data.message,1000);
			         }  
		        	
		        }/*end sucess **/  
		    });/**end ajax **/  
	   }
	</script>
	
	<script>
        $(document).ready(function(){
            
            $("#exampleForm").on("submit", function(event) {
                event.preventDefault();
            });

           
            $("#breakerBarcode").on("keypress", function(event){
                if(event.which === 13){
                    event.preventDefault(); 
                    var barcode = $("#breakerBarcode").val().toUpperCase().trim();
                    var b1 = $("#breakerSpan1").text();
                    var b2 = $("#breakerSpan2").text();
                    var b3 = $("#breakerSpan3").text();
                    var b4 = $("#breakerSpan4").text();
                    console.log("b1=" + b1 + "," + b2 + "," + b3 + "," + b4);
                    if(barcode == b1){
                        $("#breakerSpan1").css("background-color", "#eee!important");
                        $("#breakerBarcode").val("");
                        return false;
                    }
                    if(barcode == b2){
                        $("#breakerSpan2").css("background-color", "#eee!important");
                        $("#breakerBarcode").val("");
                        return false;
                    }
                    if(barcode == b3){
                        $("#breakerSpan3").css("background-color", "#eee!important");
                        $("#breakerBarcode").val("");
                        return false;
                    }
                    if(barcode == b4){
                        $("#breakerSpan4").css("background-color", "#eee!important");
                        $("#breakerBarcode").val("");
                        return false;
                    }

                    $("#breakerBarcode").val("");
                    Message.showNotify("该断路器编号不在配置物料",1000);
                    return false; 
                }
            });
        });
    </script>
<script type="text/javascript">
function convertNumberToChinese(number) {
    // 定义一个数字到中文工位名称的映射表
    var chineseMap = {
        21: "气箱上线21",
        22: "开关安装22",
        23: "开关安装23",
        24: "机构安装24",
        25: "机构安装25",
        26: "铜排安装26",
        27: "铜排安装27",
        30: "下线30"
    };
    
    // 返回对应的中文工位名称，如果没有匹配则返回原始数字
    return chineseMap[number] || number;
}

$("#confirmGuntn").click(function(event) {
    // 阻止表单的默认提交行为
    event.preventDefault();

    openGunDialog();
	
});


function openGunDialog(){
	gunCode = $("#gunCode").val();
	console.log(gunCode);
	if(gunCode =='')return;
	productSn = $("#productsn1").val();
	seqaddr = $("#wkMacaddrId").val();	
	if(productSn=='' || seqaddr == ''){
		return;
	}
	
	titleText="扭矩枪任务界面";
	otherPictureDialog = $( "#otherPictureDialog" ).removeClass('hide').dialog({
		modal: true,		
		autoOpen:true,
		title: titleText,
		title_html: true,
		closeOnEscape:true, /**esc key for exit **/
		closeText: '<spring:message code='Button.quit'/>',
		maxHeight: 600,maxWidth:1000,minHeight:400,minWidth:800,
		buttons: [ 
			
			{
				text: "<spring:message code='Button.Close'/>",
				"class" : "btn btn-primary btn-xs",
				click: function() {
					
					otherPictureDialog.dialog('close');
				} 
			}
		],
		close: function(event, ui){
			
		}
	   
	}); 
	
	 $( "#otherPictureDialog" ).load('<%=request.getContextPath()%>/torque/confirmGun.ef',{gunCode:gunCode,productsn:productSn,seqaddr:seqaddr}, function(){
		 	

	        // 确保macAddrTxt元素存在
	        var macAddrElement = document.getElementById('macAddrTxt');
	        if (macAddrElement) {
	            var macAddrValue = macAddrElement.value; // 获取原始数值
	            console.log("macAddrValue is: " + macAddrValue);

	            if (!isNaN(macAddrValue)) {
	                var macAddrChinese = convertNumberToChinese(parseInt(macAddrValue));
	                macAddrElement.value = macAddrChinese; // 设置为中文
	            } else {
	                console.log("macAddrValue is not a valid number");
	            }
	        } else {
	            console.error("Element with id 'macAddrTxt' not found");
	        }	 
	 });
   $(".ui-dialog-title").addClass("ems-edit-dialog-title"); 
 
	
}

$("#confirmPset").click(function(event) {
    // 阻止表单的默认提交行为
    var button = document.getElementById('confirmPset');
        
        // 禁用按钮
        button.disabled = true;
    openPsetDialog();
	
});
function openPsetDialog(){

	productSn = $("#productsn1").val();
	var wbs =	$("#wbsId").val();
	seqaddr = $("#wkMacaddrId").val();	
	if(productSn=='' || seqaddr == ''){
		//return;
	}
	
 var  formdata = new FormData();
	 
	 formdata.append("productSn",productSn);
	 formdata.append("seqaddr",seqaddr);
	 formdata.append("wbs",wbs);
	
	 var actionUrl= "<%=request.getContextPath()%>/torque/confirmPset.ef";
     jQuery.ajax( {  
		type:"POST",
        url : actionUrl,  
        data : formdata , /*formdata,*/  
        user : "json",  
        cache : false,  
        processData : false,
        contentType : false,  
        error : function(e) {  				              
            alert("操作不成功！"+e);
        },  
        success : function(data) {
	        	data=JSON.parse(data);
	        
	      	if(data.resultCode.localeCompare("success")!=0){
	        		Message.showNotify(data.message,1000);
	      	        		
	        	}else{
	        		//alert("get produt ok");	   
	         } 
        	
        } 
       });  
	
	
	
}



</script>
	
	