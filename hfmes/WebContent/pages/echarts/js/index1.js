(function () {
	var myChart = echarts.init(document.querySelector(".bar .chart0 .chart"));
	var value = 0;
	var colorArr = ['#6394F8', '#FFD380'];
	var title ='计划完成率'
	var colorJB = {
		x: 0,
		y: 1,
		x2: 0,
		y2: 0,
		type: 'linear',
		global: false,
		colorStops: [
			{
				offset: 0,
				color: colorArr[0],
			},
			{
				offset: 0.6,
				color: colorArr[0],
			},
			{
				offset: 1,
				color: colorArr[1],
			},
		],
	};
	option = {
		series: [
			{
				type: 'gauge',
				startAngle: 225,
				endAngle: -45,
				min: 0,
				max: 100,
				splitNumber: 5, //刻度数量
				radius: '70%',
				axisLine: {
					show: true,
					lineStyle: {
						color: '#999',
					},
				},
				detail: {
					show: true,
					fontFamily: 'PingFang',
					fontWeight: '500',
					color: '#fff',
					fontSize: 18,
					offsetCenter: [0, '70%'],
					formatter: function (value) {
						return value+"%";
					},
				},
				axisTick: {
					show: true,
					lineStyle: {
						color: colorArr[0],
						width: 1
					},
				},
				splitLine: {
					show: true,
					length:15,
					lineStyle: {
						color: colorArr[0],
						width: 1
					}
				},
				axisLabel: {
					color: '#fff',
					fontSize: 10,
					distance: 5,
				},
				pointer: {
					show: true,
					width: 3,
					length: '50%',
				},
				itemStyle: {
					color: colorArr[0],
				},
				markPoint: {
					animation: false,
					silent: true,
					data: [
						{
							x: '50%',
							y: '50%',
							symbol: 'circle',
							symbolSize: 15,
							itemStyle: {
								color: colorArr[0],
							},
						},
					],
				},
				data: [
					{
						value: value,
					},
				],
			},
			{
				type: 'gauge',
				radius: '75%',
				startAngle: 225,
				endAngle: -45,
				min: 0,
				max: 100,
				title: {
					show: false,
				},
				detail: {
					show: true,
					offsetCenter: [0, '85%'],
					textStyle: {
						fontSize: 12,
						color: '#fff',
					},
					formatter: function () {
						return title;
					},
				},
				axisLine: {
					show: true,
					lineStyle: {
						width: 8,
						color: [
							[value / 100, colorJB],
							[1, '#E0F0FF'],
						],
					},
				},
				axisTick: {
					show: false,
				},
				splitLine: {
					show: false,
				},
				axisLabel: {
					show: false,
				},
				pointer: {
					show: false,
				},
			},
		],
	};
  myChart.setOption(option);
  window.addEventListener('resize', function () {
    myChart.resize();
  })
})();



