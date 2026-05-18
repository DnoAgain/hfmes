<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

 <script src="<%=request.getContextPath()%>/plugins/Highcharts-4.2.4/js/highcharts.js"></script>    
 <script src="<%=request.getContextPath()%>/plugins/Highcharts-4.2.4/js/highcharts-more.js"></script>
 <script src="<%=request.getContextPath()%>/plugins/Highcharts-4.2.4/js/highcharts-3d.js"></script>
 <script src="<%=request.getContextPath()%>/plugins/Highcharts-4.2.4/js/modules/exporting.js"></script>
<style>
 .leftBoard  {
  border-style:solid;
  #border-left:thin  #eeeee;
  border-left-width:1px;
  border-top:none;
  margin-left:-10px;
  border-bottom:none;
  border-left:none;
  border-right:none;
  }
  .rightBoard  {
  border-style:solid;
  #border-left:thin  #eeeee;
  border-left-width:1px;
  border-top:none;
  margin-right:3px;
   margin-left:-20px;
  border-bottom:none;
  border-right:1px;
  border-left:none;
  }

</style>
 <%-- 
 
<script src="<%=request.getContextPath()%>/plugins/Highcharts-4.2.4/js/highcharts-more.js"></script>
 <script src="<%=request.getContextPath()%>/plugins/Highcharts-4.2.4/js/modules/funnel.js"></script>
<script src="<%=request.getContextPath()%>/plugins/Highcharts-4.2.4/js/highcharts-3d.js"></script> 
<script src="<%=request.getContextPath()%>/plugins/Highcharts-4.2.4/js/modules/exporting.js"></script>
<script src="<%=request.getContextPath()%>/plugins/Highcharts-4.2.4/js/modules/solid-gauge.js"></script> --%>
<script type="text/javascript">
$(function () {

	    $('#BTSBoard').highcharts({

	        chart: {
	            type: 'gauge',
	            plotBackgroundColor: null,
	            plotBackgroundImage: null,
	            plotBorderWidth: 0,
	            plotShadow: false
	        },

	        title: {
	        	text:''
	        },
	        exporting:false,
	        
	        credits:{
	            enabled:false 
	       },

	        pane: {
	            startAngle: -90,
	            endAngle: 90,
	            center: ['50%', '50%'],
	            background: [{
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#FFF'],
	                        [1, '#333']
	                    ]
	                },
	                borderWidth: 0,
	                outerRadius: '109%'
	            }, {
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#333'],
	                        [1, '#FFF']
	                    ]
	                },
	                borderWidth: 1,
	                outerRadius: '107%'
	            }, {
	                // default background
	            }, {
	                backgroundColor: '#DDD',
	                borderWidth: 0,
	                outerRadius: '105%'
	            }]
	        },

	        // the value axis
	        yAxis: {
	            min: 0,
	            max: 110,

	            minorTickInterval: 'auto',
	            minorTickWidth: 1,
	            minorTickLength: 10,
	            minorTickPosition: 'inside',
	            minorTickColor: '#666',

	            tickPixelInterval: 30,
	            tickWidth: 2,
	            tickPosition: 'inside',
	            tickLength: 10,
	            tickColor: '#666',
	            labels: {
	                step: 2,
	                rotation: 'auto'
	            },
	            title: {
	                text: '%'
	            },
	            plotBands: [{
	                from: 0,
	                to: 40,
	                color: '#ff0000' // red
	            }, {
	                from: 40,
	                to: 70,
	                color: '#ffff00' // yellow
	            }, {
	                from: 70,
	                to: 85,
	                color: '#0000ff' // blue
	            },   {
	                from: 85,
	                to: 110,
	                color: '#00ff00' // green
	            }]
	        },

	        series: [{
	            name: '达成率',
	            data: [75],
	            tooltip: {
	                valueSuffix: '%'
	            }
	        }],
	        plotOptions:{
	        	gauge:{
	        		pivot: { /***中心***/
	                    radius: 5,
	                    borderWidth: 1,
	                    borderColor: 'gray',
	                    backgroundColor: {
	                        linearGradient: { x1: 0, y1: 0, x2: 1, y2: 1 },
	                        stops: [
	                            [0, 'white'],
	                            [1, 'gray']
	                        ]
	                    }
	                },
	                dial: { /***指针***/
	                    radius: '100%',
	                    backgroundColor: 'blue'
	                }
	                
	        	}
	        }

	    },
	    /***定时器***/
	    function (chart) {
	        if (!chart.renderer.forExport) {
	            setInterval(function () {
	            	/*****关闭定时器**/
	               /*  var point = chart.series[0].points[0],
	                    newVal,
	                    inc = Math.round((Math.random() - 0.5) * 20);

	                newVal = point.y + inc;
	                if (newVal < 0 || newVal > 200) {s
	                    newVal = point.y - inc;
	                }

	                point.update(newVal); */

	            }, 3000);
	        }
	    });
	});
