<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<link rel="stylesheet" type="text/css" media="screen" href="<%=request.getContextPath()%>/css/workstation_min.css" />

<script>
$(document).ready(function(){
  
  $('#CCheck').icheck({
	     checkboxClass: 'icheckbox_square',
	    increaseArea: '20%' // optional
	  });
  $('#VCheck').icheck({
	     checkboxClass: 'icheckbox_square',
	    increaseArea: '20%' // optional
	  });
  $('#FCheck').icheck({
	     checkboxClass: 'icheckbox_square',
	    increaseArea: '20%' // optional
	  });
  $('#SlCheck').icheck({
	     checkboxClass: 'icheckbox_square',
	    increaseArea: '20%' // optional
	  });
  $('#SvbrCheck').icheck({
	     checkboxClass: 'icheckbox_square',
	    increaseArea: '20%' // optional
	  });
  if($('#SlCheck').is(':checked') ||  $('#SvbrCheck').is(':checked')){
	  $('#CCheck').icheck('disabled');
	  $('#VCheck').icheck('disabled');
	  $('#FCheck').icheck('disabled');
  }
});




$('#SvbrCheck').on('ifChecked', function(event){
	  //alert(event.type + ' callback');
	  $('#CCheck').icheck('unchecked');
	  $('#CCheck').icheck('disabled');
	  $('#VCheck').icheck('unchecked');
	  $('#VCheck').icheck('disabled');
	  $('#FCheck').icheck('unchecked');
	  $('#FCheck').icheck('disabled');
	  $('#SlCheck').icheck('unchecked');
	});
$('#SlCheck').on('ifChecked', function(event){
	  $('#CCheck').icheck('unchecked');
	  $('#CCheck').icheck('disabled');
	  $('#VCheck').icheck('unchecked');
	  $('#VCheck').icheck('disabled');
	  $('#FCheck').icheck('unchecked');
	  $('#FCheck').icheck('disabled');
	  $('#SvbrCheck').icheck('unchecked');
	});	
$("#SvbrCheck").on('ifUnchecked', function(event){
	if($('#SlCheck').is(':checked')==false){
		$('#CCheck').icheck('enabled');
		$('#FCheck').icheck('enabled');
		$('#VCheck').icheck('enabled');
	}
});
$("#SlCheck").on('ifUnchecked', function(event){
	if($('#SvbrCheck').is(':checked')==false){
		$('#CCheck').icheck('enabled');
		$('#FCheck').icheck('enabled');
		$('#VCheck').icheck('enabled');
	}
});	
	

