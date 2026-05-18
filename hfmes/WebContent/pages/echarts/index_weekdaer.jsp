<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>宏发</title>
<link rel="stylesheet" href="<%=request.getContextPath()%>/pages/echarts/css/index.css">

<style>
/* 外部进度条容器 */
.progress-bar {
	height: 20px;
	background-color: #e0e0e0; /* 背景灰色 */
	border-radius: 20px; /* 外部容器的圆角半径 */
	position: relative;
	overflow: hidden; /* 确保超出圆角的内容隐藏 */
	display: flex; /* 使用 flex 布局 */
	align-items: center; /* 垂直居中 */
	justify-content: center; /* 水平居中 */
}

/* 内部填充条 */
.progress-fill {
	height: 100%;
	background-color: #5dc9d1; /* 填充条颜色 */
	border-radius: 20px; /* 圆角 */
	position: absolute;
	top: 0;
	left: 0;
	z-index: 1; /* 保证填充条在文本后面 */
}

.progress-text {
	position: relative; /* 文本相对于进度条容器定位 */
	color: #fff; /* 白色字体 */
	font-weight: bold; /* 加粗字体 */
	z-index: 10; /* 确保文本显示在填充条上方 */
	pointer-events: none; /* 禁用鼠标事件 */
}
</style>
</head>
<body>
	<header>
		<h1>智能产线看板</h1>
		<div class="showTime"></div>
		<div class="logo">
			<%-- <img src="<%=request.getContextPath()%>/pages/echarts/images/ximenzi.png" alt="logo"> --%>
		</div>
		<div class="fulllook" id="topFullScreenTxt" onclick="validateFullScreen()">全屏显示</div>
	</header>
	<section class="mainbox">
		
		<div class="colum">
			<div class="panel">
				<!-- <h2>当月抽屉合格率</h2>
                    <div class="chart"></div> -->
				<h2>今日产线信息汇总</h2>
				<div class="productsum">
					<div class="no1">
						<ul>
							<li>安全生产天数</li>
							
						</ul>
					</div>
					<div class="no2">
						<ul>
							<li id="securityday"></li>
							
						</ul>
					</div>
				</div>
				
				<div class="productsum">
					<div class="no1">
						<ul>
							<li>人员应到</li>
							<li>人员实到</li>
						</ul>
					</div>
					<div class="no2">
						<ul>
							<li id="peopleneed"></li>
							<li id="peopleactual"></li>
						</ul>
					</div>
				</div>

				<div class="panel-footer"></div>
			</div>
			<div class="panel line">
				<h2>质检合格率</h2>
				<div class="chart"></div>
				<div class="panel-footer"></div>
			</div>
			<div class="panel pie">
				<h2>今日质检完成率</h2>
				<div class="chart"></div>
				<div class="panel-footer"></div>
			</div>
		</div>
		<div class="colum">
			<div class="no">
				<h2>生产数据统计</h2>
				<div class="chartproduce"></div>
			</div>
			<div class="maintable">
				<h2>本周生产数据</h2>
				<div class="stationtable-container">
					<table id="stationTable">
						<thead>
							<tr>
								<th>No.</th>
								<th>生产工单</th>
								<th>合同编号</th>
								<th>客户名称</th>
								<th>计划数</th>
								<th>完成数</th>
								<th>完工比例</th>
							</tr>
						</thead>

					</table>
				</div>

				<div class="maintable-footer"></div>
			</div>
		</div>
		<div class="colum">
			<div class="panel bar2">
				<!-- <h2>今日工序平均效率</h2> -->
				<h2>当日产线订单完成情况</h2>
				<div class="monthproductbox">
					<!-- <div class="chart0">
						<h3>已完成</h3>
						<h4 id="productCompleteMonthLabel"></h4>
					</div> -->
					<div class="chart0">
						<div class="chart" id="chanxianChart"></div>
					</div>
					<!-- <div class="chart0">
						<h3>待完成</h3>
						<h4 id="productTocompleteMonthLabel"></h4>
					</div> -->
				</div>
				<!-- <div class="chart"></div> -->
				<div class="panel-footer"></div>
			</div>
			<div class="panel bar">
				<h2>当日工单完成率</h2>
				<div class="chart" id="planCompleteChart"></div>
				<!-- <h2>今日产量数量汇总</h2>
                    <div class="productsum">
                        <div class="no1">
                          <ul>
                            <li>今日上线产品数</li>
                            <li>今日下线产品数</li>
                            <li>在线产品数</li>
                            <li>在线托盘数</li>
                          </ul>
                        </div>
                        <div class="no2">
                          <ul>
                            <li id="productStart">0</li>
                            <li id="productComplete">0</li>
                            <li id="onlineProduct">0</li>
                            <li id="onlinePlatform">0</li>
                          </ul>
                        </div>
                    </div> -->
				<div class="panel-footer"></div>
			</div>
			<div class="panel pao">
				<!-- <h2>今日关注人员</h2> -->
				<!-- <div class="chart"></div> -->
				<h2>工序状态</h2>
				<div class="chart"></div>
				<div class="panel-footer"></div>
			</div>
		</div>
	</section>

	<script type="text/javascript" src="<%=request.getContextPath()%>/pages/echarts/js/flexible.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/pages/echarts/js/echarts.min.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/pages/echarts/js/jquery.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/pages/echarts/js/echarts-liquidfill.min.js"></script>
