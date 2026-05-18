<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
<meta name="description" content="edit" />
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
											
											<springform:form   method="post"  modelAttribute="productPlanDetailseqflow" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="seqCodeTxt" class="input-group-text ems-input-label">
																		  工序编码</label>
	
																		
																			
																				<springform:input type="text"  id='seqCodeTxt' path="seqCode"  placeholder="工序编码"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="seqIndexTxt" class="input-group-text ems-input-label">
																		  在加工流程中的顺序</label>
	
																		
																			
																				<springform:input type="text"  id='seqIndexTxt' path="seqIndex"  placeholder="在加工流程中的顺序"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="breakerCodeTxt" class="input-group-text ems-input-label">
																		  断路器型号(breaker.code)</label>
	
																		
																			
																				<springform:input type="text"  id='breakerCodeTxt' path="breakerCode"  placeholder="断路器型号(breaker.code)"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="workstationCodeTxt" class="input-group-text ems-input-label">
																		  工作站编码</label>
	
																		
																			
																				<springform:input type="text"  id='workstationCodeTxt' path="workstationCode"  placeholder="工作站编码"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nodeTypeTxt" class="input-group-text ems-input-label">
																		  RootNode=1;
SequenceNode=2;
WorkStation =3;
节点类型</label>
	
																		
																			
																				<springform:input type="text"  id='nodeTypeTxt' path="nodeType"  placeholder="RootNode=1;
SequenceNode=2;
WorkStation =3;
节点类型"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="plandetailIdTxt" class="input-group-text ems-input-label">
																		  对应product_plan_detail.id字段</label>
	
																		
																			
																				<springform:input type="text"  id='plandetailIdTxt' path="plandetailId"  placeholder="对应product_plan_detail.id字段"  class="form-control "  />
																				<i class="icon-retweet"></i>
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
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('seqCode',$('#seqCodeTxt').val());
					formdata.append('seqIndex',$('#seqIndexTxt').val());
					formdata.append('breakerCode',$('#breakerCodeTxt').val());
					formdata.append('workstationCode',$('#workstationCodeTxt').val());
					formdata.append('nodeType',$('#nodeTypeTxt').val());
					formdata.append('plandetailId',$('#plandetailIdTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/product/ajaxSaveProductPlanDetailseqflowDetail.ef";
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
          });//end click
});//end ready

</script>						

</body>
</html>