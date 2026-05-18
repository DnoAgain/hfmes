<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>  
 <%@ page import="com.proiot.security.domain.User"%>   
 <style>
 html:-moz-full-screen {
    #background: red;
}

html:-webkit-full-screen {
    #background: red;
}

html:-ms-fullscreen {
    #background: red;
    width: 100%; /* needed to center contents in IE */
}

html:fullscreen {
    #background: red;
}

.fullScreenDisplay{
     margin-top:10px;
     color:#ffffff;
     font-size:11pt;
}
.logo{
		background: url(<%=request.getContextPath()%>/assets/images/tianmawhilte.png)  no-repeat scroll top center  #438eb9;
		background-size:100%;
		width:160px ;
		height:30px;
		border-color:#438eb9;
		
		padding: 1em;

        border: 1em solid transparent;
	
}
.mesnavbar{
   display:'block' !important;
   padding:0px !important;
}
a{text-decoration:none}
 </style>
 <script>
		
          var topFullScreen=true;
          
          /***set fullscreen when open link****/
          /***
          jQuery(function($){
        	  validateFullScreen();
          });
          ****/
          
          function validateFullScreen(){
        	  if(topFullScreen){
        		  exitFullscreen();
        		  $("#topFullScreenTxt").text("全屏显示");
        		  topFullScreen=false;
        	  }else{
        		  setTOPFullScreen();
        		  $("#topFullScreenTxt").text("退出全屏");
        		  topFullScreen=true;
        	  }
          }
		  function setTOPFullScreen(){
			  
			  var docElm = document.documentElement;
			//W3C  
			if (docElm.requestFullscreen) {  
			    docElm.requestFullscreen();  
			}
			//FireFox  
			else if (docElm.mozRequestFullScreen) {  
			    docElm.mozRequestFullScreen();  
			}
			//Chrome等  
			else if (docElm.webkitRequestFullScreen) {  
			    docElm.webkitRequestFullScreen();  
			}
			//IE11
			else if (elem.msRequestFullscreen) {
			  elem.msRequestFullscreen();
			}
		  }
		  function exitFullscreen(){
			  if (document.exitFullscreen) {  
				    document.exitFullscreen();  
				    //exitFullscreen();
				}  
				else if (document.mozCancelFullScreen) {  
				    document.mozCancelFullScreen();  
				}  
				else if (document.webkitCancelFullScreen) {  
				    document.webkitCancelFullScreen();  
				}
				else if (document.msExitFullscreen) {
				      document.msExitFullscreen();
				}
		  }
		</script>
  <%
     	com.proiot.security.domain.User user = (User)(session.getAttribute("user"));
       if(user==null || user.getUserCode()==null){
    	   response.sendRedirect(request.getContextPath());
    	   return;
       }
     %> 
	 <nav class="navbar mesnavbar" id="navbar">
			<script type="text/javascript">
				try{ace.settings.check('navbar' , 'fixed')}catch(e){}
			</script>

			<div class="container-fluid" id="navbar-container">
				 <div class="navbar-header pull-left">
				   
					 <a href="#" class="navbar-brand">
						<small>
							 厦门宏发电气有限公司气箱智能制造系统
						</small>
					</a> 
				</div> <!-- /.navbar-header -->

				<div class="navbar-header pull-right" role="navigation">
					<ul class="nav  ace-nav">
						
						
						<li class="nav-item light-green ems-topbar-div">
                           <span onclick="window.location.href=''" >
                           
                              <i class="glyphicon glyphicon-refresh">刷新屏幕</i>
                             </span>
                        </li>
                        
                        <li class=" nav-item light-green">
                           <span onclick="validateFullScreen()" >
                           
                              <i class="glyphicon glyphicon-fullscreen fullScreenDisplay"><label id="topFullScreenTxt">全屏显示</label></i>
                             </span>
                        </li>
                        
                        <li class=" nav-item light-green ems-topbar-div">
                            <a href="<%=request.getContextPath()%>/pages/index.jsp">
                            <img src="<%=request.getContextPath()%>/assets/bootstrap5/icons/bank.svg" alt="Bootstrap" ></a>
                        </li>
                        
                        <li class=" nav-item light-green ems-topbar-div">
                           <span  >
                              <i class="glyphicon "><label id="currentWorkstationTxt"><%=session.getAttribute("remotepc") %></label></label></i></span>
                        </li>
						<li class=" nav-item dropdown ems-topbar-div">
							<a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
								<img class="nav-user-photo" src="<%=request.getContextPath()%>/assets/avatars/user.jpg" alt="Jason's Photo" />
								<span class="user-info">
									<small><%=user.getUserCode()%></small>									
									 <%=user.getUserNameCN()%>
								</span>
							</a>

							<ul class="dropdown-menu">
							   <li>
									<a class='dropdown-item' href="<%=request.getContextPath()%>/admin/newpassword.ef" >
										<i class="icon-cog"></i>
										设置新密码
									</a>
								</li>

								
								<li >
									<a class='dropdown-item'  href= "<%=request.getContextPath()%>/admin/loginoff.ef" >
										<i class="icon-off"></i>
										退出
									</a>
								</li>
							</ul>
							
						</li>
						<li class='nav-item' style='top:0px ,line-height:50px' ，heigh:50px>
						<img src="<%=request.getContextPath()%>/assets/images/proiot.svg" width="80px" height="30x" >
						</li>
					</ul><!-- /.ace-nav -->
				</div><!-- /.navbar-header -->
			</div><!-- /.container -->
		</nav> 
		
		<!-- -start new bar -->
	<!-- 	<nav class="navbar navbar-expand-lg bg-body-tertiary">
  <div class="container-fluid">
    <a class="navbar-brand" href="#"><small>
							<div class="logo"></div>
						</small></a>
    <button type='btn'  class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navbarSupportedContent">
      <ul class="navbar-nav me-auto mb-2 mb-lg-0">
        <li class="nav-item">
          <a class="nav-link active" aria-current="page" href="#">Home</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="#">Link</a>
        </li>
        <li class="nav-item dropdown">
          <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
            Dropdown
          </a>
          <ul class="dropdown-menu">
            <li><a class="dropdown-item" href="#">Action</a></li>
            <li><a class="dropdown-item" href="#">Another action</a></li>
            <li><hr class="dropdown-divider"></li>
            <li><a class="dropdown-item" href="#">Something else here</a></li>
          </ul>
        </li>
        <li class="nav-item">
          <a class="nav-link disabled">Disabled</a>
        </li>
      </ul>
      <form class="d-flex" role="search">
        <input class="form-control me-2" type="search" placeholder="Search" aria-label="Search">
        <button type='btn'  class="btn btn-outline-success" type="submit">Search</button>
      </form>
    </div>
  </div>
</nav>-->
		
		