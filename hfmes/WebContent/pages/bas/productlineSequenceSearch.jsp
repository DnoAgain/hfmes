<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
 <script type="text/javascript" src="<%=request.getContextPath()%>/external/json/json2.js" ></script>  
 <script type="text/javascript"> 
         
             
             <!--将查询条件传送给jqgrid-->
              $(function() { 
                  $("#ajaxSearchBtn").click(function() {
                	      
                	      var ab= $("#productlineCodeTxt").val();
                	     
                	      if(ab==null){
                	    	     Message.showWarning("请选择生产线");
                	    	     return;
                	      }
                       $("#grid-table").jqGrid('setGridParam', { postData: {
                    	         
                             productlineCode: $("#productlineCodeTxt").val(),
                             code:$("#productlineSequenceCodeId").val(),
                             //nameEn: $("#productlineSequenceNameEnId").val(),
                             nameCn:$("#productlineSequenceNameCnId").val(),
                             startIndex:0,
                            rowsPerPage:20
                           }});  
                       
                      $("#grid-table").jqGrid("setGridParam", {
                        url : "<%=request.getContextPath()%>/bas/ajaxSearchProductlineSequenceList.ef",  
                          datatype : "json",
                          search : true,
                          mtype : "post"
                       }).trigger("reloadGrid");
                      return false;
                  });
              });
           
        </script> 
 
    <div class="accordion container-fluid nopadding" id="accordion-parent">
	<div class="accordion-group">

		<div class="accordion-item container-fluid nopadding">
                  <h4 class="accordion-header container-fluid nopadding" id="headingOne">
     
                   <a  class="accordion-button nopadding" data-bs-toggle="collapse" data-bs-target="#status-according" aria-expanded="true" aria-controls="collapseOne">
                       输入信息
                   </a>  
      
                   </h4>

		<div id="status-according" class="accordion-body in collapse show">
					  <div class="accordion-body">
						<div class="row">	
                       
                                       <div class="col-sm-2">
                                            <div class="input-group">
                                                 <span class="input-group-text ems-input-label">所属企业</span>
                                                  <select   id="factoryCodeTxt">
													<option value='WZMJ' selected>厦门宏发</option>
												  </select>
                                              </div>
                                       </div>
                                       <div class="col-sm-2">
                                             <div class="input-group">
                                                 <span class="input-group-text ems-input-label">所属生产线</span>
                                                  
                                                  <select id="productlineCodeTxt">
														  <option value='Y001' selected>充气柜生产线</option>
												</select>
                                              </div>
                                       </div>            
                                       <div class="col-sm-2">
                                            <div class="input-group">
                                                 <span class="input-group-text ems-input-label">编码</span>
                                                  <input type="text" id="productlineSequenceCodeId"  class="form-control" placeholder="" name="productlineSequenceCode"> 
                                              </div>
                                       </div>                        
                                      <!--  <div class="col-sm-3">
                                            <div class="input-group">
                                                 <span class="input-group-text ems-input-label">英文名</span>
                                                  <input type="text"  id="productlineSequenceNameEnId"  class="form-control" placeholder="" name="productlineSequenceNameEn" > 
                                              </div>
                                       </div> -->
                                       <div class="col-sm-2">
                                            <div class="input-group">
                                                 <span class="input-group-text ems-input-label">中文名</span>
                                                  <input type="text"  id="productlineSequenceNameCnId" class="form-control" placeholder="" name="productlineSequenceNameCn"> 
                                              </div>
                                       </div>
                                         
                                           
                                      </div>
                                     
                                   </div> 
                                   <div class="row">	
                                   	&nbsp; &nbsp;  &nbsp;        
                                      <div class="col-sm-3">
                                            <button class="btn btn-primary" id='ajaxSearchBtn' >
                                               <i class="icon-ok "></i>
                                                查询
                                           </button>     
                                            &nbsp;       
                                           <button class="btn" type="reset">
                                               <i class="icon-undo "></i>
                                               重置
                                           </button>     
                                           
                                      </div>
                                      </div>
                       </div>
                     </div>  
                     </div>
                         
               </div>
     </div>
     <p class='ems-inner-line'> &nbsp;</p>
     <p  class='ems-small-dot-blue'></p> 
     
     
      <script>
        /***选择生产线，自动返回工序***/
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
     
