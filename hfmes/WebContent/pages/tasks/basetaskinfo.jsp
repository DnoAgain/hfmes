

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<form>
<div class="container-fluid">
   <div class='row'>
   <div class='col-sm-11'>
    <button type="button" class="btn btn-success"><span  class="glyphicon glyphicon-ok" > 保存</span></button>
       <button type="button" class="btn btn-warning"><span  class="glyphicon glyphicon-remove" > 取消</span></button>
    </div>
       
    <div class='col-sm-1'><a href='#' id='screenHelpBtn' title='屏幕说明帮助'><span  class="glyphicon glyphicon-question-sign" ></span></a></div>
    </div>
</div>
 <p  class='ems-line-blue'></p>
<div class="container-fluid   ">
   
  <div class="row">
   <div class="col-sm-3">
	     <div class="input-group">
		      <span class="input-group-text">任务编号</span>
		      <input type="text" class="form-control  "  readonly placeholder=""  autocomplete="on" value='TS20140628001'>
	     </div>  
    </div>
    <div class="col-sm-3">
	     <div class="input-group">
		      <span class="input-group-text">客户编号</span>
		      <input id="code" type="text" class="form-control" placeholder="客服请求编号"  autocomplete="on" value='TK20140628009'>
		       <div class="input-group-text ems-input-group-text-div   ">  
		       <a href='<%=request.getContextPath()%>/pages/tasks/baserequest_readonly.jsp' id='custrequest_icon'  data-toggle="modal"  data-target='#custRequestModal'  class="cboxElement" ><span class=" glyphicon glyphicon-eye-open  ems-icon-right-top-pos"></span></a>		       
		      </div>
	     </div>  
    </div>
    
    <div class="col-sm-3">
	     <div class="input-group">
		      <span class="input-group-text">客户名称</span>
		      <input id="factory" type="text" class="form-control" placeholder=""  autocomplete="on"  value='福建能源建设公司'>
	     </div>  
    </div>
    
    <div class="col-sm-3">
     <div class="input-group">
	      <span class="input-group-text "  >拟执行人</span>
	      <input id="incharge" type="text" class="form-control" placeholder=""  autocomplete="on"  value='卢希希'>
     </div>  
    </div>
    </div>
    
   <p class='ems-inner-line'> &nbsp;</p> 
    <div class="row">
     <div class="col-sm-3">
          <div class="input-group">		    
				    <span class="input-group-text "  >分配人</span>
	      <input id="assign_by" type="text" class="form-control" placeholder=""  autocomplete="on"  value='高歌'>				   			 
		  </div>	  
       </div>
        <div class="col-sm-3">
      <div class="input-group" >
	       <span class="input-group-text" id='servieLevelSpan'>润滑</span>
	       <input id="spec_code" type="text" class="form-control" placeholder=""  autocomplete="on" >
      </div>  
     </div>
     
      <div class="col-sm-3">
       <div class="input-group">
         <span class="input-group-text">任务级别</span>
         <select id="priority" class="form-control  selectpicker">
					  <option   selected="selected">0-特别紧急</option>
					  <option>1-严重</option>
					  <option>2-一般</option>
					  <option>3-无故障维护</option>
	           </select> 
	    </div>  
      </div> 
      
       <div class="col-sm-3">
	     <div class="input-group">
		      <span class="input-group-text"  id='taskTypeSpan'>任务类型</span>
		      <select id="task_type" class="form-control">
					  <option   selected="selected">故障处理</option>
					  <option>日常维护</option>
					  <option>安装调试</option>
					  <option>定期巡检</option>
	           </select> 
	     </div>  
       </div>
        
       
    </div>
    
   <p class='ems-inner-line'> &nbsp;</p> 
   <div class="row">
           <div class="col-sm-3">
	     <div class="input-group">
		      <span class="input-group-text">任务区域</span>
		      <input id="zone_code" type="text" class="form-control" placeholder=""  autocomplete="on" value='湖里区'>
	     </div>  
       </div> 
          <div class="col-sm-3">
	       <div class="input-group">
		      <span class="input-group-text">任务地点</span>
		      <input id="location_code" type="text" class="form-control" placeholder=""  autocomplete="on" value='矿山二号走廊琅邪段'>
	        </div>  
          </div>
         <div class="col-sm-3">
	        <div class="input-group clockpicker pull-center" data-placement="left" data-align="top" data-autoclose="true">
		      <span class="input-group-text">计划开始时间</span>
				<input id="planstart_datetime" type="text" class="form-control" value="13:14">
				<span class="input-group-text">
					<span class="glyphicon glyphicon-time"></span>
				</span>
	       </div>  
	        
	       
          </div>   
         <div class="col-sm-3">
         
            <div class="input-group clockpicker pull-center" data-placement="left" data-align="top" data-autoclose="true">
                <span class="input-group-text">计划结束时间</span>
				<input id="planend_datetime" type="text" class="form-control" value="18:14">
				<span class="input-group-text">
					<span class="glyphicon glyphicon-time"></span>
				</span>
			</div>
	      
	     </div>   
       
   </div>
   <p class='ems-inner-line'> &nbsp;</p> 
    <div class="row">
       <div class="col-sm-3">
	        <div class="input-group clockpicker pull-center" data-placement="left" data-align="top" data-autoclose="true">
		      <span class="input-group-text">实际开始时间</span>
				<input id="start_datetime" type="text" class="form-control" value="13:14">
				<span class="input-group-text">
					<span class="glyphicon glyphicon-time"></span>
				</span>
	       </div>  
	        
	       
          </div>   
         <div class="col-sm-3">
         
            <div class="input-group clockpicker pull-center" data-placement="left" data-align="top" data-autoclose="true">
                <span class="input-group-text">实际结束时间</span>
				<input id="end_datetime" type="text" class="form-control" value="18:14">
				<span class="input-group-text">
					<span class="glyphicon glyphicon-time"></span>
				</span>
			</div>
	      
	     </div>  
    
   
  
    </div>     
   
