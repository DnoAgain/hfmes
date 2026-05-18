<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                	  
                	  if($("#productlineCodeTxt").val()==''){
                		  Message.showWarning("生产线不为空！");
                		  return false;
                	  }
                	  
                      if($("#plandate1").val()==''||$("#plandate2").val()==''){
                          Message.showWarning("日期不为空！");
                          return false;
                      }
                       $("#grid-table").jqGrid('setGridParam', { postData: {
                             workstationCode: $("#workstationCodeTxt").val(),
                             startDate:$("#plandate1").val(),
                             endDate: $("#plandate2").val(),
                             productlineCode:$("#productlineCodeTxt").val(),
                             startIndex:0,
                            rowsPerPage:10
                           }});  
                       
                      $("#grid-table").jqGrid("setGridParam", {
                        url : "<%=request.getContextPath()%>/stats/ajaxSearchPartsStatsList.ef",  
                          datatype : "json",
                          search : true,
                          mtype : "post"
                       }).trigger("reloadGrid");
                      return false;
                  });
              });
           
        </script> 
 
     <div class="accordion" id="accordion-parent">
        <div class="accordion-group">
                  
                   <div class="accordion-heading">
                        <a class="accordion-toggle" data-toggle="collapse" data-parent="#accordion-parent" href="#status-according">查询条件</a>
                   </div>
                   <p  class='ems-small-dot-blue'></p>
                   <%-- <form action="<%=request.getContextPath()%>/basdict/searchDataTypes.ef"> --%>
                <%--  <form method="post"  action="<%=request.getContextPath()%>/basdict/ajaxSearchDataTypes.ef"> --%>
                <form>
                   <div id="status-according" class="accordion-body in collapse">
                   
                   <div class="row">
                                  <div class="col-sm-3">
                                            <div class="input-group">
                                                 <span class="input-group-text ems-input-label">所属企业</span>
                                                  <select   id="factoryCodeTxt" class="form-control" >        
                                                                       <option>请选择</option>                      
                                                                      <c:forEach var="factory" items="${factoryList}">
                                                                           <option value="${factory.code}">${factory.nameCn}</option>
                                                                        </c:forEach>
                                                  </select> 
                                              </div>
                                            </div>
                                           <div class="col-sm-3">
                                             <div class="input-group">
                                                 <span class="input-group-text ems-input-label">所属生产线</span>
                                                  <select   id="productlineCodeTxt" class="form-control" > 
                                                  <option value=""></option>   
                                                  </select> 
                                              </div>
                                             </div>   
                   </div>
                   <p>      </p>
                   
                       <div class="accordion-inner  row">
                       
                         <div class="col-sm-3">
                                            <div class="input-group">
                                                 <span class="input-group-text ems-input-label">工位</span>
                                                <input type="text" id="workstationCodeTxt"  class="form-control" placeholder="" >
                                              </div>
                                       </div>
                                               
                                                          
                      <div class="col-sm-3">
                       <div class="input-group">
                           <span class="input-group-text">加工日期 从</span>
                           <div class="input-group date form_date" data-date=""
                               data-date-format="yyyy/MM/dd" data-link-field="dtp_input2"
                               data-link-format="yyyy-mm-dd">
                               <input class="form-control" id="plandate1" name="updateDatetime" size="16" type="text" value=""
                                   readonly>  <span
                                   class="input-group-text"><span
                                   class="glyphicon glyphicon-calendar"></span></span>
                           </div>
                           <input type="hidden" id="dtp_input2" value="" />
                      </div>
                   </div>
                   
                   <div class="col-sm-3">
                       <div class="input-group">
                           <span class="input-group-text">到</span>
                           <div class="input-group date form_date" data-date=""
                               data-date-format="yyyy/MM/dd" data-link-field="dtp_input2"
                               data-link-format="yyyy-mm-dd">
                               <input class="form-control" id="plandate2" name="updateDatetime" size="16" type="text" value=""
                                   readonly>  <span
                                   class="input-group-text"><span
                                   class="glyphicon glyphicon-calendar"></span></span>
                           </div>
                           <input type="hidden" id="dtp_input2" value="" />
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
     
     
      <script>
        $("#factoryCodeTxt").change(function(){
              var  formdata = new FormData();
              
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
                       
                       var arrlist=eval(data);
                       $("#productlineCodeTxt").empty();
                       for(i=0;i<arrlist.length;i++){
                           $("#productlineCodeTxt").append("<option value='"+arrlist[i].code+"'>"+arrlist[i].nameCn+"</option>")
                       }
                       
                   }  
               });   
        });
     </script>
     
     <script type="text/javascript">
$('.form_datetime').datetimepicker({
   language : 'zh-CN',
   weekStart : 1,
   todayBtn : 1,
   autoclose : 1,
   todayHighlight : 1,
   startView : 2,
   forceParse : 0,
   showMeridian : 1,
   todayHighlight : true
});
$('.form_date').datetimepicker({
   language : 'zh-CN',
   weekStart : 0,
   todayBtn : 1,
   autoclose : 1,
   todayHighlight : 1,
   startView : 2,
   minView : 2,
   forceParse : 0
});
$('.form_time').datetimepicker({
   language : 'zh-CN',
   weekStart : 1,
   todayBtn : 0,
   autoclose : 1,
   todayHighlight : 1,
   startView : 1,
   minuteStep : 5,
   minView : 0,
   maxView : 1,
   forceParse : 0
});
</script>
<script type="text/javascript">

$("#workstationCodeTxt").autocomplete({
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
            
             $("#workstationCodeTxt").val( ui.item.value);
             $("#nameEnTxt").val(ui.item.nameEn);
             $("#nameCnTxt").val(ui.item.nameCn);
              return true;
           },   
     minLength: 2,
        
   });  
</script>
