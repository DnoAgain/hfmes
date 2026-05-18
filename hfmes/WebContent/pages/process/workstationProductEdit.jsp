<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="workstationProduct" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  产品序列号</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="产品序列号"  class="form-control "  />
																				
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="workstationCodeTxt" class="input-group-text ems-input-label">
																		  工作站号</label>
	
																		
																			
																				<%-- <springform:input type="text"  id='workstationCodeTxt' path="workstationCode"  placeholder="工作站号"  class="form-control "  /> --%>
																				<springform:select  path="workstationCode" items="${plwList}" itemLabel="nameCn"  
                                                                        itemValue="code"  class="form-control" id="workstationCodeTxt"></springform:select>  
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="factoryCodeTxt" class="input-group-text ems-input-label">
																		  工厂编号</label>
	
																		
																			
																				<%-- <springform:input type="text"  id='factoryCodeTxt' path="factoryCode"  placeholder="产品序列号"  class="form-control "  /> --%>
																				  <springform:select path="factoryCode"  id="factoryCodeTxt"  items="${factoryList}"    itemLabel="nameCn"  
                                                                                      itemValue="code">
																		        </springform:select>
																			
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="productlineCodeTxt" class="input-group-text ems-input-label">
																		  生产线编号</label>
	
																		
																			
																				<%-- <springform:input type="text"  id='productlineCodeTxt' path="productlineCode"  placeholder="产品序列号"  class="form-control "  /> --%>
																				<springform:select path="productlineCode"  id="eproductlineCodeTxt"  items="${productlineList}"    itemLabel="nameCn"  
                                                                                      itemValue="code">
																		        </springform:select> 
																			
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="arriveDatetimeTxt" class="input-group-text ems-input-label">
																		  到达时间</label>
	
																		<div class="col-xs-10 col-sm-3">
																				<%-- <springform:input type="text"  id='actualEndTimeTxt' path="actualEndTime"  placeholder="安装结束时间"  class="form-control "  /> --%>
																			<div class="input-group date form_date" data-date="" data-date-format="yyyy/MM/dd" data-link-field="dtp_input2" data-link-format="yyyy-mm-dd">
                                                                                    <input id="arriveDatetimeTxt" class="form-control"   size="16" type="text" value=""  readonly>
                                                                                      
					                                                                  <span class="input-group-text"><span class="glyphicon glyphicon-calendar"></span></span>
                                                                                   </div>
                                                                                   <input type="hidden" id="dtp_input2" value="" />
                                                                                   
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
<script src="<%=request.getContextPath()%>/plugins/tipwindow/js/jquery.messagetip.js" type="text/javascript"></script>
<script type='text/javascript'>
//var pp=${workstationProduct.workstationCode};
//Message.showWarning(pp);
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('workstationCode',$('#workstationCodeTxt').val());
					formdata.append('arriveDatetime',$('#arriveDatetimeTxt').val()+" "+$("#arriveDatetimeHhMmTxt").val()+":00");
					formdata.append('factoryCode',$('#factoryCodeTxt').val());
					formdata.append('productlineCode',$('#eproductlineCodeTxt').val());
					
					if($('#arriveDatetimeTxt').val()==''||$("#arriveDatetimeHhMmTxt").val()==''){
						Message.showWarning("到达时间不为空！")
						return;
					}
					
					var actionUrl2= "<%=request.getContextPath()%>/process/ajaxCheckWorkstationProductcode.ef";
                    jQuery.ajax( {  
					type:"POST",
			        url : actionUrl2,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function() {  				              
			            Message.showWarning("操作不成功！");
			        },  
			        success : function(data) {
			        	
			        	if(data=='0'){
			        		Message.showWarning("产品序列号要匹配！");
			        	}else if(data=='1'){
			        	
			        	var actionUrl= "<%=request.getContextPath()%>/process/ajaxSaveWorkstationProductDetail.ef";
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
				        	   $('#messageDiv').html('保存成功');
				             }  
				        	
				        }  
				       });  
			        	}
			        }
                    });

                    
                    
                     
          });//end click
});//end ready

</script>		

				
<script type="text/javascript">
var actualStartTime=  "${workstationProduct.arriveDatetime}";
var actualStartHhMm="";
if(actualStartTime.length>1){
   actualStartHhMm= actualStartTime.substr(10,6);
}
jQuery(function($){	
	if(actualStartTime.length>1){
		actualStartTimeDate= actualStartTime.substr(0,10);
		actualStartTimeDate = actualStartTimeDate.replace(/-/g,"/");
		$("#arriveDatetimeTxt").val(actualStartTimeDate);
		arriveDatetimeHhMmTxt= actualStartTime.substr(10,6);
		$("#arriveDatetimeHhMmTxt").val(arriveDatetimeHhMmTxt);
	}
	
	
});

/***hh:mm(08:09) 取得小时***/
function getHourFromHHMM(hm){
	//hm= actualStartHhMm;
	if(hm.length>5){
	  hh= hm.substr(0,3);
	  return Number(hh);
	}else{
		return (new Date()).getHours();
	}
	
}
/***hh:mm(09:09) 取得分钟***/
function getMinuteFromHhMm(hm){
	//hm= actualStartHhMm;
	if(hm.length>5){
	  mm= hm.substr(4,2);
	  return Number(mm);
	}else{
		return (new Date()).getMinutes();
	}
	
	
}



    $('.form_datetime').datetimepicker({
        language:  'zh-CN',
        weekStart: 1,
        todayBtn:  1,
		autoclose: 1,
		todayHighlight: 1,
		startView: 2,
		forceParse: 0,
        showMeridian: 1,
        todayHighlight:true
    });
	$('.form_date').datetimepicker({
        language:  'zh-CN',
        weekStart: 0,
        todayBtn:  1,
		autoclose: 1,
		todayHighlight: 1,
		startView: 2,
		minView: 2,
		forceParse: 0
    });
	$('.form_time').datetimepicker({
        language:  'zh-CN',
        weekStart: 1,
        todayBtn:  0,
		autoclose: 1,
		todayHighlight: 1,
		startView: 1,
		minuteStep:5,
		minView: 0,
		maxView: 1,
		forceParse: 0
    });
</script>

<script type="text/javascript">
  
 $("#arriveDatetimeHhMmTxt").timepicki(
{
			initHour:getHourFromHHMM(actualStartHhMm),
			initMinute:getMinuteFromHhMm(actualStartHhMm)
}); 

</script>  

<script>
       
        /***选择生产线，自动返回工序***/
        $("#factoryCodeTxt").change(function (){
        	 
              var  formdata = new FormData();
              
              //Message.showWarning($('#factoryCodeTxt').val());
              
             formdata.append('factoryCode',$('#factoryCodeTxt').val());
 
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
                      //Message.showWarning("dddd");
                       var arrlist=eval(data);
                       $("#productlineCodeTxt").empty();
                       for(i=0;i<arrlist.length;i++){
                    	   //Message.showWarning(arrlist[i].code);
                           $("#eproductlineCodeTxt").append("<option value='"+arrlist[i].code+"'>"+arrlist[i].nameCn+"</option>")
                       }
                       
                   }  
               });   
        });
       
 </script>