<!--     <p class='ems-inner-line'> &nbsp;</p> 
    <div class="row">
       <div class="col-sm-12">
       <textarea class="form-control " rows="3"  placeholder='请输入任务描述'></textarea>
       </div>
    </div>
     <p class='ems-inner-line'> &nbsp;</p>  -->

       
 </div>

     <div class="accordion" id="accordion-520561">
			<!-- 	<div class="accordion-group">
				   
					<div class="accordion-heading">
						 <a class="accordion-toggle" data-toggle="collapse" data-parent="#accordion-520561" href="#reserve-according">客户联系人</a>
					</div>
					 <p  class='ems-line-blue'></p>
					<div id="reserve-according" class="accordion-body in collapse">
						<div class="accordion-inner  row">							
									    <div class="col-sm-3">
									          <div class="input-group">
											      <span class="input-group-text">联系人</span>
											      <input type="text" class="form-control" placeholder="0.00" value='谢成芳'>
										       </div>  
									    </div>
									    <div class="col-sm-3">
									          <div class="input-group">
											      <span class="input-group-text">电话</span>
											      <input type="text" class="form-control" placeholder="0.00" value='0592-38801919'>
										       </div>  
									    </div>
									     <div class="col-sm-3">
									          <div class="input-group">
											      <span class="input-group-text">手机</span>
											      <input type="text" class="form-control" placeholder="0.00" value='15880278288'>
										       </div>  
									    </div>
									     <div class="col-sm-3">
									          <div class="input-group">
											      <span class="input-group-text">邮件</span>
											      <input type="text" class="form-control" placeholder="0.00" value='xiecf@sina.cn'>
										       </div>  
									    </div>
								    
								    </div> 
								    <p class='ems-inner-line'> &nbsp;</p> 
								    <div class="accordion-inner  row">							
									    <div class="col-sm-3">
									          <div class="input-group">
											      <span class="input-group-text">联系人</span>
											      <input type="text" class="form-control" placeholder="0.00" value='杨栋'>
										       </div>  
									    </div>
									    <div class="col-sm-3">
									          <div class="input-group">
											      <span class="input-group-text">电话</span>
											      <input type="text" class="form-control" placeholder="0.00" value='0591-38801219'>
										       </div>  
									    </div>
									     <div class="col-sm-3">
									          <div class="input-group">
											      <span class="input-group-text">手机</span>
											      <input type="text" class="form-control" placeholder="0.00" value='15660278188'>
										       </div>  
									    </div>
									     <div class="col-sm-3">
									          <div class="input-group">
											      <span class="input-group-text">邮件</span>
											      <input type="text" class="form-control" placeholder="0.00" value='yangd@sina.cn'>
										       </div>  
									    </div>
								    
								    </div> 
						</div>
						<p class='ems-inner-line'> &nbsp;</p> 
						
					
				</div> -->
						
				
				
		   </div>
		   
		  <p class='ems-inner-line'> &nbsp;</p> 
		  <p class='ems-inner-line'> &nbsp;</p>  
		   <p  class='ems-line-blue'></p>  
		<p align='right'> <button id="saveBtn" type="button" class="btn btn-success"><span  class="glyphicon glyphicon-ok" > 保存</span></button>
         <button type="button" class="btn btn-warning"><span  class="glyphicon glyphicon-remove" > 取消</span></button>
        </p>
       
		</form>
  
    <div id="custRequestModal" class="modal fade"></div>
    
    
     <div id="deviceImgModal" class="modal fade"  tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
		  <div class="modal-dialog">
		    <div class="modal-content">
		      <div class="modal-header">
		        <button type="button" class="close" data-dismiss="modal" ></button>
		        <h4 class="modal-title" id="myModalLabel">设备图片</h4>
		      </div>
		      <div class="modal-body">
		        <div id="myCarousel" class="carousel slide">
					    <ol class="carousel-indicators">
					       <li data-target="#myCarousel" data-slide-to="0"  class="" ></li>
					       <li data-target="#myCarousel" data-slide-to="1" class=""></li>
					       <li data-target="#myCarousel" data-slide-to="2" class="active"></li>
					    </ol>
					    <div class="carousel-inner">
					        <div class="item">
					           <img src="<%=request.getContextPath()%>/images/travel1.jpg" alt="">
					           <div class="carousel-caption">
					              <h4>正面</h4>
					              <p>正面角度看</p>
					           </div>
					        </div>
					        <div class="item">
					                    <img src="<%=request.getContextPath()%>/images/travel2.jpg"  alt=""> 
					                    <div class="carousel-caption">
					                      <h4>俯视图</h4>
					                      <p>从上往下看</p>
					                    </div>
					        </div>
					        <div class="item active">
					                 <img   src="<%=request.getContextPath()%>/images/travel3.jpg"  alt="">
					                    <div class="carousel-caption">
					                      <h4>左视图</h4>
					                      <p>从左边看</p>
					                    </div>
					        </div>
					    </div>
					    <a class="left carousel-control" href="#myCarousel" data-slide="prev">‹</a>
					    <a class="right carousel-control" href="#myCarousel" data-slide="next">›</a>
					 
					</div>
		      </div>
		      <div class="modal-footer">
		        <button type="button" class="btn btn-default" data-dismiss="modal">关闭</button>		      
		      </div>
		    </div><!-- /.modal-content -->
		  </div><!-- /.modal-dialog -->
   </div><!-- /.modal -->  
   
   
   
   <!-- --new dialog -->
   <script>
   $(function(){
   var dialog, form;
   function addUser(){
	   
   }
   dialog = $( "#dialog-form" ).dialog({
	      autoOpen: false,
	      height: 300,
	      width: 350,
	      modal: true,
	      buttons: {
	        "Create an account":addUser,
	        Cancel: function() {
	          dialog.dialog( "close" );
	        }
	      },
	      close: function() {
	        form[ 0 ].reset();
	        allFields.removeClass( "ui-state-error" );
	      }
	    });
	 
	    form = dialog.find( "form" ).on( "submit", function( event ) {
	      event.preventDefault();
	      addUser();
	    });
	 
	    $( "#create-user" ).button().on( "click", function() {
	      dialog.dialog( "open" );
	    });
   });
   </script>
  <!-- <button id="create-user">Create new user</button>
     <div id="dialog-form" title="Create new user">
  <p class="validateTips">All form fields are required.</p>
 
  <form>
    <fieldset>
      <label for="name">Name</label>
      <input type="text" name="name" id="name" value="Jane Smith" class="text ui-widget-content ui-corner-all">
      <label for="email">Email</label>
      <input type="text" name="email" id="email" value="jane@smith.com" class="text ui-widget-content ui-corner-all">
      <label for="password">Password</label>
      <input type="password" name="password" id="password" value="xxxxxxx" class="text ui-widget-content ui-corner-all">
 
      Allow form submission with keyboard without duplicating the dialog button
      <input type="submit" tabindex="-1" style="position:absolute; top:-1000px">
    </fieldset>
  </form>
