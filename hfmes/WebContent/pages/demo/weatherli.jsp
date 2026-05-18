<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>
<head>
	
	<%@include file="/common/bootstrapinit.jsp"%>
	<script src="<%=request.getContextPath()%>/assets/js/jquery-ui-1.10.3.full.min.js" type="text/javascript"></script> 
			
			<script type="text/javascript" src="<%=request.getContextPath()%>/pages/demo/province-city-county.js"></script>
			<script type="text/javascript" src="<%=request.getContextPath()%>/pages/demo/citycode.js"></script>
			<script type="text/javascript" src="<%=request.getContextPath()%>/pages/demo/template-web.js"></script>
			

</head>
<!--获取省份，市区，县区名称  模板引擎-->
<script type="text/html" id="optionTemp">

			{{each result as value i}},
			<option value={{value.id}}>{{value.cityName}}</option>
			{{/each}}
		</script>

<style>
		#search{
			margin-left:25px;
		}
		
		
		.ul1 li{
				list-style: none;
				float: left;
				width: 100px;
				background-color: cornflowerblue;
			}

		#info{
				width: 550px;
				
				
			}
		#info div{
				overflow: hidden;
				border-bottom: 1px solid aliceblue;
		}
		
		#currentC{
			border-bottom: 1px solid aliceblue;
			margin-left:25px;
			
		}
		select{
				width: 100px;
				height: 28px;
			}
		
		#b01{
				width:80px;
				height:31px;
		} 
			
		
</style>
<script type="text/javascript">
//获取当前所在城市,并显示在输入框中
/* $(function(){
	$.ajax({
        url: 'http://api.map.baidu.com/location/ip?ak=ia6HfFL660Bvh43exmH9LrI6',
        type: 'POST',
        dataType: 'jsonp',
        success:function(data) {
            //获取城市
            $('#cityName').val(data.content.address_detail.city);
        }
    });
		
});  */

$(document).ready(function(){
	$("#b01").click(function(){
		/* var city = $("#cityName").val(); */
		
		var county = $(".county option:selected").text();
		var province = $(".province option:selected").text();
		var city = $(".city option:selected").text();
		
		if(province=="请选择省"){
			Message.showNotify("请选择省份!",1000);
		}
		if(city=="请选择市"){
			Message.showNotify("请选择市!",1000);
		}
		if(county=="请选择县"){
			county=$(".city option:selected").text();
		}
		if(county=="请选择市"||county=="市辖区"){
			county=$(".province option:selected").text();

		}
			

		$.ajax({
			type:'get',
			url:'http://wthrcdn.etouch.cn/weather_mini',
			data:{city:county},
			dataType:"jsonp",
			success:function(data) {
				console.log(data);
				var wd = data.data.wendu;
				var tag = "<ul class='ul1'>";
				var w = data.data.forecast;
				$("#currentC").html("");

				$("#currentC").append("<div><span>当前温度:"+wd+"℃</span></div>");
				$.each(w, function(i,e) {
					var date = e.date;
					var high = e.high;
					var low = e.low;
					var fengxiang = e.fengxiang;
					var fengli = e.fengli;
					var type = e.type;

					tag +=
					"<li>" + date + "</li>" + 
					"<li>最" + high + "</li>" + 
					"<li>最" + low + "</li>" + 
					"<li>风向 " + fengxiang + "</li>"+
					"<li>" + type + "</li>";
				})
				tag += "</ul>";
				$("#info").html(tag);
			}
		})
	});
});





</script>
<body>
<div id="box1">
		<div id="search">
			<select class="province"></select>
			<select class="city"></select>
			<select class="county"></select>
			<input type="button" value="查询" id="b01">
		</div>
		
		<div id="currentC"></div>
		<div id="info"></div>
</div>
		
</body>

</html>
