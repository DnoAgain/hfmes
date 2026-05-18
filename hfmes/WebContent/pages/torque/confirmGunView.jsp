<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form"%>

<div id="signup-box" class="signup-box widget-box no-border">
	<div class="widget-body">
		<div class="widget-main">
			<springform:form method="post" modelAttribute="TorqueGun" class="form-horizontal" role="form">
				<springform:input type="hidden" id='idTxt' path="id" class="form-control" />
				<springform:input type="hidden" id='versionTxt' path="version" class="form-control" />
				<springform:input type="hidden" id='gunCodeTxt' path="code" class="form-control" />
				<div class="proiotrow">
					<div class="form-group col-sm-6">
						<div class="input-group">
							<span class="input-group-text ems-input-label">扭矩枪</span>
							<springform:input type="text" id='nameCnTxt' path="nameCn" readonly="true" class="form-control " />
						</div>
					</div>
					<div class="form-group col-sm-6">
						<div class="input-group">
							<span class="input-group-text ems-input-label">所在工位</span>
							<%-- <springform:select id='macAddrTxt' path="macAddr" readonly="true" placeholder="" class="form-control ">
								<springform:option value="0">所在工位</springform:option>
								<springform:option value="26">铜排安装（1）ST26</springform:option>
								<springform:option value="27">铜排安装（2）ST27</springform:option>
							</springform:select> --%>
							<springform:input type="text" id='macAddrTxt' path="macAddr" readonly="true" class="form-control " />
						</div>
					</div>
				</div>

				<div class="proiotrow">
					<div class="form-group col-sm-6">
						<div class="input-group">
							<span class="input-group-text ems-input-label">扭矩抢状态</span>
							<springform:input type="text" id='gunStatusTxt' path="gunStatus" readonly="true" class="form-control " />
						</div>
					</div>
					<div class="form-group col-sm-6">
						<div class="input-group">
							<span class="input-group-text ems-input-label">任务</span>
							<springform:input type="text" id='currentJobTxt' path="currentJob" readonly="true" class="form-control " />
						</div>
					</div>
				</div>

				<div class="proiotrow">
					<div class="form-group col-sm-6">
						<div class="input-group">
							<span class="input-group-text ems-input-label">已执行数量</span>
							<springform:input type="text" id='jobSrewnumTxt' path="jobSrewnum" style="user-select: none; pointer-events: none;" class="form-control " />
						</div>
					</div>
					<div class="form-group col-sm-6">
						<div class="input-group">
							<span class="input-group-text ems-input-label">需要数量</span>
							<springform:input type="text" id='gunJobnumTxt' path="gunJobnum" readonly="true" class="form-control " />
						</div>
					</div>
				</div>

				<div class="proiotrow">
					<div class="form-group col-sm-6">
						<div class="input-group">
							<span class="input-group-text ems-input-label">选择任务</span>
							<select id="selectJobTxt" class="form-select">
							</select>
						</div>
					</div>
					<%-- <div class="form-group col-sm-6">
						<div class="input-group">
							<span class="input-group-text ems-input-label">选择工位</span>
							<select id="selectMacAddrTxt" class="form-select">
								<c:forEach var="macAddr" items="${SelectMacAddr}">
									<option value="${macAddr.value}">${macAddr.nameCn}</option>
								</c:forEach>
							</select>
						</div>
					</div> --%>
				</div>
				<div class="proiotrow">
				
					<div class="form-group col-sm-2">
						<button id="connectBtn" class="btn btn-sm btn-primary  ">
							<span class='glyphicon glyphicon-play'></span>
							连接扭矩抢
						</button>
					</div>

					<div class="form-group col-sm-2">
						<button id="startJobBtn" class="btn btn-sm btn-primary  ">
							<span class='glyphicon glyphicon-play'></span>
							下发任务
						</button>
					</div>
					<div class="form-group col-sm-2">
						<button id="errorJobBtn" class="btn btn-sm btn-primary  ">
							<span class='glyphicon glyphicon-play'></span>
							异常开机
						</button>
					</div>
					
					<div class="form-group col-sm-2">
						<button id="reconnectBtn" class="btn btn-sm btn-primary  ">
							<span class='glyphicon glyphicon-play'></span>
							重置扭矩枪
						</button>
					</div>
					
					<div class="form-group col-sm-2">
						<div class="input-group">
							<span class="input-group-text ems-input-label">扭矩值</span>
							<springform:input type="text" id='torquevalueTxt' path="jobSrewnum" readonly="true" class="form-control " />
						</div>
					</div>
				</div>
			</springform:form>
		</div>
	</div>
	<!-- /widget-body -->
