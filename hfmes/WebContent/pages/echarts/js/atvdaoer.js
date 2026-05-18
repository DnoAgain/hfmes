window.onload = function init(){
	var myChart = echarts.init(document.querySelector(".bar2 .chart0 .chart"));
	/*myChart.setOption(option);*/
	myChart.setOption(option8);
	window.addEventListener('resize', function () {
		myChart.resize();
	})
	//抽屉合格率
  	var myChart1 = echarts.init(document.querySelector(".bar .chart"));
	/*myChart1.setOption(option10);*/
	myChart1.setOption(option11);
	window.addEventListener('resize', function () {
		myChart1.resize();
	})
	//质检关注项
	var myChart2 = echarts.init(document.querySelector(".line .chart"));
	/*myChart2.setOption(option2);*/
	myChart2.setOption(option10);
  	window.addEventListener('resize', function () {
    	myChart2.resize();
  	})

	var myChart3 = echarts.init(document.querySelector(".no .chartproduce"));
	myChart3.setOption(option3);
	window.addEventListener('resize', function () {
		myChart3.resize();
	})

	//
	var myChart4 = echarts.init(document.querySelector(".pao .chart"));
	// 3.把配置项给实例对象
	//myChart4.setOption(option4);
	myChart4.setOption(option12);
	// 4.让图表随屏幕自适应
	window.addEventListener('resize', function () {
	  myChart4.resize();
	})
	//质检关注人员
	var myChart5 = echarts.init(document.querySelector(".pie .chart"));
	/*myChart5.setOption(option8);*/
	myChart5.setOption(option2);
	// 4.让图表随屏幕自适应
	window.addEventListener('resize', function () {
		myChart5.resize();
	})
}

