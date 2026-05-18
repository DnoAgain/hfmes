window.onload = function init() {

	var myChart1 = echarts.init(document.querySelector(".mohe .chart"));
	myChart1.setOption(option1);
	window.addEventListener('resize', function() {
		myChart1.resize();
	})

	var myChart2 = echarts.init(document.querySelector(".jixie .chart"));
	myChart2.setOption(option2);
	window.addEventListener('resize', function() {
		myChart2.resize();
	})

	var myChart3 = echarts.init(document.querySelector(".naya .chart"));
	myChart3.setOption(option3);
	window.addEventListener('resize', function() {
		myChart3.resize();
	})


	var myChart4 = echarts.init(document.querySelector(".finally .chart"));
	myChart4.setOption(option4);
	window.addEventListener('resize', function() {
		myChart4.resize();
	})

}

option1 = {
	tooltip: {
		trigger: 'axis',
		axisPointer: {
			type: 'cross',
			crossStyle: {
				color: '#999'
			}
		}
	},

	legend: {
		data: ['合格率', '检验项'],
		textStyle: {
			color: ['#fff', '#fff'],
			fontSize: 6
		},
		itemWidth: 4,  // 颜色块的宽度
		itemHeight: 4  // 颜色块的高度
	},
	grid: {
		top: '10%',  // 增大顶部空间，给图例留出更多位置
		left: '10%',
		right: '10%',
		bottom: '12%' // 根据需要调整底部空间
	},
	xAxis: [
		{
			type: 'category',
			axisLabel: {
				color: "#fff",
				fontSize: 4
			},
			data: ['一', '二', '三', '四', '五', '六', '七'],
			axisPointer: {
				type: 'shadow'
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			}
		}
	],
	yAxis: [
		{
			type: 'value',
			name: '项',
			min: 0,
			max: 4000,
			interval: 400,
			axisLabel: {
				color: "#fff",
				fontSize: 5,
				formatter: '{value} '
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			},
			splitLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)"  // 修改网格线颜色
				}
			},
			nameTextStyle: {
				fontSize: 6,
				color: '#fff' // 标题颜色
			},
			nameGap: 5
		},
		{
			type: 'value',
			name: '合格率',
			min: 0,
			max: 100,
			interval: 10,
			axisLabel: {
				color: "#fff",
				fontSize: 5,
				formatter: '{value} %'
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			},
			splitLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)"  // 修改网格线颜色
				}
			},
			nameTextStyle: {
				fontSize: 6,
				color: '#fff' // 标题颜色
			},
			nameGap: 5
		}
	],
	series: [
		{
			name: '检验项',
			type: 'bar',
			data: [730, 640, 980, 1200, 490, 872, 997],
			itemStyle: {
				color: '#FF7F50'  // 设置柱状图的颜色，可以替换为你想要的颜色
			},
			label: {
				show: true,  // 显示数据标签
				position: 'top',  // 标签显示在柱状图上方
				color: '#fff',  // 标签颜色，白色可以在深色背景下清晰显示
				fontSize: 5  // 标签字体大小
			}
		},
		{
			name: '合格率',
			type: 'line',
			yAxisIndex: 1,
			data: [95, 98, 90, 98, 97, 95, 89],
			lineStyle: {
				color: '#3de1ad'  // 设置折线图的颜色，可以替换为你想要的颜色
			},
			itemStyle: {
				color: '#1bd1a5'
			},
			label: {
				show: true,  // 显示数据标签
				position: 'bottom',  // 标签显示在折线点的上方
				color: '#fff',  // 标签颜色，白色在深色背景下可读性高
				fontSize: 6,
				offset: [5, 0]
			}


		}
	]
};