</div>
<!-- /signup-box -->

<script type='text/javascript'>
jQuery(function($){
         $( "#connectBtn" ).on('click', function(e){
        	 
        	 		e.preventDefault();
        	 		var $this = $(this);
        	        $this.prop("disabled", true);  
        	        
                    var  formdata = new FormData();
                  
					formdata.append('gunCode',$('#gunCodeTxt').val());
					formdata.append('macAddr',$('#selectMacAddrTxt').val());
					formdata.append('job',$('#selectJobTxt').val());

                    var actionUrl= "<%=request.getContextPath()%>/torque/torqueConnectControl.ef";
							jQuery.ajax({
										type : "POST",
										url : actionUrl,
										data : formdata, /*formdata,*/
										user : "json",
										cache : false,
										processData : false,
										contentType : false,
										error : function() {
											alert("操作不成功！");
										},
										success : function(data) {
											$this.prop("disabled", false);
											data = JSON.parse(data);
											if(data.resultCode.localeCompare("success")!=0){
								        		Message.showWarning(data.message,1000);
								        	}else{
								        		Message.showNotify(data.message,1000);
										}
										}
									});
						});
	});
</script>

<script type='text/javascript'>

jQuery(function($){
         $( "#startJobBtn" ).on('click', function(e){
        	 
        	 		e.preventDefault();
        	 		var $this = $(this);
        	        $this.prop("disabled", true);  
        	        
                    var  formdata = new FormData();
                  
					formdata.append('gunCode',$('#gunCodeTxt').val());
					formdata.append('macAddr',$('#selectMacAddrTxt').val());
					formdata.append('job',$('#selectJobTxt').val());

                    var actionUrl= "<%=request.getContextPath()%>/torque/torqueControl.ef";
							jQuery.ajax({
										type : "POST",
										url : actionUrl,
										data : formdata, /*formdata,*/
										user : "json",
										cache : false,
										processData : false,
										contentType : false,
										error : function() {
											alert("操作不成功！");
										},
										success : function(data) {
											$this.prop("disabled", false);
											data = JSON.parse(data);
											if(data.resultCode.localeCompare("success")!=0){
								        		Message.showWarning(data.message,1000);
								        	}else{
								        		Message.showNotify(data.message,1000);
										}
										}
									});
						});
	});
</script>
<script src="<%=request.getContextPath()%>/plugins/tipwindow/js/pda.messagetip.js" type="text/javascript"></script>
<script type='text/javascript'>
jQuery(function($){
         $( "#errorJobBtn" ).on('click', function(e){
        	 
        	 		e.preventDefault();
        	 		var $this = $(this);
        	        //$this.prop("disabled", true);  
        	        
                    var  formdata = new FormData();
                  
					formdata.append('gunCode',$('#gunCodeTxt').val());
					formdata.append('macAddr',$('#selectMacAddrTxt').val());
					formdata.append('job',$('#selectJobTxt').val());
					
					var neednum = $('#gunJobnumTxt').val();
					var completenum = $('#jobSrewnumTxt').val();
					
                    var actionUrl= "<%=request.getContextPath()%>/torque/errorniuju.ef";
							jQuery.ajax({
										type : "POST",
										url : actionUrl,
										data : formdata, /*formdata,*/
										user : "json",
										cache : false,
										processData : false,
										contentType : false,
										error : function() {
											alert("操作不成功！");
										},
										success : function(data) {
											$this.prop("disabled", false);
											data = JSON.parse(data);
											if(data.resultCode.localeCompare("success")!=0){
								        		Message.showWarning(data.message,1000);
								        	}else{
								        		Message.showNotify(data.message,1000);
										}
										}
									});
						});
	});
</script>

<script type='text/javascript'>
jQuery(function($){
         $( "#errorJobBtn1" ).on('click', function(e){
        	 
        	 var  formdata = new FormData();
             
     		formdata.append('gunCode',$('#gunCodeTxt').val());
     		formdata.append('macAddr',$('#selectMacAddrTxt').val());
     		formdata.append('job',$('#selectJobTxt').val());

             var actionUrl= "<%=request.getContextPath()%>/torque/errorniuju.ef";
     				jQuery.ajax({
     							type : "POST",
     							url : actionUrl,
     							data : formdata, /*formdata,*/
     							user : "json",
     							cache : false,
     							processData : false,
     							contentType : false,
     							error : function() {
     								alert("操作不成功！");
     							},
     							success : function(data) {
     								alert("操作成功！");
     							}
     						});
						});
	});