</script>
 <div id="signup-box" class="signup-box widget-box no-border">

 <div  style="margin-left: 0px;margin-right: 0px;">
    
   
	<springform:form   method="post"  modelAttribute="route" class="form-horizontal" role="form">
	   <springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											<springform:input type="hidden" id='efatoryCodeTxt'  path="factoryCode" class="form-control"  />
											<springform:input type="hidden" id='eproductlineCodeTxt'  path="productlineCode" class="form-control"  />
											
											
											
											  <%-- <div>${route.wkipOccupy}</div> --%>
											  
											  	
												<div class='input-group' style='margin:8px'>
																		
	
																		<div class="col-xs-12 col-sm-12">
																			
																			   <label for="routeNumTxt" >路线编号
																		    </label>
																				<springform:input type="text"  id='routeNumTxt' path="routeNum" 
																				   onkeyup="value=value.replace(/[^\d]/g,'')" />
																				<label for="nameCnTxt" >
																		         路线别名</label><springform:input type="text"  id='enameCnTxt' path="nameCn"    />
																		            <springform:select id="serialTypeTxt"  path="serialType">
																		               <springform:option value="0">六氟化硫</springform:option>
																		               <springform:option value="1">环保系列</springform:option>
																		            </springform:select>
																		              
																		            
																				    <label class="checkbox-inline">
																				      <springform:checkbox path="ccheck" id="CCheck" /> 负荷开关
																				    </label>
																				    
																				    <label class="checkbox-inline">
																				      <springform:checkbox path="fcheck" id="FCheck" /> 组合电器
																				    </label><label class="checkbox-inline">
																				      <springform:checkbox path="vcheck" id="VCheck" /> 断路器
																				    </label>
																				     <label class="checkbox-inline">
																				      <springform:checkbox path="svbrcheck" id="SvbrCheck"  /> 断路器分段
																				    </label>
																				    <label class="checkbox-inline">
																				      <springform:checkbox path="slcheck" id="SlCheck"/> 负荷开关分段
																				    </label>
																				    
																				  
																				  
																				 
																				  
																				<button type="button"   class=" btn btn-sm btn-primary" id="saveBtn">
																				<spring:message code="button.save"/>
																				<i class="icon-ok bigger-110"></i>
																	        </button>	
																			</span>
																		</div>
																		
												</div>
												
	
    <div style="border: 0px solid #000000; padding: 2px; height: 840px auto; position: relative; top: 5%;width: 98%;margin: 0 auto;text-align:center; align:center">
	       <table  style="border: 0px solid #000000; padding:1px; height: 840px auto; position: relative; top: 5%;width: 100%;margin-left: 0px;text-align:center; align:center">
	          
	          
	          
	          
	          <tr> 
	             <c:forEach var="wk" begin="24" end="33" step="1" items="${workstations}">   
	             <td  class="postitle ">
	             
                  <c:out value="${wk.code}" />   
                  </td>
                </c:forEach>  
                 <td class="postitle "></td>
                 <td class="postitle "></td>
                 <td class="postitle "></td>
	              <c:forEach var="wk" begin="34" end="34" step="1" items="${workstations}">   
	             <td  class="postitle ">
                  <c:out value="${wk.code}" />   
                  </td>
                </c:forEach> 
                
                 <td colspan="5" class="postitle " style="width:242px;height:25px">气箱与底座预装区</td>
                 <c:forEach var="wk" begin="35" end="35" step="1" items="${workstations}">   
	             <td  class="postitle ">
                  <c:out value="${wk.code}" />   
                  </td>
                </c:forEach> 
                <td class="postitle ">W13-2</td>
                <c:forEach var="wk" begin="36" end="36" step="1" items="${workstations}">   
	             <td  class="postitle ">
                  <c:out value="${wk.code}" />   
                  </td>
                </c:forEach> 
                <td class="postitle "></td>
                <c:forEach var="wk" begin="37" end="37" step="1" items="${workstations}">   
	             <td  class="postitle ">
                  <c:out value="${wk.code}" />   
                  </td>
                </c:forEach> 
	          </tr>
	           <tr> 
	              
	             <c:forEach var="wk" begin="24" end="33" step="1" items="${workstations}">   
		             <c:if test="${wk.platformLength > 3000}">
		                   <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
		                       <td  class="posonelong" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
		                  </c:if> 
		                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
		                       <td  class="posonelongOccupy" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
		                  </c:if>  
	                  </c:if>
		             <c:if test="${wk.platformLength <= 3000}">
		                   <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
	                       <td    class="posoneshortupperwhite" ><div class="posoneshortupperdiv"  id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}">
                           <c:out value="${wk.nameCn}" />  </div></td>
	                  </c:if> 
	                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
	                       <td    class="posoneshortupperwhite" ><div class="posoneshortupperdivOccupy"  id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}">
                          <c:out value="${wk.nameCn}" />  </div></td>
	                  </c:if>  
	                      
	                  </c:if>
		             
	                  
                </c:forEach> 
                <td class="posonelongwhite"></td>
                <td class="posonelongwhite"></td>
                <td class="posonelongwhite"></td>
                
                 <c:forEach var="wk" begin="34" end="34" step="1" items="${workstations}">   
		              <c:if test="${wk.platformLength > 3000}">
		                   <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
		                       <td  class="posonelong" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
		                  </c:if> 
		                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
		                       <td  class="posonelongOccupy" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
		                  </c:if>  
	                  </c:if>
		             <c:if test="${wk.platformLength <= 3000}">
		                   <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
	                       <td    class="posoneshortupperwhite" ><div class="posoneshortupperdiv"  id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}">
                           <c:out value="${wk.nameCn}" />  </div></td>
	                      </c:if> 
	                      <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
	                       <td    class="posoneshortupperwhite" ><div class="posoneshortupperdivOccupy"  id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}">
                          <c:out value="${wk.nameCn}" />  </div></td>
	                     </c:if>  
	                      
	                  </c:if>
                </c:forEach> 
                <!-- <td class="posonelongwhite"></td>
                <td class="posonelongwhite"></td>
                <td class="posonelongwhite"></td>
                <td class="posonelongwhite"></td>
                <td class="posonelongwhite"></td> -->
                <td colspan="5" class="posonelongwhite" style="width:242px;height:25px"></td>
                  <c:forEach var="wk" begin="35" end="35" step="1" items="${workstations}">   
		              <c:if test="${wk.platformLength > 3000}">
		                   <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
		                       <td  class="posonelong" id="${wk.code}" onclick="showRMenu('${wk.code}')"  macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
		                  </c:if> 
		                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
		                       <td  class="posonelongOccupy" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
		                  </c:if>  
	                  </c:if>
		             <c:if test="${wk.platformLength <= 3000}">
		                   <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
	                       <td    class="posoneshortupperwhite" ><div class="posoneshortupperdiv"  id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}">
                           <c:out value="${wk.nameCn}" />  </div></td>
	                     </c:if> 
	                      <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
	                       <td    class="posoneshortupperwhite" ><div class="posoneshortupperdivOccupy"  id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}">
                          <c:out value="${wk.nameCn}" />  </div></td>
	                     </c:if>  
	                      
	                  </c:if>
                </c:forEach>
	            <td class="posonelongwhite"></td>
	             <c:forEach var="wk" begin="36" end="36" step="1" items="${workstations}">   
		              <c:if test="${wk.platformLength > 3000}">
		                   <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
		                       <td  class="posonelong" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
		                  </c:if> 
		                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
		                       <td  class="posonelongOccupy" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
		                  </c:if>  
	                  </c:if>
		             <c:if test="${wk.platformLength <= 3000}">
		                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
	                       <td    class="posoneshortupperwhite" ><div class="posoneshortupperdiv"  id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}">
                           <c:out value="${wk.nameCn}" />  </div></td>
	                  </c:if> 
	                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
	                       <td    class="posoneshortupperwhite" ><div class="posoneshortupperdivOccupy"  id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}">
                          <c:out value="${wk.nameCn}" />  </div></td>
	                  </c:if>  
	                      
	                  </c:if>
                </c:forEach>
                <td class="posonelongwhite"></td>
	             <c:forEach var="wk" begin="37" end="37" step="1" items="${workstations}">   
		              <c:if test="${wk.platformLength > 3000}">
		                   <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
		                       <td  class="posonelong" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
		                  </c:if> 
		                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
		                       <td  class="posonelongOccupy" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
		                  </c:if>  
	                  </c:if>
		             <c:if test="${wk.platformLength <= 3000}">
		                   <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
	                       <td    class="posoneshortupperwhite" ><div class="posoneshortupperdiv"  id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}">
                           <c:out value="${wk.nameCn}" />  </div></td>
	                  </c:if> 
	                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
	                       <td    class="posoneshortupperwhite" ><div class="posoneshortupperdivOccupy"  id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}">
                          <c:out value="${wk.nameCn}" />  </div></td>
	                  </c:if>   
	                      
	                  </c:if>
                </c:forEach>
	          </tr>
	          
	         
	         
	         <tr>
	             <c:forEach var="wk" begin="0" end="23" step="1" items="${workstations}">   
	              <td class="posmid"></td>
                 
                </c:forEach> 
	            
	          </tr>
	          
	          <tr> 
	             <c:forEach var="wk" begin="0" end="23" step="1" items="${workstations}">   
	             <c:if test="${wk.platformLength > 3000}">
	                   <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
	                       <td  class="posonelong" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
	                  </c:if> 
	                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
	                       <td  class="posonelongOccupy" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"> <c:out value="${wk.nameCn}" />  </td>
	                  </c:if>  
                  </c:if>
	             <c:if test="${wk.platformLength <= 3000}">
                       <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '0'}">
		                       <td  class="posoneshort" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"><c:out value="${wk.nameCn}" />  </td>
		                  </c:if> 
		                  <c:if test="${route.getOccupyByIP(wk.macAddr)  eq '1'}">
		                       <td  class="posoneshortOccupy" id="${wk.code}" onclick="showRMenu('${wk.code}')" macAddr="${wk.macAddr}"><c:out value="${wk.nameCn}" />  </td>
		                  </c:if> 
		                  
                       
                     
                  </c:if>
	             
	             
                  
                </c:forEach> 
	          </tr>
	          
	           <tr> 
	             <c:forEach var="wk" begin="0" end="23" step="1" items="${workstations}">   
	             <td  class="postitle ">
                  <c:out value="${wk.code}" />   
                  </td>
                </c:forEach>  
	            
	             
	          </tr>
	       </table>
	    </div>		
		</springform:form>
  	</div>	
 
 
    <div id="messageDiv"></div>
   