</script>	



<script type="text/javascript">
$(function () {

	    $('#FirstPassBoard').highcharts({

	        chart: {
	            type: 'gauge',
	            plotBackgroundColor: null,
	            plotBackgroundImage: null,
	            plotBorderWidth: 0,
	            plotShadow: false
	        },

	        title: {
	            text: ''
	        },
	        exporting:false,
	        
	        credits:{
	            enabled:false 
	       },

	        pane: {
	            startAngle: -90,
	            endAngle: 90,
	            background: [{
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#FFF'],
	                        [1, '#333']
	                    ]
	                },
	                borderWidth: 0,
	                outerRadius: '109%'
	            }, {
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#333'],
	                        [1, '#FFF']
	                    ]
	                },
	                borderWidth: 1,
	                outerRadius: '107%'
	            }, {
	                // default background
	            }, {
	                backgroundColor: '#DDD',
	                borderWidth: 0,
	                outerRadius: '105%',
	                innerRadius: '103%'
	            }]
	        },

	        // the value axis
	        yAxis: {
	            min: 0,
	            max: 110,

	            minorTickInterval: 'auto',
	            minorTickWidth: 1,
	            minorTickLength: 10,
	            minorTickPosition: 'inside',
	            minorTickColor: '#666',

	            tickPixelInterval: 30,
	            tickWidth: 2,
	            tickPosition: 'inside',
	            tickLength: 10,
	            tickColor: '#666',
	            labels: {
	                step: 2,
	                rotation: 'auto'
	            },
	            title: {
	                text: '%'
	            },
	            plotBands: [{
	                from: 0,
	                to: 40,
	                color: '#ff0000' // red
	            }, {
	                from: 40,
	                to: 70,
	                color: '#ffff00' // yellow
	            }, {
	                from: 70,
	                to: 85,
	                color: '#0000ff' // blue
	            },   {
	                from: 85,
	                to: 110,
	                color: '#00ff00' // green
	            }]
	        },
	        plotOptions:{
	        	gauge:{
	        		pivot: { /***中心***/
	                    radius: 5,
	                    borderWidth: 1,
	                    borderColor: 'gray',
	                    backgroundColor: {
	                        linearGradient: { x1: 0, y1: 0, x2: 1, y2: 1 },
	                        stops: [
	                            [0, 'white'],
	                            [1, 'gray']
	                        ]
	                    }
	                },
	                dial: { /***指针***/
	                    radius: '100%',
	                    backgroundColor: 'blue'
	                }
	                
	        	}
	        },

	        series: [{
	            name: '一次通过率',
	            data: [80],
	            tooltip: {
	                valueSuffix: '%'
	            }
	        }]

	    },
	    /***定时器***/
	    function (chart) {
	        if (!chart.renderer.forExport) {
	            setInterval(function () {
	            	/*****关闭定时器**/
	               /*  var point = chart.series[0].points[0],
	                    newVal,
	                    inc = Math.round((Math.random() - 0.5) * 20);

	                newVal = point.y + inc;
	                if (newVal < 0 || newVal > 200) {s
	                    newVal = point.y - inc;
	                }

	                point.update(newVal); */

	            }, 3000);
	        }
	    });
	});
</script>	


