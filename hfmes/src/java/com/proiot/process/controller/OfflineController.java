package com.proiot.process.controller;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.StringTokenizer;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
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

import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
//import com.proiot.process.domain.ProductBomInstalled;
import com.proiot.process.domain.ProductWorkingHistory;
import com.proiot.process.domain.ProductWorkingParts;
//import com.proiot.process.service.impl.ProductBomInstalledServiceImpl;
import com.proiot.process.service.impl.ProductWorkingHistoryServiceImpl;
import com.proiot.process.service.impl.ProductWorkingPartsServiceImpl;
import com.proiot.process.service.impl.ProductWorkingServiceImpl;
import com.proiot.product.domain.LoadProduct;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.domain.Supplier;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.bas.service.impl.SupplierServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.product.service.ProductPlanDetailOutputService;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.product.view.ProductPlanDetailOutputListExcelView;
import com.proiot.product.view.ProductPlanDetailOutputListItext5PDFView;
import com.proiot.qc.service.impl.QcRecordServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.ProductBominstall;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductBomServiceImpl;
import com.proiot.switchgear.service.impl.ProductBominstallServiceImpl;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.swprocess.domain.ProductSeqConst;
import com.proiot.utils.spring.PaginationSupport;
import com.proiot.webservice.XMHFWebservice;

@Controller
@RequestMapping(value = "/process")
public class OfflineController extends BaseController {
	@Autowired
	private ProductPlanDetailOutputServiceImpl productPlanDetailOutputService;

	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;

	@Autowired
	PlcStatusServiceImpl plcStatusService;

	@PostConstruct
	public void register() {
		logger.debug("OfflineController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end OfflineController will destory");
	}

	@Autowired
	LoadProductServiceImpl loadProductService;
	@Autowired
	ProductPlanSwitchgearServiceImpl productSwitchgearService;

	@RequestMapping(value = "/startOffline.ef")
	@ResponseBody
	public ModelAndView startPage(HttpServletRequest request) {
		List<ProductlineWorkstation> wkList = productlineWorkstationService.getAllAssembleStations();
		ModelAndView mv = new ModelAndView("swprocess/offline");

		User user = (User) request.getSession().getAttribute("user");
		if (user.getUserCode().equalsIgnoreCase("clark")) {
			mv.addObject("superroot", 1);
		} else {
			mv.addObject("superroot", 0);
		}

		List<ProductlineWorkstation> wks = productlineWorkstationService.getWorkstationsForOffline();
		mv.addObject("wks", wks);

		return mv;
	}

	/**** for changjiang ***/
	@Autowired
	ProductPlanServiceImpl productPlanService;
	
	@Autowired
	private XMHFWebservice sapHFWebservice;