</body>


<script>
var t = null;
t = setTimeout(time, 1000); //开始运行
function time() {
    clearTimeout(t); //清除定时器
    dt = new Date();
    var y = dt.getFullYear();
    var mt = dt.getMonth() + 1;
    var day = dt.getDate();
    var h = dt.getHours(); //获取时
    var m = dt.getMinutes(); //获取分
    var s = dt.getSeconds(); //获取秒
    document.querySelector(".showTime").innerHTML =
    
    y +
    "年" +
    mt +
    "月" +
    day +
    "日-" +
    h +
    "时" +
    m +
    "分" +
    s +
    "秒";
    t = setTimeout(time, 1000); //设定定时器，循环运行
}
</script>
<script>
			
var topFullScreen=false;


function validateFullScreen(){
if(topFullScreen){
    exitFullscreen();
    $("#topFullScreenTxt").text("全屏显示");
    topFullScreen=false;
}else{
    
    setTOPFullScreen();
    $("#topFullScreenTxt").text("退出全屏");
    topFullScreen=true;
}
}
function setTOPFullScreen(){
var docElm = document.documentElement;
//W3C  
if (docElm.requestFullscreen) {  
    docElm.requestFullscreen();  
}
//FireFox  
else if (docElm.mozRequestFullScreen) {  
    docElm.mozRequestFullScreen();  
}
//Chrome等  
else if (docElm.webkitRequestFullScreen) {  
    docElm.webkitRequestFullScreen();  
}
//IE11
else if (elem.msRequestFullscreen) {
    elem.msRequestFullscreen();
}
}
function exitFullscreen(){
if (document.exitFullscreen) {  
    document.exitFullscreen();  
}  
else if (document.mozCancelFullScreen) {  
    document.mozCancelFullScreen();  
}  
else if (document.webkitCancelFullScreen) {  
    document.webkitCancelFullScreen();  
}
else if (document.msExitFullscreen) {
        document.msExitFullscreen();
}
}
</script>

<script>
//初始化表格并获取数据
var productlist;
var productlistOld=[];

// Add a global flag
var dataLoaded = false;

