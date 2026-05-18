package com.proiot.demo.controller;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.demo.domain.DayData;
import com.proiot.demo.domain.MonthData;
import com.proiot.demo.domain.ProductWeekPlan;
import com.proiot.demo.domain.TVData;
import com.proiot.demo.service.impl.DayDataServiceImpl;
import com.proiot.demo.service.impl.MonthDataServiceImpl;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.Result;
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.process.domain.Vstation;
import com.proiot.process.service.impl.VstationServiceImpl;
//import com.proiot.product.domain.DaySummary;
//import com.proiot.product.service.impl.DaySummaryServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.qc.domain.MonthQcdata;
import com.proiot.qc.service.impl.MonthQcdataServiceImpl;
//import com.proiot.report.domain.ProductSumJson;
//import com.proiot.report.domain.ProductSummaryItemJson;
//import com.proiot.report.domain.ProductSummaryJson;
import com.proiot.stats.domain.MonthPlan;
import com.proiot.stats.service.impl.MonthPlanServiceImpl;
//import com.proiot.sw.domain.ProductBomJson;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.utils.others.DateTool;
import com.proiot.utils.spring.PaginationSupport;

import java.util.HashMap;

@Controller
@RequestMapping(value = "/demo")
public class DemoTVController extends BaseController {
	@Autowired
	private ProductPlanServiceImpl productPlanService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	@Autowired
	private BasDictTypeServiceImpl basDictTypeService;
	@Autowired
	private MonthPlanServiceImpl monthPlanService;
	@Autowired
	MonthDataServiceImpl monthDataService;

	@RequestMapping(value = "/mtv.tv")
	@ResponseBody
	public ModelAndView todayProductInProcessForTv(HttpServletRequest request) {
		ModelAndView mv = new ModelAndView("atv/index");
		return mv;
	}

	@RequestMapping(value = "/mtvweek.tv")
	public ModelAndView todayProductInProcessForTvWeekFour(HttpServletRequest request) {
		return new ModelAndView("echarts/index_weekdaer");
	}
	
	@RequestMapping(value = "/editor.tv")
	public ModelAndView todayProductInProcessForTvWeekFourEditor(HttpServletRequest request) {
		return new ModelAndView("jsonditor/editor");
	}

	@Autowired
	private DayDataServiceImpl dayDataService;

	@RequestMapping(value = "/getCurrentData.tv")
	@ResponseBody
	public synchronized String getData(HttpServletRequest request) {
		Result result = new Result(Result.Success);
		TVData tvdata = new TVData();
		String today = getTodayDisplay();
		tvdata.setToday(today);

		Calendar cal = Calendar.getInstance();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM");
		String planDate = df.format(cal.getTime());
		String planmonthDate = df1.format(cal.getTime());
		System.err.println("plantime=" + planDate);
		DayData dayData = dayDataService.findByCode(planDate);
		System.err.println("dayData=" + dayData);
		MonthData monthData = monthDataService.findByCode(planmonthDate);
		System.err.println("monthData=" + monthData);
		if (dayData != null) {
			

			tvdata.setMonCompleteQty(dayData.getMondayFin());
			tvdata.setTuesCompleteQty(dayData.getTuesdayFin());
			tvdata.setWedCompleteQty(dayData.getWednesdayFin());
			tvdata.setThurCompleteQty(dayData.getThursdayFin());
			tvdata.setFriCompleteQty(dayData.getFridayFin());
			tvdata.setSatCompleteQty(dayData.getSaturdayFin());
			tvdata.setSunCompleteQty(dayData.getSundayFin());

			
			//tvdata.setMonthCgisQty(monthData.getCgisQty());
			//tvdata.setMonthHwsQty(monthData.getHwsQty());

		}

		result.setSimpleObject(tvdata);
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}

	