(function () {
var myChart = echarts.init(document.querySelector(".line .chart"));
var qcpass = 0;
var qcfail = 0;
var per=(qcpass/(qcpass+qcfail))*100;
 per=Math.floor(per);
option = {
    title: {
        text: per+"%",
        x: 'center',
        y: '40%',
        zlevel: 3, //层级
        textStyle: {
            fontWeight: '500',
            color: '#fff',
            fontSize: '18'
        }
    },
    legend: {
        show: true,
        itemGap: 12,
        bottom: 0,
        itemWidth: 14,
        data: ['一次合格数量', '一次不合格数量'],
		textStyle: {
            color: '#fff' // 设置图例项的文本颜色
        }
    },

    series: [
        // 内圆
        {
            type: 'pie',
            zlevel: 2, //层级
            radius: ['0', '40%'],
            center: ['50%', '45%'],
            itemStyle: {
                normal: {
                    shadowBlur: 10,
                    shadowColor: '#fff',
                    color: 'rgba(255, 255, 255, 0)',
                    label: {
                        show: false
                    },
                    labelLine: {
                        show: false
                    }
                },
            },
            hoverAnimation: false,
            data: [100],
        },
        // 占比环
        {
            type: 'pie',
            clockWise: true,
            // silent: true,
            radius: ['40%', '62%'],
            center: ['50%', '45%'],
            itemStyle: {
                normal: {
                    label: {
                        show: true,
						formatter: '{b}: {c}',
						color: '#FFFAFA'
                    },
                    labelLine: {
                        show: true
                    }
                }
            },
            data: [{
                value: qcpass,
                name: '一次合格数量',
                itemStyle: {
                    normal: {
                        color: {
                            colorStops: [{
                                offset: 0,
                                color: '#02a6b5' // 100% 处的颜色
                            }, {
                                offset: 1,
                                color: '#59e6ff' // 0% 处的颜色
                            }]
                        }
                    }
                }
            }, {
                name: '一次不合格数量',
                value: qcfail,
                itemStyle: {
                    normal: {
                        color: '#e3e3e3'
                    }, // 默认颜色
                    emphasis: {
                        color: '#e3e3e3'
                    } // hover 颜色
                }
            }]
        },
        
    ],
};
	myChart.setOption(option);
  	window.addEventListener('resize', function () {
    myChart.resize();
	})
})();


(function () {
	var myChart = echarts.init(document.querySelector(".pie .chart"));
	var qcfirstname = "抽屉终装";
	var qcfirstnamenumber = 0;
	var qcsecondname = "一次行线";
	var qcsecondnamenumber = 0;
	var qcthirdname = "二次行线";
	var qcthirdnamenumber = 0;
	var qcfourname = "电气";
	var qcfournamenumber = 0;
	var qcfivename = "机械操作";
	var qcfivenamenumber =0;
	
	var option = {
	  color: ["#1089E7", "#F57474", "#56D0E3", "#F8B448", "#8B78F6"],
	  tooltip: {
		trigger: 'item',
		formatter: '{a} <br/>{b}: {c} ({d}%)'
	  },
	  legend: {
		// 垂直居中,默认水平居中
		// orient: 'vertical',
  
		bottom: 0,
		left: 10,
		// 小图标的宽度和高度
		itemWidth: 10,
		itemHeight: 10,
		// 修改图例组件的文字为 12px
		textStyle: {
		  color: "rgba(255,255,255,.5)",
		  fontSize: "10"
		}
	  },
	  series: [{
		name: '质检关注项',
		type: 'pie',
		// 设置饼形图在容器中的位置
		center: ["50%", "42%"],
		// 修改饼形图大小，第一个为内圆半径，第二个为外圆半径
		radius: ['40%', '60%'],
		avoidLabelOverlap: false,
		// 图形上的文字
		label: {
		  show: true,
		  formatter: '{b}: {c}\n{d}%',
		  fontSize:7
		},
		// 链接文字和图形的线
		labelLine: {
		  show: true
		},
		data: [{
			value: qcfirstnamenumber,
			name: qcfirstname
		  },
		  {
			value: qcsecondnamenumber,
			name: qcsecondname
		  },
		  {
			value: qcthirdnamenumber,
			name: qcthirdname
		  },
		  {
			value: qcfournamenumber,
			name: qcfourname
		  },
		  {
			value: qcfivenamenumber,
			name: qcfivename
		  }
		]
	  }]
	};
	myChart.setOption(option);
  	window.addEventListener('resize', function () {
    myChart.resize();
  })
})();

