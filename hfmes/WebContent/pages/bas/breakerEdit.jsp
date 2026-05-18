<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<head>
	<style>
      #submit{
          clear: both;
      }
      #barcodeTarget,
      #canvasTarget{
        margin-top: 20px;
      } 
      
    
    </style>
    
    <script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery-barcode.min.js"></script>
    <script type="text/javascript"  src="<%=request.getContextPath()%>/plugins/barcode/jquery.PrintArea.js"></script>
</head>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="breaker" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											<input id="oldBreakcodeTxt" value="${oldBreakcode}" type="hidden">
											
											<div class='input-group' style='margin:8px'>
																	<label for="codeTxt" class="input-group-text ems-input-label">
																	  断路器编码</label>

																	<div class="col-xs-10 col-sm-3" >
																		<c:choose>
																		    <c:when test="${breaker.id>0}">
																				    
																						<springform:input type="text" id='codeTxt'  path="code" readonly="true"  class="form-control" placeholder="Breaker Code" />
																						
																					</span>
																			</c:when>
																		    <c:otherwise>
																		       
																				<springform:input type="text" id='codeTxt'  path="code" class="form-control" />
																			</span>
																		    </c:otherwise>
																	    </c:choose>
																	</div>
																	<label for="ratedVoltageTxt" class="col-xs-4 col-sm-2 control-label no-padding-left">
																	 额定电压(kv)</label>

																	<div class="col-xs-4 col-sm-2 no-padding-left">
																		<span class="block input-icon input-icon-right ">
																			<springform:select id='ratedVoltageTxt' path="ratedVoltage" items="${ratedVoltages}" itemValue="value" itemLabel="nameCn">
																		       
																		    </springform:select>
																			
																		</span>
																	</div>
											</div>
											
											
											
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameCnTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.chineseName'/></label>

																	<div class="col-xs-10 col-sm-6">
																		
																			<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder=""  class="form-control "  />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											<div class='input-group' style='margin:8px'>
																	<label for="highlandCheckbox" class="col-xs-5 col-sm-3 control-label no-padding-right">
																	 适用高海拔</label>

																	<div class="col-xs-2 col-sm-1">
																		
																			<springform:checkbox id="highlandCheckbox"  path='highland'  class="form-control"/>
																		</span>
																	</div>
																	<label for="functioncarCheckbox" class="col-xs-4 col-sm-2 control-label no-padding-left">
																	 属于隔离车</label>

																	<div class="col-xs-2 col-sm-1">
																		
																			<springform:checkbox id="functioncarCheckbox"  path='functioncar'  class="form-control"/>
																		</span>
																	</div>
																	
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="pollChoiceTxt" class="input-group-text ems-input-label">
																	  极柱选择</label>

																	<div class="col-xs-10 col-sm-6">
																		
																			<springform:select  id='pollChoiceTxt' path="pollChoice"  
																			 items="${pollChoices}"  itemValue="value" itemLabel="nameCn"  class="form-control "  />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											<%-- <div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.englishName'/></label>

																	
																		
																			<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder=""  class="form-control "  />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div> --%>
											
											
											
											<div class='input-group' style='margin:8px'>
																	<label for="frameListTxt" class="input-group-text ems-input-label">
																	  框架型号序列</label>

																	<div class="col-xs-10 col-sm-6">
																		
																			<springform:select id='frameListTxt' path="frameList"  placeholder=""  class="form-control "  
																			 items="${frameSerial}" itemValue="value" itemLabel="nameCn"/>
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											
	                                          
	                                          
	                                          <%-- <div class='input-group' style='margin:8px'>
																	<label for="barcodeTxt" class="input-group-text ems-input-label">
																	 条形码</label>
																	  <div class="col-xs-12 col-sm-5" id="barcodeloc">
																			 <div class="input-group  col-xs-12 col-sm-5">
		                                                                         <springform:input type="text" id='barcodeTxt'  path="barcode" class="form-control  barcode_input"  />
																						      <span class="input-group-btn">
																						         <button type="button" class="btn btn-sm btn-primary  " id="printBarCodeBtn">
		                                                                                            <span class="glyphicon  glyphicon-print" aria-hidden="true"></span>打印
		                                                                                         </button>
																						      </span>
		                                                                      </div><!-- /input-group -->
																	 </div>
																	 <div id="barcodeTarget" class="barcodeTarget" ></div>
																		    
																	<!-- end bar code -->
	                                          </div> --%>
	
											
											
											
											<%-- <div class='input-group' style='margin:8px'>
																	<label for="codeTxt" class="input-group-text ems-input-label">
																	  工作耐受电压(kv)</label>

																	
																		
																			<springform:input type="text" id='withstandVoltageTxt'  path="withstandVoltage" class="form-control"  
																			onkeypress="return event.keyCode >= 48 && event.keyCode <= 57 || event.keyCode==46"/>
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div> --%>
											
											<%-- <div class='input-group' style='margin:8px'>
																	<label for="codeTxt" class="input-group-text ems-input-label">
																	  额定电流(A)</label>

																	
																		
																			<springform:input type="text" id='ratedCurrentTxt'  path="ratedCurrent" class="form-control" 
																			onkeypress="return event.keyCode >= 48 && event.keyCode <= 57 || event.keyCode==46" />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div> --%>
											
											<div class='input-group' style='margin:8px'>
																	<label for="ratedCurrentListTxt" class="input-group-text ems-input-label">
																	  额定电流序列(A)</label>

																	<div class="col-xs-12 col-sm-6">
																		
																			<springform:select id='ratedCurrentListTxt'  path="ratedCurrentList" class="form-control" 
																			  items="${ratedCurrentSerial}" itemValue="value" itemLabel="nameCn"/>
																			
																		</span>
																	</div>
																	
											</div>
											
											<div class='input-group' style='margin:8px'>
											                        <label for="ratedFrequencyTxt" class="col-xs-5 col-sm-3 control-label no-padding-right">
																	  额定频率(Hz)</label>

																	<div class="col-xs-4 col-sm-2">
																		
																		    <springform:select id='ratedFrequencyTxt'  path="ratedFrequency" class="form-control"  items="${ratedFrequencies}" itemValue="value" itemLabel="nameCn">
																		    </springform:select>
																		</span>
																	</div>
																	<label for="codeTxt" class="col-xs-4 col-sm-2 control-label no-padding-left">
																	  雷电冲击耐受电压(KV)</label>

																	<div class="col-xs-4 col-sm-2">
																		
																			<springform:select id='impulseWithstandVoltageTxt'  path="impulseWithstandVoltage" class="form-control"  items="${impluseVoltages}" itemValue="value" itemLabel="nameCn">
																		    </springform:select>
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											
											
											
											
											
											
											<div class='input-group' style='margin:8px'>
																	<label for="openingMintimeTxt" class="col-xs-5 col-sm-3 control-label no-padding-right">
																	 分闸最短时间(ms)</label>

																	<div class="col-xs-4 col-sm-2">
																		
																		
																			<springform:select  id='openingMintimeTxt'  path="openingMintime" class="form-control" 
																			   items="${switchoffMins}" itemValue="value"  itemLabel="nameCn"
																			/>
																			
																		</span>
																	</div>
																	<label for="openingMaxtimeTxt" class="col-xs-4 col-sm-2 control-label no-padding-left">
																	  分闸最大时间(ms)</label>

																	<div class="col-xs-4 col-sm-2">
																		
																			<springform:select  id='openingMaxtimeTxt'  path="openingMaxtime" class="form-control"  
																			items="${switchoffMaxs}" itemValue="value"  itemLabel="nameCn" />
																			
																		</span>
																	</div>
																	
											</div>
											
											
											
											<div class='input-group' style='margin:8px'>
																	<label for="closingMintimeTxt" class="col-xs-5 col-sm-3 control-label no-padding-right">
																	  合闸最短时间(ms)</label>

																	<div class="col-xs-4 col-sm-2">
																		
																			<springform:select   id='closingMintimeTxt'  path="closingMintime" class="form-control" 
																			items="${switchonMins}" itemValue="value"  itemLabel="nameCn" />
																		</span>
																	</div>
																	<label for="closingMaxtimeTxt" class="col-xs-4 col-sm-2 control-label no-padding-left">
																	合闸最大时间(ms)</label>

																	<div class="col-xs-4 col-sm-2">
																		
																			<springform:select  id='closingMaxtimeTxt'  path="closingMaxtime" class="form-control" 
																			items="${switchonMaxs}" itemValue="value"  itemLabel="nameCn"/>
																			
																		</span>
																	</div>
											</div>
											
											
											
											<%-- <div class='input-group' style='margin:8px'>
																	<label for="codeTxt" class="input-group-text ems-input-label">
																	 额定峰值耐受电流(KA)</label>

																	
																		
																			<springform:input type="text" id='ratedPeakwithstandCurrentTxt'  path="ratedPeakwithstandCurrent" class="form-control" 
																			onkeypress="return event.keyCode >= 48 && event.keyCode <= 57 || event.keyCode==46" />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div> --%>
											
											<div class='input-group' style='margin:8px'>
																	<label for="codeTxt" class="input-group-text ems-input-label">
																	 额定短路电流持续时间(s)</label>

																	<div class="col-xs-4 col-sm-2">
																		
																			<springform:select type="text" id='ratedShortcuttimeTxt'  path="ratedShortcuttime" class="form-control" 
																			items="${ratedshortcutDurations}" itemValue="value"  itemLabel="nameCn" />
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											
											
											
											
											
											
											<%-- <div class='input-group' style='margin:8px'>
																	<label for="codeTxt" class="input-group-text ems-input-label">
																	 触臂长度(mm)</label>

																	
																		
																			<springform:input type="text" id='contactarmLengthTxt'  path="contactarmLength" class="form-control"  
																			onkeyup="value=value.replace(/[^\d]/g,'')" onbeforepaste="clipboardData.setData('text',clipboardData.getData('text').replace(/[^\d]/g,''))"/>
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div> --%>
											
											
											<%-- <div class='input-group' style='margin:8px'>
																	<label for="lockTxt" class="input-group-text ems-input-label">
																	 含合闸闭锁电磁铁</label>

																	
																		
																			<springform:checkbox id="lockCheckbox"  path='lock'  class="form-control"/>
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											 --%>
											
											
											
											
											
											
									        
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
	 Message.showSuccessInfo("保存成功",1000);
}
</script>	
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){
               
                    var  formdata = new FormData();
                    
                   
                    
                    /* if($('#lockCheckbox').is(':checked')){
                	       
                  	   formdata.append('lock',true);
                    }else{
                	      
                  	   formdata.append('lock',false);
                     }  */
                   
                    if($('#highlandCheckbox').is(':checked')){
              	       
	                  	   formdata.append('highland',true);
	                   }else{
	                	      
	                  	   formdata.append('highland',false);
	                  } 
					
					if($('#functioncarCheckbox').is(':checked')){
	             	       
	                  	   formdata.append('functioncar',true);
	                   }else{
	                	      
	                  	   formdata.append('functioncar',false);
	                  } 
                    
                    formdata.append('code',$('#codeTxt').val().toUpperCase());
                    formdata.append('nameCn',$('#nameCnTxt').val());
                    //formdata.append('nameEn',$('#nameEnTxt').val());
                    formdata.append('id',$('#idTxt').val());
                    formdata.append('version',$('#versionTxt').val());
                    
                    formdata.append('frameList',$('#frameListTxt').val());
                   
                    
                    //formdata.append('barcode',$('#barcodeTxt').val());
                    formdata.append('ratedVoltage',$('#ratedVoltageTxt').val());
                    ;
                    formdata.append("pollChoice",$("#pollChoiceTxt").val())
                    
                    
                    formdata.append('ratedCurrentList',$('#ratedCurrentListTxt').val());
                    
                    formdata.append('impulseWithstandVoltage',$('#impulseWithstandVoltageTxt').val());
                    formdata.append('ratedFrequency',$('#ratedFrequencyTxt').val());
                    
                    /****额定峰值耐受电流＝额定关合电流＝额定短路开断电流＊2.5＝额定短时耐受电流*2.5,  额定短时耐受电流=额定短路开断电流****/
                    //formdata.append('ratedMakingcurrent',$('#ratedMakingcurrentTxt').val());
                    formdata.append('openingMintime',$('#openingMintimeTxt').val());
                    formdata.append('openingMaxtime',$('#openingMaxtimeTxt').val());
                    formdata.append('closingMintime',$('#closingMintimeTxt').val());
                    formdata.append('closingMaxtime',$('#closingMaxtimeTxt').val());
                    //formdata.append('ratedPeakwithstandCurrent',$('#ratedPeakwithstandCurrentTxt').val());
                    formdata.append('ratedShortcuttime',$('#ratedShortcuttimeTxt').val());
                    
                    //formdata.append('contactarmLength',$('#contactarmLengthTxt').val());
                    formdata.append('oldBreakcode',$('#oldBreakcodeTxt').val());
                    
                    
                   
                    
                    
                    
                    
                    
                    
                    
                    var actionUrl= "<%=request.getContextPath()%>/bas/ajaxSaveBreakerDetail.ef";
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
				        	   edit_breaker_dialog.dialog("close");
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>						
    <script type="text/javascript">
      var dataUrl;
      function generateBarcode(){
        var value = $("#barcodeTxt").val();
        
        /***
          barcode: ean8,ean13,upc,std25,int25,code11,code39,code93,code128,codabar,msi,datamatrix
        ***/
       
        var btype = "code128";
        /**
          render: css, bmp,svg,canvas
        **/
        var renderer = "css";
        
		
		
        var settings = {
          output:renderer,
          bgColor: '#FFFFFF',
          color: '#000000',
          barWidth: 2,
          barHeight: 50,
          moduleSize: 50,
          posX: -50,
          posY: 20,
          addQuietZone: 1
        };
     
         $("#barcodeTarget").html("").show().barcode(value, btype, settings);

       
        
        
      }
      
      function printdiv(printpage)
      {
    	  
    	  //$("#printbarcode").printArea(); 
    	  
    	  generateBarcode();
    	  
    	  $("#barcodeTarget").printArea(); 
    	  
    	 
    /*   var headstr = "<html><head><title></title></head><body>";
      var footstr = "</body>";
      var newstr = document.all.item(printpage).innerHTML;
      var oldstr = document.body.innerHTML;
      document.body.innerHTML = headstr+newstr+footstr;
      window.print();
      document.body.innerHTML = oldstr;
      return false; */
     
      
    	
          
      }
      
     
      
      
      
      $(function(){
       /* $('input[name=btype]').click(function(){
          if ($(this).attr('id') == 'datamatrix') showConfig2D(); else showConfig1D();
        });
        $('input[name=renderer]').click(function(){
          if ($(this).attr('id') == 'canvas') $('#miscCanvas').show(); else $('#miscCanvas').hide();
        });
        generateBarcode();*/
      });
     
     
     /*小键盘不用*/
    /*
    document.getElementById('tt').onfocus = function(){
          var shell = new ActiveXObject("wscript.shell");
          shell.run("osk.exe");
      } **/
      
      $(function (){
    	  $("#printBarCodeBtn").click(function (){
    		  Message.showWarning("bbb");
    		  printdiv();
    	  });
    	 /*  $("#barcodeTxt").change( function ()
    	  {
    		  Message.showWarning("aaa");
    	  }); */
      });
      
    </script>
