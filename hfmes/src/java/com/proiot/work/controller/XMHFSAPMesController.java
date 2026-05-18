package com.proiot.work.controller;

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
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.Result;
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
@RequestMapping(value = "/hfwork")
public class XMHFSAPMesController extends BaseController {
	/****** 产线系统和SAP MES集成 ********/

	@Autowired
	private XMHFWebservice sapWebservice;

	@Autowired
	private ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@Autowired
	private ProductPlanServiceImpl productPlanService;

	
	@Autowired
	private MesIssueServiceImpl mesIssueService;
	
	@Autowired
	private QcRecordServiceImpl qcRecordService;

	

	

	public String getSNFromString(String s) {
		int i = s.indexOf("'SN':");
		String temp = s.substring(i + 6, i + 27);
		return temp;
	}

	public ArrayList<String> saveWBSTodo(WBSResponse s) {
		ArrayList<String> planCodeList = new ArrayList<String>();
		if (!s.getCode().equalsIgnoreCase("0")) {
			return planCodeList;
		}

		/***** add test start ****/

		JSONArray wbsArr = new JSONArray();
		ShopOrder list[] = s.getShopOrderList();
		for (ShopOrder item : list) {
			String cabinetSN = item.getSfc();

			ProductPlanSwitchgear findObject = productPlanSwitchgearService.findBySN(item.getSfc());
			if (findObject != null) {
				System.out.println("SN has existed in database =====" + cabinetSN);

				// checkAndAddBom(findObject,wbs);
				continue;

			} else {
				ProductPlanSwitchgear switem = new ProductPlanSwitchgear();
				String wbs = item.getWbs();
				switem.setWbs(item.getWbs());
				switem.setCustomerNameCn(item.getWbsName());
				String categoryCode = wbs.substring(10, 12);
				System.out.println("importProductFromDesign=" + wbs + ",categoryCode=" + categoryCode);
				String productType = productPlanService.getCategory(categoryCode);
				System.out.println("productType=" + productType);
				if (StringUtils.isBlank(productType))
					continue;
				int i = productType.indexOf("-");
				String category = productType.substring(0, i);
				String ratedVoltage = productType.substring(i + 1);

				switem.setProductCode(categoryCode);
				switem.setCategory(category);
				switem.setRatedVoltage(Float.valueOf(ratedVoltage));
				String code = item.getZitem();
				if(category.equalsIgnoreCase("DQC")) {
					code=item.getItem();
					code=code.replace(".GT1", ".2-2");/**upper airbox **/
					code=code.replace(".GT2", ".2-1");/**upper airbox **/
				}
				/*** 20230227, if dqc have upper and down box ,should add upper and down **/
				switem.setCode(code);
				switem.setSerialCode(item.getSfc());
				System.out.println(
						"categoryCode=" + categoryCode + "," + switem.getCode() + "," + switem.getSerialCode());
				switem.setCustomerNameCn(item.getWbsName());
				if (switem.getCategory().equalsIgnoreCase("DQC")) {
					switem.setCombineType("V");
					switem.setGasboxNum(1);
				}else {
					switem.setCombineType(item.getZzhlx());
					switem.setGasboxNum(getGasboxnum(item.getZzhlx()));
				}
				
				switem.setRemark1(item.getSpecification());
				switem.setPlanStartDatetime(getDateFromSAP(item.getPlannedStartDate(),true));
				switem.setPlanEndDatetime(getDateFromSAP(item.getPlannedEndDate(),false));
				switem.setQty(1);
				switem.setCreateBy("SAPMES");
				switem.setUpdateBy("SAPMES");
				switem.setCreateDatetime(new Date());
				switem.setUpdateDatetime(new Date());

				ProductPlan plan = getProductPlan(item);
				// cabinet.setPlanId(plan.getId());
				// cabinet.setPlanCode(plan.getCode());
				productPlanSwitchgearService.addProductPlanSwitchgear(switem);
				if (!planCodeList.contains(plan.getCode())) {
					planCodeList.add(plan.getCode());
				}
				productPlanService.updatePlanQty(switem.getWbs());
			}

		}

		for (String planCode : planCodeList) {
			mesIssueService.deleteMesIssuesBomMissed(planCode);
		}

		for (ShopOrder item : list) {
			 sapWebservice.returnInvoke(item.getHandle(),"0","sucess");
		}
		return planCodeList;

	}

