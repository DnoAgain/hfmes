<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="cabinetBom" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  编码</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"   class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="cabinetSerialTxt" class="input-group-text ems-input-label">
																		  抽屉系列号</label>
	
																		
																			
																				<springform:input type="text"  id='cabinetSerialTxt' path="cabinetSerial"  placeholder="抽屉系列号"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="cabinetIdTxt" class="input-group-text ems-input-label">
																		  planCabinetId</label>
	
																		
																			
																				<springform:input type="text"  id='planCabinetIdTxt' path="planCabinetId"  placeholder="product_plan_cabinnet.id"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wbsTxt" class="input-group-text ems-input-label">
																		  WBS</label>
	
																		
																			
																				<springform:input type="text"  id='wbsTxt' path="wbs"  placeholder="WBS"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rootMaterialNoTxt" class="input-group-text ems-input-label">
																		  父物料编码</label>
	
																		
																			
																				<springform:input type="text"  id='rootMaterialNoTxt' path="rootMaterialNo"  placeholder="父物料编码"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rootMaterialNameTxt" class="input-group-text ems-input-label">
																		  父物料名称</label>
	
																		
																			
																				<springform:input type="text"  id='rootMaterialNameTxt' path="rootMaterialName"  placeholder="父物料名称"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="countTxt" class="input-group-text ems-input-label">
																		  父项数量</label>
	
																		
																			
																				<springform:input type="text"  id='countTxt' path="count"  placeholder="父项数量"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="productTypeNoTxt" class="input-group-text ems-input-label">
																		  父项柜号/系统号</label>
	
																		
																			
																				<springform:input type="text"  id='productTypeNoTxt' path="productTypeNo"  placeholder="父项柜号/系统号"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rootCabTypeTxt" class="input-group-text ems-input-label">
																		  父项产品类型(柜</label>
	
																		
																			
																				<springform:input type="text"  id='rootCabTypeTxt' path="rootCabType"  placeholder="父项产品类型(柜"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rootSchematicNoTxt" class="input-group-text ems-input-label">
																		  父图号</label>
	
																		
																			
																				<springform:input type="text"  id='rootSchematicNoTxt' path="rootSchematicNo"  placeholder="父图号"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="materialCodingTxt" class="input-group-text ems-input-label">
																		  子项物料编码</label>
	
																		
																			
																				<springform:input type="text"  id='materialCodingTxt' path="materialCoding"  placeholder="子项物料编码"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="materialNameTxt" class="input-group-text ems-input-label">
																		  子项物料名称</label>
	
																		
																			
																				<springform:input type="text"  id='materialNameTxt' path="materialName"  placeholder="子项物料名称"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="consumQuatoTxt" class="input-group-text ems-input-label">
																		  子项消耗定额</label>
	
																		
																			
																				<springform:input type="text"  id='consumQuatoTxt' path="consumQuato"  placeholder="子项消耗定额"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="materialUnitTxt" class="input-group-text ems-input-label">
																		  物料单位</label>
	
																		
																			
																				<springform:input type="text"  id='materialUnitTxt' path="materialUnit"  placeholder="子项消耗定额"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="drawerCabNoTxt" class="input-group-text ems-input-label">
																		  子项柜号/系统号</label>
	
																		
																			
																				<springform:input type="text"  id='drawerCabNoTxt' path="drawerCabNo"  placeholder="子项柜号/系统号"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="materialModelTxt" class="input-group-text ems-input-label">
																		  子项产品类型</label>
	
																		
																			
																				<springform:input type="text"  id='materialModelTxt' path="materialModel"  placeholder="子项产品类型"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="blueprintTxt" class="input-group-text ems-input-label">
																		  子图号</label>
	
																		
																			
																				<springform:input type="text"  id='blueprintTxt' path="blueprint"  placeholder="子图号"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="remarksTxt" class="input-group-text ems-input-label">
																		  备注</label>
	
																		
																			
																				<springform:input type="text"  id='remarksTxt' path="remarks"  placeholder="备注"  class="form-control "  />
																				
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
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('cabinetSerial',$('#cabinetSerialTxt').val());
					formdata.append('planCabinetId',$('#planCabinetIdTxt').val());
					formdata.append('wbs',$('#wbsTxt').val());
					formdata.append('rootMaterialNo',$('#rootMaterialNoTxt').val());
					formdata.append('rootMaterialName',$('#rootMaterialNameTxt').val());
					formdata.append('count',$('#countTxt').val());
					formdata.append('productTypeNo',$('#productTypeNoTxt').val());
					formdata.append('rootCabType',$('#rootCabTypeTxt').val());
					formdata.append('rootSchematicNo',$('#rootSchematicNoTxt').val());
					formdata.append('materialCoding',$('#materialCodingTxt').val());
					formdata.append('materialName',$('#materialNameTxt').val());
					formdata.append('consumQuato',$('#consumQuatoTxt').val());
					formdata.append("materialUnit",$("#materialUnitTxt").val());
					formdata.append('drawerCabNo',$('#drawerCabNoTxt').val());
					formdata.append('materialModel',$('#materialModelTxt').val());
					formdata.append('drawerSchematicNo',$('#drawerSchematicNoTxt').val());
					formdata.append('remarks',$('#remarksTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/cabinet/ajaxSaveCabinetBomDetail.ef";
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
				        	   //$('#messageDiv').html('保存成功');
				        	    showNotify();
				        	    edit_cabinetBom_dialog.dialog("close");
				        	    reloadDataGrid();
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>		

<script type="text/javascript">
function showNotify(){
	 Message.showNotify("保存成功",1000);
}

</script>				

