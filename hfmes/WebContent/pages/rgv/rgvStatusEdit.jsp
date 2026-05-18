<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="rgvStatus" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											   <c:forEach var="i" begin="1" end="22">
                                                    <div class='input-group' style='margin:8px'>
																		<label for="dest${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}目标位</label>
	
																		
																			
																				<springform:input type="text"  id='dest${i}Txt' path="dest${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('dest${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												     </div>
												     
												     <div class='input-group' style='margin:8px'>
																		<label for="online${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}在席</label>
	
																		
																			
																				<springform:input type="text"  id='online${i}Txt' path="online${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('online${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												    </div>
												    <div class='input-group' style='margin:8px'>
																		<label for="complete${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}作业完成</label>
	
																		
																			
																				<springform:input type="text"  id='complete${i}Txt' path="complete${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('complete${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												    </div>
												    <div class='input-group' style='margin:8px'>
																		<label for="enterenable${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}允许进</label>
	
																		
																			
																				<springform:input type="text"  id='enterenable${i}Txt' path="enterenable${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('enterenable${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												  </div>
												  <div class='input-group' style='margin:8px'>
																		<label for="exitenable${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}允许出</label>
	
																		
																			
																				<springform:input type="text"  id='exitenable${i}Txt' path="exitenable${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('exitenable${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												 </div>
												 
												 <div class='input-group' style='margin:8px'>
																		<label for="exitongoing${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}出站中</label>
	
																		
																			
																				<springform:input type="text"  id='exitongoing${i}Txt' path="exitongoing${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('exitongoing${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												 </div>
												 <div class='input-group' style='margin:8px'>
																		<label for="entering${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}进站中</label>
	
																		
																			
																				<springform:input type="text"  id='entering${i}Txt' path="entering${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('entering${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												 </div>
												 
												 <div class='input-group' style='margin:8px'>
																		<label for="workstationoverload${i}Txt" class="input-group-text ems-input-label">
																		  ST${i }过载</label>
	
																		
																			
																				<springform:input type="text"  id='workstationoverload${i}Txt' path="workstationoverload${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('workstationoverload${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												 <div class='input-group' style='margin:8px'>
																		<label for="railwarning${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}护栏报警</label>
	
																		
																			
																				<springform:input type="text"  id='railwarning${i}Txt' path="railwarning${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('railwarning${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
									              </div>
									              <div class='input-group' style='margin:8px'>
																		<label for="urgentstop${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}急停</label>
	
																		
																			
																				<springform:input type="text"  id='urgentstop${i}Txt' path="urgentstop${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('urgentstop${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="menter${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}手工进件</label>
	
																		
																			
																				<springform:input type="text"  id='menter${i}Txt' path="menter${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('menter${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="mexit${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}手工出件</label>
	
																		
																			
																				<springform:input type="text"  id='mexit${i}Txt' path="mexit${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('mexit${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="mexit${i}Txt" class="input-group-text ems-input-label">
																		  ST${i}手工复位</label>
	
																		
																			
																				<springform:input type="text"  id='mexit${i}Txt' path="mexit${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('mexit${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
                                                </c:forEach>
											
											  <c:forEach var="i" begin="1" end="14">
											     <div class='input-group' style='margin:8px'>
																		<label for="iostatus${i}Txt" class="input-group-text ems-input-label">
																		  IO${i}诊断</label>
	
																		
																			
																				<springform:input type="text"  id='iostatus${i}Txt' path="iostatus${i}"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('iostatus${i}Txt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
											  </c:forEach>
												
												
												<div class='input-group' style='margin:8px'>
																		<label for="rgventerexitoverloadTxt" class="input-group-text ems-input-label">
																		  RGV进出过载</label>
	
																		
																			
																				<springform:input type="text"  id='rgventerexitoverloadTxt' path="rgventerexitoverload"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgventerexitoverloadTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rgvmoveoverloadTxt" class="input-group-text ems-input-label">
																		  RGV移动过载</label>
	
																		
																			
																				<springform:input type="text"  id='rgvmoveoverloadTxt' path="rgvmoveoverload"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgvmoveoverloadTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rgvrailwarnTxt" class="input-group-text ems-input-label">
																		  RGV护栏报警</label>
	
																		
																			
																				<springform:input type="text"  id='rgvrailwarnTxt' path="rgvrailwarn"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgvrailwarnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rgvservomoterwarnTxt" class="input-group-text ems-input-label">
																		  RGV伺服电机报警</label>
	
																		
																			
																				<springform:input type="text"  id='rgvservomoterwarnTxt' path="rgvservomoterwarn"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgvservomoterwarnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rgvprezonewarnTxt" class="input-group-text ems-input-label">
																		  RGV前区域报警</label>
	
																		
																			
																				<springform:input type="text"  id='rgvprezonewarnTxt' path="rgvprezonewarn"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgvprezonewarnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rgvbackzonewarnTxt" class="input-group-text ems-input-label">
																		  RGV后区域报警</label>
	
																		
																			
																				<springform:input type="text"  id='rgvbackzonewarnTxt' path="rgvbackzonewarn"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgvbackzonewarnTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rgvlightcoveredTxt" class="input-group-text ems-input-label">
																		  RGV光电遮挡</label>
	
																		
																			
																				<springform:input type="text"  id='rgvlightcoveredTxt' path="rgvlightcovered"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgvlightcoveredTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rgvfullTxt" class="input-group-text ems-input-label">
																		  RGV满</label>
	
																		
																			
																				<springform:input type="text"  id='rgvfullTxt' path="rgvfull"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgvfullTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rgvruningTxt" class="input-group-text ems-input-label">
																		  RGV运行</label>
	
																		
																			
																				<springform:input type="text"  id='rgvruningTxt' path="rgvruning"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgvruningTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rgvcurrentposTxt" class="input-group-text ems-input-label">
																		  RGV当前位</label>
	
																		
																			
																				<springform:input type="text"  id='rgvcurrentposTxt' path="rgvcurrentpos"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgvcurrentposTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="rgvdestposTxt" class="input-group-text ems-input-label">
																		  RGV目标位</label>
	
																		
																			
																				<springform:input type="text"  id='rgvdestposTxt' path="rgvdestpos"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('rgvdestposTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="plcsystemrunningTxt" class="input-group-text ems-input-label">
																		  系统运行</label>
	
																		
																			
																				<springform:input type="text"  id='plcsystemrunningTxt' path="plcsystemrunning"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('plcsystemrunningTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="plcbysoftwareTxt" class="input-group-text ems-input-label">
																		  系统由PCS控制</label>
	
																		
																			
																				<springform:input type="text"  id='plcbysoftwareTxt' path="plcbysoftware"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('plcbysoftwareTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="plconautocontrollTxt" class="input-group-text ems-input-label">
																		  系统自动运行</label>
	
																		
																			
																				<springform:input type="text"  id='plconautocontrollTxt' path="plconautocontroll"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('plconautocontrollTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="combinateurgentTxt" class="input-group-text ems-input-label">
																		  拼柜报警</label>
	
																		
																			
																				<springform:input type="text"  id='combinateurgentTxt' path="combinateurgent"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('combinateurgentTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="oilpumpoverloadTxt" class="input-group-text ems-input-label">
																		  翻转台油泵报警</label>
	
																		
																			
																				<springform:input type="text"  id='oilpumpoverloadTxt' path="oilpumpoverload"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('oilpumpoverloadTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="connectpoweroverloadTxt" class="input-group-text ems-input-label">
																		  过渡段负荷过载</label>
	
																		
																			
																				<springform:input type="text"  id='connectpoweroverloadTxt' path="connectpoweroverload"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('connectpoweroverloadTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="liftpoweroverloadTxt" class="input-group-text ems-input-label">
																		  举升过载</label>
	
																		
																			
																				<springform:input type="text"  id='liftpoweroverloadTxt' path="liftpoweroverload"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('liftpoweroverloadTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="phrasefailedTxt" class="input-group-text ems-input-label">
																		  RGV伺服电机相序检测异常</label>
	
																		
																			
																				<springform:input type="text"  id='phrasefailedTxt' path="phrasefailed"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('phrasefailedTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="maintaindooropenTxt" class="input-group-text ems-input-label">
																		  RGV维护门打开</label>
	
																		
																			
																				<springform:input type="text"  id='maintaindooropenTxt' path="maintaindooropen"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('maintaindooropenTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="st0OutingTxt" class="input-group-text ems-input-label">
																		  拼柜送出</label>
	
																		
																			
																				<springform:input type="text"  id='st0OutingTxt' path="st0Outing"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st0OutingTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="st1LiftTxt" class="input-group-text ems-input-label">
																		  ST1阻挡升起</label>
	
																		
																			
																				<springform:input type="text"  id='st1LiftTxt' path="st1Lift"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st1LiftTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="st1DownTxt" class="input-group-text ems-input-label">
																		  ST1阻挡落下</label>
	
																		
																			
																				<springform:input type="text"  id='st1DownTxt' path="st1Down"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st1LiftTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="st1LoadTxt" class="input-group-text ems-input-label">
																		  ST1上柜(旁边)</label>
	
																		
																			
																				<springform:input type="text"  id='st1LoadTxt' path="st1Load"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st1LoadTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="st1UnloadTxt" class="input-group-text ems-input-label">
																		  ST1下柜(旁边)</label>
	
																		
																			
																				<springform:input type="text"  id='st1UnloadTxt' path="st1Unload"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st1UnloadTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="st14LiftTxt" class="input-group-text ems-input-label">
																		  ST14阻挡升起</label>
	
																		
																			
																				<springform:input type="text"  id='st14LiftTxt' path="st14Lift"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st14LiftTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="st14DownTxt" class="input-group-text ems-input-label">
																		  ST1阻挡落下</label>
	
																		
																			
																				<springform:input type="text"  id='st14DownTxt' path="st14Down"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st14DownTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="st14LoadTxt" class="input-group-text ems-input-label">
																		  ST14上柜(旁边)</label>
	
																		
																			
																				<springform:input type="text"  id='st14LoadTxt' path="st14Load"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st14LoadTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="st14UnloadTxt" class="input-group-text ems-input-label">
																		  ST14下柜(旁边)</label>
	
																		
																			
																				<springform:input type="text"  id='st14UnloadTxt' path="st14Unload"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st14UnloadTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="st22MoveoutTxt" class="input-group-text ems-input-label">
																		  ST22脱开柜体</label>
	
																		
																			
																				<springform:input type="text"  id='st22MoveoutTxt' path="st22Moveout"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st22MoveoutTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="st22MoveinTxt" class="input-group-text ems-input-label">
																		  ST22柜体缩回</label>
	
																		
																			
																				<springform:input type="text"  id='st22MoveinTxt' path="st22Movein"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st22MoveinTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												
												<div class='input-group' style='margin:8px'>
																		<label for="st22DooropenTxt" class="input-group-text ems-input-label">
																		  ST22耐压门开</label>
	
																		
																			
																				<springform:input type="text"  id='st22DooropenTxt' path="st22Dooropen"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st22DooropenTxt')"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="st22DoorcloseTxt" class="input-group-text ems-input-label">
																		  ST22耐压门关</label>
	
																		
																			
																				<springform:input type="text"  id='st22DoorcloseTxt' path="st22Doorclose"    class="form-control "  />
																				<i class="icon-retweet" onclick="clearText('st22DoorcloseTxt')"></i>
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
                     for(var i=1;i<22;i++){
                    	   formdata.append('dest'+i,$('#dest'+i+'Txt').val());
                    	   formdata.append('online'+i,$('#online'+i+'Txt').val());
                    	   formdata.append('complete'+i,$('#complete'+i+'Txt').val());
                    	   formdata.append('enterenable'+i,$('#enterenable'+i+'Txt').val());
                    	   formdata.append('exitenable'+i,$('#exitenable'+i+'Txt').val());
                    	   formdata.append('exitongoing'+i,$('#exitongoing'+i+'Txt').val());
                    	   formdata.append('workstationoverload'+i,$('#workstationoverload'+i+'Txt').val());
                    	   formdata.append('railwarning'+i,$('#railwarning'+i+'Txt').val());
                    	   formdata.append('urgentstop'+i,$('#urgentstop'+i+'Txt').val());
                     }
					 for(var i=1;i<=14;i++){
						 formdata.append('iostatus'+i,$('#iostatus'+i+'Txt').val()); 
					 }
					
					formdata.append('rgventerexitoverload',$('#rgventerexitoverloadTxt').val());
					formdata.append('rgvmoveoverload',$('#rgvmoveoverloadTxt').val());
					formdata.append('rgvrailwarn',$('#rgvrailwarnTxt').val());
					formdata.append('rgvservomoterwarn',$('#rgvservomoterwarnTxt').val());
					formdata.append('rgvprezonewarn',$('#rgvprezonewarnTxt').val());
					formdata.append('rgvbackzonewarn',$('#rgvbackzonewarnTxt').val());
					formdata.append('rgvlightcovered',$('#rgvlightcoveredTxt').val());
					formdata.append('rgvfull',$('#rgvfullTxt').val());
					formdata.append('rgvruning',$('#rgvruningTxt').val());
					formdata.append('rgvcurrentpos',$('#rgvcurrentposTxt').val());
					formdata.append('rgvdestpos',$('#rgvdestposTxt').val());
					formdata.append('plcsystemrunning',$('#plcsystemrunningTxt').val());
					formdata.append('plcbysoftware',$('#plcbysoftwareTxt').val());
					formdata.append('plconautocontroll',$('#plconautocontrollTxt').val());
					formdata.append('combinateurgent',$('#combinateurgentTxt').val());
					formdata.append('oilpumpoverload',$('#oilpumpoverloadTxt').val());
					formdata.append('connectpoweroverload',$('#connectpoweroverloadTxt').val());
					formdata.append('liftpoweroverload',$('#liftpoweroverloadTxt').val());
					formdata.append('phrasefailed',$('#phrasefailedTxt').val());
					formdata.append('maintaindooropen',$('#maintaindooropenTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('code','rgv01');
					formdata.append('id',$('#idTxt').val());
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/rgv/ajaxSaveRgvStatusDetail.ef";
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
				        	    edit_rgvStatus_dialog.dialog("close");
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

