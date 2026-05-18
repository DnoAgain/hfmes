<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<html>
<%
  String breakcode=(String)request.getAttribute("breakcode");
  System.out.println("breakerpartsconfiglist.jsp cellvalue="+breakcode);
%>
<script>
   var breakcode='<%=breakcode%>';
   $('#codeTxt').val(breakcode);
   $('#codeTxt').attr("disabled",true);
</script>
<%@include file="/common/including.jsp"%> 
<head>
<%-- <meta name="description" content="edit" />
		<meta name="viewport" content="width=device-width, initial-scale=1.0" />

		<!-- basic styles -->
        <link rel="stylesheet" href="<%=request.getContextPath()%>/css/ems.css">
        <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/bootstrap.min.css"  /> 
        <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/font-awesome.min.css" />     	
		 
		<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-fonts.css" />
		<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace.min.css" />		
		<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-rtl.min.css" />
		<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-skins.min.css" />
		<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/jquery-ui-1.10.3.full.min.css" />
		
		<script src="<%=request.getContextPath()%>/external/jquery/jquery-1.11.0.js" type="text/javascript"></script>    
		<script src="<%=request.getContextPath()%>/external/bootstrap/js/bootstrap.min.js" type="text/javascript"></script>		
		<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script>	
		<script src="<%=request.getContextPath()%>/assets/js/ace-extra.min.js" type="text/javascript"></script>	
		<script src="<%=request.getContextPath()%>/assets/js/json/json2.js" type="text/javascript"></script>
		<script src="<%=request.getContextPath()%>/plugins/tipwindow/js/jquery-1.11.1.js" type="text/javascript"></script>
        <script src="<%=request.getContextPath()%>/plugins/tipwindow/js/jquery.messagetip.js" type="text/javascript"></script>
        <script src="<%=request.getContextPath()%>/plugins/tipwindow/js/jquery-1.8.3.min.js" type="text/javascript"></script>
 --%>		
		

		<!--[if IE 7]>
		  <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/font-awesome-ie7.min.css" />
		<![endif]-->
		<!--[if lte IE 8]>
		  <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/ace-ie.min.css" />
		<![endif]-->

		
		<!--[if lt IE 9]>
		<script src="<%=request.getContextPath()%>/assets/js/html5shiv.js"></script>
		<script src="<%=request.getContextPath()%>/assets/js/respond.min.js"></script>		
		<![endif]-->
</head>
<body>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="breakerPartsconfig" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		 断路器型号编码</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="配件配置编码 "  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="devicepartCodeTxt" class="input-group-text ems-input-label">
																		  断路器配件编码</label>
	
																		
																			
																				<springform:input type="text"  id='devicepartCodeTxt' path="breakerPart.code"  placeholder=" 配件编码"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  中文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder=" 中文名"  class="form-control "  readOnly="true" />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  英文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder=" 英文名"  class="form-control "  readOnly="true" />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="qtyTxt" class="input-group-text ems-input-label">
																		  数量</label>
	
																		
																			
																				<springform:input type="text"  id='qtyTxt' path="qty"  placeholder=" 数量"  class="form-control "  />
																				
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="unitTxt" class="input-group-text ems-input-label">
																		  单位</label>
	
																		
																			
																				<%-- <springform:input type="text"  id='unitTxt' path="unit"  placeholder=""  class="form-control "  /> --%>
																				<input type="text"  id='unitTxt'   class="form-control "  value="Pc"/> 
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

jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                    formdata.append('code',$('#codeTxt').val());
                    formdata.append('nameCn',$('#nameCnTxt').val());
                    formdata.append('nameEn',$('#nameEnTxt').val());
                    formdata.append('id',$('#idTxt').val());
                    formdata.append('version',$('#versionTxt').val());
                    formdata.append('devicepartCode',$('#devicepartCodeTxt').val());
                    formdata.append('qty',$('#qtyTxt').val());
                    formdata.append('unit',$('#unitTxt').val());

                    var actionUrl= "<%=request.getContextPath()%>/bas/ajaxSaveBreakerPartsconfigDetail.ef";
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
				        	   edit_breakerPartsconfig_dialog.dialog("close");
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>						

<script type="text/javascript">

$("#devicepartCodeTxt").autocomplete({
	   
    source: function( request, response ) {
           $.ajax({                                        
             url: "<%=request.getContextPath()%>/bas/getBreakerPartsList.ef",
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
                     var br= new Object();
                     br.label= list[i].code+"--"+list[i].nameCn;
                     br.value=  list[i].code;
                     br.nameEn= list[i].nameEn;
                     br.nameCn= list[i].nameCn;
                     br.breakerCode= list[i].code;
                     toList[i]=br;
                }                                           
                 response(toList );      
             }
           });
         },
         select: function( event, ui ) {
             var s= ui.item.label;
             
             var index1 = s.indexOf("--");
             s= s.substr(0,index1);
             $("#devicepartCodeTxt").val(ui.item.value);
             $('#nameCnTxt').val(ui.item.nameCn);
             $('#nameEnTxt').val(ui.item.nameEn);
             
              return true;
           },   
     minLength: 2,
        
   });     
</script>

</body>
</html>