<script type="text/javascript">
$(function () {

	    $('#ReturnRepairBoard').highcharts({

	        chart: {
	            type: 'gauge',
	            plotBackgroundColor: null,
	            plotBackgroundImage: null,
	            plotBorderWidth: 0,
	            plotShadow: false
	        },

	        title: {
	            text: ''
	        },
	        exporting:false,
	        
	        credits:{
	            enabled:false 
	       },

	        pane: {
	            startAngle: -90,
	            endAngle: 90,
	            background: [{
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#FFF'],
	                        [1, '#333']
	                    ]
	                },
	                borderWidth: 0,
	                outerRadius: '109%'
	            }, {
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#333'],
	                        [1, '#FFF']
	                    ]
	                },
	                borderWidth: 1,
	                outerRadius: '107%'
	            }, {
	                // default background
	            }, {
	                backgroundColor: '#DDD',
	                borderWidth: 0,
	                outerRadius: '105%',
	                innerRadius: '103%'
	            }]
	        },

	        // the value axis
	        yAxis: {
	            min: 0,
	            max: 15,

	            minorTickInterval: 'auto',
	            minorTickWidth: 1,
	            minorTickLength: 10,
	            minorTickPosition: 'inside',
	            minorTickColor: '#666',

	            tickPixelInterval: 30,
	            tickWidth: 2,
	            tickPosition: 'inside',
	            tickLength: 10,
	            tickColor: '#666',
	            labels: {
	                step: 2,
	                rotation: 'auto'
	            },
	            title: {
	                text: '%'
	            },
	            plotBands: [{
	                from: 0,
	                to: 5,
	                color: '#00ff00' // red
	            }, {
	                from: 5,
	                to: 10,
	                color: '#ffff00' // yellow
	            }, {
	                from: 10,
	                to: 15,
	                color: '#ff0000' // blue
	            }]
	        },

	        series: [{
	            name: '返修率',
	            data: [3],
	            tooltip: {
	                valueSuffix: '%'
	            }
	        }],
	        plotOptions:{
	        	gauge:{
	        		pivot: { /***中心***/
	                    radius: 5,
	                    borderWidth: 1,
	                    borderColor: 'gray',
	                    backgroundColor: {
	                        linearGradient: { x1: 0, y1: 0, x2: 1, y2: 1 },
	                        stops: [
	                            [0, 'white'],
	                            [1, 'gray']
	                        ]
	                    }
	                },
	                dial: { /***指针***/
	                    radius: '100%',
	                    backgroundColor: 'green'
	                }
	                
	        	}
	        }

	    },
	    /***定时器***/
	    function (chart) {
	        if (!chart.renderer.forExport) {
	            setInterval(function () {
	            	/*****关闭定时器**/
	               /*  var point = chart.series[0].points[0],
	                    newVal,
	                    inc = Math.round((Math.random() - 0.5) * 20);

	                newVal = point.y + inc;
	                if (newVal < 0 || newVal > 200) {s
	                    newVal = point.y - inc;
	                }

	                point.update(newVal); */

	            }, 3000);
	        }
	    });
	});
</script>		

<script type="text/javascript">
$(function () {

	    $('#DefectBoard').highcharts({

	        chart: {
	            type: 'gauge',
	            plotBackgroundColor: null,
	            plotBackgroundImage: null,
	            plotBorderWidth: 0,
	            plotShadow: false
	        },

	        title: {
	            text: ''
	        },
	        exporting:false,
	        
	        credits:{
	            enabled:false 
	       },

	        pane: {
	            startAngle: -90,
	            endAngle: 90,
	            background: [{
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#FFF'],
	                        [1, '#333']
	                    ]
	                },
	                borderWidth: 0,
	                outerRadius: '109%'
	            }, {
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#333'],
	                        [1, '#FFF']
	                    ]
	                },
	                borderWidth: 1,
	                outerRadius: '107%'
	            }, {
	                // default background
	            }, {
	                backgroundColor: '#DDD',
	                borderWidth: 0,
	                outerRadius: '105%',
	                innerRadius: '103%'
	            }]
	        },

	        // the value axis
	        yAxis: {
	            min: 0,
	            max: 10,

	            minorTickInterval: 'auto',
	            minorTickWidth: 1,
	            minorTickLength: 10,
	            minorTickPosition: 'inside',
	            minorTickColor: '#666',

	            tickPixelInterval: 30,
	            tickWidth: 2,
	            tickPosition: 'inside',
	            tickLength: 10,
	            tickColor: '#666',
	            labels: {
	                step: 2,
	                rotation: 'auto'
	            },
	            title: {
	                text: '%'
	            },
	            plotBands: [{
	                from: 0,
	                to: 3,
	                color: '#00ff00' // red
	            }, {
	                from: 3,
	                to: 6,
	                color: '#ffff00' // yellow
	            }, {
	                from: 6,
	                to: 10,
	                color: '#ff0000' // blue
	            }]
	        },
	        
	        plotOptions:{
	        	gauge:{
	        		pivot: { /***中心***/
	                    radius: 5,
	                    borderWidth: 1,
	                    borderColor: 'gray',
	                    backgroundColor: {
	                        linearGradient: { x1: 0, y1: 0, x2: 1, y2: 1 },
	                        stops: [
	                            [0, 'white'],
	                            [1, 'gray']
	                        ]
	                    }
	                },
	                dial: { /***指针***/
	                    radius: '100%',
	                    backgroundColor: 'red'
	                }
	                
	        	}
	        },

	        series: [{
	            name: '废品率',
	            data: [7],
	            tooltip: {
	                valueSuffix: '%'
	            }
	        }]

	    },
	    /***定时器***/
	    function (chart) {
	        if (!chart.renderer.forExport) {
	            setInterval(function () {
	            	/*****关闭定时器**/
	               /*  var point = chart.series[0].points[0],
	                    newVal,
	                    inc = Math.round((Math.random() - 0.5) * 20);

	                newVal = point.y + inc;
	                if (newVal < 0 || newVal > 200) {s
	                    newVal = point.y - inc;
	                }

	                point.update(newVal); */

	            }, 3000);
	        }
	    });
	});
