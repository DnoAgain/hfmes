<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
 
<style>
.platformDiv {
	float: left;
	width: 60px;
	line-height:60px;
	height: 50px;
	border: 4px solid #F0F8FF;
	font-size: 10pt;
	text-align:center;
	border-right: 1 none;
	margin-left: -2px;
	margin-top: -1px;
	border-bottom: 1;
	background: #19ad4d;;
	color: #FFFFFF;
	font-family: 黑体;
	filter: progid:DXImageTransform.microsoft.engrave(bias=0.5);
}
</style>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="productlineWorkstation" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											<springform:input type="hidden" id='macAddrTxt'  path="macAddr" class="form-control"  />
											
											   
												
											    <div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  工位编码</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code" readonly="true"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
											
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  工位名</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  readonly="true"   class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="rfidTxt" class="input-group-text ems-input-label">
																		  RFID编码</label>
	
																		
																			
																				<input type="text"  id='rfidTxt'     readonly="true" class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="macAddrTxt" class="input-group-text ems-input-label">
																		  请选择RFID</label>
	
																		<div class="col-xs-12 col-sm-6">
																			
																				
																				<c:forEach var="pt"  items="${platformList}">   
																				    <label id="${pt.serialNum}" class="platformDiv" onclick="clickRFID(this)" groupAttr="pt">${pt.serialNum}</label>
																				</c:forEach>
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
												
									      	
									      
									      <div id='messageDiv'>点击［保存］按钮后，在控制柜按住［站位确认］按钮3秒，系统才会确认。</div>
												
										   </div>									
												
									</springform:form >
								</div>

										
						</div><!-- /widget-body -->
						</div><!-- /signup-box -->

<script type="text/javascript">
function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);;
}

function clickRFID(e){
	
	var org= $("#"+e.id).css("background-color");
	org=rgb2hex(org);
	
	/*list=$("[groupAttr='pt']");
	Message.showWarning("list len="+list.length);
	for(i=0;i<list.length;i++){
		list[i].css("background-color","#19ad4d");
	}*/
	
	$("[groupAttr='pt']").each(function(){
		$("#"+this.id).css("background-color","#19ad4d");
	});
	
	
	if(org=='#100f0f'){
		$("#"+e.id).css("background-color","#19ad4d");
	}
	if(org=='#19ad4d'){
		$("#"+e.id).css("background-color","#100f0f");
		$("#rfidTxt").val(e.id);
	}
}

function rgb2hex(rgb) {
	rgb = rgb.match(/^rgb\((\d+),\s*(\d+),\s*(\d+)\)$/);
	function hex(x) {
		return ("0" + parseInt(x).toString(16)).slice(-2);
	}
	return "#" + hex(rgb[1]) + hex(rgb[2]) + hex(rgb[3]);
}
</script>
<script type='text/javascript'>
var readPLCConfrimRFIDSettingTimer;
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){
                    if($('#rfidTxt').val()==''){
                    	Message.showWarning("请设置托盘号");
                    	return;
                    }
                    var  formdata = new FormData();
                   
					formdata.append('macAddr',$('#macAddrTxt').val());
					formdata.append('rfid',$('#rfidTxt').val());
					
					
                   

                    var actionUrl= "<%=request.getContextPath()%>/plc/confirmStationRFID.ef";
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
				        		readPLCConfrimRFIDSettingTimer=setInterval('readPLCConfrimRFIDSetting();', 3000); 
				        		
				        		
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready



function readPLCConfrimRFIDSetting(){
	
	
	   var  formdata = new FormData();
	   formdata.append('macAddr',$('#macAddrTxt').val());
		formdata.append('rfid',$('#rfidTxt').val());

	   var actionUrl= "<%=request.getContextPath()%>/plc/getConfirmWorkstationRFID.ef";

	   jQuery.ajax( {  
	   type:"POST",
	   url : actionUrl,  
	   data : formdata , /*formdata,*/  
	   user : "json",  
	   cache : false,  
	   processData : false,
	   contentType : false,  
	   error : function() {  				              
	       Message.showWarning("网络故障！");
	   },  
	   success : function(data) {
	   	        if(data=='YES'){
	   	        	/*****PLC成功接受移动指令***/
	   	        	window.clearInterval(readPLCConfrimRFIDSettingTimer);
	   	            showNotify();
	        	    edit_productlineWorkstation_dialog.dialog("close");
	   	  	  
	   	        }
			   	
	   	                                          
	     }
	   });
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