	private int getGasboxnum(String zzhlx) {
		if(StringUtils.isBlank(zzhlx))return  0;
		zzhlx=zzhlx.trim().toUpperCase();
		zzhlx=zzhlx.replace("CPT", "C");
		zzhlx=zzhlx.replace("PT", "");
		zzhlx=zzhlx.replace("Dn", "");
		return zzhlx.length();
		
	}

	/*** add by clark 20230305 **//*
									* 
									* */

	/**** add by clark 20230305, read breaker **/
	@RequestMapping(value = "/readSAPBreakerToDoPage.ef")
	@ResponseBody
	public PaginationSupport readSAPBreakerToDoPage(HttpServletRequest request) {

		String wbs = request.getParameter("wbs");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = "code";
		String orderAsc = "ASC";
		String plandate1 = request.getParameter("plandate1");

		int startIndex = 0;
		int rowsPerPage = 200;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		System.out.println("plandate1=" + plandate1);
		ArrayList<String> planCodeList = readSAPBreakerTodoDate(plandate1);
		PaginationSupport page = productPlanService.getPlanListByCodes(planCodeList, startIndex, rowsPerPage,
				orderProperty, orderAsc);
		List retList = page.getItems();

		return page;

	}

	public ArrayList<String> readSAPBreakerTodoDate(String datestr) {

//		WBSResponse s = sapWebservice.readBreakerWBSFrom(datestr + " 00:00:00", datestr + " 23:59:59");
		WBSResponse s = new WBSResponse();
		System.out.print(s.getCode() + "," + s.getMessage());
		if (s.getCode().equalsIgnoreCase("0"))
			for (ShopOrder item : s.getShopOrderList()) {
				System.out.println("readSAPBreakerTodo:"+item.getWbs() + "," + item.getItem() + "," + item.getSfc() + ","
						+ item.getSpecification() + "," + item.getZcpdl());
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

				
				if(category.equalsIgnoreCase("DQC")) {
					code=item.getZitem()+"V01";
					System.out.println("DQC breaker code="+code);
				}else {
					if(!(code.indexOf("T")<=0 || code.indexOf("L")<=0 || code.indexOf("V")<=0) )continue;
					code=code.replace("T","V");
					code=code.replace("L","V");
					if(code.charAt(code.length()-1)=='V') {
						code=code+"01";
					}
					System.out.println("DQS breaker code="+code);
				}
				
				breaker.setCode(code);
				breaker.setSerialCode(item.getSfc());
				breaker.setCustomerNameCn(item.getWbsName());
				breaker.setPlanStartDatetime(getDateFromSAP(item.getPlannedStartDate(),true));
				breaker.setPlanEndDatetime(getDateFromSAP(item.getPlannedEndDate(),false));
				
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
			 sapWebservice.returnInvoke(item.getHandle(),"0","sucess");
		}
		return planCodeList;

	}
	/*** end breaker import */
	/*
	 * @Autowired ProductPlanBreakerServiceImpl productPlanBreakerService;
	 * 
	 * private void importProductFromDesign(PLMBomService plmBomService ,String wbs)
	 * { String taskNum = wbs + ".W120"; String categoryCode = wbs.substring(9);
	 * System.out.println("importProductFromDesign="+wbs+",categoryCode="+
	 * categoryCode); String productType =
	 * productPlanService.getCategory(categoryCode);
	 * System.out.println("productType="+productType);
	 * if(StringUtils.isBlank(productType))return; int i = productType.indexOf("-");
	 * String category = productType.substring(0, i); String ratedVoltage =
	 * productType.substring(i + 1); //PLMBomService plmBomService = new
	 * PLMBomService(); String customer = plmBomService.getCustomer(wbs);
	 * 
	 * 
	 * ArrayList<ProductBom> bomList = plmBomService.getSubBom(taskNum);
	 * ArrayList<ProductPlanSwitchgear> itemList = new
	 * ArrayList<ProductPlanSwitchgear>(); for (ProductBom sw : bomList) {
	 * System.out.println(sw.getMaterialNo() + "," + sw.getMaterialDescription());
	 *//*** add by clark, 20220917 **/
	/*
	 * if (sw.getMaterialDescription()==null) continue; if
	 * (sw.getMaterialDescription().equalsIgnoreCase("Dn")) continue; if
	 * (sw.getNameCn().indexOf("外壳")>=0) continue; ProductPlanSwitchgear item = new
	 * ProductPlanSwitchgear();
	 * 
	 * item.setCode(sw.getMaterialNo());
	 * item.setCombineType(sw.getMaterialDescription()); item.setWbs(wbs);
	 * item.setProductCode(categoryCode); item.setCategory(category);
	 * item.setSolutionCode(sw.getRemarks()); item.setRemark1(sw.getRemarks());
	 * item.setQty(1); item.setNameCn(sw.getNameCn());
	 * item.setRatedVoltage(Float.valueOf(ratedVoltage));
	 * item.setCustomerNameCn(customer); item.setCreateBy("IMPORTDES");
	 * itemList.add(item); }
	 *//*** dowith DQS-40.5，commented by Clark 2022/06/21 **/
	/*
	 * if(categoryCode.equalsIgnoreCase("26")) { itemList=dowithProduct26(itemList);
	 * }
	 * 
	 * System.out.println( "categoryCode=" + categoryCode + "customer=" + customer +
	 * ",itemList count=" + itemList.size()); ProductPlan plan = new ProductPlan();
	 * plan.setCode(wbs); plan.setNameCn(customer);
	 * plan.setPlanQty(itemList.size()); plan.setProductlineCode("Y001");
	 *//*** delete plan **/