</script>									
<script type="text/javascript">
$(function () {

	    $('#OEEBoard').highcharts({

	        chart: {
	            type: 'gauge',
	            plotBackgroundColor: null,
	            plotBackgroundImage: null,
	            plotBorderWidth: 0,
	            plotShadow: false
	        },

	        title: {
	            text: ''
	        },
	        exporting:false,
	        
	        credits:{
	            enabled:false 
	       },

	        pane: {
	            startAngle: -90,
	            endAngle: 90,
	            background: [{
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#FFF'],
	                        [1, '#333']
	                    ]
	                },
	                borderWidth: 0,
	                outerRadius: '109%'
	            }, {
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#333'],
	                        [1, '#FFF']
	                    ]
	                },
	                borderWidth: 1,
	                outerRadius: '107%'
	            }, {
	                // default background
	            }, {
	                backgroundColor: '#DDD',
	                borderWidth: 0,
	                outerRadius: '105%',
	                innerRadius: '103%'
	            }]
	        },

	        // the value axis
	        yAxis: {
	            min: 0,
	            max: 100,

	            minorTickInterval: 'auto',
	            minorTickWidth: 1,
	            minorTickLength: 10,
	            minorTickPosition: 'inside',
	            minorTickColor: '#666',

	            tickPixelInterval: 30,
	            tickWidth: 2,
	            tickPosition: 'inside',
	            tickLength: 10,
	            tickColor: '#666',
	            labels: {
	                step: 2,
	                rotation: 'auto'
	            },
	            title: {
	                text: '%'
	            },
	            plotBands: [{
	                from: 0,
	                to: 40,
	                color: '#ff0000' // red
	            }, {
	                from: 40,
	                to: 70,
	                color: '#ffff00' // yellow
	            }, {
	                from: 70,
	                to: 85,
	                color: '#0000ff' // blue
	            },   {
	                from: 85,
	                to: 100,
	                color: '#00ff00' // green
	            }]
	        },
	        plotOptions:{
	        	gauge:{
	        		pivot: { /***中心***/
	                    radius: 5,
	                    borderWidth: 1,
	                    borderColor: 'gray',
	                    backgroundColor: {
	                        linearGradient: { x1: 0, y1: 0, x2: 1, y2: 1 },
	                        stops: [
	                            [0, 'white'],
	                            [1, 'gray']
	                        ]
	                    }
	                },
	                dial: { /***指针***/
	                    radius: '100%',
	                    backgroundColor: 'green'
	                }
	                
	        	}
	        },

	        series: [{
	            name: 'OEE',
	            data: [96],
	            tooltip: {
	                valueSuffix: '%'
	            }
	        }]

	    },
	    /***定时器***/
	    function (chart) {
	        if (!chart.renderer.forExport) {
	            setInterval(function () {
	            	/*****关闭定时器**/
	               /*  var point = chart.series[0].points[0],
	                    newVal,
	                    inc = Math.round((Math.random() - 0.5) * 20);

	                newVal = point.y + inc;
	                if (newVal < 0 || newVal > 200) {s
	                    newVal = point.y - inc;
	                }

	                point.update(newVal); */

	            }, 3000);
	        }
	    });
	});
