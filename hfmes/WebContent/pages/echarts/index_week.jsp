<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
	
<html lang="en">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>厦门宏发股份</title>
        <link rel="stylesheet" href="<%=request.getContextPath()%>/pages/echarts/css/index.css">
        <style>
		
    	</style>
    </head>
    
    <body>
        <header>
            <h1>气箱产线看板</h1>
            <div class="showTime"></div>
            <div class="logo">
                <img src="<%=request.getContextPath()%>/pages/echarts/images/LOGO.png" alt="logo">
            </div>
            <div class="fulllook" id="topFullScreenTxt" onclick="validateFullScreen()">全屏显示</div>
        </header>
        <section class="mainbox">
            <div class="colum">
                <div class="panel line">
                    <h2>当月产量汇总</</h2>
                    <div class="monthproductbox">
                         <div class="chart0">
                            <h3>已完成</h3>
                            <h4 id="productCompleteMonthLabel">33</h4>
                        </div>
                        <div class="chart0">
                            <div class="chart"></div>
                        </div>
                        <div class="chart0">
                            <h3>待完成</h3>
                            <h4 id="productTocompleteMonthLabel">189</h4>
                        </div> 
                        
                    </div>
                    <!-- <div class="chart"></div> -->
                    <div class="panel-footer"></div> 
                </div>
                
                <div class="panel bar">
                    <h2>当月气箱合格率</h2>
                    <div class="chart"></div>
                    <!-- <h2>当月产量信息</h2> -->
                    <!-- <div class="monthproductbox">
                        <div class="chart0">
                            <h3>当月产量</h3>
                            <h4 id="productCompleteMonthLabel"></h4>
                        </div>
                        <div class="chart0">
                            <div class="chart"></div>
                        </div>
                        <div class="chart0">
                            <h3>待完成</h3>
                            <h4 id="productTocompleteMonthLabel"></h4>
                        </div>
                    </div> -->
                    
                    <div class="panel-footer"></div> 
                </div>
                <!-- <div class="panel pie">
                    <h2>当月生产占比</h2>
                    <div class="chart"></div>
                    <div class="panel-footer"></div> 
                </div> -->
                
            </div>
            <div class="colum">
                <div class="no">
                    <h2>生产数据统计</h2>
                    <div class="chartproduce"></div>
                </div>
                <div class="maintable">
                    <h2>本周生产数据</h2>
                    
                    <table id="stationTable" class="scrolling"> 
                        <thead>
                            <tr>
                                <th>合同编号</th>
                                <th>产品编号</th>
                                <th>类别</th> 
                                <th>开工时间</th>
                                <th>客户名称</th>
                            </tr>
                        </thead>
                       	<tbody>
                	
            			</tbody>
                    </table>
                    
                    <div class="maintable-footer"></div> 
                    
                </div>
            </div>
            <div class="colum">
                <div class="panel bar2">
                    <!-- <h2>今日工序平均效率</h2> -->
                    <h2>车间温湿度情况</h2>
                    <!-- <div class="monthproductbox">
                         <div class="chart0">
                            <h3>已完成</h3>
                            <h4 id="productCompleteMonthLabel"></h4>
                        </div>
                        <div class="chart0">
                            <div class="chart"></div>
                        </div>
                        <div class="chart0">
                            <h3>待完成</h3>
                            <h4 id="productTocompleteMonthLabel"></h4>
                        </div> 
                        
                    </div> -->
                    <div class="productsum">
                        <div class="no1">
                          <ul>
                            <li>车间温度</li>
                            <li>车间湿度</li>
                         
                          </ul>
                        </div>
                        <div class="no2">
                          <ul>
                            <li id="productTem">0</li>
                            <li id="productHum">0</li>
                         
                          </ul>
                        </div>
                    </div>
                    <!-- <div class="chart"></div> -->
                    <div class="panel-footer"></div> 
                </div>
                <div class="panel status">
                    <h2>工位用时</h2>
                    <!-- <div class="productsum">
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
                    <div>
                    	<div class="chart"></div>
                    </div>
                    <div class="panel-footer"></div> 
                </div>
                
               <!--  <div class="panel pao">
                    <h2>今日关注人员</h2>
                    <div class="chart"></div>
                    <h2>焊接机数据</h2>
                    <div class="weldview">
                    	<div class="weldchart">
                    		<div class="weldtxt">
                    			<h1>焊接机1</h1>
                    			<h2 id="weldstatus1">开机</h1>
                    		</div>
                    		<div class="weldtxt">
                    			<h1>焊接机2</h1>
                    			<h2 id="weldstatus2">开机</h1>
                    		</div>
                    		
                    	</div>
                    	<div class="weldchart1">
                    		
                    	</div>
                    </div>
                    
                    <div class="panel-footer"></div> 
                </div> -->
                
            </div>
        </section>
        
        <script type="text/javascript" src="<%=request.getContextPath()%>/pages/echarts/js/flexible.js"></script>
        <script type="text/javascript" src="<%=request.getContextPath()%>/pages/echarts/js/echarts.min.js"></script>
        <script type="text/javascript" src="<%=request.getContextPath()%>/pages/echarts/js/jquery.js"></script>
        <script type="text/javascript" src="<%=request.getContextPath()%>/pages/echarts/js/atv.js"></script>
        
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
    "当前时间：" +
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
<script type="text/javascript">
var productlist;


