<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

<%
   String planCode=(String)request.getAttribute("planCode");
   System.out.println("productplanDetailEdit orderCode="+planCode);
%>

<script type="text/javascript">
 var planCode='<%=planCode%>';
 $('#planCodeTxt').val(planCode);
 $("#planCodeTxt").attr("disabled",true);
</script>
<%@include file="/common/including.jsp"%> 



     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="productPlanDetail" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											<springform:input type="hidden"  id='planCodeTxt'   path="plan.code" class="form-control "  />
											<springform:input type="hidden"  id='ratedVoltageTxt'   path="ratedVoltage" class="form-control "  />
											
											
																				
											    <%-- <div class='input-group' style='margin:8px'>
																		<label for="planCodeTxt" class="input-group-text ems-input-label">
																		  计划单号</label>
	
																		
																			
																				<springform:input type="text"  id='planCodeTxt' readonly="true"  path="plan.code"  placeholder="product_plan.code计划单号"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div> --%>
												
												<div class='input-group' style='margin:8px'>
																		<label for="orderNoTxt" class="input-group-text ems-input-label">
																		  内部合同编号</label>
	
																		
																			
																				<springform:input type="text"  id='orderNoTxt' path="orderNo"   class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="customerNameCnTxt" class="input-group-text ems-input-label">
																		  客户名称</label>
	
																		
																			
																				<springform:input type="text"  id='customerNameCnTxt' path="customerNameCn"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
											
												<div class='input-group' style='margin:8px'>
																		<label for="productCodeTxt" class="input-group-text ems-input-label">
																		  型号</label>
	
																		
																			
																				<springform:input type="text"  id='productCodeTxt' path="productCode"  placeholder="型号"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  中文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' readonly="true" path="nameCn"  placeholder="中文名"  class="form-control "  />
																			
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="qtyTxt" class="input-group-text ems-input-label">
																		 计划数量</label>
	
																		
																			
																				<springform:input type="text"  id='qtyTxt' path="qty"  placeholder="数量"  class="form-control "
																				onkeyup="value=value.replace(/[^\d]/g,'')" onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))"/>
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
												 <div class='input-group' style='margin:8px'>
																		<label for="completeQtyTxt" class="input-group-text ems-input-label">
																		  完成数量</label>
	
																		
																			
																			
																				<springform:input type="text"  id='completeQtyTxt' path="completeQty"  readOnly="true" class="form-control "
																				  />
																				 <springform:input type="hidden"  id='workingQtyTxt' path="workingQty"  /> 
																				   
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div> 
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="ratedCurrentTxt" class="input-group-text ems-input-label">
																		  额定电流(A)</label>
	
																		
																			
																				
																				
																				<springform:select  path="ratedCurrent" 
																				    items="${ratedCurrentList}" itemLabel="nameCn"  
                                                                                     itemValue="code" 
																				 class="form-control" id='ratedCurrentTxt'   ></springform:select>   
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="ratedShortcutSwcurrentTxt" class="input-group-text ems-input-label">
																		  额定短路开断电流(KA)</label>
	
																		
																			
																				<springform:select  path="ratedShortcutSwcurrent"
																				    items="${ratedShortcutSwCurrentList}" itemLabel="nameCn"  
                                                                                     itemValue="value" 
																				 class="form-control" id='ratedShortcutSwcurrentTxt'   ></springform:select>  
																			  
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="frameModelTxt" class="input-group-text ems-input-label">
																		  框架类型</label>
	
																		
																			
																				<%-- <springform:input type="text"  id='frameModelTxt'  path="frameModel"  class="form-control "  /> --%>
																			    <springform:select  path="frameModel"
																				    items="${frameList}" itemLabel="nameCn"  
                                                                                     itemValue="code" 
																				 class="form-control" id='frameModelTxt'   ></springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="pollProviderTxt" class="input-group-text ems-input-label">
																		  极柱供应厂家</label>
	
																		
																			
																				<%-- <springform:input type="text"  id='pollProviderTxt'  
																				 path="pollProvider"  class="form-control "  /> --%>
																				  <springform:select  path="pollProvider"
																				    items="${pollProviderList}" itemLabel="nameCn"  
                                                                                     itemValue="code" 
																				 class="form-control" id='pollProviderTxt'   ></springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="pollProviderTxt" class="input-group-text ems-input-label">
																		  极柱最低温度</label>
	
																		
																			
																				
																				  <springform:select  path="pollMinTemp"
																				    items="${pollMinTempList}" itemLabel="nameCn"  
                                                                                     itemValue="value" 
																				 class="form-control" id='pollMinTempTxt'   ></springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																	<label for="haveLockCheckbox" class="input-group-text ems-input-label">
																	 含合闸闭锁</label>

																	
																		
																			<springform:select id="haveLockCheckbox"  path='haveLock'  class="form-control">
																			  <springform:option  value='1'>是</springform:option>
																			   <springform:option  value='0'>否</springform:option>
																			   <springform:option  value='-1'>待定</springform:option>
																			</springform:select> 
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="carLockCheckbox" class="input-group-text ems-input-label">
																	 含小车闭锁</label>

																	
																		
																			
																			<springform:select id="carLockCheckbox"  path='carLock'  class="form-control">
																			   <springform:option  value='1'>是</springform:option>
																			   <springform:option  value='0'>否</springform:option>
																			   <springform:option  value='-1'>待定</springform:option>
																			</springform:select>
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="skipEnableCheckbox" class="input-group-text ems-input-label">
																	 防跳设置</label>

																	
																		
																			<springform:select id="skipEnableCheckbox"  path='skipEnable'  class="form-control">
																			   <springform:option value='1'>是</springform:option>
																			   <springform:option  value='0'>否</springform:option>
																			   <springform:option  value='-1'>待定</springform:option>
																			</springform:select>
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											
											
											
											<div class='input-group' style='margin:8px'>
																		<label for="highlandRangeTxt" class="input-group-text ems-input-label">
																		  海拔高度</label>
	
																		
																			
																				  <springform:select  path="highlandRange"
																				 class="form-control" id='highlandRangeTxt'
																				  items="${highlandRanges }" itemValue="value" itemLabel="nameCn">
																				 </springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>	
											
											<div class='input-group' style='margin:8px'>
																		<label for="switchonRatedVoltageTxt" class="input-group-text ems-input-label">
																		  合闸额定电压</label>
	
																		
																			
																			
																				  <springform:select  path="switchonRatedVoltage"
																				 class="form-control" id='switchonRatedVoltageTxt'
																				   items="${switchonVoltages }" itemValue="value" itemLabel="nameCn" >
																				
																				 </springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="switchoffRatedVoltageTxt" class="input-group-text ems-input-label">
																		  分闸额定电压</label>
	
																		
																			
																			
																				  <springform:select  path="switchoffRatedVoltage" 
																				 class="form-control" id='switchoffRatedVoltageTxt'  
																				 items="${switchoffVoltages }" itemValue="value" itemLabel="nameCn">
																				 
																				 </springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="storageRatedVoltageTxt" class="input-group-text ems-input-label">
																		  储能额定电压</label>
	
																		
																			
																			
																				  <springform:select  path="storageRatedVoltage"
																				 class="form-control" id='storageRatedVoltageTxt'
																				   items="${storageVoltages}" itemValue="value" itemLabel="nameCn" >
																				 </springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="retifierBridgeCountTxt" class="input-group-text ems-input-label">
																		 整流桥个数</label>
	
																		
																			
																			
																				  <springform:select  path="retifierBridgeCount"
																				 class="form-control" id='retifierBridgeCountTxt'
																				   items="${retifierBridgeCounts}" itemValue="value" itemLabel="nameCn" >
																				 </springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="burnInTxt" class="input-group-text ems-input-label">
																		 老炼设置</label>
	
																		
																			
																			
																				  <springform:select  path="burnIn"
																				 class="form-control" id='burnInTxt'
																				   items="${burnins}" itemValue="value" itemLabel="nameCn" >
																				 </springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												
									        <div class='input-group' style='margin:8px'>
																		<label for="chassisCarModelTxt" class="input-group-text ems-input-label">
																		  底盘车类型</label>
	
																		
																			
																			
																				  <springform:select  path="chassisCarModel"
																				 class="form-control" id='chassisCarModelTxt'
																				 items="${chassisModelList}" itemLabel="nameCn"  
                                                                                     itemValue="value">
																				 </springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												 <div class='input-group' style='margin:8px'>
																		<label for="secondCircuitTxt" class="input-group-text ems-input-label">
																		  二次回路原理图</label>
	
																		
																			
																			
																				  <springform:select  path="secondCircuit"
																				 class="form-control" id='secondCircuitTxt'
																				 items="${secondCircuitList}" itemLabel="nameCn"  
                                                                                     itemValue="value">
																				 </springform:select> 
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
											<div class="clearfix form-actions" style='text-align:center'>
										       <!-- <div class="col-md-offset-3  col-md-9">-->										         
											    <button type="button"   class=" btn btn-sm btn-primary" id="saveBtn">
															<spring:message code="button.save"/>
															<i class="icon-ok bigger-110"></i>
												</button>		

											     &nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;
											     <button type="reset" class="btn btn-sm">
															<spring:message code='button.reset'/>															
															<i class="icon-undo"></i>
												</button>
												
									      	
									      
									      <div id='messageDiv'></div>
												
										   </div>									
												
									</springform:form >
								</div>

										
						</div><!-- /widget-body -->
						</div><!-- /signup-box -->
