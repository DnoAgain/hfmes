package com.proiot.work.controller;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.taglibs.standard.lang.jstl.test.beans.PublicBean1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONReader;
import com.itextpdf.text.pdf.PdfStructTreeController.returnType;
import com.proiot.bas.domain.BasDictType;
import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.Result;
import com.proiot.mes.megure.BomInfo;
import com.proiot.mes.megure.ProductInfo;
import com.proiot.mes.megure.WbsResponse;
import com.proiot.plm.PLMBomService;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.service.QcRecordService;
import com.proiot.qc.service.impl.QcRecordServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductBomServiceImpl;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.utils.spring.PaginationSupport;
import com.proiot.webservice.DocumentWSResponse;
import com.proiot.webservice.ResultList;
import com.proiot.webservice.SAPResponse;
import com.proiot.webservice.XMHFWebservice;
import com.proiot.webservice.ShopOrder;
import com.proiot.webservice.WBSResponse;
import com.proiot.work.domain.MesIssue;
import com.proiot.work.service.impl.MesIssueServiceImpl;

@Controller
@RequestMapping(value = "/work")
public class MurgeMesController extends BaseController {
	/****** 产线系统和Murge MES集成 ********/

	@Autowired
	private XMHFWebservice webservice;

	@Autowired
	private ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@Autowired
	private ProductPlanServiceImpl productPlanService;

	@Autowired
	private MesIssueServiceImpl mesIssueService;

	@Autowired
	private QcRecordServiceImpl qcRecordService;

	/**** add by clark 20240106 **/
	@RequestMapping(value = "/murgeReadWBSToDoPage.ef")
	@ResponseBody
	public PaginationSupport readSAPWBSToDoPage(HttpServletRequest request) {

		String wbs = request.getParameter("wbs");
		String category = request.getParameter("category");
		if (category.equalsIgnoreCase("1")) {
			// category="C-GIS";
		}
		if (category.equalsIgnoreCase("2")) {
			// category="环网柜";
		}

		String product = request.getParameter("product");
		if (product.equalsIgnoreCase("1")) {
			// product="柜体";
		}
		if (product.equalsIgnoreCase("2")) {
			// product="气箱";
		}
		if (product.equalsIgnoreCase("3")) {
			// product="机构";
		}
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = "code";
		String orderAsc = "ASC";

		int startIndex = 0;
		int rowsPerPage = 200;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		ArrayList<String> planCodeList = readWBSTodo(wbs, category, product);
		PaginationSupport page = productPlanService.getPlanListByCodes(planCodeList, startIndex, rowsPerPage,
				orderProperty, orderAsc);
		List retList = page.getItems();

		return page;

	}

	@Autowired
	public BasDictTypeServiceImpl basDictTypeImpl;

	private String getCategoryMesMap(String category) {
		if (category.equalsIgnoreCase("1")) {
			return "C-GIS";
		}
		if (category.equalsIgnoreCase("2")) {
			return "HWG";
		}
		return  category;
	}

	private String getProdudctMesMap(String product) {
		if (product.equalsIgnoreCase("1")) {
			return "柜体";
		}
		if (product.equalsIgnoreCase("2")) {
			return "气箱";
		}
		if (product.equalsIgnoreCase("3")) {
			return "机构";
		}
		return "NULL";
	}

