<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@taglib prefix="spring" uri="http://www.springframework.org/tags" %> 
   <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<% 

  String  currentMenuItem = request.getParameter("activeMenuItem");
  //out.print( currentMenuItem);
%> 


<div class="sidebar" id="sidebar">
					<script type="text/javascript">
						/* try{ace.settings.check('sidebar' , 'fixed')}catch(e){} */
					</script>
					<div class="sidebar-collapse" id="sidebar-collapse">
						<i class="icon-double-angle-left" data-icon1="icon-double-angle-left" data-icon2="icon-double-angle-right"></i>
					</div>

					

					<ul class="nav nav-list " id="menuDiv" >
						<li id='index_menu_item'>
							<a href="<%=request.getContextPath()%>/pages/index.jsp">
								<i class="icon-dashboard"></i>
								<span class="menu-text"> 我的关注 </span>
							</a>
						</li>
						
						
						<c:forEach var="menu" items="${ufuns}">
						
						
						      <li  id="${menu.screenid}"  class='nav-item col-12'>
							    <a href="#" class="dropdown-toggle">
								
								<span class="menu-text"> ${menu.nameCn} </span>

								<b class="arrow icon-angle-down"></b>
							</a>

							<ul class="submenu">
							     <c:forEach var="submenu" items="${menu.children}">
							     
							         <li id="${submenu.screenid}" >
									 <a href="<%=request.getContextPath()%>${submenu.murl}">
										<i class="icon-double-angle-right"></i>
										<span class="menu-text">${submenu.nameCn} </span>
									 </a>
								     </li>
							     </c:forEach> 
							   </ul>
							   </li>  
								

							

						</c:forEach>
						
						
					
						
					</ul><!-- /.nav-list -->

					<!-- <div class="sidebar-collapse" id="sidebar-collapse">
						<i class="icon-double-angle-left" data-icon1="icon-double-angle-left" data-icon2="icon-double-angle-right"></i>
					</div> -->

					<script type="text/javascript">
						try{ace.settings.check('sidebar' , 'collapsed')}catch(e){}
					</script>
					<script>
					 var parentMenu;
					 function clickparent(e){
						 parentMenu= e;
					 }
					 function clicksubmenu(e){
						 parentMenu.addClass('open');
						 parentMenu.addClass('active');
						 e.addClass('active');
					 }
					</script> 
					
				</div>
