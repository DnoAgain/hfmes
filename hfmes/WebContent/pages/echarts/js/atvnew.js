window.onload = function init() {

	//本周执行状态
	var myChart2 = echarts.init(document.querySelector(".pie .chart"));
	myChart2.setOption(option2);
	window.addEventListener('resize', function() {
		myChart2.resize();
	})
	//年产量统计 每月
	/*var myChart4 = echarts.init(document.querySelector(".pie .chart"));
	myChart4.setOption(option4);
	window.addEventListener('resize', function() {
		myChart4.resize();
	})*/
	//每周生产统计
	var myChart1 = echarts.init(document.querySelector(".line .chart"));
	myChart1.setOption(option1);
	window.addEventListener('resize', function() {
		myChart1.resize();
	})
	//各个系列产品数量统计
	var myChart3 = echarts.init(document.querySelector(".pao .chart"));
	myChart3.setOption(option3);
	window.addEventListener('resize', function() {
		myChart3.resize();
	})


}



/*var qcfirstname = "生产中";
var qcfirstnamenumber = 20;
var qcsecondname = "未开始";
var qcsecondnamenumber = 130;
var qcthirdname = "已完成";
var qcthirdnamenumber = 20;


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
		left: 2,
		// 小图标的宽度和高度
		itemWidth: 5,
		itemHeight: 5,
		// 修改图例组件的文字为 12px
		textStyle: {
			color: "rgba(255,255,255,.5)",
			fontSize: "5"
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
			fontSize: 6
		},
		// 链接文字和图形的线
		labelLine: {
			show: true,
			length: 6,  // 设置引导线的长度
			length2: 4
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
};*/

/*var qcfirstname = " C-GIS";
var qcfirstnamenumber = 39;
var qcsecondname = " HWS";
var qcsecondnamenumber = 129;


var option3 = {
	color: ["#1089E7", "#F57474"],
	tooltip: {
		trigger: 'item',
		formatter: '{a} <br/>{b}: {c} ({d}%)'
	},
	legend: {
		// 垂直居中,默认水平居中
		// orient: 'vertical',

		bottom: 0,
		left: 2,
		// 小图标的宽度和高度
		itemWidth: 5,
		itemHeight: 5,
		// 修改图例组件的文字为 12px
		textStyle: {
			color: "rgba(255,255,255,.5)",
			fontSize: "5"
		}
	},
	grid: {
		top: '20',
		left: '5',
		right: '5',
		bottom: '15',
		containLabel: true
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
			fontSize: 6
		},
		// 链接文字和图形的线
		labelLine: {
			show: true,
			length: 6,  // 设置引导线的长度
			length2: 4
		},
		data: [{
			value: qcfirstnamenumber,
			name: qcfirstname
		},
		{
			value: qcsecondnamenumber,
			name: qcsecondname
		},
		]
	}]
};*/