// Add unified getData function similar to sjsy pattern
function getData(){
    var formdata = new FormData();
    			var actionUrl = "<%=request.getContextPath()%>/demo/getDashboardData.tv";
    console.log("=== 开始请求数据 ===");
    console.log("请求URL:", actionUrl);

    jQuery.ajax({
        type: "POST",
        url: actionUrl,  
        data: formdata,
        dataType: "json",
        cache: false,  
        processData: false,
        contentType: false,  
        error: function(xhr, status, error) {
            console.error("Ajax请求失败:", {
                status: status,
                error: error,
                response: xhr.responseText
            });
            showMessage("请求失败：" + error);
        },
        success: function(data) {
            console.log("收到原始响应数据:", data);
            console.log("响应数据类型:", typeof data);
            console.log("响应数据长度:", data ? data.length : 0);
            
            try {
                // 如果data已经是对象，不需要再次解析
                if (typeof data === 'string') {
                    console.log("尝试解析JSON字符串");
            data = JSON.parse(data);
                }
                console.log("解析后的数据:", data);
                
                if(data.resultCode.localeCompare("success")!=0){
                    console.error("业务逻辑错误:", data);
                    showMessage("取数据不成功：" + (data.message || "未知错误"));
                }else{
                    console.log("数据获取成功，准备显示");
                    if (data.simpleObject) {
                        displayData(data.simpleObject);
                    } else {
                        console.error("数据缺少simpleObject字段");
                        showMessage("数据格式不完整");
                    }
                }  
            } catch (e) {
                console.error("JSON解析错误:", e);
                console.error("无效的JSON数据:", data);
                showMessage("数据格式错误！");
            }
        }
    });
}

// Add showMessage function similar to sjsy
function showMessage(message, type) {
    console.log(type + ": " + message);
    alert(message);
}

// 刷新表格内容
function refreshProductTable(list) {
    if (!list || list.length === 0){
    		
     	return; // 确保 list 不为空
    } 
   
    
    const tbody = $("#stationTable");
   
    const stationTableBody = $("#stationTable tbody");
    stationTableBody.find("tr").each(function() {
    	//console.log(this);
        const rowSn = $(this).data("productsn");
        
        //console.log("product is" + rowSn);
        // 如果旧表格的某一行的 macaddr 不在新列表中，删除这行
        if (!list.some(product => String(product.code) === String(rowSn))) {
        	 console.log("remove sn is " + rowSn + " (not in new list)");
            $(this).remove(); // 移除该行
        }
    }); 
    
    let serialNumber = 1;
    
    list.forEach((product, index) => {
    	//const existingRow = tbody.find("tr[data-productsn=' " + product.code + " ']");
    	const selector = "tr[data-productsn='" + product.code + "']";
    	console.log("当前查找的选择器:", selector);
    	console.log("当前 product.code 的值:", product.code);

    	const existingRow = tbody.find(selector);
    	console.log("匹配到的元素:", existingRow);
    	const sn =  product.code;
        const wbs =  product.wbs;
        const customerName = product.nameCn;
        const comQty = product.completeQty;
        const pQty = product.planQty;
        const ratio = !isNaN(product.completeQty) && !isNaN(product.planQty) && product.planQty !== 0 
        ? (product.completeQty / product.planQty) * 100 
        : 0;

        console.log("completeQty:", product.completeQty);
        console.log("planQty:", product.planQty);
        console.log("ratio:", ratio.toFixed(1));
        // 如果找不到该行或者该行数据发生变化，则更新该行
        if (existingRow.length === 0) {
            // 如果该行不存在，直接添加新行
            console.log("add new row" + product.code);
            var newRow = "<tr data-productsn='" + product.code + "'>" +
            				"<td>" + serialNumber + "</td>" +
            				"<td>" + sn + "</td>" +
   						 	"<td>" + wbs + "</td>" +
    							"<td>" + customerName + "</td>" +
    							"<td>" + pQty + "</td>" +
    							"<td>" + comQty + "</td>" +
    							 "<td>" +
    						        "<div class='progress-bar'>" +
    						            "<div class='progress-fill' style='width: " + ratio + "%;'></div>" +
    						            "<span class='progress-text'>" + ratio.toFixed(1) + "%</span>" +
    						        "</div>" +
    						    "</td>" +
							"</tr>";
            tbody.append(newRow);
        } else {
            // 如果该行存在，检查数据是否变化
            const existingData = existingRow.data();
            if (existingData.wbs !== wbs || existingData.nameCn !== customerName || existingData.completeQty !== comQty || existingData.planQty !== pQty) {
                // 如果数据有变化，则更新该行
                existingRow.find("td:nth-child(2)").text(sn);
            	existingRow.find("td:nth-child(3)").text(wbs);
                existingRow.find("td:nth-child(4)").text(customerName);
                existingRow.find("td:nth-child(5)").text(pQty);
                existingRow.find("td:nth-child(6)").text(comQty);
                existingRow.find("td:nth-child(7) .progress-fill").css("width", ratio + "%");
                existingRow.find("td:nth-child(7) .progress-text").text(ratio.toFixed(1) + "%");
                existingRow.data({ wbs, customerName, pQty, comQty, ratio });
            }
        }
        tbody.find("tr[data-productsn='" + product.code + "']").find("td:nth-child(1)").text(serialNumber);
        serialNumber++; 
    });
    
    
}