var value = 20;
/*var colorArr = ['#6394F8', '#FFD380'];*/
var colorArr = ['#73f8fd', '#FFD380'];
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
var option = {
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
			data: [value],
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
				offsetCenter: [0, '89%'],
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


var qcpass = 0;
var qcfail = 0;
var per=(qcpass/(qcpass+qcfail))*100;
per=Math.floor(per);
var option1 = {
	title: {
		text: per+"%",
		x: 'center',
		y: '39.5%',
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
			//center: ['50%', '45%'],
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
						color: '#FFFAFA',
						fontSize: 8 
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

var option2 = {
	color: ["#71c1e8", "#F57474", "#5a9597", "#F8B448", "#8B78F6"],
	tooltip: {
	trigger: 'item',
	formatter: '{a} <br/>{b}: {c} ({d}%)'
	},
	legend: {
	// 垂直居中,默认水平居中
	orient: 'vertical',

	left: '3',      // 距离左侧10px
	bottom: '10%',   // 距离底部10%（向上移动）
	// 小图标的宽度和高度
	itemWidth: 12,
	itemHeight: 12,
	// 修改图例组件的文字为 12px
	textStyle: {
		color: "rgba(255,255,255,.5)",
		fontSize: "12"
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
		fontSize:12
	},
	// 链接文字和图形的线
	labelLine: {
		length: 12,    // 第一段线长度（默认较短）
		length2:5,   // 第二段线长度（默认较长）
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

var option3 = {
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
		max: 3000,
		interval: 300,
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
		2000, 1890, 2390, 2256, 2378, 2654, 2767, 0, 0, 0, 0, 0
		],
		itemStyle:{
		color:"#F57474",
		barBorderRadius:5
		},
		label: {
			show: true,
			position: 'top', // 标签位置，可选值包括：'top', 'insideTop', 'inside', 'insideBottom', 'bottom'
			color: '#F57474', // 标签颜色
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
		2888, 2000, 2800, 2700, 2750, 2800, 2850, 0, 0, 0, 0, 0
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

 // 声明颜色数组
 var myColor = ["#1089E7", "#F57474", "#56D0E3", "#F8B448"];
 // 2.指定配置项和数据
 var option8 = {
   grid: {
 	top: "0%",
 	left: '15%',
	right: '5%',
 	bottom: '5%',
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
 	  fontSize:15,
 	  color: "#fff"
 	},
 	data: ["气箱线", "断路器线", "仪表线", "总装线"]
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
 		fontSize:15,
 	  color: "#fff"
 	},
 	data: ["", "", "", ""]
   }],
   series: [{
 	  // 第一组柱子（条状）
 	  name: '条',
 	  type: 'bar',
 	  // 柱子之间的距离
	  barCategoryGap: 30,
 	  // 柱子的宽度
 	  barWidth: 20,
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
 	  data: [97, 41, 27, 10],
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
 	  barCategoryGap: 30,
 	  // 柱子的宽度
 	  barWidth: 20,
 	  // 层级 相当于z-index
 	  yAxisIndex: 1,
 	  // 柱子修改样式
 	  itemStyle: {
 		color: "none",
 		borderColor: "#00c1de",
 		borderWidth: 2,
 		barBorderRadius: 15,
 	  },
	  label: {
	     show: true,
		 position: 'insideRight',  // 改为右侧显示
		 distance: 10,
	     formatter: "{c}",  // 显示数值并添加百分号
	     color: "#00c1de"   // 设置标签颜色与边框一致
	   },
 	  data: [150, 60, 160, 40]
 	}
   ]
 };


var option4 = {
	tooltip: {
		trigger: 'axis',
	},
	legend: {
		top: "0%",
		textStyle: {
		color: "rgba(255,255,255,.5)",
		fontSize: "12"
		}
	},
	grid: {
		top: '30',
		left: '10',
		right: '30',
		bottom: '10',
		containLabel: true
	},
	xAxis: [{
		type: 'category',
		boundaryGap: false,
		// 文本颜色为rgba(255,255,255,.6)  文字大小为 12
		axisLabel: {
		textStyle: {
			color: "rgba(255,255,255,.6)",
			fontSize: 12
		}
		},
		// x轴线的颜色为   rgba(255,255,255,.2)
		axisLine: {
		lineStyle: {
			color: "rgba(255,255,255,.2)"
		}
		},
		data: ["01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"]
	}],
	yAxis: [{
		type: 'value',
		min: 0,
		max: 1500,
		interval: 300,
		axisTick: {
		// 不显示刻度线
		show: false
		},
		axisLine: {
		lineStyle: {
			color: "rgba(255,255,255,.1)"
		}
		},
		axisLabel: {
		textStyle: {
			color: "rgba(255,255,255,.6)",
			fontSize: 12
		}
		},
		// 修改分割线的颜色
		splitLine: {
		lineStyle: {
			color: "rgba(255,255,255,.1)"
		}
		}
	}],
	series: [{
		name: '半成品抽屉',
		type: 'line',
		smooth: true, // 圆滑的线
		// 单独修改当前线条的样式
		lineStyle: {
			color: "#F57474",
			width: 2
		},
		// 填充区域渐变透明颜色
		areaStyle: {
			color: new echarts.graphic.LinearGradient(
			0,
			0,
			0,
			1,
			[{
				offset: 0,
				color: "rgba(245, 116, 116, 0.4)" // 渐变色的起始颜色
				},
				{
				offset: 0.8,
				color: "rgba(245, 116, 116, 0.1)" // 渐变线的结束颜色
				}
			],
			false
			),
			shadowColor: "rgba(0, 0, 0, 0.1)"
		},
		// 拐点设置为小圆点
		symbol: 'none',
		// 设置拐点大小
		symbolSize: 1,
		// 开始不显示拐点， 鼠标经过显示
		showSymbol: false,
		// 设置拐点颜色以及边框
		itemStyle: {
			color: "#F57474",
			borderColor: "#F57474",
			//borderColor: "rgba(221, 220, 107, .1)",
			borderWidth: 3
		},
		data: []
		},
		{
		name: "成品抽屉",
		type: "line",
		smooth: true,
		lineStyle: {
			normal: {
			color: "#00d887",
			width: 2
			}
		},
		areaStyle: {
			normal: {
			color: new echarts.graphic.LinearGradient(
				0,
				0,
				0,
				1,
				[{
					offset: 0,
					color: "rgba(0, 216, 135, 0.4)"
				},
				{
					offset: 0.8,
					color: "rgba(0, 216, 135, 0.1)"
				}
				],
				false
			),
			shadowColor: "rgba(0, 0, 0, 0.1)"
			}
		},
		// 设置拐点 小圆点
		symbol: "circle",
		// 拐点大小
		symbolSize: 1,
		// 设置拐点颜色以及边框
		itemStyle: {
			color: "#00d887",
			borderColor: "#00d887",
			//borderColor: "rgba(221, 220, 107, .1)",
			borderWidth: 3
		},
		// 开始不显示拐点， 鼠标经过显示
		showSymbol: false,
		data: []
		}
	]
};


  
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
var option5 = {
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

var value1 = 0.45; // 比例值
var numerator = 76; // 分子数
var denominator = 24; // 分母数
var option10 ={
	
	title: [
	        
		{
		            text: '一次检验不合格数:'+`${denominator}`, // 分子和分母
		            x: 'center', // 水平居中
		            y: '75%', // 位于球下方
		            textStyle: {
		                fontSize: 16,
		                fontWeight: 'bold',
		                color: '#5dc3ea',
		                textAlign: 'center',
		            },
		        },
		        {
		            text: '一次检验合格数:'+`${numerator}`, // 主标题
		            x: 'center', // 水平居中
		            y: '85%', // 位于分子/分母标题的下方
		            textStyle: {
		                fontSize: 16,
		                fontWeight: 'bold',
		                color: '#5dc3ea',
		                
		                textAlign: 'center',
		            },
		        },
	    ],
	    series: [
	        


	        { 
	            type: 'liquidFill',
				radius: '70%', // 增大球的尺寸
				center: ['50%', '35%'], // 居中
	            color: [
	                {
	                    type: 'linear',
	                    x: 0,
	                    y: 0,
	                    x2: 0,
	                    y2: 1,
	                    colorStops: [
	                        {
	                            offset: 0,
	                            color: '#5a9597',
	                        },
	                        {
	                            offset: 1,
	                            color: '#08bbc9',
	                        },
	                    ],
	                    globalCoord: false,
	                },
	            ],
	            data: [value1, value1,value1,value1], // data个数代表波浪数
	            backgroundStyle: {
	                borderWidth: 1,
	                color: '#0f2c38',
	            },
	            label: {
	                normal: {
	                    textStyle: {
	                        fontSize: 28,
	                        color: '#fff',
	                    },
	                },
	            },
				            outline: {
				                // show: false
				                borderDistance: 0,
				                itemStyle: {
				                    borderWidth: 2,
				                    borderColor: '#0f2c38',
				                },
				            },
	        }
	    ],
};



var option11 = {
    dataset: {
        source: [
            ['product', 'nums'],
            ['AM241126-020A1Q', 100],
            ['M241126-020A1K', 50],
            ['M241126-020A1J', 34],
            ['M241123-040A1CQ1', 66.7],
            ['M241122-060A1CQ1', 16.67]
        ]
    },
    color: ['#d74e67', '#0092ff', '#eba954', '#21b6b9', '#60a900', '#01949b', ' #f17677','#eba954'],
    grid: {
		left: '20%',  // 减少左边距
		       top: '5%',   // 减少上边距
		       right: '6%',  // 减少右边距
		       bottom: '10%', // 增加下边距
		       containLabel: true
    },
    xAxis: [{
            show: false,
        },
        {
            show: false,
        }
    ],
    yAxis: {
        type: 'category',
        inverse: true,
        show: false
    },

    series: [{
            tooltip: {
                trigger: 'item',
                formatter: "{b} : {c} ({d}%)"
            },
            type: 'pie',
            center: ['25%', '50%'],
            radius: ['30%', '35%'],
            avoidLabelOverlap: false,

            label: {
				
                
				normal: {
					fontSize:10,
				            formatter: function(params) {
				                var name = params.name;
				                var shortName = name.length > 4 ? name.slice(-4) : name;
				                return shortName + '\n' + params.percent + '%';
				            }
				        },
                

            },
            labelLine: {
				
                normal: {
					length: 10,    // 第一段线长度（默认较短）
									length2:5,   // 第二段线长度（默认较长）
                    show: true
                }
            },
            encode: {
                itemName: 'product',
                value: 'nums'
            }
        },
        //亮色条 百分比
        {
            show: true,
            type: 'bar',
			barGap: '-100%',  // 调整间距，从'-100%'改为'30%'，正值表示增加间距
			
			barWidth: '6',  // 加粗柱子，从'15%'改为'25%'
            z: 2,
            color: function(params) {
                // build a color map as your need.
                var colorList = [
                    '#d74e67', '#0092ff', '#eba954', '#21b6b9', '#60a900', '#01949b', ' #f17677', '#01949b',
                ];
                return colorList[params.dataIndex]
            },
            label: {
                normal: {
                    show: true,
                    textStyle: {
                        color: '#FFFFFF',
                        fontSize: 12,
                        fontWeight: 'bold'
                    },
                    position: 'right'
                }
            },
            encode: {
                x: 'nums'
            }
        },
        //年份
        {
            show: true,
            type: 'bar',
            xAxisIndex: 1, //代表使用第二个X轴刻度
			barGap: '-100%',  // 调整间距，从'-100%'改为'30%'，正值表示增加间距
						
						barWidth: '6',  // 加粗柱子，从'15%'改为'25%'
            itemStyle: {
                normal: {
                    barBorderRadius: 200,
                    color: 'transparent'
                }
            },
            label: {
                normal: {
                    show: true,
                    position: [0, '-20'],
                    formatter: '{b}',
                    textStyle: {
                        fontSize: 12,
                        color: '#FFFFFF',
                    }
                }
            },
            encode: {
                y: 'product'
            }
        }
    ]
};


var option12 = {
        title: {
            text: 13, // 动态设置总设备数
            subtext: '设备总数',
            left: 'center',
            top: '34%',
            textStyle: {
                fontSize: 24,
                fontWeight: 'bold',
                color: '#fff'
            },
            subtextStyle: {
                fontSize: 14,
                color: '#fff'
            }
        },
		
        tooltip: {
            trigger: 'item',
            formatter: '{a} <br/>{b}: {c} ({d}%)' // 显示状态详细信息
        },
        legend: {
            bottom: 25,
            left: 'center',
            textStyle: {
                color: '#fff' // 图例文字颜色设置为白色
            },
            data: ['工作', '空闲', '故障'] // 图例的状态名称
        },
        series: [
            {
                name: '设备状态',
                type: 'pie',
				center: ['50%', '40%'],
                radius: ['50%', '70%'], // 设置内外半径，形成圆环
                avoidLabelOverlap: false,
                label: {
                    show: false,
                    position: 'center'
                },
                emphasis: {
                    label: {
                        show: true,
                        fontSize: '16',
                        fontWeight: 'bold'
                    }
                },
                labelLine: {
                    show: false
                },
                data: [
                    { value: 8, name: '工作',itemStyle: { color: '#4caf50' } }, // 动态绑定工作设备数量
                    { value: 2, name: '空闲',itemStyle: { color: '#ffc107' }  }, // 动态绑定空闲设备数量
                    { value: 3, name: '故障',itemStyle: { color: '#f44336' } } // 动态绑定故障设备数量
                ]
            }
        ]
    };