<script type="text/javascript">
function showNotify(){
	 Message.showNotify("保存成功",8000);
}
</script>	
<script type='text/javascript'>
var status=${status};

jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					//formdata.append('code',$('#codeTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					//formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('productCode',$('#productCodeTxt').val());
					formdata.append('qty',$('#qtyTxt').val());
					formdata.append('planCode',$('#planCodeTxt').val());
					formdata.append('orderNo',$('#orderNoTxt').val().toUpperCase());
					formdata.append('customerNameCn',$('#customerNameCnTxt').val());
					
					formdata.append('frameModel',$('#frameModelTxt').val());
					
					formdata.append("ratedVoltage",$("#ratedVoltageTxt").val());
					
					formdata.append('ratedCurrent',$('#ratedCurrentTxt').val());
					
					formdata.append('ratedShortcutSwcurrent',$('#ratedShortcutSwcurrentTxt').val());
					
					formdata.append('pollProvider',$('#pollProviderTxt').val());
					
					formdata.append("pollMinTemp",$("#pollMinTempTxt").val());
					
					var highlandRange= $("#highlandRangeTxt").val();
					var highlands= highlandRange.split("~");
					
					formdata.append('minHighland',highlands[0]);
					formdata.append('maxHighland',highlands[1]);
					
					/* if($('#haveLockCheckbox').is(':checked')){
             	       
	                  	   formdata.append('haveLock',true);
	                   }else{
	                	      
	                  	   formdata.append('haveLock',false);
	                  }  
					
					if($('#carLockCheckbox').is(':checked')){
	             	       
	                  	   formdata.append('carLock',true);
	                   }else{
	                	      
	                  	   formdata.append('carLock',false);
	                  } 
					
					if($('#skipEnableCheckbox').is(':checked')){
	             	       
	                  	   formdata.append('skipEnable',true);
	                   }else{
	                	      
	                  	   formdata.append('skipEnable',false);
	                  }  */
	                  
	                  formdata.append('haveLock',$('#haveLockCheckbox').val());
	                  formdata.append('carLock',$('#carLockCheckbox').val());
	                  formdata.append('skipEnable',$('#skipEnableCheckbox').val());
					
					formdata.append("switchonRatedVoltage",$("#switchonRatedVoltageTxt").val());
					formdata.append("switchoffRatedVoltage",$("#switchoffRatedVoltageTxt").val());
					formdata.append("storageRatedVoltage",$("#storageRatedVoltageTxt").val());
					
					
					
					
					formdata.append("retifierBridgeCount",$("#retifierBridgeCountTxt").val());
					formdata.append("burnIn",$("#burnInTxt").val());
					
					
					
					
					formdata.append("chassisCarModel",$("#chassisCarModelTxt").val());
					
					formdata.append("secondCircuit",$("#secondCircuitTxt").val());
					//formdata.append('completeQty',$('#completeQtyTxt').val());
					
					var completeQty=parseInt($('#completeQtyTxt').val());
					var workinQty=parseInt($("#workingQtyTxt").val());
					var qty= parseInt($('#qtyTxt').val());
					
					
					
					
					if(qty<(completeQty+workinQty)){
						$('#messageDiv').html("<div>计划数量不可以小于实际完成数量和正在加工数量之和</div>");
						return;
					}
			        
					
					if($('#qtyTxt').val()<1){
						$('#messageDiv').html("<div>数量要大于零！</div>");
						return;
					}

                    var actionUrl= "<%=request.getContextPath()%>/product/ajaxSaveProductPlanDetailDetail.ef";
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
				        		errstr="<table><tr><th align='center'>错误属性</th><th align='center'>错误代码</th><th align='center'>错误信息</th></tr>";
				        		errstr= errstr+"<tr><td align='left'>数据错误</td><td align='left'>"+data.resultCode +"</td><td align='left'>"+data.message+"</td></tr>";
				        		//if(typeof(data.baseErrors)!="undefined")
				        		if(data.baseErrors)
				        		for(i=0 ;i< data.baseErrors.length;i++){
				        			ferror= data.baseErrors[i];	
				        			errstr= errstr+"<tr><td align='left'>"+ferror.fieldName+"</td><td align='left'>"+ferror.codeName+"</td><td align='left'>"+ferror.description+"</td></tr>";
			        			   
			        		    }
				        		errstr=errstr+"</table>";
				        		 $('#messageDiv').html(errstr);
				        	}else{
				        		showNotify();
				        		//$('#messageDiv').html('保存成功');
				        		edit_productPlanDetail_dialog.dialog("close");
				        		reloadDataGrid();
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>		
<script type="text/javascript">
$("#productCodeTxt").autocomplete({
	   
    source: function( request, response ) {
           $.ajax({                                        
             url: "<%=request.getContextPath()%>/bas/getBreakerList.ef",
               type:"POST",    
             dataType: "json",
             data: {
                 nameCnPrefix: request.term
             },
             success: function( data ) {
               //Message.showWarning(data);
                var list = JSON.parse(data);
                 var toList = new Array();
                 for(i=0;i<list.length;i++){
                     var item= new Object();
                     item.label= list[i].code+"--"+list[i].nameCn;
                     item.value=  list[i].code;
                     item.nameCn=  list[i].nameCn;
                     item.nameEn= list[i].nameEn;
                     item.frameModel=list[i].frameModel;
                     item.frameList=list[i].frameList;
                     item.ratedVoltage=list[i].ratedVoltage;
                     item.ratedCurrentList=list[i].ratedCurrentList;
                     toList[i]=item;
                }                                           
                 response(toList );      
             }
           });
         },
         select: function( event, ui ) {
        	 /****！！！！！！产品型号变化，引起框架列表变化，额定电流变化。产品类型变化，引起框架变化，从而引起底盘车列表变化。诸如这种连续变化，需要特别注****/
        	 
             var s= ui.item.label;
             $("#productCodeTxt").val( ui.item.value);
             /* $("#nameEnTxt").val(ui.item.nameEn); */
             $("#nameCnTxt").val(ui.item.nameCn);
             $("#ratedVoltageTxt").val(ui.item.ratedVoltage);
             setFrameList(ui.item.frameList.split(','));
             setRatedCurrentList(ui.item.ratedCurrentList.split(','));
             
             setChassisModelList();
              return true;
           },   
     minLength: 2,
        
   });  
   
   function setFrameList(frameList){
	   var oldv=$("#frameModelTxt").val();
	   $("#frameModelTxt").empty();
	   for(i=0;i<frameList.length;i++){
		   if(oldv==frameList[i]){
	            $("#frameModelTxt").append("<option value='"+frameList[i]+"' selected='selected'>"+frameList[i]+"</option>"); 
		   }else{
			   $("#frameModelTxt").append("<option value='"+frameList[i]+"'>"+frameList[i]+"</option>"); 
		   }
		   
	   }
   }
   
   
   
   
   
   
   function setRatedCurrentList(arrList){
	   var oldv=$("#ratedCurrentTxt").val();
	   $("#ratedCurrentTxt").empty();
	   
	   for(i=0;i<arrList.length;i++){
		   /**if(oldv==arrList[i]){*/
		   if(i==0)	{   
	            $("#ratedCurrentTxt").append("<option value='"+arrList[i]+"' selected='selected'>"+arrList[i]+"</option>"); 
		   }else{
			   $("#ratedCurrentTxt").append("<option value='"+arrList[i]+"'>"+arrList[i]+"</option>"); 
		   }
		   
	   }
	    
   }
   
   
   var shortcutSwCurrentArr;
   $(document).ready(function(){ 
	   var swCurrentMapStr= "${shortcutSWCurrentList}";
	   /*Message.showWarning("${productPlanDetail.chassisCarModel}");*/
	   swCurrentMapStr=swCurrentMapStr.substring(1, swCurrentMapStr.length-1);
	   var shortcutSwCurrentArr= swCurrentMapStr.split(";,"); 
	   $('#ratedCurrentTxt').change(function(){ 
		     var ratedCurrent=$('#ratedCurrentTxt').val();
		     
		     
		     for(var i=0;i<shortcutSwCurrentArr.length;i++){
		    	 
		    	 if(shortcutSwCurrentArr[i].indexOf(ratedCurrent)>=0){
		    		 
		    		 var p=shortcutSwCurrentArr[i].indexOf(":");
		    		 var temp= shortcutSwCurrentArr[i].substring(p+1);
		    		 var arrList= temp.split(","); 
		    		 oldv=$("#ratedShortcutSwcurrentTxt").val();
		    		 $("#ratedShortcutSwcurrentTxt").empty();
		    		 for(var q=0;q<arrList.length;q++){
		    			 if(oldv==arrList[q]){
		    				 $("#ratedShortcutSwcurrentTxt").append("<option value='"+arrList[q]+"' selected='selected'>"+arrList[q]+"</option>"); 
		    			   }else{
		    			     $("#ratedShortcutSwcurrentTxt").append("<option value='"+arrList[q]+"'>"+arrList[q]+"</option>"); 
		    			   }
		    		 }
		    		 
		    	 }
		    	 
		     }
		      
	   });
	   
       /******根据额定电压和框架设置底盘车型号列表,静触头尺寸****/
      
	   $('#frameModelTxt').change(function(){ 
		   
		   
		   setChassisModelList();
		      
	   });
	   
   });
   function setChassisModelList(){
	   var chassisModelListMapStr= "${chassisModelListMap}";
	   
	    chassisModelListMapStr=chassisModelListMapStr.substring(1, chassisModelListMapStr.length-1);
   	   var chassisModelArr= chassisModelListMapStr.split(";,"); 
	   var chassisModelKey="";
	     var frameModel=$('#frameModelTxt').val();
	     var productCode=$("#productCodeTxt").val();
	    // Message.showWarning("ready to change chassis:"+productCode);
	     if(productCode.indexOf("12")>0){
	    	 chassisModelKey="12-"+frameModel;
	     }
	     if(productCode.indexOf("24")>0){
	    	 chassisModelKey="24-"+frameModel;
	     }
	     if(productCode.indexOf("12(G)")>0){
	    	 chassisModelKey="12G-"+frameModel;
	     }
	     //Message.showWarning("chassisModelKey="+chassisModelKey);
	     for(var i=0;i<chassisModelArr.length;i++){
	    	 
	    	 if(chassisModelArr[i].indexOf(chassisModelKey)>=0){
	    		 
	    		 var p=chassisModelArr[i].indexOf(":");
	    		 var temp= chassisModelArr[i].substring(p+1);
	    		 var arrList= temp.split(","); 
	    		 oldv=$("#chassisCarModelTxt").val();
	    		 $("#chassisCarModelTxt").empty();
	    		 for(var q=0;q<arrList.length;q++){
	    			 if(oldv==arrList[q]){
	    				 $("#chassisCarModelTxt").append("<option value='"+arrList[q]+"' selected='selected'>"+arrList[q]+"</option>"); 
	    			   }else{
	    			     $("#chassisCarModelTxt").append("<option value='"+arrList[q]+"'>"+arrList[q]+"</option>"); 
	    			   }
	    		 }
	    		 
	    	 }
	    	 
	     }
   }
   

</script>				