	public ArrayList readWBSTodo(String wbs, String category, String product) {
		BasDictType urlitem = basDictTypeImpl.findByCode("MES_WBS_URL");
	/*	String url = "http://10.6.6.99:5000/api/mes/ProductionProcessing/GetProductionordersynchronizationinterface?F_Contractino="
				+ wbs + "&F_Proname=" + getCategoryMesMap(category) + "&F_Cabinettype=" + getProdudctMesMap(product);*/
		String url=urlitem.getSingleValue()+"?F_Contractino="+ wbs + "&F_Proname=" + getCategoryMesMap(category) + "&F_Cabinettype=" + getProdudctMesMap(product);
        System.out.println("URL wbs="+url);
//		WbsResponse s = webservice.readWBSFrom(url);
        WbsResponse s = new WbsResponse();
		System.out.println(s.getCode() + "," + s.getMsg());
		if(s.getData().getResultCode()!=0) {
			return  new ArrayList<String>();
		}
		ProductInfo productInfo = s.getData().getProductInfo();
		if (productInfo != null) {
			System.out.println(" product info wbs=" + productInfo.getContactNo() + ",model=" + productInfo.getPromodel() + ",name="
					+ productInfo.getProname() + ",qty=" + productInfo.getQty());
		}
		BomInfo[] list =productInfo.getBomContainerList().clone()[0].getBomList();
		if(list==null) {
			System.out.println("Bom list is null");
		}
		if(list!=null && list.length==0) {
			System.out.println("Bom list length ==0");
		}
		if (list != null) {
			System.out.println(" actual bom,size="+list.length);
			for (BomInfo item : list) {
				System.out.println(" actual bom," + item.getCode() + "," + item.getName() + "," + item.getQty());
			}

		}
		return saveWBSTodo(s, category, product);

	}

	public String getSNFromString(String s) {
		int i = s.indexOf("'SN':");
		String temp = s.substring(i + 6, i + 27);
		return temp;
	}

	public ArrayList<String> saveWBSTodo(WbsResponse s, String category, String productType) {
		ArrayList<String> planCodeList = new ArrayList<String>();
		if (s.getCode() != 200) {
			return planCodeList;
		}

		/***** add test start ****/

		System.out.println(s.getCode() + "," + s.getMsg() + "," + s.getTimestamp());
		ProductInfo item = s.getData().getProductInfo();
		BomInfo[] bomList =item.getBomContainerList()[0].getBomList();
		ProductPlan plan = getProductPlan(item.getContactNo());
		if (item == null) {
			System.out.println("product info item is null ");
		}
		if (bomList == null) {
			System.out.println("bom list is null ");
		}
		if (category.equalsIgnoreCase("1") && productType.equalsIgnoreCase("2")) {
			addSwitchgear(item, bomList, category,productType);
		}
		if (category.equalsIgnoreCase("1") && productType.equalsIgnoreCase("3")) {
			addProductBreaker(item, bomList, category);
		}
		

		if (!planCodeList.contains(plan.getCode())) {
			planCodeList.add(plan.getCode());
		}
		return planCodeList;

	}
     
	private void addSwitchgear(ProductInfo item, BomInfo[] bomList, String category,String productType) {
		String wbs = item.getContactNo();
		
		String slist=getAirboxList(item.getCombineType());
		String unitList[]=slist.split(",");
		String snlist[]=new String[unitList.length];
		for(int i=0;i<unitList.length;i++) {
		ProductPlanSwitchgear switem = new ProductPlanSwitchgear();
		switem.setWbs(wbs);
        String sn=wbs+"-"+(int)(item.getQty())+"-"+(i+1);
        snlist[i]=sn;
		switem.setCode(sn);
		switem.setSerialCode(sn);

		switem.setCustomerNameCn(item.getCustomerName());

		String ratedVoltage = "10";
		switem.setCategory(category);
		switem.setProductCode(productType);

		switem.setRatedVoltage(Float.valueOf(ratedVoltage));

		// switem.setPlanEndDatetime(getDateFromLong(item.getCompleteTime()));
		switem.setQty(1);
		switem.setCreateBy("MES");
		switem.setUpdateBy("MES");
		switem.setCreateDatetime(new Date());
		switem.setUpdateDatetime(new Date());
		
		switem.setPlanEndDatetime(getDateFromLong(item.getCompleteTime()));
		//switem.setCombineType(item.getCombineType());
		switem.setCombineType(unitList[i]);
		switem.setNameCn(item.getCombineType());
		/***add by clark 20240613 */
		switem.setNameEn(item.getGroupNo());
        switem.setSwitchNo(item.getGroupNo());
		productPlanSwitchgearService.addProductPlanSwitchgear(switem);
		}
		productPlanService.updatePlanQty(wbs);
		
		
		saveProductBom(snlist, bomList);
	}
	