	/*
	 * productPlanService.deleteProductPlan(wbs);
	 * productPlanService.addProductPlan(plan);
	 * 
	 * int gasboxNum = 0; int seqIndex=0; for (ProductPlanSwitchgear switem :
	 * itemList) {
	 * 
	 * bomList = plmBomService.getSubBom(switem.getCode()); gasboxNum=0; seqIndex=0;
	 * for (ProductBom bom : bomList) { if(bom.getMaterialNo().indexOf("L")>0 ||
	 * bom.getMaterialNo().indexOf("T")>0) gasboxNum=gasboxNum+1;
	 * if(bom.getMaterialNo().indexOf("L")>0 || bom.getMaterialNo().indexOf("T")>0)
	 * { doWithBreaker(wbs, customer, switem,bom,plmBomService); }
	 * bom.setCode(switem.getCode()); bom.setSeqIndex(seqIndex);
	 * productBomService.addProductBom(bom); seqIndex++; }
	 * switem.setGasboxNum(gasboxNum); if(category.equalsIgnoreCase("DQC")) {
	 *//*** DQC-38.5 only single gasbox **//*
											 * 
											 * addDQCSwitchgear(switem);
											 * 
											 * }else { productPlanSwitchgearService.addProductPlanSwitchgear(switem);
											 * 
											 * } }
											 * 
											 * }
											 */
	private String getRootMaterial(String item) {
		int i = item.indexOf("T");
		if (i <= 0)
			return "";
		return item.substring(0, i);
	}

	private void addMesIssueBomMissed(String cabinetSN, String wbsCode) {
		/*
		 * MesIssue mesIssue= new MesIssue(); mesIssue.setWbs(wbsCode);
		 * mesIssue.setSn(cabinetSN); mesIssue.setCode(cabinetSN);
		 * mesIssue.setIssueCode(1); mesIssue.setCreateBy("MES");
		 * mesIssue.setCategory(0); mesIssue.setNameCn("BOM缺少");
		 * mesIssueService.addMesIssue(mesIssue);
		 */

	}

