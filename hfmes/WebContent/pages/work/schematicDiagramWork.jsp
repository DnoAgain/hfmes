<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.proiot.bas.domain.BasDictType"%>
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
					<div class="col-sm-3">
			         	<div class="input-group">
				         	 <span class="input-group-text ems-input-label">WBS</span>
				             <input type="text" id="wbsId"  class="form-control" placeholder="" name="productPlanBreakerCode"> 
				         </div>
				    </div>
				    <div class='col-sm-9 nowrap'>
			         <button class="btn btn-primary" id='ajaxSearchBtn' >
						<i class="icon-ok "></i>
						 一次系统图
					 </button>
					 &nbsp;
					 <button class="btn btn-primary" id='airboxPolishing' >
						  气箱打磨
					 </button>
					 &nbsp;
					 <button class="btn btn-primary" id='launch' >
						  气箱上线
					 </button>
					 &nbsp;
					 <button class="btn btn-primary" id='switchAssembly' >
						  气箱开关装配
					 </button>
					 &nbsp;
					 <button class="btn btn-primary" id='busbarAssembly' >
						  气箱母线装配
					 </button>					
			          &nbsp;
					 <button class="btn btn-primary" id='mechanicalAssembly' >
						  气箱机构装配
					 </button>
					  &nbsp;
					 <button class="btn btn-primary" id='offline' >
						  气箱下线
					 </button>
					  &nbsp;
					 <button class="btn btn-primary" id='LeakDetectionAndInflation' >
						  检漏及充气
					 </button>
					 &nbsp;
					 <button class="btn btn-primary" id='breakerAssembly' >
						  断路器装配
					 </button>
					 </div> 
				</div>
			</div>
		</div>
		</div>
		
	</div>
</div>
		<p class='ems-inner-line'>&nbsp;</p>
		<p class='ems-small-dot-blue'></p>

<script type="text/javascript">

$(function() {
	$("#ajaxSearchBtn").click(function() {
		readFirstCircuit(); 
		return false;
	})
})

function readFirstCircuit() {			
	 var formdata = new FormData();
	 formdata.append("wbs", $("#wbsId").val());
	 var actionUrl= "<%=request.getContextPath()%>/work/getDocumentWS.ef";
	 jQuery.ajax({  
			type:"POST",
	        url : actionUrl,  
	        data : formdata , /*formdata,*/
	        user : "json",  
	        cache : false,  
	        processData : false,
	        contentType : false,  
	     
	        error: function(xhr, status, error) {
	            console.log("An error occurred: " + error);
	        },
	        success : function(data) {								        	 
	        	console.log(data);
			  	window.open(data, "_blank"); 
	        }  
	 }); 
}
</script>	