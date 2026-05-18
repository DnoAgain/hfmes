<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>  
<div class="navbar navbar-default mesnavbar" id="navbar">
			

			<div class="navbar-container" id="navbar-container">
				<div class="navbar-header pull-left">
					<a href="#" class="navbar-brand">
						<small>
							<!-- <i class="icon-leaf"></i> -->
							<!-- <img src="/emspro/assets/images/proiot.png" width="90px" height="30x"> -->
							 <%-- <image src="<%=request.getContextPath()%>/assets/images/<spring:message code="provider.icon"/>" width="160px" height="30x" /> --%> 
							<spring:message code='system.provider' />
						</small>
					</a><!-- /.brand -->
				</div><!-- /.navbar-header -->
                <div class="navbar-header pull-right" role="navigation">
					<ul class="nav ace-nav">
					    <li class="light-green ems-topbar-div">
                           <span onclick="window.location.href=''" >
                           
                              <i class="glyphicon glyphicon-refresh">刷新屏幕</i>
                             </span>
                        </li>
				    </ul>
				</div>    
			</div><!-- /.container -->
</div>