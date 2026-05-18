<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="platform" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='eidTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='eversionTxt'  path="version" class="form-control"  />
											
											
											
											
												
												<div class='input-group' style='margin:8px'>
																		<label for="factoryCodeTxt" class="input-group-text ems-input-label">
																		  工厂编码</label>
	
																		
																			
																			    <springform:select id='efactoryCodeTxt' path="factoryCode"  itemLabel="nameCn"  
                                                                                     itemValue="code"  items="${factoryList}" >
																			    </springform:select>
																				
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="eproductlineCodeTxt" class="input-group-text ems-input-label">
																		  生产线编码</label>
	
																		
																			
																				<springform:select path="productlineCode"  id="eproductlineCodeTxt"  items="${productlineList}"    
																				itemLabel="nameCn"  
                                                                                      itemValue="code">
																		        </springform:select>   
																			
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="ecodeTxt" class="input-group-text ems-input-label">
																		  编码</label>
	
																		
																			
																				<springform:input type="text"  id='ecodeTxt' path="code"  placeholder="编码"  class="form-control "  />
																				
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="eserialNumTxt" class="input-group-text ems-input-label">
																		  序列号</label>
	
																		
																			
																				<springform:input type="text"  id='eserialNumTxt' path="serialNum"  placeholder="序列号"  class="form-control "  />
																				
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="eisActiveTxt" class="input-group-text ems-input-label">
																		  启用</label>
	
																		
																			
																				
																				<springform:checkbox  id='eisActiveTxt' path="isActive"   class="form-control "  />
																				
																			
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="eplatformTypeTxt" class="input-group-text ems-input-label">
																		  托盘类型</label>
	
																		
																			
																			    <springform:select id='eplatformTypeTxt' path="platformType" itemLabel="nameCn"  
                                                                                     itemValue="value"  items="${platformTypeList}" >
																			    </springform:select>
																				
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="eplatformLengthTxt" class="input-group-text ems-input-label">
																		  托盘长度(mm)</label>
	
																		
																			
																				<springform:input type="text"  id='eplatformLengthTxt' path="platformLength"  placeholder="工位长度(mm)"  class="form-control "  />
																				
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="eplatformWidthTxt" class="input-group-text ems-input-label">
																		  托盘宽度</label>
	
																		
																			
																				<springform:input type="text"  id='eplatformWidthTxt' path="platformWidth"  placeholder="托盘宽度"  class="form-control "  />
																				
																			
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
                   
					formdata.append('id',$('#eidTxt').val());
					
					formdata.append('code',$('#ecodeTxt').val());
					formdata.append('version',$('#eversionTxt').val());
					
					formdata.append('productlineCode',$('#eproductlineCodeTxt').val());
					formdata.append('factoryCode',$('#efactoryCodeTxt').val());
					formdata.append('platformLength',$('#eplatformLengthTxt').val());
					formdata.append('platformType',$('#eplatformTypeTxt').val());
					formdata.append('platformWidth',$('#eplatformWidthTxt').val());
					formdata.append('serialNum',$('#eserialNumTxt').val());
					if($('#eisActiveTxt').is(':checked')){	   
						formdata.append('isActive',true);
	                }else{
	                
	                	formdata.append('isActive',false);
	                } 
					

                    var actionUrl= "<%=request.getContextPath()%>/bas/ajaxSavePlatformDetail.ef";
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
				        	    edit_platform_dialog.dialog("close");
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

 <script>
       
        /***选择工厂，自动返回生产线***/
        $("#efactoryCodeTxt").change(function (){
        	 
              var  formdata = new FormData();
              
             
              
             formdata.append('factoryCode',$('#efactoryCodeTxt').val());
 
              var actionUrl= "<%=request.getContextPath()%>/bas/getproductlineByFactory.ef";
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
                       //var arrlist=JSON.parse("[{code:'a',value:1},{code:'b',value:2}]");
                       //var arrlist=eval("[{code:'a',value:1},{code:'b',value:2}]");
                       
                       var arrlist=eval(data);
                       $("#eproductlineCodeTxt").empty();
                       $("#eproductlineCodeTxt").append("<option value='-1'></option>")
                       for(i=0;i<arrlist.length;i++){
                    	   //Message.showWarning(arrlist[i].code);
                           $("#eproductlineCodeTxt").append("<option value='"+arrlist[i].code+"'>"+arrlist[i].nameCn+"</option>");
                       }
                       
                   }  
               });   
        });
        
 </script>       

