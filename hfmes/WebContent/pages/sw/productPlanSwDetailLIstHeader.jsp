<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
  <script>
 var fullscreen=false
 function setFullScreen(){
	 
	 if(fullscreen){
		 fullscreen=false;
		 $("#screenchoice").text("隐藏菜单栏");
		 $("#sidebar").removeClass("hide");
		 $("#mainContentDiv").css({"margin-left":"190px"});
	 }else{
		 fullscreen=true;
		 $("#screenchoice").text("显示菜单栏");
		$("#sidebar").addClass("hide");
		$("#mainContentDiv").css({"margin-left":"0px"});
		 
		
		 
	 }
	
	 
 }
 </script>      
<div class="breadcrumbs" id="breadcrumbs">
						<script type="text/javascript">
							try{ace.settings.check('breadcrumbs' , 'fixed')}catch(e){}
						</script>
                         <!-- 抬头修改 -->
						<ul class="breadcrumb">
							<li>
								<i class="icon-home home-icon"></i>
								<a href="#">计划单:${planCode }</a>
							</li>
							<li class="active">产品明细</li>
						</ul><!-- .breadcrumb -->

						<div class="nav-search" id="nav-search">
						    <!--  <li align="right"><label id='screenchoice' onclick="setFullScreen()">隐藏菜单栏</label></li> -->
							<!--<form class="form-search">
								<span class="input-icon">
									<input type="text" placeholder="Search ..." class="nav-search-input" id="nav-search-input" autocomplete="off" />
									<i class="icon-search nav-search-icon"></i>
								</span>
							</form>-->
						</div><!-- #nav-search -->
					</div>