var option4 = {
	tooltip: {
		trigger: 'axis',
	},
	legend: {
		top: "0%",
		itemWidth: 6,  // 设置图例小图标的宽度
		itemHeight: 6, // 设置图例小图标的高度
		textStyle: {
			color: "rgba(255,255,255,.5)",
			fontSize: "6"
		}
	},
	grid: {
		top: '40',
		left: '5',
		right: '20',
		bottom: '5',
		containLabel: true
	},
	xAxis: [{
		name: '月',
		type: 'category',
		nameLocation: 'end',
		boundaryGap: false,
		// 文本颜色为rgba(255,255,255,.6)  文字大小为 12
		axisLabel: {
			textStyle: {
				color: "rgba(255,255,255,.6)",
				fontSize: 8
			}
		},
		// x轴线的颜色为   rgba(255,255,255,.2)
		axisLine: {
			lineStyle: {
				color: "rgba(255,255,255,.2)"
			}
		},
		nameTextStyle: {
			color: "rgba(255, 255, 255, 0.8)", // 设置名称的颜色
			fontSize: 12, // 设置名称的字体大小
			padding: [30, 0, 0, -10] // 可选：设置名称与轴的间距
		},
		data: ["01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"]
	}],
	yAxis: [{
		name: '数量',
		type: 'value',
		min: 0,
		max: 4000,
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
				fontSize: 8
			}
		},
		// 修改分割线的颜色
		splitLine: {
			lineStyle: {
				color: "rgba(255,255,255,.1)"
			}
		},
		nameTextStyle: {
			color: "rgba(255, 255, 255, 0.8)", // 设置名称的颜色
			fontSize: 12, // 设置名称的字体大小
			padding: [0, 0, 0, 10] // 可选：设置名称与轴的间距
		}
	}],
	series: [{
		name: '10kV/24kV断路器',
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
		symbol: 'circle',
		// 设置拐点大小
		symbolSize: 1,
		// 开始不显示拐点， 鼠标经过显示
		showSymbol: true,
		// 设置拐点颜色以及边框
		itemStyle: {
			color: "#F57474",
			borderColor: "#F57474",
			//borderColor: "rgba(221, 220, 107, .1)",
			borderWidth: 3
		},
		label: {
			show: true,  // 显示数据标签
			position: 'bottom',  // 标签显示在折线点的上方
			color: '#fff',  // 标签颜色，白色在深色背景下可读性高
			fontSize: 6,
			offset: [-5, 0]
		},
		data: [1200, 1400, 1375, 1970, , , , , , , ,]
	},
	{
		name: "35kV断路器",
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
		showSymbol: true,
		label: {
			show: true,  // 显示数据标签
			position: 'insideRight',  // 标签显示在折线点的上方
			color: '#fff',  // 标签颜色，白色在深色背景下可读性高
			fontSize: 6,
			offset: [-5, 0]
		},
		data: [2300, 3000, 1400, 3498, 2456, 2740, , , , , , ,]
	},
	{
		name: "柱上开关",
		type: "line",
		smooth: true,
		lineStyle: {
			normal: {
				color: "#ffa631",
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
						color: "#ffa631" // 渐变开始颜色
					},
					{
						offset: 0.8,
						color: "rgba(255, 166, 49, 0.1)" // 渐变结束颜色，透明度较低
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
			color: "#ffa631",
			borderColor: "#ffa631",
			//borderColor: "rgba(221, 220, 107, .1)",
			borderWidth: 3
		},
		// 开始不显示拐点， 鼠标经过显示
		showSymbol: true,
		label: {
			show: true,  // 显示数据标签
			position: 'insideLeft',  // 标签显示在折线点的上方
			color: '#fff',  // 标签颜色，白色在深色背景下可读性高
			fontSize: 6,
			offset: [-5, 0]
		},
		data: [60, 100, 800, 498, 456, 740, , , , , , ,]
	},
	{
		name: "负荷开关",
		type: "line",
		smooth: true,
		lineStyle: {
			normal: {
				color: "#8d4bbb",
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
						color: "#8d4bbb"
					},
					{
						offset: 0.8,
						color: "rgba(141, 75, 187, 0.1)"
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
			color: "#8d4bbb",
			borderColor: "#8d4bbb",
			//borderColor: "rgba(221, 220, 107, .1)",
			borderWidth: 3
		},
		// 开始不显示拐点， 鼠标经过显示
		showSymbol: true,
		label: {
			show: true,  // 显示数据标签
			position: 'top',  // 标签显示在折线点的上方
			color: '#fff',  // 标签颜色，白色在深色背景下可读性高
			fontSize: 6,
			offset: [-5, 0]
		},
		data: [2334, 3340, 1560, 3478, 2656, 2540, , , , , , ,]
	}
	]
};

var option1 = {
	tooltip: {
		trigger: 'axis'
	},
	legend: {
		data: ['已经生产', '计划生产'],
		textStyle: {
			color: ['#fff', '#fff'], // 图例文本颜色数组
			fontSize: 6
		},
		itemWidth: 6,  // 颜色块的宽度
		itemHeight: 6  // 颜色块的高度

	},
	grid: {
		top: '8%',  // 增大顶部空间，给图例留出更多位置
		left: '8%',
		right: '8%',
		bottom: '8%' // 根据需要调整底部空间
	},
	xAxis: [
		{
			type: 'category',
			axisLabel: {
				color: "#fff",
				fontSize: 6
			},
			data: ['周一', '周二', '周三', '周四', '周五', '周六', '周日'],
			axisPointer: {
				type: 'shadow'
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)"
				}
			}

		}
	],
	yAxis: [
		{
			type: 'value',
			name: '数量',
			min: 0,
			max: 80,
			interval: 10,
			axisLabel: {
				formatter: '{value} ',
				color: "#fff",
				fontSize: 6
			},
			axisLine: {
				show: true,
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			},
			axisTick: {
				show: false // 不显示刻度条
			},
			splitLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)"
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
				valueFormatter: function(value) {
					return value + ' 个';
				}
			},
			data: [
				11, 13, 45, , , ,
			],
			itemStyle: {
				color: "#F57474",
				barBorderRadius: 6
			},
			label: {
				show: true,
				position: 'top', // 标签位置，可选值包括：'top', 'insideTop', 'inside', 'insideBottom', 'bottom'
				color: '#F57474', // 标签颜色
				fontSize: 6 // 标签字体大小
			}
		},
		{
			name: '计划生产',
			type: 'bar',
			tooltip: {
				valueFormatter: function(value) {
					return value + ' 个';
				}
			},
			data: [
				44, 34, 65, , , ,
			],
			itemStyle: {
				color: "#9dced2",
				barBorderRadius: 6
			},
			label: {
				show: true,
				position: 'top', // 标签位置，可选值包括：'top', 'insideTop', 'inside', 'insideBottom', 'bottom'
				color: '#9dced2', // 标签颜色
				fontSize: 6 // 标签字体大小
			}
		}
	]
};


