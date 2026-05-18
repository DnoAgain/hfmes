<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="breakerWeight" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  产品型号</label>
	
																		
																			
																				<springform:input type="text"  id='productCodeTxt' path="productCode"    class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="ratedVoltageTxt" class="input-group-text ems-input-label">
																		  额定电压(KV)</label>
	
																		
																			
																				<springform:input type="text"  id='ratedVoltageTxt' path="ratedVoltage"   class="form-control "  readOnly="true" />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="ratedCurrentTxt" class="input-group-text ems-input-label">
																		  额定电流（A）</label>
	
																		
																			
																				<springform:select  id='ratedCurrentTxt' path="ratedCurrent"  
																				 items="${ratedCurrentList}" itemLabel="nameCn"  
                                                                                     itemValue="code"   class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="weightTxt" class="input-group-text ems-input-label">
																		  重量(Kg)</label>
	
																		
																			
																				<springform:input type="text"  id='weightTxt' path="weight"  placeholder="重量"  class="form-control " 
																				onkeyup="value=value.replace(/[^\d]/g,'')" onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))"  />
																				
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
					formdata.append('version',$('#versionTxt').val());
					formdata.append('productCode',$('#productCodeTxt').val());
					formdata.append('ratedCurrent',$('#ratedCurrentTxt').val());
					formdata.append('ratedVoltage',$('#ratedVoltageTxt').val());
					formdata.append('weight',$('#weightTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/bas/ajaxSaveBreakerWeightDetail.ef";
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
				        	   //$('#messageDiv').html('保存成功');
				        	    showNotify();
				        	    edit_breakerWeight_dialog.dialog("close");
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
                     item.ratedCurrentList=list[i].ratedCurrentList;
                     item.ratedVoltage=list[i].ratedVoltage;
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
            
             $("#ratedVoltageTxt").val( ui.item.ratedVoltage);
             setRatedCurrentList(ui.item.ratedCurrentList.split(','));
             
            
              return true;
           },   
     minLength: 2,
        
   });  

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
</script>