	public String getAirboxList(String combine) {
		
		combine="V=PT=V=V=V=V≌K=V=V=V=PT=V";
		
		combine=combine.replace("=",",");
		combine=combine.replace("≌",",");
		combine=combine.replace("-",",");
		combine=combine.replace("+",",");
		combine=combine.replace("≈",",");
		return combine;
		
		
	}

	private void addProductBreaker(ProductInfo item, BomInfo[] bomList, String category) {
		String wbs = item.getContactNo();
		String slist=getAirboxList(item.getCombineType());
		String unitList[]=slist.split(",");
		String snlist[]=new String[unitList.length];
		for(int i=0;i<unitList.length;i++) {
		ProductPlanBreaker breaker = new ProductPlanBreaker();
		breaker.setWbs(wbs);
		 String sn=wbs+"-"+(int)(item.getQty())+"-"+(i+1)+"V1";
		breaker.setCode(sn);
		breaker.setSerialCode(sn);

		String ratedVoltage = "10";
        breaker.setCustomerNameCn(item.getCustomerName());
        breaker.setQty(1);
		breaker.setCreateBy("MES");
		breaker.setUpdateBy("MES");
		breaker.setCreateDatetime(new Date());
		breaker.setUpdateDatetime(new Date());
		breaker.setPlanEndDatetime(getDateFromLong(item.getCompleteTime()));
		productPlanBreakerService.addProductPlanBreaker(breaker);

		productPlanService.updatePlanBreakerQty(wbs);
		}
		saveProductBom(snlist, bomList);
	}
	
	

	@Autowired
	ProductBomServiceImpl productBomService;

	private void saveProductBom(String[] snList, BomInfo[] bomList) {
		for (BomInfo item : bomList) {
			ProductBom bom = new ProductBom();
			String sncode=snList[Integer.valueOf(item.getContianerNumber())-1];
			item.getContianerNumber();
			bom.setProductSn(sncode);
			bom.setCode(sncode);
			bom.setMaterialNo(item.getCode());
			bom.setNameEn(item.getName());
			bom.setRequiredQty(item.getQty());
			bom.setRemarks(item.getTechreMarks());
			bom.setCaddrawing(item.getCadcode());
			bom.setMaterialDescription(item.getQuality() + " " + item.getSpec());
			productBomService.addProductBom(bom);
		}

	}
	
	private void saveProductBom(String sncode, BomInfo[] bomList) {
		for (BomInfo item : bomList) {
			ProductBom bom = new ProductBom();
		
			item.getContianerNumber();
			bom.setProductSn(sncode);
			bom.setCode(sncode);
			bom.setMaterialNo(item.getCode());
			bom.setNameEn(item.getName());
			bom.setRequiredQty(item.getQty());
			bom.setRemarks(item.getTechreMarks());
			bom.setCaddrawing(item.getCadcode());
			bom.setMaterialDescription(item.getQuality() + " " + item.getSpec());
			productBomService.addProductBom(bom);
		}

	}

	private int getGasboxnum(String zzhlx) {
		if (StringUtils.isBlank(zzhlx))
			return 0;
		zzhlx = zzhlx.trim().toUpperCase();
		zzhlx = zzhlx.replace("CPT", "C");
		zzhlx = zzhlx.replace("PT", "");
		zzhlx = zzhlx.replace("Dn", "");
		return zzhlx.length();

	}

	/*** add by clark 20230305 **//*
									* 
									* */

	public ArrayList<String> readSAPBreakerTodoDate(String datestr) {

//		WBSResponse s = webservice.readBreakerWBSFrom(datestr + " 00:00:00", datestr + " 23:59:59");
		WBSResponse s =new WBSResponse();
		System.out.print(s.getCode() + "," + s.getMessage());
		if (s.getCode().equalsIgnoreCase("0"))
			for (ShopOrder item : s.getShopOrderList()) {
				System.out.println("readSAPBreakerTodo:" + item.getWbs() + "," + item.getItem() + "," + item.getSfc()
						+ "," + item.getSpecification() + "," + item.getZcpdl());
			}
		return saveBreakerTodo(s);

	}

