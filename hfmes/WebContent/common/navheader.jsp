<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <script>
       $(document).ready(function(){
    	   $('#header_search_input').focus(function(){
    		   $('#header_search_input').toggleClass('ems-search-query-in');
    		   $('#header_search_btn').toggleClass('ems-search-button-in');
    		   
    		   
    	   });
    	   /*****事件没有反应  ****/
    	  /* $('#header_search_input').blur(function(){
    		   $('#header_search_input').toggleClass('ems-search-query');
    		   $('#header_search_btn').toggleClass('ems-search-button');
    		   
    	   });
    	   $('#header_search_input').mouseout(function(){
    		   $('#header_search_input').toggleClass('ems-search-query');
    		   $('#header_search_btn').toggleClass('ems-search-button');
    		   
    	   });*/
       });
       
    </script>
  
<div class="navbar navbar-default  navbar-inverse ems_nav_bar  navbar-fixed-top" >
  <!-- Brand and toggle get grouped for better mobile display -->
  <div class='container'>
  <div class="navbar-header  ">
    <button type="button" class="navbar-toggle" data-toggle="collapse" data-target="#bs-example-navbar-collapse-1">
      <span class="sr-only">Toggle navigation</span>
      <span class="icon-bar"></span>
      <span class="icon-bar"></span>
      <span class="icon-bar"></span>
    </button>
    <a class="navbar-brand" href="#">EMS</a>
  </div>

  <!-- Collect the nav links, forms, and other content for toggling -->
  <div class="collapse navbar-collapse  " id="bs-example-navbar-collapse-1">
    <ul class="nav navbar-nav ">
      <li class="active"><a href="#">我的首页</a></li>    
      <li  class="dropdown"><a href="#" class="dropdown-toggle" data-toggle="dropdown">设备管理 <span class="glyphicon glyphicon-wrench" ></span></a>
        <ul class="dropdown-menu">
          <li><a href="<%=request.getContextPath()%>/pages/devices/adddevice.jsp"><span class="glyphicon glyphicon-plus ems-icon-noraml" ></span>新增设备</a></li>
          <li><a href="#">&nbsp;&nbsp;&nbsp;设备管理</a></li>
          <li><a href="#">&nbsp;&nbsp;&nbsp;设备跟踪</a></li>         
        </ul>
      </li>
      
       <li  class="dropdown"><a href="#" class="dropdown-toggle" data-toggle="dropdown">客户服务 <span class="glyphicon glyphicon-earphone" ></span></a>
        <ul class="dropdown-menu">
          <li><a href="<%=request.getContextPath()%>/pages/custrequest/addcustrequest.jsp"><span class="glyphicon glyphicon-plus" ></span>服务申请</a></li>
          <li><a href="#">&nbsp;&nbsp;&nbsp;服务管理</a></li>
          <li><a href="#">&nbsp;&nbsp;&nbsp;服务跟踪</a></li>         
        </ul>
      </li>
      <li  class="dropdown"><a href="#" class="dropdown-toggle" data-toggle="dropdown">任务管理  <span class="glyphicon glyphicon-tasks" ></span></a>
        <ul class="dropdown-menu">
          <li><a href="<%=request.getContextPath()%>/pages/tasks/addtask.jsp"><span class="glyphicon glyphicon-plus  ems-icon-noraml" ></span>新增任务</a></li>
          <li><a href="#">&nbsp;&nbsp;&nbsp;任务清单</a></li>
          <li><a href="#">&nbsp;&nbsp;&nbsp;任务跟踪</a></li>
         <!--  <li class="divider"></li>
          <li><a href="#">Separated link</a></li>
          <li class="divider"></li>
          <li><a href="#">One more separated link</a></li> -->
        </ul>
      </li>
    </ul>
  
    <ul class="nav navbar-nav navbar-right">
      <li>
          <form class="navbar-form navbar-left" role="search">
		      <div class='input-group' style='margin:8px'>
		        <input type="text" id='header_search_input'  class="form-control  ems-search-query" placeholder="Search">
		         <button type="submit" id='header_search_btn' class="btn ems-search-button"><span class="glyphicon glyphicon-search" ></span></button>
		      </div>
		     
          </form>
      </li>
      <li><a href="#">退出</a></li>
      <!-- <li class="dropdown">
        <a href="#" class="dropdown-toggle" data-toggle="dropdown">Dropdown <b class="caret"></b></a>
        <ul class="dropdown-menu">
          <li><a href="#">Action</a></li>
          <li><a href="#">Another action</a></li>
          <li><a href="#">Something else here</a></li>
          <li class="divider"></li>
          <li><a href="#">Separated link</a></li>
        </ul>
      </li> -->
    </ul>
  </div>
  </div>
</div>
