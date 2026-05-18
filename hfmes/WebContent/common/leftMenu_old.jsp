<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@taglib prefix="spring" uri="http://www.springframework.org/tags" %> 
<% 

  String  currentMenuItem = request.getParameter("activeMenuItem");
  out.print( currentMenuItem);
%> 


<div class="sidebar" id="sidebar">
					<script type="text/javascript">
						try{ace.settings.check('sidebar' , 'fixed')}catch(e){}
					</script>

					<div class="sidebar-shortcuts" id="sidebar-shortcuts">
						<div class="sidebar-shortcuts-large" id="sidebar-shortcuts-large">
							<button class="btn btn-success">
								<i class="icon-signal"></i>
							</button>

							<button class="btn btn-info">
								<i class="icon-pencil"></i>
							</button>

							<button class="btn btn-warning">
								<i class="icon-group"></i>
							</button>

							<button class="btn btn-danger">
								<i class="icon-cogs"></i>
							</button>
						</div>

						<div class="sidebar-shortcuts-mini" id="sidebar-shortcuts-mini">
							<span class="btn btn-success"></span>

							<span class="btn btn-info"></span>

							<span class="btn btn-warning"></span>

							<span class="btn btn-danger"></span>
						</div>
					</div><!-- #sidebar-shortcuts -->

					<ul class="nav nav-list">
						<li id='index_menu_item'>
							<a href="<%=request.getContextPath()%>/pages/index.jsp">
								<i class="icon-dashboard"></i>
								<span class="menu-text"> 我的关注 </span>
							</a>
						</li>
						
						
					  <li id='tms_menu_group'>
							<a href="#" class="dropdown-toggle">
								
								<span class="glyphicon glyphicon-flash"></span>
								<span class="menu-text"> <spring:message code='Tms.menu' /></span>

								<b class="arrow icon-angle-down"></b>
							</a>

							<ul class="submenu">
								<li id='tms_list_menu_item'>
									<a href="<%=request.getContextPath()%>/tms/tmsOrderList.ef">
										<i class="icon-double-angle-right"></i>
										<spring:message code='Tms.list.menu' />
									</a>
								</li>

								<li  id='tms_add_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/devices/device_list.jsp">
										<i class="icon-double-angle-right"></i>
										<spring:message code='Tms.add.menu' />
									</a>
								</li>
							
							</ul>
						</li>
						
						

						<li id='device_menu_group'>
							<a href="#" class="dropdown-toggle">
								
								<span class="glyphicon glyphicon-wrench"></span>
								<span class="menu-text"> 设备管理</span>

								<b class="arrow icon-angle-down"></b>
							</a>

							<ul class="submenu">
															
								<li  id='device_list_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/dev/deviceList.jsp">
										<i class="icon-double-angle-right"></i>
										设备列表
									</a>
								</li>
								<li  id='device_tree_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/dev/deviceTree.jsp">
										<i class="icon-double-angle-right"></i>
										设备树
									</a>
								</li>
								<li  id='device_check_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/chsr/checksteprecordList.jsp">
										<i class="icon-double-angle-right"></i>
										巡检记录
									</a>
								</li>
								
								<li  id='online_check_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/highchart1.jsp">
										<i class="icon-double-angle-right"></i>
										在线检测
									</a>
								</li>
							
							</ul>
						</li>

						<li  id='custrequest_menu_group'>
							<a href="#" class="dropdown-toggle">
								<span class="glyphicon glyphicon-earphone"></span>
								<span class="menu-text"> 故障服务 </span>

								<b class="arrow icon-angle-down"></b>
							</a>

							<ul class="submenu">
								<li  id='custrequest_edit_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/dev/deviceTrobleTree.jsp">
										<i class="icon-double-angle-right"></i>
										 故障申报
									</a>
								</li>

								
								<li  id='custrequest_list_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/dev/deviceTroubleList.jsp">
										<i class="icon-double-angle-right"></i>
										 故障列表
									</a>
								</li>
								<li>
									<a href="<%=request.getContextPath()%>/pages/custrequest/custrequest_trace.jsp">
										<i class="icon-double-angle-right"></i>
										故障跟踪
									</a>
								</li>
							</ul>
						</li>

						<li  id='task_menu_group'>
							<a href="#" class="dropdown-toggle">
								<span class="glyphicon glyphicon-tasks"></span>
								<span class="menu-text">任务管理 </span>

								<b class="arrow icon-angle-down"></b>
							</a>

							<ul class="submenu">
								<li  id='task_edit_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/tasks/task_edit.jsp">
										<i class="icon-double-angle-right"></i>
										新增任务
									</a>
								</li>
								<li  id='auto_create_item'>
									<a href="<%=request.getContextPath()%>/pages/tasks/auto_task.jsp">
										<i class="icon-double-angle-right"></i>
										自动生成任务
									</a>
								</li>
								<li  id='task_list_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/dev/workTaskList.jsp">
										<i class="icon-double-angle-right"></i>
										任务列表
									</a>
								</li>

								<li>
									<a href="<%=request.getContextPath()%>/pages/tasks/tasktrace.jsp">
										<i class="icon-double-angle-right"></i>
										任务跟踪
									</a>
								</li>
								
							</ul>
						</li>
						
						<li  id='wms_menu_group'>
							<a href="#" class="dropdown-toggle">
								<span class="glyphicon glyphicon-tasks"></span>
								<span class="menu-text">备品备件 </span>

								<b class="arrow icon-angle-down"></b>
							</a>

							<ul class="submenu">
								<li  id='wms_inbund_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/wms/stockInboundList.jsp">
										<i class="icon-double-angle-right"></i>
										入库单列表
									</a>
								</li>
								<li  id='wms_outbound_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/wms/stockOutboundList.jsp">
										<i class="icon-double-angle-right"></i>
										出库单列表
									</a>
								</li>
								<li  id='wms_inventory_menu_item'>
									<a href="<%=request.getContextPath()%>/pages/wms/stockInventoryList.jsp">
										<i class="icon-double-angle-right"></i>
										库存查询
									</a>
								</li>

								
							</ul>
						</li>

						

					<li id='calendar_menu_group'>
					       <a href="#" class="dropdown-toggle">
								<span class="glyphicon glyphicon-tasks"></span>
								<span class="menu-text">时间管理 </span>

								<b class="arrow icon-angle-down"></b>
							</a>
							<ul class="submenu">
							   <li  id='calendarMenuItem'>
									<a href="<%=request.getContextPath()%>/pages/schedule/calendar.jsp">
										<i class="icon-double-angle-right"></i>
										<span>
										       日历管理
										      <span class="badge badge-transparent tooltip-error" title="2&nbsp;Important&nbsp;Events">
										      <i class="icon-warning-sign red bigger-130"></i>
										    </span>  
									    </span>
									</a>
								</li>
							
							</ul>
						</li>

					

						<li id='basedata_menu_group'>
							<a href="#" class="dropdown-toggle">
								<i class="icon-tag"></i>
								<span class="menu-text"><spring:message code='Basedata.menu' /> </span>

								<b class="arrow icon-angle-down"></b>
							</a>

							<ul class="submenu">
							   <li id='countryMenuItem'>
								   <a href= "<%=request.getContextPath()%>/areabase/countryList.ef">
										<i class="icon-double-angle-right"></i>
										<spring:message code='BaseData.Country.menu' /> 
									</a>
								</li>
								<li id='provinceMenuItem'>
								   <a href= "<%=request.getContextPath()%>/areabase/provinceList.ef">
										<i class="icon-double-angle-right"></i>
										<spring:message code='BaseData.Province.menu' /> 
									</a>
								</li>
								<li id='cityMenuItem'>
								   <a href= "<%=request.getContextPath()%>/areabase/cityList.ef">
										<i class="icon-double-angle-right"></i>
										<spring:message code='BaseData.City.menu' /> 
									</a>
								</li>
								<li id='regionMenuItem'>
								   <a href= "<%=request.getContextPath()%>/areabase/regionList.ef">
										<i class="icon-double-angle-right"></i>
										<spring:message code='BaseData.Region.menu' /> 
									</a>
								</li>
								<li id='streetMenuItem'>
								   <a href= "<%=request.getContextPath()%>/areabase/streetList.ef">
										<i class="icon-double-angle-right"></i>
										<spring:message code='BaseData.Street.menu' /> 
									</a>
								</li>
								<li id='basedatatypeMenuItem'>
								   <a href= "<%=request.getContextPath()%>/basdict/start.ef">
										<i class="icon-double-angle-right"></i>
										<spring:message code='BaseData.DataType.menu' /> 
									</a>
								</li>
								
								<li id='factoryMenuItem'>
								   <a href= "<%=request.getContextPath()%>/bas/factoryList.ef">										<i class="icon-double-angle-right"></i>
										工厂列表
									</a>
								</li>
								
								<li id='factoryLocationMenuItem'>
								   <a href= "<%=request.getContextPath()%>/bas/factoryLocationList.ef">										<i class="icon-double-angle-right"></i>
										工厂位置列表
									</a>
								</li>
								
								<li id='factoryZoneMenuItem'>
								   <a href= "<%=request.getContextPath()%>/bas/factoryZoneList.ef">										<i class="icon-double-angle-right"></i>
										工厂区域列表
									</a>
								</li>

								<li>
									<a href="inbox.html">
										<i class="icon-double-angle-right"></i>
										规则设置
									</a>
								</li>

								<li>
									<a href="pricing.html">
										<i class="icon-double-angle-right"></i>
										
									</a>
								</li>
								
							</ul>
						</li>
						
						<li id='customersupplier_menu_group'>
							<a href="#" class=" dropdown-toggle"> <!-- -->
								<span class="glyphicon glyphicon-lock"></span>
								<span class="menu-text"><spring:message code='customersupplier.menu' />  </span>
								<b class="arrow icon-angle-down"></b>
							</a>

							<ul class="submenu">
								
								<li id='customerMenuItem'>
								   <a href= "<%=request.getContextPath()%>/security/organizationList.ef">
										<i class="icon-double-angle-right"></i>
										<span class="menu-text"><spring:message code='customersupplier.customer.menu' /> </span>
										
									</a>
								</li>
								
								
								<li id='expressMenuItem'>
								   <a href= "<%=request.getContextPath()%>/security/emsList.ef">
										<i class="icon-double-angle-right"></i>
										<span class="menu-text"><spring:message code='customersupplier.express.menu' /></span>
									</a>
								</li>
								
								<li id='supplierMenuItem'>
								   <a href= "<%=request.getContextPath()%>/bas/supplierList.ef">
										<i class="icon-double-angle-right"></i>
										<span class="menu-text"><spring:message code='customersupplier.supplier.menu' /></span>
									</a>
								</li>

								

								
								
							</ul>
						</li>

						
					
					
					<li id='security_menu_group'>
							<a href="#" class=" dropdown-toggle"> <!-- -->
								<span class="glyphicon glyphicon-lock"></span>
								<span class="menu-text"><spring:message code='Security.Menu' />  </span>
								<b class="arrow icon-angle-down"></b>
							</a>

							<ul class="submenu">
							   
								 <li id='departsTreeMenuItem'>
								   <a href= "<%=request.getContextPath()%>/security/startDepartTree.ef">
										<i class="icon-double-angle-right"></i>
										<span class="menu-text"><spring:message code='Security.DepartsTree.menu' /> </span>										
									</a>
								</li>
								<li id='userMenuItem'>
								   <a href= "<%=request.getContextPath()%>/security/userList.ef">
										<i class="icon-double-angle-right"></i>
										<span class="menu-text"><spring:message code='Security.User.menu' /> </span>										
									</a>
								</li>
								
								<li id='roleMenuItem'>
								   <a href= "<%=request.getContextPath()%>/security/roleList.ef">
										<i class="icon-double-angle-right"></i>
										<span class="menu-text"><spring:message code='Security.Role.menu' /></span>
									</a>
								</li>
								
								 <li id='menuTreeMenuItem'>
								   <a href= "<%=request.getContextPath()%>/security/startMenuTree.ef">
										<i class="icon-double-angle-right"></i>
										<span class="menu-text"><spring:message code='Security.MenuTree.menu' /> </span>										
									</a>
								</li>


								
							</ul>
						</li>

						
					</ul><!-- /.nav-list -->

					<div class="sidebar-collapse" id="sidebar-collapse">
						<i class="icon-double-angle-left" data-icon1="icon-double-angle-left" data-icon2="icon-double-angle-right"></i>
					</div>

					<script type="text/javascript">
						try{ace.settings.check('sidebar' , 'collapsed')}catch(e){}
					</script>
				</div>