</script>											
<script type="text/javascript">
$(function () {

	    $('#MFDBoard').highcharts({

	        chart: {
	            type: 'gauge',
	            plotBackgroundColor: null,
	            plotBackgroundImage: null,
	            plotBorderWidth: 0,
	            plotShadow: false
	        },

	        title: {
	            text: ''
	        },
	        exporting:false,
	        
	        credits:{
	            enabled:false 
	       },

	        pane: {
	            startAngle: -90,
	            endAngle: 90,
	            background: [{
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#FFF'],
	                        [1, '#333']
	                    ]
	                },
	                borderWidth: 0,
	                outerRadius: '109%'
	            }, {
	                backgroundColor: {
	                    linearGradient: { x1: 0, y1: 0, x2: 0, y2: 1 },
	                    stops: [
	                        [0, '#333'],
	                        [1, '#FFF']
	                    ]
	                },
	                borderWidth: 1,
	                outerRadius: '107%'
	            }, {
	                // default background
	            }, {
	                backgroundColor: '#DDD',
	                borderWidth: 0,
	                outerRadius: '105%',
	                innerRadius: '103%'
	            }]
	        },

	        // the value axis
	        yAxis: {
	            min: 0,
	            max: 10,

	            minorTickInterval: 'auto',
	            minorTickWidth: 1,
	            minorTickLength: 10,
	            minorTickPosition: 'inside',
	            minorTickColor: '#666',

	            tickPixelInterval: 30,
	            tickWidth: 2,
	            tickPosition: 'inside',
	            tickLength: 10,
	            tickColor: '#666',
	            labels: {
	                step: 2,
	                rotation: 'auto'
	            },
	            title: {
	                text: 'hour'
	            },
	            plotBands: [{
	                from: 0,
	                to: 3,
	                color: '#00ff00' // red
	            }, {
	                from: 3,
	                to: 6,
	                color: '#ffff00' // yellow
	            }, {
	                from: 6,
	                to: 10,
	                color: '#ff0000' // blue
	            }]
	        },
	        plotOptions:{
	        	gauge:{
	        		pivot: { /***中心***/
	                    radius: 5,
	                    borderWidth: 1,
	                    borderColor: 'gray',
	                    backgroundColor: {
	                        linearGradient: { x1: 0, y1: 0, x2: 1, y2: 1 },
	                        stops: [
	                            [0, 'white'],
	                            [1, 'gray']
	                        ]
	                    }
	                },
	                dial: { /***指针***/
	                    radius: '100%',
	                    backgroundColor: 'green'
	                }
	                
	        	}
	        },

	        series: [{
	            name: 'MFD',
	            data: [2.1],
	            tooltip: {
	                valueSuffix: 'h'
	            }
	        }]

	    },
	    /***定时器***/
	    function (chart) {
	        if (!chart.renderer.forExport) {
	            setInterval(function () {
	            	/*****关闭定时器**/
	               /*  var point = chart.series[0].points[0],
	                    newVal,
	                    inc = Math.round((Math.random() - 0.5) * 20);

	                newVal = point.y + inc;
	                if (newVal < 0 || newVal > 200) {s
	                    newVal = point.y - inc;
	                }

	                point.update(newVal); */

	            }, 3000);
	        }
	    });
	});
</script>							
<div class="col-sm-12">
										<div class="widget-box">
											<div class="widget-header widget-header-flat widget-header-small">
												<h5>
													<i class="icon-rss orange"></i>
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
													    <div  id='p1div'  class="col-sm-2">
													        <div class='row focusProductNum leftBoard'>
													            <div id='BTSBoard'  style="min-width:200px;height:200px"></div>
                                                             </div>
													        <div class='row focusProductCaption '>BTS：达成率</div>
													    </div>
													    <div id='p2div' class="col-sm-2">
													         <div class='row focusProductNum'>
													            <div id='FirstPassBoard'  style="min-width:200px;height:200px"></div>
                                                             </div>
													        <div class='row focusProductCaption '>FTT：一次通过率</div>
													    </div> 
													    <div id='p3div' class="col-sm-2 ">
													        <div class='row focusProductNum'>
													            <div id='ReturnRepairBoard'  style="min-width:200px;height:200px"></div>
                                                              </div>
													        <div class='row focusProductCaption '>返修率</div>
													    </div> 
													    <div id='p4div' class="col-sm-2">
													        <div class='row focusProductNum'>
													          <div id='DefectBoard'  style="min-width:200px;height:200px"></div>
													        </div>
													        <div class='row focusProductCaption '>废品率</div>
													    </div> 
													    
													    <div id='p5div' class="col-sm-2">
													        <div class='row focusProductNum'>
													          <div id='OEEBoard'  style="min-width:200px;height:200px"></div>
												              </div>
													        <div class='row focusProductCaption '>OEE：稼动率</div>
													    </div> 
													    
													    <div id='p5div' class="col-sm-2">
													        <div class='row focusProductNum rightBoard ' >
													         <div id='MFDBoard'  style="min-width:200px;height:200px"></div>
													         </div>
													        <div class='row focusProductCaption '>MFD：设备流转周期 </div>
													    </div>
													   
													</div>
													
												</div><!-- /widget-main -->
											</div><!-- /widget-body -->
										</div><!-- /widget-box -->
									</div><!-- /span -->
									
									
		