(function(){
	var myChart = echarts.init(document.querySelector(".no .chartproduce"));
	option = {
		tooltip: {
		  trigger: 'axis'
		},
		legend: {
		  data: ['已经生产', '计划生产'],
		  textStyle: {
			color: ['#fff', '#fff'] // 图例文本颜色数组
		  }
		},
		xAxis: [
		  {
			type: 'category',
			axisLabel: {
				color:"#fff",
				fontSize:8
			},
			data: ['一月', '二月', '三月', '四月', '五月', '六月', '七月','八月', '九月', '十月', '十一月', '十二月'],
			axisPointer: {
			  type: 'shadow'
			},
			axisLine:{
				lineStyle:{
					color:"rgba(255,255,255,.1)"
				}  
			}
			
		  }
		],
		yAxis: [
		  {
			type: 'value',
			name: '数量',
			min: 0,
			max: 250,
			interval: 50,
			axisLabel: {
			  formatter: '{value} ',
			  color:"#fff"
			},
			axisLine:{
			  show:true,
			  lineStyle:{
				color:"rgba(255,255,255,.1)",
				with:5
			  }  
			},
			axisTick: {
				show: false // 不显示刻度条
			},
			splitLine:{
				lineStyle:{
					color:"rgba(255,255,255,.1)"
				}
			},
			nameTextStyle: {
				color: '#fff' // 标题颜色
			},
			
		  }
		],
		series: [
		  {
			name: '已经生产',
			type: 'bar',
			tooltip: {
			  valueFormatter: function (value) {
				return value + ' 个';
			  }
			},
			data: [
			  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
			],
			itemStyle:{
			  color:"#4e61ac",
			  barBorderRadius:5
			},
			label: {
				show: true,
				position: 'top', // 标签位置，可选值包括：'top', 'insideTop', 'inside', 'insideBottom', 'bottom'
				color: '#4e61ac', // 标签颜色
				fontSize: 10 // 标签字体大小
			}
		  },
		  {
			name: '计划生产',
			type: 'bar',
			tooltip: {
			  valueFormatter: function (value) {
				return value + ' 个';
			  }
			},
			data: [
			  0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
			],
			itemStyle:{
			  color:"#9dced2",
			  barBorderRadius:5
			},
			label: {
				show: true,
				position: 'top', // 标签位置，可选值包括：'top', 'insideTop', 'inside', 'insideBottom', 'bottom'
				color: '#9dced2', // 标签颜色
				fontSize: 10 // 标签字体大小
			}
		  }
		]
	  };
	myChart.setOption(option);
  	window.addEventListener('resize', function () {
    	myChart.resize();
	})
})();

(function () {
	// 1.实例化对象
	var myChart = echarts.init(document.querySelector(".bar2 .chart"));
  
	// 声明颜色数组
	var myColor = ["#1089E7", "#F57474", "#56D0E3", "#F8B448"];
	// 2.指定配置项和数据
	var option = {
	  grid: {
		top: "10%",
		left: '22%',
		bottom: '10%',
		// containLabel: true
	  },
	  xAxis: {
		// 不显示x轴相关信息
		show: false
	  },
	  yAxis: [{
		type: 'category',
		// y轴数据反转，与数组的顺序一致
		inverse: true,
		// 不显示y轴线和刻度
		axisLine: {
		  show: false
		},
		axisTick: {
		  show: false
		},
		// 将刻度标签文字设置为白色
		axisLabel: {
		  fontSize:10,
		  color: "#fff"
		},
		data: ["平均预装时间", "平均一次时间", "平均二次时间", "平均质检时间"]
	  }, {
		// y轴数据反转，与数组的顺序一致
		inverse: true,
		show: true,
		// 不显示y轴线和刻度
		axisLine: {
		  show: false
		},
		axisTick: {
		  show: false
		},
		// 将刻度标签文字设置为白色
		axisLabel: {
			fontSize:10,
		  color: "#fff"
		},
		data: ["分钟", "分钟", "分钟", "分钟"]
	  }],
	  series: [{
		  // 第一组柱子（条状）
		  name: '条',
		  type: 'bar',
		  // 柱子之间的距离
		  barCategoryGap: 50,
		  // 柱子的宽度
		  barWidth: 10,
		  // 层级 相当于z-index
		  yAxisIndex: 0,
		  // 柱子更改样式
		  itemStyle: {
			barBorderRadius: 20,
			// 此时的color可以修改柱子的颜色
			color: function (params) {
			  // params 传进来的是柱子的对象
			  // dataIndex 是当前柱子的索引号
			  // console.log(params);
			  return myColor[params.dataIndex];
			}
		  },
		  data: [0, 0, 0, 0],
		  // 显示柱子内的百分比文字
		  label: {
			show: true,
			position: "inside",
			// {c} 会自动解析为数据（data内的数据）
			formatter: "{c}"
		  }
		},
		{
		  // 第二组柱子（框状 border）
		  name: '框',
		  type: 'bar',
		  // 柱子之间的距离
		  barCategoryGap: 50,
		  // 柱子的宽度
		  barWidth: 14,
		  // 层级 相当于z-index
		  yAxisIndex: 1,
		  // 柱子修改样式
		  itemStyle: {
			color: "none",
			borderColor: "#00c1de",
			borderWidth: 2,
			barBorderRadius: 15,
		  },
		  data: [100, 100, 100, 100]
		}
	  ]
	};
	// 3.把配置项给实例对象
	myChart.setOption(option);
  
	// 4.让图表随屏幕自适应
	window.addEventListener('resize', function () {
	  myChart.resize();
	})
  })();


