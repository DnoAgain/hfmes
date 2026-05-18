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
       
      
    
    </style>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery-barcode.min.js"></script>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery.PrintArea.js"></script>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/external/json/json2.js"></script>

</head>


<script type="text/javascript"> 
$(function() {  
	$("#productSerialCodeId").focus();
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
                	   
                	     
                	    var bomcheck=validateBomList();
                	    console.log("validate bomcheck="+bomcheck);
                	  if(bomcheck==false){
                		  leakConfirm();
                		  
                	  }else{
                		  confirmSubmit(); 
                	  }
                	  
                	    
	             });/**end click **/
                  
              });
              
   function  validateJizhuSN(){
		 var asn=$("#asnId").val();
	     var bsn=$("#bsnId").val();
	   	 var csn=$("#csnId").val();
	   	if(asn!=null && bsn!=null && asn!=''){
		      if(asn==bsn ){
	         	     return false;
	         }
	    }
	    if(asn!=null && csn!=null && asn!=''){
	        if(asn==csn ){
	    	       return false;
	       }
	    }
	 
	 if(bsn!=null && csn!=null && bsn!=''){
	        	  if(bsn==csn ){
	  	           	return false;
	           }
	  }
	   return  true;
	  	     
   }
   
   function  validateJueyuanSN(){
		 var asn=$("#jasnId").val();
	     var bsn=$("#jbsnId").val();
	   	 var csn=$("#jcsnId").val();
	   	if(asn!=null && bsn!=null && asn!=''){
		      if(asn==bsn ){
	         	     return false;
	         }
	    }
	    if(asn!=null && csn!=null && asn!=''){
	        if(asn==csn ){
	    	       return false;
	       }
	    }
	 
	 if(bsn!=null && csn!=null && bsn!=''){
	        	  if(bsn==csn ){
	  	           	return false;
	           }
	  }
	   return  true;
	  	     
 }
              
   function showNotify(){
            		 Message.showNotify("已经确认完成",1000);
            	} 
   function confirmSubmit(){
	        console.log("confirm submit");
	        
	        
	        
	        var  formdata = new FormData();
	        formdata.append("sn",$("#productSerialCodeId").val());
			
			   
		     
			/***add scan **/
			$("#grid-table").find("tbody tr").not(".jqgfirstrow").each(function (i) {
              var scanbar = $(this).find('[aria-describedby="grid-table_scanbar"]').text();
              scanbar=$.trim(scanbar);
               if (scanbar!="") {
            	     formdata.append("scanbar",scanbar);
               }      
            });
			/***end scan **/

            
            var actionUrl= "<%=request.getContextPath()%>/process/confirmInsulatingAssemble.ef";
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
				        		$("#grid-table").trigger("reloadGrid");
				        		$("#wbsId").val("");
				        		$('#productSerialCodeId').val("");
			  			    $('#productSerialCodeId').focus();
				         } /**end return ok*/ 
			         }/**end success**/
			        }); /**end ajax**/
			        
   }  
   $(function() {  
 	  $("#cancelBtn").click(function() {
       
 		 cancelAssemble();
       
				 
          });
    });
   function cancelAssemble(){
     	var platform=$("#platformId").val();
     	var regp=new RegExp("^[1-2][0-9]{3}$");
        if(regp.test(platform)){
         	//Message.showWarning("托盘号正确"+platform,1000);
        }else{
           	Message.showWarning("托盘号只能是以1,2开头的四位数字"+platform,1000);
           	return;
        }
        if($('#productSerialCodeId').val().trim()==''){
          	Message.showWarning("没有产品SN",1000);
        	    return;
        }
      
       var  formdata = new FormData();
       formdata.append("platformCode",$("#platformId").val());
		formdata.append("code",$('#productSerialCodeId').val().toUpperCase().trim());
		formdata.append("wkmacAddr",$('#wkMacaddrId').val());
		

       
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
  $(function() {  
            	  $("#cancelBtn").click(function() {
            		  cancelStartInstall(); 
  	               });
               });
              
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
	$("input[id^='shortbtn_']").each(function(){
		
		  
		  checkid= this.id;
		  if( $("#"+checkid).is(':checked')){
				
				checkid= checkid.substr(9);
				formdata.append("shortBomId",checkid);
		 }else{
			   checkid= checkid.substr(9);
			   
			   formdata.append("noshortBomId",checkid);
		 }
		 
		 
		
	});
	
	saveInshortBom(formdata);
 }
  function saveInshortBom(formdata){
	 var actionUrl= "<%=request.getContextPath()%>/work/saveInshortBom.ef";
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
  
 

</script>

						


<div class="accordion" id="accordion-parent">
	<div class="accordion-group">

		<!-- <div class="accordion-heading row">
			<a class="accordion-toggle" data-toggle="collapse"
				data-parent="#accordion-parent" href="#status-according">产品加工：</a>
				
		</div>
		<p class='ems-small-dot-blue'></p> -->

		    <div>&nbsp;</div>
			<div class="accordion-inner  row">
			   <div class="col-sm-4 col-compact">
					<div class="input-group">
					    
						<span class="input-group-text ems-input-label ">气箱扫码</span> <input
							type="text" id="productSerialCodeId" class="form-control note_large" >
							
					</div>
				 </div>	
				 
				 <div class="col-sm-4 col-compact">
					<div class="input-group">
					    
						<span class="input-group-text ems-input-label ">WBS</span> <input
							type="text" id="wbsId" class="form-control note_large" readonly>
							
					</div>
				 </div>	
				 <div class="col-sm-4 col-compact">
					<div class="input-group">
					    
						<span class="input-group-text ems-input-label ">产品大类</span> <input
							type="text" id="productNameCnId" class="form-control note_large"  readonly>
							
					</div>
				 </div>
 
            </div><!-- end row -->
            
			
			
 
            </div><!-- end row -->
            <div>&nbsp;</div>
            
			<div>&nbsp;</div>
			<div class="accordion-inner  row">
			   <div class="col-sm-4 col-compact">	
				            
							<div class="input-group note_large">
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
						   </div>
					</div>	   
			    <div class="col-sm-4 col-compact">	
				            
							<div class="input-group">
							   <span >&nbsp;&nbsp;</span> 
							   <span class="input-group-text ems-input-label">子物料扫码&nbsp;&nbsp;</span> 
							   <input
								type="text" id="barScan" class="form-control note_large"  
								placeholder="" >
						    </div>
				 
				 
			  </div>
			  <div class="col-sm-4 col-compact">
					     <div class="input-group">
					      <span >&nbsp;&nbsp;</span> 
					       <button class="btn btn-success" id='confirmBtn'>
							     <span class="glyphicon glyphicon-ok"></span><b>安装完成</b>
						         </button>
						       <span >&nbsp;&nbsp;</span> 
						     <button class="btn btn-warning" id='cancelBtn'>&nbsp;&nbsp;
							     <span class="glyphicon glyphicon-remove"></span><b>取消安装</b>
						         </button> 
						  
			           </div>
					</div>
			</div>
		</div>
	</div>
	<div>&nbsp;&nbsp;</div>
	<div id="confirmMove_dialog"  class="hide clearfix form-actions" >
        <table width="90%"><tr>
               <td width="50%" align="center"><button id="confirmMoveBtn" class=" btn btn-sm btn-primary" >确定缺料报工</button></td>
               
               <td width="50%" align="center"><button id="cancelMoveBtn" class=" btn btn-sm" >取消报工</button></td>
               </tr>
         </table>
   </div>
	<p class='ems-inner-line'>&nbsp;</p>
	<p class='ems-small-dot-blue'></p>
<script>

$("#productSerialCodeId").keyup(function(event){
	  if(event.keyCode ==13){
		 //sn=$("#productSerialCodeId").val().toUpperCase().trim();
		 //$("#productSerialCodeId").val(sn);
		 reloadBomDataGrid();
		 getProduct();
		 
		 
	  }
	});	
$("#platformId").keyup(function(event){
	  if(event.keyCode ==13){
		 
		 $("#asnId").focus();
	  }
	});

$("#breakerBarcode").keyup(function(event){
	  if(event.keyCode ==13){
		
		  $("#asnId").focus();
		 
	  }
	});	
$("#asnId").keyup(function(event){
	  if(event.keyCode ==13){
		
		 $("#bsnId").focus();
	  }
	});	

$("#bsnId").keyup(function(event){
	  if(event.keyCode ==13){
		 
		 $("#csnId").focus();
	  }
	});		
$("#csnId").keyup(function(event){
	  if(event.keyCode ==13){
		
		 $("#jasnId").focus();
	  }
	});	

$("#jasnId").keyup(function(event){
	  if(event.keyCode ==13){
		
		 $("#jbsnId").focus();
	  }
	});	

$("#jbsnId").keyup(function(event){
	  if(event.keyCode ==13){
		 
		 $("#jcsnId").focus();
	  }
	});		
$("#jcsnId").keyup(function(event){
	  if(event.keyCode ==13){
		
		 $("#barScan").focus();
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
  
dataTableList.jqGrid('setGridParam', { postData: {
 
	    rowsPerPage:10
    }});  
  
dataTableList.jqGrid("setGridParam", {
	url:"<%=request.getContextPath()%>/switch/getProductBomPageBySN.ef",
	postData: {
		serialCode:$("#currentsn").val(),
		wkMacaddr:$("#wkMacaddrId").val(),
		rowsPerPage:200},
  datatype : "json",
	   search : true,
	   mtype : "post"
   }).trigger("reloadGrid");
 return false;
}
 function getProduct(){
	 
	 var  formdata = new FormData();
	 
	 formdata.append("productSn",$("#productSerialCodeId").val());
	 var productSn=$("#productSerialCodeId").val().trim();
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
	        		
	        		console.debug(data.simpleObject.productSerial);
	        		$("#productNameCnId").val(data.simpleObject.productSerial);
	        		
	        		
	        	 
	        	   
	         } 
        	
        }/*end sucess **/  
       });/**end ajax **/   
    
}
$("#barScan").keyup(function(event){
			  if(event.keyCode ==13){
				 sbar= $("#barScan").val();
				 sbar=$.trim(sbar);
			     updateBomChecked(sbar);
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

</script>


<script>
		
		

	$("#deleteBreakerSn1").click(function(){
		     $("#asnId").val("");
		});
	
	$("#deleteBreakerSn2").click(function(){
		$("#bsnId").val("");
	});
	
	$("#deleteBreakerSn3").click(function(){
		$("#csnId").val("");
	});
	
	$("#deleteJSNSn1").click(function(){
	     $("#jasnId").val("");
	});

   $("#deleteJSNSn2").click(function(){
	$("#jbsnId").val("");
    });

   $("#deleteJSNSn3").click(function(){
	$("#jcsnId").val("");
    });

	</script>
	
	
	
	