option2 = {
	tooltip: {
		trigger: 'axis',
		axisPointer: {
			type: 'cross',
			crossStyle: {
				color: '#999'
			}
		}
	},

	legend: {
		data: ['合格率', '检验项'],
		textStyle: {
			color: ['#fff', '#fff'],
			fontSize: 6
		},
		itemWidth: 4,  // 颜色块的宽度
		itemHeight: 4  // 颜色块的高度
	},
	grid: {
		top: '10%',  // 增大顶部空间，给图例留出更多位置
		left: '10%',
		right: '10%',
		bottom: '12%' // 根据需要调整底部空间
	},
	xAxis: [
		{
			type: 'category',
			axisLabel: {
				color: "#fff",
				fontSize: 4
			},
			data: ['一', '二', '三', '四', '五', '六', '七'],
			axisPointer: {
				type: 'shadow'
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			}
		}
	],
	yAxis: [
		{
			type: 'value',
			name: '项',
			min: 0,
			max: 4000,
			interval: 400,
			axisLabel: {
				color: "#fff",
				fontSize: 5,
				formatter: '{value} '
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			},
			splitLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)"  // 修改网格线颜色
				}
			},
			nameTextStyle: {
				fontSize: 6,
				color: '#fff' // 标题颜色
			},
			nameGap: 5
		},
		{
			type: 'value',
			name: '合格率',
			min: 0,
			max: 100,
			interval: 10,
			axisLabel: {
				color: "#fff",
				fontSize: 5,
				formatter: '{value} %'
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			},
			splitLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)"  // 修改网格线颜色
				}
			},
			nameTextStyle: {
				fontSize: 6,
				color: '#fff' // 标题颜色
			},
			nameGap: 5
		}
	],
	series: [
		{
			name: '检验项',
			type: 'bar',
			data: [730, 640, 980, 1200, 490, 872, 997],
			itemStyle: {
				color: '#FF7F50'  // 设置柱状图的颜色，可以替换为你想要的颜色
			},
			label: {
				show: true,  // 显示数据标签
				position: 'top',  // 标签显示在柱状图上方
				color: '#fff',  // 标签颜色，白色可以在深色背景下清晰显示
				fontSize: 5  // 标签字体大小
			}
		},
		{
			name: '合格率',
			type: 'line',
			yAxisIndex: 1,
			data: ["", 98, 90, 98, 97, 95, 89],
			lineStyle: {
				color: '#3de1ad'  // 设置折线图的颜色，可以替换为你想要的颜色
			},
			itemStyle: {
				color: '#1bd1a5'
			},
			label: {
				show: true,  // 显示数据标签
				position: 'bottom',  // 标签显示在折线点的上方
				color: '#fff',  // 标签颜色，白色在深色背景下可读性高
				fontSize: 6,
				offset: [5, 0]
			}


		}
	]
};

option3 = {
	tooltip: {
		trigger: 'axis',
		axisPointer: {
			type: 'cross',
			crossStyle: {
				color: '#999'
			}
		}
	},

	legend: {
		data: ['合格率', '检验项'],
		textStyle: {
			color: ['#fff', '#fff'],
			fontSize: 6
		},
		itemWidth: 4,  // 颜色块的宽度
		itemHeight: 4  // 颜色块的高度
	},
	grid: {
		top: '10%',  // 增大顶部空间，给图例留出更多位置
		left: '10%',
		right: '10%',
		bottom: '12%' // 根据需要调整底部空间
	},
	xAxis: [
		{
			type: 'category',
			axisLabel: {
				color: "#fff",
				fontSize: 4
			},
			data: ['一', '二', '三', '四', '五', '六', '七', '八', '九', '十', '十一', '十二'],
			axisPointer: {
				type: 'shadow'
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			}
		}
	],
	yAxis: [
		{
			type: 'value',
			name: '项',
			min: 0,
			max: 4000,
			interval: 400,
			axisLabel: {
				color: "#fff",
				fontSize: 5,
				formatter: '{value} '
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			},
			splitLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)"  // 修改网格线颜色
				}
			},
			nameTextStyle: {
				fontSize: 6,
				color: '#fff' // 标题颜色
			},
			nameGap: 5
		},
		{
			type: 'value',
			name: '合格率',
			min: 0,
			max: 100,
			interval: 10,
			axisLabel: {
				color: "#fff",
				fontSize: 5,
				formatter: '{value} %'
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			},
			splitLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)"  // 修改网格线颜色
				}
			},
			nameTextStyle: {
				fontSize: 6,
				color: '#fff' // 标题颜色
			},
			nameGap: 5
		}
	],
	series: [
		{
			name: '检验项',
			type: 'bar',
			data: [730, 640, 980, 1200, 490, 872, 997, 996, 1212, 1323],
			itemStyle: {
				color: '#FF7F50'  // 设置柱状图的颜色，可以替换为你想要的颜色
			},
			label: {
				show: true,  // 显示数据标签
				position: 'top',  // 标签显示在柱状图上方
				color: '#fff',  // 标签颜色，白色可以在深色背景下清晰显示
				fontSize: 5  // 标签字体大小
			}
		},
		{
			name: '合格率',
			type: 'line',
			yAxisIndex: 1,
			data: [95, 98, 90, 98, 97, 95, 89, 91, 99, 100],
			lineStyle: {
				color: '#3de1ad'  // 设置折线图的颜色，可以替换为你想要的颜色
			},
			itemStyle: {
				color: '#1bd1a5'
			},
			label: {
				show: true,  // 显示数据标签
				position: 'bottom',  // 标签显示在折线点的上方
				color: '#fff',  // 标签颜色，白色在深色背景下可读性高
				fontSize: 6,
				offset: [5, 0]
			}


		}
	]
};


