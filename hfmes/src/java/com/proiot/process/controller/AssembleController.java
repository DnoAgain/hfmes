package com.proiot.process.controller;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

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
import com.proiot.process.domain.ProductMissbom;
//import com.proiot.process.domain.ProductBomInstalled;
import com.proiot.process.domain.ProductWorkingHistory;
import com.proiot.process.domain.ProductWorkingParts;
import com.proiot.process.domain.StationStatus;
import com.proiot.process.service.impl.ProductMissbomServiceImpl;
//import com.proiot.process.service.impl.ProductBomInstalledServiceImpl;
import com.proiot.process.service.impl.ProductWorkingHistoryServiceImpl;
import com.proiot.process.service.impl.ProductWorkingPartsServiceImpl;
import com.proiot.process.service.impl.ProductWorkingServiceImpl;
import com.proiot.product.domain.LoadProduct;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.domain.Supplier;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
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
import com.proiot.plc.domain.PlineStatus;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.plc.service.impl.PlineStatusServiceImpl;
import com.proiot.product.service.ProductPlanDetailOutputService;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.product.view.ProductPlanDetailOutputListExcelView;
import com.proiot.product.view.ProductPlanDetailOutputListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.ProductBominstall;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductBomServiceImpl;
import com.proiot.switchgear.service.impl.ProductBominstallServiceImpl;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.swprocess.domain.ProductSeqConst;
import com.proiot.swprocess.service.impl.ProductSeqflowServiceImpl;
import com.proiot.torque.domain.NiujuCompleterecord;
import com.proiot.torque.domain.NiujuTaskrecord;
import com.proiot.torque.domain.TorqueGun;
import com.proiot.torque.service.impl.NiujuCompleterecordServiceImpl;
import com.proiot.torque.service.impl.NiujuTaskrecordServiceImpl;
import com.proiot.torque.service.impl.TorqueGunServiceImpl;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/process")
public class AssembleController extends BaseController {
	@Autowired
	private ProductPlanDetailOutputServiceImpl productPlanDetailOutputService;

	@Autowired
	private ProductWorkingServiceImpl productWorkingService;

	@Autowired
	private ProductWorkingPartsServiceImpl productWorkingPartsService;

	@Autowired
	private SupplierServiceImpl supplierService;

	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;

	@Autowired
	private ProductWorkingHistoryServiceImpl productWorkingHistoryService;

	@Autowired
	PlcStatusServiceImpl plcStatusService;
	
	@Autowired
	private ProductMissbomServiceImpl productMissbomService;

	@PostConstruct
	public void register() {
		logger.debug("ProductPlanDetailOutputController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductPlanDetailOutputController will destory");
	}