	@Autowired
	ProductPlanBreakerServiceImpl productPlanBreakerService;

	public ArrayList<String> saveBreakerTodo(WBSResponse s) {
		ArrayList<String> planCodeList = new ArrayList<String>();
		if (!s.getCode().equalsIgnoreCase("0")) {
			return planCodeList;
		}

		/***** add test start ****/

		JSONArray wbsArr = new JSONArray();
		ShopOrder list[] = s.getShopOrderList();
		for (ShopOrder item : list) {
			String sn = item.getSfc();

			ProductPlanBreaker findObject = productPlanBreakerService.findBySN(item.getSfc());
			if (findObject != null) {
				System.out.println("SN has existed in database =====" + sn);

				// checkAndAddBom(findObject,wbs);
				continue;

			} else {
				String code = item.getItem();

				ProductPlanBreaker breaker = new ProductPlanBreaker();
				String wbs = item.getWbs();
				breaker.setWbs(item.getWbs());
				breaker.setCustomerNameCn(item.getWbsName());
				String categoryCode = wbs.substring(10, 12);
				System.out.println("importProductFromDesign=" + wbs + ",categoryCode=" + categoryCode);
				String productType = productPlanService.getCategory(categoryCode);
				System.out.println("productType=" + productType);
				if (StringUtils.isBlank(productType))
					continue;
				int i = productType.indexOf("-");
				String category = productType.substring(0, i);
				String ratedVoltage = productType.substring(i + 1);

				if (category.equalsIgnoreCase("DQC")) {
					code = item.getZitem() + "V01";
					System.out.println("DQC breaker code=" + code);
				} else {
					if (!(code.indexOf("T") <= 0 || code.indexOf("L") <= 0 || code.indexOf("V") <= 0))
						continue;
					code = code.replace("T", "V");
					code = code.replace("L", "V");
					if (code.charAt(code.length() - 1) == 'V') {
						code = code + "01";
					}
					System.out.println("DQS breaker code=" + code);
				}

				breaker.setCode(code);
				breaker.setSerialCode(item.getSfc());
				breaker.setCustomerNameCn(item.getWbsName());

				// breaker.setPlanEndDatetime(getDateFromLong(item.getCompleteTime()));

				breaker.setQty(1);
				breaker.setCreateBy("SAPMES");
				breaker.setUpdateBy("SAPMES");
				breaker.setCreateDatetime(new Date());
				breaker.setUpdateDatetime(new Date());

				ProductPlan plan = getProductPlanFromBreaker(item);

				productPlanBreakerService.addProductPlanBreaker(breaker);
				if (!planCodeList.contains(plan.getCode())) {
					planCodeList.add(plan.getCode());
				}

			}

		}

		for (String planCode : planCodeList) {
			mesIssueService.deleteMesIssuesBomMissed(planCode);
		}

		for (ShopOrder item : list) {
			webservice.returnInvoke(item.getHandle(), "0", "sucess");
		}
		return planCodeList;

	}

	public ProductPlan getProductPlan(String planCode) {

		System.out.println("getProductPlan planCode=" + planCode);
		// planCode=planCode.replace(".", "");

		String wbsCode = planCode;
		ProductPlan plan = productPlanService.findByCode(planCode);
		if (plan == null) {
			plan = new ProductPlan();
			plan.setCode(planCode);
			plan.setCreateBy("MES");
			plan.setUpdateBy("MES");

			/*** already approved **/
			plan.setStatus(ProductPlan.Status_Approved);
			plan.setFactoryCode("MG");

			plan.setProductlineCode("Y001");
			plan.setCreateDatetime(new Date());
			plan.setUpdateDatetime(new Date());

			plan.setPlanQty(0);
			plan.setVersion(0);

			productPlanService.addProductPlan(plan);
			plan = productPlanService.findByCode(planCode);
		} 
		return plan;

	}