// 自动滚动函数
function autoScrollTable() {
    const tbody = $("#stationTable tbody");
    const firstRow = tbody.find("tr").first(); // 获取第一行
    // 复制第一行并添加到末尾，然后移除第一行，形成滚动效果
    tbody.append(firstRow.clone());
    firstRow.remove();
}

// 每隔 3 秒自动滚动
setInterval(autoScrollTable, 3000);


</script>
<script type="text/javascript">
var slidint;
function newTimer() {
	console.log(echarts.version);
  	stopit();
    getData();  // Only call getData, no separate getWeekProducts
 	slidint = setTimeout(newTimer, 60000);
}
  
function stopit() {
  	clearTimeout(slidint);
}
// Update initialization
$(function(){
    console.log("=== 页面初始化 ===");
    getData();  // Initial load
    newTimer(); // Start timer
    console.log("初始化完成");
});
</script>

<script>
function displayData(data) {
    try {
        console.log("开始处理显示数据:", data);
        
        // Update static HTML elements
        if (data.securityday !== undefined) {
            $("#securityday").text(data.securityday);
            console.log("更新安全生产天数:", data.securityday);
        }
        if (data.peopleneed !== undefined) {
            $("#peopleneed").text(data.peopleneed);
            console.log("更新人员应到:", data.peopleneed);
        }
        if (data.peopleactual !== undefined) {
            $("#peopleactual").text(data.peopleactual);
            console.log("更新人员实到:", data.peopleactual);
        }
        
        // Update week products data
        if (data.weekProducts && Array.isArray(data.weekProducts)) {
            console.log("处理周数据，条数:", data.weekProducts.length);
            productlist = data.weekProducts;
            if (JSON.stringify(productlist) !== JSON.stringify(productlistOld)) {
                refreshProductTable(productlist);
                productlistOld = [...productlist];
            }
        } else {
            console.warn("周数据无效或不存在");
        }
        
        // Update monthly data
        if (data.monthDatasList && Array.isArray(data.monthDatasList)) {
            console.log("月度数据列表长度:", data.monthDatasList.length);
            console.log("月度数据内容:", data.monthDatasList);
            setMonthDatas(data.monthDatasList);
        } else {
            console.error("月度数据无效或不存在:", data.monthDatasList);
        }
        
        // Update quality data
        console.log("质检数据检查 - qcPassed:", data.qcPassed, "qcFailed:", data.qcFailed);
        if (typeof data.qcPassed !== 'undefined' && typeof data.qcFailed !== 'undefined') {
            console.log("调用setQuality，参数:", data.qcPassed, data.qcFailed);
            setQuality(data.qcPassed, data.qcFailed);
        } else {
            console.warn("质检数据不完整，跳过setQuality调用");
        }
        
        // Update quality inspections
        if (data.qcInspections && Array.isArray(data.qcInspections)) {
            console.log("质检关注项数据:", data.qcInspections);
            var qcInspections = data.qcInspections;
            if (qcInspections.length >= 5) {
                setQcinspections(
                    qcInspections[0].name, qcInspections[0].number,
                    qcInspections[1].name, qcInspections[1].number,
                    qcInspections[2].name, qcInspections[2].number,
                    qcInspections[3].name, qcInspections[3].number,
                    qcInspections[4].name, qcInspections[4].number
                );
            }
        }
        
        // Update device status
        if (data.deviceStatus) {
            console.log("设备状态数据:", data.deviceStatus);
            var device = data.deviceStatus;
            setDeviceDatas(device.total, device.working, device.idle, device.alarm);
        }
        
        // Update chanxian data
        if (data.chanxianPlanCompleteList && Array.isArray(data.chanxianPlanCompleteList)) {
            var chanxian = data.chanxianPlanCompleteList;
            if (chanxian.length >= 1) {
                setChanXianPlanCompleteDatas(
                    /* chanxian[0].plan, chanxian[1].plan, chanxian[2].plan, chanxian[3].plan, */
                    chanxian[0].plan, chanxian[0].complete
                    /* chanxian[0].complete, chanxian[1].complete, chanxian[2].complete, chanxian[3].complete */
                );
            }
        }
        
        // Update plan complete data
        if (data.planCompleteList && Array.isArray(data.planCompleteList)) {
            var planComplete = data.planCompleteList;
            if (planComplete.length >= 5) {
                setPlancompleteDatas(
                    planComplete[0].name, planComplete[0].value,
                    planComplete[1].name, planComplete[1].value,
                    planComplete[2].name, planComplete[2].value,
                    planComplete[3].name, planComplete[3].value,
                    planComplete[4].name, planComplete[4].value
                );
            }
        }
        
        console.log("数据显示处理完成");
    } catch (e) {
        console.error("显示数据处理错误:", e);
        showMessage("显示数据时发生错误", "error");
    }
}