	@Autowired
	PlineStatusServiceImpl plineStatusService;
	@Autowired
	LoadProductServiceImpl loadProductService;
	@Autowired
	ProductlineSequenceServiceImpl productlineSequenceService;
	@Autowired
	ProductPlanSwitchgearServiceImpl productSwitchgearService;
	@Autowired
	TorqueGunServiceImpl torqueGunService;
	@RequestMapping(value = "/startAssemble.ef")
	@ResponseBody
	public ModelAndView startPage(HttpServletRequest request) {
		List<ProductlineWorkstation> wkList = productlineWorkstationService.getAllAssembleStations();
		
		ModelAndView mv = new ModelAndView("swprocess/assemble");
		String temp = (String) request.getSession().getAttribute("remotemac");
		temp = temp.trim();
		int remotemac = Integer.valueOf(temp);

		String clientIP = request.getRemoteAddr();
		int clientMacAddr = 1;
		User user = (User) request.getSession().getAttribute("user");
		if (user.getUserCode().equalsIgnoreCase("clark")) {
			mv.addObject("superroot", 1);
		} else {
			mv.addObject("superroot", 0);
		}
		ProductlineWorkstation wk = productlineWorkstationService.getWorkstationByComputerIP(clientIP);
		String productCategory = "DQS";
		if (wk != null) {
			System.out.println(
					"process startProduct remote wk mac=" + remotemac + "," + clientIP + "," + wk.getMacAddr());
			clientMacAddr = wk.getMacAddr();
			PlcStatus plcStatus = plcStatusService.getByMacAddr(clientMacAddr);
			if (plcStatus.getPlatformCode() > 0) {
				mv.addObject("platformCode", plcStatus.getPlatformCode());

				LoadProduct lp = loadProductService.getByPlatform(plcStatus.getPlatformCode());
				if (lp != null) {
					ProductPlanSwitchgear item = productSwitchgearService.findByCode(lp.getSerialCode());
					if (item != null) {
						mv.addObject("product", item);
						if (item.getCategory().equalsIgnoreCase("DQC")) {
							productCategory = "DQC";
						}
					}
				}
			}
		}
		System.out.println("process startProduct remote wk mac=" + remotemac + "," + clientIP);
		
		List<TorqueGun>  allGunList = torqueGunService.findAllGunData();
		mv.addObject("gunCodes", allGunList);
		mv.addObject("clientmac", remotemac);
		mv.addObject("clientMacAddr", clientMacAddr);

		// List<ProductlineWorkstation> wks=
		// productlineWorkstationService.getAllAssembleStations();

		mv.addObject("wks", wkList);
		mv.addObject("clientmac", remotemac);
		List<ProductlineSequence> seqs = productlineSequenceService.getAllProductSequences(productCategory);
		mv.addObject("seqs", seqs);
		PlineStatus plineStatus = plineStatusService.findByCode("XMHF");
		mv.addObject("longPlatformInDuiduo", plineStatus.getPlatformLongNum());
		mv.addObject("shortPlatformInDuiduo", plineStatus.getPlatformShortNum());

		return mv;
		
		
	}
	
	
	