</div> -->
   <!-- -end dialog -->
    <script type="text/javascript">
   
    
   $('custRequestModal').modal({
	    backdrop:false,
	    keyboard:false,
	    show:true,
	    remote:true,	
	  }); 
    	
   $('deviceImgModal').modal({
	    backdrop:false,
	    keyboard:false,
	    show:true,
	    remote:true,	
	  });   
    	
    	 	
    	
    
    $('.form_datetime').datetimepicker({
        language:  'zh-CN',
        weekStart: 1,
        todayBtn:  1,
		autoclose: 1,
		todayHighlight: 1,
		startView: 2,
		forceParse: 0,
        showMeridian: 1,
        todayHighlight:true
    });
	$('.form_date').datetimepicker({
        language:  'zh-CN',
        weekStart: 0,
        todayBtn:  1,
		autoclose: 1,
		todayHighlight: 1,
		startView: 2,
		minView: 2,
		forceParse: 0
    });
	$('.form_time').datetimepicker({
        language:  'zh-CN',
        weekStart: 1,
        todayBtn:  0,
		autoclose: 1,
		todayHighlight: 1,
		startView: 1,
		minuteStep:5,
		minView: 0,
		maxView: 1,
		forceParse: 0
    });
</script>


<script type="text/javascript">
  
 $('.clockpicker').clockpicker()
	.find('input').change(function(){
		console.log(this.value);
	});
