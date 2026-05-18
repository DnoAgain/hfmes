<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
	<script type="text/javascript">
$(function () {
    $('#deviceTroubleListDiv').highcharts({
        chart: {
            type: 'column',
            options3d: {
                enabled: false,
                alpha:15,
                beta: 25,
                viewDistance: 25,
                depth: 90
            }
        },
        exporting:false,
        credits:{
            enabled:false 
        },
        title: {
            text: ''
        },
        subtitle: {
            text: ''
        },
        xAxis: {
            type: 'category',
            labels: {
                rotation: -45,
                style: {
                    fontSize: '5px',
                    fontFamily: 'Verdana, sans-serif'
                }
            }
        },
        yAxis: {
            min: 0,
            allowDecimals: false,
            title: {
                text: '故障次数'
            }
        },
        plotOptions: {
            column: {
                stacking: 'normal',
                depth: 60
            }
        },
        legend: {
            enabled: false
        },
        tooltip: {
            pointFormat: '次数: <b>{point.y:.1f} </b>'
        },
        series: [{
            name: 'Population',
            data:[  {name:'鞋底照射工作站1', y:1,color:'#00ff00',yAxis:3},
                    {name:'鞋底照射工作站2', y:2,color:'#00ff00'},
                    {name:'UV照射机', y:2,color:'#00ff00'},
                    {name:'飞织1', y:2,color:'#00ff00'},
                    {name:'飞织2', y:3, color:'#ffff00'},
                    {name:'激光切割机', y:0,color:'#00ff00'},
                    {name:'印线机', y:2,color:'#00ff00'},
                    {name:'鞋面处理剂工作站', y:3, color:'#ffff00'},
                    {name:'鞋面喷胶工作站', y:5,color:'#ff0000'},
                    {name:'鞋底处理剂工作站', y:6,color:'#ff0000'},
                    {name:'鞋底喷胶工作站', y:2,color:'#00ff00'},
                    {name:'机器人压底搬运工作站', y:4, color:'#ffff00'},
                    {name:'机器人脱楦搬运工作站', y:3, color:'#ffff00'}
                  ],
            
            dataLabels: {
                enabled: true,
                rotation:-90,
                color: '#FFFFFF',
                align: 'left',
                verticalAlign:'bottom',
                format: '{point.y}', // one decimal,{point.y:.1f}**/
                y: 10, // 10 pixels down from the top
                style: {
                    fontSize: '8px',
                    fontFamily: 'Verdana, sans-serif'
                }
            }
        }]
    });
});
		</script>   
		
		
		<!-- -
		     data: [
                ['鞋底照射工作站1', 1],
                ['鞋底照射工作站2', 2],
                ['UV照射机', 2],
                ['飞织1', 2],
                ['飞织2', 3],
                ['激光切割机', 0],
                ['印线机', 2],
                ['鞋面处理剂工作站', 3],
                ['鞋面喷胶工作站', 5],
                ['鞋底处理剂工作站', 6],
                ['鞋底喷胶工作站', 2],
                ['机器人压底搬运工作站', 4],
                ['机器人脱楦搬运工作站', 3]
            ],
		 --> 
<div class="col-sm-12">
										<div class="widget-box">
											<div class="widget-header widget-header-flat widget-header-small">
												<h5>
													<i class="icon-signal"></i>
													  关键设备故障数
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
													<div id="deviceTroubleListDiv" style=" height: 500px; margin: 0 auto"></div>
												</div><!-- /widget-main -->
											</div><!-- /widget-body -->
										</div><!-- /widget-box -->
									</div><!-- /span -->