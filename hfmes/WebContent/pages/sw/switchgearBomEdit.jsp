<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="switchgearBom" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('codeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nameCnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nameEnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="cabinetSerialTxt" class="input-group-text ems-input-label">
																		  开关柜系列号</label>
	
																		
																			
																				<springform:input type="text"  id='cabinetSerialTxt' path="cabinetSerial"  placeholder="开关柜系列号"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('cabinetSerialTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="cabinetIdTxt" class="input-group-text ems-input-label">
																		  cabinnet.id</label>
	
																		
																			
																				<springform:input type="text"  id='cabinetIdTxt' path="cabinetId"  placeholder="cabinnet.id"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('cabinetIdTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wbsTxt" class="input-group-text ems-input-label">
																		  WBS</label>
	
																		
																			
																				<springform:input type="text"  id='wbsTxt' path="wbs"  placeholder="WBS"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('wbsTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rootMaterialNoTxt" class="input-group-text ems-input-label">
																		  父物料编码</label>
	
																		
																			
																				<springform:input type="text"  id='rootMaterialNoTxt' path="rootMaterialNo"  placeholder="父物料编码"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rootMaterialNoTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rootMaterialNameTxt" class="input-group-text ems-input-label">
																		  父物料名称</label>
	
																		
																			
																				<springform:input type="text"  id='rootMaterialNameTxt' path="rootMaterialName"  placeholder="父物料名称"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rootMaterialNameTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="countTxt" class="input-group-text ems-input-label">
																		  父项数量</label>
	
																		
																			
																				<springform:input type="text"  id='countTxt' path="count"  placeholder="父项数量"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('countTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rootSchematicNoTxt" class="input-group-text ems-input-label">
																		  父图号</label>
	
																		
																			
																				<springform:input type="text"  id='rootSchematicNoTxt' path="rootSchematicNo"  placeholder="父图号"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rootSchematicNoTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="materialCodingTxt" class="input-group-text ems-input-label">
																		  子项物料编码</label>
	
																		
																			
																				<springform:input type="text"  id='materialCodingTxt' path="materialCoding"  placeholder="子项物料编码"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('materialCodingTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="materialNameTxt" class="input-group-text ems-input-label">
																		  子项物料名称</label>
	
																		
																			
																				<springform:input type="text"  id='materialNameTxt' path="materialName"  placeholder="子项物料名称"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('materialNameTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="consumQuatoTxt" class="input-group-text ems-input-label">
																		  子项消耗定额</label>
	
																		
																			
																				<springform:input type="text"  id='consumQuatoTxt' path="consumQuato"  placeholder="子项消耗定额"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('consumQuatoTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="drawerCabNoTxt" class="input-group-text ems-input-label">
																		  子项柜号/系统号</label>
	
																		
																			
																				<springform:input type="text"  id='drawerCabNoTxt' path="drawerCabNo"  placeholder="子项柜号/系统号"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('drawerCabNoTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="materialModelTxt" class="input-group-text ems-input-label">
																		  子项产品类型</label>
	
																		
																			
																				<springform:input type="text"  id='materialModelTxt' path="materialModel"  placeholder="子项产品类型"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('materialModelTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="blueprintTxt" class="input-group-text ems-input-label">
																		  子物料图号</label>
	
																		
																			
																				<springform:input type="text"  id='blueprintTxt' path="blueprint"  placeholder="子物料图号"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('blueprintTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="remarksTxt" class="input-group-text ems-input-label">
																		  备注</label>
	
																		
																			
																				<springform:input type="text"  id='remarksTxt' path="remarks"  placeholder="备注"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('remarksTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="planCabinetIdTxt" class="input-group-text ems-input-label">
																		  product_plan_cabinet.id</label>
	
																		
																			
																				<springform:input type="text"  id='planCabinetIdTxt' path="planCabinetId"  placeholder="product_plan_cabinet.id"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('planCabinetIdTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="materialUnitTxt" class="input-group-text ems-input-label">
																		  子物料单位</label>
	
																		
																			
																				<springform:input type="text"  id='materialUnitTxt' path="materialUnit"  placeholder="子物料单位"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('materialUnitTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="inshortTxt" class="input-group-text ems-input-label">
																		  是否缺料</label>
	
																		
																			
																				<springform:input type="text"  id='inshortTxt' path="inshort"  placeholder="是否缺料"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('inshortTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="seqIndexTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='seqIndexTxt' path="seqIndex"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('seqIndexTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="bomLevelTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='bomLevelTxt' path="bomLevel"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('bomLevelTxt')"></i>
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
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('cabinetSerial',$('#cabinetSerialTxt').val());
					formdata.append('cabinetId',$('#cabinetIdTxt').val());
					formdata.append('wbs',$('#wbsTxt').val());
					formdata.append('rootMaterialNo',$('#rootMaterialNoTxt').val());
					formdata.append('rootMaterialName',$('#rootMaterialNameTxt').val());
					formdata.append('count',$('#countTxt').val());
					formdata.append('rootSchematicNo',$('#rootSchematicNoTxt').val());
					formdata.append('materialCoding',$('#materialCodingTxt').val());
					formdata.append('materialName',$('#materialNameTxt').val());
					formdata.append('consumQuato',$('#consumQuatoTxt').val());
					formdata.append('drawerCabNo',$('#drawerCabNoTxt').val());
					formdata.append('materialModel',$('#materialModelTxt').val());
					formdata.append('blueprint',$('#blueprintTxt').val());
					formdata.append('remarks',$('#remarksTxt').val());
					formdata.append('planCabinetId',$('#planCabinetIdTxt').val());
					formdata.append('materialUnit',$('#materialUnitTxt').val());
					formdata.append('inshort',$('#inshortTxt').val());
					formdata.append('seqIndex',$('#seqIndexTxt').val());
					formdata.append('bomLevel',$('#bomLevelTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/switch/ajaxSaveSwitchgearBomDetail.ef";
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
				        	    edit_switchgearBom_dialog.dialog("close");
				        	    reloadDataGrid();
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>		

<script type="text/javascript">
function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
}
function clearText(textId){
	
	$("#"+textId).val("");
	
}
</script>				

