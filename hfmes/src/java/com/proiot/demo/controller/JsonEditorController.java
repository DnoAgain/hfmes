package com.proiot.demo.controller;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.proiot.frame.domain.Result;

@Controller
@RequestMapping("/jsoneditor")
public class JsonEditorController {
    
    @RequestMapping("/test.tv")
    @ResponseBody
    public String test() {
        return "JsonEditor Controller is working!";
    }
    
    @RequestMapping("/load.tv")
    public void loadJsonData(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String jsonPath = getJsonFilePath(request);
            System.out.println("尝试加载JSON文件: " + jsonPath);
            
            File jsonFile = new File(jsonPath);
            System.out.println("文件是否存在: " + jsonFile.exists());
            System.out.println("文件是否可读: " + jsonFile.canRead());
            
            if (!jsonFile.exists()) {
                // 尝试从项目根目录加载
                String projectPath = System.getProperty("user.dir") + "/WebContent/daoertvdata.json";
                System.out.println("尝试从项目根目录加载: " + projectPath);
                File projectFile = new File(projectPath);
                if (projectFile.exists()) {
                    jsonPath = projectPath;
                    jsonFile = projectFile;
                    System.out.println("从项目根目录找到文件");
                } else {
                    JSONObject errorResponse = new JSONObject();
                    errorResponse.put("resultCode", "failed");
                    errorResponse.put("message", "JSON文件不存在，尝试路径: " + jsonPath + " 和 " + projectPath);
                    errorResponse.put("simpleObject", null);
                    errorResponse.put("baseErrors", new com.alibaba.fastjson.JSONArray());
                    
                    response.setContentType("application/json;charset=UTF-8");
                    response.getWriter().write(JSON.toJSONString(errorResponse));
                    return;
                }
            }
            
            String jsonContent = new String(Files.readAllBytes(Paths.get(jsonPath)), "UTF-8");
            System.out.println("JSON内容长度: " + jsonContent.length());
            
            JSONObject jsonData = JSON.parseObject(jsonContent);
            System.out.println("JSON解析成功");
            
            // 创建符合前端期望的响应格式
            JSONObject responseObj = new JSONObject();
            responseObj.put("resultCode", "success");
            responseObj.put("message", "操作成功");
            responseObj.put("simpleObject", jsonData);
            responseObj.put("baseErrors", new com.alibaba.fastjson.JSONArray());
            
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(JSON.toJSONString(responseObj));
            
        } catch (Exception e) {
            e.printStackTrace();
            JSONObject errorResponse = new JSONObject();
            errorResponse.put("resultCode", "failed");
            errorResponse.put("message", "加载JSON数据失败: " + e.getMessage());
            errorResponse.put("simpleObject", null);
            errorResponse.put("baseErrors", new com.alibaba.fastjson.JSONArray());
            
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(JSON.toJSONString(errorResponse));
        }
    }
    
    @RequestMapping("/save.tv")
    @ResponseBody
    public Result saveJsonData(@RequestBody JSONObject requestData, HttpServletRequest request) {
        try {
            String jsonPath = getJsonFilePath(request);
            System.out.println("尝试保存JSON文件: " + jsonPath);
            
            // 确保目录存在
            File jsonFile = new File(jsonPath);
            File parentDir = jsonFile.getParentFile();
            if (!parentDir.exists()) {
                parentDir.mkdirs();
                System.out.println("创建目录: " + parentDir.getAbsolutePath());
            }
            
            // 构建完整的JSON结构
            JSONObject jsonData = new JSONObject();
            
            // 基础数据 - 检查数据格式
            JSONObject simpleObject = null;
            System.out.println("=== 保存数据调试信息 ===");
            System.out.println("接收到的requestData: " + requestData.toJSONString());
            System.out.println("requestData包含simpleObject: " + requestData.containsKey("simpleObject"));
            
            if (requestData.containsKey("simpleObject")) {
                // 新格式：包含 resultCode 和 simpleObject
                simpleObject = requestData.getJSONObject("simpleObject");
                System.out.println("检测到新格式数据（包含resultCode和simpleObject）");
                System.out.println("simpleObject内容: " + simpleObject.toJSONString());
            } else {
                // 旧格式：直接是数据
                simpleObject = requestData;
                System.out.println("检测到旧格式数据（直接是数据）");
            }
            
            if (simpleObject != null) {
                jsonData.put("securityday", simpleObject.getInteger("securityday"));
                jsonData.put("peopleneed", simpleObject.getInteger("peopleneed"));
                jsonData.put("peopleactual", simpleObject.getInteger("peopleactual"));
                
                // 今日生产数据
                jsonData.put("productCompleteToday", simpleObject.getInteger("productCompleteToday"));
                jsonData.put("productPlanToday", simpleObject.getInteger("productPlanToday"));
                jsonData.put("productStartToday", simpleObject.getInteger("productStartToday"));
                jsonData.put("productOfflineToday", simpleObject.getInteger("productOfflineToday"));
                jsonData.put("productOnlineToday", simpleObject.getInteger("productOnlineToday"));
                
                // 添加设备状态趋势数据
                jsonData.put("deviceStatusTrend", simpleObject.getJSONArray("deviceStatusTrend"));
                
                // 设备状态
                JSONObject deviceStatus = simpleObject.getJSONObject("deviceStatus");
                if (deviceStatus != null) {
                    jsonData.put("deviceTotalQty", deviceStatus.getInteger("total"));
                    jsonData.put("deviceWorkingQty", deviceStatus.getInteger("working"));
                    jsonData.put("deviceIdleQty", deviceStatus.getInteger("idle"));
                    jsonData.put("deviceFaultQty", deviceStatus.getInteger("alarm"));
                    
                    // 设备状态对象
                    jsonData.put("deviceStatus", deviceStatus);
                }
                
                // 质检数据
                jsonData.put("qcPassed", simpleObject.getInteger("qcPassed"));
                jsonData.put("qcFailed", simpleObject.getInteger("qcFailed"));
                
                // 产线订单完成情况
                jsonData.put("chanxianPlanCompleteList", simpleObject.getJSONArray("chanxianPlanCompleteList"));
                
                // 工单计划完成数据
                jsonData.put("planCompleteList", simpleObject.getJSONArray("planCompleteList"));
                
                // 月度数据
                jsonData.put("monthDatasList", simpleObject.getJSONArray("monthDatasList"));
                
                // 本周生产数据
                jsonData.put("weekProducts", simpleObject.getJSONArray("weekProducts"));
                
                // 质检项目
                jsonData.put("qcInspections", simpleObject.getJSONArray("qcInspections"));
            }
            
            // 写入文件到所有相关路径
            String[] paths = {
                jsonPath,
                System.getProperty("user.dir") + "/WebContent/daoertvdata.json",
                System.getProperty("user.dir") + "/daoertvdata.json",
                System.getProperty("user.dir") + "/target/daoerms/daoertvdata.json"
            };
            
            System.out.println("=== 开始保存JSON数据 ===");
            System.out.println("要保存的JSON数据: " + JSON.toJSONString(jsonData, true));
            
            for (String path : paths) {
                try {
                    File file = new File(path);
                    File parentDirFile = file.getParentFile();
                    if (!parentDirFile.exists()) {
                        parentDirFile.mkdirs();
                        System.out.println("创建目录: " + parentDirFile.getAbsolutePath());
                    }
                    
                    try (FileWriter writer = new FileWriter(path)) {
                        String jsonString = JSON.toJSONString(jsonData, true);
                        writer.write(jsonString);
                        System.out.println("成功保存到: " + path);
                        System.out.println("保存的内容前200字符: " + jsonString.substring(0, Math.min(200, jsonString.length())));
                    }
                } catch (Exception e) {
                    System.out.println("保存到 " + path + " 失败: " + e.getMessage());
                }
            }
            
            Result result = new Result(Result.Success);
            result.setMessage("保存成功");
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            Result result = new Result(Result.Failed);
            result.setMessage("保存JSON数据失败: " + e.getMessage());
            return result;
        }
    }
    
    private String getJsonFilePath(HttpServletRequest request) {
        String contextPath = request.getServletContext().getRealPath("/");
        String path1 = contextPath + "daoertvdata.json";
        String path2 = System.getProperty("user.dir") + "/WebContent/daoertvdata.json";
        String path3 = System.getProperty("user.dir") + "/target/daoerms/daoertvdata.json";
        String path4 = System.getProperty("user.dir") + "/daoertvdata.json";
        
        System.out.println("尝试路径1: " + path1);
        System.out.println("尝试路径2: " + path2);
        System.out.println("尝试路径3: " + path3);
        System.out.println("尝试路径4: " + path4);
        
        // 按优先级检查文件
        if (new File(path1).exists()) {
            System.out.println("使用路径1: " + path1);
            return path1;
        } else if (new File(path2).exists()) {
            System.out.println("使用路径2: " + path2);
            return path2;
        } else if (new File(path3).exists()) {
            System.out.println("使用路径3: " + path3);
            return path3;
        } else if (new File(path4).exists()) {
            System.out.println("使用路径4: " + path4);
            return path4;
        } else {
            System.out.println("所有路径都不存在，返回默认路径: " + path1);
            return path1;
        }
    }
    
    private com.alibaba.fastjson.JSONArray getDefaultDeviceStatusTrend() {
        com.alibaba.fastjson.JSONArray trend = new com.alibaba.fastjson.JSONArray();
        for (int i = 0; i < 24; i++) {
            com.alibaba.fastjson.JSONObject hour = new com.alibaba.fastjson.JSONObject();
            hour.put("time", String.format("%02d:00", i));
            hour.put("working", 15 + (i % 5));
            hour.put("idle", 3 + (i % 3));
            hour.put("fault", 2 - (i % 2));
            trend.add(hour);
        }
        return trend;
    }
} 