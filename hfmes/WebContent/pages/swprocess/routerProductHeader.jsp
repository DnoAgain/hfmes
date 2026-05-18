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
                         <!-- 抬头修改 -->
                         <div class='row'>
                         <div class="col-sm-2 col-compact">
							<ul class="breadcrumb">
								<li>
									<i class="icon-home home-icon"></i>
									<a href="#">生产作业</a>
								</li>
								<li class="active">总装上线</li>
								
							</ul><!-- .breadcrumb -->
						</div>
						<div class="col-sm-2 col-compact">
                         <label id="workingTimeLabel" class="worktime"></label>
                         </div>
                         <div class="col-sm-4 col-compact">
							  <div class="input-group">
									<span class="input-group-text ems-input-label">品名</span> <input
										type="text" id="productNameCnId" class="form-control note_large"  
										placeholder="" value="${product.nameCn}"  readOnly="true">
								</div> 
								
								
				        </div> 
				        
				        <div class="col-sm-2 col-compact">
					        <div class="input-group">
						    <span class="input-group-text ems-input-label">WBS</span> <input
							type="text" id="wbsId" class="form-control" value="${product.wbs}"  readOnly="true">
					       </div>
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