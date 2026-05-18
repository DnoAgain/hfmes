<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>  
 
 <style>
 html:-moz-full-screen {
    background: red;
}

html:-webkit-full-screen {
    background: red;
}

html:-ms-fullscreen {
    background: red;
    width: 100%; /* needed to center contents in IE */
}

html:fullscreen {
    background: red;
}

.fullScreenDisplay{
     margin-top:10px;
     color:#ffffff;
     font-size:11pt;
}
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
  
		<div class="navbar navbar-default" id="navbar">
			<script type="text/javascript">
				try{ace.settings.check('navbar' , 'fixed')}catch(e){}
			</script>

			<div class="navbar-container" id="navbar-container">
				<div class="navbar-header pull-left">
					<a href="#" class="navbar-brand">
						<small>
							 
							厦门宏发电气有限公司气箱智能制造系统
						</small>
					</a><!-- /.brand -->
				</div><!-- /.navbar-header -->

				<div class="navbar-header pull-right" role="navigation">
					<ul class="nav ace-nav">
						
                        <li class="light-green">
                           <span onclick="validateFullScreen()" >
                           
                              <i class="glyphicon glyphicon-fullscreen fullScreenDisplay"><label id="topFullScreenTxt">全屏显示</label></i>
                             </span>
                        </li>
                        
                        
                        
                       
						
						<li style='top:0px ,line-height:50px' ，heigh:50px>
						<img src="<%=request.getContextPath()%>/assets/images/proiot.png" width="80px" height="30x" >
						</li>
					</ul><!-- /.ace-nav -->
				</div><!-- /.navbar-header -->
			</div><!-- /.container -->
		</div>
		
		