function getWeekProducts(){
    var  formdata = new FormData();
    var actionUrl= "<%=request.getContextPath()%>/demo/getWeekProducts.tv";


    jQuery.ajax( {  
        type:"POST",
        url : actionUrl,  
        data : formdata , /*formdata,*/  
        user : "json",  
        cache : false,  
        processData : false,
        contentType : false,  
        error : function() {  				              
            //Message.showWarning("网络故障！");
        },  
        success : function(data) {
            data=JSON.parse(data);
            list= data.simpleObject;
            productlist= list;
             refreshProductTable(list);  
            
           

        }
    });
}

 var productTimer = setInterval(function () {
    cycleProductList();
}, 2000);



function cycleProductList(){
	if(productlist == null )return;
	var firstElement=productlist[0];
	var lastElement=productlist[productlist.length-1];
	for(var i=0;i<productlist.length-1;i++){
		productlist[i]=productlist[i+1];
		
	}
	productlist[productlist.length-1]=firstElement; 
	refreshProductTable(productlist);
} 

 function refreshProductTable(list){
    var tbody = $("<tbody>");  
    var tbody = $("<tbody id='tableBody'>");
    for(i=0;i<list.length;i++){
        if(i==8)break;
        let timestamp = list[i].secondDistributeDatetime; 
        let date = new Date(timestamp);
        let y = date.getFullYear();
        let m = date.getMonth() + 1; 
        let d = date.getDate();
        let secondDistributeDatetime = y + "-" + m + "-" + d;
        var s="<tr><td>"+list[i].wbs +"</td><td>"+list[i].code
        +"</td><td>"+list[i].category
        +"</td><td>"+list[i].actualStartDatetime
        +"</td><td>"+list[i].customerNameCn+"</td></tr>";
        tbody.append(s);
    }
    $("#stationTable tbody").remove(); 
    $("#stationTable").append(tbody); 

} 

</script>
<script type="text/javascript">
var slidint;
function newTimer() {
  	stopit();
    getData();
  	getWeekProducts();
 	slidint = setTimeout(newTimer, 60000);
}
  
