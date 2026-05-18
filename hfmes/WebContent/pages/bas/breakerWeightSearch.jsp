<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script> 

 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                 	  $("#grid-table").jqGrid('setGridParam', { postData: {
                 	    	productCode:$.trim($("#productCodeId").val()),
                 	    	ratedCurrent: $.trim($("#ratedCurrentId").val()),
                     	    startIndex:0,
                     	   rowsPerPage:10
                  	     }});  
                 	  
                	  $("#grid-table").jqGrid("setGridParam", {
                		url : "<%=request.getContextPath()%>/bas/ajaxSearchBreakerWeightList.ef",  
              			datatype : "json",
              			search : true,
              			mtype : "post"
              		 }).trigger("reloadGrid");
                	  return false;
                  });
              });
           
        </script> 
 <script type="text/javascript">

$("#productCodeId").autocomplete({
	   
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
                     item.ratedCurrentList=list[i].ratedCurrentList;
                     toList[i]=item;
                }                                           
                 response(toList );      
             }
           });
         },
         select: function( event, ui ) {
        	 
        	 
             var s= ui.item.label;
             $("#productCodeId").val( ui.item.value);
            
             
             //setRatedCurrentListForSearch(ui.item.ratedCurrentList.split(','));
             
            
              return true;
           },   
     minLength: 2,
        
   });  
 
function setRatedCurrentListForSearch(arrList){
	   var oldv=$("#ratedCurrentId").val();
	   $("#ratedCurrentId").empty();
	   $("#ratedCurrentId").append("<option value='' selected='selected'></option>"); 
	   for(i=0;i<arrList.length;i++){
		   if(i==0)	{   
	            $("#ratedCurrentId").append("<option value='"+arrList[i]+"' selected='selected'>"+arrList[i]+"</option>"); 
		   }else{
			   $("#ratedCurrentId").append("<option value='"+arrList[i]+"'>"+arrList[i]+"</option>"); 
		   }
		   
	   }
	    
}
</script>
     <div class="accordion" id="accordion-parent">
        <div class="accordion-group">
				   
					<div class="accordion-heading">
						 <a class="accordion-toggle" data-toggle="collapse" data-parent="#accordion-parent" href="#status-according">查询条件</a>
					</div>
					<p  class='ems-small-dot-blue'></p>
					
				 <form>
					<div id="status-according" class="accordion-body in collapse">
						<div class="accordion-inner  row">	
						                <div class="col-sm-4">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">产品型号</span>
									               <input type="text" id="productCodeId"  class="form-control" > 
									           </div>
									    </div>						
									    <div class="col-sm-3">
									         <div class="input-group">
									         	 <span class="input-group-text ems-input-label">额定电流(A)</span>
									               <select  id="ratedCurrentId"  class="form-control"  > 
									               </select>
									           </div>
									    </div>
									   
									   <div class="col-sm-3">
									         <button class="btn btn-primary" id='ajaxSearchBtn' >
												<i class="icon-ok "></i>
												 查询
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
