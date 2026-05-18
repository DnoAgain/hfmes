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
      
      .hiddenCss{
          margin:0px;
          heigh:0px;
          width:0px;
          opacity:0;
      }
      
    
    </style>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery-barcode.min.js"></script>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery.PrintArea.js"></script>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/external/json/json2.js"></script>

</head>


<script type="text/javascript"> 
$(function() {         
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
 					    		$("#cabinetSerialId").val(data.retObject.serialTypeName);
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
              
   function showNotify(){
            		 Message.showNotify("已经确认完成",1000);
            	} 
   function confirmSubmit(){
	        console.log("confirm submit");
	        var  formdata = new FormData();
			formdata.append("code",$('#productSerialCodeId').val().toUpperCase().trim());
			
			formdata.append('productId',$('#productPlanCabinetId').val().trim());
			formdata.append("wkmacAddr",$('#wkMacaddrId').val());
		     
			/***add scan **/
			$("#grid-table").find("tbody tr").not(".jqgfirstrow").each(function (i) {
              var scanbar = $(this).find('[aria-describedby="grid-table_scanbar"]').text();
              scanbar=$.trim(scanbar);
               if (scanbar!="") {
            	     formdata.append("scanbar",scanbar);
               }      
            });
			/***end scan **/

            var actionUrl= "<%=request.getContextPath()%>/swprocess/confirmFirstInstall.ef";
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
				        		$('#platformCodeId').val("");
				        		$('#productSerialCodeId').val("");
					    		$("#cabinetSerialId").val("");
					    		$("#sizeModelId").val("");
					    		$("#capacityId").val("");
					    		$("#planCabinetId").val("");
					    		$('#planCodeId').val("");
			  				$('#secondCircuitId').val("");
			  			    $("#switchNoId").val("");
				         } /**end return ok*/ 
			         }/**end success**/
			        }); /**end ajax**/
			        
   }          
  
 

 
  
  
</script>

						
<script>
var readRfidTimerId;
$(function(){
	
	//getCabinetInfo();
	//  getBomList();
});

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




$(function(){
	$("#readHistoryBtn").click(function(){
		openHistoryWindow();
	});
});

