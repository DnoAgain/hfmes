package com.proiot.product.controller;

import java.io.File;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.jws.WebParam;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.util.StatusPrinter;

import com.alibaba.druid.wall.violation.ErrorCode;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.service.impl.ProductlineServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plm.PLMBomService;
import com.proiot.product.service.ProductPlanService;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.product.service.impl.ProductPlanDetailseqflowServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.product.view.ProductPlanListExcelView;
import com.proiot.product.view.ProductPlanListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.domain.SwitchgearBom;
import com.proiot.switchgear.service.impl.ProductBomServiceImpl;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.switchgear.service.impl.SwitchgearBomServiceImpl;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/product")
public class ProductPlanController extends BaseController {
	@Autowired
	private ProductPlanServiceImpl productPlanService;

	@Autowired
	private FactoryServiceImpl factoryService;

	@Autowired
	private ProductlineServiceImpl productlineService;

	@Autowired
	private ProductPlanSwitchgearServiceImpl productplanSwitchgearService;

	@Autowired
	private ProductPlanDetailseqflowServiceImpl productplandetailseqflowService;

	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("ProductPlanController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductPlanController will destory");
	}

	@RequestMapping(value = "/productPlanList.ef")
	@ResponseBody
	public ModelAndView startPage() {
		ModelAndView mv = new ModelAndView("product/productPlanList");
		List statusList = basDictDataService.getDataListByTypeCode("PLAN_STATUS");
		mv.addObject("planStatusList", statusList);
		return mv;
		// return "product/productPlanList";
	}

	@RequestMapping(value = "/ajaxSearchProductPlanList2.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductPlanList2(HttpServletRequest request) {
		logger.info("ProductPlan Controller ajaxSearch ProductPlan List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		String plandate1 = request.getParameter("plandate1");
		String plandate2 = request.getParameter("plandate2");

		String actualdate1 = request.getParameter("actualdate1");
		String actualdate2 = request.getParameter("actualdate2");
		String statusSearch = request.getParameter("statusSearch");
		
		System.out.println("ajaxSearchProductPlanList code=" + code + ",plandate1=" + plandate1 + ",plandate1="
				+ plandate1 + ",plandate2=" + plandate2 + ",actualdate1=" + actualdate1 + ",actualdate2=" + actualdate2
				+ ",statusSearch=" + statusSearch + "startIndexStr=" + startIndexStr + "rowsPerPageStr="
				+ rowsPerPageStr + "orderProperty=" + orderProperty + "orderAsc=" + orderAsc);
		int startIndex = 0;
		int rowsPerPage = 20;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = productPlanService.findLikeCombindToPage2(code, plandate1, plandate2, actualdate1,
				actualdate2, statusSearch, startIndex, rowsPerPage, orderProperty, orderAsc);
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxSearchProductPlanList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchProductPlanList(HttpServletRequest request) {
		logger.info("ProductPlan Controller ajaxSearch ProductPlan List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = productPlanService.findLikeCombindToPage(code, nameCn, nameEn, startIndex, rowsPerPage,
				orderProperty, orderAsc);
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/importPlanList.ef")
	@ResponseBody
	public ModelAndView importPage() {
		ModelAndView mv = new ModelAndView("product/importProductPlanList");
		List statusList = basDictDataService.getDataListByTypeCode("PLAN_STATUS");
		mv.addObject("planStatusList", statusList);
		return mv;
		// return "product/productPlanList";
	}

	@RequestMapping(value = "/confirmImport.ef")
	@ResponseBody
	public PaginationSupport confirmImport(HttpServletRequest request) {
		logger.info("ProductPlan Controller confirmImport ProductPlan List----");

		String code = request.getParameter("code");
		if(StringUtils.isBlank(code)) {
			code="NBN";
			PaginationSupport page = productPlanService.findLikeCombindToPage(code, null, null,  0, 200,
					"code", "ASC");
		}
		code=code.replace(".", "");
		code=code.toUpperCase();
		PLMBomService plmBomService = new PLMBomService();
		ArrayList<String> wbsList= plmBomService.getWbsCodes(code);
		for(String wbs:wbsList) {
		importProductFromDesign(plmBomService,wbs);
		}
		System.out.println("import wbs=" + code);
		PaginationSupport page = productPlanService.findLikeCombindToPage(code, null, null,  0, 200,
				"code", "ASC");
		List retList = page.getItems();
		System.out.println("get wbs " +code + " size="+retList.size());
		return page;

	}

	@Autowired
	ProductPlanBreakerServiceImpl productPlanBreakerService;

	private void importProductFromDesign(PLMBomService plmBomService ,String wbs) {
		String taskNum = wbs + ".W120";
		String categoryCode = wbs.substring(9);
		System.out.println("importProductFromDesign="+wbs+",categoryCode="+categoryCode);
		String productType = productPlanService.getCategory(categoryCode);
		System.out.println("productType="+productType);
		if(StringUtils.isBlank(productType))return;
		int i = productType.indexOf("-");
		String category = productType.substring(0, i);
		String ratedVoltage = productType.substring(i + 1);
		//PLMBomService plmBomService = new PLMBomService();
		String customer = plmBomService.getCustomer(wbs);
		

		ArrayList<ProductBom> bomList = plmBomService.getSubBom(taskNum);
		ArrayList<ProductPlanSwitchgear> itemList = new ArrayList<ProductPlanSwitchgear>();
		for (ProductBom sw : bomList) {
			System.out.println(sw.getMaterialNo() + "," + sw.getMaterialDescription());
			/***add by clark, 20220917 **/
			if (sw.getMaterialDescription()==null)
				continue;
			if (sw.getMaterialDescription().equalsIgnoreCase("Dn"))
				continue;
			if (sw.getNameCn().indexOf("外壳")>=0)
				continue;
			ProductPlanSwitchgear item = new ProductPlanSwitchgear();
			
			item.setCode(sw.getMaterialNo());
			item.setSerialCode(item.getCode());
			item.setCombineType(sw.getMaterialDescription());
			item.setWbs(wbs);
			item.setProductCode(categoryCode);
			item.setCategory(category);
			item.setSolutionCode(sw.getRemarks());
			item.setRemark1(sw.getRemarks());
			item.setQty(1);
			item.setNameCn(sw.getNameCn());
			item.setRatedVoltage(Float.valueOf(ratedVoltage));
			item.setCustomerNameCn(customer);
			item.setCreateBy("IMPORTDES");
			itemList.add(item);
		}
		/***dowith DQS-40.5，commented by Clark 2022/06/21 **/
		/*if(categoryCode.equalsIgnoreCase("26")) {
			itemList=dowithProduct26(itemList);
		}*/

		System.out.println(
				"categoryCode=" + categoryCode + "customer=" + customer + ",itemList count=" + itemList.size());
		ProductPlan plan = new ProductPlan();
		plan.setCode(wbs);
		plan.setNameCn(customer);
		plan.setPlanQty(itemList.size());
		plan.setProductlineCode("Y001");
		/***delete plan **/
		productPlanService.deleteProductPlan(wbs);
		productPlanService.addProductPlan(plan);
		
		int gasboxNum = 0;
		int seqIndex=0;
		for (ProductPlanSwitchgear switem : itemList) {

			bomList = plmBomService.getSubBom(switem.getCode());
			gasboxNum=0;
			seqIndex=0;
			for (ProductBom bom : bomList) {
				if(bom.getMaterialNo().indexOf("L")>0 || bom.getMaterialNo().indexOf("T")>0)
					gasboxNum=gasboxNum+1;
				if(bom.getMaterialNo().indexOf("L")>0 || bom.getMaterialNo().indexOf("T")>0) {
					doWithBreaker(wbs, customer, switem,bom,plmBomService);
				}
				bom.setCode(switem.getCode());
				bom.setSeqIndex(seqIndex);
				productBomService.addProductBom(bom);
				seqIndex++;
			}
			switem.setGasboxNum(gasboxNum);
			if(category.equalsIgnoreCase("DQC")) {
				/***DQC-38.5 only single gasbox **/
				 
				  addDQCSwitchgear(switem);
				  
			}else {
			     productPlanSwitchgearService.addProductPlanSwitchgear(switem);
			     
			}
		}

	}
	
	private void doWithBreaker(String wbs,String customer,ProductPlanSwitchgear switem,ProductBom bom,PLMBomService plmBomService) {
		boolean isBreaker=false;
		String breakerCode="";
		if(bom.getMaterialNo().indexOf("L")>0 || bom.getMaterialNo().indexOf("T")>0) {
			
			ProductPlanBreaker breaker = new ProductPlanBreaker();
			breaker.setCreateBy("IMPORTDES");
			breaker.setCode(bom.getMaterialNo());
			breaker.setSerialCode(breaker.getCode());
			breaker.setWbs(wbs);
			breaker.setQty(1);
			breaker.setCustomerNameCn(customer);
			
			
			
				String temp= switem.getCombineType();
				temp=temp.toUpperCase();
			     int m=0;
			     for(int j=0;j<temp.length();j++) {
			    	       char c=temp.charAt(j);
			    	         /***V  ascii=86 **/
			    	       if(c==86) {
			    	    	        isBreaker=true;
			    	    	        m=m+1;
			    	    	        breaker.setCode(switem.getCode()+"V0"+m);
			    	    	        productPlanBreakerService.addProductPlanBreaker(breaker);
			    	    	        if(m==1)breakerCode=breaker.getCode();
			    	       }
			     }
				
			
			//ArrayList<ProductBom>breakerBomList = plmBomService.getSubBom(breaker.getCode());
			if(isBreaker==false)return;
			ArrayList<ProductBom>breakerBomList = plmBomService.getSubBom(bom.getMaterialNo());
			int breakBomSeq=0;
			for(ProductBom breakbom:breakerBomList) {
				breakBomSeq=breakBomSeq+1;
				//breakbom.setCode(breaker.getCode());
				breakbom.setCode(breakerCode);
				breakbom.setSeqIndex(breakBomSeq);
				productBomService.addProductBom(breakbom);
			}
		}
	}

	private ArrayList<ProductPlanSwitchgear> dowithProduct26(ArrayList<ProductPlanSwitchgear> itemList) {
		String remarks="";
		int i=0;
		int p=0;
		int lastP=0;
		int q=0;
		ArrayList<ProductPlanSwitchgear> retItemList=new ArrayList<ProductPlanSwitchgear>();
		ProductPlanSwitchgear currentItem=null;
		for(ProductPlanSwitchgear item:itemList ) {
			if(StringUtils.isBlank(item.getRemark1())) {
				 retItemList.add(item);
				 currentItem=null;
				continue;
			}
			remarks= item.getRemark1();
			i= remarks.indexOf("-");
			if(i<0) {
				 retItemList.add(item);
				 currentItem=null;
				continue;
			}
			p=Integer.valueOf(remarks.substring(0,i));
			if(lastP!=p) {
				  lastP=p;
				 currentItem=item;
				 
			}
			q=Integer.valueOf(remarks.substring(i+1));
			if(p>q && q>1) {
				currentItem.setCombineType(currentItem.getCombineType()+item.getCombineType());
			}
			if(p==q) {
				/***end loop **/
				if(currentItem!=null) {
					  currentItem.setCombineType(currentItem.getCombineType()+item.getCombineType());
					  currentItem.setGasboxNum(currentItem.getCombineType().length());
					  retItemList.add(currentItem);
				}
				lastP=0;
			}
		}
		return  retItemList;
	}

	private void addDQCSwitchgear(ProductPlanSwitchgear item) {
		
		String desc=item.getCombineType();
		int i=desc.lastIndexOf("-");
		String combineType=desc.substring(i+1);
		item.setCombineType(combineType);
		String  sn=item.getCode();
		/***DQC-38.5***/
		if(item.getProductCode().equalsIgnoreCase("30")) {
			productPlanSwitchgearService.addProductPlanSwitchgear(item);
		}else {
			if(desc.indexOf("AD")>0) {
				productPlanSwitchgearService.addProductPlanSwitchgear(item);
			}else {
				/**AS**/
				item.setCode(sn+".2-1");
				productPlanSwitchgearService.addProductPlanSwitchgear(item);
				item.setCode(sn+".2-2");
				productPlanSwitchgearService.addProductPlanSwitchgear(item);
			}
		}

	}

	@RequestMapping(value = "/ajaxUpdateProductPlan.ef")
	@ResponseBody
	public String ajaxUpdateProductPlan(HttpServletRequest request) {
		System.out.println("ProductPlan Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id")).intValue();
			ProductPlan productPlan = (ProductPlan) (productPlanService.getById(id));

			productPlan.setCode(code);
			productPlan.setNameCn(nameCn);
			productPlan.setNameEn(nameEn);

			productPlan.increaseVersion();
			productPlan.setUpdateDatetime(new Date());
			productPlanService.updateProductPlan(productPlan);
			logger.debug("updateproductPlan nameCn=" + nameCn + ",nameEn=" + nameEn + ",version="
					+ productPlan.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			ProductPlan productPlan = new ProductPlan();
			productPlan.setCode(code);
			productPlan.setNameCn(nameCn);
			productPlan.setNameEn(nameEn);
			productPlan.setVersion(1);
			productPlan.setUpdateDatetime(new Date());
			productPlan.setCreateDatetime(new Date());
			productPlanService.addProductPlan(productPlan);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteProductPlanes.ef")
	@ResponseBody
	public String ajaxDeleteProductPlanes(HttpServletRequest request) {
		System.out.println("ProductPlan controller :ajaxDelete ProductPlanes.ef ");
		String productPlanIdStr = request.getParameter("productPlanId");
		String[] productPlanIdStrs = StringUtils.split(productPlanIdStr, ",");
		String plancode = request.getParameter("plancode");
		for (int i = 0; i < productPlanIdStrs.length; i++) {
			System.out.println("productPlan controller :start delete rows  data productPlan:" + productPlanIdStrs[i]);
			int productPlanId = Integer.valueOf(productPlanIdStrs[i]).intValue();
			ProductPlan plan = productPlanService.getById(productPlanId);
			if (plan.getStatus() > 0)
				continue;

			List<ProductPlanSwitchgear> productplandetailList = productPlanSwitchgearService.findByWbs(plancode);
			System.out.println("ajax delete switchgear wbs=" + plancode + ",size=" + productplandetailList.size());
			for (ProductPlanSwitchgear ppd : productplandetailList) {
				int plandetailId = ppd.getId();
				productPlanSwitchgearService.deleteProductPlanSwitchgear(plandetailId);
				// productplandetailseqflowService.deleteProductPlanDetailseqflowByplandetailid(plandetailId);
			}

			// 删除productplandetail
			// productplandetailService.deleteProductPlanDetailByPlancode(plancode);
			// 删除productplan
			productPlanService.deleteProductPlan(productPlanId);

		}
		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/exportProductPlanListToExcel.ef")
	public ModelAndView exportProductPlanListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductPlanListToExcel  rowsPerPageStr:" + rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		List retList = productPlanService.findAllData(code, nameCn, nameEn, orderProperty, orderAsc);

		// return retList;
		ProductPlanListExcelView view = new ProductPlanListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductPlanListToPDF.ef")
	public ModelAndView exportProductPlanListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportProductPlanListToPDF   rowsPerPageStr:" + rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		List retList = productPlanService.findAllData(code, nameCn, nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;

		// you can do :ProductPlanListItext5PDFView view = new
		// ProductPlanListItext5PDFView(rectangle.rotate());

		ProductPlanListItext5PDFView view = new ProductPlanListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportProductPlanCurrentListToExcel.ef")
	public ModelAndView exportProductPlanCurrentListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductPlan current page  rowsPerPageStr:" + rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = productPlanService.findLikeCombindToPage(code, nameCn, nameEn, startIndex, rowsPerPage,
				orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount() + ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("productPlanList", page.getItems());
		md.setView(new ProductPlanListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportProductPlanCurrentListToPDF.ef")
	public ModelAndView exportProductPlanCurrentListToPDF(HttpServletRequest request) {
		Enumeration names = request.getHeaderNames();
		String userAgent = request.getHeader("user-agent");
		String osname = "";
		if (userAgent.indexOf("Windows") > 0) {
			osname = "windows";
		}
		if (userAgent.indexOf("Mac OS") > 0) {
			osname = "ios";
		}
		System.out.println("request from os:" + osname);
		/*
		 * request header:user-agent,Mozilla/5.0 (Windows NT 6.1; WOW64)
		 * AppleWebKit/537.36 (KHTML, like Gecko) Chrome/39.0.2171.95 Safari/537.36
		 * 
		 * request header:user-agent,Mozilla/5.0 (iPad; U; CPU OS 4_3_5 like Mac OS X;
		 * zh-cn) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8L1
		 * Safari/6533.18.5
		 */
		/*
		 * while(names.hasMoreElements()){ String ename= (String)(names.nextElement());
		 * System.out.println("request header:"+ename+","+request.getHeader(ename)); }
		 */

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportproductPlanCurrentListToPDF.ef    rowsPerPageStr:" + rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = productPlanService.findLikeCombindToPage(code, nameCn, nameEn, startIndex, rowsPerPage,
				orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount() + ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列
		// ProductPlanListItext5PDFView view = new
		// ProductPlanListItext5PDFView(rectangle.rotate());

		ProductPlanListItext5PDFView view = new ProductPlanListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("productPlanList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadProductPlanList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/**** 支持多文件同时上传 ***/
	@RequestMapping(value = "/ajaxUploadProductPlanList.ef")
	@ResponseBody
	public FileUploadError ajaxUploadProductPlanList(@RequestParam("file") MultipartFile[] files) {
		logger.info("ProductPlan Controller ajaxUploadProductPlanList.ef----");
		FileUploadError err = new FileUploadError();
		for (int i = 0; i < files.length; i++) {
			int uploadReturnCode = uploadProductPlanListByFile(files[i]);
			if (uploadReturnCode == SystemErrorCode.OK) {
				err.addUploadOKFile(files[i].getOriginalFilename());
			} else {
				err.addUploadFailedFile(files[i].getOriginalFilename());
				err.addUploadFailedErr(uploadReturnCode);
			}
		}
		if (err.getFailedUploadList().size() > 0) {
			err.setCode(SystemErrorCode.UPLOAD_FAILED);
		} else {
			err.setCode(SystemErrorCode.OK);
		}
		return err;

	}

	public int uploadProductPlanListByFile(MultipartFile file) {
		logger.info("uploadproductPlanListByFile.ef----");

		try {

			if (!file.isEmpty()) {
				logger.info("ProductPlanController ajaxUpload ProductPlan List.ef- is not empty ,file name:"
						+ file.getName() + "," + file.getContentType() + ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				////
				XSSFWorkbook wb = new XSSFWorkbook(file.getInputStream());
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				ArrayList<String> itemCodes = new ArrayList<String>();
				String itemSn = "";
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell(i));
					logger.debug("uploadproductPlanListByFile  title:" + title[i]);
				}
				if (rowNum > 2) {
					for (int i = 2; i <= rowNum; i++) {
						row = sheet.getRow(i);
						addProductPlan(row);
						String itemSN = addProductSwitchGear(row);
						if (StringUtils.isNotBlank(itemSN)) {
							itemCodes.add(itemSN);
						}
					}
				}

				doWithBoms(itemCodes);

				/** end add swithgear_bom **/

			}
		} catch (Exception e) {
			e.printStackTrace();
			Class exceptionClass = e.getClass();
			System.out.println("upload exception class:" + exceptionClass.getSimpleName());
			return SystemErrorCode.UPLOAD_FILETYPE_FAILED;
		}

		return SystemErrorCode.OK;

	}

	private void addProductPlan(Row row) {
		ProductPlan productPlan = new ProductPlan();
		String planCode = getCellFormatValue(row.getCell(0)).trim();
		System.out.println("Add productplan code=" + planCode);
		if (StringUtils.isBlank(planCode))
			return;
		productPlan.setCode(planCode);
		productPlan.setUpdateDatetime(new Date());
		productPlan.setCreateDatetime(new Date());
		productPlan.setProductlineCode("Y001");
		if (!StringUtils.isBlank(productPlan.getCode())) {
			System.out.println("productPlan:" + productPlan.toString());
			productPlanService.addProductPlan(productPlan);
		}
	}

	private String addProductSwitchGear(Row row) throws ParseException {
		String planCode = getCellFormatValue(row.getCell(0)).trim();
		if (StringUtils.isBlank(planCode))
			return "";
		String desc = getCellFormatValue(row.getCell(4));
		String itemCode = getCellFormatValue(row.getCell(3));
		String productType = planCode.substring(10, 12);
		System.out.println(
				"addProductSwitchGear planCode=" + planCode + ",productType=" + productType + ",sn=" + itemCode);

		if (!(itemCode.indexOf("G") >= 0))
			return "";

		productType = productPlanService.getCategory(productType);

		ProductPlanSwitchgear item = new ProductPlanSwitchgear();

		// DecimalFormat df = new DecimalFormat("#");
		// itemCode= df.format(itemCode);
		if (StringUtils.isBlank(itemCode))
			return "";
		item.setWbs(planCode);
		System.out.println("add productplan sw itemCode=" + itemCode);
		item.setCode(itemCode);
		item.setNameCn(getCellFormatValue(row.getCell(4)));
		// item.setNameEn(getCellFormatValue(row.getCell(4)));
		// item.setSerialTypeName(getCellFormatValue(row.getCell(5)));
		// item.setSerialType((int)(Float.valueOf(trimCode(getCellFormatValue(row.getCell(6)))).floatValue()));
		item.setQty(1);
		int i = productType.indexOf("-");
		item.setCategory(productType.substring(0, i));
		item.setRatedVoltage(Float.valueOf(productType.substring(i + 1)));
		i = itemCode.indexOf("G");
		item.setSwitchNo(itemCode.substring(i));
		int gasboxNum = productPlanService.getGasboxNum(item.getNameCn());
		item.setGasboxNum(gasboxNum);
		item.setCombineType("N");
		item.setCreateDatetime(new Date());
		item.setUpdateDatetime(new Date());
		item.setVersion(0);
		item.setCreateBy("import");
		item.setUpdateBy("import");
		// item.setSeq((int)(Float.valueOf(getCellFormatValue(row.getCell(10))).floatValue()));
		// item.setPlanStartDatetime(getDateFormat(getCellFormatValue(row.getCell(8))+"
		// 00:01"));
		// item.setPlanEndDatetime(getDateFormat(getCellFormatValue(row.getCell(9))+ "
		// 23:59") );
		productPlanSwitchgearService.addProductPlanSwitchgear(item);
		ProductPlan plan = productPlanService.findByCode(planCode);
		plan.setPlanQty(plan.getPlanQty() + 1);
		plan.setPlanStartTime(item.getPlanStartDatetime());
		plan.setPlanEndTime(item.getPlanEndDatetime());
		productPlanService.updateProductPlan(plan);
		return itemCode;

	}

	private void doWithBoms(ArrayList<String> itemSNList) {
		PLMBomService plmBomService = new PLMBomService();
		String materialCode = "";
		for (String sn : itemSNList) {

			ProductPlanSwitchgear switchgear = productplanSwitchgearService.findByCode(sn);
			if (switchgear == null)
				continue;

			String materialNum = "";
			int seqIndex = 0;
			ArrayList<ProductBom> fBomList = plmBomService.getSubBom(sn);

			for (ProductBom bom : fBomList) {
				materialCode = bom.getMaterialNo();
				System.out.println("1--ready to add sn" + sn + ",mater=" + materialCode);

				if (materialCode.indexOf(sn) < 0)
					continue;
				if (!(materialCode.indexOf("L") > 0 || materialCode.indexOf("T") > 0))
					continue;
				System.out.println("2--ready to add sn" + sn + ",mater=" + materialCode);
				bom.setCode(sn);

				bom.setSeqIndex(seqIndex);

				productBomService.addProductBom(bom);
				seqIndex++;
			}

		}
		try {
			plmBomService.closeDB();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Autowired
	private ProductBomServiceImpl productBomService;

	/**
	 * DateFormate 2019.11.27
	 * 
	 * @throws ParseException
	 ***/
	private Date getDateFormat(String src) throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd HH:mm");
		return sdf.parse(src);
	}

	public String trimCode(String source) {
		String des[] = StringUtils.split(source, ".");
		return des[0];
	}

	@RequestMapping(value = "/updateStatus.ef")
	@ResponseBody
	public String updateDownStatus(HttpServletRequest request) {
		String idStr = request.getParameter("cellvalue");
		String status = request.getParameter("status");
		System.out.println("updateDownStatus idStr=" + idStr + ",status=" + status);
		ProductPlan productPlan = productPlanService.getById(Integer.parseInt(idStr));
		if (status.equals("1")) {
			/**** 下发 ***/
			productPlan.setStatus(1);
			productPlanService.updateProductPlan(productPlan);
		}
		if (status.equals("4")) {
			/** 终止 *****/
			productPlan.setStatus(4);
			productPlanService.updateProductPlan(productPlan);
		}

		if (status.equals("5")) {
			/**** 从生产中，暂停 ***/
			productPlan.setStatus(5);
			productPlanService.updateProductPlan(productPlan);
		}

		if (status.equals("0")) {
			/***
			 * 新建，取消下发
			 ***/
			productPlan.setStatus(0);
			productPlanService.updateProductPlan(productPlan);
		}

		if (status.equals("2")) {
			/***
			 * 重启生产
			 ***/
			productPlan.setStatus(2);
			productPlanService.updateProductPlan(productPlan);
		}
		return null;
	}

	@RequestMapping(value = "/productPlanEdit.ef")
	@ResponseBody
	public ModelAndView ajaxEditProductPlan(HttpServletRequest request) {
		System.out.println("ProductPlan controller :productPlanEdit.ef ");

		ModelAndView mv = new ModelAndView("/product/productPlanEdit");
		String idStr = request.getParameter("id");

		List<Factory> factoryList = factoryService.getAllFactoryList();
		System.out.println("startPage factory size:" + factoryList.size());
		mv.addObject("factoryList", factoryList);

		if (StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)) {
			ProductPlan productPlan = new ProductPlan();
			mv.addObject("productPlan", productPlan);
			List productlineList = productlineService.getProductlinesByFactory(factoryList.get(0).getCode());
			mv.addObject("productlineList", productlineList);
		} else {
			int id = Integer.valueOf(idStr).intValue();
			ProductPlan productPlan = productPlanService.getById(id);
			mv.addObject("productPlan", productPlan);
			List productlineList = productlineService.getProductlinesByFactory(productPlan.getFactoryCode());
			mv.addObject("productlineList", productlineList);
		}

		return mv;
	}

	@RequestMapping(value = "/productPlanCopy.ef")
	@ResponseBody
	public ModelAndView ajaxEditProductCopy(HttpServletRequest request) {
		System.out.println("ajaxEditProductCopy productPlan");
		ModelAndView mv = new ModelAndView("/product/productPlanEdit");
		String idStr = request.getParameter("id");

		List<Factory> factoryList = factoryService.getAllFactoryList();
		System.out.println("startPage factory size:" + factoryList.size());
		mv.addObject("factoryList", factoryList);

		int id = Integer.valueOf(idStr).intValue();
		ProductPlan productPlan = productPlanService.getById(id);

		productPlan.setId(0);
		productPlan.setStatus(ProductPlan.Status_New);

		mv.addObject("productPlan", productPlan);
		List productlineList = productlineService.getProductlinesByFactory(productPlan.getFactoryCode());
		mv.addObject("productlineList", productlineList);
		mv.addObject("oldProductPlan", productPlan.getCode());

		return mv;
	}

	@RequestMapping(value = "/ajaxSaveProductPlan.ef")
	@ResponseBody
	public String ajaxSaveProductPlan(@Valid ProductPlan productPlan, BindingResult bindingResult,
			HttpServletRequest request) {
		logger.debug("update ProductPlan  to update :=" + productPlan.toString());

		System.out.println("ajaxSaveProductPlan productPlan=" + productPlan);
		if (bindingResult.hasErrors()) {
			Result result = new Result();
			result.setResultCode("ValidationError");
			result.setMessage(getLocalMessage("ValidationError"));
			List<FieldError> errList = bindingResult.getFieldErrors();
			ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
			for (FieldError fieldError : errList) {
				String errCode = "productPlan." + fieldError.getField() + "." + fieldError.getCode();
				// System.out.println("errCode=="+errCode);

				BaseError basErr = new BaseError();
				basErr.setFieldName(fieldError.getField());
				basErr.setCodeName(fieldError.getCode());
				basErr.setDescription(getLocalMessage(errCode));
				baseErrList.add(basErr);

			}
			if (baseErrList.size() > 0) {
				result.setBaseErrors(baseErrList);
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}

		if (productPlan.getId() <= 0) {
			User user = (User) (request.getSession().getAttribute("user"));
			String oldProductPlan = request.getParameter("oldProductPlan");
			productPlan.setCreateBy(user.getUserCode());
			productPlan.setUpdateBy(user.getUserCode());

			productPlan.setPlanQty(Integer.valueOf(request.getParameter("planQty")));
			Result result = productPlanService.addProductPlan(productPlan);
			System.out.println("ajaxSaveProductPlan oldProductPlan=" + oldProductPlan);

			if (!StringUtils.isBlank(oldProductPlan)) {
				/** 计划单复制 ****/
				List<ProductPlanSwitchgear> productPlanDetaillist = productplanSwitchgearService
						.findByWbs(oldProductPlan);
				System.out.println("ajaxSaveProductPlan productPlanDetaillist" + productPlanDetaillist);
				int i = 0;
				for (ProductPlanSwitchgear pd : productPlanDetaillist) {
					i++;
					ProductPlanSwitchgear productplandetail = new ProductPlanSwitchgear();
					productplandetail.setCode(productPlan.getCode() + "00" + i + "");
					// productplandetail.setPlanCode(productPlan.getCode());
					productplandetail.setWbs(productPlan.getCode());

					productplandetail.setProductCode(pd.getProductCode());
					productplandetail.setQty(pd.getQty());

					productplandetail.setCompleteQty(0);
					productplandetail.setNameCn(pd.getNameCn());
					productplandetail.setNameEn(pd.getNameEn());
					productplandetail.setCreateBy(user.getUserCode());
					productplandetail.setUpdateBy(user.getUserCode());

					productplandetail.setCustomerNameCn(pd.getCustomerNameCn());
					productplandetail.setOrderNo(pd.getOrderNo());
					productplandetail.setRatedCurrent(pd.getRatedCurrent());
					productplandetail.setRatedVoltage(pd.getRatedVoltage());
					productplandetail.setHeight(pd.getHeight());
					productplandetail.setDepth(pd.getDepth());

					productplandetail.setWeight(pd.getWeight());

					/**** 开始复制参数 ***/

					/**** 结束复制参数 ***/
					productplanSwitchgearService.addProductPlanSwitchgear(productplandetail);

				}

			}
			/***** 复制环网柜明细 ***/
			// copyProductPlanRingsAccording(oldProductPlan,productPlan);
			/** 复制开关柜 **/
			copySwitchgear(oldProductPlan, productPlan);
			result.setMessage(getLocalMessage(result.getResultCode()));

			return com.alibaba.fastjson.JSON.toJSONString(result);
		} else {
			ProductPlan productPlanEdit = (ProductPlan) (productPlanService.getById(productPlan.getId()));
			if (productPlanEdit.getVersion() != productPlan.getVersion()) {
				Result result = new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
			String oldPlanCode = productPlanEdit.getCode();
			String newPlanCode = productPlan.getCode();
			productPlanEdit.setId(productPlan.getId());
			productPlanEdit.setCode(productPlan.getCode());
			productPlanEdit.setCustomerOrder(productPlan.getCustomerOrder());
			productPlanEdit.setNameCn(productPlan.getNameCn());
			productPlanEdit.setNameEn(productPlan.getNameEn());
			// productPlanEdit.setCreateBy(productPlan.getCreateBy());
			productPlanEdit.setUpdateBy(productPlan.getUpdateBy());
			// productPlanEdit.setCreateDatetime(productPlan.getCreateDatetime());
			productPlanEdit.setUpdateDatetime(productPlan.getUpdateDatetime());
			productPlanEdit.setVersion(productPlan.getVersion());
			productPlanEdit.setActualStartTime(productPlan.getActualStartTime());
			productPlanEdit.setActualEndTime(productPlan.getActualEndTime());
			productPlanEdit.setStatus(productPlan.getStatus());
			productPlanEdit.setFactoryCode(productPlan.getFactoryCode());
			productPlanEdit.setProductlineCode(productPlan.getProductlineCode());
			productPlanEdit.setPlanStartTime(productPlan.getPlanStartTime());
			productPlanEdit.setPlanEndTime(productPlan.getPlanEndTime());

			// productPlanEdit.setCode(productPlan.getCode());
			// productPlanEdit.setNameCn(productPlan.getNameCn());
			// productPlanEdit.setNameEn(productPlan.getNameEn());
			productPlanEdit.increaseVersion();
			productPlanEdit.setUpdateDatetime(new Date());
			User user = (User) (request.getSession().getAttribute("user"));
			productPlanEdit.setUpdateBy(user.getUserCode());

			Result result = productPlanService.updateProductPlan(productPlanEdit);

			if (!oldPlanCode.equalsIgnoreCase(newPlanCode)) {
				productPlanService.changePlanCode(oldPlanCode, newPlanCode);

			}
			result.setMessage(result.getResultCode());
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	}

	@Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;

	private void copySwitchgear(String oldProductPlan, ProductPlan productPlan) {
		if (!StringUtils.isBlank(oldProductPlan)) {
			/** 计划单开关柜复制 ****/
			List<ProductPlanSwitchgear> switchgearList = productPlanSwitchgearService.findByWbs(oldProductPlan);
			System.out.println("ajaxSaveProductPlan productPlanDetaillist" + switchgearList);
			int i = 0;
			for (ProductPlanSwitchgear switchgear : switchgearList) {
				i++;
				ProductPlanSwitchgear item = new ProductPlanSwitchgear();
				item.setId(switchgear.getId());
				item.setCode(productPlan.getCode() + "_" + i);
				item.setNameCn(switchgear.getNameCn());
				item.setNameEn(switchgear.getNameEn());
				item.setCreateBy(switchgear.getCreateBy());
				item.setUpdateBy(switchgear.getUpdateBy());
				item.setCreateDatetime(switchgear.getCreateDatetime());
				item.setUpdateDatetime(switchgear.getUpdateDatetime());
				item.setVersion(switchgear.getVersion());
				item.setQty(switchgear.getQty());
				item.setWbs(productPlan.getCode());
				item.setOrderNo(switchgear.getOrderNo());
				item.setCompleteQty(0);
				item.setWorkingQty(0);
				item.setCustomerNameCn(switchgear.getCustomerNameCn());
				item.setHeight(switchgear.getHeight());
				item.setDepth(switchgear.getDepth());
				item.setWeight(switchgear.getWeight());
				item.setWidth(switchgear.getWidth());
				item.setRatedVoltage(switchgear.getRatedVoltage());
				item.setRatedCurrent(switchgear.getRatedCurrent());
				item.setRatedShorttimeWithstandCurrent(switchgear.getRatedShorttimeWithstandCurrent());

				item.setSerialType(switchgear.getSerialType());
				item.setRateFrquency(switchgear.getRateFrquency());
				item.setRatedShortcircuitBreakingCurrent(switchgear.getRatedShortcircuitBreakingCurrent());

				item.setRatedShortcircuitMakingPeakCurrent(switchgear.getRatedShortcircuitMakingPeakCurrent());

				item.setRatedPeakWithstandPeakCurrent(switchgear.getRatedPeakWithstandPeakCurrent());

				item.setRatedShorttimeWithstandCurrent(switchgear.getRatedShorttimeWithstandCurrent());

				item.setRatedShortDuration(switchgear.getRatedShortDuration());

				item.setRatedLightningImpulseWithstandPhaseVoltage(
						switchgear.getRatedLightningImpulseWithstandPhaseVoltage());

				item.setRatedLightningImpulseWithstandAcrossVoltage(
						switchgear.getRatedLightningImpulseWithstandAcrossVoltage());

				item.setRatedPowerfrequencyWithstandPhaseVoltage(
						switchgear.getRatedPowerfrequencyWithstandPhaseVoltage());

				item.setRatedPowerfrequencyWithstandAcrossVoltage(
						switchgear.getRatedPowerfrequencyWithstandAcrossVoltage());

				item.setRatedPowerfrequencyWithstandVoltage(switchgear.getRatedPowerfrequencyWithstandVoltage());

				item.setRatedVoltageAuxiliary(switchgear.getRatedVoltageAuxiliary());

				item.setSeq(switchgear.getSeq());

				item.setPlanStartDatetime(productPlan.getPlanStartTime());
				item.setPlanEndDatetime(productPlan.getPlanEndTime());

				item.setRemark1(switchgear.getRemark1());
				item.setRemark2(switchgear.getRemark2());

				item.setStatus(productPlan.getStatus());

				item.increaseVersion();
				item.setUpdateDatetime(new Date());
				item.setUpdateBy(productPlan.getUpdateBy());

				item.setCreateBy(productPlan.getUpdateBy());
				item.setCreateDatetime(new Date());

				productPlanSwitchgearService.addProductPlanSwitchgear(item);

			}

		}

	}

	public String getLocalMessage(String messageCode) {
		Locale myLocale = Locale.SIMPLIFIED_CHINESE;
		ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message", myLocale);
		return bundle.getString(messageCode);
	}

}
