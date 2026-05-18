<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="springform" uri="http://www.springframework.org/tags/form" %>

     <div id="signup-box" class="signup-box widget-box no-border">
									<div class="widget-body">
										<div class="widget-main">																					
											
											<springform:form   method="post"  modelAttribute="route" class="form-horizontal" role="form">
											
											<springform:input type="hidden" id='idTxt'  path="id" class="form-control"  />
											<springform:input type="hidden" id='versionTxt'  path="version" class="form-control"  />
											
											
											
											
												<div class='input-group' style='margin:8px'>
																		<label for="nameCnTxt" class="input-group-text ems-input-label">
																		  中文名（路线别名)</label>
	
																		
																			
																				<springform:input type="text"  id='nameCnTxt' path="nameCn"  placeholder="中文名（路线别名)"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="nameEnTxt" class="input-group-text ems-input-label">
																		  英文名</label>
	
																		
																			
																				<springform:input type="text"  id='nameEnTxt' path="nameEn"  placeholder="英文名"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="codeTxt" class="input-group-text ems-input-label">
																		  编码</label>
	
																		
																			
																				<springform:input type="text"  id='codeTxt' path="code"  placeholder="编码"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="routeNumTxt" class="input-group-text ems-input-label">
																		  PLC路线编号</label>
	
																		
																			
																				<springform:input type="text"  id='routeNumTxt' path="routeNum"    class="form-control "  />
																				<i class="icon-retweet"></i>
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="isActiveTxt" class="input-group-text ems-input-label">
																		  是否启用该线路</label>
	
																		
																			
																				<springform:input type="text"  id='isActiveTxt' path="isActive"  placeholder="是否启用该线路"  class="form-control "  />
																				<i class="icon-retweet"></i>
																		
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="productlineCodeTxt" class="input-group-text ems-input-label">
																		  生产线编码</label>
	
																		
																			
																				<springform:input type="text"  id='productlineCodeTxt' path="productlineCode"  placeholder="生产线编码"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="factoryCodeTxt" class="input-group-text ems-input-label">
																		  工厂编码</label>
	
																		
																			
																				<springform:input type="text"  id='factoryCodeTxt' path="factoryCode"  placeholder="工厂编码"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip1Txt" class="input-group-text ems-input-label">
																		  机器地址1的站位，是否占用</label>
	
																		
																			
																				<springform:input type="text"  id='wkip1Txt' path="wkip1"  placeholder="机器地址1的站位，是否占用"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip2Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip2Txt' path="wkip2"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip3Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip3Txt' path="wkip3"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip4Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip4Txt' path="wkip4"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip5Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip5Txt' path="wkip5"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip6Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip6Txt' path="wkip6"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip7Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip7Txt' path="wkip7"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip8Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip8Txt' path="wkip8"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip9Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip9Txt' path="wkip9"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip10Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip10Txt' path="wkip10"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip11Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip11Txt' path="wkip11"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip12Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip12Txt' path="wkip12"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip13Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip13Txt' path="wkip13"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip14Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip14Txt' path="wkip14"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip15Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip15Txt' path="wkip15"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip16Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip16Txt' path="wkip16"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip17Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip17Txt' path="wkip17"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip18Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip18Txt' path="wkip18"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip19Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip19Txt' path="wkip19"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip20Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip20Txt' path="wkip20"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip21Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip21Txt' path="wkip21"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip22Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip22Txt' path="wkip22"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip23Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip23Txt' path="wkip23"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip24Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip24Txt' path="wkip24"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip25Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip25Txt' path="wkip25"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip26Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip26Txt' path="wkip26"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip27Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip27Txt' path="wkip27"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip28Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip28Txt' path="wkip28"  placeholder="BLANKFORREADY"  class="form-control "  />
																				]
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip29Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip29Txt' path="wkip29"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip30Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip30Txt' path="wkip30"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip31Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip31Txt' path="wkip31"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip32Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip32Txt' path="wkip32"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip33Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip33Txt' path="wkip33"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip34Txt" class="input-group-text ems-input-label">
																		  wkip_34</label>
	
																		
																			
																				<springform:input type="text"  id='wkip34Txt' path="wkip34"  placeholder="wkip_34"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip35Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip35Txt' path="wkip35"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip36Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip36Txt' path="wkip36"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip37Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip37Txt' path="wkip37"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip38Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip38Txt' path="wkip38"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip39Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip39Txt' path="wkip39"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip40Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip40Txt' path="wkip40"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			</span>
																		</div>
																		
																			
																		</div>
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip41Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip41Txt' path="wkip41"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip42Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip42Txt' path="wkip42"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip43Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip43Txt' path="wkip43"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip44Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip44Txt' path="wkip44"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip45Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip45Txt' path="wkip45"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip46Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip46Txt' path="wkip46"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip47Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip47Txt' path="wkip47"  placeholder="BLANKFORREADY"  class="form-control "  />
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip48Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip48Txt' path="wkip48"  placeholder="BLANKFORREADY"  class="form-control "  />
																				
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip49Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip49Txt' path="wkip49"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			
												</div>
												<div class='input-group' style='margin:8px'>
																		<label for="wkip50Txt" class="input-group-text ems-input-label">
																		  BLANKFORREADY</label>
	
																		
																			
																				<springform:input type="text"  id='wkip50Txt' path="wkip50"  placeholder="BLANKFORREADY"  class="form-control "  />
																				<i class="icon-retweet"></i>
																			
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
					formdata.append('nameCn',$('#nameCnTxt').val());
					formdata.append('nameEn',$('#nameEnTxt').val());
					formdata.append('code',$('#codeTxt').val());
					formdata.append('version',$('#versionTxt').val());
					formdata.append('isActive',$('#isActiveTxt').val());
					formdata.append('productlineCode',$('#productlineCodeTxt').val());
					formdata.append('factoryCode',$('#factoryCodeTxt').val());
					formdata.append('wkip1',$('#wkip1Txt').val());
					formdata.append('wkip2',$('#wkip2Txt').val());
					formdata.append('wkip3',$('#wkip3Txt').val());
					formdata.append('wkip4',$('#wkip4Txt').val());
					formdata.append('wkip5',$('#wkip5Txt').val());
					formdata.append('wkip6',$('#wkip6Txt').val());
					formdata.append('wkip7',$('#wkip7Txt').val());
					formdata.append('wkip8',$('#wkip8Txt').val());
					formdata.append('wkip9',$('#wkip9Txt').val());
					formdata.append('wkip10',$('#wkip10Txt').val());
					formdata.append('wkip11',$('#wkip11Txt').val());
					formdata.append('wkip12',$('#wkip12Txt').val());
					formdata.append('wkip13',$('#wkip13Txt').val());
					formdata.append('wkip14',$('#wkip14Txt').val());
					formdata.append('wkip15',$('#wkip15Txt').val());
					formdata.append('wkip16',$('#wkip16Txt').val());
					formdata.append('wkip17',$('#wkip17Txt').val());
					formdata.append('wkip18',$('#wkip18Txt').val());
					formdata.append('wkip19',$('#wkip19Txt').val());
					formdata.append('wkip20',$('#wkip20Txt').val());
					formdata.append('wkip21',$('#wkip21Txt').val());
					formdata.append('wkip22',$('#wkip22Txt').val());
					formdata.append('wkip23',$('#wkip23Txt').val());
					formdata.append('wkip24',$('#wkip24Txt').val());
					formdata.append('wkip25',$('#wkip25Txt').val());
					formdata.append('wkip26',$('#wkip26Txt').val());
					formdata.append('wkip27',$('#wkip27Txt').val());
					formdata.append('wkip28',$('#wkip28Txt').val());
					formdata.append('wkip29',$('#wkip29Txt').val());
					formdata.append('wkip30',$('#wkip30Txt').val());
					formdata.append('wkip31',$('#wkip31Txt').val());
					formdata.append('wkip32',$('#wkip32Txt').val());
					formdata.append('wkip33',$('#wkip33Txt').val());
					formdata.append('wkip34',$('#wkip34Txt').val());
					formdata.append('wkip35',$('#wkip35Txt').val());
					formdata.append('wkip36',$('#wkip36Txt').val());
					formdata.append('wkip37',$('#wkip37Txt').val());
					formdata.append('wkip38',$('#wkip38Txt').val());
					formdata.append('wkip39',$('#wkip39Txt').val());
					formdata.append('wkip40',$('#wkip40Txt').val());
					formdata.append('wkip41',$('#wkip41Txt').val());
					formdata.append('wkip42',$('#wkip42Txt').val());
					formdata.append('wkip43',$('#wkip43Txt').val());
					formdata.append('wkip44',$('#wkip44Txt').val());
					formdata.append('wkip45',$('#wkip45Txt').val());
					formdata.append('wkip46',$('#wkip46Txt').val());
					formdata.append('wkip47',$('#wkip47Txt').val());
					formdata.append('wkip48',$('#wkip48Txt').val());
					formdata.append('wkip49',$('#wkip49Txt').val());
					formdata.append('wkip50',$('#wkip50Txt').val());
                   

                    var actionUrl= "<%=request.getContextPath()%>/plc/ajaxSaveRouteDetail.ef";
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
				        	   //$('#messageDiv').html('保存成功');
				        	    showNotify();
				        	    edit_route_dialog.dialog("close");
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

</script>				