function openHistoryWindow(){
	  s=$("#productSerialCodeId").val();
	  s=s.trim();
	  if(s=="")return;
	  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
		
		
		url="<%=request.getContextPath()%>/swprocess/swTrace.ef?sn="+s ;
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
</script>

<div class="accordion" id="accordion-parent">
	<div class="accordion-group">

		<%-- <div class="accordion-heading row">
			<a class="accordion-toggle" data-toggle="collapse"
				data-parent="#accordion-parent" href="#status-according">加工工序：</a>
				<label id="seqFlowDiv">${product.routeDesc}</label>
		</div>
		<p class='ems-small-dot-blue'></p> --%>

		<div id="status-according" class="accordion-body in collapse">
			<div class="accordion-inner  row">
			   <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label">SN</span> <input
							type="text" id="productSerialCodeId" class="form-control"
							placeholder="" value="${serialCode}">
							<input type="hidden" id="rowsId" value="0">
							<input type='hidden' id='testId' value='0'>
							<input type='hidden' id='finalResultId' value=''>
							<input type="hidden" id="lastSerialCode">
							<input type="hidden" id="lastplanDetailId">
							<input type="hidden" id="productPlanCabinetId" value="${product.id}">
							<input type="hidden" id="planCodeId">
							<input type="hidden" id="secondCircuitId">
					</div>
				</div>
				<div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label">WBS</span> <input
							type="text" id="wbsId" class="form-control" value="${product.wbs}"  readOnly="true">
					</div>
				</div>

				<div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label">产品系列</span> <input
							type="text" id="cabinetSerialId" class="form-control"  
							placeholder="" value="${product.serialTypeName}"  readOnly="true">	
					</div>
				</div>
				<div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label">额定电压/电流</span> <input
							type="text" id="sizeModelId" class="form-control"  
							placeholder="" value="${product.ratedVoltage}kV/${product.ratedCurrent}A"   readOnly="true" >
							 <input
							type="hidden" id="capacityId" >
					</div>
				</div>
				<div class="col-sm-2 col-compact">
				   <div class="input-group">
						<span class="input-group-text ems-input-label">柜号</span> <input
							type="text" id="switchNoId" class="form-control"  value="${product.switchNo}" readOnly="true">
					</div>
				</div>
				
                 <div id="otherPictureDialog" class="hide" ></div>
                 <div id="GGDialog" class="hide" ></div>
                 <div id="BWLDialog" class="hide" ></div>
				

				
				<!--打印区域 产品型号 计划单号-->
				
				<div class="div_dadcode" id="div_dadcode">
				<div id="barcodeTarget" class="div_code" ></div>
				<div class="div_code2" id="div_code2"></div>
                </div>
   
 
            </div>



			</div>
			<div>&nbsp;</div>
			<div class="accordion-inner  row">
			     
			     
				
				<%-- <div class="col-sm-2 col-compact">
					<div class="input-group">
						<span class="input-group-text ems-input-label">宽*深*高</span> <input
							type="text" id="remark1Id" class="form-control" placeholder="" value="${product.width}*${product.depth}*${product.height}" readOnly="true">
					</div>
				</div> --%> 
				<div class="col-sm-3 col-compact">
				   <div class="input-group">
						<span class="input-group-text ems-input-label">当前工位</span> 
						   <select id="wkMacaddrId">
						      <c:forEach var="wk" items="${wks}">
						         
						         <c:if test="${wk.macAddr ==clientmac}">
						            <option value="${wk.macAddr}" selected>${wk.nameCn}(${wk.code})</option>
						         </c:if>
						         <c:if test="${ !(wk.macAddr == clientmac) }">
						            <option value="${wk.macAddr}">${wk.nameCn}(${wk.code})</option>
						         </c:if>
						      </c:forEach>
						      
						   </select>&nbsp;
						   <!--  <button class="btn btn-info" id='refreshBtn'>
							  <span class="glyphicon glyphicon-ok"/><b>刷新</b>
						   </button>  -->
						   <button class="btn btn-info" id='traceInBtn'>
							<span class="glyphicon glyphicon-play"><b>确认产品</b></span>
						   </button> 
					</div>
					
				</div>
			    <div class="col-sm-9 col-compact" style="left:-35px;">
						
						
						<!-- <div class="col-sm-6 col-compact">
							<div class="input-group">
							   <span class="input-group-text ems-input-label">扫码</span> 
							   <input
								type="text" id="barScan" class="form-control"  
								placeholder="" >
								
						    </div>
						    
					    </div> -->
					    <div class="input-group">
					    &nbsp;&nbsp;
					    <button class="btn btn-success" id='downloadBtn'>
							     <span class="glyphicon glyphicon-download"/><b>下发数据到测试台</b>
						  </button>
						&nbsp;&nbsp;
						<button class="btn btn-primary" id='getQcBtn'>
							<span ><b>获取测试结果</b></span>
						</button> 
						
						&nbsp;&nbsp;
						<button class="btn btn-primary" id='uploadQcBtn'>
							<span class="glyphicon glyphicon-upload" ><b>保存并上传</b></span>
						</button> 
						
					    <!-- &nbsp;&nbsp;
						<button class="btn btn-warning" id='inshortBtn'>
							<span ><b>缺料登记</b></span>
						</button> -->
						<!-- &nbsp;&nbsp;
						<button class="btn btn-primary" id='qcRecordBtn'>
							<span ><b>自我检查</b></span>
						</button> -->
						<!-- &nbsp;&nbsp;
					    <button class="btn btn-info" id='readSCSMBtn'>
							<i></i> 生产说明
						</button> 
						&nbsp;&nbsp;
						<button class="btn btn-info" id='readGGBtn'>
							<i></i> 更改通知
						</button> 
						&nbsp;&nbsp;
						<button class="btn btn-info" id='readBWLBtn'>
							<i></i> 备忘录
						</button> 
						&nbsp;&nbsp;
						<button class="btn btn-info" id='readFirstCircuitBtn'>
							<i></i> 一次原理图
						</button>  
					     &nbsp;&nbsp;
						<button class="btn btn-info" id='readSecondCircuitBtn'>
							<i></i> 二次原理图
						</button>  -->
						<!-- &nbsp;&nbsp;
						<button class="btn btn-info" id='readOtherBtn'>
							<i></i> 所有图文...
						</button> -->
						
						
						 &nbsp;&nbsp;
						<button class="btn btn-info " id='submitFinalJudgeBtn'>
							<i class='glyphicon glyphicon-stop'></i> 质检终判
						</button> 
						
						  &nbsp;&nbsp;
					    <button class="btn btn-success" id='exitBtn'>
							     <span class="glyphicon "/><b>结束出站</b>
						  </button>
						   &nbsp;&nbsp;
						<button class="btn btn-info" id='readHistoryBtn'>
							<i></i> 加工历史
						</button>
						<!-- &nbsp;&nbsp;
						 <button class="btn btn-info" id='readPlatformBtn'>
							<i></i> 读取托盘
						</button>  
						&nbsp;&nbsp;
						<button class="btn btn-info" id='readBomBtn'>
							<i></i> 读取BOM
						</button> -->
						&nbsp;&nbsp;
					</div>
				</div>
				
				
			</div>
			<div>&nbsp;</div>
			<!-- -new row -->
			<div class="accordion-inner  row">
				 <div class="col-sm-3 col-compact">
				    <div class="input-group">
						<span class="input-group-text ems-input-label">缺陷一级分类</span> 
						  <select id='defectGroupId' class="form-control">
						     <option value='-1'>--选择分类--</option>
						    
						     <c:forEach var='item' items="${classList }">
						       <option value="${item.itemcode}">${item.itemname}</option>
						     </c:forEach>
						    
						  </select> 
						 
					     </div>
				 </div> 
				 
				 <div class="col-sm-3 col-compact">
				    <div class="input-group">
						<span class="input-group-text ems-input-label">二级分类</span> 
						  <select id='defectSubGroupId' class="form-control">
						     <option value='-1'>--选择二级分类--</option>
						  </select> 
						 
					     </div>
				 </div> 
				 
				 <div class="col-sm-4 col-compact">
				    <div class="input-group">
						 
						 
						  <select id='defectCodeId'  class="form-control">
						     <option value='-1'>---选择缺陷---</option>
						     
						  </select>
						  <select id='srclist' class='hiddenCss'>
						  <c:forEach var='item' items="${defects}">
						     <option value="${item.classCode}:${item.code}">${item.nameCn}</option>
						  </c:forEach>
						  </select>
					     </div>
				 </div>     
			     <div class="col-sm-5 col-compact">
					<div class="input-group">
					   
					   <!--  <button class="btn btn-info" id='moveinBtn'>
							<span class="glyphicon glyphicon-indent-left"/><b>手工进站</b>
						</button>
						
						&nbsp;&nbsp;
						<button class="btn btn-info" id='moveoutBtn'>
							<span class="glyphicon glyphicon-indent-left"/><b>手工出站</b>
						</button>
						&nbsp;&nbsp;
					    <button class="btn btn-info" id='stationClearBtn'>
							<i></i> 解除手工操作
						</button> -->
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
				
				
			</div>
			<!-- end  row -->

		</div>
	</div>
	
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

$("#confirmMoveBtn").click(function(){
	$("#confirmMoveBtn").attr("disabled",true);
	confirmSubmit();
	leakDialog.dialog('close');
});

$("#cancelMoveBtn").click(function(){
	
	leakDialog.dialog('close');
	
});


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
		 
		
		
		 $(function() { 
               
               	 $("#productSerialCodeId").on('change', function(e) {
                	    var  formdata = new FormData();
               	    sn=$('#productSerialCodeId').val().toUpperCase().trim();
               
 					formdata.append("wkmacAddr",$('#wkMacaddrId').val());
 					formdata.append("sn",sn);
 					
                    var actionUrl= "<%=request.getContextPath()%>/swprocess/getCurrentProduct.ef";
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
 					    		$("#cabinetSerialId").val(data.retObject.serialTypeName);
 					    		$("#remark1Id").val(data.retObject.customerNameCn);
 					    		//$("#seqFlowDiv").text(data.retObject.routeDesc);
 					    		$("#switchNoId").val(data.retObject.switchNo);
 					    		$("#sizeModelId").val(data.retObject.ratedVoltage+"Kv/"+data.retObject.ratedCurrent+"A");
 					    		$("#planCabinetId").val(data.retObject.id);
 					    		//alert("get productid="+data.retObject.id)
 			  				
 					    		//reloadDataGrid();
 				        		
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
 				            }  
 				        	
 				        }  
 				    });  //end ajax **/ 
	               });
                 
             });
           
		 $("#traceInBtn").click(function(){
			 
			    traceInAndGet();
			     
			    
			   // getQcMesItemToTable();
		 });
		 
		 $("#downloadBtn").click(function(){
			   downloadParas();
		 });
		 
		 $("#getQcBtn").click(function(){
			 
			    getQcResult();
			  
		 });
		 
		 function  traceInAndGet(){
			 
			 $("#testId").val("0");
			 $("#finalResultId").val("");
			    var  formdata = new FormData();
        	        sn=$('#productSerialCodeId').val().toUpperCase().trim();
				formdata.append("wkmacAddr",$('#wkMacaddrId').val());
				formdata.append("sn",sn);
				
				
             var actionUrl= "<%=request.getContextPath()%>/qc/confirmTraceIn.ef";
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
				        		//Message.showNotify("成功",1000);
				        		
				        		getQcMesItemToTable();
				        		
				        	}else{
				        		Message.showNotify(data.message,1000);
				        		
				        		
				        	   
				          }  
			        	
			        } //**end success **/ 
			    });  //end ajax **/ 
		 }
		 
		 
		
		 
		 function getQcMesItemToTable(){
			 $("#rowsId").val("0");
			 var  formdata = new FormData();
 	        sn=$('#productSerialCodeId').val().toUpperCase().trim();
 	        /**wait ***20210318 **/
 	        formdata.append("wkMacaddr",$("#wkMacaddrId").val());
			formdata.append("sn",sn);
			
			
         var actionUrl= "<%=request.getContextPath()%>/qc/getQcMesItemsList.ef";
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
		        	 qcmeslist=JSON.parse(data);
		           	display(qcmeslist);
		        }//**end success **/ 
		    });  //end ajax **/ 
			  	
		}
		 
		
		 
		 function display(list){
			 if(list.length==0)return;
			 removeItemTable();
			 for(i=0;i<list.length;i++){
				 var item= list[i];
				// alert(item.itemId +","+item.itemName);
				 addTableRow(item.sortCode,item.code,item.itemName,item.maxvalue,item.minvalue,item.valueType,item.valueUnit,item.collectMode ,item.itemId);
			 }
			 $("#rowsId").val(list.length);
		 }
		 function removeItemTable(){
			 var tb = document.getElementById('qcitemTable');
		     var rowNum=tb.rows.length;
		     for (i=0;i<rowNum;i++)
		     {
		         tb.deleteRow(i);
		         rowNum=rowNum-1;
		         i=i-1;
		     }
		     s="<tr><th class='thbold'>序号</th><th class='thbold'>测试项目</th><th class='thbold'>搜集方式</th><th class='thbold'>数据类型</th><th class='thbold'>数据单位</th><th class='thbold'>最大值</th><th class='thbold'>最小值</th><th class='thbold'>值</th><th class='thbold'>判定结果</th></tr>";
		     $("#qcitemTable").append(s);
			  
		 }
		 function addTableRow(sortCode,code,itemName,maxvalue,minvalue,valueType,valueUnit,collectMode,itemUuid){
			   if(collectMode=='C01_Person'){
				   var s= "<select id='"+code+"_p'><option value='1' selected>通过</option><option value='2'>不通过</option></select>";
				   
				   var inputs="<input id='"+code+"_t' class='form-control col-sm-2' >";
			        if(valueType!='C002_Number') {
			           	var inputs="<select id='"+code+"_t' class='form-control col-sm-2' ><option value='通过' selected>通过</option><option value='不通过'>不通过</option></select>";
			        }  
					 
				   $("#qcitemTable").append("<tr><td class='tdbold'><input type='hidden' id='"+code+"_h' value='"+itemUuid+"'>"+sortCode +"</td><td class='tdbold'>"+itemName+"</td><td class='tdbold'>"+getCollectMode(collectMode)+"</td><td class='tdbold'>"+getValueType(valueType)+"</td><td class='tdbold'>"+valueUnit+"</td><td class='tdbold'>"+maxvalue+"</td><td class='tdbold'>"+minvalue+"</td><td class='tdbold' >"+inputs+ "</td><td class='tdbold'>"+s+"</td></tr>");
				  
			  }else{
				  
					  var s= "<select id='"+code+"_p' disabled='disabled'><option value='1' selected>通过</option><option value='2'>不通过</option></select>";
					  var inputs="<input id='"+code+"_t' class='form-control col-sm-2' >";
				        if(valueType!='C002_Number') {
				           	var inputs="<select id='"+code+"_t' class='form-control col-sm-2' ><option value='通过' selected>通过</option><option value='不通过'>不通过</option></select>";
				        } 
				      $("#qcitemTable").append("<tr><td class='tdbold'><input type='hidden' id='"+code+"_h' value='"+itemUuid+"'>"+sortCode +"</td><td class='tdbold'>"+itemName+"</td><td class='tdbold'>"+getCollectMode(collectMode)+"</td><td class='tdbold'>"+getValueType(valueType)+"</td><td class='tdbold'>"+valueUnit+"</td><td class='tdbold'>"+maxvalue+"</td><td class='tdbold'>"+minvalue+"</td><td class='tdbold' >"+inputs +"</td><td class='tdbold'>"+s+"</td></tr>");
				  
			  }
			  
			
		 }
		 function getCollectMode(collectMode){
			 if(collectMode==null || collectMode=='')return '';
			 if(collectMode=='C01_Person')return '人工输入';
			 if(collectMode=='C02_Device')return '设备采集';
			 return "";
		 }
		 function getValueType(valueType){
			 if(valueType==null || valueType=='')return '';
			 if(valueType=='C001_Character')return "文本";
			 if(valueType=='C002_Number')return "数字";
			 return "";
		 }
		 $("#defectGroupId").change(function(){
			    var groupCode=$("#defectGroupId").val();
			    if(groupCode!='-1'){
			      
			        changeSubDefectList(groupCode);
			    }
		 });
		 
		 $("#defectSubGroupId").change(function(){
			    var groupCode=$("#defectGroupId").val();
			    var subgroupCode=$("#defectSubGroupId").val();
			    if(groupCode!='-1' && subgroupCode!='-1'){
			       changeDefectListNew(groupCode,subgroupCode);
			       
			    }
		 });
		 
		 
		 
		 
		 
		 function changeSubDefectList(groupCode){
			 //alert(groupCode);
			 $("#defectCodeId").empty(); 
			 $("#defectCodeId").append("<option value='-1'>请选择缺陷</option>");
			 
			 $("#defectSubGroupId").empty(); 
			 $("#defectSubGroupId").append("<option value='-1'>请选择二级分类</option>");
			 
			 
			 var  formdata = new FormData();
	 	      formdata.append("classCode",groupCode);
				
				
	         var actionUrl= "<%=request.getContextPath()%>/qc/getSecondClass.ef";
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
			        	   qcmeslist=JSON.parse(data);
			           	displaySubClass(qcmeslist);
			        }//**end success **/ 
			    });  //end ajax **/ 
			 
			 
			 
			
			
		 }
		 function displaySubClass(list){
			
			  for(i=0;i<list.length;i++){
				  //alert(list[i].itemcode +","+list[i].itemname);
				  $("#defectSubGroupId").append("<option value='"+list[i].itemcode+"'>"+list[i].itemname+"</option>")
			  }
			
		 } 
		 
		function  changeDefectListNew(groupCode,subgroupCode){
			var  formdata = new FormData();
	 	      formdata.append("classCode",groupCode);
	 	     formdata.append("subclassCode",subgroupCode);
				
	         var actionUrl= "<%=request.getContextPath()%>/qc/getDefectcodes.ef";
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
			        	   qcmeslist=JSON.parse(data);
			           	displayThirdClass(qcmeslist);
			        }//**end success **/ 
			    });  //end ajax **/ 
		}
		
		function displayThirdClass(list){
			
			  for(i=0;i<list.length;i++){
				  
				  $("#defectCodeId").append("<option value='"+list[i].code+"'>"+list[i].nameCn+"</option>")
			  }
			
		 } 
		 
		 function changeDefectList(groupCode){
			 
			 $("#defectCodeId").empty(); 
			 $("#defectCodeId").append("<option value='-1'>请选择缺陷</option>");
			 $("#srclist option").each(function(){
			      //遍历所有option  
			          var value = $(this).val();     
			          var text = $(this).text();
			          var i= value.indexOf(':');
			          var gcode=value.substring(0,i);
			          var code=value.substring(i+1);
			          if(gcode==groupCode){
			        	    $("#defectCodeId").append("<option value='"+code+"'>"+text+"</option>");
			         }
			    });
			
			
		 }
		 
		 function downloadParas(){
			// alert("down load paras");
			 
			 var  formdata = new FormData();
 	        sn=$('#productSerialCodeId').val().toUpperCase().trim();
			formdata.append("wkmacAddr",$('#wkMacaddrId').val());
			formdata.append("sn",sn);
			
			
      var actionUrl= "<%=request.getContextPath()%>/qc/updateParaToDevice.ef";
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
			        		Message.showNotify("下发成功",1000);
			        		
			        	}else{
			        		Message.showNotify(data.message,1000);
			        		
			        		
			        	   
			          }  
		        	
		        } //**end success **/ 
		    });  //end ajax **/ 
		 }
		 
		 
		 function getQcResult(){
			 var  formdata = new FormData();
	 	        sn=$('#productSerialCodeId').val().toUpperCase().trim();
	 	       
	 	        formdata.append("wkMacaddr",$("#wkMacaddrId").val());
				formdata.append("sn",sn);
				
				
	        var actionUrl= "<%=request.getContextPath()%>/qc/getQcResultFromDevice.ef";
	        //var actionUrl= "<%=request.getContextPath()%>/qc/getQcResultFromDeviceMock.ef";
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
			        	  gyret=JSON.parse(data);
			        	  if(gyret.resultCode=='success'){
			        		  showReturnResult(gyret.simpleObject);
			        	  }else{
			        		  Message.showNotify(gyret.message,1000);
			        	  }
			           	
			        }//**end success **/ 
			    });  //end ajax **/ 
		 }
		 
		 function  showReturnResult(qcResult){
			 var arr=qcResult.recordDetails;
			 var ds="";
			 for(i=0;i<arr.length;i++){
			   // alert(arr[i].recordId +","+arr[i].recordValue +","+arr[i].recordId.length);
				if(arr[i].recordId=='050_001_00'){
					$("#O27_p").val(arr[i].recordValue);
				}
				
				if(arr[i].recordId=='050_002_01'){
					 // alert('050_002_00='+arr[i].recordValue);
						$("#O27_t").val(arr[i].recordValue);
				}
				
				if(arr[i].recordId=='051_001_00'){
					$("#O28_p").val(arr[i].recordValue);
					
				}
				if(arr[i].recordId=='051_002_01'){
					$("#O28_t").val(arr[i].recordValue);
				}
				if(arr[i].recordId=='052_001_00'){
					$("#O29_p").val(arr[i].recordValue);
					
				}
				if(arr[i].recordId=='052_002_01'){
					$("#O29_t").val(arr[i].recordValue);
				}
				if(arr[i].recordId=='002_001_00') {
					
					$("#O22_p").val(arr[i].recordValue);
				}
				if(arr[i].recordId=='002_002_01') {
					
					//ds=ds+arr[i].recordValue+",";
					$("#O22-1_t").val(arr[i].recordValue);
				}
				if(arr[i].recordId=='002_003_01') {
					//ds=ds+arr[i].recordValue+",";
					$("#O22-2_t").val(arr[i].recordValue);
				}
				if(arr[i].recordId=='002_004_01') {
					//ds=ds+arr[i].recordValue+",";
					$("#O22-3_t").val(arr[i].recordValue);
				}
			 }
			 //$("#O22_t").val(ds);
			 
		 }
		 $("#uploadQcBtn").click(function(){
			 
			    uploadQcResult();
			  
		 });
		 function uploadQcResult(){
			 
			 var  formdata = new FormData();
			 sn=$('#productSerialCodeId').val().toUpperCase().trim();
			  if(sn==''){
			    	      Message.showNotify("没有输入产品SN",1000);
			    	      return;
			   }
			 rows=$("#rowsId").val();
			 if(rows=="0"){
				 Message.showNotify("没有质检项目",1000);
	    	         return;
			 }
			 /***find p end ***/
			 
			 $('select[id$=_p]').each(function() {
				 formdata.append("codes",this.id);
				 formdata.append(this.id,$(this).val());
				   
				});
			 /***find _t elements **/
			 $('*[id$=_t]').each(function() {
				 //alert(this.id +","+$(this).val());
				 formdata.append(this.id,$(this).val());
			   
			});
			 
			 $('input[id$=_h]').each(function() {
				 formdata.append(this.id,$(this).val());
			   
			});
			 
	 	       
	 	       formdata.append("wkmacAddr",$("#wkMacaddrId").val());
			   formdata.append("sn",sn);
			   
			   var actionUrl= "<%=request.getContextPath()%>/qc/uploadQcResultToMes.ef";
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
					        		Message.showNotify("上传成功",1000);
					        		$("#testId").val(data.simpleObject.testId);
					        		$("#finalResultId").val(data.simpleObject.finalResult);
					        		
					        	}else{
					        		Message.showNotify(data.message,1000);
					        	   
					          }  
				        	
				        } //**end success **/ 
				    });  //end ajax **/ 
		 }
		 
		 $("#submitFinalJudgeBtn").click(function(){
			 submitFinalJudge();
		 });
		 function submitFinalJudge(){
			 var  formdata = new FormData();
			 sn=$('#productSerialCodeId').val().toUpperCase().trim();
			  if(sn==''){
			    	      Message.showNotify("没有输入产品SN",1000);
			    	      return;
			   }
			 rows=$("#rowsId").val();
			 if(rows=="0"){
				 Message.showNotify("没有质检项目",1000);
	    	         return;
			 }
			testId=$("#testId").val();
			if(testId=='0' ){
				 Message.showNotify("没有提交质检结果到MES",1000);
    	             return;
			}
			
			  finalResult= $("#finalResultId").val();
	 	       
	 	       formdata.append("wkmacAddr",$("#wkMacaddrId").val());
			   formdata.append("sn",sn);
			   formdata.append("testId",testId);
			   formdata.append("finalResult",finalResult);
			   formdata.append("defectCode",$("#defectCodeId").val());
			   
			   var actionUrl= "<%=request.getContextPath()%>/qc/confirmSubmitFinalJudge.ef";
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
					        		Message.showNotify("上传成功",1000);
					        		$("#testId").val(data.simpleObject.testId);
					        		$("#finalResultId").val(data.simpleObject.finalResult);
					        		
					        	}else{
					        		Message.showNotify(data.message,1000);
					        	   
					          }  
				        	
				        } //**end success **/ 
				    });  //end ajax **/ 
			 
		 }
		 
		 $("#exitBtn").click(function (){
			  
			   exitWorkstation();
		 });
		 function exitWorkstation(){
			
		        var  formdata = new FormData();
				formdata.append("code",$('#productSerialCodeId').val().toUpperCase().trim());
				
				formdata.append('productId',$('#productPlanCabinetId').val().trim());
				formdata.append("wkmacAddr",$('#wkMacaddrId').val());
			     
				

	            var actionUrl= "<%=request.getContextPath()%>/swprocess/confirmFirstInstall.ef";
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
					        		Message.showNotify(data.message,1000);
					         } /**end return ok*/ 
				         }/**end success**/
				        }); /**end ajax**/
		 }
		 
      </script>
	