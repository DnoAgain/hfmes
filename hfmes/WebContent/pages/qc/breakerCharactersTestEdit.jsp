<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>


     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="breakerCharactersTest" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		 产品序列号</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="断路器产品编码(breaker_product.code)"  class="form-control "  />
																			</span>
																		</div>
																		<label for="breakerTypeCodeTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  型号</label>
	
																		<div class="col-xs-10 col-sm-3">
																			
																				<springform:input type="text"  id='breakerTypeCodeTxt' path="breakerTypeCode"  placeholder="断路器型号"  class="form-control "  readOnly="true" />
																				<springform:input type="hidden"  id='nameCnTxt' path="nameCn"    />
																			</span>
																		</div>
												</div>
												
												
											
												<div class='input-group' style='margin:8px'>
																		<label for="countOfHightvoltageTxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  测试工位</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<%-- <springform:input type="text"  id='workstationcodeTxt' path="workstationCode"  placeholder=""  class="form-control " /> --%>
                                                                                 <springform:select  path="workstationCode" items="${workstationcodeList}" itemLabel="nameCn"  
                                                                                  itemValue="code"  class="form-control" id="workstationcodeTxt"></springform:select>   
																			</span>
																		</div>
																		<label for="operatorNameTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  操作员</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='operatorNameTxt' path="operatorName"  placeholder="操作员编码"  class="form-control "  />
																			</span>
																		</div>
																		<label for="nameEnTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																	   测试结果</label>

																	<div class="col-xs-10 col-sm-2">
																		
																			<springform:select  id='resultTxt' path="result"   class="form-control "  >
																			  <springform:option value="1">通过</springform:option>
																			   <springform:option value="0">未通过</springform:option>
																			</springform:select>
																		</span>
																	</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="startTimeTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		    测试从</label>
	
																		<div class="col-xs-10 col-sm-3">
																			<div class="input-group date form_date" data-date="" data-date-format="yyyy/MM/dd" data-link-field="dtp_input1" data-link-format="yyyy-mm-dd">
                                                                                    <input id="startTimeTxt" class="form-control" path="startTime"  size="16" type="text" value=""  readonly>
                                                                                      
					                                                                  <span class="input-group-text"><span class="glyphicon glyphicon-calendar"></span></span>
                                                                                   </div>
                                                                                   <input type="hidden" id="dtp_input1" value="" />
																		</div>
																		<input type="text"   id="starttimeHhMmTxt" class="col-sm-1 "/>
																		
																		<label for="endTimeTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  到</label>
	
																		<div class="col-xs-10 col-sm-3">
																				<div class="input-group date form_date" data-date="" data-date-format="yyyy/MM/dd" data-link-field="dtp_input2" data-link-format="yyyy-mm-dd">
                                                                                    <input id="endtimeTxt" class="form-control" path="endTime"  size="16" type="text" value=""  readonly>
                                                                                      
					                                                                  <span class="input-group-text"><span class="glyphicon glyphicon-calendar"></span></span>
                                                                                   </div>
                                                                                   <input type="hidden" id="dtp_input2" value="" />
																		</div>
																		<input type="text"   id="endtimeHhMmTxt" class="col-sm-1 "/>
																			  
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="numVacuumroomATxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  真空灭弧室A编号</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='numVacuumroomATxt' path="numVacuumroomA"  placeholder="在真空灭弧A的编号"  class="form-control "  />
																			</span>
																		</div>
																		
																		
																		<label for="numVacuumroomBTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B编号</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='numVacuumroomBTxt' path="numVacuumroomB"  placeholder="在真空灭弧B的编号"  class="form-control "  />
																			</span>
																		</div>
																		
																		<label for="numVacuumroomCTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C编号</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='numVacuumroomCTxt' path="numVacuumroomC"  placeholder="在真空灭弧C的编号"  class="form-control "  />
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="actionCurrentTxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  合闸动作电流(A)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='actionCurrentTxt' path="actionCurrent"  placeholder="动作电流(A)"  class="form-control "  />
																			</span>
																		</div>
																		<label for="correspondingPeriodTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  同期</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='correspondingPeriodTxt' path="correspondingPeriod"  placeholder="同期"  class="form-control "  />
																			</span>
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="actionTimeATxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  合闸动作时间A(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='actionTimeATxt' path="actionTimeA"  placeholder="动作时间A(ms)"  class="form-control "  />
																			</span>
																		</div>
																		<label for="actionTimeBTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='actionTimeBTxt' path="actionTimeB"  placeholder="动作时间B(ms)"  class="form-control "  />
																			</span>
																		</div>
																		<label for="actionTimeCTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='actionTimeCTxt' path="actionTimeC"  placeholder="动作时间C(ms)"  class="form-control "  />
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="speedATxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  合闸速度A(m/s)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='speedATxt' path="speedA"  placeholder="速度A"  class="form-control "  />
																			</span>
																		</div>
																		<label for="speedBTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B(m/s)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='speedBTxt' path="speedB"  placeholder="速度B"  class="form-control "  />
																			</span>
																		</div>
																		<label for="speedCTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C(m/s)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='speedCTxt' path="speedC"  placeholder="速度C"  class="form-control "  />
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="distanceATxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  合闸行程A(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='distanceATxt' path="distanceA"  placeholder="行程a"  class="form-control "  />
																			</span>
																		</div>
																		<label for="distanceBTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		   B(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='distanceBTxt' path="distanceB"  placeholder="行程 b"  class="form-control "  />
																			</span>
																		</div>
																		<label for="distanceCTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='distanceCTxt' path="distanceC"  placeholder="行程C"  class="form-control "  />
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="superDistanceATxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  合闸超行程A(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='superDistanceATxt' path="superDistanceA"  placeholder="超行程 A"  class="form-control "  />
																			</span>
																		</div>
																		<label for="superDistanceBTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='superDistanceBTxt' path="superDistanceB"  placeholder="超行程B"  class="form-control "  />
																			</span>
																		</div>
																		<label for="superDistanceCTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='superDistanceCTxt' path="superDistanceC"  placeholder="超行程C"  class="form-control "  />
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="clearanceATxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  合闸开距A(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='clearanceATxt' path="clearanceA"  placeholder="开距A"  class="form-control "  />
																			</span>
																		</div>
																		<label for="clearanceBTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='clearanceBTxt' path="clearanceB"  placeholder="开距B"  class="form-control "  />
																			</span>
																		</div>
																		<label for="clearanceCTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='clearanceCTxt' path="clearanceC"  placeholder="开距C"  class="form-control "  />
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="overshootATxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  合闸过冲A(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='overshootATxt' path="overshootA"  placeholder="过冲A"  class="form-control "  />
																			</span>
																		</div>
																		<label for="overshootBTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='overshootBTxt' path="overshootB"  placeholder="过冲B"  class="form-control "  />
																			</span>
																		</div>
																		<label for="overshootCTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='overshootCTxt' path="overshootC"  placeholder="过冲C"  class="form-control "  />
																			</span>
																		</div>
																		
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="ricochetATxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  合闸反弹A(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='ricochetATxt' path="ricochetA"  placeholder="反弹A"  class="form-control "  />
																			</span>
																		</div>
																		<label for="ricochetBTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='ricochetBTxt' path="ricochetB"  placeholder="反弹B"  class="form-control "  />
																			</span>
																		</div>
																		<label for="ricochetCTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='ricochetCTxt' path="ricochetC"  placeholder="反弹C"  class="form-control "  />
																			</span>
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="boundATxt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  合闸弹跳A(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='boundATxt' path="boundA"  placeholder="反弹A"  class="form-control "  />
																			</span>
																		</div>
																		<label for="boundBTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='boundBTxt' path="boundB"  placeholder="反弹B"  class="form-control "  />
																			</span>
																		</div>
																		<label for="boundCTxt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='boundCTxt' path="boundC"  placeholder="反弹C"  class="form-control "  />
																			</span>
																		</div>
												</div>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="actionCurrent1Txt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  分闸动作电流1</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='actionCurrent1Txt' path="actionCurrent1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="correspondingPeriod1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  分闸同期</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='correspondingPeriod1Txt' path="correspondingPeriod1"  placeholder="同期1"  class="form-control "  />
																			</span>
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="actionTimeA1Txt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  分闸动作时间A1(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='actionTimeA1Txt' path="actionTimeA1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="actionTimeB1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B1(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='actionTimeB1Txt' path="actionTimeB1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="actionTimeC1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C1(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='actionTimeC1Txt' path="actionTimeC1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="speedA1Txt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  分闸速度A1(m/s)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='speedA1Txt' path="speedA1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="speedB1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B1(m/s)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='speedB1Txt' path="speedB1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="speedC1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C1(m/s)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='speedC1Txt' path="speedC1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="distanceA1Txt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  分闸行程A1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='distanceA1Txt' path="distanceA1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="distanceB1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='distanceB1Txt' path="distanceB1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="distanceC1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='distanceC1Txt' path="distanceC1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="superDistanceA1Txt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  分闸超行程A1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='superDistanceA1Txt' path="superDistanceA1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="superDistanceB1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='superDistanceB1Txt' path="superDistanceB1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="superDistanceC1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='superDistanceC1Txt' path="superDistanceC1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="clearanceA1Txt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  分闸开距A1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='clearanceA1Txt' path="clearanceA1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="clearanceB1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='clearanceB1Txt' path="clearanceB1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="clearanceC1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='clearanceC1Txt' path="clearanceC1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="overshootA1Txt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  分闸过冲A1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='overshootA1Txt' path="overshootA1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="overshootB1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='overshootB1Txt' path="overshootB1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="overshootC1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='overshootC1Txt' path="overshootC1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="ricochetA1Txt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  分闸反弹A1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='ricochetA1Txt' path="ricochetA1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="ricochetB1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='ricochetB1Txt' path="ricochetB1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="ricochetC1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C1(mm)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='ricochetC1Txt' path="ricochetC1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="boundA1Txt" class="col-xs-12 col-sm-2 control-label no-padding-right">
																		  分闸弹跳A1(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='boundA1Txt' path="boundA1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="boundB1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  B1(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='boundB1Txt' path="boundB1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
																		<label for="boundC1Txt" class="col-xs-12 col-sm-1 control-label no-padding-right">
																		  C1(ms)</label>
	
																		<div class="col-xs-10 col-sm-2">
																			
																				<springform:input type="text"  id='boundC1Txt' path="boundC1"  placeholder="BLANKFORREADY"  class="form-control "  />
																			</span>
																		</div>
												</div>
												
												
												<%-- <div class='input-group' style='margin:8px'>
																		<label for="switchonImageTxt" class="input-group-text ems-input-label">
																		  合闸图形</label>
	
																		
																			
																				<springform:input type="text"  id='switchonImageTxt' path="switchonImage"  placeholder="合闸图形"  class="form-control "  />
																			</span>
																		</div>
																		
																			
																		</div>
												</div> --%>
												<%-- <div class='input-group' style='margin:8px'>
																		<label for="switchoffImageTxt" class="input-group-text ems-input-label">
																		  分闸图形</label>
	
																		
																			
																				<springform:input type="text"  id='switchoffImageTxt' path="switchoffImage"  placeholder="分闸图形"  class="form-control "  />
																			</span>
																		</div>
																		
																			
																		</div>
												</div> --%>
												<%-- <div class='input-group' style='margin:8px'>
																		<label for="combindFormatTxt" class="input-group-text ems-input-label">
																		  合格式</label>
	
																		
																			
																				<springform:input type="text"  id='combindFormatTxt' path="combindFormat"  placeholder="合格式"  class="form-control "  />
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="divideFormatTxt" class="input-group-text ems-input-label">
																		  分格式</label>
	
																		
																			
																				<springform:input type="text"  id='divideFormatTxt' path="divideFormat"  placeholder="分格式"  class="form-control "  />
																			</span>
																		</div>
																		
																			
																		</div>
												</div> --%>
									        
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
						
<script type="text/javascript">
function showNotify(){
	 Message.showSuccessInfo("保存成功",1000);
}

</script>						
<script type='text/javascript'>
jQuery(function($){
         $( "#saveBtn" ).on('click', function(e){

                    var  formdata = new FormData();
                   
					formdata.append('id',$('#idTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('startTime',$('#startTimeTxt').val()+" "+$("#starttimeHhMmTxt").val()+":00");
					formdata.append('endTime',$('#endtimeTxt').val()+" "+$("#endtimeHhMmTxt").val()+":00");
					formdata.append('result',$('#resultTxt').val());
					
					formdata.append('breakerTypeCode',$('#breakerTypeCodeTxt').val());
					formdata.append('operatorName',$('#operatorNameTxt').val());
					formdata.append('numVacuumroomA',$('#numVacuumroomATxt').val());
					formdata.append('numVacuumroomB',$('#numVacuumroomBTxt').val());
					formdata.append('numVacuumroomC',$('#numVacuumroomCTxt').val());
					formdata.append('actionCurrent',$('#actionCurrentTxt').val());
					formdata.append('actionTimeA',$('#actionTimeATxt').val());
					formdata.append('actionTimeB',$('#actionTimeBTxt').val());
					formdata.append('actionTimeC',$('#actionTimeCTxt').val());
					formdata.append('speedA',$('#speedATxt').val());
					formdata.append('speedB',$('#speedBTxt').val());
					formdata.append('speedC',$('#speedCTxt').val());
					formdata.append('distanceA',$('#distanceATxt').val());
					formdata.append('distanceB',$('#distanceBTxt').val());
					formdata.append('distanceC',$('#distanceCTxt').val());
					formdata.append('superDistanceA',$('#superDistanceATxt').val());
					formdata.append('superDistanceB',$('#superDistanceBTxt').val());
					formdata.append('superDistanceC',$('#superDistanceCTxt').val());
					formdata.append('clearanceA',$('#clearanceATxt').val());
					formdata.append('clearanceB',$('#clearanceBTxt').val());
					formdata.append('clearanceC',$('#clearanceCTxt').val());
					formdata.append('overshootA',$('#overshootATxt').val());
					formdata.append('overshootB',$('#overshootBTxt').val());
					formdata.append('overshootC',$('#overshootCTxt').val());
					formdata.append('ricochetA',$('#ricochetATxt').val());
					formdata.append('ricochetB',$('#ricochetBTxt').val());
					formdata.append('ricochetC',$('#ricochetCTxt').val());
					formdata.append('boundA',$('#boundATxt').val());
					formdata.append('boundB',$('#boundBTxt').val());
					formdata.append('boundC',$('#boundCTxt').val());
					formdata.append('correspondingPeriod',$('#correspondingPeriodTxt').val());
					formdata.append('actionCurrent1',$('#actionCurrent1Txt').val());
					formdata.append('actionTimeA1',$('#actionTimeA1Txt').val());
					formdata.append('actionTimeB1',$('#actionTimeB1Txt').val());
					formdata.append('actionTimeC1',$('#actionTimeC1Txt').val());
					formdata.append('speedA1',$('#speedA1Txt').val());
					formdata.append('speedB1',$('#speedB1Txt').val());
					formdata.append('speedC1',$('#speedC1Txt').val());
					formdata.append('distanceA1',$('#distanceA1Txt').val());
					formdata.append('distanceB1',$('#distanceB1Txt').val());
					formdata.append('distanceC1',$('#distanceC1Txt').val());
					formdata.append('superDistanceA1',$('#superDistanceA1Txt').val());
					formdata.append('superDistanceB1',$('#superDistanceB1Txt').val());
					formdata.append('superDistanceC1',$('#superDistanceC1Txt').val());
					formdata.append('clearanceA1',$('#clearanceA1Txt').val());
					formdata.append('clearanceB1',$('#clearanceB1Txt').val());
					formdata.append('clearanceC1',$('#clearanceC1Txt').val());
					formdata.append('overshootA1',$('#overshootA1Txt').val());
					formdata.append('overshootB1',$('#overshootB1Txt').val());
					formdata.append('overshootC1',$('#overshootC1Txt').val());
					formdata.append('ricochetA1',$('#ricochetA1Txt').val());
					formdata.append('ricochetB1',$('#ricochetB1Txt').val());
					formdata.append('ricochetC1',$('#ricochetC1Txt').val());
					formdata.append('boundA1',$('#boundA1Txt').val());
					formdata.append('boundB1',$('#boundB1Txt').val());
					formdata.append('boundC1',$('#boundC1Txt').val());
					formdata.append('correspondingPeriod1',$('#correspondingPeriod1Txt').val());
					/* formdata.append('switchonImage',$('#switchonImageTxt').val());
					formdata.append('switchoffImage',$('#switchoffImageTxt').val()); */
					/* formdata.append('combindFormat',$('#combindFormatTxt').val());
					formdata.append('divideFormat',$('#divideFormatTxt').val()); */
					formdata.append('workstationCode',$('#workstationcodeTxt').val());
                   
					 if($('#startTimeTxt').val()==''||$("#starttimeHhMmTxt").val()==''){
	                    	Message.showWarning("开始时间不为空!");
							return;
	                    }
	                 if($('#endtimeTxt').val()==''||$("#endtimeHhMmTxt").val()==''){
	                    	Message.showWarning("结束时间不为空!");
							return;
	                    }
	                 
					 var starttime=new Date($('#startTimeTxt').val()+" "+$("#starttimeHhMmTxt").val()+":00");
					 var endtime=new Date($('#endtimeTxt').val()+" "+$("#endtimeHhMmTxt").val()+":00");
						
					 if(starttime>=endtime){
							Message.showWarning("结束时间一定要晚于开始时间!");
							return;
						}

                    var actionUrl= "<%=request.getContextPath()%>/qc/ajaxSaveBreakerCharactersTestDetail.ef";
                        jQuery.ajax( {  
						type:"POST",
				        url : actionUrl,  
				        data : formdata , /*formdata,*/  
				        user : "json",  
				        cache : false,  
				        processData : false,
				        contentType : false,  
				        error : function() {  				              
				            Message.showWarning("操作不成功！");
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
				        		showNotify();
				        		//$('#messageDiv').html('保存成功');
				        	   edit_breakerCharactersTest_dialog.dialog("close");
				             }  
				        	
				        }  
				    });   
          });//end click
});//end ready

</script>	
<script type="text/javascript">
jQuery(function($){
	$("#codeTxt").change(function(){
	   
	
	  var  formdata = new FormData();
	  formdata.append('serialCode',$("#codeTxt").val());
	 var actionUrl= "<%=request.getContextPath()%>/product/getProductPlanDetailOutput.ef";
     jQuery.ajax( {  
		 type:"POST",
	     url : actionUrl,  
	     data:formdata, 
	     user : "json",  
	     cache : false,  
	     processData : false,
	     contentType : false,  
	     error : function() {  				              
	            Message.showWarning("操作不成功！");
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
	     		//Message.showWarning(data.nameCn);
	     		$("#breakerTypeCodeTxt").val(data.retObject.breakerCode);
	     		$("#nameCnTxt").val(data.retObject.nameCn);
	     		
	     		 $('#messageDiv').html("");
	          }  
	     	
	     }  
	   }); 
	});
});

</script>						
<script type="text/javascript">
var startTime=  "${breakerCharactersTest.startTime}";
var starttimeHhMm="";
if(startTime.length>1){
	starttimeHhMm= startTime.substr(10,6);
}
jQuery(function($){	
	    startDate= startTime.substr(0,10);
	    startDate = startDate.replace(/-/g,"/");
		$("#startTimeTxt").val(startDate);
		starttimeHhMmTxt= startTime.substr(10,6);
		$("#starttimeHhMmTxt").val(starttimeHhMmTxt);
	
});

var endtime=  "${breakerCharactersTest.endTime}";
var endtimeHhMm="";
if(endtime.length>1){
	endtimeHhMm= endtime.substr(10,6);
}
jQuery(function($){	
	endDate= endtime.substr(0,10);
	endDate = endDate.replace(/-/g,"/");
	$("#endtimeTxt").val(endDate);
	endtimeHhMmTxt= endtime.substr(10,6);
	$("#endtimeHhMmTxt").val(endtimeHhMmTxt);
		
});



/***hh:mm(08:09) 取得小时***/
function getHourFromHHMM(hm){
	//hm= actualStartHhMm;
	if(hm.length>5){
	  hh= hm.substr(0,3);
	  return Number(hh);
	}else{
		return (new Date()).getHours();
	}
	
}
/***hh:mm(09:09) 取得分钟***/
function getMinuteFromHhMm(hm){
	//hm= actualStartHhMm;
	if(hm.length>5){
	  mm= hm.substr(4,2);
	  return Number(mm);
	}else{
		return (new Date()).getMinutes();
	}
	
	
}



    $('.form_datetime').datetimepicker({
        language:  'zh-CN',
        weekStart: 1,
        todayBtn:  1,
		autoclose: 1,
		todayHighlight: 1,
		startView: 2,
		forceParse: 0,
        showMeridian: 1,
        todayHighlight:true
    });
	$('.form_date').datetimepicker({
        language:  'zh-CN',
        weekStart: 0,
        todayBtn:  1,
		autoclose: 1,
		todayHighlight: 1,
		startView: 2,
		minView: 2,
		forceParse: 0
    });
	$('.form_time').datetimepicker({
        language:  'zh-CN',
        weekStart: 1,
        todayBtn:  0,
		autoclose: 1,
		todayHighlight: 1,
		startView: 1,
		minuteStep:5,
		minView: 0,
		maxView: 1,
		forceParse: 0
    });
	
	
	 $("#starttimeHhMmTxt").timepicki(
			 {
			 			initHour:getHourFromHHMM(starttimeHhMm),
			 			initMinute:getMinuteFromHhMm(starttimeHhMm)
			 }); 
			  
	 $("#endtimeHhMmTxt").timepicki(
			 {
			 		 	initHour:getHourFromHHMM(endtimeHhMm),
			 		 	initMinute:getMinuteFromHhMm(endtimeHhMm)
			 }); 	
	
	 
</script>