	@RequestMapping(value = "/confirmmissbom.ef")
	@ResponseBody
	public synchronized String confirmmissbom(ProductPlanDetailOutput productPlanDetailOutput,
			HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		String wkaddr = request.getParameter("wkmacAddr");
		String platformCodeStr = request.getParameter("platformCode");
		String missBomId = request.getParameter("missBomId");
		String sn1 = request.getParameter("productsn1");

		logger.debug("start confirm assemble  ****wkmacAddr=" + wkaddr);
		if (StringUtils.isBlank(wkaddr)) {
			Result result = new Result("no.station");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		
		//prevent repeat into insert
		int workingMacaddr = Integer.valueOf(wkaddr);
		ProductPlanSwitchgear itemTest = productSwitchgearService.findByCode(sn1);
		ProductlineWorkstation wk = productlineWorkstationService.getbyMacAddr(workingMacaddr);
		if (wk.getPcComplete() >= StationStatus.CompleteOK) {
			Result result = new Result(Result.Success);
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		
		
		ProductMissbom productMissbom = new ProductMissbom();
		
		productMissbom.setCode(sn1);
		productMissbom.setProductSeqcode(wkaddr);
		productMissbom.setRegistrant(user.getUserNameCN());
		productMissbom.setMissbom(missBomId);
		productMissbomService.addProductMissbom(productMissbom);

		Result result = new Result(Result.Success);
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	

	/**** for changjiang ***/
	@Autowired
	ProductSeqflowServiceImpl productSeqflowService;
	@Autowired
	private NiujuCompleterecordServiceImpl niujuCompleterecordService;
	
	@Autowired
	private NiujuTaskrecordServiceImpl niujuTaskrecordService;

	@RequestMapping(value = "/confirmAssemble.ef")
	@ResponseBody
	public synchronized String confirmAssemble(ProductPlanDetailOutput productPlanDetailOutput,
			HttpServletRequest request) {
		
		int niujuflag = 1;
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		
		String wkaddr = request.getParameter("wkmacAddr");
		String platformCodeStr = request.getParameter("platformCode");

		logger.debug("start confirm assemble  ****wkmacAddr=" + wkaddr);
		if (StringUtils.isBlank(wkaddr)) {
			Result result = new Result("no.station");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		System.err.println("测试4");
		
		
		
		int workingMacaddr = Integer.valueOf(wkaddr);
		String bars[] = request.getParameterValues("scanbar");
		String sn1 = request.getParameter("productsn1");
		String sn2 = request.getParameter("productsn2");
		String sn3 = request.getParameter("productsn3");
		String sn4 = request.getParameter("productsn4");
		
		
		//System.err.println("测试3bar"+bars.length);
		
		 if( basDictTypeService.findByCode("OPENNIUJU").getSingleValue().equalsIgnoreCase("Y")) {
		
		
		String[] wbss = sn1.split("-");
		String wbs = wbss[0];

		NiujuTaskrecord niujuTaskrecord = niujuTaskrecordService.getNiujuTaskrecord(wbs, wkaddr);
		if(niujuTaskrecord!=null) {
		String niujuguncodes =  niujuTaskrecord.getGuncode();
		String[] guncodes = niujuguncodes.split(",");
		System.err.println("guncodes"+guncodes);
		if(guncodes!=null) {
		for (String item : guncodes) {
			TorqueGun torqueGun = torqueGunService.findByCode(item);
			System.err.println(item+":"+torqueGun.getGunStatus());
		
			if(!torqueGun.getGunStatus().equalsIgnoreCase("3")) {
				System.err.println(item+"扭矩任务未完成");
				niujuflag = 0;
			}
			
			int i =0;
			try {
				Thread.sleep(300);
				i++;
				if (i == 30) {
					break;
				}
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			
			}
		}

		}
		
		 if(niujuflag < 1) {
				Result result = new Result();
				result.setResultCode(Result.Failed);
				result.setMessage("扭矩枪任务未执行完请确认，如异常已经处理点击异常开机强制扭矩任务完成");
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}else {
				NiujuCompleterecord niujuCompleterecord = new NiujuCompleterecord();
				niujuCompleterecord.setSn(sn1);
				niujuCompleterecord.setSeqcode(wkaddr);
				niujuCompleterecord.setTaskComplete(1);
				niujuCompleterecordService.addNiujuCompleterecord(niujuCompleterecord);
				for (String item : guncodes) {
					TorqueGun torqueGun = torqueGunService.findByCode(item);
					String writeResult = writecommand(torqueGun,"0020","0042","0010");//任务完成确认 将枪锁定
//					if (!writeResult.equalsIgnoreCase("success")) {
//						Result result = new Result();
//						result.setResultCode(Result.Success);
//						result.setMessage("命令下发失败，清除任务重新下发");
//						return com.alibaba.fastjson.JSON.toJSONString(result);
//					}
					torqueGun.setJobSrewnum(0);
		    		torqueGun.setCurrentProductsn("");
		    		torqueGun.setCurrentSeq("");
		    		torqueGun.setGunJobnum("");
		    		torqueGun.setGunStatus("1");
		    		torqueGun.setCurrentJob("");
		    		torqueGunService.updateTorqueGun(torqueGun);
				}
			}

		
		}else {
			System.out.println("no niujutask");
		}
		
		//end 20241101pan niujukakong
		
		 }
		 System.err.println("扭矩任务未完成:"+niujuflag);
		
		
		String snTest = "";
		if (StringUtils.isNotBlank(sn1)) {
			snTest = sn1;
		} else if (StringUtils.isNotBlank(sn2)) {
			snTest = sn2;
		} else if (StringUtils.isNotBlank(sn3)) {
			snTest = sn3;
		}

		String breakersn1 = request.getParameter("breakersn1");
		String breakersn2 = request.getParameter("breakersn2");
		String breakersn3 = request.getParameter("breakersn3");
		String breakersn4 = request.getParameter("breakersn4");
		
	 

		ProductPlanSwitchgear itemTest = productSwitchgearService.findByCode(snTest);
		ProductlineWorkstation wk = productlineWorkstationService.getbyMacAddr(workingMacaddr);
		
		if (wk.getPcComplete() >= StationStatus.CompleteOK) {
			System.err.println("CompleteOK");
			Result result = new Result(Result.Success);
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String nextseq = request.getParameter("nextSeq");
		logger.debug("confirm assemble " + sn1 + ",wkaddr=" + wkaddr + " ,nextseq=" + nextseq);
		String nextwks = "";
		if (nextseq.equalsIgnoreCase("-1")) {
			LoadProduct item = loadProductService.getByPlatformAndSn(Integer.valueOf(platformCodeStr), sn1);

			String workflows = item.getWorkstationFlow();
			int q = workflows.indexOf(";");
			int p = 0;
			String flowWkO = workflows.substring(0, q);
			// System.err.println("flowwko is" + flowWkO );
			p = flowWkO.indexOf("{");
			String flowString = flowWkO.substring(0, p);
			if (wk.getProductlineSeqmac() == Integer.parseInt(flowString)) {

				workflows = workflows.substring(q + 1);
				String[] nextarr = workflows.split(";");
				nextwks = nextarr[0];
				p = nextwks.indexOf("{");
				nextseq = "S" + nextwks.substring(0, p);
				item.setWorkstationFlow(workflows);
				loadProductService.updateLoadProduct(item);
			} else {
				nextseq = "S" + flowString;
				nextwks = flowWkO;
				// System.err.println("nextseq , nextwks is" + nextseq + "," + nextwks);
			}

		}
		int nextSeqmac = 0;
		if (StringUtils.isNotBlank(nextseq)) {
			nextSeqmac = Integer.valueOf(nextseq.substring(1));
		}
		logger.debug("confirmAssemble workingMacaddr=" + workingMacaddr + ",nextseq=" + nextseq + ",nextSeqmac="
				+ nextSeqmac);
		productlineWorkstationService.updateStationCompleteOK(workingMacaddr, nextseq, nextSeqmac, nextwks);

		saveProductAssemble(sn1, Integer.valueOf(platformCodeStr), nextSeqmac, user.getUserCode(), workingMacaddr, bars,
				breakersn1);
		saveProductAssemble(sn2, Integer.valueOf(platformCodeStr), nextSeqmac, user.getUserCode(), workingMacaddr, bars,
				breakersn2);
		saveProductAssemble(sn3, Integer.valueOf(platformCodeStr), nextSeqmac, user.getUserCode(), workingMacaddr, bars,
				breakersn3);
		saveProductAssemble(sn4, Integer.valueOf(platformCodeStr), nextSeqmac, user.getUserCode(), workingMacaddr, bars,
				breakersn4);

		Result result = new Result(Result.Success);
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@Autowired
	ProductPlanServiceImpl productPlanService;

	public void saveProductAssemble(String sn, int platformCode, int crossNextSeqmac, String userCode,
			int workingWkAddr, String bars[], String breakersn) {
		
		if (StringUtils.isBlank(sn)) {
			return;
		}
		System.err.println("测试save");

		ProductPlanSwitchgear detail = productSwitchgearService.findByCode(sn);
		String planCode = detail.getWbs();
		if (detail.getActualStartDatetime() == null) {
			detail.setActualStartDatetime(new Date());
			detail.setWorkingQty(1);
		}
		if (workingWkAddr == 22 || workingWkAddr == 23) {
			detail.setBreakersn(breakersn);
		}
		productSwitchgearService.updateProductPlanSwitchgear(detail);
		detail.setUpdateBy(userCode);
		productSwitchgearService.updateProductPlanSwitchgear(detail);
		updateProductBomList(planCode, detail.getCode(), bars, workingWkAddr);
		updateProductinstallateList(planCode, detail.getCode(), bars, workingWkAddr);
		if (productlineWorkstationService.checkAtferStation(workingWkAddr)) {
			System.out.println(".checkAtferStation after " + workingWkAddr);
			LoadProduct lp = loadProductService.getByPlatformAndSn(platformCode, sn);
			if (lp != null) {
				lp.setCrossNextSeqmac(crossNextSeqmac);
				lp.setUpdateDatetime(new Date());
				lp.setUpdateBy(userCode);
				loadProductService.updateLoadProduct(lp);
			}
		} else {
			System.out.println(".checkAtferStation NOT after " + workingWkAddr);
			LoadProduct lp = loadProductService.getByPlatformAndSn(platformCode, sn);
			if (lp != null) {
				lp.setCrossNextSeqmac(0);
				lp.setUpdateDatetime(new Date());
				lp.setUpdateBy(userCode);
				loadProductService.updateLoadProduct(lp);
			}

		}

	}

	@RequestMapping(value = "/cancelAssemble.ef")
	@ResponseBody
	public synchronized String cancelAssemble(ProductPlanDetailOutput productPlanDetailOutput,
			HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String wkaddr = request.getParameter("wkmacAddr");
		System.out.println("start cancel install ****wkmacAddr=" + wkaddr);
		if (StringUtils.isBlank(wkaddr)) {
			Result result = new Result("no.station");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		PlcStatus plcStatus = plcStatusService.getByMacAddr(Integer.valueOf(wkaddr));
		System.err.println("plc platform code is " + wkaddr + ", product platformcode is "
				+ productPlanDetailOutput.getPlatformCode() + productPlanDetailOutput.getCode());
		int wkMacaddr = Integer.valueOf(wkaddr);
		if (plcStatus.getPlatformCode() != productPlanDetailOutput.getPlatformCode()) {
			Result result = new Result("PlatformNotSameOnStation");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		LoadProduct loadProduct = loadProductService.getByPlatform(plcStatus.getPlatformCode());
		if (!loadProduct.getSerialCode().equalsIgnoreCase(productPlanDetailOutput.getCode())) {
			Result result = new Result("ProductNotOnOnlineMac");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		String productSn = productPlanDetailOutput.getCode();
		productBomService.cancelCheckin(productSn, Integer.valueOf(wkaddr));

		productlineWorkstationService.updateStationIdle(wkMacaddr);

		Result result = new Result(Result.Success);
		result.setMessage(this.getLocalMessage("CancelOperationComplete"));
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
	
	
	@Autowired
	private ProductBominstallServiceImpl productBominstallService;
	
	private void updateProductinstallateList(String planCode, String productSn, String[] bars, int pickMacaddr) {
		if (bars == null)
			//return;
		System.out.println("updateProductinstallateList:planCode=" + planCode + "," + productSn + "," + bars.toString());
		
		ProductBominstall bominstall =  productBominstallService.findByCode(productSn);
		
		if(bominstall==null) {
			ProductBominstall bominstallnew = new ProductBominstall();
			StringBuffer sb = new StringBuffer();
			for (String bar : bars) {
				sb.append(bar);
				sb.append(",");
				}
			String bomonline = sb.toString();
			bominstallnew.setCode(productSn);
			bominstallnew.setOline(1);
			bominstallnew.setOlinecode(bomonline);
			bominstallnew.setOlinecode(bomonline);	
			productBominstallService.addProductBominstall(bominstallnew);
			
		}
		else {
		StringBuffer sb = new StringBuffer();
		for (String bar : bars) {
			sb.append(bar);
			sb.append(",");
			}
		String bomonline = sb.toString();
		bominstall.setCode(productSn);
		
		System.err.println("pickMacaddr"+pickMacaddr);
		
		if(pickMacaddr==22||pickMacaddr==23) {
			bominstall.setKaiguan(1);
			bominstall.setKaiguancode(bomonline);
		}else if(pickMacaddr==24||pickMacaddr==25){
			bominstall.setJigou(1);
			bominstall.setJigoucode(bomonline);
		}else if(pickMacaddr==26||pickMacaddr==27){
			bominstall.setTongpai(1);
			bominstall.setTongpaicode(bomonline);
		}
		
		productBominstallService.updateProductBominstall(bominstall);
		
		}
		
		}

	public String getLocalMessage(String messageCode) {
		Locale myLocale = Locale.SIMPLIFIED_CHINESE;
		ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message", myLocale);
		return bundle.getString(messageCode);
	}

}
