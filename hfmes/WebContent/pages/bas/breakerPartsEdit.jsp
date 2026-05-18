
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.proiot.bas.domain.Factory" %>
<%@page import="java.util.List"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<script>

  if($('#needRfidscanTxt').val()=='true'){
	  document.getElementById('checkbox3').checked=true;

  }else{
	  document.getElementById('checkbox4').checked=true;

  }
  if($('#needBarcodescanTxt').val()=='true'){
	  document.getElementById('checkbox1').checked=true;

  }else{
	  document.getElementById('checkbox2').checked=true;

  }
</script>


     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="breakerParts" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											<div class='input-group' style='margin:8px'>
																	<label for="codeTxt" class="input-group-text ems-input-label">
																	  配件编码</label>

																	
																		
																			<springform:input type="text" id='codeTxt'  path="code" class="form-control" placeholder="BreakerParts Code" />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameCnTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.chineseName'/></label>

																	
																		
																			<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="Chinese name"  class="form-control "  />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	  <spring:message code='Label.englishName'/></label>

																	
																		
																			<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="English Name"  class="form-control "  />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	  条形码</label>

																	
																		
																			<springform:input type="text"  id='barcodeTxt' path="barcode"   class="form-control "  />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div>		
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameCnTxt" class="input-group-text ems-input-label">
																	 分类</label>

																	
																		
																			<springform:input type="text"  id='category1Txt' path="category1"    class="form-control "  />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div>									
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	  数量单位</label>

																	
																		
																			<springform:input type="text"  id='unitTxt' path="unit"   class="form-control "  />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
<script type="text/javascript">
function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
}
</script>	

<script>
function check(obj){
   if(obj.id == 'checkbox1' && obj.checked == true){
      document.getElementById('checkbox2').checked = false;
      $('#needBarcodescanTxt').val($('#checkbox1').val());
     }
   else if(obj.id == 'checkbox2' && obj.checked == true){
      document.getElementById('checkbox1').checked = false;
      $('#needBarcodescanTxt').val($('#checkbox2').val());
     }

   }

function check2(obj){
	if(obj.id == 'checkbox3' && obj.checked == true){
	document.getElementById('checkbox4').checked = false;
	$('#needRfidscanTxt').val($('#checkbox3').val());
	}
	else if(obj.id == 'checkbox4' && obj.checked == true){
	document.getElementById('checkbox3').checked = false;
	$('#needRfidscanTxt').val($('#checkbox4').val());
	}

	} 
</script>													
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	是否需要扫描</label>

																	
																		
																			<springform:input type="hidden"  id='needBarcodescanTxt' path="needBarcodescan"   class="form-control "  />																	
																			<input type="checkbox" style= "height:25px;width:60px" id='checkbox1' value='true' onclick = 'check(this)' />是
																			<input type="checkbox" style= "height:25px;width:60px" id='checkbox2'  value='false' onclick = 'check(this)' />否
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
					
											<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	  是否需要RFID扫描</label>

																	
																		
																			<springform:input type="hidden"  id='needRfidscanTxt' path="needRfidscan"   class="form-control "  />
																			<input type="checkbox" style= "height:25px;width:60px" id='checkbox3' value='true' onclick = 'check2(this)' />是
																			<input type="checkbox" style= "height:25px;width:60px" id='checkbox4'  value='false' onclick = 'check2(this)' />否
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	 RFID编码</label>

																	
																		
																			<springform:input type="text"  id='rfidCodeTxt' path="rfidCode"   class="form-control "  />
																			
																		</span>
																	</div>
																	
																		
																	</div>
											</div>
											
											<div class='input-group' style='margin:8px'>
																	<label for="nameEnTxt" class="input-group-text ems-input-label">
																	  加工工位编码</label>

																	
																		
																			<input type="text"  id='loadLocationCodeTxt'    class="form-control "  >
																		</span>
																		
																		<table style="width:450px;" id="optionContainer">           
       
                                                                        </table>  

																		
																	</div>
																	
																		<a href="#" onclick="addRow($('#loadLocationCodeTxt').val())">添加工位</a>
																	</div>
											</div>

