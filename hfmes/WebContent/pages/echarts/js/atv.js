window.onload = function init(){
	
	var myChart = echarts.init(document.querySelector(".bar2 .chart0 .chart"));
	myChart.setOption(option);
	window.addEventListener('resize', function () {
		myChart.resize();
	})
	//日产量统计
  	var myChart1 = echarts.init(document.querySelector(".bar .chart"));
	myChart1.setOption(option1);
	window.addEventListener('resize', function () {
		myChart1.resize();
	})
	//本周执行状态
	var myChart2 = echarts.init(document.querySelector(".line .chart"));
	myChart2.setOption(option2);
  	window.addEventListener('resize', function () {
    	myChart2.resize();
  	})
	//年产量统计
	var myChart5 = echarts.init(document.querySelector(".pie .chart"));
	myChart5.setOption(option4);
	// 4.让图表随屏幕自适应
	window.addEventListener('resize', function () {
		myChart5.resize();
	})
	
	var myChart3 = echarts.init(document.querySelector(".pao .chart"));
	myChart3.setOption(option3);
	window.addEventListener('resize', function () {
		myChart3.resize();
	})

	// //
	// var myChart4 = echarts.init(document.querySelector(".pao .chart"));
	// // 3.把配置项给实例对象
	// myChart4.setOption(option4);
	// // 4.让图表随屏幕自适应
	// window.addEventListener('resize', function () {
	//   myChart4.resize();
	// })
	
}

var value1 = 23;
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
				formatter: function (value1) {
					return value1+"%";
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
			data: [{
				value:value1,
			},],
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
						[value1 / 100, colorJB],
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
var option6 = {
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

var qcfirstname = "生产中";
var qcfirstnamenumber = 40;
var qcsecondname = "未开始";
var qcsecondnamenumber = 130;
var qcthirdname = "已完成";
var qcthirdnamenumber = 20;
// var qcfourname = "电气";
// var qcfournamenumber = 0;
// var qcfivename = "机械操作";
// var qcfivenamenumber =0;

var option2 = {
	color: ["#1089E7", "#F57474", "#F8B448"],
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
	itemWidth: 8,
	itemHeight: 8,
	// 修改图例组件的文字为 12px
	textStyle: {
		color: "rgba(255,255,255,.5)",
		fontSize: "8"
	}
	},
	series: [{
	name: '本周执行状态',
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
		}
	]
	}]
};

var qcfirstname = " VG1-12(G)";
var qcfirstnamenumber = 29;
var qcsecondname = " DQV-12";
var qcsecondnamenumber = 129;
var qcthirdname = " VG1-12";
var qcthirdnamenumber = 65;
 var qcfourname = "DQV-24";
 var qcfournamenumber = 56;
// var qcfivename = "机械操作";
// var qcfivenamenumber =0;

var option3 = {
	color: ["#1089E7", "#F57474", "#F8B448", "#F8C448"],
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
	name: '本周执行状态',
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
		fontSize:10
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
		}
	]
	}]
};

