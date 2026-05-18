<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>网页编辑器</title>
    <link href="<%=request.getContextPath()%>/assets/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .container { max-width: 1000px; margin-top: 30px; }
        .section { margin-bottom: 30px; padding: 20px; border: 1px solid #ddd; border-radius: 5px; background: #f9f9f9; }
        .section-title { color: #333; margin-bottom: 20px; border-bottom: 2px solid #007bff; padding-bottom: 10px; }
        .form-group { margin-bottom: 10px; }
        .table th { background: #007bff; color: #fff; text-align: center; }
        .table td { vertical-align: middle; }
        .btn { margin-right: 5px; }
    </style>
</head>
<body>
<div class="container">
    <h2 class="text-center">网页编辑器</h2>
    <div class="section">
        <h4 class="section-title">基础数据</h4>
        <div class="row">
            <div class="col-md-3 form-group">
                <label>安全生产天数</label>
                <input type="number" class="form-control" id="securityday">
            </div>
            <div class="col-md-3 form-group">
                <label>人员应到</label>
                <input type="number" class="form-control" id="peopleneed">
            </div>
            <div class="col-md-3 form-group">
                <label>人员实到</label>
                <input type="number" class="form-control" id="peopleactual">
            </div>
        </div>
    </div>
    <div class="section">
        <h4 class="section-title">今日生产数据</h4>
        <div class="row">
            <div class="col-md-2 form-group">
                <label>今日计划</label>
                <input type="number" class="form-control" id="productPlanToday">
            </div>
            <div class="col-md-2 form-group">
                <label>今日完成</label>
                <input type="number" class="form-control" id="productCompleteToday">
            </div>
            <div class="col-md-2 form-group">
                <label>今日上线</label>
                <input type="number" class="form-control" id="productStartToday">
            </div>
            <div class="col-md-2 form-group">
                <label>今日下线</label>
                <input type="number" class="form-control" id="productOfflineToday">
            </div>
            <div class="col-md-2 form-group">
                <label>在线产品数</label>
                <input type="number" class="form-control" id="productOnlineToday">
            </div>
            <div class="col-md-2 form-group">
                <label>在线托盘数</label>
                <input type="number" class="form-control" id="onlinePlatform">
            </div>
        </div>
    </div>
    <div class="section">
        <h4 class="section-title">设备状态</h4>
        <div class="row">
            <div class="col-md-2 form-group">
                <label>设备总数</label>
                <input type="number" class="form-control" id="deviceTotal">
            </div>
            <div class="col-md-2 form-group">
                <label>工作</label>
                <input type="number" class="form-control" id="deviceWorking">
            </div>
            <div class="col-md-2 form-group">
                <label>空闲</label>
                <input type="number" class="form-control" id="deviceIdle">
            </div>
            <div class="col-md-2 form-group">
                <label>故障</label>
                <input type="number" class="form-control" id="deviceAlarm">
            </div>
        </div>
    </div>
    <div class="section">
        <h4 class="section-title">当日产线订单完成情况</h4>
        <table class="table table-bordered" id="chanxianPlanTable">
            <thead>
                <tr>
                    <th>产线名称</th>
                    <th>计划数</th>
                    <th>完成数</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody></tbody>
        </table>
        <button class="btn btn-info btn-sm" onclick="addChanxianRow()">添加产线</button>
    </div>
    <div class="section">
        <h4 class="section-title">工单计划完成数据</h4>
        <table class="table table-bordered" id="planCompleteTable">
            <thead>
                <tr>
                    <th>工单名称</th>
                    <th>完成数</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody></tbody>
        </table>
        <button class="btn btn-info btn-sm" onclick="addPlanCompleteRow()">添加工单</button>
    </div>
    <div class="section">
        <h4 class="section-title">质检数据</h4>
        <div class="row">
            <div class="col-md-3 form-group">
                <label>一次合格数</label>
                <input type="number" class="form-control" id="qcPassed">
            </div>
            <div class="col-md-3 form-group">
                <label>一次不合格数</label>
                <input type="number" class="form-control" id="qcFailed">
            </div>
        </div>
        <table class="table table-bordered" id="qualityTable">
            <thead>
                <tr>
                    <th>检验项目</th>
                    <th>数量</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody></tbody>
        </table>
        <button class="btn btn-info btn-sm" onclick="addQualityRow()">添加检验项目</button>
    </div>
    <div class="section">
        <h4 class="section-title">月度数据</h4>
        <table class="table table-bordered" id="monthTable">
            <thead>
                <tr>
                    <th>月份</th>
                    <th>计划数量</th>
                    <th>完成数量</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody></tbody>
        </table>
        <button class="btn btn-info btn-sm" onclick="regenerateMonthData()">重置12个月</button>
    </div>
    <div class="section">
        <h4 class="section-title">本周生产数据</h4>
        <table class="table table-bordered" id="weekProductsTable">
            <thead>
                <tr>
                    <th>工单号</th>
                    <th>合同编号</th>
                    <th>客户名称</th>
                    <th>计划数</th>
                    <th>完成数</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody></tbody>
        </table>
        <button class="btn btn-success btn-sm" onclick="addWeekProductRow()">添加行</button>
    </div>
    <div class="text-center">
        <button class="btn btn-primary" onclick="saveAllData()">保存所有数据</button>
    </div>
</div>
<script src="<%=request.getContextPath()%>/assets/js/jquery-1.10.2.min.js"></script>
<script src="<%=request.getContextPath()%>/assets/js/bootstrap.min.js"></script>
<script>
    $(function() {
        loadJsonData();
        // 如果没有数据，初始化默认数据
        setTimeout(function() {
            if ($('#chanxianPlanTable tbody tr').length === 0) {
                // 初始化产线数据
                addChanxianRow("气箱线", 30, 28);
                addChanxianRow("断路器线", 25, 22);
                addChanxianRow("仪表线", 40, 38);
                addChanxianRow("总装线", 35, 33);
            }
            if ($('#planCompleteTable tbody tr').length === 0) {
                // 初始化工单数据
                addPlanCompleteRow("产品A", 10);
                addPlanCompleteRow("产品B", 12);
                addPlanCompleteRow("产品C", 15);
                addPlanCompleteRow("产品D", 8);
                addPlanCompleteRow("产品E", 20);
            }
            if ($('#qualityTable tbody tr').length === 0) {
                // 初始化质检数据
                addQualityRow("外观", 5);
                addQualityRow("尺寸", 3);
                addQualityRow("功能", 2);
                addQualityRow("包装", 1);
                addQualityRow("标识", 1);
            }
            if ($('#weekProductsTable tbody tr').length === 0) {
                // 初始化本周生产数据
                addWeekProductRow("001", "WBS20240601", "客户A", 100, 80);
                addWeekProductRow("002", "WBS20240602", "客户B", 150, 120);
                addWeekProductRow("003", "WBS20240603", "客户C", 200, 180);
            }
        }, 1000);
    });

    function loadJsonData() {
        console.log('开始加载JSON数据...');
        $.ajax({
            url: '<%=request.getContextPath()%>/jsoneditor/load.tv',
            type: 'GET',
            dataType: 'json',
            success: function(resp) {
                console.log('收到响应:', resp);
                console.log('响应类型:', typeof resp);
                console.log('响应字符串:', JSON.stringify(resp));
                
                // 检查响应格式
                let data = resp;
                if (resp.resultCode && resp.simpleObject) {
                    // 新格式：包装的响应
                    data = resp.simpleObject;
                } else {
                    // 旧格式：直接的JSON数据
                    data = resp;
                }
                
                if (data) {
                    $('#securityday').val(data.securityday || 0);
                    $('#peopleneed').val(data.peopleneed || 0);
                    $('#peopleactual').val(data.peopleactual || 0);
                    $('#productPlanToday').val(data.productPlanToday || 0);
                    $('#productCompleteToday').val(data.productCompleteToday || 0);
                    $('#productStartToday').val(data.productStartToday || 0);
                    $('#productOfflineToday').val(data.productOfflineToday || 0);
                    $('#productOnlineToday').val(data.productOnlineToday || 0);
                    $('#onlinePlatform').val(data.onlinePlatform || 0);
                    $('#qcPassed').val(data.qcPassed || 0);
                    $('#qcFailed').val(data.qcFailed || 0);
                    $('#deviceTotal').val(data.deviceTotalQty || 0);
                    $('#deviceWorking').val(data.deviceWorkingQty || 0);
                    $('#deviceIdle').val(data.deviceIdleQty || 0);
                    $('#deviceAlarm').val(data.deviceFaultQty || 0);

                    // 产线订单完成情况
                    $('#chanxianPlanTable tbody').empty();
                    if(Array.isArray(data.chanxianPlanCompleteList)) {
                        data.chanxianPlanCompleteList.forEach((item, index) => {
                            const names = ["气箱线", "断路器线", "仪表线", "总装线"];
                            const name = names[index] || "产线" + (index + 1);
                            addChanxianRow(name, item.plan, item.complete);
                        });
                    }
                    
                    // 工单计划完成数据
                    $('#planCompleteTable tbody').empty();
                    if(Array.isArray(data.planCompleteList)) {
                        data.planCompleteList.forEach(item => {
                            addPlanCompleteRow(item.name, item.value);
                        });
                    }
                    
                    // 质检项目
                    $('#qualityTable tbody').empty();
                    if(Array.isArray(data.qcInspections)) {
                        data.qcInspections.forEach(item => {
                            addQualityRow(item.name, item.number);
                        });
                    }
                    
                    // 月度数据
                    $('#monthTable tbody').empty();
                    if(Array.isArray(data.monthDatasList)) {
                        data.monthDatasList.forEach((item, idx) => {
                            const tr = $('<tr>');
                            tr.append($('<td>').text(item.name));
                            tr.append($('<td>').append($('<input type="number" class="form-control">').val(item.planQty)));
                            tr.append($('<td>').append($('<input type="number" class="form-control">').val(item.completeQty)));
                            tr.append($('<td>').append($('<button class="btn btn-danger btn-sm">删除</button>').click(function(){ tr.remove(); })));
                            $('#monthTable tbody').append(tr);
                        });
                    } else {
                        // 如果没有月度数据，初始化默认数据
                        regenerateMonthData();
                    }
                    
                    // 本周生产数据
                    $('#weekProductsTable tbody').empty();
                    if(Array.isArray(data.weekProducts)) {
                        data.weekProducts.forEach(item => {
                            addWeekProductRow(item.code, item.wbs, item.nameCn, item.planQty, item.completeQty);
                        });
                    }
                    
                    console.log('数据加载成功');
                } else {
                    console.error('加载数据失败:', resp);
                    alert('加载数据失败: ' + (resp.message || '未知错误'));
                }
            },
            error: function(xhr, status, error) {
                console.error('AJAX请求失败:', status, error);
                console.error('响应文本:', xhr.responseText);
                alert('请求失败: ' + error);
            }
        });
    }

    function saveAllData() {
        const data = {
            resultCode: "success",
            simpleObject: {
                securityday: parseInt($('#securityday').val()) || 0,
                peopleneed: parseInt($('#peopleneed').val()) || 0,
                peopleactual: parseInt($('#peopleactual').val()) || 0,
                productStartToday: parseInt($('#productStartToday').val()) || 0,
                productOfflineToday: parseInt($('#productOfflineToday').val()) || 0,
                productOnlineToday: parseInt($('#productOnlineToday').val()) || 0,
                productCompleteToday: parseInt($('#productCompleteToday').val()) || 0,
                productPlanToday: parseInt($('#productPlanToday').val()) || 0,
                onlinePlatform: parseInt($('#onlinePlatform').val()) || 0,
                qcPassed: parseInt($('#qcPassed').val()) || 0,
                qcFailed: parseInt($('#qcFailed').val()) || 0,
                deviceTotalQty: parseInt($('#deviceTotal').val()) || 0,
                deviceWorkingQty: parseInt($('#deviceWorking').val()) || 0,
                deviceIdleQty: parseInt($('#deviceIdle').val()) || 0,
                deviceFaultQty: parseInt($('#deviceAlarm').val()) || 0,
                deviceStatus: {
                    total: parseInt($('#deviceTotal').val()) || 0,
                    working: parseInt($('#deviceWorking').val()) || 0,
                    idle: parseInt($('#deviceIdle').val()) || 0,
                    alarm: parseInt($('#deviceAlarm').val()) || 0
                },
                chanxianPlanCompleteList: [],
                planCompleteList: [],
                monthDatasList: [],
                weekProducts: [],
                qcInspections: [],
                deviceStatusTrend: []
            }
        };
        
        // 产线订单完成情况
        $('#chanxianPlanTable tbody tr').each(function() {
            const tds = $(this).find('td');
            data.simpleObject.chanxianPlanCompleteList.push({
                plan: parseInt($(tds[1]).find('input').val()) || 0,
                complete: parseInt($(tds[2]).find('input').val()) || 0
            });
        });
        
        // 工单计划完成数据
        $('#planCompleteTable tbody tr').each(function() {
            const tds = $(this).find('td');
            data.simpleObject.planCompleteList.push({
                name: $(tds[0]).find('input').val(),
                value: parseFloat($(tds[1]).find('input').val()) || 0
            });
        });
        
        // 质检项目
        $('#qualityTable tbody tr').each(function() {
            const tds = $(this).find('td');
            data.simpleObject.qcInspections.push({
                name: $(tds[0]).find('input').val(),
                number: parseInt($(tds[1]).find('input').val()) || 0
            });
        });
        
        // 月度数据
        $('#monthTable tbody tr').each(function() {
            const tds = $(this).find('td');
            data.simpleObject.monthDatasList.push({
                name: $(tds[0]).text(),
                planQty: parseInt($(tds[1]).find('input').val()) || 0,
                completeQty: parseInt($(tds[2]).find('input').val()) || 0
            });
        });
        
        // 本周生产数据
        $('#weekProductsTable tbody tr').each(function() {
            const tds = $(this).find('td');
            data.simpleObject.weekProducts.push({
                code: $(tds[0]).find('input').val(),
                wbs: $(tds[1]).find('input').val(),
                nameCn: $(tds[2]).find('input').val(),
                planQty: parseInt($(tds[3]).find('input').val()) || 0,
                completeQty: parseInt($(tds[4]).find('input').val()) || 0
            });
        });
        
        // 设备状态趋势数据（生成默认数据）
        const hours = ['00:00', '01:00', '02:00', '03:00', '04:00', '05:00', '06:00', '07:00', '08:00', '09:00', '10:00', '11:00', '12:00', '13:00', '14:00', '15:00', '16:00', '17:00', '18:00', '19:00', '20:00', '21:00', '22:00', '23:00'];
        hours.forEach((time, index) => {
            data.simpleObject.deviceStatusTrend.push({
                time: time,
                working: Math.max(0, parseInt($('#deviceWorking').val()) - Math.floor(index / 4)),
                idle: Math.min(parseInt($('#deviceIdle').val()) + Math.floor(index / 4), parseInt($('#deviceTotal').val()) - parseInt($('#deviceFaultQty').val()) || 0),
                fault: parseInt($('#deviceAlarm').val()) || 0
            });
        });
        
        $.ajax({
            url: '<%=request.getContextPath()%>/jsoneditor/save.tv',
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(data),
            success: function(resp) {
                if(resp.resultCode === 'success') {
                    alert('保存成功');
                } else {
                    alert('保存失败: ' + resp.message);
                }
            },
            error: function() {
                alert('保存失败');
            }
        });
    }

    function addQualityRow(name='', number=0) {
        const tr = $('<tr>');
        tr.append($('<td>').append($('<input type="text" class="form-control">').val(name)));
        tr.append($('<td>').append($('<input type="number" class="form-control">').val(number)));
        tr.append($('<td>').append($('<button class="btn btn-danger btn-sm">删除</button>').click(function(){ tr.remove(); })));
        $('#qualityTable tbody').append(tr);
    }
    function addMonthRow(month, plan=0, complete=0) {
        const tr = $('<tr>');
        tr.append($('<td>').text(month));
        tr.append($('<td>').append($('<input type="number" class="form-control">').val(plan)));
        tr.append($('<td>').append($('<input type="number" class="form-control">').val(complete)));
        tr.append($('<td>').append($('<button class="btn btn-danger btn-sm">删除</button>').click(function(){ tr.remove(); })));
        $('#monthTable tbody').append(tr);
    }
    function addWeekProductRow(code='', wbs='', nameCn='', planQty=0, completeQty=0) {
        const tr = $('<tr>');
        tr.append($('<td>').append($('<input type="text" class="form-control">').val(code)));
        tr.append($('<td>').append($('<input type="text" class="form-control">').val(wbs)));
        tr.append($('<td>').append($('<input type="text" class="form-control">').val(nameCn)));
        tr.append($('<td>').append($('<input type="number" class="form-control">').val(planQty)));
        tr.append($('<td>').append($('<input type="number" class="form-control">').val(completeQty)));
        tr.append($('<td>').append($('<button class="btn btn-danger btn-sm">删除</button>').click(function(){ tr.remove(); })));
        $('#weekProductsTable tbody').append(tr);
    }
    function addChanxianRow(name='', plan=0, complete=0) {
        const tr = $('<tr>');
        tr.append($('<td>').append($('<input type="text" class="form-control">').val(name)));
        tr.append($('<td>').append($('<input type="number" class="form-control">').val(plan)));
        tr.append($('<td>').append($('<input type="number" class="form-control">').val(complete)));
        tr.append($('<td>').append($('<button class="btn btn-danger btn-sm">删除</button>').click(function(){ tr.remove(); })));
        $('#chanxianPlanTable tbody').append(tr);
    }
    function addPlanCompleteRow(name='', value=0) {
        const tr = $('<tr>');
        tr.append($('<td>').append($('<input type="text" class="form-control">').val(name)));
        tr.append($('<td>').append($('<input type="number" class="form-control">').val(value)));
        tr.append($('<td>').append($('<button class="btn btn-danger btn-sm">删除</button>').click(function(){ tr.remove(); })));
        $('#planCompleteTable tbody').append(tr);
    }
    function regenerateMonthData() {
        $('#monthTable tbody').empty();
        const monthNames = ["1月", "2月", "3月", "4月", "5月", "6月", "7月", "8月", "9月", "10月", "11月", "12月"];
        for(let i=0;i<12;i++) {
            const tr = $('<tr>');
            tr.append($('<td>').text(monthNames[i]));
            tr.append($('<td>').append($('<input type="number" class="form-control">').val(120 + i * 10)));
            tr.append($('<td>').append($('<input type="number" class="form-control">').val(100 + i * 10)));
            tr.append($('<td>').append($('<button class="btn btn-danger btn-sm">删除</button>').click(function(){ tr.remove(); })));
            $('#monthTable tbody').append(tr);
        }
    }
</script>
</body>
</html> 