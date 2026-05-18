<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="productPlanRouter" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  内部编码</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="内部编码"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('codeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  中文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="中文名"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nameCnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  英文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="英文名"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('nameEnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="qtyTxt" class="input-group-text ems-input-label">
																		  数量(计划 ）</label>
	
																		
																			
																				<springform:input type="text"  id='qtyTxt' path="qty"  placeholder="数量(计划 ）"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('qtyTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wbsTxt" class="input-group-text ems-input-label">
																		  wbs</label>
	
																		
																			
																				<springform:input type="text"  id='wbsTxt' path="wbs"  placeholder="wbs"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('wbsTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="routerNoTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='routerNoTxt' path="routerNo"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('routerNoTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="orderNoTxt" class="input-group-text ems-input-label">
																		  客户订单编号</label>
	
																		
																			
																				<springform:input type="text"  id='orderNoTxt' path="orderNo"  placeholder="客户订单编号"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('orderNoTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="completeQtyTxt" class="input-group-text ems-input-label">
																		  完成数量</label>
	
																		
																			
																				<springform:input type="text"  id='completeQtyTxt' path="completeQty"  placeholder="完成数量"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('completeQtyTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="workingQtyTxt" class="input-group-text ems-input-label">
																		  已经领取，正在加工数量</label>
	
																		
																			
																				<springform:input type="text"  id='workingQtyTxt' path="workingQty"  placeholder="已经领取，正在加工数量"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('workingQtyTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="customerNameCnTxt" class="input-group-text ems-input-label">
																		  客户名称中文</label>
	
																		
																			
																				<springform:input type="text"  id='customerNameCnTxt' path="customerNameCn"  placeholder="客户名称中文"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('customerNameCnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="heightTxt" class="input-group-text ems-input-label">
																		  整体高度</label>
	
																		
																			
																				<springform:input type="text"  id='heightTxt' path="height"  placeholder="整体高度"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('heightTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="depthTxt" class="input-group-text ems-input-label">
																		  深度（厚度）</label>
	
																		
																			
																				<springform:input type="text"  id='depthTxt' path="depth"  placeholder="深度（厚度）"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('depthTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="weightTxt" class="input-group-text ems-input-label">
																		  重量</label>
	
																		
																			
																				<springform:input type="text"  id='weightTxt' path="weight"  placeholder="重量"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('weightTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="widthTxt" class="input-group-text ems-input-label">
																		  总宽度</label>
	
																		
																			
																				<springform:input type="text"  id='widthTxt' path="width"  placeholder="总宽度"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('widthTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="serialTypeTxt" class="input-group-text ems-input-label">
																		  柜体系列</label>
	
																		
																			
																				<springform:input type="text"  id='serialTypeTxt' path="serialType"  placeholder="柜体系列"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('serialTypeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedVoltageTxt" class="input-group-text ems-input-label">
																		  额定电压(kV)</label>
	
																		
																			
																				<springform:input type="text"  id='ratedVoltageTxt' path="ratedVoltage"  placeholder="额定电压(kV)"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedVoltageTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedCurrentTxt" class="input-group-text ems-input-label">
																		  额定电流(A)</label>
	
																		
																			
																				<springform:input type="text"  id='ratedCurrentTxt' path="ratedCurrent"  placeholder="额定电流(A)"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedCurrentTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rateFrquencyTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='rateFrquencyTxt' path="rateFrquency"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rateFrquencyTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedShortcircuitBreakingCurrentTxt" class="input-group-text ems-input-label">
																		  额定短路开断电流</label>
	
																		
																			
																				<springform:input type="text"  id='ratedShortcircuitBreakingCurrentTxt' path="ratedShortcircuitBreakingCurrent"  placeholder="额定短路开断电流"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedShortcircuitBreakingCurrentTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedShortcircuitMakingPeakCurrentTxt" class="input-group-text ems-input-label">
																		  额定短路关合电流（峰值）</label>
	
																		
																			
																				<springform:input type="text"  id='ratedShortcircuitMakingPeakCurrentTxt' path="ratedShortcircuitMakingPeakCurrent"  placeholder="额定短路关合电流（峰值）"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedShortcircuitMakingPeakCurrentTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedPeakWithstandPeakCurrentTxt" class="input-group-text ems-input-label">
																		  额定峰值耐受电流（峰值）</label>
	
																		
																			
																				<springform:input type="text"  id='ratedPeakWithstandPeakCurrentTxt' path="ratedPeakWithstandPeakCurrent"  placeholder="额定峰值耐受电流（峰值）"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedPeakWithstandPeakCurrentTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedShorttimeWithstandCurrentTxt" class="input-group-text ems-input-label">
																		  额定短时耐受电流(kA)</label>
	
																		
																			
																				<springform:input type="text"  id='ratedShorttimeWithstandCurrentTxt' path="ratedShorttimeWithstandCurrent"  placeholder="额定短时耐受电流(kA)"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedShorttimeWithstandCurrentTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedShortDurationTxt" class="input-group-text ems-input-label">
																		  短时耐受时间</label>
	
																		
																			
																				<springform:input type="text"  id='ratedShortDurationTxt' path="ratedShortDuration"  placeholder="短时耐受时间"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedShortDurationTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedLightningImpulseWithstandPhaseVoltageTxt" class="input-group-text ems-input-label">
																		  额定雷电冲击耐受电压-相间</label>
	
																		
																			
																				<springform:input type="text"  id='ratedLightningImpulseWithstandPhaseVoltageTxt' path="ratedLightningImpulseWithstandPhaseVoltage"  placeholder="额定雷电冲击耐受电压-相间"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedLightningImpulseWithstandPhaseVoltageTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedLightningImpulseWithstandAcrossVoltageTxt" class="input-group-text ems-input-label">
																		  额定雷电冲击耐受电压-隔离断口</label>
	
																		
																			
																				<springform:input type="text"  id='ratedLightningImpulseWithstandAcrossVoltageTxt' path="ratedLightningImpulseWithstandAcrossVoltage"  placeholder="额定雷电冲击耐受电压-隔离断口"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedLightningImpulseWithstandAcrossVoltageTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedPowerfrequencyWithstandPhaseVoltageTxt" class="input-group-text ems-input-label">
																		  额定 1min 工频耐受电压-  相间</label>
	
																		
																			
																				<springform:input type="text"  id='ratedPowerfrequencyWithstandPhaseVoltageTxt' path="ratedPowerfrequencyWithstandPhaseVoltage"  placeholder="额定 1min 工频耐受电压-  相间"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedPowerfrequencyWithstandPhaseVoltageTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedPowerfrequencyWithstandAcrossVoltageTxt" class="input-group-text ems-input-label">
																		  额定 1min 工频耐受电压-  断口</label>
	
																		
																			
																				<springform:input type="text"  id='ratedPowerfrequencyWithstandAcrossVoltageTxt' path="ratedPowerfrequencyWithstandAcrossVoltage"  placeholder="额定 1min 工频耐受电压-  断口"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedPowerfrequencyWithstandAcrossVoltageTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedPowerfrequencyWithstandVoltageTxt" class="input-group-text ems-input-label">
																		  辅助回路和控制回路额定工频耐受电压</label>
	
																		
																			
																				<springform:input type="text"  id='ratedPowerfrequencyWithstandVoltageTxt' path="ratedPowerfrequencyWithstandVoltage"  placeholder="辅助回路和控制回路额定工频耐受电压"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedPowerfrequencyWithstandVoltageTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="ratedVoltageAuxiliaryTxt" class="input-group-text ems-input-label">
																		  分合闸装置和辅助回路的额定电压</label>
	
																		
																			
																				<springform:input type="text"  id='ratedVoltageAuxiliaryTxt' path="ratedVoltageAuxiliary"  placeholder="分合闸装置和辅助回路的额定电压"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('ratedVoltageAuxiliaryTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="remark1Txt" class="input-group-text ems-input-label">
																		   备注</label>
	
																		
																			
																				<springform:input type="text"  id='remark1Txt' path="remark1"  placeholder=" 备注"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('remark1Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="remark2Txt" class="input-group-text ems-input-label">
																		  备注2</label>
	
																		
																			
																				<springform:input type="text"  id='remark2Txt' path="remark2"  placeholder="备注2"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('remark2Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="seqTxt" class="input-group-text ems-input-label">
																		  排序</label>
	
																		
																			
																				<springform:input type="text"  id='seqTxt' path="seq"  placeholder="排序"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('seqTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="actualStartDatetimeTxt" class="input-group-text ems-input-label">
																		  实际开始时间</label>
	
																		
																			
																				<springform:input type="text"  id='actualStartDatetimeTxt' path="actualStartDatetime"  placeholder="实际开始时间"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('actualStartDatetimeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="actualEndDatetimeTxt" class="input-group-text ems-input-label">
																		  实际加工结束时间</label>
	
																		
																			
																				<springform:input type="text"  id='actualEndDatetimeTxt' path="actualEndDatetime"  placeholder="实际加工结束时间"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('actualEndDatetimeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="planStartDatetimeTxt" class="input-group-text ems-input-label">
																		  计划开工时间</label>
	
																		
																			
																				<springform:input type="text"  id='planStartDatetimeTxt' path="planStartDatetime"  placeholder="计划开工时间"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('planStartDatetimeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="planEndDatetimeTxt" class="input-group-text ems-input-label">
																		  计划结束时间（下线）时间</label>
	
																		
																			
																				<springform:input type="text"  id='planEndDatetimeTxt' path="planEndDatetime"  placeholder="计划结束时间（下线）时间"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('planEndDatetimeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="statusTxt" class="input-group-text ems-input-label">
																		  0-新计划 1-产线已经排程   2-开始生产 3-已经完工下线 4- 已经中止 5-已经取消</label>
	
																		
																			
																				<springform:input type="text"  id='statusTxt' path="status"  placeholder="0-新计划 1-产线已经排程   2-开始生产 3-已经完工下线 4- 已经中止 5-已经取消"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('statusTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="woTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='woTxt' path="wo"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('woTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="moTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='moTxt' path="mo"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('moTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="sortNoTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='sortNoTxt' path="sortNo"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('sortNoTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="categoryTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='categoryTxt' path="category"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('categoryTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="gasboxNumTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='gasboxNumTxt' path="gasboxNum"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('gasboxNumTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="combineTypeTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='combineTypeTxt' path="combineType"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('combineTypeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="productCodeTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='productCodeTxt' path="productCode"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('productCodeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="switchGearSnsTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='switchGearSnsTxt' path="switchGearSns"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('switchGearSnsTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="solutionCodeTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='solutionCodeTxt' path="solutionCode"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('solutionCodeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="serialCodeTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='serialCodeTxt' path="serialCode"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('serialCodeTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="qcPassedTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='qcPassedTxt' path="qcPassed"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('qcPassedTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="qcTimesTxt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='qcTimesTxt' path="qcTimes"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('qcTimesTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
									        
											<div class="clearfix form-actions" style='text-align:center'>
										       <!-- <div class="col-md-offset-3  col-md-9">-->										         
											    <button type="button"   class=" btn btn-sm btn-primary" id="saveBtn">
															<spring:message code="button.save"/>
															<i class="icon-ok bigger-110"></i>
												</button>		

											     &nbsp; &nbsp; &nbsp;&nbsp;&nbsp;&nbsp;
											     <button type="reset" class="btn btn-sm">
															<spring:message code='button.reset'/>															
															<i class="icon-undo"></i>
												</button>
												
									      	
									      
									      <div id='messageDiv'></div>
												
										   </div>									
												
									</springform:form >
								</div>

										
						</div><!-- /widget-body -->
						</div><!-- /signup-box -->
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('qty',$('#qtyTxt').val());
					formdata.append('wbs',$('#wbsTxt').val());
					formdata.append('routerNo',$('#routerNoTxt').val());
					formdata.append('orderNo',$('#orderNoTxt').val());
					formdata.append('completeQty',$('#completeQtyTxt').val());
					formdata.append('workingQty',$('#workingQtyTxt').val());
					formdata.append('customerNameCn',$('#customerNameCnTxt').val());
					formdata.append('height',$('#heightTxt').val());
					formdata.append('depth',$('#depthTxt').val());
					formdata.append('weight',$('#weightTxt').val());
					formdata.append('width',$('#widthTxt').val());
					formdata.append('serialType',$('#serialTypeTxt').val());
					formdata.append('ratedVoltage',$('#ratedVoltageTxt').val());
					formdata.append('ratedCurrent',$('#ratedCurrentTxt').val());
					formdata.append('rateFrquency',$('#rateFrquencyTxt').val());
					formdata.append('ratedShortcircuitBreakingCurrent',$('#ratedShortcircuitBreakingCurrentTxt').val());
					formdata.append('ratedShortcircuitMakingPeakCurrent',$('#ratedShortcircuitMakingPeakCurrentTxt').val());
					formdata.append('ratedPeakWithstandPeakCurrent',$('#ratedPeakWithstandPeakCurrentTxt').val());
					formdata.append('ratedShorttimeWithstandCurrent',$('#ratedShorttimeWithstandCurrentTxt').val());
					formdata.append('ratedShortDuration',$('#ratedShortDurationTxt').val());
					formdata.append('ratedLightningImpulseWithstandPhaseVoltage',$('#ratedLightningImpulseWithstandPhaseVoltageTxt').val());
					formdata.append('ratedLightningImpulseWithstandAcrossVoltage',$('#ratedLightningImpulseWithstandAcrossVoltageTxt').val());
					formdata.append('ratedPowerfrequencyWithstandPhaseVoltage',$('#ratedPowerfrequencyWithstandPhaseVoltageTxt').val());
					formdata.append('ratedPowerfrequencyWithstandAcrossVoltage',$('#ratedPowerfrequencyWithstandAcrossVoltageTxt').val());
					formdata.append('ratedPowerfrequencyWithstandVoltage',$('#ratedPowerfrequencyWithstandVoltageTxt').val());
					formdata.append('ratedVoltageAuxiliary',$('#ratedVoltageAuxiliaryTxt').val());
					formdata.append('remark1',$('#remark1Txt').val());
					formdata.append('remark2',$('#remark2Txt').val());
					formdata.append('seq',$('#seqTxt').val());
					formdata.append('actualStartDatetime',$('#actualStartDatetimeTxt').val());
					formdata.append('actualEndDatetime',$('#actualEndDatetimeTxt').val());
					formdata.append('planStartDatetime',$('#planStartDatetimeTxt').val());
					formdata.append('planEndDatetime',$('#planEndDatetimeTxt').val());
					formdata.append('status',$('#statusTxt').val());
					formdata.append('wo',$('#woTxt').val());
					formdata.append('mo',$('#moTxt').val());
					formdata.append('sortNo',$('#sortNoTxt').val());
					formdata.append('category',$('#categoryTxt').val());
					formdata.append('gasboxNum',$('#gasboxNumTxt').val());
					formdata.append('combineType',$('#combineTypeTxt').val());
					formdata.append('productCode',$('#productCodeTxt').val());
					formdata.append('switchGearSns',$('#switchGearSnsTxt').val());
					formdata.append('solutionCode',$('#solutionCodeTxt').val());
					formdata.append('serialCode',$('#serialCodeTxt').val());
					formdata.append('qcPassed',$('#qcPassedTxt').val());
					formdata.append('qcTimes',$('#qcTimesTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/product/ajaxSaveProductPlanRouterDetail.ef";
                        jQuery.ajax( {  
						type:"POST",
				        url : actionUrl,  
				        data : formdata , /*formdata,*/  
				        user : "json",  
				        cache : false,  
				        processData : false,
				        contentType : false,  
				        error : function() {  				              
				            alert("操作不成功！");
				        },  
				        success : function(data) {
				        	data=JSON.parse(data);
				        	if(data.resultCode.localeCompare("success")!=0){
				        		errstr="<table><tr><th align='center'>错误属性</th><th align='center'>错误代码</th><th align='center'>错误信息</th></tr>";
				        		errstr= errstr+"<tr><td align='left'>数据错误</td><td align='left'>"+data.resultCode +"</td><td align='left'>"+data.message+"</td></tr>";
				        		//if(typeof(data.baseErrors)!="undefined")
				        		if(data.baseErrors)
				        		for(i=0 ;i< data.baseErrors.length;i++){
				        			ferror= data.baseErrors[i];	
				        			errstr= errstr+"<tr><td align='left'>"+ferror.fieldName+"</td><td align='left'>"+ferror.codeName+"</td><td align='left'>"+ferror.description+"</td></tr>";
			        			   
			        		    }
				        		errstr=errstr+"</table>";
				        		 $('#messageDiv').html(errstr);
				        	}else{
				        	   //$('#messageDiv').html('保存成功');
				        	    showNotify();
				        	    edit_productPlanRouter_dialog.dialog("close");
				        	    reloadDataGrid();
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>		

<script type="text/javascript">
function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
}
function clearText(textId){
	
	$("#"+textId).val("");
	
}
</script>				