var input = $('#single-input').clockpicker({
	placement: 'bottom',
	align: 'left',
	autoclose: true,
	'default': 'now'
});

//Manually toggle to the minutes view
$('#check-minutes').click(function(e){
	// Have to stop propagation here
	e.stopPropagation();
	input.clockpicker('show')
			.clockpicker('toggleView', 'minutes');
});
if (/mobile/i.test(navigator.userAgent)) {
	$('input').prop('readOnly', true);
}
  
</script>  

<script>


$('.ems-icheck').iCheck({
    checkboxClass: 'icheckbox_minimal-orange',
    radioClass: 'iradio_flat-red',
    increaseArea: '20%'
  });
/*$(document).ready(function(){
	$('#servieLevelSpan').grumble(
			{
				text: 'Ohh, blue...', 
				angle: 180, 
				distance: 0, 
				showAfter: 2000,
				type: 'alt-', 
				hideAfter: 2000
			}
		);
});*/
$('#screenHelpBtn').click(function(e){
	
	$('#servieLevelSpan').grumble(
			{
				text: '服务级别根据接到客服到客户现场时间间隔为准', 
				angle: 180, 
				distance: 0, 
				showAfter: 2000,
				type: 'alt-', 
				hideAfter: 3000
			}
		);
	$('#taskTypeSpan').grumble(
			{
				text: '任务类型有故障，定期保养，巡检，安装调试类', 
				angle: 180, 
				distance: 0, 
				showAfter: 2000,
				type: 'alt-', 
				hideAfter: 3000
			}
		);
	
}); 
</script>
<script type="text/javascript">
jQuery(function($){
    $( "#saveBtn" ).on('click', function(e){
   	        var  formdata = new FormData();
                    formdata.append('code',$('#code').val());
                    formdata.append('factory',$('#factory').val());
                    formdata.append('incharge',$('#incharge').val());
                    formdata.append('assign_by',$('#assign_by').val());
                    formdata.append('spec_code',$('#spec_code').val());
                    formdata.append('priority',$('#priority').val());
                    formdata.append('task_type',$('#task_type').val());
                    formdata.append('zone_code',$('#zone_code').val());
                    formdata.append('location_code',$('#location_code').val());
                    formdata.append('planstart_datetime',$('#planstart_datetime').val());
                    formdata.append('planend_datetime',$('#planend_datetime').val());
                    formdata.append('start_datetime',$('#start_datetime').val());
                    formdata.append('end_datetime',$('#end_datetime').val()); 

               var actionUrl= "<%=request.getContextPath()%>/task/saveWorkTaskDetail.ef";
                   jQuery.ajax( {  
					type:"POST",
			        url : actionUrl,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function() {  				              
			            Message.showWarning("actionUrl=" + actionUrl.toString() + ",操作不成功！");
			        },  
			        success : function() {
			        	Message.showWarning("wk传值成功！")
			        }  
			    });  

                   var actionUrl2= "<%=request.getContextPath()%>/dev/saveWorkTaskItemDetail.ef";
                   jQuery.ajax( {  
					type:"POST",
			        url : actionUrl2,  
			        data : formdata , /*formdata,*/  
			        user : "json",  
			        cache : false,  
			        processData : false,
			        contentType : false,  
			        error : function() {  				              
			            Message.showWarning("actionUrl=" + actionUrl.toString() + ",操作不成功！");
			        },  
			        success : function() {
			        	Message.showWarning("wki传值成功！")
			        }  
			    }); 
     });
});
</script>
		