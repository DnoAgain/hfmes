
window.onload = function init() {
   chart = echarts.init(document.getElementById('PolarGauge'));//初始化chart容器
   
   chart.setOption(option);
   chart2 = echarts.init(document.getElementById("middle-echart"),'customed');
   chart2.setOption(option2);
   
  // chart3 = echarts.init(document.getElementById('low_right'));
 //  chart3.setOption(option3);
  // chart4 = echarts.init(document.getElementById('qc_1'));
  // chart4.setOption(option4);
   
   chart4 = echarts.init(document.getElementById('qc_1'));
   chart4.setOption(qcoption1);
   
   chart5 = echarts.init(document.getElementById('qc_2'));
   chart5.setOption(qcoption2);
  
   /*console.log(data.value);
   console.log(data.name);
   console.log(aguge_value);
   console.log(aguge);*/
}

option = {
	title : {  ////仪表盘标题
			show:true,
			text: '计划完成率',
			textStyle:{
				color: '#ffffff',
				fontStyle: 'normal',
				fontWeight: 'normal',
				fontFamily: 'sans-serif',
				fontSize:20
			},
			offsetCenter:[100, '-40%'],
			x:'center',
			bottom:0,
			lineHeight:10},
   tooltip: {
       formatter: '{a} <br/>{b} : {c}%'
    	   },
    series: [
        {
            name: '完成率',
            type: 'gauge',
            detail: {formatter: '{value}%',
			textStyle:{
					fontSize: 25,  // 最下面显示百分比的大小
					color:"#55ffff",  // 颜色
			             }
			},
			title : {               //设置仪表盘中间显示文字样式
                textStyle: {       // 其余属性默认使用全局文本样式，详见TEXTSTYLE
                    fontWeight: 'normal',
                    fontSize: 15,
                    fontStyle: 'normal',
                    color:"white"
                }
            },
            
			data: [],
			radius:'80%',
			startAngle:220,  // 仪表盘起始角度。圆心 正右手侧为0度，正上方为90度，正左手侧为180度。
			endAngle:-40,	// 结束角度
			axisLine: {      //仪表盘轴线相关配置
						show: true,  // 是否显示仪表盘轴线。
						lineStyle: {
 							color: [
								[1,new echarts.graphic.LinearGradient(0, 0, 1, 0, [
								  {
									offset: 0.1,
									color: "#f8007c"
								  },
								  {
									offset: 0.7,
									color: "#ffff00"
								  },
								  {
									offset: 1,
									color: "#00ff00"
								  }
								])
							  ]
							],// 颜色分段
							width:13, //轴线宽度。
							/* shadowColor: 'rgba(0, 0, 0, 0.5)',
							shadowBlur: 10  ,
							shadowOffsetX:10,  //阴影偏移方向  X   Y
							 shadowOffsetY 10:,*///设置隐形，不是很懂
							opacity:0.9,  // 图形透明度。支持从 0 到 1 的数字，为 0 时不绘制该图形。
						},
					},
			splitLine:{
				show:false,
				length:10,  // 刻度线长度
				lineStyle:{
					//color:,
					//width:10,   刻度线宽度
					type:'dotted',// 刻度线的样式，虚实 可选值'solid''dashed''dotted'
					
				}
				
			},
			axisTick:{   //刻度相关设置
				show:true,   //是否显示刻度
				splitNumber:3,  // 分割刻度 1 就 
				lineStyle:{
					color: {
					    type: 'linear',
					    x: 0,
					    y: 0,
					    x2: 0,
					    y2: 1,
					    colorStops: [{
					        offset: 0, color: '#ffffff' // 0% 处的颜色
					    }, {
					        offset: 1, color: '#ffffff' // 100% 处的颜色
					    }],
					    global: false // 缺省为 false
					}
				}
			},
			axisLabel:{   //刻度标签  
				show:true,  	//是否显示刻度标签
				distance:5, 	//刻度与刻度标签的距离
				/*formatter: '{value}%',   //刻度标签的内容格式器，支持字符串模板和回调函数两种形式。 示例:
				// 使用函数模板，函数参数分别为刻度数值
				formatter: function (value) {
				    return value + '%';
				}*/
				color: '#ffffff',//文字颜色
				fontSize : 11, 	//文字大小
				fontStyle:'italic',//文字风格 'normal'	'italic'	'oblique'
				//还有很多设置大多是标签文字的风格设置。
			},
			pointer:{  	//仪表盘指针
				show:true,
				length : '80%', //指针长度， 可以设置半径百分比
				width :5,   // 指针宽度 
				itemStyle:{   // 仪表盘指针样式
					color:[[0.7, '#f8007c'], [0.9, '#ffff00'], [1, '#00ff00']],  // 区间颜色，指针指到哪里哪里变色
					
				}
			},
				
			
        },
		
    ]
    	   };