	public ProductPlan getProductPlanFromBreaker(ShopOrder item) {

		String planCode = item.getWbs();
		System.out.println("getProductPlan planCode=" + planCode);

		String wbsCode = item.getWbs();
		ProductPlan plan = productPlanService.findByCode(planCode);
		if (plan == null) {
			plan = new ProductPlan();
			plan.setCode(planCode);
			plan.setCreateBy("SAPMES");
			plan.setUpdateBy("SAPMES");

			// plan.setPlanEndTime(getDateFromSAP(item.getPlannedEndDate(),false));
			/*** already approved **/
			plan.setStatus(ProductPlan.Status_Approved);
			plan.setFactoryCode("CJGF");

			plan.setProductlineCode("Y001");
			plan.setCreateDatetime(new Date());
			plan.setUpdateDatetime(new Date());
			plan.setNameCn(item.getWbsName());
			plan.setBreakerQty(1);
			plan.setVersion(0);

			productPlanService.addProductPlan(plan);
			plan = productPlanService.findByCode(planCode);
		} else {
			plan.setBreakerQty(plan.getBreakerQty() + 1);
			productPlanService.updateProductPlan(plan);

		}
		return plan;

	}

	/*** "2023-01-31T16:00:00.000Z" */
	public Date getDateFromLong(long ptime) {
		Date t = new Date(ptime);
		t.setHours(23);
		t.setMinutes(59);
		return t;

	}

	/**** 删除字符串中间的空格 ***/
	private String removeMiddleSpace(String source) {
		if (source == null)
			return "";
		source = source.trim();
		String s = StringUtils.deleteWhitespace(source);
		return s;
	}

	private String getStringWhenNULL(String s) {
		if (s == null)
			return "";
		if (s.equalsIgnoreCase("null"))
			return "";
		return s;
	}

