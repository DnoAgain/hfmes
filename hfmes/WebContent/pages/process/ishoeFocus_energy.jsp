<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script type="text/javascript">    
	$(function () {
    $('#deviceEnergyDiv').highcharts({
        chart: {
            type: 'pie',
            options3d: {
                enabled: true,
                alpha: 45,
                beta: 0
            }
        },
        exporting:false,
        
        credits:{
            enabled:false 
       },
        title: {
            text: '电力消耗'
        },
        tooltip: {
            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
        },
        plotOptions: {
            pie: {
                allowPointSelect: true,
                cursor: 'pointer',
                depth: 35,
                dataLabels: {
                    enabled: true,
                    format: '{point.name}: {point.y}kwh,<b>{point.percentage:.1f} %</b>',
                }
            }
        },
        series: [{
            type: 'pie',
            name: '电力消耗',
            data: [
                ['照射线烘箱1', 10],
                ['照射线烘箱2', 10],
                {
                    name: '双层烤箱',
                    y: 25,
                    sliced: true,
                    selected: true
                },
                ['智能标记印线机 ', 4.5],
                ['鞋底喷处理剂烘箱', 20],
                ['鞋面喷处理剂烘箱', 23],
                ['其他', 3]
                
            ]
        }]
    });
});
		</script>
<div class="col-sm-6">
										<div class="widget-box">
											<div class="widget-header widget-header-flat widget-header-small">
												<h5>
													<i class="icon-signal"></i>
													  设备电能耗比例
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
													<div id="deviceEnergyDiv" style="min-width: 300px; height: 300px; margin: 0 auto"></div>
												</div><!-- /widget-main -->
											</div><!-- /widget-body -->
										</div><!-- /widget-box -->
									</div><!-- /span -->