function stopit() {
  	clearTimeout(slidint);
}
$(function(){
    getData();
  	newTimer();
	getWeekProducts();	  
})
</script>
<script>
function getData(){
    var  formdata = new FormData();
    var actionUrl= "<%=request.getContextPath()%>/demo/getCurrentData.tv";
        jQuery.ajax( {  
        type:"POST",
        url : actionUrl,  
        data : formdata , /*formdata,*/  
        user : "json",  
        cache : false,  
        processData : false,
        contentType : false,  
        error : function() {  				              
            Message.showWarning("操作不成功！");
        },  
        success : function(data) {
            data=JSON.parse(data);
                if(data.resultCode.localeCompare("success")!=0){
                    alert("取数据不成功");
                }else{
                    console.log("get current data ok");
                    displayData(data.simpleObject);
            }  
            
        }/***end sucess **/  
    }); /**end ajax get **/
}
function displayData(data){
  /*  $("#productCompleteMonthLabel").text(data.productCompleteToday);
    $("#productTocompleteMonthLabel").text((data.productPlanToday-data.productCompleteToday));
    setCompletePercent(data.productCompleteToday/data.productPlanToday);
  $("#productStart").text(data.actualDoingToday);
    $("#productComplete").text(data.actualOfflineToday);
    $("#onlineProduct").text(data.actualOnlineToday);
    $("#onlinePlatform").text(data.onlinePlatformCount);  */
    
    $("#productCompleteMonthLabel").text(data.productCompleteMonth);
    $("#productTocompleteMonthLabel").text((data.productPlanMonth-data.productCompleteMonth));
    setMonthDatas(data.monthDatas);
    setMonthProducts((data.productCompleteMonth)/data.productPlanMonth);
    console.log("tem"+data.tem);
    $("#productTem").text(data.tem);
    $("#productHum").text(data.hum);
    setQuailty(data.qcPassed,data.qcFailed);
    setavertime();
    
    /* setQuailty(data.qcPassed,data.qcFailed);
    setQcinspections(data.quality_inspection1,data.quality_inspection_number1,
                    data.quality_inspection2,data.quality_inspection_number2,
                    data.quality_inspection3,data.quality_inspection_number3,
                    data.quality_inspection4,data.quality_inspection_number4,
                    data.quality_inspection5,data.quality_inspection_number5,
    );  */
    //setPersonConcers(data.personcocerList);
    /* setSemiOrProducts(data.semiOrProductList); */
}
</script>
<script>
    /* function setCompletePercent(per){
        per=per*100;
		per=Math.floor(per);
        myChart = echarts.init(document.querySelector(".bar2 .chart0 .chart"));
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
                        formatter: function (per) {
                            return per+"%";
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
                            value:per,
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
                                [per / 100, colorJB],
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
    } */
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
                max: 900,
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
                        monthDatasList[0].completeQty, monthDatasList[1].completeQty, 
                        monthDatasList[2].completeQty,monthDatasList[3].completeQty,
                        monthDatasList[4].completeQty,monthDatasList[5].completeQty,
                        monthDatasList[6].completeQty,monthDatasList[7].completeQty,
                        monthDatasList[8].completeQty,monthDatasList[9].completeQty,
                        monthDatasList[10].completeQty,monthDatasList[11].completeQty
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
                        monthDatasList[0].planQty, monthDatasList[1].planQty, 
                        monthDatasList[2].planQty,monthDatasList[3].planQty,
                        monthDatasList[4].planQty,monthDatasList[5].planQty,
                        monthDatasList[6].planQty,monthDatasList[7].planQty,
                        monthDatasList[8].planQty,monthDatasList[9].planQty,
                        monthDatasList[10].planQty,monthDatasList[11].planQty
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
    }