(function(){
	var myChart = echarts.init(document.querySelector(".pao .chart"));
  
	var plantCap = [
		{
		name: "",
		value: "222",
		},
		{
		name: "",
		value: "115",
		},
		{
		name: "",
		value: "113",
		},
		{
		name: "",
		value: "95",
		},
		{
		name: "",
		value: "92",
		},
		{
		name: "",
		value: "87",
		}
		
	];
	
	var datalist = [
		{
		offset: [56, 48],
		symbolSize: 100,
		opacity: 0.95,
		color: "#f467ce",
		},
		{
		offset: [35, 80],
		symbolSize: 75,
		opacity: 0.88,
		color: "#7aabe2",
		},
		{
		offset: [20, 43],
		symbolSize: 70,
		opacity: 0.84,
		color: "#ff7123",
		},
		{
		offset: [83, 30],
		symbolSize: 65,
		opacity: 0.8,
		color: "#ffc400",
		},
		{
		offset: [36, 20],
		symbolSize: 45,
		opacity: 0.75,
		color: "#5e333f",
		},
		{
		offset: [75, 65],
		symbolSize: 50,
		opacity: 0.7,
		color: "#6b3442",
		}
	];
	var datas = [];
	for (var i = 0; i < plantCap.length; i++) {
		var item = plantCap[i];
		var itemToStyle = datalist[i];
		datas.push({
		name:  item.name,
		value: itemToStyle.offset,
		symbolSize: itemToStyle.symbolSize,
		label: {
			normal: {
			textStyle: {
				fontSize: 11,
			},
			},
		},
		itemStyle: {
			normal: {
			color: itemToStyle.color,
			opacity: itemToStyle.opacity,
			},
		},
		});
	}
	option = {
		grid: {
		show: false,
		top: 10,
		bottom: 10,
		},
		xAxis: [
		{
			gridIndex: 0,
			type: "value",
			show: false,
			min: 0,
			max: 100,
			nameLocation: "middle",
			nameGap: 5,
		},
		],
		yAxis: [
		{
			gridIndex: 0,
			min: 0,
			show: false,
			max: 100,
			nameLocation: "middle",
			nameGap: 30,
		},
		],
		series: [
		{
			type: "scatter",
			symbol: "circle",
			symbolSize: 120,
			label: {
			normal: {
				show: true,
				formatter: "{b}",
				color: "#fff",
				textStyle: {
				fontSize: "20",
				},
			},
			},
			itemStyle: {
			normal: {
				color: "#00acea",
			},
			},
			data: datas,
		},
		],
	};
  myChart.setOption(option);
  
  // 4.让图表随屏幕自适应
  window.addEventListener('resize', function () {
	myChart.resize();
  })
})();