	@RequestMapping(value = "/murgetQcBatchForcedStart.ef")
	@ResponseBody
	public String qcBatchForcedStart(HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("NoCurrentUser");
			result.setMessage(getLocalErrorMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		String ids[] = request.getParameterValues("ids");
		String sns[] = request.getParameterValues("sns");

		ids = ids[0].split(",");

		String sn = "";
		for (int i = 0; i < ids.length; i++) {
			System.out.println("bacth qc passed id[" + i + "]=" + ids[i]);

			// ProductPlanBreaker detail = productPlanBreakerService.findByCode(sn);
			ProductPlanBreaker detail = productPlanBreakerService.getById(Integer.valueOf(ids[i]));

			if (detail.getWorkingQty() == 0) {
				/**** 避免多次按下通过检测按钮 ***/
				detail.setWorkingQty(1);

				// detail.setMesReported(1);

				productPlanBreakerService.updateProductPlanBreaker(detail);

			}
			if (detail.getCreateBy().equalsIgnoreCase("SAPMes")) {
				SAPResponse rep = webservice.sendStartEnd("start", detail.getSerialCode(), detail.getCode(),
						detail.getWbs(), "PA301", "583-080-1350");
				if (!rep.getCode().equalsIgnoreCase("0")) {
					Result result = new Result(Result.Success);
					result.setMessage(rep.getMessage());
					return com.alibaba.fastjson.JSON.toJSONString(result);
				}

			}
		}

		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}

	/*** breaker end **/
	@RequestMapping(value = "/murgeQcBatchForcedPassed.ef")
	@ResponseBody
	public String qcBatchForcedPassed(HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("NoCurrentUser");
			result.setMessage(getLocalErrorMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		String ids[] = request.getParameterValues("ids");
		String sns[] = request.getParameterValues("sns");

		ids = ids[0].split(",");

		String sn = "";
		for (int i = 0; i < ids.length; i++) {
			// System.out.println("bacth qc passed id["+i+"]="+ids[i]+",sn="+sns[i]);

			sn = sns[i];
			sn = sn.trim();
			ProductPlanBreaker detail = productPlanBreakerService.getById(Integer.valueOf(ids[i]));

			if (detail.getCompleteQty() == 0) {
				/**** 避免多次按下通过检测按钮 ***/
				detail.setCompleteQty(1);
				if (detail.getWorkingQty() > 0) {
					/*** 在线上生产，才需要减去1 ***/
					detail.setWorkingQty(0);
				}
				// detail.setMesReported(1);
				detail.setCompleteDate(new Date());
				detail.setActualEndDatetime(new Date());
				productPlanBreakerService.updateProductPlanBreaker(detail);
				ProductPlan productPlan = productPlanService.findByCode(detail.getWbs());
				if (productPlan.getBreakerCompleteQty() < productPlan.getBreakerQty())
					productPlan.setBreakerCompleteQty(productPlan.getBreakerCompleteQty() + 1);

				productPlan.setUpdateBy(user.getUserCode());
				productPlan.setUpdateDatetime(new Date());
				productPlanService.updateProductPlan(productPlan);

			}

			if (detail.getCreateBy().equalsIgnoreCase("SAPMes")) {
				SAPResponse rep = webservice.sendStartEnd("end", detail.getSerialCode(), detail.getCode(),
						detail.getWbs(), "PA301", "583-080-1350");
				System.out.println("ret code=" + rep.getCode() + "," + rep.getMessage());
				if (!rep.getCode().equalsIgnoreCase("0")) {
					Result result = new Result(Result.Success);
					result.setMessage(rep.getMessage());
					return com.alibaba.fastjson.JSON.toJSONString(result);
				}

			}
		}

		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}

	/*** airbox **/
	@RequestMapping(value = "/murgeQcBatchForcedAirboxStart.ef")
	@ResponseBody
	public String qcBatchForcedAirBoxStart(HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("NoCurrentUser");
			result.setMessage(getLocalErrorMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		String ids[] = request.getParameterValues("ids");

		ids = ids[0].split(",");

		for (int i = 0; i < ids.length; i++) {
			ProductPlanSwitchgear detail = productPlanSwitchgearService.getById(Integer.valueOf(ids[i]));

			if (detail.getWorkingQty() == 0) {
				/**** 避免多次按下通过检测按钮 ***/
				detail.setWorkingQty(1);
				detail.setActualStartDatetime(new Date());
				detail.setStatus(ProductPlan.Status_Running);
				// detail.setMesReported(1);

				productPlanSwitchgearService.updateProductPlanSwitchgear(detail);
				ProductPlan plan = productPlanService.findByCode(detail.getWbs());
				plan.setWorkingQty(plan.getWorkingQty() + 1);
				if (plan.getWorkingQty() == 0)
					plan.setActualStartTime(new Date());
				productPlanService.updateProductPlan(plan);

			}
			if (detail.getCreateBy().equalsIgnoreCase("SAPMes")) {
				SAPResponse rep = webservice.sendStartEnd("start", detail.getSerialCode(), detail.getCode(),
						detail.getWbs(), "PA302", "583-054-1350");
				System.out.println("start  airbox mes=" + rep.getCode() + "," + rep.getMessage());
				if (!rep.getCode().equalsIgnoreCase("0")) {
					Result result = new Result(Result.Success);
					result.setMessage(rep.getMessage());
					return com.alibaba.fastjson.JSON.toJSONString(result);
				}
				// System.out.println("start rep="+rep.getCode()+","+rep.getMessage());
			}
		}

		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}

	@RequestMapping(value = "/murgeQcBatchForcedAirboxPassed.ef")
	@ResponseBody
	public String qcBatchForcedAirboxPassed(HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("NoCurrentUser");
			result.setMessage(getLocalErrorMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		String ids[] = request.getParameterValues("ids");
		String sns[] = request.getParameterValues("sns");

		ids = ids[0].split(",");

		String sn = "";
		for (int i = 0; i < ids.length; i++) {
			// System.out.println("bacth qc passed id["+i+"]="+ids[i]+",sn="+sns[i]);

			ProductPlanSwitchgear detail = productPlanSwitchgearService.getById(Integer.valueOf(ids[i]));
			sn = detail.getSerialCode();
			if (detail.getCompleteQty() == 0) {
				/**** 避免多次按下通过检测按钮 ***/
				detail.setCompleteQty(1);
				if (detail.getWorkingQty() > 0) {
					/*** 在线上生产，才需要减去1 ***/
					detail.setWorkingQty(0);
				}
				// detail.setMesReported(1);
				detail.setStatus(ProductPlan.Status_Completed);
				detail.setActualEndDatetime(new Date());
				productPlanSwitchgearService.updateProductPlanSwitchgear(detail);
				ProductPlan productPlan = productPlanService.findByCode(detail.getWbs());
				if (productPlan.getCompleteQty() < productPlan.getPlanQty())
					productPlan.setCompleteQty(productPlan.getCompleteQty() + 1);
				if (productPlan.getCompleteQty() == productPlan.getPlanQty()) {
					productPlan.setActualEndTime(new Date());
					productPlan.setStatus(ProductPlan.Status_Completed);
				}

				productPlan.setUpdateBy(user.getUserCode());
				productPlan.setUpdateDatetime(new Date());
				productPlanService.updateProductPlan(productPlan);

			}
			if (detail.getCreateBy().equalsIgnoreCase("SAPMes")) {
				SAPResponse rep = webservice.sendStartEnd("end", sn, detail.getCode(), detail.getWbs(), "PA302",
						"583-054-1350");
				System.out.println("ret code=" + rep.getCode() + "," + rep.getMessage());
				if (!rep.getCode().equalsIgnoreCase("0")) {
					Result result = new Result(Result.Success);
					result.setMessage(rep.getMessage());
					return com.alibaba.fastjson.JSON.toJSONString(result);
				}

			}
		}

		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}

	@RequestMapping(value = "/murgeSendAirboxQuality.ef")
	@ResponseBody
	public String sendAirboxQuality(HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {

			Result result = new Result("NoCurrentUser");
			result.setMessage(getLocalErrorMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		String ids[] = request.getParameterValues("ids");

		ids = ids[0].split(",");

		System.err.println("idsl=" + ids.length);
		String sfc = "";
		for (int i = 0; i < ids.length; i++) {
			ProductPlanSwitchgear detail = productPlanSwitchgearService.getById(Integer.valueOf(ids[i]));
			String code = detail.getCode();
			sfc = detail.getSerialCode();
			String firstresult = "";
			System.err.println("sfc = " + code);
			int naiya = qcRecordService.getFirstNaiya(code);
			int heijian = qcRecordService.getFirstHejian(code);
			int sangongwei = qcRecordService.getFirstSangongwei(code);
			System.err.println("naiya = " + naiya + "heijian = " + heijian + "sangongwei = " + sangongwei);
			if (naiya != 0 && heijian != 0) {
				if (sangongwei != 2 && heijian != 2) {
					firstresult = "True";
				} else {
					firstresult = "False";
				}

				SAPResponse rep = webservice.sendQualityRequest("583-054-1350", sfc, detail.getCode(), detail.getWbs(),
						firstresult, "DC_583-054_1", "583-054001-001");
				System.out.println("ret code=" + rep.getCode() + "," + rep.getMessage());
				if (!rep.getCode().equalsIgnoreCase("0")) {
					Result result = new Result(Result.Success);
					result.setMessage(rep.getMessage());
					return com.alibaba.fastjson.JSON.toJSONString(result);

				}
			} else {
				System.err.println("Missing data");
			}
		}
		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@RequestMapping(value = "/murgrSendBreakerQuality.ef")
	@ResponseBody
	public String sendBreakerQuality(HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {

			Result result = new Result("NoCurrentUser");
			result.setMessage(getLocalErrorMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		String ids[] = request.getParameterValues("ids");

		ids = ids[0].split(",");

		System.err.println("idsl=" + ids.length);
		String sfc = "";
		for (int i = 0; i < ids.length; i++) {
			if (StringUtils.isBlank(ids[0]))
				continue;
			ProductPlanBreaker detail = productPlanBreakerService.getById(Integer.valueOf(ids[i]));
			sfc = detail.getSerialCode();
			String code = detail.getCode();
			System.out.println("sfc = " + sfc);
			String firstresult = "";
			String resource = "";
			String group = "";
			String parameter = "";
			List<QcRecord> BreakerQ = qcRecordService.findByProductId(code.substring(0, 14));
			List<String> product_type = new ArrayList<>();
			for (QcRecord qcRecord : BreakerQ) {
				String productType = qcRecord.getProductType();
				System.err.println("productType = " + productType);
				product_type.add(productType);
				if (productType != null && productType.contains("DQC")) {
					System.err.println("producttype = " + productType);
					resource = "583-080-1350";
					group = "DC_583-080_1";
					parameter = "583-080001-001";
					break;
				}
				if (productType != null && productType.contains("DQS")) {
					System.err.println("producttype = " + productType);
					resource = "583-054-1350";
					group = "DC_583-054_2";
					parameter = "583-054002-001";
					break;
				}
			}

			System.out.println("group = " + group + "," + "parameter = " + parameter);
			int Mohe = qcRecordService.getFirstMohe(code);
			int Jixie = qcRecordService.getFirstJixieCheck(code);
			if (Mohe != 0 && Jixie != 0) {

				if (Mohe != 2 && Jixie != 2) {
					firstresult = "True";
				} else {
					firstresult = "False";
				}

				SAPResponse rep = webservice.sendQualityRequest(resource, sfc, detail.getCode(), detail.getWbs(),
						firstresult, group, parameter);
				System.out.println("ret code=" + rep.getCode() + "," + rep.getMessage());
				if (!rep.getCode().equalsIgnoreCase("0")) {
					Result result = new Result(Result.Success);
					result.setMessage(rep.getMessage());
					return com.alibaba.fastjson.JSON.toJSONString(result);

				}
			} else {
				System.err.println("Miss data");
			}

		}

		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}

	@RequestMapping(value = "/murgetGetDocumentWS.ef")
	@ResponseBody
	public String getFirstCircuit(HttpServletRequest request) {

		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("NoCurrentUser");
			result.setMessage(getLocalErrorMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String wbs = request.getParameter("wbs");
		System.err.println("wbs = " + wbs);
		DocumentWSResponse rep = webservice.sendFirstCircuit(wbs);
		if (rep.getCode().equalsIgnoreCase("0")) {
			ResultList[] resultList = rep.getResultList();
			String url = resultList[0].getUrl();
			System.err.println("chuanrudeurl = " + url);
			return url;
		}
		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}

	@RequestMapping(value = "/murgetReadSchematicDiagram.ef")
	@ResponseBody
	public ModelAndView readSchematicDiagram() {
		ModelAndView mv = new ModelAndView("work/schematicDiagramList");
		return mv;
	}
	
	public Date getDateFromMesTimeStamp(long t) {
		Date d1 = getDateFromLong(t);
		System.out.println("d1=" + d1.getYear() + "," + d1.getMonth() + "," + d1.getDate() + "," + d1.getHours() + ","
				+ d1.getMinutes());
		d1.setHours(23);
		d1.setMinutes(59);
		SimpleDateFormat sdf =new SimpleDateFormat("YYYY-MM-dd HH:mm");
		String s=sdf.format(d1);
		System.out.println(s);
		return d1;
	}

	public static void main(String args[]) {
		MurgeMesController mv = new MurgeMesController();
		Date d1 = mv.getDateFromLong(1717084800000L);
		System.out.println("d1=" + d1.getYear() + "," + d1.getMonth() + "," + d1.getDate() + "," + d1.getHours() + ","
				+ d1.getMinutes());
		d1.setHours(23);
		d1.setMinutes(59);
		SimpleDateFormat sdf =new SimpleDateFormat("YYYY-MM-dd HH:mm");
		String s=sdf.format(d1);
		System.out.println(s);
	}

}