<script type="text/javascript">



$(document).ready(function(){
	addLocationsheader();
	locStr="${breakerParts.loadLocationCode}";
	
	if(locStr.length>0){
	   var locArray = locStr.split(",");
	   for(var i=0;i<locArray.length;i++){
		//Message.showWarning(locArray[i]);
		 addRow(locArray[i]);
      }
	}
});

function addLocationsheader(){  
	    
	  var newRow='<tr><td class="oz-form-topLabel">工位</td><td></td></tr>';  
	  $('#optionContainer').append(newRow);  
	  
	}
	
function getSelectedLocStr(){
	var locStr="";
	
	var rows= $("tr[id^='locRow']");
	
	for(i=0;i<rows.length;i++){
		      idstr = rows[i].id;
	          locStr= locStr+ idstr.substr(6);
	  		  if(i<(rows.length-1))locStr=locStr+",";
	 }
	
	return locStr;
}	

function addRow(locStr){  
	  
	  var newRow='<tr id="locRow'+locStr+'"><td class="oz-property" ><label id="locArr'+locStr+'">'+locStr+"</td><td><a href='#' onclick=delRow('"+locStr+"')>删除</a></td></tr>";  
	  $('#optionContainer').append(newRow);  
	  
	  $('#loadLocationCodeTxt').val("");
	 
	  
	}  


//删除行  
function delRow(locStr){  
  $("#locRow"+locStr).remove();  
 
}  
</script>
											 																																																																																																											        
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
                    locStations= getSelectedLocStr();
                    
                    
                    
                    //return;
                    
                    formdata.append('code',$('#codeTxt').val().toUpperCase());
                    formdata.append('nameCn',$('#nameCnTxt').val());
                    formdata.append('nameEn',$('#nameEnTxt').val());
                    formdata.append('id',$('#idTxt').val());
                    formdata.append('version',$('#versionTxt').val());
                    formdata.append('barcode',$('#barcodeTxt').val());
                    formdata.append('unit',$('#unitTxt').val());
                    formdata.append('needBarcodescan',$('#needBarcodescanTxt').val());
                    formdata.append('needRfidscan',$('#needRfidscanTxt').val());
                    //formdata.append('loadLocationCode',loadLocationCode);
                    formdata.append('loadLocationCode', locStations);
                    formdata.append('rfidCode',$('#rfidCodeTxt').val());
                    formdata.append('category1',$('#category1Txt').val());
                    
                   

                    var actionUrl= "<%=request.getContextPath()%>/bas/ajaxSaveBreakerPartsDetail.ef";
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
				        	   edit_breakerParts_dialog.dialog("close");
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>						

 <script type="text/javascript">

$("#loadLocationCodeTxt").autocomplete({
    source: function( request, response ) {
    	  
           $.ajax({                                        
             url: "<%=request.getContextPath()%>/bas/getProductLineWorkstationList.ef",
               type:"POST",    
             dataType: "json",
             data: {
                 nameCnPrefix: request.term
             },
             success: function( data ) {
               // Message.showWarning(data);
                var list = JSON.parse(data);
                 var toList = new Array();
                 for(i=0;i<list.length;i++){
                     var item= new Object();
                     item.label= list[i].code+"--"+list[i].nameCn;
                     item.value=  list[i].code;
                     item.nameCn=  list[i].nameCn;
                     item.nameEn= list[i].nameEn;
                     toList[i]=item;
                }                                           
                 response(toList );      
             }
           });
         },
         select: function( event, ui ) {
             var s= ui.item.label;
            
             $("#loadLocationCodeTxt").val( ui.item.value);
             $("#nameEnTxt").val(ui.item.nameEn);
             $("#nameCnTxt").val(ui.item.nameCn);
              return true;
           },   
     minLength: 2,
        
   });  
</script>
