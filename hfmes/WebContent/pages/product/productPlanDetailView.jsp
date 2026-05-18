<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>
<html>

<%@include file="/common/including.jsp"%> 

<body>						
											 <table class='table table-striped itable'>
											    <tr>
											       <td>内部合同号</td>
											       <td>客户名称</td>
											       <td>计划数量</td>
											       <td>完成数量</td>
											    </tr>
											    <tr>
											       <td>${productPlanDetail.orderNo}</td>
											       <td>${productPlanDetail.customerNameCn}</td>
											       <td>${productPlanDetail.qty}</td>
											       <td>${productPlanDetail.completeQty}</td>
											    </tr>
											    <tr>
											       <td>型号</td>
											       <td>额定电压(KV)</td>
											       <td>额定电流(A)</td>
											       <td>额定短路开断电流(KA)</td>
											    </tr>
											    <tr>
											       <td>${productPlanDetail.productCode}</td>
											       <td>${productPlanDetail.ratedVoltage}</td>
											       <td>${productPlanDetail.ratedCurrent}</td>
											       <td>${productPlanDetail.ratedShortcutSwcurrent}</td>
											    </tr>
											    <tr>
											       <td>框架型号</td>
											       <td>固封极柱／真空灭弧厂家</td>
											       <td>极柱型号</td>
											       <td>对地耐压(KV)</td>
											       
											    </tr>
											    <tr>
											       <td>${productPlanDetail.frameModel}</td>
											       <td>${productPlanDetail.pollProvider}</td>
											       <td>${productPlanDetail.pollCode}</td>
											       <td>${productPlanDetail.groundWithstandVoltage}</td>
											       
											    </tr>
											    <tr>
											       <td>断口电压(KV)</td>
											       <td>相间距(mm)</td>
											       <td>上下触头间距(mm)</td>
											       <td>下触头到壳体距离(mm)</td>
											       
											    </tr>
											    <tr>
											       <td>${productPlanDetail.acrossVoltage}</td>
											       <td>${productPlanDetail.phraseDistance}</td>
											       <td>${productPlanDetail.contactUpdownDistance}</td>
											       <td>${productPlanDetail.contactGroundDistance}</td>
											       
											    </tr>
											    
											    <tr>
											       <td>静触头尺寸(mm)</td>
											       <td>整体高度(mm)</td>
											       <td>深度(mm)</td>
											       <td>最高海拔(m)</td>
											       
											       
											    </tr>
											    <tr>
											       <td>${productPlanDetail.armSize}</td>
											       <td>${productPlanDetail.height}</td>
											       <td>${productPlanDetail.depth}</td>
											       <td>${productPlanDetail.maxHighland}</td>
											       
											       
											    </tr>
											    
											    <tr>
											      <td>合闸额定电压</td>
											       <td>分闸额定电压</td>
											       <td>储能额定电压</td>
											       <td>是否含合闸闭锁</td>
											       
											    </tr>
											    <tr>
											       <td>${productPlanDetail.switchonRatedVoltage}</td>
											       <td>${productPlanDetail.switchoffRatedVoltage}</td>
											       <td>${productPlanDetail.storageRatedVoltage}</td>
											       <td>
											           <c:choose>
																		    <c:when test="${productPlanDetail.haveLock==1}">
																				   有
																			</c:when>
																			 <c:when test="${productPlanDetail.haveLock==0}">
																				   无
																			</c:when>
																			 <c:when test="${productPlanDetail.haveLock==-1}">
																				   待定
																			</c:when>
														</c:choose>					
																		  
											       </td>
											       
											    </tr>
											     <tr>
											       <td>是否含小车闭锁</td>
											       <td>底盘车类型</td>
											       <td>雷电冲击耐受电压(KV)</td>
											       <td>老炼设置</td>
											       
											    </tr>
											    <tr>
											       <td><c:choose>
																		    <c:when test="${productPlanDetail.carLock==1}">
																				   有
																			</c:when>
																			 <c:when test="${productPlanDetail.carLock==0}">
																				   无
																			</c:when>
																			 <c:when test="${productPlanDetail.carLock==-1}">
																				   待定
																			</c:when>
														</c:choose>	
											       </td>
											       <td>${productPlanDetail.chassisCarModel}</td>
											       <td>${productPlanDetail.impulseWithstandVoltage}</td>
											       <td>${productPlanDetail.burnIn}</td>
											       
											    </tr>
											    <tr>
											       <td>整流桥个数</td>
											       <td>防跳设置</td>
											       <td>二次回路</td>
											       <td>整机重量(kg)</td>
											    </tr>
											    <tr>
											       <td>${productPlanDetail.retifierBridgeCount}</td>
											       <td> <c:choose>
																		    <c:when test="${productPlanDetail.skipEnable==1}">
																				   有
																			</c:when>
																			 <c:when test="${productPlanDetail.skipEnable==0}">
																				   无
																			</c:when>
																			 <c:when test="${productPlanDetail.skipEnable==-1}">
																				   待定
																			</c:when>
														</c:choose>	
													　　
											       </td>
											       <td>${productPlanDetail.secondCircuit}</td>
											       <td>${productPlanDetail.weight}</td>
											    </tr>
											 </table>
									
							
	

			
</body>
</html>