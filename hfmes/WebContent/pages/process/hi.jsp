<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>
<head>
   <!-- <script type="text/javascript" src="http://cdn.hcharts.cn/jquery/jquery-1.8.3.min.js"></script>
   <script type="text/javascript" src="http://cdn.hcharts.cn/highcharts/highcharts.js"></script> -->
   
   <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/Highcharts-4.1.5/jquery-1.8.3.min.js"></script>
      <script type="text/javascript" src="<%=request.getContextPath()%>/plugins/Highcharts-4.1.5/highcharts.js"></script>  
      <!--  <script type="text/javascript" src="http://cdn.hcharts.cn/highcharts/exporting.js"></script>  -->
   <script>
	 $(function () { 
	    $('#chartsample').highcharts({
	        chart: {
	            type: 'column'
	        },
	        title: {
	            text: '毕业考试'
	        },
	        xAxis: {
	            categories: ['物理', '化学', '数学']
	        },
	        yAxis: {
	            title: {
	                text: '成绩'
	            }
	        },
	        series: [{
	            name: 'Jane',
	            data: [1, 3, 5]
	        },
	        {
	            name: 'Clark',
	            data: [2, 6, 8]
	        },{
	            name: 'John',
	            data: [5, 7, 3]
	        }]
	    });
	});
	 
	 $(function () { 
		    $('#chartsample1').highcharts({
		        chart: {
		            type: 'column'
		        },
		        title: {
		            text: '毕业考试'
		        },
		        xAxis: {
		            categories: ['物理', '化学', '数学']
		        },
		        yAxis: {
		            title: {
		                text: '成绩'
		            }
		        },
		        series: [{
		            name: 'Jane',
		            data: [1, 3, 5],
		            color:'#00FF00'
		            
		        },
		        {
		            name: 'Clark',
		            data: [2, 6, 8],
		            color:'#FF0000'
		        },{
		            name: 'John',
		            data: [5, 7, 3],
		            color:'#FF00FF'
		        }]
		    });
		});
	 
	 
	 $(function () {
		    $('#chartsample2').highcharts({
		    	xAxis: {
		            title: {
		                text: '月份'
		            }
		        },
	        	yAxis: {
		            title: {
		                text: '销售成绩'
		            }
		        },
		        tooltip: {
		            backgroundColor: {
		                linearGradient: [0, 0, 0, 60],
		                stops: [
		                    [0, '#FFFFFF'],
		                    [1, '#E0E0E0']
		                ]
		            },
		            borderWidth: 1,
		            borderColor: '#AAA'
		        },
		        series: [{
		        	name:'销售评分',
		            data: [-10, -5, 0, 5, 10, 15, 10, 10, 5, 0, -5],
		            zones: [{
							value: 0,
							color: '#f7a35c',
		                    dashStyle: 'dot'
						}, {
							value: 10,
							color: '#7cb5ec'
						},{
							color: '#90ed7d'
						},
		            ]
		        }]
		    });
		});
   </script>
   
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
	        text: 'Speedometer'
	    },
	    
	    pane: {
	        startAngle: -150,
	        endAngle: 150,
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
	        max: 200,
	        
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
	            text: 'km/h'
	        },
	        plotBands: [{
	            from: 0,
	            to: 120,
	            color: '#55BF3B' // green
	        }, {
	            from: 120,
	            to: 160,
	            color: '#DDDF0D' // yellow
	        }, {
	            from: 160,
	            to: 200,
	            color: '#DF5353' // red
	        }]        
	    },
	
	    series: [{
	        name: 'Speed',
	        data: [80],
	        tooltip: {
	            valueSuffix: ' km/h'
	        }
	    }]
	
	}, 
	// Add some life
	 function (chart) {
		if (!chart.renderer.forExport) {
		    setInterval(function () {
		        var point = chart.series[0].points[0],
		            newVal,
		            inc = Math.round((Math.random() - 0.5) * 20);
		        
		        newVal = point.y + inc;
		        if (newVal < 0 || newVal > 200) {
		            newVal = point.y - inc;
		        }
		        
		        point.update(newVal);
		        
		    }, 3000);
		}
	}); 
});
</script>				
</head>
	
<body>
   <div id="BTSBoard1" style="min-width:800px;height:400px;"></div>
   <div id="chartsample" style="min-width:800px;height:400px;"></div>
    <div id="chartsample1" style="min-width:800px;height:400px;"></div>
     <div id="chartsample2" style="min-width:800px;height:400px;"></div>
</body>
</html>