	public ProductPlan getProductPlan(ShopOrder item) {
		// String planCode=item.getShoporder();
		String planCode = item.getWbs();
		System.out.println("getProductPlan planCode=" + planCode);
		// planCode=planCode.replace(".", "");

		String wbsCode = item.getWbs();
		ProductPlan plan = productPlanService.findByCode(planCode);
		if (plan == null) {
			plan = new ProductPlan();
			plan.setCode(planCode);
			plan.setCreateBy("SAPMES");
			plan.setUpdateBy("SAPMES");
			plan.setPlanStartTime(getDateFromSAP(item.getPlannedStartDate(),true));
			plan.setPlanEndTime(getDateFromSAP(item.getPlannedEndDate(),false));
			/*** already approved **/
			plan.setStatus(ProductPlan.Status_Approved);
			plan.setFactoryCode("CJGF");

			plan.setProductlineCode("Y001");
			plan.setCreateDatetime(new Date());
			plan.setUpdateDatetime(new Date());
			plan.setNameCn(item.getWbsName());

			plan.setPlanQty(1);
			plan.setVersion(0);

			productPlanService.addProductPlan(plan);
			plan = productPlanService.findByCode(planCode);
		} else {
			/***
			 * due to many times download, if down plancabinet failed ,more and more
			 * plan_qty
			 **/
			plan.setPlanQty(plan.getPlanQty() + 1);
			productPlanService.updateProductPlan(plan);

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
			plan.setPlanStartTime(getDateFromSAP(item.getPlannedStartDate(),true));
			plan.setPlanEndTime(getDateFromSAP(item.getPlannedEndDate(),false));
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
	public Date getDateFromSAP(String dateStr, boolean startEnd) {
		if (StringUtils.isBlank(dateStr)) {
			System.out.println("getDateFromSAP is null");
			return null;
		}
		dateStr = dateStr.replace("T", " ");
		dateStr = dateStr.replace("Z", "");
		if(startEnd) {
		   dateStr = dateStr.replaceFirst("00", "01");
		}else {
			dateStr = dateStr.replaceFirst("00", "23");
		}
		System.out.println("getDateFromSAP dateStr=" + dateStr);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
		try {
			return sdf.parse(dateStr);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;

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
	/***breaker start ***/
	 @RequestMapping(value = "/qcBatchForcedStart.ef")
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
				System.out.println("bacth qc passed id["+i+"]="+ids[i]);
				
				
				//ProductPlanBreaker detail = productPlanBreakerService.findByCode(sn);
				ProductPlanBreaker detail = productPlanBreakerService.getById(Integer.valueOf(ids[i]));

				
				if (detail.getWorkingQty() == 0) {
					/**** 避免多次按下通过检测按钮 ***/
					detail.setWorkingQty( 1);
					
					// detail.setMesReported(1);
	                
					productPlanBreakerService.updateProductPlanBreaker(detail);
					

				}
				if(detail.getCreateBy().equalsIgnoreCase("SAPMes")) {
					SAPResponse rep=sapWebservice.sendStartEnd("start", detail.getSerialCode(),detail.getCode(),detail.getWbs(), "PA301","583-080-1350");
					if(!rep.getCode().equalsIgnoreCase("0")) {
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
	 /***breaker end **/
	 @RequestMapping(value = "/qcBatchForcedPassed.ef")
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
					detail.setCompleteQty( 1);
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
				
				if(detail.getCreateBy().equalsIgnoreCase("SAPMes")) {
					SAPResponse rep=sapWebservice.sendStartEnd("end", detail.getSerialCode(),detail.getCode(),detail.getWbs(), "PA301","583-080-1350");
					System.out.println("ret code="+rep.getCode()+","+rep.getMessage());
					if(!rep.getCode().equalsIgnoreCase("0")) {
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
	 
	 /***airbox **/
	 @RequestMapping(value = "/qcBatchForcedAirboxStart.ef")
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
					detail.setWorkingQty( 1);
					detail.setActualStartDatetime(new Date());
					detail.setStatus(ProductPlan.Status_Running);
					// detail.setMesReported(1);
	                
					productPlanSwitchgearService.updateProductPlanSwitchgear(detail);
					ProductPlan plan=productPlanService.findByCode(detail.getWbs());
					plan.setWorkingQty(plan.getWorkingQty()+1);
					if(plan.getWorkingQty()==0)plan.setActualStartTime(new Date());
					productPlanService.updateProductPlan(plan);

				}
				if(detail.getCreateBy().equalsIgnoreCase("SAPMes")) {
					SAPResponse rep=sapWebservice.sendStartEnd("start", detail.getSerialCode(), detail.getCode(),detail.getWbs(),"PA302","583-054-1350");
					System.out.println("start  airbox mes="+rep.getCode() + ","+rep.getMessage());
					if(!rep.getCode().equalsIgnoreCase("0")) {
						Result result = new Result(Result.Success);
						result.setMessage(rep.getMessage());
						return com.alibaba.fastjson.JSON.toJSONString(result);
					}
					//System.out.println("start rep="+rep.getCode()+","+rep.getMessage());
				}
			}

			Result result = new Result(Result.Success);
			result.setMessage(getLocalErrorMessage(Result.Success));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	 
	 
	 	@RequestMapping(value = "/qcBatchForcedAirboxPassed.ef")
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
				sn=detail.getSerialCode();
				if (detail.getCompleteQty() == 0) {
					/**** 避免多次按下通过检测按钮 ***/
					detail.setCompleteQty( 1);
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
					if(productPlan.getCompleteQty()==productPlan.getPlanQty()) {
						productPlan.setActualEndTime(new Date());
						productPlan.setStatus(ProductPlan.Status_Completed);
					}
					  

					productPlan.setUpdateBy(user.getUserCode());
					productPlan.setUpdateDatetime(new Date());
					productPlanService.updateProductPlan(productPlan);

				}
				if(detail.getCreateBy().equalsIgnoreCase("SAPMes")) {
					SAPResponse rep=sapWebservice.sendStartEnd("end", sn, detail.getCode(),detail.getWbs(),"PA302","583-054-1350");
					System.out.println("ret code="+rep.getCode()+","+rep.getMessage());
					if(!rep.getCode().equalsIgnoreCase("0")) {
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
	 	
	 	@RequestMapping(value = "/sendAirboxQuality.ef")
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
				if (naiya != 0 && heijian != 0 ) {				
					if (sangongwei != 2 && heijian != 2 ) {
						firstresult = "True";
					}else {
						firstresult = "False";
					}
					
					SAPResponse rep=sapWebservice.sendQualityRequest("583-054-1350", sfc, detail.getCode(),detail.getWbs(),firstresult, "DC_583-054_1", "583-054001-001");
					System.out.println("ret code="  + rep.getCode() + "," + rep.getMessage());				
					if(!rep.getCode().equalsIgnoreCase("0")) {
						Result result = new Result(Result.Success);
						result.setMessage(rep.getMessage());
						return com.alibaba.fastjson.JSON.toJSONString(result);
											
					}
				}else {
					System.err.println("Missing data");
				} 																
			}			
			Result result = new Result(Result.Success);
			result.setMessage(getLocalErrorMessage(Result.Success));
			return com.alibaba.fastjson.JSON.toJSONString(result);
			
	 	}
	 	
	 	@RequestMapping(value = "/sendBreakerQuality.ef")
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
				if(StringUtils.isBlank(ids[0]))continue;
				ProductPlanBreaker detail = productPlanBreakerService.getById(Integer.valueOf(ids[i]));				
				sfc = detail.getSerialCode();
				String code = detail.getCode();
				System.out.println("sfc = " + sfc);
				String firstresult = "";
				String resource = "";
				String group = "";
				String parameter = "";
				List<QcRecord> BreakerQ = qcRecordService.findByProductId(code.substring(0,14));
				List<String>  product_type = new ArrayList<>();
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
				if (Mohe != 0 && Jixie != 0 ) {
					
					if (Mohe != 2 && Jixie != 2) {
						firstresult = "True";
					}else {
						firstresult = "False";
					}
					
					SAPResponse rep=sapWebservice.sendQualityRequest(resource, sfc, detail.getCode(),detail.getWbs(),firstresult, group, parameter);
					System.out.println("ret code="  + rep.getCode() + "," + rep.getMessage());				
					if(!rep.getCode().equalsIgnoreCase("0")) {
						Result result = new Result(Result.Success);
						result.setMessage(rep.getMessage());
						return com.alibaba.fastjson.JSON.toJSONString(result);
											
					}
				}else {
					System.err.println("Miss data");
				} 
																
				
			}
			
			Result result = new Result(Result.Success);
			result.setMessage(getLocalErrorMessage(Result.Success));
			return com.alibaba.fastjson.JSON.toJSONString(result);
	 	}
	 	
	 	
	@RequestMapping(value = "/getDocumentWS.ef")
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
		DocumentWSResponse rep = sapWebservice.sendFirstCircuit(wbs);
		if(rep.getCode().equalsIgnoreCase("0")) {			
			ResultList[] resultList = rep.getResultList();
			String url = resultList[0].getUrl();
			System.err.println("chuanrudeurl = " + url );
			return url;			
		}
		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}
	
	@RequestMapping(value = "/readSchematicDiagram.ef")
	@ResponseBody
	public ModelAndView readSchematicDiagram() {
		ModelAndView mv = new ModelAndView("work/schematicDiagramList");
		return mv;
	}

	public static void main(String args[]) {
		XMHFSAPMesController mv = new XMHFSAPMesController();
		Date d1 = mv.getDateFromSAP("2023-03-06 00:00:00",false);
		System.out.println("d1=" + d1.getYear() + "," + d1.getMonth() + "," + d1.getDate());
	}

}