var option9 = {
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
		0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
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

// // 声明颜色数组
// var myColor = ["#1089E7", "#F57474", "#56D0E3", "#F8B448"];
// // 2.指定配置项和数据
// var option4 = {
//   grid: {
// 	top: "10%",
// 	left: '22%',
// 	bottom: '10%',
// 	// containLabel: true
//   },
//   xAxis: {
// 	// 不显示x轴相关信息
// 	show: false
//   },
//   yAxis: [{
// 	type: 'category',
// 	// y轴数据反转，与数组的顺序一致
// 	inverse: true,
// 	// 不显示y轴线和刻度
// 	axisLine: {
// 	  show: false
// 	},
// 	axisTick: {
// 	  show: false
// 	},
// 	// 将刻度标签文字设置为白色
// 	axisLabel: {
// 	  fontSize:10,
// 	  color: "#fff"
// 	},
// 	data: ["平均预装时间", "平均一次时间", "平均二次时间", "平均质检时间"]
//   }, {
// 	// y轴数据反转，与数组的顺序一致
// 	inverse: true,
// 	show: true,
// 	// 不显示y轴线和刻度
// 	axisLine: {
// 	  show: false
// 	},
// 	axisTick: {
// 	  show: false
// 	},
// 	// 将刻度标签文字设置为白色
// 	axisLabel: {
// 		fontSize:10,
// 	  color: "#fff"
// 	},
// 	data: ["分钟", "分钟", "分钟", "分钟"]
//   }],
//   series: [{
// 	  // 第一组柱子（条状）
// 	  name: '条',
// 	  type: 'bar',
// 	  // 柱子之间的距离
// 	  barCategoryGap: 50,
// 	  // 柱子的宽度
// 	  barWidth: 10,
// 	  // 层级 相当于z-index
// 	  yAxisIndex: 0,
// 	  // 柱子更改样式
// 	  itemStyle: {
// 		barBorderRadius: 20,
// 		// 此时的color可以修改柱子的颜色
// 		color: function (params) {
// 		  // params 传进来的是柱子的对象
// 		  // dataIndex 是当前柱子的索引号
// 		  // console.log(params);
// 		  return myColor[params.dataIndex];
// 		}
// 	  },
// 	  data: [0, 0, 0, 0],
// 	  // 显示柱子内的百分比文字
// 	  label: {
// 		show: true,
// 		position: "inside",
// 		// {c} 会自动解析为数据（data内的数据）
// 		formatter: "{c}"
// 	  }
// 	},
// 	{
// 	  // 第二组柱子（框状 border）
// 	  name: '框',
// 	  type: 'bar',
// 	  // 柱子之间的距离
// 	  barCategoryGap: 50,
// 	  // 柱子的宽度
// 	  barWidth: 14,
// 	  // 层级 相当于z-index
// 	  yAxisIndex: 1,
// 	  // 柱子修改样式
// 	  itemStyle: {
// 		color: "none",
// 		borderColor: "#00c1de",
// 		borderWidth: 2,
// 		barBorderRadius: 15,
// 	  },
// 	  data: [100, 100, 100, 100]
// 	}
//   ]
// };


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
		max: 2000,
		interval: 400,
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
		name: '成品断路器',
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
		data: [1200,1400,1375,1970,0,0,0,0,0,0,0,0]
	 	}
	]
	// 	{
	// 	name: "成品抽屉",
	// 	type: "line",
	// 	smooth: true,
	// 	lineStyle: {
	// 		normal: {
	// 		color: "#00d887",
	// 		width: 2
	// 		}
	// 	},
	// 	areaStyle: {
	// 		normal: {
	// 		color: new echarts.graphic.LinearGradient(
	// 			0,
	// 			0,
	// 			0,
	// 			1,
	// 			[{
	// 				offset: 0,
	// 				color: "rgba(0, 216, 135, 0.4)"
	// 			},
	// 			{
	// 				offset: 0.8,
	// 				color: "rgba(0, 216, 135, 0.1)"
	// 			}
	// 			],
	// 			false
	// 		),
	// 		shadowColor: "rgba(0, 0, 0, 0.1)"
	// 		}
	// 	},
	// 	// 设置拐点 小圆点
	// 	symbol: "circle",
	// 	// 拐点大小
	// 	symbolSize: 1,
	// 	// 设置拐点颜色以及边框
	// 	itemStyle: {
	// 		color: "#00d887",
	// 		borderColor: "#00d887",
	// 		//borderColor: "rgba(221, 220, 107, .1)",
	// 		borderWidth: 3
	// 	},
	// 	// 开始不显示拐点， 鼠标经过显示
	// 	showSymbol: false,
	// 	data: []
	// 	}
	// ]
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

var option1 = {
tooltip: {
	trigger: 'axis'
},
legend: {
	data: ['已经生产', '计划生产'],
	textStyle: {
		color: ['#fff', '#fff'], // 图例文本颜色数组
		fontSize:4
	}
},
xAxis: [
	{
		type: 'category',
		axisLabel: {
			color:"#fff",
			fontSize:8
		},
		data: ['周一', '周二', '周三', '周四', '周五', '周六', '周日'],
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
		
		name: '',
		
		min: 0,
		max: 80,
		interval: 10,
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
		31, 34, 45, 67, 0, 0, 0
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
		70, 70, 71, 66, 0, 0, 0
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