	@RequestMapping(value = "/confirmOffline.ef")
	@ResponseBody
	public synchronized String confirmOffline(ProductPlanDetailOutput productPlanDetailOutput,
			HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		

		String bars[] = request.getParameterValues("scanbar");
		String sn1 = request.getParameter("productsn1");

		System.out.println("code1:"+sn1);
		
		String sn2 = request.getParameter("productsn2");
		String sn3 = request.getParameter("productsn3");
		String sn4 = request.getParameter("productsn4");

		saveOffline(sn1, bars, user.getUserCode());
		saveOffline(sn2, bars, user.getUserCode());
		saveOffline(sn3, bars, user.getUserCode());
		saveOffline(sn4, bars, user.getUserCode());
		String mac=request.getParameter("wkmacAddr");
		int macAddr=Integer.valueOf(mac);
		ProductlineWorkstation wk=productlineWorkstationService.getbyMacAddr(macAddr);
		
		//send baogong
		System.out.println("code:"+sn1);
		ProductPlanSwitchgear switem = productSwitchgearService.findByCode(sn1);
		
		
		
		String wbs = switem.getWbs();
		String vornd = "0010";
		String arbpl = switem.getSolutionCode();
		String usercode = user.getUserCode();
		
		//报工时间
		LocalDate today = LocalDate.now(); // 获取当前日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // 定义日期格式
        String budat = today.format(formatter); // 格式化日期
        System.out.println(budat); // 打印日期
					
		sapHFWebservice.sendhfEnd(wbs,vornd,arbpl,usercode,budat);
//		if(wk!=null) {
//			wk.setNextSeqmac(-1);
//			wk.setNextSeqcode("");
//			wk.setNextWks("");
//			wk.setUpdateBy("confirmOffline"+user.getUserCode());
//			productlineWorkstationService.updateProductlineWorkstation(wk);
//		}
		
		
		
		

		Result result = new Result(Result.Success);
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	/** save offline info **/
	public void saveOffline(String sn, String bars[], String userCode) {

		if (StringUtils.isBlank(sn)) {
			return;
		}
		ProductPlanDetailOutput onlineProduct = productPlanDetailOutputService.findByCode(sn);

		int platformCode = onlineProduct.getPlatformCode();

		onlineProduct.setCompleted(1);
		onlineProduct.setCompleteDatetime(new Date());

		productPlanDetailOutputService.updateProductPlanDetailOutput(onlineProduct);

		LoadProduct lp = loadProductService.getByPlatformAndSn(platformCode, sn);
		if (lp != null) {
			
			loadProductService.deleteLoadProduct(lp.getId());
		}

		ProductPlanSwitchgear switem = productSwitchgearService.findByCode(sn);
		if (switem != null) {
			switem.setWorkingQty(0);
			switem.setActualEndDatetime(new Date());
			switem.setCompleteQty(1);

			switem.setStatus(ProductPlan.Status_Completed);
			switem.setUpdateBy(userCode);

			productSwitchgearService.updateProductPlanSwitchgear(switem);

			ProductPlan productPlan = productPlanService.findByCode(switem.getWbs());

			productPlan.setUpdateBy(userCode);
			productPlan.setUpdateDatetime(new Date());
			productPlanService.updateProductPlan(productPlan);
			productPlanService.updateWorkingQty(productPlan.getCode());
			productPlanService.updateCompleteQty(productPlan.getCode());

		}

		PlcStatus plcStatus = plcStatusService.getByPlatformCode(platformCode);
		if (plcStatus != null) {
			int operateMacaddr = plcStatus.getMacAddr();
			String planCode = switem.getWbs();
			updateProductBomList(planCode, sn, bars, operateMacaddr);
			
		}

	}
	
	/***do manul complete product **/
	@RequestMapping(value = "/confirmMaualOffline.ef")
	@ResponseBody
	public synchronized String confirmMaunalOffline(ProductPlanDetailOutput productPlanDetailOutput,
			HttpServletRequest request) {
		String ids= request.getParameter("productids");
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		if(StringUtils.isBlank(ids)) {
			Result result = new Result();
			result.setResultCode(Result.NoDataFound);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		StringTokenizer es =new StringTokenizer (ids,",");
		while(es.hasMoreElements()) {
			String idstr=(String) es.nextElement();
			System.out.println("confirm manual offline airebox="+idstr);
			saveOffline(Integer.valueOf(idstr), user.getUserCode());
			
		}
		
		Result result = new Result(Result.Success);
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	
	@Autowired
	private ProductBominstallServiceImpl productBominstallService;
	
	@Autowired
	private QcRecordServiceImpl QcRecordService;
	
	/***do manul complete product **/
	@RequestMapping(value = "/abnormalOffline.ef")
	@ResponseBody
	public synchronized String abnormalOffline(ProductPlanDetailOutput productPlanDetailOutput,
			HttpServletRequest request) {
		String id= request.getParameter("productsn1");
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		if(StringUtils.isBlank(id)) {
			Result result = new Result();
			result.setResultCode(Result.NoDataFound);
			result.setMessage(getLocalMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
	
		
		
		ProductBominstall bominstall =  productBominstallService.findByCode(id);
		
		if(bominstall==null) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("气箱没有安装物料是否下线？");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		if(bominstall.getOline()!=1||bominstall.getJigou()!=1||bominstall.getKaiguan()!=1||bominstall.getTongpai()!=1)
		{
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("物料未安装完成是否下线？");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		
		if(QcRecordService.findnoqc(id,"ST28")==null)
		{
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("存在机械特性检测不合格确定下线？");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		if(QcRecordService.findnoqc(id,"ST29")==null)
		{
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("存在回路电阻检测不合格或者未检测确定下线？");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		if(QcRecordService.findnoqc(id,"ST11")==null)
		{
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("存在局放检测不合格或者未检测确定下线？");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		if(QcRecordService.findokMOHEqc(id)==null)
		{
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("存在磨合检测不合格确定下线？");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		
		Result result = new Result(Result.Success);
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	
	/** save offline info **/
	public void saveOffline(int productId, String userCode) {
		ProductPlanSwitchgear switem = productSwitchgearService.getById(productId);
		String sn= switem.getCode();
		if (StringUtils.isBlank(sn)) {
			return;
		}
		ProductPlanDetailOutput onlineProduct = productPlanDetailOutputService.findByCode(sn);
		int platformCode=-1;
        if(onlineProduct!=null) {
		    platformCode = onlineProduct.getPlatformCode();
        
		onlineProduct.setCompleted(1);
		onlineProduct.setCompleteDatetime(new Date());
         System.out.println("saveOffline case 1---");
		productPlanDetailOutputService.updateProductPlanDetailOutput(onlineProduct);
        }
		LoadProduct lp = loadProductService.getByPlatformAndSn(platformCode, sn);
		if (lp != null) {
			lp.setSerialCode("");
			lp.setUpdateBy(userCode);
			lp.setUpdateDatetime(new Date());
			loadProductService.updateLoadProduct(lp);
		}

		  System.out.println("saveOffline case 2---");
		if (switem != null) {
			switem.setWorkingQty(0);
			switem.setActualEndDatetime(new Date());
			switem.setCompleteQty(1);

			switem.setStatus(ProductPlan.Status_Completed);
			switem.setUpdateBy(userCode);

			productSwitchgearService.updateProductPlanSwitchgear(switem);
			  System.out.println("saveOffline case 3---");
			ProductPlan productPlan = productPlanService.findByCode(switem.getWbs());

			productPlan.setUpdateBy(userCode);
			productPlan.setUpdateDatetime(new Date());
			productPlanService.updateProductPlan(productPlan);
			productPlanService.updateWorkingQty(productPlan.getCode());
			productPlanService.updateCompleteQty(productPlan.getCode());
			  System.out.println(" saveOffline case 4---");
		}

		System.out.println(" saveOffline case 5---");

	}

	@RequestMapping(value = "/cancelOffline.ef")
	@ResponseBody
	public synchronized String cancelOffline(ProductPlanDetailOutput productPlanDetailOutput,
			HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		ProductPlanDetailOutput onlineProduct = productPlanDetailOutputService
				.findByCode(productPlanDetailOutput.getCode());

		if (onlineProduct == null) {
			Result result = new Result("OnlineProduct.NoDistribute");
			result.setMessage(getLocalErrorMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		if (onlineProduct.getCompleted() == 0) {
			Result result = new Result("OnlineProduct.HasNotComplete");
			result.setMessage(getLocalErrorMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		int platformCode = onlineProduct.getPlatformCode();
		String sn = onlineProduct.getCode();

		LoadProduct lp = loadProductService.getByPlatform(platformCode);
		if (lp != null) {
			lp.setSerialCode(sn);
			lp.setUpdateBy(user.getUserCode());
			lp.setUpdateDatetime(new Date());
			loadProductService.updateLoadProduct(lp);
		}

		onlineProduct.setCompleted(0);
		onlineProduct.setCompleteDatetime(null);
		productPlanDetailOutputService.updateProductPlanDetailOutput(onlineProduct);

		ProductPlanSwitchgear switem = productSwitchgearService.findByCode(sn);
		switem.setWorkingQty(1);
		switem.setActualEndDatetime(null);
		switem.setCompleteQty(0);
		switem.setUpdateBy(user.getUserCode());
		switem.setStatus(ProductPlan.Status_Running);
		productSwitchgearService.updateProductPlanSwitchgear(switem);

		ProductPlan productPlan = productPlanService.findByCode(switem.getWbs());

		productPlan.setUpdateBy(user.getUserCode());
		productPlan.setUpdateDatetime(new Date());
		productPlanService.updateProductPlan(productPlan);
		productPlanService.updateWorkingQty(productPlan.getCode());
		productPlanService.updateCompleteQty(productPlan.getCode());

		PlcStatus plcStatus = plcStatusService.getByPlatformCode(platformCode);
		if (plcStatus != null) {
			int operateMacaddr = plcStatus.getMacAddr();

			String planCode = switem.getWbs();

			String bars[] = request.getParameterValues("scanbar");
			productBomService.cancelCheckin(sn, operateMacaddr);
			productlineWorkstationService.updateStationIdle(operateMacaddr);
		}

		Result result = new Result(Result.Success);
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	

	@Autowired
	ProductBomServiceImpl productBomService;

	private void updateProductBomList(String planCode, String productSn, String[] bars, int pickMacaddr) {
		if (bars == null)
			return;
		System.out.println("planCode=" + planCode + "," + productSn + "," + bars.toString());

		for (String bar : bars) {
			ProductBom item = productBomService.getBySnAndBar(productSn, bar);
			if (item != null) {

				item.setPickMacaddr(pickMacaddr);
				item.setCheckinQty((float) item.getRequiredQty());
				item.setSerialSns(bar);
				item.setUpdateDatetime(new Date());
				productBomService.updateProductBom(item);

			}
		}

	}

	public String getLocalMessage(String messageCode) {
		Locale myLocale = Locale.SIMPLIFIED_CHINESE;
		ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message", myLocale);
		return bundle.getString(messageCode);
	}

}
