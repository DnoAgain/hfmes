<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
 


     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="movement" class="form-horizontal" role="form">
											
											
											
											   
												
											    <div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  源工位编码</label>
	
																		
																			
																				<springform:input type="text"  id='fromwkCodeTxt' path="fromwk.code" readonly="true"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
											
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  源工位名</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="fromwk.nameCn"  readonly="true"   class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="macAddrTxt" class="input-group-text ems-input-label">
																		  RFID编码</label>
	
																		
																			
																				<springform:input type="text"  id='macAddrTxt' path="fromwk.macAddr"  readonly="true"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="macAddrTxt" class="input-group-text ems-input-label">
																		  目的工位编码</label>
	
																		
																			
																			    <!-- <input type="text" id="desWorkstationTxt" class="form-control " > -->
																				<springform:input type="text"  id='towkCodeTxt' path="towk.code"  readonly="true"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  目的工位名</label>
	
																		
																			
																				<springform:input type="text"  id='desnameCnTxt' path="towk.nameCn"  readonly="true"   class="form-control "  />
																				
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
	 Message.showSuccessInfo("保存成功",1000);;
}
</script>
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('code',$('#codeTxt').val().toUpperCase());
					formdata.append('productlineseqCode',$('#eproductlineseqCodeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					if($('#isActiveTxt').is(':checked')){	   
						formdata.append('isActive',true);
	                }else{
	                
	                	formdata.append('isActive',false);
	                } 
					
					if($('#haveComputerTxt').is(':checked')){	   
						formdata.append('haveComputer',true);
	                }else{
	                
	                	formdata.append('haveComputer',false);
	                } 
					
					//formdata.append('isActive',$('#isActiveTxt').val());
					formdata.append('macAddr',$('#macAddrTxt').val());
					formdata.append('productlineCode',$('#eproductlineCodeTxt').val());
					formdata.append('factoryCode',$('#efactoryCodeTxt').val());
					
					formdata.append("platformLength",$('#eplatformLengthTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/bas/ajaxSaveProductlineWorkstationDetail.ef";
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
				        	    edit_productlineWorkstation_dialog.dialog("close");
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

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
        
        /******生产线变化，选择工序****/
        $("#eproductlineCodeTxt").change(function (){
       	 
            var  formdata = new FormData();
            
           
            
           formdata.append('productlineCode',$('#eproductlineCodeTxt').val());

            var actionUrl= "<%=request.getContextPath()%>/bas/getproductlineSquenceListByLine.ef";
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
                     $("#eproductlineseqCodeTxt").empty();
                     for(i=0;i<arrlist.length;i++){
                  	   //Message.showWarning(arrlist[i].code);
                         $("#eproductlineseqCodeTxt").append("<option value='"+arrlist[i].code+"'>"+arrlist[i].nameCn+"</option>")
                     }
                     
                 }  
             });   
      });
       
 </script>

