<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <style>
.linkButton{
   width:98%;
   height:100px;
}
.wrap { 
table-layout:fixed; 
word-break: break-all; 
overflow:hidden; 
} 

.mydiv{
   
   height:110px;
   padding:10px;
   marign:20px;
}
.numlink{
   left:-10px !important;
   top:0px !important;
}
</style>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                	      //$("$#catetable").children().empty();
                	      $('[id^="link"]').remove();
                 	 getQaCategory();
                 	  
                	  
                	  return false;
                  });
              });
              function getQaCategory(){
            	  var  formdata = new FormData();
                  
					formdata.append('sn',$.trim($('#snId').val()));
                 	formdata.append('isbreaker','breaker');

                  var actionUrl= "<%=request.getContextPath()%>/qa/getCategoryBySn.ef";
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
				        		 
				        	}else{
				        	    $("#productCategoryId").val(getProductCategory($.trim($('#snId').val())));
				        	    refreshLinks(data.simpleObject);
				           }  
				        	
				        }  
				    });  
              }
              function getProductCategory(sn){
            	     var s=sn.substring(9,11);
            	     var t="";
            	     if(s=='24')t="DQS-12";
            	     if(s=='25')t="DQS-24";
            	     if(s=='26')t="DQS-40";
            	     if(s=='27')t="DQC-12";
            	     if(s=='28')t="DQC-24";
            	     if(s=='29')t="DQC-40.5";
            	     if(s=='30')t="DQC-38";
            	     if(s=='41')t="DQK-12";
            	     if(s=='42')t="DQK-24";
            	     if(s=='44')t="DQN-12";
            	     return  t;
              }
              
              function refreshLinks(clist){
            	       var count=0;
            	       for( i=0;i<clist.length;i++){
            	    	      if(clist[i].approver!=""){
            	    	    	  $("#catetable").append("<div class='col-xs-3 mydiv' id='linkdiv'><input type='hidden' id='auto"+clist[i].id+"' value='"+clist[i].autoinput+"'><div class='btn btn-success linkButton' id='btn"+clist[i].id+"'  onclick='linksub("+clist[i].id+")'><p><span class='glyphicon glyphicon-ok'/>"+clist[i].seqCode+"   "+clist[i].nameCn+ "</p><p class='wrap'>"+clist[i].nameEn+"</p><p><table width='100%'><tr><td align='left' width='50%'>自检员:"+clist[i].checker+" </td><td align='left' width='50%'>批准人:"+clist[i].approver+"</td></tr></table></p></div></div>");
            	    	      }else{
            	    	         $("#catetable").append("<div class='col-xs-3  mydiv' id='linkdiv'><input type='hidden' id='auto"+clist[i].id+"' value='"+clist[i].autoinput+"'><div class='btn btn-primary linkButton' id='btn"+clist[i].id+"'  onclick='linksub("+clist[i].id+")'><p>"+clist[i].seqCode+"   "+clist[i].nameCn+ "</p><p class='wrap'>"+clist[i].nameEn+"</p><p><table width='100%'><tr><td align='left' width='50%'>自检员:"+clist[i].checker+"</td><td width='50%' align='left'> 批准人:"+clist[i].approver+"</td></tr></table></p></div></div>");
            	          }
            	       }
              }
              function linksub(categoryid){
            	       
            	       var v= $("#auto"+categoryid).val();
            	       if(v=='1'){
            	    	      Message.showSuccessInfo("该项目由检验设备自动输入",1000);
            	    	      return ;
            	       }
            	       openQaRecordItem(categoryid);
              }
              
             
            	function openQaRecordItem(categoryid){
            		 
            		  var sFeatures = "height=600, width=810, scrollbars=yes, resizable=yes";
            			
            			
            			url="<%=request.getContextPath()%>/qa/qaRecordItems.ef?categoryid="+categoryid ;
            			
            			window.open( url, '_blank' );
            			
            			return false;
            	}
              
        </script> 
 
     <div class="accordion" id="accordion-parent">
        <div class="accordion-group">
				   
					<div class="accordion-heading">
						 <a class="accordion-toggle" data-toggle="collapse" data-parent="#accordion-parent" href="#status-according">输入产品</a>
					</div>
					<p  class='ems-small-dot-blue'></p>
					<%-- <form action="<%=request.getContextPath()%>/basdict/searchDataTypes.ef"> --%>
				 <%--  <form method="post"  action="<%=request.getContextPath()%>/basdict/ajaxSearchDataTypes.ef"> --%>
				 <form>
					<div id="status-according" class="accordion-body in collapse">
						<div class="accordion-inner  row">	
						                <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">产品SN</span>
									               <input type="text" id="snId"  class="form-control" placeholder="" name="qaCategoryCode"> 
									           </div>
									    </div>
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">产品大类</span>
									               <input type="text" id="productCategoryId"  class="form-control" readonly="true"> 
									           </div>
									    </div>							
									    
									   <div class="col-sm-3">
									         <button class="btn btn-primary" id='ajaxSearchBtn' >
												<i class="icon-ok "></i>
												 确认
											</button> 	
													
											<button class="btn" type="reset">
												<i class="icon-undo "></i>
												重置
											</button> 	
											
								       </div>
								      
								    </div> 
						</div>
					  </form> 	 
				</div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