</script>


<script type='text/javascript'>
jQuery(function($){
         $( "#reconnectBtn" ).on('click', function(e){
        	 
        	 		e.preventDefault();
        	 		var $this = $(this);
        	        $this.prop("disabled", true);  
        	        
                    var  formdata = new FormData();
                  
					formdata.append('gunCode',$('#gunCodeTxt').val());
					formdata.append('macAddr',$('#selectMacAddrTxt').val());
					formdata.append('job',$('#selectJobTxt').val());

                    var actionUrl= "<%=request.getContextPath()%>/torque/torqueReConnectControl.ef";
							jQuery.ajax({
										type : "POST",
										url : actionUrl,
										data : formdata, /*formdata,*/
										user : "json",
										cache : false,
										processData : false,
										contentType : false,
										error : function() {
											alert("操作不成功！");
										},
										success : function(data) {
											$this.prop("disabled", false);
											data = JSON.parse(data);
											if(data.resultCode.localeCompare("success")!=0){
								        		Message.showWarning(data.message,1000);
								        	}else{
								        		Message.showNotify(data.message,1000);
										}
										}
									});
						});
	});
</script>

<script type="text/javascript">
	function showNotify() {
		Message.showSuccessInfo("保存成功", 1000);
	}
	
</script>
<script>
    function fetchUpdates() {
    	var nameCnValue = $('#gunCodeTxt').val();

        $.ajax({
            url: '<%=request.getContextPath()%>/torque/getUpdateTorque.ef',
			method : 'GET',
			data : {
				nameCn : nameCnValue
			}, // 传递参数
			success : function(data) {
				data=JSON.parse(data);
				updateFields(data.simpleObject);	
			},
			error : function() {
				console.error("Failed to fetch updates");
			}
		});
	}

	function updateFields(data) {
		$('#jobSrewnumTxt').val(data.jobSrewnum);
		$('#gunJobnumTxt').val(data.gunJobnum);
		$('#gunJobnumTxt').val(data.gunJobnum);
		$('#currentJobTxt').val(data.currentJob);
		
		var torquevalue =  data.nameEn;
		
		$('#torquevalueTxt').val(torquevalue);
		//gunStatus
		$('#gunStatusTxt').val(data.gunStatus);
		var gunStatusText = "";
		var gunStatusValue = Number(data.gunStatus);
	    switch (gunStatusValue) {
	        case 0:
	            gunStatusText = "未连接";
	            break;
	        case 1:
	            gunStatusText = "已连接空闲";
	            break;
	        case 2:
	            gunStatusText = "已连接有任务";
	            break;
	        default:
	            gunStatusText = "未知状态";
	    }
	    $('#gunStatusTxt').val(gunStatusText);
	   
	    var input = document.getElementById('jobSrewnumTxt');
	    input.className = '';
	    // 直接应用内联样式
	    input.style.backgroundColor = input.value == data.gunJobnum ? 'green' : 'red';
	    input.style.color = 'white';
	  
	    //gunJob
	    var gunPsetValue = data.gunPset;
	    gunPsetValue = gunPsetValue.replace(/{|}/g, ""); 
	    var newTasks = gunPsetValue.split(",").map(task => task.trim());
	    //newTasks.unshift('');
	    //console.log("New Tasks: ", newTasks);
	 	var currentTasks = Array.from(selectJobTxt.options).map(option => option.value);
	 	//console.log("Current Tasks: ", currentTasks);
	 	if (JSON.stringify(newTasks) !== JSON.stringify(currentTasks)) {
	     	selectJobTxt.innerHTML = '';
	     	newTasks.forEach(function(task) {
	         	var option = document.createElement("option");
	         	option.value = task;
	         	option.textContent = task; 
	        	selectJobTxt.appendChild(option);
	     	});
	 	}
	 	//
	}
	
	setInterval(fetchUpdates, 2000); // 每5秒更新一次
</script>

<script>
    document.addEventListener("DOMContentLoaded", function() {
        var gunStatusInput = document.getElementById("gunStatusTxt");
        var gunStatusValue = gunStatusInput.value;

        switch (gunStatusValue) {
            case '0':
                gunStatusInput.value = "未连接";
                break;
            case '1':
                gunStatusInput.value = "已连接空闲";
                break;
            case '2':
                gunStatusInput.value = "已连接有任务";
                break;
            default:
                gunStatusInput.value = "未知状态";
        }
    });
</script>