option2 = {
            title: {
                text: '月产量一览',
                left:'30px',
                textStyle: {    
                color: "#ffffff",
                fontSize: 17,   
                }
            },
            tooltip: {
                 trigger: "axis", 
				  // 绝对位置，相对于容器左侧 10px, 上侧 10 px
				    //position: [10, 10],
				    // 相对位置，放置在容器正中间
				    position: ['50%', '50%'],
					position:function (point, params, dom, rect, size) {
					// 固定在顶部
					return [point[0], '10%'];
  }
            },
            legend: {
				type:'scroll',
                itemWidth:20,  
                itemHeight:20,  
                data:['计划产量','实际产量'],
				textStyle:{
					color:'#ffffff',
				}
            },
            xAxis: {
                data: ["一月","二月","三月","四月","五月","六月","七月","八月","九月","十月","十一月","十二月"],
                splitLine:{
                    show:false,
                },
				axisLabel: {
					interval:0,
					show: true,
					textStyle: {
						color: '#fff'
					}
				},
				axisLine:{
					lineStyle:{
						type:'solid',
						color:'#ffffff',
					}
					
				},
				axisTick:{  // 刻度
					show:false,
					
				}
            },
            yAxis: {
				type:'value',
				name:'单元',
				min:0,
				max:3000,
				minInterval: 500,
	            interval:500,
	            
                 splitLine:{
                    show:false,
                },
				axisLabel : {
					formatter: '{value}',
					textStyle: {
						color: '#fff'
					}
				},
				axisLine:{
					color:'#ffffff',
					lineStyle:{
						type:'solid',
						color:'#ffffff',
					}
				},
				axisTick:{
					show:true,
					lineStyle:{
						color:'#ffffff'
						
					}
					
					
				}
				

            },
            series: [{
                name: '计划产量',
                type: 'bar',
                //stack:'使用情况',
				//detail: {formatter: '{value}台',
                data: [120, 160, 250, 150, 220, 310,300,250,160,140,160,180],
                itemStyle:{
                     normal:{
						color:"#3195cc",
						label:{
							show:true,
							position:'top',
							textStyle:{
								color:'#ffffff',
								fontSize:10,
								
							}
						}
					 
					 
					 },
                },
				//silent: true,
				barWidth: 20,//柱宽
				barGap: '-100%', //柱间距
				barCategoryGap:'50%	',  
				 
            },{
                name: '实际产量',
                type: 'bar',
				//detail: {formatter: '{value}台',
				data: [110, 150, 250, 100, 200, 300,200,150,154,135,154,160],
                itemStyle:{
                     normal:{
						 color:"#0055ff",
						 label:{
							 show:true,
							 position:'middle',
							 textStyle:{
							 	color:'#ffffff',
							 	fontSize:10,
							 }
						 }
						 },
                },
				//silent: true,
				barWidth: 20,
				barGap: '-100%',
				barCategoryGap:'20%',
            }]
}
option3 = {
	color:["#ffff00","#ff0000","#00ff00"],
    tooltip: {
        trigger: 'item',
        formatter: '{a} <br/>{b}: {c} ({d}%)'
    },
    legend: {
        orient: 'horizontal',
        //left: 10,
		bottom:-5,
		
        data: ['新上线', '在线上', '已下线'],
		textStyle:{
			color:["#ffff00","#ff0000","#00ff00"],
			
		}
        
    },
    series: [
        {
            name: '产品',
            type: 'pie',
            selectedMode: 'single',
            radius: [0, '30%'],
			

            label: {
				show:false,			//中间饼图内的文字是否显示
                position: 'inner'    
            },
            labelLine: {
				
                show: true
            },
            data: [
                {value: 0, name: '新上线'},
                {value: 0, name: '在线上'},
                {value: 0, name: '已下线'}
            ]
        },
        {
            name: '产品',
            type: 'pie',
            radius: ['50%', '65%'],
            label: {
                rich: {
                    a: {
                        color: '#55aaff',
                        lineHeight: 10,
                        align: 'center'
                    },
                    // abg: {
                    //     backgroundColor: '#333',
                    //     width: '100%',
                    //     align: 'right',
                    //     height: 22,
                    //     borderRadius: [4, 4, 0, 0]
                    // },
                    hr: {
                        borderColor: '#aaa',
                        width: '100%',
                        borderWidth: 0.5,
                        height: 0
                    },
                    b: {
                        fontSize: 16,
                        lineHeight: 33
                    },
                    per: {
                        color: '#eee',
                        backgroundColor: '#334455',
                        padding: [2, 4],
                        borderRadius: 2
                    }
                }
            },
            data: [
                {value: 0, name: '新上线'},
                {value: 0, name: '在线上'},
                {value: 0, name: '已下线'}
                
            ]
        }
    ]
};
option4 = {
		
        title: {
			show:false,
            text:"完成率",
            top:'3%',
            left:'1%',
            textStyle:{
                color: '#333',
                fontStyle: 'normal',
                fontWeight: 'normal',
                fontFamily: 'sans-serif',
                fontSize: 16,
            }
        },
        series: [{
			right:10,
			clockwise:false,
            name: '来源',
            type: 'pie',
            radius: ['60%', '75%'],
            avoidLabelOverlap: false,
            hoverAnimation:false,
            label: {
                normal: {
                    show: false,
                    position: 'center',
                    textStyle: {
                        fontSize: 15,
                        fontWeight: 'bold'
                    },
                    formatter:'{b}\n{c}%'
                }
            },
            data: [{
                    value: 80,
                    name: "一次合格率",
                    label:{
						//color:"#00ffff",
                        normal:{
                            show:true,
							color:"#ffaa00" 
                        },
                    },
					itemStyle: {
					                    normal: {//颜色渐变
					                        color: new echarts.graphic.LinearGradient(
					                            0, 0, 0, 1,
					                            [
					                                {offset: 0, color: '#55aaff'},
					                                {offset: 0.7, color: '#00ff00'},
					                                {offset: 1, color: '#ffff00'}
					                            ]
					                        )
					                    }
					                }
                 },
                {
                    value: 20,
                    name: '',
					itemStyle:{
						normal:{
							color:"#00000000"
						}
						
						
					}
                }
            ]
        }]
  };


