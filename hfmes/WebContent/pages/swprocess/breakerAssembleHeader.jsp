<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <style>
   .worktime{
      font-size:25px!important;
   }
 </style>   
<div class="breadcrumbs" id="breadcrumbs">
						<script type="text/javascript">
							try{ace.settings.check('breadcrumbs' , 'fixed')}catch(e){}
						</script>
						<div class='row'>
                         <!-- 抬头修改 -->
						 <div class="col-sm-2 col-compact">
							<ul class="breadcrumb">
								<li>
									<i class="icon-home home-icon"></i>
									<a href="#">生产作业</a>
								</li>
								<li class="active">断路器预装</li>
								
							</ul><!-- .breadcrumb -->
						</div>
						<div class="col-sm-2 col-compact">
                         <label id="workingTimeLabel" class="worktime"></label>
                         </div>
                         
				        
				        
						<div class="nav-search" id="nav-search">
						    <li align="right">
						    
						    <label id='screenchoice' onclick="setFullScreen()">隐藏菜单栏</label></li>
							<!-- <form class="form-search">
								<span class="input-icon">
									<input type="text" placeholder="Search ..." class="nav-search-input" id="nav-search-input" autocomplete="off" />
									<i class="icon-search nav-search-icon"></i>
								</span>
							</form> -->
						</div>
					</div>
					</div>