</script>


<script>
    function setDeviceDatas(total,start,nomal,alarm){
        var myChart = echarts.init(document.querySelector(".pao .chart"));
        option = { 
        		title: {
                    text: total, // 动态设置总设备数
                    subtext: '工序数',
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
                            { value: start, name: '工作',itemStyle: { color: '#4caf50' } }, // 动态绑定工作设备数量
                            { value: nomal, name: '空闲',itemStyle: { color: '#ffc107' }  }, // 动态绑定空闲设备数量
                            { value: alarm, name: '故障',itemStyle: { color: '#f44336' } } // 动态绑定故障设备数量
                        ]
                    }
                ]		
	    };
        myChart.setOption(option);
    }

</script>


<script>
    function setPlancompleteDatas(plan1name,plan1complete,plan2name,plan2complete,plan3name,plan3complete,plan4name,plan4complete,plan5name,plan5complete){
        var myChart = echarts.init(document.querySelector("#planCompleteChart"));
        option = { 
        		dataset: {
        	        source: [
        	            ['product', 'nums'],
        	            [plan1name,plan1complete],
        	            [plan2name,plan2complete],
        	            [plan3name,plan3complete],
        	            [plan4name,plan4complete],
        	            [plan5name,plan5complete]
        	        ]
        	    },
        	    color: ['#d74e67', '#0092ff', '#eba954', '#21b6b9', '#60a900', '#01949b', ' #f17677','#eba954'],
        	    grid: {
        			left: '41%',  // 减少左边距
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
        						length: 5,    // 第一段线长度（默认较短）
        										length2:2,   // 第二段线长度（默认较长）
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
        	                        fontSize: 10,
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
        	                    position: [0, '-10'],
        	                    formatter: '{b}',
        	                    textStyle: {
        	                        fontSize: 8,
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
        myChart.setOption(option);
    }

</script>

<script>
    function setChanXianPlanCompleteDatas(qxplan, qxcomplete) {
  /*  function setChanXianPlanCompleteDatas(qxplan, duplan, ybplan, zzplan, qxcomplete, ducomplete, ybcomplete, zzcomplete) {
 */
    	var myColor = ['#5dc9d1', '#f44336', '#2196f3', '#ff9800'];
        var myChart = echarts.init(document.querySelector("#chanxianChart"));
/*         var planArr = [qxplan, duplan, ybplan, zzplan];
        var completeArr = [qxcomplete, ducomplete, ybcomplete, zzcomplete]; */
        var planArr = [qxplan];
        var completeArr = [qxcomplete];
        option = { 
        		grid: {
        		 	top: "0%",
        		 	left: '15%',
        			right: '5%',
        		 	bottom: '5%',
        		   },
            xAxis: { show: false },
        		   yAxis: [{
        		 	type: 'category',
        		 	inverse: true,
                axisLine: { show: false },
                axisTick: { show: false },
                axisLabel: { fontSize: 9, color: "#fff" },
                data: ["环网柜气箱线"]
                /* data: ["气箱线", "路器线", "仪表线", "总装线"] */
        		   }],
            series: [
                {
                    // 虚柱子（计划数，白色边框，透明填充）
                    name: '计划',
        		 	  type: 'bar',
        		 	  barWidth: 15,
                    barGap: '-100%',
                    data: planArr,
        		 	  itemStyle: {
                        color: 'rgba(0,0,0,0)',
                        borderColor: '#fff',
                        borderWidth: 2,
                        barBorderRadius: 20
                    },
        		 	  label: {
        		 		show: true,
                        position: 'right',
                        color: '#fff',
                        fontSize: 9,
                        formatter: '{c}'
                    },
                    z: 1
        		 	},
        		 	{
                    // 实心柱子（完成数，彩色填充，无边框）
                    name: '完成',
        		 	  type: 'bar',
        		 	  barWidth: 15,
                    barGap: '-100%',
                    data: completeArr,
        		 	  itemStyle: {
                        color: function(params) { return myColor[params.dataIndex]; },
                        barBorderRadius: 20
        		 	  },
        			  label: {
        			     show: true,
                        position: 'inside',
                        color: '#fff',
                        fontSize: 8,
                        formatter: '{c}'
        			   },
                    z: 2
        		 	}
        		   ]
	    };
        myChart.setOption(option);
    }

</script>

<script>
    function setMonthDatas(monthDatasList){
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
            grid: {
    			top: '7%',  // 增大顶部空间，给图例留出更多位置
    			left: '6%',
    			right: '1%',
    			bottom: '6%' // 根据需要调整底部空间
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
                max: 400,
                interval: 50,
                axisLabel: {
                formatter: '{value} ',
                color:"#fff",
                fontSize:8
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
                        monthDatasList[0].completeQty, monthDatasList[1].completeQty, 
                        monthDatasList[2].completeQty,monthDatasList[3].completeQty,
                        monthDatasList[4].completeQty,monthDatasList[5].completeQty,
                        monthDatasList[6].completeQty,monthDatasList[7].completeQty,
                        monthDatasList[8].completeQty,monthDatasList[9].completeQty,
                        monthDatasList[10].completeQty,monthDatasList[11].completeQty
                    ],
                itemStyle:{
                /* color:"#F57474", */
                color:"#FFA500",
                barBorderRadius:5
                },
                label: {
                    show: true,
                    position: 'top', // 标签位置，可选值包括：'top', 'insideTop', 'inside', 'insideBottom', 'bottom'
                    color: '#FFA500', // 标签颜色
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
                        monthDatasList[0].planQty, monthDatasList[1].planQty, 
                        monthDatasList[2].planQty,monthDatasList[3].planQty,
                        monthDatasList[4].planQty,monthDatasList[5].planQty,
                        monthDatasList[6].planQty,monthDatasList[7].planQty,
                        monthDatasList[8].planQty,monthDatasList[9].planQty,
                        monthDatasList[10].planQty,monthDatasList[11].planQty
                ],
                itemStyle:{
                color:"#439798",
                barBorderRadius:5
                },
                label: {
                    show: true,
                    position: 'top', // 标签位置，可选值包括：'top', 'insideTop', 'inside', 'insideBottom', 'bottom'
                    color: '#439798', // 标签颜色
                    fontSize: 10 // 标签字体大小
                }
            }
            ]
	    };
        myChart.setOption(option);
    }

</script>

<script>
function setQuality(qcpassed, qcfailed) {
    console.log("setQuality 被调用，参数:", qcpassed, qcfailed);
    
    // 确保参数是数字类型
    qcpassed = parseInt(qcpassed) || 0;
    qcfailed = parseInt(qcfailed) || 0;
    
    console.log("转换后的参数:", qcpassed, qcfailed);
    
    let total = qcpassed + qcfailed;
    let per = 0; // Default value for per

    console.log("计算总数:", total);

    if (total === 0 || qcpassed < 0 || qcfailed < 0) {
        console.error("Invalid input: Total is zero or negative values encountered");
        console.error("qcpassed:", qcpassed, "qcfailed:", qcfailed, "total:", total);
        per = 0; // Avoid division by zero or invalid calculations
    } else {
        per = qcpassed / total; // Calculate pass rate
        per = Math.floor(per * 100) / 100;
        console.log("计算合格率:", per);
    }

    console.log("最终合格率:", per);
    console.log("colorStops 数据:", [per, per, per, per]);

    // Ensure per is a valid number
    if (isNaN(per) || !isFinite(per)) {
        console.error("Invalid percentage value, setting to 0");
        per = 0;
    }

    var myChart = echarts.init(document.querySelector(".line .chart"));
    var option = {
        title: [
            {
                text: "一次检验不合格数: " + qcfailed,
                x: "center",
                y: "75%",
                textStyle: {
                    fontSize: 16,
                    fontWeight: "bold",
                    color: "#5dc3ea",
                    textAlign: "center",
                },
            },
            {
                text: "一次检验合格数: " + qcpassed,
                x: "center",
                y: "85%",
                textStyle: {
                    fontSize: 16,
                    fontWeight: "bold",
                    color: "#5dc3ea",
                    textAlign: "center",
                },
            },
        ],
        series: [
            {
                type: "liquidFill",
                radius: "70%",
                center: ["50%", "35%"],
                color: ['#08bbc9'],
                data: [per, per, per, per], // Dynamic data
                backgroundStyle: {
                    borderWidth: 1,
                    color: "#0f2c38",
                },
                label: {
                    normal: {
                        textStyle: {
                            fontSize: 28,
                            color: "#fff",
                        },
                    },
                    formatter: function(param) {
                        return (param.value * 100).toFixed(1) + '%'; // 保留 1 位小数，如 99.7%
                        // 或 return (param.value * 100).toFixed(3) + '%'; // 保留 3 位小数，如 99.700%
                    }
                },
                outline: {
                    borderDistance: 0,
                    itemStyle: {
                        borderWidth: 2,
                        borderColor: "#0f2c38",
                    },
                },
            },
        ],
    };
    console.log("ECharts 配置:", option);
    myChart.setOption(option);
}

</script>
<script>
    function setQcinspections(qcfirst_name,qcfirstname_number,
                            qcsecond_name,qcsecondname_number,
                            qcthird_name,qcthirdname_number,
                            qcfour_name,qcfourname_number,
                            qcfive_name,qcfivename_number
    ) {
        var qcfirstname = qcfirst_name ;
        var qcfirstnamenumber = qcfirstname_number;
        var qcsecondname = qcsecond_name;
        var qcsecondnamenumber = qcsecondname_number;
        var qcthirdname = qcthird_name;
        var qcthirdnamenumber = qcthirdname_number;
        var qcfourname = qcfour_name;
        var qcfournamenumber =qcfourname_number;
        var qcfivename = qcfive_name ;
        var qcfivenamenumber =qcfivename_number;
        let data = [];
        console.log("fir" + qcfirstname);
        if (qcfirstnamenumber !== 0) {
        	console.log("fir");
            data.push({ value: qcfirstnamenumber, name: qcfirstname });
        }

        if (qcsecondnamenumber !== 0) {
        	console.log("sec");
            data.push({ value: qcsecondnamenumber, name: qcsecondname });
        }

        if (qcthirdnamenumber !== 0) {
        	console.log("third");
            data.push({ value: qcthirdnamenumber, name: qcthirdname });
        }

        if (qcfournamenumber !== 0) {
        	console.log("fourname");
            data.push({ value: qcfournamenumber, name: qcfourname });
        }

        if (qcfivenamenumber !== 0) {
        	console.log("fivename");
            data.push({ value: qcfivenamenumber, name: qcfivename });
        }
        console.log(data);
        var myChart = echarts.init(document.querySelector(".pie .chart"));
        var option = {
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
        		itemWidth: 6,
        		itemHeight: 6,
        		// 修改图例组件的文字为 12px
        		textStyle: {
        			color: "rgba(255,255,255,.5)",
        			fontSize: "6"
        		}
        		},
        		series: [{
        		name: '质检完成率',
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
        			fontSize:8
        		},
        		// 链接文字和图形的线
        		labelLine: {
        			length: 12,    // 第一段线长度（默认较短）
        			length2:5,   // 第二段线长度（默认较长）
        			show: true
        			
        		},
            
            data: data
            }]
        };
        myChart.setOption(option);
    }
</script>



</html>