qcoption1 = {
        title: {
            text: '磨合合格率',
            left:'30px',
            textStyle: {    
            color: "#ffffff",
            fontSize: 13,   
            }
        },
        tooltip: {
             trigger: "axis", 
			  // 绝对位置，相对于容器左侧 10px, 上侧 10 px
			    //position: [10, 10],
			    // 相对位置，放置在容器正中间
			    position: ['50%', '50%'],
				position:function (point, params, dom, rect, size) {
				// 固定在顶部
				return [point[0], '10%'];
}
        },
        legend: {
			 
            data:['合格率'],
            textStyle: {
				color: '#fff'
			}
			
        },
        xAxis: {
            data: ["1","2","3","4","5","6","7","8","9","10","11","12"],
            type:"category",
            splitLine:{
                show:false,
            },
			axisLabel: {
				interval:0,
				show: true,
				textStyle: {
					color: '#fff'
				}
			},
			axisLine:{
				lineStyle:{
					type:'solid',
					color:'#ffffff',
				}
				
			},
			axisTick:{  // 刻度
				show:false,
				
			}
        },
        yAxis: {
			type:'value',
			name:'%',
			min:0,
			max:100,
			minInterval: 0,
            interval:20,
            
             splitLine:{
                show:false,
            },
			axisLabel : {
				formatter: '{value}',
				textStyle: {
					color: '#fff'
				}
			},
			axisLine:{
				color:'#ffffff',
				lineStyle:{
					type:'solid',
					color:'#ffffff',
				}
			},
			axisTick:{
				show:true,
				lineStyle:{
					color:'#ffffff'
					
				}
				
				
			}
			

        },
        series: [{
            name: '合格率',
            type: 'line',
            //stack:'使用情况',
			//detail: {formatter: '{value}台',
            data: [0, 0, 0, 0, 0, 0,0,0,0,0,0,0],
            itemStyle:{
                 normal:{
					color:"#3195cc",
					label:{
						show:true,
						position:'top',
						textStyle:{
							color:'#ffffff',
							fontSize:10,
							
						}
					}
				 
				 
				 },
            }
			
			 
        }]
}

qcoption2 = {
        title: {
            text: '氦检合格率',
            left:'30px',
            textStyle: {    
            color: "#ffffff",
            fontSize: 13,   
            }
        },
        tooltip: {
             trigger: "axis", 
			  // 绝对位置，相对于容器左侧 10px, 上侧 10 px
			    //position: [10, 10],
			    // 相对位置，放置在容器正中间
			    position: ['50%', '50%'],
				position:function (point, params, dom, rect, size) {
				// 固定在顶部
				return [point[0], '10%'];
}
        },
        legend: {
			 
            data:['合格率'],
            textStyle: {
				color: '#fff'
			}
			
        },
        xAxis: {
            data: ["1","2","3","4","5","6","7","8","9","10","11","12"],
            type:"category",
            splitLine:{
                show:false,
            },
			axisLabel: {
				interval:0,
				show: true,
				textStyle: {
					color: '#fff'
				}
			},
			axisLine:{
				lineStyle:{
					type:'solid',
					color:'#ffffff',
				}
				
			},
			axisTick:{  // 刻度
				show:false,
				
			}
        },
        yAxis: {
			type:'value',
			name:'%',
			min:0,
			max:100,
			minInterval: 0,
            interval:20,
            
             splitLine:{
                show:false,
            },
			axisLabel : {
				formatter: '{value}',
				textStyle: {
					color: '#fff'
				}
			},
			axisLine:{
				color:'#ffffff',
				lineStyle:{
					type:'solid',
					color:'#ffffff',
				}
			},
			axisTick:{
				show:true,
				lineStyle:{
					color:'#ffffff'
					
				}
				
				
			}
			

        },
        series: [{
            name: '合格率',
            type: 'line',
            //stack:'使用情况',
			//detail: {formatter: '{value}台',
            data: [0, 0, 0, 0, 0, 0,0,0,0,0,0,0],
            itemStyle:{
                 normal:{
					color:"#3195cc",
					label:{
						show:true,
						position:'top',
						textStyle:{
							color:'#ffffff',
							fontSize:10,
							
						}
					}
				 
				 
				 },
            }
			
			 
        }]
}
 
