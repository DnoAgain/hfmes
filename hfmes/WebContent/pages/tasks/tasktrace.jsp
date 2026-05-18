

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 	<style>   
 .stepline {
			/*padding top ,right, bottom,left***/ 
			padding: 2px 5px 0px 12px;
			border-right: 8px solid green;
			/*margin top ,right, bottom,left***/ 
			margin: 0px 0px 0px ;
			text-align:right;
			}
	 .stepline_undo {
			/*padding top ,right, bottom,left***/ 
			padding: 2px 5px 0px 12px;
			border-right: 6px  dotted hotpink;
			/*margin top ,right, bottom,left***/ 
			margin: 0px 0px 0px ;
			text-align:right;
			}
		.stepline_info {			
			text-align:right;
			
			}	
    	.plan_time_header{
    	   text-align:right;
    	   align:right;
    	   padding-bottom:0px;
    	};	
    	.statusbar_header{
    	   padding-bottom:0px;
    	}
    	.first_line_header{
    	   padding: 2px 5px 0px 12px;
		   border-top: 1px solid #749DBF;
		
			
    	}			
		 	
	</style>			   
<script>
$(function ()
		{ 
	
	        $(".ems-popover-operation").popover({title: '你可以进行下面的操作',
				 animation:false,
				 placement:'bottom',
				 trigger:'hover',
				 html:true,
				 delay: { show: 500, hide: 500 },
				 content: "<button type='button' class='btn btn-success btn-small'><span  class='glyphicon glyphicon-plus  badge badge-success' > 1 </span></button> &nbsp;&nbsp;<button type='button' class='btn btn-warning'><span  class='glyphicon glyphicon-minus  badge badge-warning' > 1</span></button>"
				 });
		
		});
</script>

 <div class="container-fluid  ">
 
 <div class="row "> 
    
      <div  class='col-sm-1  statusbar_header'><strong>步骤</strong></div>
      <div class='col-sm-2  plan_time_header '> <strong> 计划时间</strong><br/><br/></div>
      <div class='col-sm-2  statusbar_header'><strong>实际执行时间</strong></div>
      <div class='col-sm-1  statusbar_header'><strong>执行人</strong></div>
      <div class='col-sm-1  statusbar_header'><strong>状态</strong></div>
      <div class='col-sm-5  statusbar_header'><strong>备注</strong></div>
  
   
  </div> 
  
  
  <div class="row "> 
    
      <div  class='col-sm-1  first_line_header'><a href='#'><span class="badge  ems-badge_success">1</span>创建任务</a></div>
      <div class='stepline col-sm-2 first_line_header'>   2014-6-20  12:00<br/><br/></div>
      <div class='col-sm-2 first_line_header'></div>
      <div class='col-sm-1  first_line_header '>刘静</div>
      <div class='col-sm-1   first_line_header '>完成</div>
      <div class='col-sm-5  first_line_header'></div>
   
  </div> 
  
   <div class="row "> 
   
       <div  class='col-sm-1 '>  <a href='#'><span class="badge ems-badge_success">2</span>已审核 </a></div>
       <div class='stepline col-sm-2'>2014-6-20  13:00<br/><br/></div>
       <div class='col-sm-2'>2014-6-20 12:50</div>
        <div class='col-sm-1  '>李翔</div>
       <div class='col-sm-1  '>完成</div>
       <div class='col-sm-5  '>需要特别注意主轴承油温</div>
  
   
  </div> 
  
   
   <div class="row "> 
    
      <div  class='col-sm-1'>  <a href='#'><span class="badge ems-badge_success">3</span>已分配</a></div>
      <div class='stepline col-sm-2'> 2014-6-20  13:30<br/><br/></div>
      <div class='col-sm-2'>2014-6-20  13:00</div>
       <div class='col-sm-1  '>施金平</div>
       <div class='col-sm-1  '>完成</div>
       <div class='col-sm-5  '></div>
   
  </div> 
 
   <div class="row "> 
    
      <div  class='col-sm-1'>  <a href='#'><span class="badge ems-badge_success">4</span>已领取</a></div> 
       <div class='stepline col-sm-2'>2014-6-20  14:00<br/><br/></div>
      <div class='col-sm-2'>2014-6-20  13:40</div>
      <div class='col-sm-1  '>杨学</div>
       <div class='col-sm-1  '>完成</div>
       <div class='col-sm-5  '></div>
   
  </div> 
  
  
  
   <div class="row "> 
    
      <div  class='col-sm-1'><a href='#'><span class="badge ems-badge_waiting">5</span>已执行</a></div>
       <div class='stepline_undo col-sm-2'>  2014-6-20  15:00<br/><br/></div>
      <div class='col-sm-2'></div>
   
   
  </div> 
  
  
   <div class="row "> 
    
      <div  class='col-sm-1'><a href='#'><span class="badge ems-badge_waiting">6</span>已检查</a></div>
       <div class='stepline_undo col-sm-2'>  2014-6-20  17:00<br/><br/></div>
      <div class='col-sm-9'></div>
   
   
  </div> 
  
  
   <div class="row "> 
    
     <div  class='col-sm-1'> <span class="badge ems-badge_waiting">7</span>结束</a></div>
      <div class='stepline_undo col-sm-2'>  2014-6-20  17:00<br/><br/></div>
      <div class='col-sm-9'></div>
   
   
  </div>       
    
   
   

       
 </div>
 

 
 
		   
  <p class='ems-inner-line'> &nbsp;</p> 
		
		
       

    
   
<!-- -测试代码开始，可以删除 -->
 
<!-- -测试代码结束，可以删除 -->
		