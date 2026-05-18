<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<div class="col-sm-12">
										<div class="widget-box">
											<div class="widget-header widget-header-flat widget-header-small">
												<h5>
													<i class="icon-signal"></i>
													  精益生产指标
												</h5>

												<div class="widget-toolbar no-border">
													<button class="btn btn-minier btn-primary dropdown-toggle" data-toggle="dropdown">
														今天
														<i class="icon-angle-down icon-on-right bigger-110"></i>
													</button>

													<ul class="dropdown-menu pull-right dropdown-125 dropdown-lighter dropdown-caret">
													   <li class="active">
															<a href="#" class="blue">
																<i class="icon-caret-right bigger-110">&nbsp;</i>
																今天
															</a>
														</li>
														<li>
															<a href="#">
																<i class="icon-caret-right bigger-110 invisible">&nbsp;</i>
																昨天
															</a>
														</li> 
														<li>
															<a href="#" >
																<i class="icon-caret-right bigger-110 invisible">&nbsp;</i>
																这周
															</a>
														</li>
														

														<li>
															<a href="#">
																<i class="icon-caret-right bigger-110 invisible">&nbsp;</i>
																上周
															</a>
														</li>

														<li>
															<a href="#">
																<i class="icon-caret-right bigger-110 invisible">&nbsp;</i>
																这个月
															</a>
														</li>

														<li>
															<a href="#">
																<i class="icon-caret-right bigger-110 invisible">&nbsp;</i>
																上个月
															</a>
														</li>
													</ul>
												</div>
											</div>

											<div class="widget-body">
												<div class="widget-main">													
													<div id='productStatDiv' class='row'>
													    <div  id='p1div'  class="col-sm-2 ">
													        <div class='row focusProductNum  '>
													            <div class="easy-pie-chart percentage" data-percent="75" data-size="46" data-color='#00ff00'>
													                    <span class="percent">75</span>%
												                 </div>
                                                             </div>
													        <div class='row focusProductCaption'>BTS：达成率</div>
													    </div>
													    <div id='p2div' class="col-sm-2">
													         <div class='row focusProductNum'>
													            <div class="easy-pie-chart percentage" data-percent="85" data-size="46" data-color='#00ff00'>
													                    <span class="percent">85</span>%
												                 </div>
                                                             </div>
													        <div class='row focusProductCaption'>FTT：一次达成率</div>
													    </div> 
													    <div id='p3div' class="col-sm-2 ">
													        <div class='row focusProductNum'>
													            <div class="easy-pie-chart percentage" data-percent="3" data-size="46" data-color='#ff0000'>
													                    <span class="percent warning">3</span>%
												                 </div>
                                                              </div>
													        <div class='row focusProductCaption'>返修率</div>
													    </div> 
													    <div id='p4div' class="col-sm-2">
													        <div class='row focusProductNum'>
													           <div class="easy-pie-chart percentage" data-percent="1.1" data-size="46" data-color='#00ff00'>
													                    <span class="percent ">1.1</span>%
												                 </div>
													        </div>
													        <div class='row focusProductCaption'>废品率</div>
													    </div> 
													    
													    <div id='p5div' class="col-sm-2">
													        <div class='row focusProductNum'>
													          <div class="easy-pie-chart percentage" data-percent="96" data-size="46" data-color='#00ff00'>
													                    <span class="percent">96</span>%
												                 </div>
												              </div>
													        <div class='row focusProductCaption'>OEE：稼动率</div>
													    </div> 
													    <div id='p5div' class="col-sm-2">
													        <div class='row focusProductNum'>
													         <div class="easy-pie-chart percentage" data-percent="96" data-size="46" data-color='#00ff00'>
													                    <span class="percent">2.1</span>h
												                 </div></div>
													        <div class='row focusProductCaption'>MFD：设备流转周期 </div>
													    </div>
													</div>

												 

													<!-- 
													<div class="hr hr8 hr-double"></div> 
													<div class="row">
													  <div class="col-sm-2">
															<span class="grey">
																<span class="glyphicon glyphicon-earphone"></span>
																&nbsp; 
															</span>
															<h4 class="bigger pull-right"></h4>
														</div>

														<div class="col-sm-2">
															<span class="grey">
																
																&nbsp; 
															</span>
															<h4 class="bigger pull-right"></h4>
														</div>

														<div class="col-sm-2">
															<span class="grey">
																
																&nbsp;
															</span>
															<h4 class="bigger pull-right"></h4>
														</div>
														<div class="col-sm-2">
															<span class="grey">
																
																&nbsp;
															</span>
															<h4 class="bigger pull-right"></h4>
														</div>
														<div class="col-sm-2">
															<span class="grey">
																
																&nbsp;
															</span>
															<h4 class="bigger pull-right"></h4>
														</div>
														<div class="col-sm-2">
															<span class="grey">
																
																&nbsp;
															</span>
															<h4 class="bigger pull-right"></h4>
														</div>
													</div> -->
												</div><!-- /widget-main -->
											</div><!-- /widget-body -->
										</div><!-- /widget-box -->
									</div><!-- /span -->