	@RequestMapping(value = "/getCurrentDataJson.tv")
	@ResponseBody
	public synchronized String getDataJson(HttpServletRequest request) {
		Result result = new Result(Result.Success);
		
		try {
			System.out.println("=== getCurrentDataJson.tv 开始执行 ===");
			
			// 从JSON文件读取数据
			String jsonData = readJsonFromFile(request);
			System.out.println("JSON文件读取结果: " + (jsonData != null ? "成功" : "失败"));
			
			if (jsonData != null) {
				System.out.println("JSON文件内容长度: " + jsonData.length());
				System.out.println("JSON文件前100字符: " + jsonData.substring(0, Math.min(100, jsonData.length())));
				
				// 解析JSON并构建正确的数据结构
				com.alibaba.fastjson.JSONObject jsonObj = com.alibaba.fastjson.JSON.parseObject(jsonData);
				com.alibaba.fastjson.JSONObject dashboardData = new com.alibaba.fastjson.JSONObject();
				
				// 基础信息
				dashboardData.put("securityday", jsonObj.getInteger("securityday"));
				dashboardData.put("peopleneed", jsonObj.getInteger("peopleneed"));
				dashboardData.put("peopleactual", jsonObj.getInteger("peopleactual"));
				
				// 质检数据
				dashboardData.put("qcPassed", jsonObj.getInteger("qcPassed"));
				dashboardData.put("qcFailed", jsonObj.getInteger("qcFailed"));
				dashboardData.put("qcInspections", jsonObj.getJSONArray("qcInspections"));
				
				// 月度数据
				dashboardData.put("monthDatasList", jsonObj.getJSONArray("monthDatasList"));
				
				// 周数据
				dashboardData.put("weekProducts", jsonObj.getJSONArray("weekProducts"));
				
				// 当日完成情况
				dashboardData.put("productCompleteToday", jsonObj.getInteger("productCompleteToday"));
				dashboardData.put("productPlanToday", jsonObj.getInteger("productPlanToday"));
				
				// 设备状态数据
				dashboardData.put("deviceTotalQty", jsonObj.getInteger("deviceTotalQty"));
				dashboardData.put("deviceWorkingQty", jsonObj.getInteger("deviceWorkingQty"));
				dashboardData.put("deviceIdleQty", jsonObj.getInteger("deviceIdleQty"));
				dashboardData.put("deviceFaultQty", jsonObj.getInteger("deviceFaultQty"));
				
				// 设备状态趋势
				dashboardData.put("deviceStatusTrend", jsonObj.getJSONArray("deviceStatusTrend"));
				
				// 添加设备状态对象（前端期望的格式）
				com.alibaba.fastjson.JSONObject deviceStatus = new com.alibaba.fastjson.JSONObject();
				deviceStatus.put("total", jsonObj.getInteger("deviceTotalQty"));
				deviceStatus.put("working", jsonObj.getInteger("deviceWorkingQty"));
				deviceStatus.put("idle", jsonObj.getInteger("deviceIdleQty"));
				deviceStatus.put("alarm", jsonObj.getInteger("deviceFaultQty"));
				dashboardData.put("deviceStatus", deviceStatus);
				
				// 添加其他前端可能需要的字段
				dashboardData.put("today", getTodayDisplay());
				
				System.out.println("构建的dashboardData包含字段: " + dashboardData.keySet());
				
				result.setSimpleObject(dashboardData);
				return com.alibaba.fastjson.JSON.toJSONString(result);
			} else {
				System.out.println("JSON文件读取失败，返回错误");
				result = new Result(Result.Failed);
				result.setMessage("无法读取JSON文件");
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		} catch (Exception e) {
			System.out.println("getCurrentDataJson.tv 执行异常: " + e.getMessage());
			e.printStackTrace();
			logger.error("读取JSON文件失败", e);
			result = new Result(Result.Failed);
			result.setMessage("读取数据失败：" + e.getMessage());
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	}
//	private TVData getWeekDayListAirboxFromJson(TVData tvdata) {
//		ArrayList<String> dateList=DateTool.getWeekDayList(new java.util.Date());
//		ArrayList<ProductSummaryItemJson> list=new ArrayList<ProductSummaryItemJson>();
//		for(String datestr:dateList) {
//			DayData dayData=dayDataService.findByCode(datestr);
//			ProductSummaryItemJson item=new ProductSummaryItemJson();
//			if(dayData!=null) {
//				item=getDayAirboxSumFromJson(dayData.getDaySummary());
//			}
//			list.add(item);
//		}
//		tvdata.setWeekDayAirBoxList(list);
//		return tvdata;
//	}

//	private ProductSummaryItemJson getDayAirboxSumFromJson(String daySummaryStr) {
//		ObjectMapper objectMapper = new ObjectMapper();
//		ProductSumJson daySumJson = new ProductSumJson();
//		ProductSummaryItemJson retItem=new ProductSummaryItemJson();
//		retItem.setProduct("AIRBOX");
//		try {
//			daySumJson = objectMapper.readValue( daySummaryStr, ProductSumJson.class);
//			System.out.println("JSON read ok！");
//		} catch (IOException e) {
//			System.out.println("JSON read failed" + e.getMessage());
//		}
//		
//		ArrayList<ProductSummaryJson> list = daySumJson.getList();
//		ProductSummaryJson foundItem = null;
//		for (ProductSummaryJson item : list) {
//			if (item.getProduct().equalsIgnoreCase("AIRBOX") ) {
//				foundItem= item;
//				break;
//			}
//		}
//		if (foundItem != null) {
//			   for(ProductSummaryItemJson item:foundItem.getArrlist()) {
//				   retItem.setPlanQty(retItem.getPlanQty()+item.getPlanQty());
//				   retItem.setCompleteQty(retItem.getCompleteQty()+item.getCompleteQty());
//				   retItem.setCompleteQtyOntime(retItem.getCompleteQtyOntime()+item.getCompleteQtyOntime());
//			   }
//		}
//		return retItem;
//	}

//	private TVData getMonthHwgAirBoxFromJson(TVData tvdata, ProductSumJson monthSumJson) {
//		ProductSummaryItemJson foundItem = null;
//		for (ProductSummaryJson item : monthSumJson.getList()) {
//			if (item.getProduct().equalsIgnoreCase("AIRBOX") ) {
//				ArrayList<ProductSummaryItemJson> slist= item.getArrlist();
//				for(ProductSummaryItemJson sitem:slist)
//				{
//					if(sitem.getCategory().equalsIgnoreCase("HWG")) {
//						foundItem= sitem;
//						break;
//					}
//						
//				}
//				
//				break;
//			}
//		}
//		if (foundItem != null) {
//			   System.out.println("month aibox hwg :"+foundItem.getCategory()+",planqty="+foundItem.getPlanQty()+",workingqty="+foundItem.getWorkingQty()+",complete qty="+foundItem.getCompleteQty());
//			   tvdata.setMonthHwsQty(foundItem.getCompleteQty());
//			
//		}
//		return tvdata;
//	}

//	private TVData getMonthCgisAirBoxFromJson(TVData tvdata, ProductSumJson monthSumJson) {
//		ProductSummaryItemJson foundItem = null;
//		for (ProductSummaryJson item : monthSumJson.getList()) {
//			if (item.getProduct().equalsIgnoreCase("AIRBOX") ) {
//				ArrayList<ProductSummaryItemJson> slist= item.getArrlist();
//				for(ProductSummaryItemJson sitem:slist)
//				{
//					if(sitem.getCategory().equalsIgnoreCase("DEDC")) {
//						foundItem= sitem;
//						break;
//					}
//						
//				}
//				
//				break;
//			}
//		}
//		if (foundItem != null) {
//			   System.out.println("aibox DEDC :"+foundItem.getCategory()+",planqty="+foundItem.getPlanQty()+",workingqty="+foundItem.getWorkingQty()+",complete qty="+foundItem.getCompleteQty());
//			   tvdata.setMonthCgisQty(foundItem.getCompleteQty());
//			   
//				
//		}
//		return tvdata;
//	}
//	private TVData getAirboxWeekFromJson(TVData tvdata, ProductSumJson weekSumJson) {
//		ArrayList<ProductSummaryJson> list = weekSumJson.getList();
//		ProductSummaryJson foundItem = null;
//		for (ProductSummaryJson item : list) {
//			if (item.getProduct().equalsIgnoreCase("AIRBOX")) {
//				foundItem = item;
//				break;
//			}
//		}
//		if (foundItem != null) {
//			ArrayList<ProductSummaryItemJson> slist = foundItem.getArrlist();
//			for (ProductSummaryItemJson item : slist) {
//				System.out.println("airbox week:"+item.getCategory()+",planqty="+item.getPlanQty()+",workingqty="+item.getWorkingQty()+",complete qty="+item.getCompleteQty());
//				
//				tvdata.setWeekComplete(tvdata.getWeekComplete()+item.getCompleteQty());
//				tvdata.setWeekNoStart(tvdata.getWeekNoStart()+item.getPlanQty()-item.getCompleteQtyOntime()-item.getWorkingQtyOntime());
//				tvdata.setWeekWorking(tvdata.getWeekWorking()+item.getWorkingQty());
//				
//				
//			}
//		}
//		System.out.println("air box week complete="+tvdata.getWeekComplete());
//		return tvdata;
//	}

//	private TVData getBreakerDataFromJson(TVData tvdata, ProductSumJson daySumJson) {
//		ArrayList<ProductSummaryJson> list = daySumJson.getList();
//		ProductSummaryJson foundItem = null;
//		for (ProductSummaryJson item : list) {
//			if (item.getProduct().equalsIgnoreCase("BREAKER")) {
//				foundItem = item;
//				break;
//			}
//		}
//		if (foundItem != null) {
//			ArrayList<ProductSummaryItemJson> slist = foundItem.getArrlist();
//			for (ProductSummaryItemJson item : slist) {
//				System.out.println("breaker:"+item.getCategory()+",planqty="+item.getPlanQty()+",workingqty="+item.getWorkingQty()+",complete qty="+item.getCompleteQty());
//				
//				tvdata.setBreakerCompleteToday(tvdata.getBreakerCompleteToday() + item.getCompleteQty());
//				tvdata.setBreakerDoingToday(tvdata.getBreakerDoingToday() + item.getWorkingQty());
//				tvdata.setBreakerPlanToday(tvdata.getBreakerPlanToday()+item.getPlanQty());
//			}
//		}
//		return tvdata;
//	}
	
//	private TVData getRouterDataFromJson(TVData tvdata, ProductSumJson daySumJson) {
//		ArrayList<ProductSummaryJson> list = daySumJson.getList();
//		ProductSummaryJson foundItem = null;
//		for (ProductSummaryJson item : list) {
//			if (item.getProduct().equalsIgnoreCase("ROUTER")) {
//				foundItem = item;
//				break;
//			}
//		}
//		if (foundItem != null) {
//			ArrayList<ProductSummaryItemJson> slist = foundItem.getArrlist();
//			for (ProductSummaryItemJson item : slist) {
//				System.out.println("router:"+item.getCategory()+",planqty="+item.getPlanQty()+",workingqty="+item.getWorkingQty()+",complete qty="+item.getCompleteQty());
//				tvdata.setRouterCompleteToday(tvdata.getRouterCompleteToday() + item.getCompleteQty());
//				tvdata.setRouterDoingToday(tvdata.getRouterDoingToday() + item.getWorkingQty());
//				tvdata.setRouterPlanToday(tvdata.getRouterPlanToday()+item.getPlanQty());
//			}
//		}
//		return tvdata;
//	}
//	/***c-gis airbox **/ 
//	private TVData getAirboxCGISDataFromJson(TVData tvdata, ProductSumJson daySumJson) {
//		ArrayList<ProductSummaryJson> list = daySumJson.getList();
//		ProductSummaryItemJson foundItem = null;
//		for (ProductSummaryJson item : list) {
//			if (item.getProduct().equalsIgnoreCase("AIRBOX") ) {
//				ArrayList<ProductSummaryItemJson> slist= item.getArrlist();
//				for(ProductSummaryItemJson sitem:slist)
//				{
//					if(sitem.getCategory().equalsIgnoreCase("C-GIS")) {
//						foundItem= sitem;
//						break;
//					}
//						
//				}
//				
//				break;
//			}
//		}
//		if (foundItem != null) {
//			   System.out.println("aibox c-gis :"+foundItem.getCategory()+",planqty="+foundItem.getPlanQty()+",workingqty="+foundItem.getWorkingQty()+",complete qty="+foundItem.getCompleteQty());
//			
//				tvdata.setAirboxCompleteToday(tvdata.getAirboxCompleteToday() + foundItem.getCompleteQty());
//				tvdata.setAirboxDoingToday(tvdata.getAirboxDoingToday() + foundItem.getWorkingQty());
//				tvdata.setAirboxPlanToday(tvdata.getAirboxPlanToday()+foundItem.getPlanQty());
//			
//		}
//		return tvdata;
//	}
//	/** hwg airbox **/
//	private TVData getAirboxHWGDataFromJson(TVData tvdata, ProductSumJson daySumJson) {
//		ArrayList<ProductSummaryJson> list = daySumJson.getList();
//		ProductSummaryItemJson foundItem = null;
//		for (ProductSummaryJson item : list) {
//			if (item.getProduct().equalsIgnoreCase("AIRBOX") ) {
//				ArrayList<ProductSummaryItemJson> slist= item.getArrlist();
//				for(ProductSummaryItemJson sitem:slist)
//				{
//					if(sitem.getCategory().equalsIgnoreCase("DEDH")) {
//						foundItem= sitem;
//						break;
//					}
//						
//				}
//				
//				break;
//			}
//		}
//		if (foundItem != null) {
//			System.out.println("aibox c-gis :"+foundItem.getCategory()+",planqty="+foundItem.getPlanQty()+",workingqty="+foundItem.getWorkingQty()+",complete qty="+foundItem.getCompleteQty());
//			
//			tvdata.setAirboxhwsCompleteToday(tvdata.getAirboxhwsCompleteToday() + foundItem.getCompleteQty());
//			tvdata.setAirboxhwsDoingToday(tvdata.getAirboxhwsDoingToday() + foundItem.getWorkingQty());
//			tvdata.setAirboxhwsPlanToday(tvdata.getAirboxhwsPlanToday()+foundItem.getPlanQty());
//		
//		}
//		return tvdata;
//	}

	@RequestMapping(value = "/todayPlanInProcessData.tv")
	@ResponseBody
	public PaginationSupport todayPlanInProcessDataForTv(HttpServletRequest request) {

		int startIndex = 0;
		int rowsPerPage = 30;

		PaginationSupport page = productPlanService.getTodayPlanInProcess();

		return page;
	}

	@RequestMapping(value = "/getCurrentMonthPlan.tv")
	@ResponseBody
	public String getCurrentMonthPlanForTv(HttpServletRequest request) {
		logger.info("MonthPlanController  Controller getCurrentMonthPlan----");

		logger.info("MonthPlan Controller ajaxSearch MonthPlan List----");
		String tempdate = basDictTypeService.findByCode("ACCOUNT_DATE").getSingleValue();
		int accountDate = 1;
		if (tempdate != null) {
			accountDate = Integer.valueOf(tempdate).intValue();
			System.out.println("templdate accountdate=" + accountDate);
		}
		MonthPlan mp = monthPlanService.getCurrentMonthPlan(accountDate);
		return com.alibaba.fastjson.JSON.toJSONString(mp);
	}

	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	@Autowired
	VstationServiceImpl vstationService;

	@RequestMapping(value = "/week.tv")
	@ResponseBody
	public ModelAndView startPline() {
		ModelAndView mv = new ModelAndView("demo/plineover");
		// ModelAndView mv = new ModelAndView("demo/weather");
		vstationService.updateStationsStatus();
		List<ProductlineWorkstation> wks = productlineWorkstationService.getWorkstationsForDisplay();

		mv.addObject("workstations", wks);
		return mv;

	}

	@RequestMapping(value = "/getVstations.tv")
	@ResponseBody
	public String getAllStations() {

		List<Vstation> list = vstationService.getStationsToDisplay();

		for (Vstation item : list) {
			if (item.getStaffName() == null) {
				item.setStaffName("");
			}
			if (item.getEnterTime() == null) {
				item.setEnterTimeView("");
			} else {
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
				System.out.println("===" + sdf.format(item.getEnterTime()));
				item.setEnterTimeView(sdf.format(item.getEnterTime()));

			}
		}
		Result result = new Result(Result.Success);
		result.setSimpleObject(list);
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}

	@Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;


	@RequestMapping(value = "/getWeekProducts.tv")
	@ResponseBody
	public String getWeekProducts() {
		List<ProductPlanSwitchgear> swlist = productPlanSwitchgearService.getWeekProducts();
		System.out.println("原始数据检查：" + swlist.get(0).getCode()); 
		Result result = new Result(Result.Success);
		result.setSimpleObject(swlist);
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}
	

	private String getTodayDisplay() {
		String s = "";
		Calendar cal = Calendar.getInstance();
		int year = cal.get(Calendar.YEAR);
		int month = cal.get(Calendar.MONTH);
		month = month + 1;
		int date = cal.get(Calendar.DAY_OF_MONTH);
		int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);

		// int hour= cal.get(Calendar.HOUR);
		int hour = cal.get(Calendar.HOUR_OF_DAY);
		int minute = cal.get(Calendar.MINUTE);
		StringBuffer bf = new StringBuffer();
		bf.append(year + "/");
		if (month < 10) {
			bf.append("0");
			bf.append(month);
			bf.append("/");
		} else {
			bf.append(month);
			bf.append("/");
		}
		if (date < 10) {
			bf.append("0");
			bf.append(date);
		} else {
			bf.append(date);
		}

		/*
		 * bf.append(" 星期"); bf.append(getCapitalWeek(dayOfWeek));
		 */

		/*
		 * if(cal.get(Calendar.HOUR_OF_DAY)<12) { bf.append(" 上午 "); }else {
		 * bf.append(" 下午 "); } if(hour<10) { bf.append("0"); bf.append(hour);
		 * bf.append(":"); }else { bf.append(hour); bf.append(":"); }
		 */
		bf.append(" " + hour);
		bf.append(":");
		if (minute < 10) {
			bf.append("0");
			bf.append(minute);
		} else {
			bf.append(minute);
		}
		// System.out.println(bf.toString());
		return bf.toString();
	}

	private String getCapitalWeek(int dayOfWeek) {
		switch (dayOfWeek) {
		case 1:
			return "日";
		case 2:
			return "一";
		case 3:
			return "二";
		case 4:
			return "三";
		case 5:
			return "四";
		case 6:
			return "五";
		case 7:
			return "六";
		}
		return "";
	}

	public int getCurrentMonthSeq() {
		Calendar cal = Calendar.getInstance();
		// int yyyy=cal.get(Calendar.YEAR);

		int m = cal.get(Calendar.MONTH);
		return m;
	}
	
	@Autowired
	PlcStatusServiceImpl plcStatusService;
	@RequestMapping(value = "/getDeviceErrors.tv")
	@ResponseBody
	
	public String getDeviceErrors() {
		List<PlcStatus>errorlist =plcStatusService.getDeviceErrors();
		Result result = new Result(Result.Success);
		result.setSimpleObject(errorlist);
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}
	
	@RequestMapping(value = "/getDeviceInfo.tv")
	@ResponseBody
	public String getDeviceInfo() {
		Result result = new Result(Result.Success);
		TVData tvdata = new TVData();
		tvdata.setDeviceTotalQty(plcStatusService.getDeviceTotalQty());
		tvdata.setDeviceWorkingQty(plcStatusService.getDeviceWorkingQty());
		tvdata.setDeviceIdleQty(plcStatusService.getDeviceIdleQty());
		tvdata.setDeviceFaultQty(plcStatusService.getDeviceFaultQty());
		result.setSimpleObject(tvdata);
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}

	// 新增：获取看板完整数据接口（从JSON文件读取）
	@RequestMapping(value = "/getDashboardData.tv")
	@ResponseBody
	public synchronized String getDashboardData(HttpServletRequest request) {
		System.out.println("=== getDashboardData.tv 开始执行 ===");
		Result result = new Result(Result.Success);
		
		try {
			// 从JSON文件读取数据
			String jsonData = readJsonFromFile(request);
			System.out.println("JSON数据是否为空: " + (jsonData == null));
			if (jsonData != null) {
				System.out.println("JSON数据长度: " + jsonData.length());
				System.out.println("JSON数据前200字符: " + jsonData.substring(0, Math.min(200, jsonData.length())));
				
				// 解析JSON并构建正确的数据结构
				com.alibaba.fastjson.JSONObject jsonObj = com.alibaba.fastjson.JSON.parseObject(jsonData);
				System.out.println("JSON解析成功，开始读取字段...");
				com.alibaba.fastjson.JSONObject dashboardData = new com.alibaba.fastjson.JSONObject();
				
				// 基础信息
				System.out.println("读取 securityday: " + jsonObj.getInteger("securityday"));
				System.out.println("读取 peopleneed: " + jsonObj.getInteger("peopleneed"));
				System.out.println("读取 peopleactual: " + jsonObj.getInteger("peopleactual"));
				dashboardData.put("securityday", jsonObj.getInteger("securityday"));
				dashboardData.put("peopleneed", jsonObj.getInteger("peopleneed"));
				dashboardData.put("peopleactual", jsonObj.getInteger("peopleactual"));
				
				// 质检数据
				dashboardData.put("qcPassed", jsonObj.getInteger("qcPassed"));
				dashboardData.put("qcFailed", jsonObj.getInteger("qcFailed"));
				dashboardData.put("qcInspections", jsonObj.getJSONArray("qcInspections"));
				
				// 月度数据
				dashboardData.put("monthDatasList", jsonObj.getJSONArray("monthDatasList"));
				
				// 周数据
				dashboardData.put("weekProducts", jsonObj.getJSONArray("weekProducts"));
				
				// 当日完成情况
				dashboardData.put("productCompleteToday", jsonObj.getInteger("productCompleteToday"));
				dashboardData.put("productPlanToday", jsonObj.getInteger("productPlanToday"));
				dashboardData.put("productStartToday", jsonObj.getInteger("productStartToday"));
				dashboardData.put("productOfflineToday", jsonObj.getInteger("productOfflineToday"));
				dashboardData.put("productOnlineToday", jsonObj.getInteger("productOnlineToday"));
				
				// 产线订单完成情况
				dashboardData.put("chanxianPlanCompleteList", jsonObj.getJSONArray("chanxianPlanCompleteList"));
				
				// 工单计划完成数据
				dashboardData.put("planCompleteList", jsonObj.getJSONArray("planCompleteList"));
				
				// 设备状态数据
				dashboardData.put("deviceTotalQty", jsonObj.getInteger("deviceTotalQty"));
				dashboardData.put("deviceWorkingQty", jsonObj.getInteger("deviceWorkingQty"));
				dashboardData.put("deviceIdleQty", jsonObj.getInteger("deviceIdleQty"));
				dashboardData.put("deviceFaultQty", jsonObj.getInteger("deviceFaultQty"));
				
				// 设备状态趋势
				dashboardData.put("deviceStatusTrend", jsonObj.getJSONArray("deviceStatusTrend"));
				
				// 添加设备状态对象（前端期望的格式）
				com.alibaba.fastjson.JSONObject deviceStatus = new com.alibaba.fastjson.JSONObject();
				deviceStatus.put("total", jsonObj.getInteger("deviceTotalQty"));
				deviceStatus.put("working", jsonObj.getInteger("deviceWorkingQty"));
				deviceStatus.put("idle", jsonObj.getInteger("deviceIdleQty"));
				deviceStatus.put("alarm", jsonObj.getInteger("deviceFaultQty"));
				dashboardData.put("deviceStatus", deviceStatus);
				
				// 添加其他前端可能需要的字段
				dashboardData.put("today", getTodayDisplay());
				
				result.setSimpleObject(dashboardData);
				return com.alibaba.fastjson.JSON.toJSONString(result);
			} else {
				result = new Result(Result.Failed);
				result.setMessage("无法读取JSON文件");
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		} catch (Exception e) {
			logger.error("读取JSON文件失败", e);
			result = new Result(Result.Failed);
			result.setMessage("读取数据失败：" + e.getMessage());
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	}

	// 新增：从JSON文件读取数据的方法
	private String readJsonFromFile(HttpServletRequest request) {
		try {
			System.out.println("=== readJsonFromFile 开始执行 ===");
			
			// 获取WebContent目录下的daoertvdata.json文件路径
			String webContentPath = request.getServletContext().getRealPath("/");
			String jsonFilePath = webContentPath + "daoertvdata.json";
			
			System.out.println("WebContent路径: " + webContentPath);
			System.out.println("尝试路径1: " + jsonFilePath);
			
			// 如果文件不存在，尝试从项目根目录读取
			File jsonFile = new File(jsonFilePath);
			if (!jsonFile.exists()) {
				System.out.println("路径1文件不存在，尝试项目根目录");
				// 尝试从项目根目录读取
				String projectRoot = System.getProperty("user.dir");
				jsonFilePath = projectRoot + File.separator + "daoertvdata.json";
				jsonFile = new File(jsonFilePath);
				System.out.println("尝试路径2: " + jsonFilePath);
			}
			
			if (!jsonFile.exists()) {
				System.out.println("路径2文件也不存在");
				logger.error("JSON文件不存在: " + jsonFilePath);
				return null;
			}
			
			System.out.println("找到JSON文件: " + jsonFilePath);
			System.out.println("文件大小: " + jsonFile.length() + " 字节");
			
			// 读取JSON文件内容
			String jsonContent = new String(java.nio.file.Files.readAllBytes(jsonFile.toPath()), "UTF-8");
			
			System.out.println("成功读取JSON文件，内容长度: " + jsonContent.length());
			System.out.println("JSON文件前200字符: " + jsonContent.substring(0, Math.min(200, jsonContent.length())));
			
			logger.info("成功读取JSON文件: " + jsonFilePath);
			return jsonContent;
			
		} catch (Exception e) {
			System.out.println("readJsonFromFile 异常: " + e.getMessage());
			e.printStackTrace();
			logger.error("读取JSON文件失败", e);
			return null;
		}
	}

	// 新增：获取质检数据接口（从JSON文件）
	@RequestMapping(value = "/getQualityData.tv")
	@ResponseBody
	public String getQualityData(HttpServletRequest request) {
		Result result = new Result(Result.Success);
		
		try {
			String jsonData = readJsonFromFile(request);
			if (jsonData != null) {
				// 解析JSON并提取质检相关数据
				com.alibaba.fastjson.JSONObject jsonObj = com.alibaba.fastjson.JSON.parseObject(jsonData);
				com.alibaba.fastjson.JSONObject qualityData = new com.alibaba.fastjson.JSONObject();
				
				// 提取质检数据
				qualityData.put("qcPassed", jsonObj.getInteger("qcPassed"));
				qualityData.put("qcFailed", jsonObj.getInteger("qcFailed"));
				qualityData.put("qcInspections", jsonObj.getJSONArray("qcInspections"));
				
				result.setSimpleObject(qualityData);
				return com.alibaba.fastjson.JSON.toJSONString(result);
			} else {
				result = new Result(Result.Failed);
				result.setMessage("无法读取JSON文件");
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		} catch (Exception e) {
			logger.error("获取质检数据失败", e);
			result = new Result(Result.Failed);
			result.setMessage("获取数据失败：" + e.getMessage());
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	}

	// 新增：完全从JSON文件读取数据的接口
	@RequestMapping(value = "/getJsonData.tv")
	@ResponseBody
	public String getJsonData(HttpServletRequest request) {
		System.out.println("=== getJsonData.tv 开始执行 ===");
		
		try {
			// 直接读取JSON文件
			String jsonData = readJsonFromFile(request);
			
			if (jsonData != null) {
				// 直接返回JSON文件内容，不做任何修改
				System.out.println("直接返回JSON文件内容");
				return jsonData;
			} else {
				System.out.println("JSON文件读取失败");
				return "{\"error\":\"JSON文件读取失败\"}";
			}
		} catch (Exception e) {
			System.out.println("getJsonData.tv 异常: " + e.getMessage());
			e.printStackTrace();
			return "{\"error\":\"" + e.getMessage() + "\"}";
		}
	}

	// 新增：测试JSON文件读取的简单接口
	@RequestMapping(value = "/testJsonRead.tv")
	@ResponseBody
	public String testJsonRead(HttpServletRequest request) {
		try {
			System.out.println("=== 测试JSON文件读取 ===");
			String jsonData = readJsonFromFile(request);
			
			if (jsonData != null) {
				com.alibaba.fastjson.JSONObject jsonObj = com.alibaba.fastjson.JSON.parseObject(jsonData);
				System.out.println("JSON解析成功，包含字段: " + jsonObj.keySet());
				
				// 返回简单的测试数据
				com.alibaba.fastjson.JSONObject testData = new com.alibaba.fastjson.JSONObject();
				testData.put("test", "success");
				testData.put("securityday", jsonObj.getInteger("securityday"));
				testData.put("qcPassed", jsonObj.getInteger("qcPassed"));
				testData.put("qcFailed", jsonObj.getInteger("qcFailed"));
				
				Result result = new Result(Result.Success);
				result.setSimpleObject(testData);
				return com.alibaba.fastjson.JSON.toJSONString(result);
			} else {
				Result result = new Result(Result.Failed);
				result.setMessage("JSON文件读取失败");
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		} catch (Exception e) {
			System.out.println("测试接口异常: " + e.getMessage());
			e.printStackTrace();
			Result result = new Result(Result.Failed);
			result.setMessage("测试失败: " + e.getMessage());
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	}

	// 新增：获取生产统计数据接口（从JSON文件）
	@RequestMapping(value = "/getProductionStats.tv")
	@ResponseBody
	public String getProductionStats(HttpServletRequest request) {
		Result result = new Result(Result.Success);
		
		try {
			String jsonData = readJsonFromFile(request);
			if (jsonData != null) {
				// 解析JSON并提取生产统计相关数据
				com.alibaba.fastjson.JSONObject jsonObj = com.alibaba.fastjson.JSON.parseObject(jsonData);
				com.alibaba.fastjson.JSONObject productionData = new com.alibaba.fastjson.JSONObject();
				
				// 提取生产统计数据
				productionData.put("monthDatasList", jsonObj.getJSONArray("monthDatasList"));
				productionData.put("productCompleteToday", jsonObj.getInteger("productCompleteToday"));
				productionData.put("productPlanToday", jsonObj.getInteger("productPlanToday"));
				productionData.put("weekProducts", jsonObj.getJSONArray("weekProducts"));
				
				result.setSimpleObject(productionData);
				return com.alibaba.fastjson.JSON.toJSONString(result);
			} else {
				result = new Result(Result.Failed);
				result.setMessage("无法读取JSON文件");
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		} catch (Exception e) {
			logger.error("获取生产统计数据失败", e);
			result = new Result(Result.Failed);
			result.setMessage("获取数据失败：" + e.getMessage());
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	}

}