</div>








<script>


var operateCellId;
var operateTdid;
function showRMenu(wkid){
	
	
	cellid=wkid;
	cell=$("#"+wkid);
	
	//Message.showWarning("click wkid:"+wkid);
	
	operateCellId= cellid;
	operateTdid=wkid;
	
	td=$("#"+wkid);
	x= td.offset().left;
	y=td.offset().top+td.height()*1/3;
	x=x+td.width()*1/5;
	
	
	var org= $("#"+operateTdid).css("background-color");
	org=rgb2hex(org);
	//Message.showWarning("wkid="+wkid+",org="+org);
	if(org=='#100f0f'){
		$("#"+wkid).css("background-color","#19ad4d");
	}
	if(org=='#19ad4d'){
		$("#"+wkid).css("background-color","#100f0f");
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
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){
        	        
        	        
        	        
        	        
                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('nameCn',$('#enameCnTxt').val());
					formdata.append('code','P'+$('#routeNumTxt').val());
					formdata.append('routeNum',$('#routeNumTxt').val());
					formdata.append('serialType',$('#serialTypeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('isActive',true);
					formdata.append('productlineCode',$('#eproductlineCodeTxt').val());
					formdata.append('factoryCode',$('#efactoryCodeTxt').val());
					
					if($('#CCheck').is(':checked')){
               	     formdata.append('ccheck',true);
                    }else{
               	      formdata.append('ccheck',false);
                    } 
					if($('#FCheck').is(':checked')){
	               	     formdata.append('fcheck',true);
	                    }else{
	               	      formdata.append('fcheck',false);
	                    } 
					
					if($('#VCheck').is(':checked')){
	               	     formdata.append('vcheck',true);
	                    }else{
	               	      formdata.append('vcheck',false);
	                    } 
					
					if($('#SlCheck').is(':checked')){
	               	     formdata.append('slcheck',true);
	                    }else{
	               	      formdata.append('slcheck',false);
	                    } 
					if($('#SvbrCheck').is(':checked')){
	               	     formdata.append('svbrcheck',true);
	                    }else{
	               	      formdata.append('svbrcheck',false);
	                    } 
					for(i=1;i<=38;i++){
						
						//org=$("[macAddr='1']").css("background-color");
						org=$("[macaddr='"+i+"']").css("background-color");
	        	        org=rgb2hex(org);
	        	        if(org=='#100f0f'){
	        	        	formdata.append('wkip'+i,1);
	        	        }else{
	        	        	formdata.append('wkip'+i,0);
	        	        }
					}
					for(i=39;i<=50;i++){
						formdata.append('wkip'+i,1);
					}
                   

                    var actionUrl= "<%=request.getContextPath()%>/plc/ajaxSaveRouteDetail.ef";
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
				        	   //$('#messageDiv').html('保存成功');
				        	    showNotify();
				        	    edit_route_dialog.dialog("close");
				        	    reloadDataGrid();
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>		

<script type="text/javascript">
function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
}

</script>	
</html>