</script>
<script>
    function setQuailty(qcpassed,qcfailed){
        var qcpass = qcpassed;
        var qcfail = qcfailed;
        var per=(qcpass/(qcpass+qcfail))*100;
        per=Math.floor(per);
        var myChart = echarts.init(document.querySelector(".bar .chart"));
        var option = {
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
        if (qcfirstnamenumber !== 0) {
            data.push({ value: qcfirstnamenumber, name: qcfirstname });
        }

        if (qcsecondnamenumber !== 0) {
            data.push({ value: qcsecondnamenumber, name: qcsecondname });
        }

        if (qcthirdnamenumber !== 0) {
            data.push({ value: qcthirdnamenumber, name: qcthirdname });
        }

        if (qcfournamenumber !== 0) {
            data.push({ value: qcfournamenumber, name: qcfourname });
        }

        if (qcfivenamenumber !== 0) {
            data.push({ value: qcfivenamenumber, name: qcfivename });
        }
        console.log(data);
        var myChart = echarts.init(document.querySelector(".line .chart"));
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
            itemWidth: 8,
            itemHeight: 8,
            // 修改图例组件的文字为 12px
            textStyle: {
                color: "rgba(255,255,255,.5)",
                fontSize: "8"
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
            /* data: [{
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
            ] */
            data: data
            }]
        };
        myChart.setOption(option);
    }
</script>
<script>
    function setPersonConcers(persons) {
        var plantCap=[];
        var valueArray = ["222", "115", "113", "95", "92", "87"];
        for (var i = 0; i < persons.length; i++) {
        var name = persons[i];
        var value = valueArray[i];
        console.log(name);
        // 判断名称是否为空
        if (name !== null) {
            plantCap.push({ name: name, value: value });
        }
        }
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
        var myChart = echarts.init(document.querySelector(".pie .chart"));
        var option = {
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
    }
</script>
<script>
    function setSemiOrProducts(semiOrProductList) {
        var myChart = echarts.init(document.querySelector(".pao .chart"));
        var option = {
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
                    interval:0,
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
                max: 3000,
                interval: 375,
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
                symbol: 'circle',
                // 设置拐点大小
                symbolSize: 3,
                // 开始不显示拐点， 鼠标经过显示
                showSymbol: true,
                // 设置拐点颜色以及边框
                itemStyle: {
                    color: "#F57474",
                    //borderColor: "rgba(221, 220, 107, .1)",
                    borderColor: "#F57474",
                    borderWidth: 5,
                },
                label: {
                    show: true,
                    distance: 10,
                    position: 'top',
                    fontSize: 10
                },
                data: [
                        semiOrProductList[0].finishedproducts, semiOrProductList[1].finishedproducts, 
                        semiOrProductList[2].finishedproducts,semiOrProductList[3].finishedproducts,
                        semiOrProductList[4].finishedproducts,semiOrProductList[5].finishedproducts,
                        semiOrProductList[6].finishedproducts,semiOrProductList[7].finishedproducts,
                        semiOrProductList[8].finishedproducts,semiOrProductList[9].finishedproducts,
                        semiOrProductList[10].finishedproducts,semiOrProductList[11].finishedproducts]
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
                symbolSize: 3,
                // 设置拐点颜色以及边框
                itemStyle: {
                    color: "#00d887",
                    //borderColor: "rgba(221, 220, 107, .1)",
                    borderColor: "#00d887",
                    borderWidth: 5,
                },
                // 开始不显示拐点， 鼠标经过显示
                showSymbol: true,
                label: {
                    show: true,
                    distance: 1,
                    position: 'top',
                    fontSize: 10
                },
                data: [
                        semiOrProductList[0].semifinishedproducts, semiOrProductList[1].semifinishedproducts, 
                        semiOrProductList[2].semifinishedproducts,semiOrProductList[3].semifinishedproducts,
                        semiOrProductList[4].semifinishedproducts,semiOrProductList[5].semifinishedproducts,
                        semiOrProductList[6].semifinishedproducts,semiOrProductList[7].semifinishedproducts,
                        semiOrProductList[8].semifinishedproducts,semiOrProductList[9].semifinishedproducts,
                        semiOrProductList[10].semifinishedproducts,semiOrProductList[11].semifinishedproducts
                ]
                }
            ]
        };
        myChart.setOption(option);
    }
    
    function setMonthProducts(completedata){
    
        var per=completedata*100;
        per=Math.floor(per);
        var myChart = echarts.init(document.querySelector(".line .chart"));
        var value = per;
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
        myChart.setOption(option); 
    }
    
    
    
</script>







</html>