option4 = {
	tooltip: {
		trigger: 'axis',
		axisPointer: {
			type: 'cross',
			crossStyle: {
				color: '#999'
			}
		}
	},

	legend: {
		data: ['合格率', '检验项'],
		textStyle: {
			color: ['#fff', '#fff'],
			fontSize: 6
		},
		itemWidth: 4,  // 颜色块的宽度
		itemHeight: 4  // 颜色块的高度
	},
	grid: {
		top: '10%',  // 增大顶部空间，给图例留出更多位置
		left: '10%',
		right: '10%',
		bottom: '12%' // 根据需要调整底部空间
	},
	xAxis: [
		{
			type: 'category',
			axisLabel: {
				color: "#fff",
				fontSize: 4
			},
			data: ['一', '二', '三', '四', '五', '六', '七', '八', '九', '十', '十一', '十二'],
			axisPointer: {
				type: 'shadow'
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			}
		}
	],
	yAxis: [
		{
			type: 'value',
			name: '项',
			min: 0,
			max: 4000,
			interval: 400,
			axisLabel: {
				color: "#fff",
				fontSize: 5,
				formatter: '{value} '
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			},
			splitLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)"  // 修改网格线颜色
				}
			},
			nameTextStyle: {
				fontSize: 6,
				color: '#fff' // 标题颜色
			},
			nameGap: 5
		},
		{
			type: 'value',
			name: '合格率',
			min: 0,
			max: 100,
			interval: 10,
			axisLabel: {
				color: "#fff",
				fontSize: 5,
				formatter: '{value} %'
			},
			axisLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)",
					with: 5
				}
			},
			splitLine: {
				lineStyle: {
					color: "rgba(255,255,255,.1)"  // 修改网格线颜色
				}
			},
			nameTextStyle: {
				fontSize: 6,
				color: '#fff' // 标题颜色
			},
			nameGap: 5
		}
	],
	series: [
		{
			name: '检验项',
			type: 'bar',
			data: [730, 640, 980, 1200, 490, 872, 997, 996, 1212, 1323],
			itemStyle: {
				color: '#FF7F50'  // 设置柱状图的颜色，可以替换为你想要的颜色
			},
			label: {
				show: true,  // 显示数据标签
				position: 'top',  // 标签显示在柱状图上方
				color: '#fff',  // 标签颜色，白色可以在深色背景下清晰显示
				fontSize: 5  // 标签字体大小
			}
		},
		{
			name: '合格率',
			type: 'line',
			yAxisIndex: 1,
			data: [95, 98, 90, 98, 97, 95, 89, 91, 99, 100],
			lineStyle: {
				color: '#3de1ad'  // 设置折线图的颜色，可以替换为你想要的颜色
			},
			itemStyle: {
				color: '#1bd1a5'
			},
			label: {
				show: true,  // 显示数据标签
				position: 'bottom',  // 标签显示在折线点的上方
				color: '#fff',  // 标签颜色，白色在深色背景下可读性高
				fontSize: 6,
				offset: [5, 0]
			}


		}
	]
};

